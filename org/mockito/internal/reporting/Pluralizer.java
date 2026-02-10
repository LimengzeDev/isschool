package org.mockito.internal.reporting;

public class Pluralizer {
    public static String pluralize(int i) {
        if (i == 1) {
            return "1 time";
        }
        return i + " times";
    }
}