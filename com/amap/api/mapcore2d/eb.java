package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.mapcore2d.ee;
import com.amap.api.mapcore2d.eg;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.util.List;

/* compiled from: DexFileManager.java */
public class eb {

    /* compiled from: DexFileManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a {
        public static void a(dt dtVar, ee eeVar, String str) {
            dtVar.a(eeVar, str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static ee a(dt dtVar, String str) {
            List b = dtVar.b(ee.b(str), ee.class);
            if (b == null || b.size() <= 0) {
                return null;
            }
            return (ee) b.get(0);
        }

        public static List<ee> a(dt dtVar, String str, String str2) {
            return dtVar.b(ee.b(str, str2), ee.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return str + ".o";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, String str, String str2) {
        String v = cu.v(context);
        return cx.b(str + str2 + v) + ".jar";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(Context context, String str, String str2) {
        return a(context, a(context, str, str2));
    }

    public static String a(Context context, String str) {
        return a(context) + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "pngex";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, da daVar) {
        try {
            eg.a a2 = eg.b().a(daVar);
            if (a2 != null && a2.a) {
                synchronized (a2) {
                    a2.wait();
                }
            }
            a2.b = true;
            String b = b(context, daVar.a(), daVar.b());
            if (TextUtils.isEmpty(b)) {
                return;
            }
            File file = new File(b);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile == null || !parentFile.exists()) {
                    return;
                }
                c(context, daVar.a(), daVar.b());
                return;
            }
            String a3 = a(context, a(file.getName()));
            DexFile loadDex = DexFile.loadDex(b, a3, 0);
            if (loadDex != null) {
                loadDex.close();
                a(context, file, a3, daVar);
            }
            a2.b = false;
        } catch (Throwable th) {
            eh.a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context, String str) {
        dt dtVar = new dt(context, ed.c());
        List<ee> a2 = a.a(dtVar, str, "copy");
        eh.a(a2);
        if (a2 != null) {
            if (a2.size() > 1) {
                int size = a2.size();
                for (int i = 1; i < size; i++) {
                    c(context, dtVar, a2.get(i).a());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, dt dtVar, String str) {
        c(context, dtVar, a(str));
        c(context, dtVar, str);
    }

    static void c(final Context context, final String str, final String str2) {
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        dt dtVar = new dt(context, ed.c());
                        List<ee> b = dtVar.b(ee.a(str), ee.class);
                        if (b == null || b.size() <= 0) {
                            return;
                        }
                        for (ee eeVar : b) {
                            if (!str2.equalsIgnoreCase(eeVar.d())) {
                                eb.c(context, dtVar, eeVar.a());
                            }
                        }
                    } catch (Throwable th) {
                        eh.a(th, "FileManager", "clearUnSuitableV");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(dt dtVar, Context context, String str) {
        List<ee> a2 = a.a(dtVar, str, "used");
        if (a2 == null || a2.size() <= 0) {
            return;
        }
        for (ee eeVar : a2) {
            if (eeVar != null && eeVar.c().equals(str)) {
                a(context, dtVar, eeVar.a());
                List b = dtVar.b(ee.a(str, eeVar.e()), ee.class);
                if (b != null && b.size() > 0) {
                    ee eeVar2 = (ee) b.get(0);
                    eeVar2.c("errorstatus");
                    a.a(dtVar, eeVar2, ee.b(eeVar2.a()));
                    File file = new File(a(context, eeVar2.a()));
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, dt dtVar, da daVar, String str, String str2) throws Throwable {
        eg.a aVar;
        RandomAccessFile randomAccessFile;
        String a2;
        String a3;
        FileInputStream fileInputStream;
        File file;
        FileInputStream fileInputStream2 = null;
        try {
            a2 = daVar.a();
            aVar = eg.b().a(daVar);
            if (aVar != null) {
                try {
                    if (aVar.a) {
                        synchronized (aVar) {
                            aVar.wait();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = null;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            eh.a(fileInputStream2);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                        try {
                            eh.a(randomAccessFile);
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        if (aVar != null) {
                            try {
                                aVar.b = false;
                            } catch (Throwable unused) {
                            }
                        }
                        throw th2;
                    }
                }
            }
            aVar.b = true;
            a3 = a(context, a2, daVar.b());
            a(context, dtVar, a3);
            fileInputStream = new FileInputStream(new File(str));
            try {
                fileInputStream.read(new byte[32]);
                file = new File(b(context, a2, daVar.b()));
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = null;
            }
        } catch (Throwable th6) {
            th = th6;
            aVar = null;
            randomAccessFile = null;
        }
        try {
            byte[] bArr = new byte[1024];
            int i = 0;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                if (read == 1024) {
                    randomAccessFile.seek(i);
                    randomAccessFile.write(bArr);
                } else {
                    byte[] bArr2 = new byte[read];
                    System.arraycopy(bArr, 0, bArr2, 0, read);
                    randomAccessFile.seek(i);
                    randomAccessFile.write(bArr2);
                }
                i += read;
            }
            ee a4 = new ee.a(a3, cx.a(file.getAbsolutePath()), a2, daVar.b(), str2).a("used").a();
            a.a(dtVar, a4, ee.b(a4.a()));
            try {
                eh.a(fileInputStream);
            } catch (Throwable th7) {
                th7.printStackTrace();
            }
            try {
                eh.a(randomAccessFile);
            } catch (Throwable th8) {
                th8.printStackTrace();
            }
            if (aVar != null) {
                try {
                    aVar.b = false;
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream2 = fileInputStream;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, dt dtVar, da daVar) {
        List b = dtVar.b(ee.b(daVar.a(), "copy"), ee.class);
        String str = null;
        if (b != null && b.size() != 0) {
            eh.a(b);
            for (int i = 0; i < b.size(); i++) {
                ee eeVar = (ee) b.get(i);
                if (eh.a(context, dtVar, eeVar.a(), daVar)) {
                    try {
                        a(context, dtVar, daVar, a(context, eeVar.a()), eeVar.e());
                        str = eeVar.e();
                        break;
                    } catch (Throwable th) {
                        eh.a(th, "FileManager", "loadAvailableD");
                    }
                } else {
                    c(context, dtVar, eeVar.a());
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, File file, da daVar) {
        File parentFile = file.getParentFile();
        if (file.exists() || parentFile == null || !parentFile.exists()) {
            return;
        }
        c(context, daVar.a(), daVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, dt dtVar, String str) {
        File file = new File(a(context, str));
        if (file.exists()) {
            file.delete();
        }
        dtVar.a(ee.b(str), ee.class);
    }

    private static void a(Context context, File file, String str, da daVar) {
        dt dtVar = new dt(context, ed.c());
        ee a2 = a.a(dtVar, file.getName());
        String e = a2 != null ? a2.e() : null;
        File file2 = new File(str);
        if (TextUtils.isEmpty(e) || !file2.exists()) {
            return;
        }
        String a3 = cx.a(str);
        String name = file2.getName();
        a.a(dtVar, new ee.a(name, a3, daVar.a(), daVar.b(), e).a("useod").a(), ee.b(name));
    }
}