package org.mockito.verification;

public interface VerificationWithTimeout extends VerificationMode {
    VerificationMode atLeast(int i);

    VerificationMode atLeastOnce();

    @Deprecated
    VerificationMode atMost(int i);

    VerificationMode never();

    VerificationMode only();

    VerificationMode times(int i);
}