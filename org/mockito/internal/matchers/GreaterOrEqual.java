package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class GreaterOrEqual<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    private static final long serialVersionUID = 87695769061286092L;

    @Override // org.mockito.internal.matchers.CompareTo
    protected String getName() {
        return "geq";
    }

    @Override // org.mockito.internal.matchers.CompareTo
    protected boolean matchResult(int i) {
        return i >= 0;
    }

    public GreaterOrEqual(Comparable<T> comparable) {
        super(comparable);
    }
}