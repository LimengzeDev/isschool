package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.SelfDescribing;
import org.mockito.internal.debugging.LocationImpl;
import org.mockito.invocation.Location;

public class LocalizedMatcher implements Matcher, ContainsExtraTypeInformation, CapturesArguments, MatcherDecorator, Serializable {
    private static final long serialVersionUID = 6748641229659825725L;
    private final Matcher actualMatcher;
    private Location location = new LocationImpl();

    @Override // org.hamcrest.Matcher
    public void _dont_implement_Matcher___instead_extend_BaseMatcher_() {
    }

    public LocalizedMatcher(Matcher matcher) {
        this.actualMatcher = matcher;
    }

    @Override // org.hamcrest.Matcher
    public boolean matches(Object obj) {
        return this.actualMatcher.matches(obj);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        this.actualMatcher.describeTo(description);
    }

    public Location getLocation() {
        return this.location;
    }

    public String toString() {
        return "Localized: " + this.actualMatcher;
    }

    @Override // org.mockito.internal.matchers.ContainsExtraTypeInformation
    public SelfDescribing withExtraTypeInfo() {
        Matcher matcher = this.actualMatcher;
        return matcher instanceof ContainsExtraTypeInformation ? ((ContainsExtraTypeInformation) matcher).withExtraTypeInfo() : this;
    }

    @Override // org.mockito.internal.matchers.ContainsExtraTypeInformation
    public boolean typeMatches(Object obj) {
        Matcher matcher = this.actualMatcher;
        return (matcher instanceof ContainsExtraTypeInformation) && ((ContainsExtraTypeInformation) matcher).typeMatches(obj);
    }

    @Override // org.mockito.internal.matchers.CapturesArguments
    public void captureFrom(Object obj) {
        Matcher matcher = this.actualMatcher;
        if (matcher instanceof CapturesArguments) {
            ((CapturesArguments) matcher).captureFrom(obj);
        }
    }

    @Override // org.mockito.internal.matchers.MatcherDecorator
    public Matcher getActualMatcher() {
        return this.actualMatcher;
    }
}