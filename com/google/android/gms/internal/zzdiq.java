package com.google.android.gms.internal;

import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.io.PrintStream;
import java.io.PrintWriter;

public final class zzdiq {
    private static zzdir zzlft;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static final class zza extends zzdir {
        zza() {
        }

        @Override // com.google.android.gms.internal.zzdir
        public final void zza(Throwable th, PrintStream printStream) {
            th.printStackTrace(printStream);
        }

        @Override // com.google.android.gms.internal.zzdir
        public final void zza(Throwable th, PrintWriter printWriter) {
            th.printStackTrace(printWriter);
        }
    }

    static {
        zzdir zzaVar;
        try {
            Integer zzbnl = zzbnl();
            zzaVar = (zzbnl == null || zzbnl.intValue() < 19) ? Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ^ true ? new zzdiu() : new zza() : new zzdiv();
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = zza.class.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + NET_DVR_LOG_TYPE.MINOR_REMOTE_LOCKFILE);
            sb.append("An error has occured when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            zzaVar = new zza();
        }
        zzlft = zzaVar;
    }

    public static void zza(Throwable th, PrintStream printStream) {
        zzlft.zza(th, printStream);
    }

    public static void zza(Throwable th, PrintWriter printWriter) {
        zzlft.zza(th, printWriter);
    }

    private static Integer zzbnl() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }
}