package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.internal.util.MockUtil;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public class ThrowsException implements Answer<Object>, Serializable {
    private static final long serialVersionUID = 1128820328555183980L;
    private final ConditionalStackTraceFilter filter = new ConditionalStackTraceFilter();
    private final Throwable throwable;

    public ThrowsException(Throwable th) {
        this.throwable = th;
    }

    @Override // org.mockito.stubbing.Answer
    public Object answer(InvocationOnMock invocationOnMock) throws Throwable {
        if (new MockUtil().isMock(this.throwable)) {
            throw this.throwable;
        }
        Throwable fillInStackTrace = this.throwable.fillInStackTrace();
        this.filter.filter(fillInStackTrace);
        throw fillInStackTrace;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }
}