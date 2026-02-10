package com.amap.api.mapcore2d;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.mapcore2d.em;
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
public class fb {
    public static void a(String str, byte[] bArr, fa faVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        em emVar;
        OutputStream outputStream = null;
        try {
            if (a(faVar.a, str)) {
                return;
            }
            File file = new File(faVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            emVar = em.a(file, 1, 1, faVar.b);
            try {
                emVar.a(faVar.d);
                byte[] b = faVar.e.b(bArr);
                em.a b2 = emVar.b(str);
                outputStream = b2.a(0);
                outputStream.write(b);
                b2.a();
                emVar.d();
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (emVar != null) {
                    try {
                        emVar.close();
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
                if (emVar != null) {
                    try {
                        emVar.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            emVar = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        r9.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(fa faVar) {
        em emVar = null;
        try {
            try {
                if (faVar.f.c()) {
                    faVar.f.a(true);
                    em a = em.a(new File(faVar.a), 1, 1, faVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] a2 = a(a, faVar, arrayList);
                        if (a2 != null && a2.length != 0) {
                            JSONObject jSONObject = new JSONObject(new String(er.a().b(new dn(a2, faVar.c))));
                            if (jSONObject.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE) == 1) {
                                if (faVar.f != null && a2 != null) {
                                    faVar.f.a(a2.length);
                                }
                                if (faVar.f.b() < Integer.MAX_VALUE) {
                                    a(a, arrayList);
                                } else {
                                    a(a);
                                }
                            } else {
                                emVar = a;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        emVar = a;
                        try {
                            Cdo.c(th, "leg", "uts");
                            if (emVar != null) {
                                emVar.close();
                            }
                            return;
                        } catch (Throwable th2) {
                            if (emVar != null) {
                                try {
                                    emVar.close();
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
                return;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        if (emVar != null) {
            emVar.close();
        }
    }

    private static byte[] a(em emVar, fa faVar, List<String> list) {
        String[] list2;
        try {
            File c = emVar.c();
            if (c != null && c.exists()) {
                int i = 0;
                for (String str : c.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a = fh.a(emVar, str2, false);
                        i += a.length;
                        list.add(str2);
                        if (i > faVar.f.b()) {
                            break;
                        }
                        faVar.g.b(a);
                    }
                }
                return faVar.g.a();
            }
        } catch (Throwable th) {
            Cdo.c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    private static void a(em emVar) {
        if (emVar != null) {
            try {
                emVar.e();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
            }
        }
    }

    private static void a(em emVar, List<String> list) {
        if (emVar != null) {
            try {
                for (String str : list) {
                    emVar.c(str);
                }
                emVar.close();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
            }
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            Cdo.c(th, "leg", "fet");
            return false;
        }
    }
}