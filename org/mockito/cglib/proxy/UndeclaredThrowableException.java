package org.mockito.cglib.proxy;

import org.mockito.cglib.core.CodeGenerationException;

public class UndeclaredThrowableException extends CodeGenerationException {
    public UndeclaredThrowableException(Throwable th) {
        super(th);
    }

    public Throwable getUndeclaredThrowable() {
        return getCause();
    }
}