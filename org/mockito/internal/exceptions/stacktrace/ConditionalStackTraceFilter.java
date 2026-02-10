package org.mockito.internal.exceptions.stacktrace;

import java.io.Serializable;
import org.mockito.configuration.IMockitoConfiguration;
import org.mockito.internal.configuration.GlobalConfiguration;

public class ConditionalStackTraceFilter implements Serializable {
    static final long serialVersionUID = -8085849703510292641L;
    private IMockitoConfiguration config = new GlobalConfiguration();
    private StackTraceFilter filter = new StackTraceFilter();

    public void filter(Throwable th) {
        if (this.config.cleansStackTrace()) {
            th.setStackTrace(this.filter.filter(th.getStackTrace(), true));
        }
    }
}