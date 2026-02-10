package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Description;
import org.hamcrest.SelfDescribing;
import org.mockito.ArgumentMatcher;

public class Equals extends ArgumentMatcher<Object> implements ContainsExtraTypeInformation, Serializable {
    private static final long serialVersionUID = -3395637450058086891L;
    private final Object wanted;

    public int hashCode() {
        return 1;
    }

    public Equals(Object obj) {
        this.wanted = obj;
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return Equality.areEqual(this.wanted, obj);
    }

    @Override // org.mockito.ArgumentMatcher, org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText(describe(this.wanted));
    }

    public String describe(Object obj) {
        return (quoting() + "" + obj) + quoting();
    }

    private String quoting() {
        Object obj = this.wanted;
        return obj instanceof String ? "\"" : obj instanceof Character ? "'" : "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Object getWanted() {
        return this.wanted;
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        Equals equals = (Equals) obj;
        Object obj2 = this.wanted;
        return (obj2 == null && equals.wanted == null) || (obj2 != null && obj2.equals(equals.wanted));
    }

    @Override // org.mockito.internal.matchers.ContainsExtraTypeInformation
    public SelfDescribing withExtraTypeInfo() {
        return new SelfDescribing() { // from class: org.mockito.internal.matchers.Equals.1
            @Override // org.hamcrest.SelfDescribing
            public void describeTo(Description description) {
                Equals equals = Equals.this;
                description.appendText(equals.describe("(" + Equals.this.wanted.getClass().getSimpleName() + ") " + Equals.this.wanted));
            }
        };
    }

    @Override // org.mockito.internal.matchers.ContainsExtraTypeInformation
    public boolean typeMatches(Object obj) {
        return (this.wanted == null || obj == null || obj.getClass() != this.wanted.getClass()) ? false : true;
    }
}