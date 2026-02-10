package org.mockito.internal.invocation.realmethod;

import java.io.Serializable;
import org.mockito.internal.creation.MockitoMethodProxy;

public interface HasCGLIBMethodProxy extends Serializable {
    MockitoMethodProxy getMethodProxy();
}