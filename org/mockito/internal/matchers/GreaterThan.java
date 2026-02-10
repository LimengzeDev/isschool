package org.mockito.internal.matchers;

import java.io.Serializable;
import java.lang.Comparable;

public class GreaterThan<T extends Comparable<T>> extends CompareTo<T> implements Serializable {
    private static final long serialVersionUID = 7446529803235604408L;

    @Override // org.mockito.internal.matchers.CompareTo
    protected String getName() {
        return "gt";
    }

    @Override // org.mockito.internal.matchers.CompareTo
    protected boolean matchResult(int i) {
        return i > 0;
    }

    public GreaterThan(Comparable<T> comparable) {
        super(comparable);
    }
}