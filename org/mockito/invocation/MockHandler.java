package org.mockito.invocation;

import java.io.Serializable;
import org.mockito.Incubating;

@Incubating
public interface MockHandler extends Serializable {
    @Incubating
    Object handle(Invocation invocation) throws Throwable;
}