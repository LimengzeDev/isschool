package org.mockito.internal.listeners;

public interface MockingStartedListener extends MockingProgressListener {
    void mockingStarted(Object obj, Class cls);
}