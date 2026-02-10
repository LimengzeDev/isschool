package org.mockito.internal.stubbing.defaultanswers;

import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.stubbing.Answer;

@Deprecated
public enum Answers {
    RETURNS_DEFAULTS(new GloballyConfiguredAnswer()),
    RETURNS_SMART_NULLS(new ReturnsSmartNulls()),
    RETURNS_MOCKS(new ReturnsMocks()),
    RETURNS_DEEP_STUBS(new ReturnsDeepStubs()),
    CALLS_REAL_METHODS(new CallsRealMethods());
    
    private Answer<Object> implementation;

    Answers(Answer answer) {
        this.implementation = answer;
    }

    public Answer<Object> get() {
        return this.implementation;
    }
}