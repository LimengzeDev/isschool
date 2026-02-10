package org.mockito.internal.stubbing;

import java.util.List;
import org.mockito.invocation.Invocation;

public interface InvocationContainer {
    List<Invocation> getInvocations();

    List<StubbedInvocationMatcher> getStubbedInvocations();
}