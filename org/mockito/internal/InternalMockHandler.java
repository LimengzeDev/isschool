package org.mockito.internal;

import java.util.List;
import org.mockito.internal.stubbing.InvocationContainer;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.VoidMethodStubbable;

public interface InternalMockHandler<T> extends MockHandler {
    InvocationContainer getInvocationContainer();

    MockCreationSettings getMockSettings();

    void setAnswersForStubbing(List<Answer> list);

    VoidMethodStubbable<T> voidMethodStubbable(T t);
}