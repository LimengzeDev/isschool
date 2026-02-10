package org.mockito.internal.creation;

public class ClassNameFinder {
    public static String classNameForMock(Object obj) {
        if (obj.getClass().getInterfaces().length == 2) {
            return obj.getClass().getInterfaces()[0].getSimpleName();
        }
        return obj.getClass().getSuperclass().getSimpleName();
    }
}