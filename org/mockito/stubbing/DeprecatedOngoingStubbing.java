package org.mockito.stubbing;

import org.mockito.internal.progress.IOngoingStubbing;

public interface DeprecatedOngoingStubbing<T> extends IOngoingStubbing {
    DeprecatedOngoingStubbing<T> toAnswer(Answer<?> answer);

    DeprecatedOngoingStubbing<T> toReturn(T t);

    DeprecatedOngoingStubbing<T> toThrow(Throwable th);
}