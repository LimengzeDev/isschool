package com.loc;

/* compiled from: UpdateStrategy.java */
public abstract class cg {
    cg c;

    public cg() {
    }

    public cg(cg cgVar) {
        this.c = cgVar;
    }

    public void a(int i) {
        cg cgVar = this.c;
        if (cgVar != null) {
            cgVar.a(i);
        }
    }

    public void a(boolean z) {
        cg cgVar = this.c;
        if (cgVar != null) {
            cgVar.a(z);
        }
    }

    protected abstract boolean a();

    public int b() {
        cg cgVar = this.c;
        return Math.min(Integer.MAX_VALUE, cgVar != null ? cgVar.b() : Integer.MAX_VALUE);
    }

    public final boolean c() {
        cg cgVar = this.c;
        if (cgVar != null ? cgVar.c() : true) {
            return a();
        }
        return false;
    }
}