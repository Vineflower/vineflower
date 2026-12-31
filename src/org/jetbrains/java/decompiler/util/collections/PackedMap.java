package org.jetbrains.java.decompiler.util.collections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Limited sub-implementation of VBStyleCollection that only supports putWithKey and getWithKey.
 * Error checking is mostly not implemented, it is up to the caller to validate the input.
 * For use with FastSparseSetFactory.
 *
 * @param <K> key type
 */
final class PackedMap<K> {
  private long[] values;
  private Object[] keys;
  // Small non-negative Integer keys, the common case, are looked up in an array that holds index + 1, or 0 if absent.
  // Other keys use the map, which is only created when needed.
  private static final int ARRAY_KEY_LIMIT = 1 << 12;
  private int[] arrayKeys;
  private Map<K, Integer> mapKeys;
  private int size = 0;

  PackedMap(int expectedSize) {
    int capacity = Math.max(expectedSize, 16);
    values = new long[capacity];
    keys = new Object[capacity];
    arrayKeys = new int[capacity];
  }

  public long putWithKey(int high, int low, K key) {
    long packed = PackedMap.pack(high, low);
    this.putWithKey(packed, key);
    return packed;
  }

  public void putWithKey(long element, K key) {
    int index = indexOf(key);

    if (index >= 0) {
      values[index] = element;
    } else {
      int iIndex = size;
      if (iIndex >= values.length) {
        resize();
      }

      values[iIndex] = element;
      keys[iIndex] = key;
      setIndex(key, iIndex);

      size++;
    }
  }

  public boolean containsKey(K key) {
    return indexOf(key) >= 0;
  }

  public long getWithKey(K key) {
    int index = indexOf(key);
    if (index < 0) {
      throw new IllegalArgumentException("Key not found: " + key + " in key map. Use containsKey to check if it exists first!");
    }

    return values[index];
  }

  private static boolean isArrayKey(Object key) {
    return key instanceof Integer && (Integer) key >= 0 && (Integer) key < ARRAY_KEY_LIMIT;
  }

  private int indexOf(K key) {
    if (isArrayKey(key)) {
      int i = (Integer) key;
      return i < arrayKeys.length ? arrayKeys[i] - 1 : -1;
    }

    Integer index = mapKeys == null ? null : mapKeys.get(key);
    return index == null ? -1 : index;
  }

  private void setIndex(K key, int index) {
    if (isArrayKey(key)) {
      int i = (Integer) key;
      if (i >= arrayKeys.length) {
        arrayKeys = Arrays.copyOf(arrayKeys, Math.max(i + 1, arrayKeys.length * 2));
      }
      arrayKeys[i] = index + 1;
    } else {
      if (mapKeys == null) {
        mapKeys = new HashMap<>();
      }
      mapKeys.put(key, index);
    }
  }

  public long get(int index) {
    return values[index];
  }

  public K getKey(int index) {
    return (K) keys[index];
  }

  private void resize() {
    long[] newVals = new long[size + (size / 2)];
    Object[] newKeys = new Object[size + (size / 2)];

    System.arraycopy(values, 0, newVals, 0, size);
    System.arraycopy(keys, 0, newKeys, 0, size);

    values = newVals;
    keys = newKeys;
  }

  public int size() {
    return size;
  }

  public static long pack(int high, int low) {
    return (long)low & 0xffffffffL | ((long)high & 0xffffffffL) << 32;
  }

  public static int unpackLow(long packed) {
    return (int)(packed & 0xffffffffL);
  }

  public static int unpackHigh(long packed) {
    return (int)((packed >>> 32) & 0xffffffffL);
  }
}
