// Copyright 2000-2018 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license that can be found in the LICENSE file.
package org.jetbrains.java.decompiler.util.collections;

import org.jetbrains.java.decompiler.modules.decompiler.exps.VarExprent;
import org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionNode;
import org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionPair;
import org.jetbrains.java.decompiler.util.InterpreterUtil;
import org.jetbrains.java.decompiler.util.collections.FastSparseSetFactory.FastSparseSet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

// Three part map to hold live var version data for specific variables.
// Segmented to handle the cases of true variable (index 0), stack variable (index 1), and field access (index 2) separately as they can have the same index.
public class SFormsFastMapDirect {

  private int size;
  private final FastSparseSetFactory<Integer> factory;

  // one pair of arrays per segment, as separate fields to avoid allocating wrapper arrays in every map
  private FastSparseSet<Integer>[] elements0, elements1, elements2;
  private int[] next0, next1, next2;
  // bit i is set while nextArray(i) may be referenced by another map, it must be cloned before being written to
  private int sharedNext;

  public SFormsFastMapDirect(FastSparseSetFactory<Integer> factory) {
    this(true, factory);
  }

  private SFormsFastMapDirect(boolean initialize, FastSparseSetFactory<Integer> factory) {
    this.factory = factory;
    if (initialize) {
      for (int i = 2; i >= 0; i--) {
        @SuppressWarnings("unchecked") FastSparseSet<Integer>[] empty = FastSparseSet.EMPTY_ARRAY;
        setElements(i, empty);
        setNextArray(i, InterpreterUtil.EMPTY_INT_ARRAY);
      }
    }
  }

  public SFormsFastMapDirect getCopy() {

    SFormsFastMapDirect map = new SFormsFastMapDirect(false, factory);
    map.size = size;

    for (int i = 2; i >= 0; i--) {
      FastSparseSet<Integer>[] arr = elements(i);
      int length = arr.length;
      while (length > 0 && arr[length - 1] == null) {
        length--;
      }

      if (length > 0) {
        int[] arrnext = nextArray(i);

        @SuppressWarnings("unchecked") FastSparseSet<Integer>[] arrnew = new FastSparseSet[length];

        map.setElements(i, arrnew);
        if (length == arrnext.length) {
          map.setNextArray(i, arrnext);
          sharedNext |= 1 << i;
          map.sharedNext |= 1 << i;
        } else {
          map.setNextArray(i, Arrays.copyOf(arrnext, length));
        }

        int pointer = 0;
        do {
          FastSparseSet<Integer> set = arr[pointer];
          if (set != null) {
            arrnew[pointer] = set.getCopy();
          }

          pointer = arrnext[pointer];
        }
        while (pointer != 0);
      } else {
        map.setElements(i, FastSparseSet.EMPTY_ARRAY);
        map.setNextArray(i, InterpreterUtil.EMPTY_INT_ARRAY);
      }
    }

    return map;
  }

  private FastSparseSet<Integer>[] elements(int index) {
    return index == 0 ? elements0 : index == 1 ? elements1 : elements2;
  }

  private void setElements(int index, FastSparseSet<Integer>[] array) {
    if (index == 0) {
      elements0 = array;
    } else if (index == 1) {
      elements1 = array;
    } else {
      elements2 = array;
    }
  }

  private int[] nextArray(int index) {
    return index == 0 ? next0 : index == 1 ? next1 : next2;
  }

  private void setNextArray(int index, int[] array) {
    if (index == 0) {
      next0 = array;
    } else if (index == 1) {
      next1 = array;
    } else {
      next2 = array;
    }
  }

  private int[] writableNext(int index) {
    if ((sharedNext & (1 << index)) != 0) {
      setNextArray(index, nextArray(index).clone());
      sharedNext &= ~(1 << index);
    }
    return nextArray(index);
  }

  public int size() {
    return size;
  }

  // Compares in place, without building entry lists
  public boolean contentEquals(SFormsFastMapDirect map) {
    if (size != map.size) {
      return false;
    }

    for (int i = 2; i >= 0; i--) {
      FastSparseSet<Integer>[] own = elements(i);
      FastSparseSet<Integer>[] other = map.elements(i);

      for (int key = other.length - 1; key >= 0; key--) {
        if (other[key] != null && (key >= own.length || own[key] == null || !own[key].equals(other[key]))) {
          return false;
        }
      }
    }

    return true;
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public void put(int key, FastSparseSet<Integer> value) {
    putInternal(key, value, false);
  }

  public void remove(int key) {
    putInternal(key, null, true);
  }

  public void removeAllFields() {
    FastSparseSet<Integer>[] arr = elements(2);
    int[] arrnext = writableNext(2);

    for (int i = arr.length - 1; i >= 0; i--) {
      FastSparseSet<Integer> val = arr[i];
      if (val != null) {
        arr[i] = null;
        size--;
      }
      arrnext[i] = 0;
    }
  }

  public void removeAllStacks() {
    FastSparseSet<Integer>[] arr = elements(1);
    int[] arrnext = writableNext(1);

    for (int i = arr.length - 1; i >= 0; i--) {
      FastSparseSet<Integer> val = arr[i];
      if (val != null) {
        arr[i] = null;
        size--;
      }
      arrnext[i] = 0;
    }
  }

  private void putInternal(final int key, final FastSparseSet<Integer> value, boolean remove) {
    int index = 0;
    int ikey = key;
    if (ikey < 0) {
      index = 2;
      ikey = -ikey;
    } else if (ikey >= VarExprent.STACK_BASE) {
      index = 1;
      ikey -= VarExprent.STACK_BASE;
    }

    FastSparseSet<Integer>[] arr = elements(index);
    if (ikey >= arr.length) {
      if (remove) {
        return;
      } else {
        arr = ensureCapacity(index, ikey + 1, false);
      }
    }

    FastSparseSet<Integer> oldval = arr[ikey];
    arr[ikey] = value;

    if (oldval == null && value != null) {
      size++;
      int[] arrnext = writableNext(index);
      changeNext(arrnext, ikey, arrnext[ikey], ikey);
    } else if (oldval != null && value == null) {
      size--;
      int[] arrnext = writableNext(index);
      changeNext(arrnext, ikey, ikey, arrnext[ikey]);
    }
  }

  private static void changeNext(int[] arrnext, int key, int oldnext, int newnext) {
    for (int i = key - 1; i >= 0; i--) {
      if (arrnext[i] == oldnext) {
        arrnext[i] = newnext;
      } else {
        break;
      }
    }
  }

  public boolean containsKey(int key) {
    return get(key) != null;
  }

  public FastSparseSet<Integer> get(int key) {

    int index = 0;
    if (key < 0) {
      index = 2;
      key = -key;
    } else if (key >= VarExprent.STACK_BASE) {
      index = 1;
      key -= VarExprent.STACK_BASE;
    }

    FastSparseSet<Integer>[] arr = elements(index);

    if (key < arr.length) {
      return arr[key];
    }

    return null;
  }

  public void complement(SFormsFastMapDirect map) {

    for (int i = 2; i >= 0; i--) {
      FastSparseSet<Integer>[] lstOwn = elements(i);

      if (lstOwn.length == 0) {
        continue;
      }

      FastSparseSet<Integer>[] lstExtern = map.elements(i);
      int[] arrnext = nextArray(i);

      int pointer = 0;
      do {
        FastSparseSet<Integer> first = lstOwn[pointer];

        if (first != null) {
          if (pointer >= lstExtern.length) {
            break;
          }
          FastSparseSet<Integer> second = lstExtern[pointer];

          if (second != null) {
            first.complement(second);
            if (first.isEmpty()) {
              lstOwn[pointer] = null;
              size--;
              arrnext = writableNext(i);
              changeNext(arrnext, pointer, pointer, arrnext[pointer]);
            }
          }
        }

        pointer = arrnext[pointer];
      }
      while (pointer != 0);
    }
  }

  public void intersection(SFormsFastMapDirect map) {

    for (int i = 2; i >= 0; i--) {
      FastSparseSet<Integer>[] lstOwn = elements(i);

      if (lstOwn.length == 0) {
        continue;
      }

      FastSparseSet<Integer>[] lstExtern = map.elements(i);
      int[] arrnext = nextArray(i);

      int pointer = 0;
      do {
        FastSparseSet<Integer> first = lstOwn[pointer];

        if (first != null) {
          FastSparseSet<Integer> second = null;
          if (pointer < lstExtern.length) {
            second = lstExtern[pointer];
          }

          if (second != null) {
            first.intersection(second);
          }

          if (second == null || first.isEmpty()) {
            lstOwn[pointer] = null;
            size--;
            arrnext = writableNext(i);
            changeNext(arrnext, pointer, pointer, arrnext[pointer]);
          }
        }

        pointer = arrnext[pointer];
      }
      while (pointer != 0);
    }
  }

  public void union(SFormsFastMapDirect map) {

    for (int i = 2; i >= 0; i--) {
      FastSparseSet<Integer>[] lstExtern = map.elements(i);

      if (lstExtern.length == 0) {
        continue;
      }

      FastSparseSet<Integer>[] lstOwn = elements(i);
      int[] arrnext = nextArray(i);
      int[] arrnextExtern = map.nextArray(i);

      int pointer = 0;
      do {
        if (pointer >= lstOwn.length) {
          lstOwn = ensureCapacity(i, lstExtern.length, true);
          arrnext = nextArray(i);
        }

        FastSparseSet<Integer> second = lstExtern[pointer];

        if (second != null) {
          FastSparseSet<Integer> first = lstOwn[pointer];

          if (first == null) {
            lstOwn[pointer] = second.getCopy();
            size++;
            arrnext = writableNext(i);
            changeNext(arrnext, pointer, arrnext[pointer], pointer);
          }
          else {
            first.union(second);
          }
        }

        pointer = arrnextExtern[pointer];
      }
      while (pointer != 0);
    }
  }

  public String toString() {

    StringBuilder buffer = new StringBuilder("{");

    List<Entry<Integer, FastSparseSet<Integer>>> lst = entryList();
    if (lst != null) {
      boolean first = true;
      for (Entry<Integer, FastSparseSet<Integer>> entry : lst) {
        if (!first) {
          buffer.append(", ");
        }
        else {
          first = false;
        }

        Set<Integer> set = entry.getValue().toPlainSet();
        buffer.append(entry.getKey()).append("={").append(set.toString()).append("}");
      }
    }

    buffer.append("}");
    return buffer.toString();
  }

  public List<Entry<Integer, FastSparseSet<Integer>>> entryList() {
    List<Entry<Integer, FastSparseSet<Integer>>> list = new ArrayList<>();

    for (int i = 2; i >= 0; i--) {
      int ikey = 0;
      for (final FastSparseSet<Integer> ent : elements(i)) {
        if (ent != null) {
          final int key = i == 0 ? ikey : (i == 1 ? ikey + VarExprent.STACK_BASE : -ikey);

          list.add(new Entry<Integer, FastSparseSet<Integer>>() {

            @Override
            public Integer getKey() {
              return key;
            }

            @Override
            public FastSparseSet<Integer> getValue() {
              return ent;
            }

            @Override
            public FastSparseSet<Integer> setValue(FastSparseSet<Integer> newvalue) {
              return null;
            }
          });
        }

        ikey++;
      }
    }

    return list;
  }

  private FastSparseSet<Integer>[] ensureCapacity(int index, int size, boolean exact) {

    FastSparseSet<Integer>[] arr = elements(index);
    int[] arrnext = nextArray(index);

    int minsize = size;
    if (!exact) {
      minsize = arr.length + arr.length / 2 + 1;
      if (size > minsize) {
        minsize = size;
      }
    }

    @SuppressWarnings("unchecked") FastSparseSet<Integer>[] arrnew = new FastSparseSet[minsize];
    System.arraycopy(arr, 0, arrnew, 0, arr.length);

    int[] arrnextnew = new int[minsize];
    System.arraycopy(arrnext, 0, arrnextnew, 0, arrnext.length);

    setElements(index, arrnew);
    setNextArray(index, arrnextnew);
    sharedNext &= ~(1 << index);

    return arrnew;
  }

  public void setCurrentVar(int var, int version) {
    FastSparseSet<Integer> set = this.factory.createEmptySet();
    set.add(version);
    this.put(var, set);
  }

  public void setCurrentVar(VarExprent varExprent) {
    this.setCurrentVar(varExprent.getIndex(), varExprent.getVersion());
  }

  public void setCurrentVar(VarVersionNode varExprent) {
    this.setCurrentVar(varExprent.var, varExprent.version);
  }

  public void setCurrentVar(VarVersionPair varExprent) {
    this.setCurrentVar(varExprent.var, varExprent.version);
  }

  public FastSparseSet<Integer> get(VarExprent varExprent) {
    return this.get(varExprent.getIndex());
  }
}