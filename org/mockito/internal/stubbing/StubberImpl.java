package org.mockito.internal.stubbing;

import java.util.LinkedList;
import java.util.List;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.internal.stubbing.answers.DoesNothing;
import org.mockito.internal.stubbing.answers.Returns;
import org.mockito.internal.stubbing.answers.ThrowsException;
import org.mockito.internal.stubbing.answers.ThrowsExceptionClass;
import org.mockito.internal.util.MockUtil;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.Stubber;

public class StubberImpl implements Stubber {
    final List<Answer> answers = new LinkedList();
    private final Reporter reporter = new Reporter();

    @Override // org.mockito.stubbing.Stubber
    public <T> T when(T t) {
        MockUtil mockUtil = new MockUtil();
        if (t == null) {
            this.reporter.nullPassedToWhenMethod();
        } else if (!mockUtil.isMock(t)) {
            this.reporter.notAMockPassedToWhenMethod();
        }
        mockUtil.getMockHandler(t).setAnswersForStubbing(this.answers);
        return t;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doReturn(Object obj) {
        this.answers.add(new Returns(obj));
        return this;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doThrow(Throwable th) {
        this.answers.add(new ThrowsException(th));
        return this;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doThrow(Class<? extends Throwable> cls) {
        this.answers.add(new ThrowsExceptionClass(cls));
        return this;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doNothing() {
        this.answers.add(new DoesNothing());
        return this;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doAnswer(Answer answer) {
        this.answers.add(answer);
        return this;
    }

    @Override // org.mockito.stubbing.Stubber
    public Stubber doCallRealMethod() {
        this.answers.add(new CallsRealMethods());
        return this;
    }
}