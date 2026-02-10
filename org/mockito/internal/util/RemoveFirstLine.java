package org.mockito.internal.util;

public class RemoveFirstLine {
    public String of(String str) {
        return str.replaceFirst(".*?\n", "");
    }
}