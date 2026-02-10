package com.loc;

import android.content.Context;
import android.database.Cursor;
import android.net.Proxy;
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
public final class v {
    private static String a() {
        String str;
        try {
            str = Proxy.getDefaultHost();
        } catch (Throwable th) {
            an.b(th, "pu", "gdh");
            str = null;
        }
        return str == null ? "null" : str;
    }

    private static String a(String str) {
        return x.c(str);
    }

    public static java.net.Proxy a(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 11 ? a(context, new URI("http://restsdk.amap.com")) : b(context);
        } catch (Throwable th) {
            an.b(th, "pu", "gp");
            return null;
        }
    }

    private static java.net.Proxy a(Context context, URI uri) {
        java.net.Proxy proxy;
        if (c(context)) {
            try {
                List<java.net.Proxy> select = ProxySelector.getDefault().select(uri);
                if (select == null || select.isEmpty() || (proxy = select.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                an.b(th, "pu", "gpsc");
            }
        }
        return null;
    }

    private static int b() {
        try {
            return android.net.Proxy.getDefaultPort();
        } catch (Throwable th) {
            an.b(th, "pu", "gdp");
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        if (r10 == (-1)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
        r18 = 80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
        r18 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ab, code lost:
        if (r10 == (-1)) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159 A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #9 {all -> 0x0155, blocks: (B:107:0x014a, B:114:0x0159), top: B:129:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef A[Catch: all -> 0x016e, TryCatch #2 {all -> 0x016e, blocks: (B:65:0x00ca, B:74:0x00e4, B:76:0x00ef, B:78:0x0103, B:80:0x0109, B:85:0x0115, B:88:0x011c, B:90:0x0122, B:92:0x0128, B:97:0x0134), top: B:128:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013b  */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.ContentResolver, android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static java.net.Proxy b(Context context) {
        Cursor cursor;
        int i;
        String q;
        int i2;
        boolean z;
        boolean z2;
        int b;
        boolean z3;
        boolean z4;
        if (c(context)) {
            Uri parse = Uri.parse("content://telephony/carriers/preferapn");
            ?? contentResolver = context.getContentResolver();
            String str = null;
            boolean z5 = false;
            try {
                try {
                    cursor = contentResolver.query(parse, null, null, null, null);
                } catch (Throwable th) {
                    if (contentResolver != 0) {
                        try {
                            contentResolver.close();
                        } catch (Throwable th2) {
                            an.b(th2, "pu", "gPx2");
                        }
                    }
                    throw th;
                }
            } catch (SecurityException e) {
                e = e;
                cursor = null;
                str = null;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
                str = null;
            }
            if (cursor != null) {
                try {
                } catch (SecurityException e2) {
                    e = e2;
                    str = null;
                    i = -1;
                    an.b(e, "pu", "ghp");
                    q = o.q(context);
                    if (q != null) {
                    }
                    if (cursor != null) {
                    }
                    i = i2;
                    if (str != null) {
                    }
                    if (z5) {
                    }
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    str = null;
                    i = -1;
                    an.b(th, "pu", "gPx1");
                    th.printStackTrace();
                    if (cursor != null) {
                    }
                    if (str != null) {
                    }
                    if (z5) {
                    }
                    return null;
                }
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
                                    z4 = false;
                                } else {
                                    str = a;
                                    z4 = true;
                                }
                                if (!z4) {
                                    str = a("QMTAuMC4wLjIwMA==");
                                }
                            } else if (string != null && string.contains("wap")) {
                                String a2 = a();
                                b = b();
                                if (TextUtils.isEmpty(a2) || a2.equals("null")) {
                                    str = null;
                                    z3 = false;
                                } else {
                                    str = a2;
                                    z3 = true;
                                }
                                if (!z3) {
                                    str = a("QMTAuMC4wLjE3Mg==");
                                }
                            }
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable th5) {
                                    an.b(th5, "pu", "gPx2");
                                }
                            }
                            i = r18;
                        } catch (SecurityException e3) {
                            e = e3;
                            an.b(e, "pu", "ghp");
                            q = o.q(context);
                            if (q != null) {
                                String lowerCase = q.toLowerCase(Locale.US);
                                String a3 = a();
                                i2 = b();
                                if (lowerCase.indexOf("ctwap") != -1) {
                                    if (TextUtils.isEmpty(a3) || a3.equals("null")) {
                                        z2 = false;
                                    } else {
                                        str = a3;
                                        z2 = true;
                                    }
                                    if (!z2) {
                                        str = a("QMTAuMC4wLjIwMA==");
                                    }
                                    if (i2 == -1) {
                                        i2 = 80;
                                    }
                                } else if (lowerCase.indexOf("wap") != -1) {
                                    if (TextUtils.isEmpty(a3) || a3.equals("null")) {
                                        z = false;
                                    } else {
                                        str = a3;
                                        z = true;
                                    }
                                    if (!z) {
                                        str = a("QMTAuMC4wLjE3Mg==");
                                    }
                                    i2 = 80;
                                }
                            } else {
                                i2 = i;
                            }
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable th6) {
                                    an.b(th6, "pu", "gPx2");
                                }
                            }
                            i = i2;
                            if (str != null) {
                            }
                            if (z5) {
                            }
                            return null;
                        } catch (Throwable th7) {
                            th = th7;
                            an.b(th, "pu", "gPx1");
                            th.printStackTrace();
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable th8) {
                                    an.b(th8, "pu", "gPx2");
                                }
                            }
                            if (str != null) {
                            }
                            if (z5) {
                            }
                            return null;
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        str = null;
                        an.b(e, "pu", "ghp");
                        q = o.q(context);
                        if (q != null) {
                        }
                        if (cursor != null) {
                        }
                        i = i2;
                        if (str != null) {
                        }
                        if (z5) {
                        }
                        return null;
                    } catch (Throwable th9) {
                        th = th9;
                        str = null;
                        an.b(th, "pu", "gPx1");
                        th.printStackTrace();
                        if (cursor != null) {
                        }
                        if (str != null) {
                        }
                        if (z5) {
                        }
                        return null;
                    }
                    if (str != null) {
                        try {
                            if (str.length() > 0 && i != -1) {
                                z5 = true;
                            }
                        } catch (Throwable th10) {
                            ak.a(th10, "pu", "gp2");
                            th10.printStackTrace();
                        }
                    }
                    if (z5) {
                        return new java.net.Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i));
                    }
                }
            }
            str = null;
            int i3 = -1;
            if (cursor != null) {
            }
            i = i3;
            if (str != null) {
            }
            if (z5) {
            }
        }
        return null;
    }

    private static boolean c(Context context) {
        return o.o(context) == 0;
    }
}