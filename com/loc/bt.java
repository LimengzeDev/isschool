package com.loc;

import android.content.Context;
import com.loc.bd;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* compiled from: Utils.java */
public final class bt {
    public static bn a(WeakReference<bn> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new bn());
        }
        return weakReference.get();
    }

    public static String a() {
        return x.a(System.currentTimeMillis());
    }

    public static String a(Context context, w wVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String f = o.f(context);
            sb.append("\"sim\":\"");
            sb.append(f);
            sb.append("\",\"sdkversion\":\"");
            sb.append(wVar.c());
            sb.append("\",\"product\":\"");
            sb.append(wVar.a());
            sb.append("\",\"ed\":\"");
            sb.append(wVar.d());
            sb.append("\",\"nt\":\"");
            sb.append(o.d(context));
            sb.append("\",\"np\":\"");
            sb.append(o.b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(o.c(context));
            sb.append("\",\"ant\":\"");
            sb.append(o.e(context));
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

    public static void a(Context context, bn bnVar, String str, int i, int i2, String str2) {
        bnVar.a = al.c(context, str);
        bnVar.d = i;
        bnVar.b = i2;
        bnVar.c = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(bd bdVar, String str) {
        bd.b bVar;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            bVar = bdVar.a(str);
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
                    an.b(th, "sui", "rdS");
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
}