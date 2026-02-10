package org.mockito.cglib.reflect;

import java.lang.reflect.Member;

public abstract class FastMember {
    protected FastClass fc;
    protected int index;
    protected Member member;

    public abstract Class[] getExceptionTypes();

    public abstract Class[] getParameterTypes();

    /* JADX INFO: Access modifiers changed from: protected */
    public FastMember(FastClass fastClass, Member member, int i) {
        this.fc = fastClass;
        this.member = member;
        this.index = i;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.member.getName();
    }

    public Class getDeclaringClass() {
        return this.fc.getJavaClass();
    }

    public int getModifiers() {
        return this.member.getModifiers();
    }

    public String toString() {
        return this.member.toString();
    }

    public int hashCode() {
        return this.member.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FastMember)) {
            return false;
        }
        return this.member.equals(((FastMember) obj).member);
    }
}