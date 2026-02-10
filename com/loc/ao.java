package com.loc;

import android.content.Context;
import android.os.Build;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ErrorLogManager.java */
public class ao {
    private static WeakReference<bn> a = null;
    private static boolean b = true;
    private static WeakReference<cg> c = null;
    private static WeakReference<cg> d = null;
    private static String[] e = new String[10];
    private static int f = 0;
    private static boolean g = false;
    private static int h;
    private static w i;

    private static w a(String str) {
        List<w> a2 = al.a();
        if (a2 == null) {
            a2 = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (w wVar : a2) {
                if (al.a(wVar.f(), str)) {
                    return wVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return x.a();
                } catch (k e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    w b2 = x.b();
                    b2.a(true);
                    return b2;
                } catch (k e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00b0 -> B:104:0x00f6). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(List<w> list) {
        be beVar;
        FileInputStream fileInputStream;
        File file;
        int available;
        try {
            try {
                file = new File("/data/anr/traces.txt");
            } catch (Throwable th) {
                an.b(th, "alg", "getA");
            }
        } catch (FileNotFoundException unused) {
            beVar = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            beVar = null;
            fileInputStream = null;
        }
        if (file.exists()) {
            fileInputStream = new FileInputStream(file);
            try {
                if (fileInputStream.available() > 1024000) {
                    fileInputStream.skip(available - 1024000);
                }
                beVar = new be(fileInputStream, bd.b);
                boolean z = false;
                while (true) {
                    try {
                        String trim = beVar.a().trim();
                        if (trim.contains("pid")) {
                            while (!trim.startsWith("\"main\"")) {
                                trim = beVar.a();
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
                                    an.b(th3, "alg", "aDa");
                                }
                                int i3 = h;
                                if (i3 == 5) {
                                    break;
                                } else if (g) {
                                    h = i3 + 1;
                                } else {
                                    Iterator<w> it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            w next = it.next();
                                            boolean b2 = al.b(next.f(), trim);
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
                        if (beVar != null) {
                            try {
                                beVar.close();
                            } catch (Throwable th4) {
                                an.b(th4, "alg", "getA");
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
                            an.b(th, "alg", "getA");
                            if (beVar != null) {
                                try {
                                    beVar.close();
                                } catch (Throwable th6) {
                                    an.b(th6, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (g) {
                            }
                        } catch (Throwable th7) {
                            if (beVar != null) {
                                try {
                                    beVar.close();
                                } catch (Throwable th8) {
                                    an.b(th8, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th9) {
                                    an.b(th9, "alg", "getA");
                                }
                            }
                            throw th7;
                        }
                    }
                }
                try {
                    beVar.close();
                } catch (Throwable th10) {
                    an.b(th10, "alg", "getA");
                }
                fileInputStream.close();
                break;
            } catch (FileNotFoundException unused4) {
                beVar = null;
            } catch (Throwable th11) {
                th = th11;
                beVar = null;
            }
            if (g) {
                return b();
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        String a2;
        w wVar;
        List<w> a3 = al.a();
        if (a3 == null || a3.size() == 0 || (a2 = a(a3)) == null || "".equals(a2) || (wVar = i) == null) {
            return;
        }
        a(context, wVar, 2, "ANR", a2);
    }

    private static void a(final Context context, final cg cgVar, final String str) {
        cj.a().b(new ck() { // from class: com.loc.ao.1
            @Override // com.loc.ck
            public final void a() {
                try {
                    synchronized (ao.class) {
                        bn a2 = bt.a(ao.a);
                        bt.a(context, a2, str, 1000, 4096000, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                        a2.f = cgVar;
                        if (a2.g == null) {
                            a2.g = new bx(new bw(context, new cb(), new ay(new ba(new bb())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", l.f(context), o.v(context), o.u(context), l.c(context), Build.MODEL, l.b(context), l.d(context), Build.VERSION.RELEASE));
                        }
                        a2.h = 3600000;
                        bo.a(a2);
                    }
                } catch (Throwable th) {
                    an.b(th, "lg", "pul");
                }
            }
        });
    }

    private static void a(Context context, w wVar, int i2, String str, String str2) {
        String str3;
        String a2 = bt.a();
        String a3 = bt.a(context, wVar);
        l.a(context);
        String a4 = bt.a(a3, a2, i2, str, str2);
        if (a4 == null || "".equals(a4)) {
            return;
        }
        String b2 = s.b(str2);
        if (i2 == 1) {
            str3 = al.b;
        } else if (i2 == 2) {
            str3 = al.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = al.c;
        }
        String str4 = str3;
        bn a5 = bt.a(a);
        bt.a(context, a5, str4, 1000, 4096000, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        if (a5.e == null) {
            a5.e = new ax(new ay(new ba(new bb())));
        }
        try {
            bo.a(b2, x.a(a4.replaceAll("\n", "<br/>")), a5);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String a2 = x.a(th);
        w a3 = a(a2);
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
    public static void a(w wVar, Context context, String str, String str2) {
        if (!a(wVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, wVar, 1, str, str2);
    }

    private static boolean a(w wVar) {
        return wVar != null && wVar.e();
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
            an.b(th, "alg", "gLI");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context) {
        ce ceVar = new ce(b);
        b = false;
        a(context, ceVar, al.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context) {
        WeakReference<cg> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new cf(context, 3600000, "hKey", new ch(context)));
        }
        a(context, c.get(), al.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(Context context) {
        WeakReference<cg> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new cf(context, 3600000, "gKey", new ch(context)));
        }
        a(context, d.get(), al.b);
    }
}