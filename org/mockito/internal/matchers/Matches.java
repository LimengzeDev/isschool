package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Description;
import org.mockito.ArgumentMatcher;

public class Matches extends ArgumentMatcher<Object> implements Serializable {
    private static final long serialVersionUID = 8787704593379472029L;
    private final String regex;

    public Matches(String str) {
        this.regex = str;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return (obj instanceof String) && ((String) obj).matches(this.regex);
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("matches(\"" + this.regex.replaceAll("\\\\", "\\\\\\\\") + "\")");
    }
}