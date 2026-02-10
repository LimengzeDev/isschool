package org.mockito.internal.junit;

import org.mockito.exceptions.verification.ArgumentsAreDifferent;

public class JUnitTool {
    private static boolean hasJUnit;

    static {
        try {
            Class.forName("junit.framework.ComparisonFailure");
            hasJUnit = true;
        } catch (Throwable unused) {
            hasJUnit = false;
        }
    }

    public static boolean hasJUnit() {
        return hasJUnit;
    }

    public static AssertionError createArgumentsAreDifferentException(String str, String str2, String str3) {
        try {
            return (AssertionError) Class.forName("org.mockito.exceptions.verification.junit.ArgumentsAreDifferent").getConstructors()[0].newInstance(str, str2, str3);
        } catch (Throwable unused) {
            return new ArgumentsAreDifferent(str);
        }
    }
}