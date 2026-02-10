package org.mockito.internal.progress;

import org.mockito.internal.listeners.MockingProgressListener;
import org.mockito.invocation.Invocation;
import org.mockito.verification.VerificationMode;

public interface MockingProgress {
    ArgumentMatcherStorage getArgumentMatcherStorage();

    void mockingStarted(Object obj, Class cls);

    IOngoingStubbing pullOngoingStubbing();

    VerificationMode pullVerificationMode();

    void reportOngoingStubbing(IOngoingStubbing iOngoingStubbing);

    void reset();

    void resetOngoingStubbing();

    void setListener(MockingProgressListener mockingProgressListener);

    void stubbingCompleted(Invocation invocation);

    void stubbingStarted();

    void validateState();

    void verificationStarted(VerificationMode verificationMode);
}