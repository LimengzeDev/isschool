package org.mockito.internal.debugging;

import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.util.MockitoLogger;
import org.mockito.internal.util.SimpleMockitoLogger;
import org.mockito.invocation.Invocation;

public class WarningsPrinterImpl {
    private WarningsFinder finder;
    private final boolean warnAboutUnstubbed;

    public WarningsPrinterImpl(List<Invocation> list, List<InvocationMatcher> list2) {
        this(list, list2, false);
    }

    public WarningsPrinterImpl(List<Invocation> list, List<InvocationMatcher> list2, boolean z) {
        this(z, new WarningsFinder(list, list2));
    }

    WarningsPrinterImpl(boolean z, WarningsFinder warningsFinder) {
        this.warnAboutUnstubbed = z;
        this.finder = warningsFinder;
    }

    public void print(MockitoLogger mockitoLogger) {
        this.finder.find(new LoggingListener(this.warnAboutUnstubbed, mockitoLogger));
    }

    public String print() {
        SimpleMockitoLogger simpleMockitoLogger = new SimpleMockitoLogger();
        print(simpleMockitoLogger);
        return simpleMockitoLogger.getLoggedInfo();
    }
}