package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Description;
import org.mockito.ArgumentMatcher;

public class Same extends ArgumentMatcher<Object> implements Serializable {
    private static final long serialVersionUID = -1226959355938572597L;
    private final Object wanted;

    public Same(Object obj) {
        this.wanted = obj;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return this.wanted == obj;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("same(");
        appendQuoting(description);
        description.appendText("" + this.wanted);
        appendQuoting(description);
        description.appendText(")");
    }

    private void appendQuoting(Description description) {
        Object obj = this.wanted;
        if (obj instanceof String) {
            description.appendText("\"");
        } else if (obj instanceof Character) {
            description.appendText("'");
        }
    }
}