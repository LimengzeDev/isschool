package org.mockito.internal.matchers;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.mockito.ArgumentMatcher;

public class Or extends ArgumentMatcher implements Serializable {
    private static final long serialVersionUID = 5888739035212283087L;
    private final List<Matcher> matchers;

    public Or(List<Matcher> list) {
        this.matchers = list;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        for (Matcher matcher : this.matchers) {
            if (matcher.matches(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("or(");
        Iterator<Matcher> it = this.matchers.iterator();
        while (it.hasNext()) {
            it.next().describeTo(description);
            if (it.hasNext()) {
                description.appendText(", ");
            }
        }
        description.appendText(")");
    }
}