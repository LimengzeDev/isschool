package org.mockito.internal.debugging;

import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.util.MockitoLogger;
import org.mockito.internal.util.StringJoiner;
import org.mockito.invocation.Invocation;

public class LoggingListener implements FindingsListener {
    private final MockitoLogger logger;
    private boolean warnAboutUnstubbed;

    public LoggingListener(boolean z, MockitoLogger mockitoLogger) {
        this.warnAboutUnstubbed = z;
        this.logger = mockitoLogger;
    }

    @Override // org.mockito.internal.debugging.FindingsListener
    public void foundStubCalledWithDifferentArgs(Invocation invocation, InvocationMatcher invocationMatcher) {
        MockitoLogger mockitoLogger = this.logger;
        mockitoLogger.log(StringJoiner.join(" *** Stubbing warnings from Mockito: *** ", "", "stubbed with those args here   " + invocation.getLocation(), "BUT called with different args " + invocationMatcher.getInvocation().getLocation(), ""));
    }

    @Override // org.mockito.internal.debugging.FindingsListener
    public void foundUnusedStub(Invocation invocation) {
        MockitoLogger mockitoLogger = this.logger;
        mockitoLogger.log("This stubbing was never used   " + invocation.getLocation() + "\n");
    }

    @Override // org.mockito.internal.debugging.FindingsListener
    public void foundUnstubbed(InvocationMatcher invocationMatcher) {
        if (this.warnAboutUnstubbed) {
            this.logger.log(StringJoiner.join("This method was not stubbed ", invocationMatcher, invocationMatcher.getInvocation().getLocation(), ""));
        }
    }

    public boolean isWarnAboutUnstubbed() {
        return this.warnAboutUnstubbed;
    }

    public MockitoLogger getLogger() {
        return this.logger;
    }
}