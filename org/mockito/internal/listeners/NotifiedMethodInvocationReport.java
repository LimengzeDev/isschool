package org.mockito.internal.listeners;

import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.listeners.MethodInvocationReport;

public class NotifiedMethodInvocationReport implements MethodInvocationReport {
    private final Invocation invocation;
    private Object returnedValue;
    private Throwable throwable;

    public NotifiedMethodInvocationReport(Invocation invocation, Object obj) {
        this.invocation = invocation;
        this.returnedValue = obj;
    }

    public NotifiedMethodInvocationReport(Invocation invocation, Throwable th) {
        this.invocation = invocation;
        this.throwable = th;
    }

    @Override // org.mockito.listeners.MethodInvocationReport
    public DescribedInvocation getInvocation() {
        return this.invocation;
    }

    @Override // org.mockito.listeners.MethodInvocationReport
    public Object getReturnedValue() {
        return this.returnedValue;
    }

    @Override // org.mockito.listeners.MethodInvocationReport
    public Throwable getThrowable() {
        return this.throwable;
    }

    @Override // org.mockito.listeners.MethodInvocationReport
    public boolean threwException() {
        return this.throwable != null;
    }

    @Override // org.mockito.listeners.MethodInvocationReport
    public String getLocationOfStubbing() {
        if (this.invocation.stubInfo() == null) {
            return null;
        }
        return this.invocation.stubInfo().stubbedAt().toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotifiedMethodInvocationReport notifiedMethodInvocationReport = (NotifiedMethodInvocationReport) obj;
        Invocation invocation = this.invocation;
        if (invocation == null ? notifiedMethodInvocationReport.invocation == null : invocation.equals(notifiedMethodInvocationReport.invocation)) {
            Object obj2 = this.returnedValue;
            if (obj2 == null ? notifiedMethodInvocationReport.returnedValue == null : obj2.equals(notifiedMethodInvocationReport.returnedValue)) {
                Throwable th = this.throwable;
                Throwable th2 = notifiedMethodInvocationReport.throwable;
                return th == null ? th2 == null : th.equals(th2);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        Invocation invocation = this.invocation;
        int hashCode = (invocation != null ? invocation.hashCode() : 0) * 31;
        Object obj = this.returnedValue;
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable th = this.throwable;
        return hashCode2 + (th != null ? th.hashCode() : 0);
    }
}