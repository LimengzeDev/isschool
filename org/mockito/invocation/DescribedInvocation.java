package org.mockito.invocation;

import org.mockito.Incubating;
import org.mockito.exceptions.PrintableInvocation;

@Incubating
public interface DescribedInvocation extends PrintableInvocation {
    @Override // org.mockito.exceptions.PrintableInvocation
    Location getLocation();

    @Override // org.mockito.exceptions.PrintableInvocation
    String toString();
}