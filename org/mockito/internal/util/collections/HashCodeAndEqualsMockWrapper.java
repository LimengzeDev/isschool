package org.mockito.internal.util.collections;

import org.mockito.internal.util.MockUtil;

public class HashCodeAndEqualsMockWrapper {
    private Object mockInstance;

    public HashCodeAndEqualsMockWrapper(Object obj) {
        this.mockInstance = obj;
    }

    public Object get() {
        return this.mockInstance;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HashCodeAndEqualsMockWrapper) && this.mockInstance == ((HashCodeAndEqualsMockWrapper) obj).mockInstance;
    }

    public int hashCode() {
        return System.identityHashCode(this.mockInstance);
    }

    public static HashCodeAndEqualsMockWrapper of(Object obj) {
        return new HashCodeAndEqualsMockWrapper(obj);
    }

    public String toString() {
        MockUtil mockUtil = new MockUtil();
        StringBuilder sb = new StringBuilder();
        sb.append("HashCodeAndEqualsMockWrapper{mockInstance=");
        sb.append(mockUtil.isMock(this.mockInstance) ? mockUtil.getMockName(this.mockInstance) : typeInstanceString());
        sb.append('}');
        return sb.toString();
    }

    private String typeInstanceString() {
        return this.mockInstance.getClass().getSimpleName() + "(" + System.identityHashCode(this.mockInstance) + ")";
    }
}