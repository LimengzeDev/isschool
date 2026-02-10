package org.mockito.internal.util.collections;

public class ArrayUtils {
    public <T> boolean isEmpty(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }
}