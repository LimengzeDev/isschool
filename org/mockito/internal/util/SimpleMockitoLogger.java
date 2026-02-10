package org.mockito.internal.util;

public class SimpleMockitoLogger extends ConsoleMockitoLogger {
    StringBuilder loggedInfo = new StringBuilder();

    @Override // org.mockito.internal.util.ConsoleMockitoLogger, org.mockito.internal.util.MockitoLogger
    public void log(Object obj) {
        this.loggedInfo.append(obj);
    }

    public String getLoggedInfo() {
        return this.loggedInfo.toString();
    }
}