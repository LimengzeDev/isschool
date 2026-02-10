package org.mockito.cglib.core;

import org.mockito.asm.Label;

public interface ProcessSwitchCallback {
    void processCase(int i, Label label) throws Exception;

    void processDefault() throws Exception;
}