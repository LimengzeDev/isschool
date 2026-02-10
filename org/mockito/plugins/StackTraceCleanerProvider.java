package org.mockito.plugins;

import org.mockito.Incubating;
import org.mockito.exceptions.stacktrace.StackTraceCleaner;

@Incubating
public interface StackTraceCleanerProvider {
    StackTraceCleaner getStackTraceCleaner(StackTraceCleaner stackTraceCleaner);
}