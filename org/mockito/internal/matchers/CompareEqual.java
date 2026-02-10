package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class CompareEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    private static final long serialVersionUID = 2998586260452920429L;

    @Override // org.mockito.internal.matchers.CompareTo
    protected String getName() {
        return "cmpEq";
    }

    @Override // org.mockito.internal.matchers.CompareTo
    protected boolean matchResult(int i) {
        return i == 0;
    }

    public CompareEqual(Comparable<T> comparable) {
        super(comparable);
    }
}