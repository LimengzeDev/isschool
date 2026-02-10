package org.mockito.cglib.core;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

public class DuplicatesPredicate implements Predicate {
    private Set unique = new HashSet();

    @Override // org.mockito.cglib.core.Predicate
    public boolean evaluate(Object obj) {
        return this.unique.add(MethodWrapper.create((Method) obj));
    }
}