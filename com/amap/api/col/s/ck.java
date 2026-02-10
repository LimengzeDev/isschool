package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ErrorLogManager.java */
public class ck {
    private static WeakReference<df> a = null;
    private static boolean b = true;
    private static WeakReference<dy> c = null;
    private static WeakReference<dy> d = null;
    private static String[] e = new String[10];
    private static int f = 0;
    private static boolean g = false;
    private static int h;
    private static bt i;

    private static boolean a(bt btVar) {
        return btVar != null && btVar.f();
    }

    private static void a(Context context, bt btVar, int i2, String str, String str2) {
        String str3;
        String a2 = dl.a();
        String a3 = dl.a(context, btVar);
        bi.a(context);
        String a4 = dl.a(a3, a2, i2, str, str2);
        if (a4 == null || "".equals(a4)) {
            return;
        }
        String b2 = bq.b(str2);
        if (i2 == 1) {
            str3 = ch.b;
        } else if (i2 == 2) {
            str3 = ch.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = ch.c;
        }
        String str4 = str3;
        df a5 = dl.a(a);
        dl.a(context, a5, str4, 1000, 4096000, "1");
        if (a5.e == null) {
            a5.e = new co(new cp(new cr(new cs())));
        }
        try {
            dg.a(b2, bu.a(a4.replaceAll("\n", "<br/>")), a5);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        String a2;
        bt btVar;
        List<bt> a3 = ch.a();
        if (a3 == null || a3.size() == 0 || (a2 = a(a3)) == null || "".equals(a2) || (btVar = i) == null) {
            return;
        }
        a(context, btVar, 2, "ANR", a2);
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String a2 = bu.a(th);
        bt a3 = a(a2);
        if (a(a3)) {
            String replaceAll = a2.replaceAll("\n", "<br/>");
            String th2 = th.toString();
            if (th2 == null || "".equals(th2)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(replaceAll);
            a(context, a3, i2, th2, sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(bt btVar, Context context, String str, String str2) {
        if (!a(btVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, btVar, 1, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context) {
        dw dwVar = new dw(b);
        b = false;
        a(context, dwVar, ch.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context) {
        WeakReference<dy> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new dx(context, 3600000, "hKey", new dz(context)));
        }
        a(context, c.get(), ch.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Context context) {
        WeakReference<dy> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new dx(context, 3600000, "gKey", new dz(context)));
        }
        a(context, d.get(), ch.b);
    }

    private static void a(final Context context, final dy dyVar, final String str) {
        eb.a().b(new ec() { // from class: com.amap.api.col.s.ck.1
            @Override // com.amap.api.col.s.ec
            public final void a() {
                try {
                    synchronized (ck.class) {
                        df a2 = dl.a(ck.a);
                        dl.a(context, a2, str, 1000, 4096000, "1");
                        a2.f = dyVar;
                        if (a2.g == null) {
                            a2.g = new dp(new Cdo(context, new dt(), new cp(new cr(new cs())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", bi.f(context), bm.r(context), bm.q(context), bi.c(context), Build.MODEL, bi.b(context), bi.d(context), Build.VERSION.RELEASE));
                        }
                        a2.h = 3600000;
                        dg.a(a2);
                    }
                } catch (Throwable th) {
                    cj.c(th, "lg", "pul");
                }
            }
        });
    }

    private static bt a(String str) {
        List<bt> a2 = ch.a();
        if (a2 == null) {
            a2 = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (bt btVar : a2) {
                if (ch.a(btVar.g(), str)) {
                    return btVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return bu.a();
                } catch (bh e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    bt b2 = bu.b();
                    b2.a();
                    return b2;
                } catch (bh e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00b1 -> B:104:0x00f7). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(List<bt> list) {
        cv cvVar;
        FileInputStream fileInputStream;
        File file;
        int available;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                cj.c(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            cvVar = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            cvVar = null;
            fileInputStream = null;
        }
        if (file.exists()) {
            fileInputStream = new FileInputStream(file);
            try {
                if (fileInputStream.available() > 1024000) {
                    fileInputStream.skip(available - 1024000);
                }
                cvVar = new cv(fileInputStream, cu.b);
                boolean z = false;
                while (true) {
                    try {
                        String trim = cvVar.a().trim();
                        if (trim.contains("pid")) {
                            while (!trim.startsWith("\"main\"")) {
                                trim = cvVar.a();
                            }
                            z = true;
                        }
                        if (!trim.equals("") || !z) {
                            if (z) {
                                try {
                                    if (f > 9) {
                                        f = 0;
                                    }
                                    String[] strArr = e;
                                    int i2 = f;
                                    strArr[i2] = trim;
                                    f = i2 + 1;
                                } catch (Throwable th3) {
                                    cj.c(th3, "alg", "aDa");
                                }
                                int i3 = h;
                                if (i3 == 5) {
                                    break;
                                } else if (g) {
                                    h = i3 + 1;
                                } else {
                                    Iterator<bt> it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            bt next = it.next();
                                            boolean b2 = ch.b(next.g(), trim);
                                            g = b2;
                                            if (b2) {
                                                i = next;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (EOFException unused2) {
                    } catch (FileNotFoundException unused3) {
                        if (cvVar != null) {
                            try {
                                cvVar.close();
                            } catch (Throwable th4) {
                                cj.c(th4, "alg", "getA");
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (g) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            cj.c(th, "alg", "getA");
                            if (cvVar != null) {
                                try {
                                    cvVar.close();
                                } catch (Throwable th6) {
                                    cj.c(th6, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (g) {
                            }
                        } catch (Throwable th7) {
                            if (cvVar != null) {
                                try {
                                    cvVar.close();
                                } catch (Throwable th8) {
                                    cj.c(th8, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th9) {
                                    cj.c(th9, "alg", "getA");
                                }
                            }
                            throw th7;
                        }
                    }
                }
                try {
                    cvVar.close();
                } catch (Throwable th10) {
                    cj.c(th10, "alg", "getA");
                }
                fileInputStream.close();
                break;
            } catch (FileNotFoundException unused4) {
                cvVar = null;
            } catch (Throwable th11) {
                th = th11;
                cvVar = null;
            }
            if (g) {
                return b();
            }
            return null;
        }
        return null;
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10 && i2 <= 9; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            cj.c(th, "alg", "gLI");
        }
        return sb.toString();
    }
}