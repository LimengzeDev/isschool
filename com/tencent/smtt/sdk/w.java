package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
public class w {
    private static w a;
    private static FileLock e;
    private x b;
    private boolean c;
    private boolean d;

    private w() {
    }

    public static w a() {
        if (a == null) {
            synchronized (w.class) {
                if (a == null) {
                    a = new w();
                }
            }
        }
        return a;
    }

    public x a(boolean z) {
        return z ? this.b : c();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d7 A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:17:0x0074, B:19:0x008e, B:22:0x00a5, B:24:0x00d7, B:40:0x0150, B:42:0x015c, B:43:0x0196, B:52:0x024b, B:44:0x019b, B:45:0x01d6, B:47:0x01dc, B:48:0x0218, B:49:0x022c, B:51:0x0248, B:14:0x0051, B:15:0x006c, B:20:0x0096, B:28:0x00e8, B:30:0x00ee, B:31:0x00fa, B:33:0x00fe, B:34:0x012d, B:36:0x0131, B:9:0x0042, B:11:0x004a), top: B:58:0x0001, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x022c A[Catch: all -> 0x024f, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x002c, B:8:0x0030, B:17:0x0074, B:19:0x008e, B:22:0x00a5, B:24:0x00d7, B:40:0x0150, B:42:0x015c, B:43:0x0196, B:52:0x024b, B:44:0x019b, B:45:0x01d6, B:47:0x01dc, B:48:0x0218, B:49:0x022c, B:51:0x0248, B:14:0x0051, B:15:0x006c, B:20:0x0096, B:28:0x00e8, B:30:0x00ee, B:31:0x00fa, B:33:0x00fe, B:34:0x012d, B:36:0x0131, B:9:0x0042, B:11:0x004a), top: B:58:0x0001, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(Context context) {
        Throwable th;
        String str;
        String str2;
        Throwable th2;
        TbsLog.i("X5CoreEngine", "init", "#1# Start init");
        g a2 = g.a(true);
        a2.a(context, false, false);
        TbsLog.i("X5CoreEngine", "init", "#2# SDKEngine init finish");
        StringBuilder sb = new StringBuilder();
        u a3 = a2.a();
        if (!a2.b() || a3 == null) {
            this.c = false;
            TbsLog.e("X5CoreEngine", "init", "SDKEngine tbs not available!");
            sb.append("SDKEngine tbs not available_");
        } else if (!this.d) {
            TbsLog.i("X5CoreEngine", "init", "#3-1# X5CoreWizard start to load dex and so");
            x xVar = new x(a3.c());
            this.b = xVar;
            try {
                boolean a4 = xVar.a();
                this.c = a4;
                if (!a4) {
                    sb.append("can not use X5 by x5corewizard return false");
                }
            } catch (NoSuchMethodException unused) {
                this.c = true;
                sb.append("NoSuchMethodException");
            } catch (Throwable th3) {
                th = th3;
                this.c = false;
                sb.append("can not use x5 by x5corewizard throwable " + Log.getStackTraceString(th));
            }
            th = null;
            sb.append("mCanUseX5 is " + this.c);
            if (this.c) {
                CookieManager.getInstance().a();
            }
            TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
            com.tencent.smtt.utils.s.a("19is" + this.c);
            if (this.c) {
                TbsLog.e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (a2.b() && a3 != null && th == null) {
                    DexLoader c = a3.c();
                    Object invokeStaticMethod = c != null ? c.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]) : null;
                    if (invokeStaticMethod instanceof Throwable) {
                        sb.append("#" + th2.getMessage() + "; cause: " + th2.getCause() + "; th: " + ((Throwable) invokeStaticMethod));
                    }
                    if (invokeStaticMethod instanceof String) {
                        sb.append("failure detail: " + invokeStaticMethod);
                    }
                    if (sb.toString().contains("isPreloadX5Disabled:-10000")) {
                        TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, new Throwable("Core Crash, details: " + sb.toString()));
                        str = "X5CoreEngine";
                        str2 = "[LoadError] Core Crash, details: " + sb.toString();
                    } else {
                        TbsCoreLoadStat.getInstance().a(context, 407, new Throwable("Failed in Core, details: " + sb.toString()));
                        str = "X5CoreEngine";
                        str2 = "[LoadError] Failed in Core, details: " + sb.toString();
                    }
                } else if (a2.b()) {
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, new Throwable("mCanUseX5=false, available true, reason: " + sb.toString()));
                    str = "X5CoreEngine";
                    str2 = "[LoadError] details: " + sb.toString();
                } else {
                    TbsCoreLoadStat.getInstance().a(context, 410, new Throwable());
                    str = "X5CoreEngine";
                    str2 = "[LoadError] mCanUseX5=false, available=false";
                }
                TbsLog.e(str, "init", str2);
            } else {
                TbsLog.i("X5CoreEngine", "init", "#5# sTbsCoreLoadFileLock is " + e);
                if (e == null) {
                    b(context);
                }
            }
            this.d = true;
        }
        th = null;
        TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
        com.tencent.smtt.utils.s.a("19is" + this.c);
        if (this.c) {
        }
        this.d = true;
    }

    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (w.class) {
            if (e == null) {
                FileLock d = FileUtil.d(context);
                e = d;
                if (d == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + e;
                }
                TbsLog.i(str, str2);
            }
        }
        return e;
    }

    public boolean b() {
        if (QbSdk.a) {
            return false;
        }
        return this.c;
    }

    public x c() {
        if (QbSdk.a) {
            return null;
        }
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.d;
    }
}