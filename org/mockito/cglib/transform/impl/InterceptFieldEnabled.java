package org.mockito.cglib.transform.impl;

public interface InterceptFieldEnabled {
    InterceptFieldCallback getInterceptFieldCallback();

    void setInterceptFieldCallback(InterceptFieldCallback interceptFieldCallback);
}