package cn.sharesdk.framework.utils;

import java.util.Objects;

/* compiled from: Preconditions.java */
public final class e {
    public static <T> T a(T t) {
        Objects.requireNonNull(t);
        return t;
    }
}