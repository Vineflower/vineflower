package org.jetbrains.java.decompiler.util;

import org.jetbrains.annotations.Nullable;

public final class MutableObject<T extends @Nullable Object> {
  private T value;

  private MutableObject(T value) {
    this.value = value;
  }

  public static <T extends @Nullable Object> MutableObject<T> of(T value) {
    return new MutableObject<>(value);
  }

  public T get() {
    return value;
  }

  public void set(T value) {
    this.value = value;
  }
}
