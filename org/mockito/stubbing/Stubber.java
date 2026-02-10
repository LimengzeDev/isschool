package org.mockito.stubbing;

public interface Stubber {
    Stubber doAnswer(Answer answer);

    Stubber doCallRealMethod();

    Stubber doNothing();

    Stubber doReturn(Object obj);

    Stubber doThrow(Class<? extends Throwable> cls);

    Stubber doThrow(Throwable th);

    <T> T when(T t);
}