package org.mockito.internal.util.junit;

import org.junit.runner.notification.Failure;
import org.mockito.internal.exceptions.ExceptionIncludingMockitoWarnings;
import org.mockito.internal.util.reflection.Whitebox;

public class JUnitFailureHacker {
    public void appendWarnings(Failure failure, String str) {
        if (isEmpty(str)) {
            return;
        }
        Throwable th = (Throwable) Whitebox.getInternalState(failure, "fThrownException");
        ExceptionIncludingMockitoWarnings exceptionIncludingMockitoWarnings = new ExceptionIncludingMockitoWarnings("contains both: actual test failure *and* Mockito warnings.\n" + str + "\n *** The actual failure is because of: ***\n", th);
        exceptionIncludingMockitoWarnings.setStackTrace(th.getStackTrace());
        Whitebox.setInternalState(failure, "fThrownException", exceptionIncludingMockitoWarnings);
    }

    private boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }
}