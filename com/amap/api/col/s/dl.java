package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.cu;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* compiled from: Utils.java */
public final class dl {
    public static void a(Context context, df dfVar, String str, int i, int i2, String str2) {
        dfVar.a = ch.c(context, str);
        dfVar.d = i;
        dfVar.b = i2;
        dfVar.c = str2;
    }

    public static df a(WeakReference<df> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new df());
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(cu cuVar, String str) {
        cu.b bVar;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            bVar = cuVar.a(str);
            if (bVar == null) {
                if (bVar != null) {
                    try {
                        bVar.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return bArr;
            }
            try {
                InputStream a = bVar.a();
                if (a == null) {
                    if (a != null) {
                        try {
                            a.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    return bArr;
                }
                bArr = new byte[a.available()];
                a.read(bArr);
                if (a != null) {
                    try {
                        a.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                if (bVar != null) {
                    try {
                        bVar.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                return bArr;
            } catch (Throwable th6) {
                th = th6;
                try {
                    cj.c(th, "sui", "rdS");
                    return bArr;
                } finally {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th9) {
            th = th9;
            bVar = null;
        }
    }

    public static String a() {
        return bu.a(System.currentTimeMillis());
    }

    public static String a(Context context, bt btVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String f = bm.f(context);
            sb.append("\"sim\":\"");
            sb.append(f);
            sb.append("\",\"sdkversion\":\"");
            sb.append(btVar.d());
            sb.append("\",\"product\":\"");
            sb.append(btVar.b());
            sb.append("\",\"ed\":\"");
            sb.append(btVar.e());
            sb.append("\",\"nt\":\"");
            sb.append(bm.d(context));
            sb.append("\",\"np\":\"");
            sb.append(bm.b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(bm.c(context));
            sb.append("\",\"ant\":\"");
            sb.append(bm.e(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String a(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}