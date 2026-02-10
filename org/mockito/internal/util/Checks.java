package org.mockito.internal.util;

public class Checks {
    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str + " should not be null");
    }

    public static <T extends Iterable> T checkItemsNotNull(T t, String str) {
        checkNotNull(t, str);
        for (Object obj : t) {
            checkNotNull(obj, "item in " + str);
        }
        return t;
    }
}