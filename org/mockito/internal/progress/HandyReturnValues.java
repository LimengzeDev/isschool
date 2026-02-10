package org.mockito.internal.progress;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mockito.internal.util.Primitives;

public class HandyReturnValues {
    public char returnChar() {
        return (char) 0;
    }

    public boolean returnFalse() {
        return false;
    }

    public <T> T returnNull() {
        return null;
    }

    public String returnString() {
        return "";
    }

    public byte returnZero() {
        return (byte) 0;
    }

    public <T> T returnFor(Class<T> cls) {
        if (Primitives.isPrimitiveOrWrapper(cls)) {
            return (T) Primitives.defaultValueForPrimitiveOrWrapper(cls);
        }
        return null;
    }

    public Map returnMap() {
        return new HashMap();
    }

    public List returnList() {
        return new LinkedList();
    }

    public Set returnSet() {
        return new HashSet();
    }

    public <T> T returnFor(T t) {
        if (t == null) {
            return null;
        }
        return (T) returnFor((Class<Object>) t.getClass());
    }
}