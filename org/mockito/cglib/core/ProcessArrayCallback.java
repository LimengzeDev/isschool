package org.mockito.cglib.core;

import org.mockito.asm.Type;

public interface ProcessArrayCallback {
    void processElement(Type type);
}