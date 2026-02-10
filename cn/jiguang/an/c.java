package cn.jiguang.an;

import android.content.Context;
import android.os.Build;
import cn.jiguang.ao.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

public final class c {
    private static final Charset a = Charset.forName("UTF-8");
    private static final byte[] f = {15, 106, 113, 101, 101, 85, 77, 54, 112, 116, 120, 94, 15, 110, 96, Byte.MAX_VALUE, 114, 88};
    private final Context b;
    private final String[] c;
    private final String[] d;
    private final Runtime e;

    public c(Context context) {
        this(context, new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, Runtime.getRuntime());
    }

    c(Context context, String[] strArr, String[] strArr2, Runtime runtime) {
        this.b = context;
        this.c = strArr;
        this.d = strArr2;
        this.e = runtime;
    }

    private boolean b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    private boolean c() {
        String[] strArr;
        for (String str : this.c) {
            try {
            } catch (RuntimeException unused) {
                cn.jiguang.w.a.f("RootChecker", String.format("Error when trying to check if root file %s exists.", str));
            }
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
        if (0 == 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean d() {
        Process process = null;
        try {
            try {
                try {
                    Process a2 = g.a(new String[]{cn.jiguang.ao.c.b(f), "su"});
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a2.getInputStream(), a));
                    try {
                        boolean z = bufferedReader.readLine() != null;
                        bufferedReader.close();
                        if (a2 != null) {
                            a2.destroy();
                        }
                        return z;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    cn.jiguang.w.a.f("RootChecker", "SU isn't found on this Device." + e.getMessage());
                }
            } catch (Exception e2) {
                cn.jiguang.w.a.f("RootChecker", "Error when trying to check if SU exists." + e2.getMessage());
                if (0 != 0) {
                    process.destroy();
                }
                return false;
            }
        } catch (Throwable th4) {
            if (0 != 0) {
                process.destroy();
            }
            throw th4;
        }
    }

    public boolean a() {
        return b() || c() || d();
    }
}