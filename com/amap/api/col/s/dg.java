package com.amap.api.col.s;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.col.s.cu;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONObject;

/* compiled from: LogEngine.java */
public final class dg {
    public static void a(String str, byte[] bArr, df dfVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        cu cuVar;
        OutputStream outputStream = null;
        try {
            if (a(dfVar.a, str)) {
                return;
            }
            File file = new File(dfVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            cuVar = cu.a(file, dfVar.b);
            try {
                cuVar.a(dfVar.d);
                byte[] b = dfVar.e.b(bArr);
                cu.a b2 = cuVar.b(str);
                outputStream = b2.a();
                outputStream.write(b);
                b2.b();
                cuVar.b();
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (cuVar != null) {
                    try {
                        cuVar.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                if (cuVar != null) {
                    try {
                        cuVar.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            cuVar = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
        r10.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(df dfVar) {
        cu cuVar = null;
        try {
            try {
                if (dfVar.f.c()) {
                    dfVar.f.a(true);
                    cu a = cu.a(new File(dfVar.a), dfVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] a2 = a(a, dfVar, arrayList);
                        if (a2 != null && a2.length != 0) {
                            ci ciVar = new ci(a2, dfVar.c);
                            cx.a();
                            JSONObject jSONObject = new JSONObject(new String(cx.a(ciVar).a));
                            if (jSONObject.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE) == 1) {
                                if (dfVar.f != null && a2 != null) {
                                    dfVar.f.a(a2.length);
                                }
                                if (dfVar.f.b() < Integer.MAX_VALUE) {
                                    a(a, arrayList);
                                } else {
                                    a.c();
                                }
                                return a2.length;
                            }
                            cuVar = a;
                        }
                        return -1;
                    } catch (Throwable th) {
                        th = th;
                        cuVar = a;
                        try {
                            cj.c(th, "leg", "uts");
                            if (cuVar != null) {
                                cuVar.close();
                            }
                            return -1;
                        } catch (Throwable th2) {
                            if (cuVar != null) {
                                try {
                                    cuVar.close();
                                } catch (Throwable th3) {
                                    th3.printStackTrace();
                                }
                            }
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        } catch (Throwable th5) {
            th = th5;
        }
        if (cuVar != null) {
            cuVar.close();
        }
        return -1;
    }

    private static byte[] a(cu cuVar, df dfVar, List<String> list) {
        String[] list2;
        try {
            File a = cuVar.a();
            if (a != null && a.exists()) {
                int i = 0;
                for (String str : a.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a2 = dl.a(cuVar, str2);
                        i += a2.length;
                        list.add(str2);
                        if (i > dfVar.f.b()) {
                            break;
                        }
                        dfVar.g.b(a2);
                    }
                }
                if (i <= 0) {
                    return null;
                }
                return dfVar.g.a();
            }
        } catch (Throwable th) {
            cj.c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    private static void a(cu cuVar, List<String> list) {
        if (cuVar != null) {
            try {
                for (String str : list) {
                    cuVar.c(str);
                }
                cuVar.close();
            } catch (Throwable th) {
                cj.c(th, "ofm", "dlo");
            }
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            cj.c(th, "leg", "fet");
            return false;
        }
    }
}