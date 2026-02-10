package org.mockito.verification;

import org.mockito.internal.verification.api.VerificationData;

public interface VerificationMode {
    void verify(VerificationData verificationData);
}