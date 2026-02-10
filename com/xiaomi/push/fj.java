package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

public class fj extends Exception {
    private fs a;

    /* renamed from: a  reason: collision with other field name */
    private ft f483a;

    /* renamed from: a  reason: collision with other field name */
    private Throwable f484a;

    public fj() {
        this.a = null;
        this.f483a = null;
        this.f484a = null;
    }

    public fj(String str) {
        super(str);
        this.a = null;
        this.f483a = null;
        this.f484a = null;
    }

    public fj(Throwable th) {
        this.a = null;
        this.f483a = null;
        this.f484a = th;
    }

    public fj(fs fsVar) {
        this.f483a = null;
        this.f484a = null;
        this.a = fsVar;
    }

    public fj(String str, Throwable th) {
        super(str);
        this.a = null;
        this.f483a = null;
        this.f484a = th;
    }

    public Throwable a() {
        return this.f484a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f484a != null) {
            printStream.println("Nested Exception: ");
            this.f484a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f484a != null) {
            printWriter.println("Nested Exception: ");
            this.f484a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        fs fsVar;
        ft ftVar;
        String message = super.getMessage();
        if (message != null || (ftVar = this.f483a) == null) {
            return (message != null || (fsVar = this.a) == null) ? message : fsVar.toString();
        }
        return ftVar.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        ft ftVar = this.f483a;
        if (ftVar != null) {
            sb.append(ftVar);
        }
        fs fsVar = this.a;
        if (fsVar != null) {
            sb.append(fsVar);
        }
        if (this.f484a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f484a);
        }
        return sb.toString();
    }
}