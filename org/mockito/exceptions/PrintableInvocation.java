package org.mockito.exceptions;

import org.mockito.invocation.Location;

@Deprecated
public interface PrintableInvocation {
    Location getLocation();

    String toString();
}