package com.loc;

import com.heytap.mcssdk.constant.IntentConstant;
import com.loc.bd;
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
public final class bo {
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
    public static int a(bn bnVar) {
        bd bdVar = null;
        try {
            try {
                if (bnVar.f.c()) {
                    bnVar.f.a(true);
                    bd a = bd.a(new File(bnVar.a), bnVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] a2 = a(a, bnVar, arrayList);
                        if (a2 != null && a2.length != 0) {
                            am amVar = new am(a2, bnVar.c);
                            bg.a();
                            JSONObject jSONObject = new JSONObject(new String(bg.a(amVar).a));
                            if (jSONObject.has(IntentConstant.CODE) && jSONObject.getInt(IntentConstant.CODE) == 1) {
                                if (bnVar.f != null && a2 != null) {
                                    bnVar.f.a(a2.length);
                                }
                                if (bnVar.f.b() < Integer.MAX_VALUE) {
                                    a(a, arrayList);
                                } else {
                                    a.d();
                                }
                                return a2.length;
                            }
                            bdVar = a;
                        }
                        return -1;
                    } catch (Throwable th) {
                        th = th;
                        bdVar = a;
                        try {
                            an.b(th, "leg", "uts");
                            if (bdVar != null) {
                                bdVar.close();
                            }
                            return -1;
                        } catch (Throwable th2) {
                            if (bdVar != null) {
                                try {
                                    bdVar.close();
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
        if (bdVar != null) {
            bdVar.close();
        }
        return -1;
    }

    private static void a(bd bdVar, List<String> list) {
        if (bdVar != null) {
            try {
                for (String str : list) {
                    bdVar.c(str);
                }
                bdVar.close();
            } catch (Throwable th) {
                an.b(th, "ofm", "dlo");
            }
        }
    }

    public static void a(String str, byte[] bArr, bn bnVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        bd bdVar;
        OutputStream outputStream = null;
        try {
            if (a(bnVar.a, str)) {
                return;
            }
            File file = new File(bnVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            bdVar = bd.a(file, bnVar.b);
            try {
                bdVar.a(bnVar.d);
                byte[] b = bnVar.e.b(bArr);
                bd.a b2 = bdVar.b(str);
                outputStream = b2.a();
                outputStream.write(b);
                b2.b();
                bdVar.c();
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (bdVar != null) {
                    try {
                        bdVar.close();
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
                if (bdVar != null) {
                    try {
                        bdVar.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            bdVar = null;
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            an.b(th, "leg", "fet");
            return false;
        }
    }

    private static byte[] a(bd bdVar, bn bnVar, List<String> list) {
        String[] list2;
        try {
            File b = bdVar.b();
            if (b != null && b.exists()) {
                int i = 0;
                for (String str : b.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a = bt.a(bdVar, str2);
                        i += a.length;
                        list.add(str2);
                        if (i > bnVar.f.b()) {
                            break;
                        }
                        bnVar.g.b(a);
                    }
                }
                if (i <= 0) {
                    return null;
                }
                return bnVar.g.a();
            }
        } catch (Throwable th) {
            an.b(th, "leg", "gCo");
        }
        return new byte[0];
    }
}