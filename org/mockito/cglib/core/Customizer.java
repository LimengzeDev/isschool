package org.mockito.cglib.core;

import org.mockito.asm.Type;

public interface Customizer {
    void customize(CodeEmitter codeEmitter, Type type);
}