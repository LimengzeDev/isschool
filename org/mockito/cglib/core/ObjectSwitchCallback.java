package org.mockito.cglib.core;

import org.mockito.asm.Label;

public interface ObjectSwitchCallback {
    void processCase(Object obj, Label label) throws Exception;

    void processDefault() throws Exception;
}