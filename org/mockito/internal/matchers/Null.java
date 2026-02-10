package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Description;
import org.mockito.ArgumentMatcher;

public class Null extends ArgumentMatcher<Object> implements Serializable {
    public static final Null NULL = new Null();
    private static final long serialVersionUID = 2823082637424390314L;

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return obj == null;
    }

    private Null() {
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("isNull()");
    }
}