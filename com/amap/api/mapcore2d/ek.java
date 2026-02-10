package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.mapcore2d.eb;
import com.amap.api.mapcore2d.ee;
import com.amap.api.mapcore2d.eg;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DynamicLoader.java */
public class ek extends ei {
    private PublicKey i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ek(Context context, da daVar, boolean z) throws Exception {
        super(context, daVar, z);
        this.i = null;
        String b = eb.b(context, daVar.a(), daVar.b());
        String a = eb.a(context);
        b(b, a);
        File file = new File(b);
        if (eg.b().a(this.e).b) {
            throw new Exception("file is downloading");
        }
        if (z) {
            a(b, a + File.separator + eb.a(file.getName()));
            b(context, b, a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002c A[Catch: all -> 0x0073, ClassNotFoundException -> 0x0081, TRY_ENTER, TryCatch #8 {ClassNotFoundException -> 0x0081, blocks: (B:3:0x0001, B:25:0x002c, B:27:0x0030, B:28:0x003b, B:31:0x0042, B:45:0x005e, B:46:0x0063, B:42:0x0054, B:49:0x0066, B:50:0x0067, B:51:0x006c, B:21:0x0020, B:52:0x006d, B:53:0x0072), top: B:71:0x0001, outer: #1 }] */
    @Override // java.lang.ClassLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Class<?> findClass(String str) throws ClassNotFoundException {
        Class<?> cls;
        Throwable th;
        try {
            try {
                if (this.c == null) {
                    throw new ClassNotFoundException(str);
                }
                try {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    cls = null;
                    th = th3;
                }
                synchronized (this.b) {
                    try {
                        cls = this.b.get(str);
                        if (cls != null) {
                            if (this.g) {
                                throw new ClassNotFoundException(str);
                            }
                            this.h = true;
                            Class<?> loadClass = this.c.loadClass(str, this);
                            synchronized (this.c) {
                                this.c.notify();
                            }
                            this.h = false;
                            if (loadClass == null) {
                                throw new ClassNotFoundException(str);
                            }
                            try {
                                synchronized (this.b) {
                                    this.b.put(str, loadClass);
                                }
                            } catch (Throwable th4) {
                                eh.a(th4, "dLoader", "findCl");
                            }
                            this.h = false;
                            return loadClass;
                        }
                        this.h = false;
                        return cls;
                    } catch (Throwable th5) {
                        cls = null;
                        th = th5;
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            th = th6;
                            eh.a(th, "dLoader", "findCl");
                            if (cls != null) {
                            }
                        }
                    }
                }
            } catch (ClassNotFoundException e) {
                throw e;
            }
        }
    }

    void a(String str, String str2) throws Exception {
        eg.a aVar = null;
        try {
            if (this.c != null) {
                return;
            }
            eg.a a = eg.b().a(this.e);
            if (a != null) {
                a.a = true;
            }
            b();
            if (a.b) {
                throw new Exception("file is downloading");
            }
            this.c = DexFile.loadDex(str, str2, 0);
            if (a != null) {
                try {
                    a.a = false;
                    synchronized (a) {
                        a.notify();
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            try {
                eh.a(th, "dLoader", "loadFile");
                throw new Exception("load file fail");
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        aVar.a = false;
                        synchronized (aVar) {
                            aVar.notify();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        }
    }

    private void c() {
        if (this.i != null) {
            return;
        }
        this.i = eh.a();
    }

    private void a(JarFile jarFile, JarEntry jarEntry) throws IOException {
        InputStream inputStream;
        try {
            try {
                inputStream = jarFile.getInputStream(jarEntry);
                try {
                    do {
                    } while (inputStream.read(new byte[8192]) > 0);
                    eh.a(inputStream);
                } catch (Throwable th) {
                    th = th;
                    try {
                        eh.a(th, "DyLoader", "loadJa");
                        eh.a(inputStream);
                    } catch (Throwable th2) {
                        try {
                            eh.a(inputStream);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    private boolean a(File file, Certificate[] certificateArr) {
        int length;
        try {
            if (certificateArr.length <= 0 || (length = certificateArr.length - 1) < 0) {
                return false;
            }
            certificateArr[length].verify(this.i);
            return true;
        } catch (Exception e) {
            eh.a(e, "DyLoader", "check");
            return false;
        }
    }

    private boolean a(File file) {
        JarFile jarFile = null;
        try {
            c();
            JarFile jarFile2 = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile2.getJarEntry("classes.dex");
                if (jarEntry == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused) {
                    }
                    return false;
                }
                a(jarFile2, jarEntry);
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused2) {
                    }
                    return false;
                }
                boolean a = a(file, certificates);
                try {
                    jarFile2.close();
                } catch (Throwable unused3) {
                }
                return a;
            } catch (Throwable th) {
                th = th;
                jarFile = jarFile2;
                try {
                    eh.a(th, "DyLoader", "verify");
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean a(dt dtVar, da daVar, String str) {
        if (a(new File(str))) {
            return eh.a(dtVar, eb.a(this.a, daVar.a(), daVar.b()), str, daVar);
        }
        return false;
    }

    private boolean a(dt dtVar, String str, String str2) {
        String a = eb.a(this.a, str);
        if (eh.a(dtVar, str, a, this.e)) {
            return true;
        }
        if (eb.a.a(dtVar, str) != null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f)) {
            eb.a.a(dtVar, new ee.a(str, cx.a(a), this.e.a(), this.e.b(), str2).a("useod").a(), ee.b(str));
        }
        return true;
    }

    private void b(String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
    }

    private void b(final Context context, final String str, final String str2) {
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.ek.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ek.this.a(context, str, str2);
                    } catch (Throwable th) {
                        eh.a(th, "dLoader", "run()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void a(dt dtVar, File file) {
        ee a = eb.a.a(dtVar, file.getName());
        if (a != null) {
            this.f = a.e();
        }
    }

    private void b(dt dtVar, File file) {
        this.d = false;
        eb.a(this.a, dtVar, file.getName());
        String a = eb.a(this.a, dtVar, this.e);
        if (TextUtils.isEmpty(a)) {
            return;
        }
        this.f = a;
        eb.a(this.a, this.e);
    }

    void a(Context context, String str, String str2) throws Exception {
        dt dtVar;
        File file;
        new Date().getTime();
        try {
            dtVar = new dt(context, ed.c());
            file = new File(str);
            a(dtVar, file);
            if (!a(dtVar, this.e, file.getAbsolutePath())) {
                b(dtVar, file);
            }
        } catch (Throwable th) {
            eh.a(th, "dLoader", "verifyD()");
        }
        if (file.exists()) {
            if (new File(str2 + File.separator + eb.a(file.getName())).exists() && !a(dtVar, eb.a(file.getName()), this.f)) {
                eb.a(this.a, this.e);
            }
            new Date().getTime();
        }
    }
}