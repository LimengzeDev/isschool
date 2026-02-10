package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: Access modifiers changed from: package-private */
public class g {
    static int a = 0;
    static boolean b = false;
    private static g e = null;
    private static int h = 0;
    private static int j = 3;
    private static String l;
    private u c = null;
    private u d = null;
    private boolean f = false;
    private boolean g = false;
    private String i = "";
    private File k = null;

    private g() {
    }

    public static g a(boolean z) {
        if (e == null && z) {
            synchronized (g.class) {
                if (e == null) {
                    e = new g();
                }
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i) {
        h = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(int i) {
        FileOutputStream fileOutputStream;
        IOException e2;
        FileNotFoundException e3;
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(l, valueOf);
        try {
            fileOutputStream = new FileOutputStream(new File(this.k, "count.prop"));
        } catch (FileNotFoundException e4) {
            fileOutputStream = null;
            e3 = e4;
        } catch (IOException e5) {
            fileOutputStream = null;
            e2 = e5;
        }
        try {
            properties.store(fileOutputStream, (String) null);
        } catch (FileNotFoundException e6) {
            e3 = e6;
            e3.printStackTrace();
            if (fileOutputStream != null) {
            }
        } catch (IOException e7) {
            e2 = e7;
            e2.printStackTrace();
            if (fileOutputStream != null) {
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int d() {
        return h;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0054: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:27:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int j() {
        BufferedInputStream bufferedInputStream;
        Exception e2;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            try {
                File file = new File(this.k, "count.prop");
                if (file.exists()) {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        int intValue = Integer.valueOf(properties.getProperty(l, "1")).intValue();
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return intValue;
                    } catch (Exception e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        return 0;
                    }
                }
                return 0;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream3 = bufferedInputStream2;
                if (bufferedInputStream3 != null) {
                    try {
                        bufferedInputStream3.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            bufferedInputStream = null;
            e2 = e7;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedInputStream3 != null) {
            }
            throw th;
        }
    }

    public u a() {
        if (this.f) {
            return this.c;
        }
        return null;
    }

    public synchronized void a(Context context, boolean z, boolean z2) {
        TbsLog.initIfNeed(context);
        a++;
        TbsLog.i("SDKEngine", "init", "#1# context: " + context + ", mInitCount: " + a);
        o.a().b(context, a == 1);
        o.a().j(context);
        boolean a2 = QbSdk.a(context, z, z2);
        TbsLog.i("SDKEngine", "init", "#2# canLoadX5 is " + a2);
        if (a2) {
            if (this.f) {
                return;
            }
            TbsLog.i("SDKEngine", "init", "#3# start to load tbs");
            File p = o.a().p(context);
            Context applicationContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
            if (p == null) {
                this.f = false;
                this.i = "false03";
                TbsCoreLoadStat.getInstance().a(context, 312, new Throwable());
                QbSdk.a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                return;
            }
            String[] dexLoaderFileList = QbSdk.getDexLoaderFileList(context, applicationContext, p.getAbsolutePath());
            for (int i = 0; i < dexLoaderFileList.length; i++) {
                TbsLog.i("SDKEngine", "dexLoaderFileList[" + i + "]: " + dexLoaderFileList[i]);
            }
            String absolutePath = p.getAbsolutePath();
            TbsLog.i("SDKEngine", "init", "#4# optDir is " + absolutePath);
            u uVar = this.d;
            if (uVar != null) {
                this.c = uVar;
                uVar.a(context, applicationContext, p.getAbsolutePath(), absolutePath, dexLoaderFileList, QbSdk.d);
            } else {
                this.c = new u(context, applicationContext, p.getAbsolutePath(), absolutePath, dexLoaderFileList, QbSdk.d);
            }
            this.f = true;
            this.i = "true01";
        } else if (!QbSdk.a || !this.f) {
            this.f = false;
            this.i = "false05";
            TbsLog.e("SDKEngine", "init", "[LoadError] check log upon for details");
        }
        d.a().a(context);
        this.k = o.r(context);
        this.g = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        l = str;
    }

    public boolean b() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(boolean z) {
        b = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u c() {
        return this.c;
    }

    public String e() {
        return (this.c == null || QbSdk.a) ? "system webview get nothing..." : this.c.a();
    }

    public String f() {
        return (this.c == null || QbSdk.a) ? "system webview get nothing..." : this.c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        if (b) {
            if (l == null) {
                return false;
            }
            int j2 = j();
            if (j2 == 0) {
                b(1);
            } else {
                int i = j2 + 1;
                if (i > j) {
                    return false;
                }
                b(i);
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h() {
        return this.g;
    }

    public boolean i() {
        return QbSdk.useSoftWare();
    }
}