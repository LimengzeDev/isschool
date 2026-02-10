package org.mockito.invocation;

import org.mockito.Incubating;

@Incubating
public interface Invocation extends InvocationOnMock, DescribedInvocation {
    Location getLocation();

    Object[] getRawArguments();

    int getSequenceNumber();

    void ignoreForVerification();

    boolean isIgnoredForVerification();

    boolean isVerified();

    void markStubbed(StubInfo stubInfo);

    void markVerified();

    StubInfo stubInfo();
}