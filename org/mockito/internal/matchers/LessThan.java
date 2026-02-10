package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class LessThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    private static final long serialVersionUID = -133860804462310942L;

    @Override // org.mockito.internal.matchers.CompareTo
    protected String getName() {
        return "lt";
    }

    @Override // org.mockito.internal.matchers.CompareTo
    protected boolean matchResult(int i) {
        return i < 0;
    }

    public LessThan(Comparable<T> comparable) {
        super(comparable);
    }
}