package org.mockito.exceptions.stacktrace;

import org.mockito.Incubating;

@Incubating
public interface StackTraceCleaner {
    boolean isOut(StackTraceElement stackTraceElement);
}