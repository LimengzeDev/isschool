package org.mockito.internal.util;

public class ConsoleMockitoLogger implements MockitoLogger {
    @Override // org.mockito.internal.util.MockitoLogger
    public void log(Object obj) {
        System.out.print(obj);
    }
}