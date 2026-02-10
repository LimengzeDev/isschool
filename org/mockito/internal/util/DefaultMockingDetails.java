package org.mockito.internal.util;

import org.mockito.MockingDetails;

public class DefaultMockingDetails implements MockingDetails {
    private MockUtil delegate;
    private Object toInspect;

    public DefaultMockingDetails(Object obj, MockUtil mockUtil) {
        this.toInspect = obj;
        this.delegate = mockUtil;
    }

    @Override // org.mockito.MockingDetails
    public boolean isMock() {
        return this.delegate.isMock(this.toInspect);
    }

    @Override // org.mockito.MockingDetails
    public boolean isSpy() {
        return this.delegate.isSpy(this.toInspect);
    }
}