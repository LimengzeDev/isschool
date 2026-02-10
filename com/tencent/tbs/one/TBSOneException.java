package com.tencent.tbs.one;

public class TBSOneException extends Exception {
    private int a;

    public TBSOneException(int i, String str) {
        super(str);
        this.a = i;
    }

    public TBSOneException(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }

    public int getErrorCode() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "[" + this.a + "] " + getLocalizedMessage();
    }
}