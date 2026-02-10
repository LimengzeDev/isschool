package com.sun.jna;

import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
public abstract class VarArgsChecker {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int fixedArgs(Method method);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isVarArgs(Method method);

    private VarArgsChecker() {
    }

    /* synthetic */ VarArgsChecker(VarArgsChecker varArgsChecker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class RealVarArgsChecker extends VarArgsChecker {
        private RealVarArgsChecker() {
            super(null);
        }

        /* synthetic */ RealVarArgsChecker(RealVarArgsChecker realVarArgsChecker) {
            this();
        }

        @Override // com.sun.jna.VarArgsChecker
        boolean isVarArgs(Method method) {
            return method.isVarArgs();
        }

        @Override // com.sun.jna.VarArgsChecker
        int fixedArgs(Method method) {
            if (method.isVarArgs()) {
                return method.getParameterTypes().length - 1;
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class NoVarArgsChecker extends VarArgsChecker {
        @Override // com.sun.jna.VarArgsChecker
        int fixedArgs(Method method) {
            return 0;
        }

        @Override // com.sun.jna.VarArgsChecker
        boolean isVarArgs(Method method) {
            return false;
        }

        private NoVarArgsChecker() {
            super(null);
        }

        /* synthetic */ NoVarArgsChecker(NoVarArgsChecker noVarArgsChecker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static VarArgsChecker create() {
        try {
            if (Method.class.getMethod("isVarArgs", new Class[0]) != null) {
                return new RealVarArgsChecker(null);
            }
            return new NoVarArgsChecker(null);
        } catch (NoSuchMethodException unused) {
            return new NoVarArgsChecker(null);
        } catch (SecurityException unused2) {
            return new NoVarArgsChecker(null);
        }
    }
}