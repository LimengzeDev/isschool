package org.mockito.cglib.beans;

public class BulkBeanException extends RuntimeException {
    private Throwable cause;
    private int index;

    public BulkBeanException(String str, int i) {
        super(str);
        this.index = i;
    }

    public BulkBeanException(Throwable th, int i) {
        super(th.getMessage());
        this.index = i;
        this.cause = th;
    }

    public int getIndex() {
        return this.index;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}