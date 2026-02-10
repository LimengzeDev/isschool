package org.mockito.internal;

import java.util.Arrays;
import java.util.List;
import org.mockito.InOrder;
import org.mockito.MockSettings;
import org.mockito.MockingDetails;
import org.mockito.exceptions.Reporter;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.internal.creation.MockSettingsImpl;
import org.mockito.internal.invocation.finder.VerifiableInvocationsFinder;
import org.mockito.internal.progress.IOngoingStubbing;
import org.mockito.internal.progress.MockingProgress;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.stubbing.OngoingStubbingImpl;
import org.mockito.internal.stubbing.StubberImpl;
import org.mockito.internal.util.DefaultMockingDetails;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.verification.MockAwareVerificationMode;
import org.mockito.internal.verification.VerificationDataImpl;
import org.mockito.internal.verification.VerificationModeFactory;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.internal.verification.api.VerificationDataInOrderImpl;
import org.mockito.invocation.Invocation;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.DeprecatedOngoingStubbing;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.stubbing.Stubber;
import org.mockito.stubbing.VoidMethodStubbable;
import org.mockito.verification.VerificationMode;

public class MockitoCore {
    private final Reporter reporter = new Reporter();
    private final MockUtil mockUtil = new MockUtil();
    private final MockingProgress mockingProgress = new ThreadSafeMockingProgress();

    public <T> T mock(Class<T> cls, MockSettings mockSettings) {
        if (!MockSettingsImpl.class.isInstance(mockSettings)) {
            throw new IllegalArgumentException("Unexpected implementation of '" + mockSettings.getClass().getCanonicalName() + "'\nAt the moment, you cannot provide your own implementations that class.");
        }
        T t = (T) this.mockUtil.createMock(((MockSettingsImpl) MockSettingsImpl.class.cast(mockSettings)).confirm(cls));
        this.mockingProgress.mockingStarted(t, cls);
        return t;
    }

    public IOngoingStubbing stub() {
        IOngoingStubbing pullOngoingStubbing = this.mockingProgress.pullOngoingStubbing();
        if (pullOngoingStubbing == null) {
            this.mockingProgress.reset();
            this.reporter.missingMethodInvocation();
        }
        return pullOngoingStubbing;
    }

    public <T> DeprecatedOngoingStubbing<T> stub(T t) {
        this.mockingProgress.stubbingStarted();
        return (DeprecatedOngoingStubbing) stub();
    }

    public <T> OngoingStubbing<T> when(T t) {
        this.mockingProgress.stubbingStarted();
        return (OngoingStubbing) stub();
    }

    public <T> T verify(T t, VerificationMode verificationMode) {
        if (t == null) {
            this.reporter.nullPassedToVerify();
        } else if (!this.mockUtil.isMock(t)) {
            this.reporter.notAMockPassedToVerify(t.getClass());
        }
        this.mockingProgress.verificationStarted(new MockAwareVerificationMode(t, verificationMode));
        return t;
    }

    public <T> void reset(T... tArr) {
        this.mockingProgress.validateState();
        this.mockingProgress.reset();
        this.mockingProgress.resetOngoingStubbing();
        for (T t : tArr) {
            this.mockUtil.resetMock(t);
        }
    }

    public void verifyNoMoreInteractions(Object... objArr) {
        assertMocksNotEmpty(objArr);
        this.mockingProgress.validateState();
        for (Object obj : objArr) {
            if (obj == null) {
                try {
                    this.reporter.nullPassedToVerifyNoMoreInteractions();
                } catch (NotAMockException unused) {
                    this.reporter.notAMockPassedToVerifyNoMoreInteractions();
                }
            }
            VerificationModeFactory.noMoreInteractions().verify(new VerificationDataImpl(this.mockUtil.getMockHandler(obj).getInvocationContainer(), null));
        }
    }

    public void verifyNoMoreInteractionsInOrder(List<Object> list, InOrderContext inOrderContext) {
        this.mockingProgress.validateState();
        VerificationModeFactory.noMoreInteractions().verifyInOrder(new VerificationDataInOrderImpl(inOrderContext, new VerifiableInvocationsFinder().find(list), null));
    }

    private void assertMocksNotEmpty(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            this.reporter.mocksHaveToBePassedToVerifyNoMoreInteractions();
        }
    }

    public InOrder inOrder(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            this.reporter.mocksHaveToBePassedWhenCreatingInOrder();
        }
        for (Object obj : objArr) {
            if (obj == null) {
                this.reporter.nullPassedWhenCreatingInOrder();
            } else if (!this.mockUtil.isMock(obj)) {
                this.reporter.notAMockPassedWhenCreatingInOrder();
            }
        }
        return new InOrderImpl(Arrays.asList(objArr));
    }

    public Stubber doAnswer(Answer answer) {
        this.mockingProgress.stubbingStarted();
        this.mockingProgress.resetOngoingStubbing();
        return new StubberImpl().doAnswer(answer);
    }

    public <T> VoidMethodStubbable<T> stubVoid(T t) {
        InternalMockHandler<T> mockHandler = this.mockUtil.getMockHandler(t);
        this.mockingProgress.stubbingStarted();
        return mockHandler.voidMethodStubbable(t);
    }

    public void validateMockitoUsage() {
        this.mockingProgress.validateState();
    }

    public Invocation getLastInvocation() {
        List<Invocation> registeredInvocations = ((OngoingStubbingImpl) this.mockingProgress.pullOngoingStubbing()).getRegisteredInvocations();
        return registeredInvocations.get(registeredInvocations.size() - 1);
    }

    public Object[] ignoreStubs(Object... objArr) {
        for (Object obj : objArr) {
            for (Invocation invocation : new MockUtil().getMockHandler(obj).getInvocationContainer().getInvocations()) {
                if (invocation.stubInfo() != null) {
                    invocation.ignoreForVerification();
                }
            }
        }
        return objArr;
    }

    public MockingDetails mockingDetails(Object obj) {
        return new DefaultMockingDetails(obj, new MockUtil());
    }
}