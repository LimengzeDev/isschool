package org.mockito.invocation;

import org.mockito.Incubating;

@Incubating
public interface StubInfo {
    Location stubbedAt();
}