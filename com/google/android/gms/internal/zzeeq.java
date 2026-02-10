package com.google.android.gms.internal;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzeeq {
    private static Class<?> zznbu = zzcco();

    private static Class<?> zzcco() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzeer zzccp() {
        if (zznbu != null) {
            try {
                return zzrl("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return zzeer.zznbx;
    }

    private static final zzeer zzrl(String str) throws Exception {
        return (zzeer) zznbu.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
    }
}