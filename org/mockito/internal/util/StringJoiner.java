package org.mockito.internal.util;

public class StringJoiner {
    public static String join(Object... objArr) {
        return join(new StringBuilder("\n"), objArr);
    }

    private static String join(StringBuilder sb, Object[] objArr) {
        for (Object obj : objArr) {
            sb.append(obj.toString());
            sb.append("\n");
        }
        int lastIndexOf = sb.lastIndexOf("\n");
        return sb.replace(lastIndexOf, lastIndexOf + 1, "").toString();
    }
}