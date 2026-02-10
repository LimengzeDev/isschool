package com.amap.api.mapcore2d;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;
import java.util.Locale;

/* compiled from: ProxyUtil.java */
public class cy {
    public static Proxy a(Context context) {
        Proxy b;
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                b = a(context, new URI("http://restapi.amap.com"));
            } else {
                b = b(context);
            }
            return b;
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gp");
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
        if (r10 == (-1)) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
        r17 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ab, code lost:
        if (r10 == (-1)) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #11 {all -> 0x015a, blocks: (B:107:0x0148, B:109:0x014e), top: B:129:0x0148 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee A[Catch: all -> 0x0164, TryCatch #1 {all -> 0x0164, blocks: (B:66:0x00c9, B:75:0x00e3, B:77:0x00ee, B:79:0x0102, B:81:0x0108, B:86:0x0114, B:89:0x011b, B:91:0x0121, B:93:0x0127, B:98:0x0133), top: B:124:0x002a }] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.ContentResolver, android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Proxy b(Context context) {
        Cursor cursor;
        int i;
        String t;
        Throwable th;
        boolean z;
        int b;
        boolean z2;
        boolean z3;
        if (c(context)) {
            Uri parse = Uri.parse("content://telephony/carriers/preferapn");
            ?? contentResolver = context.getContentResolver();
            String str = null;
            boolean z4 = true;
            int i2 = 80;
            int i3 = -1;
            try {
                try {
                    cursor = contentResolver.query(parse, null, null, null, null);
                    if (cursor != null) {
                        try {
                            if (cursor.moveToFirst()) {
                                String string = cursor.getString(cursor.getColumnIndex("apn"));
                                i = parse;
                                if (string != null) {
                                    Locale locale = Locale.US;
                                    string = string.toLowerCase(locale);
                                    i = locale;
                                }
                                try {
                                    try {
                                        if (string != null && string.contains("ctwap")) {
                                            String a = a();
                                            b = b();
                                            if (TextUtils.isEmpty(a) || a.equals("null")) {
                                                str = null;
                                                z3 = false;
                                            } else {
                                                str = a;
                                                z3 = true;
                                            }
                                            if (!z3) {
                                                str = a("QMTAuMC4wLjIwMA==");
                                            }
                                        } else if (string != null && string.contains("wap")) {
                                            String a2 = a();
                                            b = b();
                                            if (TextUtils.isEmpty(a2) || a2.equals("null")) {
                                                str = null;
                                                z2 = false;
                                            } else {
                                                str = a2;
                                                z2 = true;
                                            }
                                            if (!z2) {
                                                str = a("QMTAuMC4wLjE3Mg==");
                                            }
                                        }
                                    } catch (SecurityException e) {
                                        e = e;
                                        str = null;
                                        Cdo.c(e, "pu", "ghp");
                                        t = cu.t(context);
                                        if (t != null) {
                                            String lowerCase = t.toLowerCase(Locale.US);
                                            String a3 = a();
                                            int b2 = b();
                                            if (lowerCase.indexOf("ctwap") != -1) {
                                                if (TextUtils.isEmpty(a3) || a3.equals("null")) {
                                                    z4 = false;
                                                } else {
                                                    str = a3;
                                                }
                                                if (!z4) {
                                                    str = a("QMTAuMC4wLjIwMA==");
                                                }
                                                if (b2 == -1) {
                                                }
                                                i2 = b2;
                                            } else {
                                                if (lowerCase.indexOf("wap") != -1) {
                                                    if (TextUtils.isEmpty(a3) || a3.equals("null")) {
                                                        z = false;
                                                    } else {
                                                        str = a3;
                                                        z = true;
                                                    }
                                                    if (!z) {
                                                        str = a("QMTAuMC4wLjE3Mg==");
                                                    }
                                                }
                                                i2 = b2;
                                            }
                                            i3 = i2;
                                            if (a(str, i3)) {
                                            }
                                            return null;
                                        }
                                        i2 = i;
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                Cdo.c(th, "pu", "gPx2");
                                                i3 = i2;
                                                if (a(str, i3)) {
                                                }
                                                return null;
                                            }
                                        }
                                        i3 = i2;
                                        if (a(str, i3)) {
                                        }
                                        return null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str = null;
                                        i3 = i;
                                        Cdo.c(th, "pu", "gPx1");
                                        th.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Throwable th4) {
                                                Cdo.c(th4, "pu", "gPx2");
                                            }
                                        }
                                        if (a(str, i3)) {
                                        }
                                        return null;
                                    }
                                } catch (SecurityException e2) {
                                    e = e2;
                                    Cdo.c(e, "pu", "ghp");
                                    t = cu.t(context);
                                    if (t != null) {
                                    }
                                    if (cursor != null) {
                                    }
                                    i3 = i2;
                                    if (a(str, i3)) {
                                    }
                                    return null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i3 = i;
                                    Cdo.c(th, "pu", "gPx1");
                                    th.printStackTrace();
                                    if (cursor != null) {
                                    }
                                    if (a(str, i3)) {
                                    }
                                    return null;
                                }
                            }
                        } catch (SecurityException e3) {
                            e = e3;
                            str = null;
                            i = -1;
                            Cdo.c(e, "pu", "ghp");
                            t = cu.t(context);
                            if (t != null) {
                            }
                            if (cursor != null) {
                            }
                            i3 = i2;
                            if (a(str, i3)) {
                            }
                            return null;
                        } catch (Throwable th6) {
                            th = th6;
                            str = null;
                        }
                    }
                    str = null;
                    i2 = -1;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th7) {
                            th = th7;
                            Cdo.c(th, "pu", "gPx2");
                            i3 = i2;
                            if (a(str, i3)) {
                            }
                            return null;
                        }
                    }
                } catch (Throwable th8) {
                    if (contentResolver != 0) {
                        try {
                            contentResolver.close();
                        } catch (Throwable th9) {
                            Cdo.c(th9, "pu", "gPx2");
                        }
                    }
                    throw th8;
                }
            } catch (SecurityException e4) {
                e = e4;
                cursor = null;
                str = null;
            } catch (Throwable th10) {
                th = th10;
                cursor = null;
                str = null;
            }
            i3 = i2;
            try {
                if (a(str, i3)) {
                    return new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i3));
                }
            } catch (Throwable th11) {
                dl.a(th11, "pu", "gp2");
                th11.printStackTrace();
            }
        }
        return null;
    }

    public static String a(String str) {
        return db.c(str);
    }

    private static boolean a(String str, int i) {
        return (str == null || str.length() <= 0 || i == -1) ? false : true;
    }

    private static String a() {
        String str;
        try {
            str = android.net.Proxy.getDefaultHost();
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gdh");
            str = null;
        }
        return str == null ? "null" : str;
    }

    private static Proxy a(Context context, URI uri) {
        Proxy proxy;
        if (c(context)) {
            try {
                List<Proxy> select = ProxySelector.getDefault().select(uri);
                if (select == null || select.isEmpty() || (proxy = select.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                Cdo.c(th, "pu", "gpsc");
            }
        }
        return null;
    }

    private static boolean c(Context context) {
        return cu.r(context) == 0;
    }

    private static int b() {
        try {
            return android.net.Proxy.getDefaultPort();
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gdp");
            return -1;
        }
    }
}