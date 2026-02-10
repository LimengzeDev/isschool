package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class LessOrEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    private static final long serialVersionUID = -6648773374429103565L;

    @Override // org.mockito.internal.matchers.CompareTo
    protected String getName() {
        return "leq";
    }

    @Override // org.mockito.internal.matchers.CompareTo
    protected boolean matchResult(int i) {
        return i <= 0;
    }

    public LessOrEqual(Comparable<T> comparable) {
        super(comparable);
    }
}