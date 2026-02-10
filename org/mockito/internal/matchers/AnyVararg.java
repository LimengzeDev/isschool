package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Matcher;
import org.mockito.ArgumentMatcher;

public class AnyVararg extends ArgumentMatcher implements VarargMatcher, Serializable {
    public static final Matcher ANY_VARARG = new AnyVararg();
    private static final long serialVersionUID = 1700721373094731555L;

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return true;
    }
}