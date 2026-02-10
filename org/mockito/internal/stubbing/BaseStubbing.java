package org.mockito.internal.stubbing;

import org.mockito.internal.stubbing.answers.CallsRealMethods;
import org.mockito.internal.stubbing.answers.Returns;
import org.mockito.internal.stubbing.answers.ThrowsException;
import org.mockito.internal.stubbing.answers.ThrowsExceptionClass;
import org.mockito.stubbing.DeprecatedOngoingStubbing;
import org.mockito.stubbing.OngoingStubbing;

public abstract class BaseStubbing<T> implements OngoingStubbing<T>, DeprecatedOngoingStubbing<T> {
    @Override // org.mockito.stubbing.OngoingStubbing
    public OngoingStubbing<T> thenReturn(T t) {
        return thenAnswer(new Returns(t));
    }

    @Override // org.mockito.stubbing.OngoingStubbing
    public OngoingStubbing<T> thenReturn(T t, T... tArr) {
        OngoingStubbing<T> thenReturn = thenReturn(t);
        if (tArr == null) {
            return thenReturn.thenReturn(null);
        }
        for (T t2 : tArr) {
            thenReturn = thenReturn.thenReturn(t2);
        }
        return thenReturn;
    }

    private OngoingStubbing<T> thenThrow(Throwable th) {
        return thenAnswer(new ThrowsException(th));
    }

    @Override // org.mockito.stubbing.OngoingStubbing
    public OngoingStubbing<T> thenThrow(Throwable... thArr) {
        OngoingStubbing<T> ongoingStubbing = null;
        if (thArr == null) {
            thenThrow((Throwable) null);
        }
        for (Throwable th : thArr) {
            if (ongoingStubbing == null) {
                ongoingStubbing = thenThrow(th);
            } else {
                ongoingStubbing = ongoingStubbing.thenThrow(th);
            }
        }
        return ongoingStubbing;
    }

    private OngoingStubbing<T> thenThrow(Class<? extends Throwable> cls) {
        return thenAnswer(new ThrowsExceptionClass(cls));
    }

    @Override // org.mockito.stubbing.OngoingStubbing
    public OngoingStubbing<T> thenThrow(Class<? extends Throwable>... clsArr) {
        OngoingStubbing<T> ongoingStubbing = null;
        if (clsArr == null) {
            thenThrow((Throwable) null);
        }
        for (Class<? extends Throwable> cls : clsArr) {
            if (ongoingStubbing == null) {
                ongoingStubbing = thenThrow(cls);
            } else {
                ongoingStubbing = ongoingStubbing.thenThrow(cls);
            }
        }
        return ongoingStubbing;
    }

    @Override // org.mockito.stubbing.OngoingStubbing
    public OngoingStubbing<T> thenCallRealMethod() {
        return thenAnswer(new CallsRealMethods());
    }

    @Override // org.mockito.stubbing.DeprecatedOngoingStubbing
    public DeprecatedOngoingStubbing<T> toReturn(T t) {
        return toAnswer(new Returns(t));
    }

    @Override // org.mockito.stubbing.DeprecatedOngoingStubbing
    public DeprecatedOngoingStubbing<T> toThrow(Throwable th) {
        return toAnswer(new ThrowsException(th));
    }
}