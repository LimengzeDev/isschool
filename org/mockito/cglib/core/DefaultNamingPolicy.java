package org.mockito.cglib.core;

public class DefaultNamingPolicy implements NamingPolicy {
    public static final DefaultNamingPolicy INSTANCE = new DefaultNamingPolicy();

    protected String getTag() {
        return "ByCGLIB";
    }

    @Override // org.mockito.cglib.core.NamingPolicy
    public String getClassName(String str, String str2, Object obj, Predicate predicate) {
        if (str == null) {
            str = "org.mockito.cglib.empty.Object";
        } else if (str.startsWith("java")) {
            str = "$" + str;
        }
        String str3 = str + "$$" + str2.substring(str2.lastIndexOf(46) + 1) + getTag() + "$$" + Integer.toHexString(obj.hashCode());
        int i = 2;
        String str4 = str3;
        while (predicate.evaluate(str4)) {
            str4 = str3 + "_" + i;
            i++;
        }
        return str4;
    }
}