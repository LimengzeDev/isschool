package org.mockito.internal.verification;

import org.mockito.internal.verification.api.VerificationData;
import org.mockito.verification.VerificationMode;

public class MockAwareVerificationMode implements VerificationMode {
    private final Object mock;
    private final VerificationMode mode;

    public MockAwareVerificationMode(Object obj, VerificationMode verificationMode) {
        this.mock = obj;
        this.mode = verificationMode;
    }

    @Override // org.mockito.verification.VerificationMode
    public void verify(VerificationData verificationData) {
        this.mode.verify(verificationData);
    }

    public Object getMock() {
        return this.mock;
    }
}