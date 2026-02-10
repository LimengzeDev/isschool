package com.tencent.tbs.logger;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TBSLogger {
    public static final String DEFAULT_TBS_LOG_KEY_OF_KEY = "tbslog.txt";
    private static b b;
    private static List<f> c;
    private static boolean d;
    private static volatile Boolean a = false;
    private static e e = e.ALL;
    private static String f = "";
    private static String g = "";

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b implements g {
        private String a;

        private b() {
            this.a = b.class.getName();
        }

        private b(String str) {
            this.a = str;
        }

        private Throwable a(Object[] objArr) {
            if (objArr == null || objArr.length == 0) {
                return null;
            }
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
            return null;
        }

        private void a(e eVar, String str, String str2) {
            try {
                if (TBSLogger.a() && eVar.a() >= TBSLogger.e.a()) {
                    d dVar = new d(System.currentTimeMillis(), eVar, str, str2);
                    if (TBSLogger.d) {
                        for (f fVar : TBSLogger.c) {
                            fVar.a(dVar);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private String f(String str, Object... objArr) {
            String g = g(str, objArr);
            Throwable a = a(objArr);
            String str2 = "";
            if (g == null || g.length() == 0) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(g);
            if (a != null) {
                str2 = "\n" + c.a(a);
            }
            sb.append(str2);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(String str) {
            this.a = str;
        }

        private String g(String str, Object... objArr) {
            if (objArr == null || objArr.length == 0) {
                return str;
            }
            try {
                return String.format(Locale.US, str, objArr);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        @Override // com.tencent.tbs.logger.g
        public void a(int i, String str) {
            a(e.a(i), this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void a(int i, String str, Object... objArr) {
            a(e.a(i), this.a, f(str, objArr));
        }

        @Override // com.tencent.tbs.logger.g
        public void a(String str) {
            a(e.INFO, this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void a(String str, Object... objArr) {
            a(e.INFO, this.a, f(str, objArr));
        }

        @Override // com.tencent.tbs.logger.g
        public void b(String str) {
            a(e.DEBUG, this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void b(String str, Object... objArr) {
            a(e.VERBOSE, this.a, f(str, objArr));
        }

        @Override // com.tencent.tbs.logger.g
        public void c(String str) {
            a(e.ERROR, this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void c(String str, Object... objArr) {
            a(e.WARN, this.a, f(str, objArr));
        }

        @Override // com.tencent.tbs.logger.g
        public void d(String str) {
            a(e.VERBOSE, this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void d(String str, Object... objArr) {
            a(e.DEBUG, this.a, f(str, objArr));
        }

        @Override // com.tencent.tbs.logger.g
        public void e(String str) {
            a(e.WARN, this.a, str);
        }

        @Override // com.tencent.tbs.logger.g
        public void e(String str, Object... objArr) {
            a(e.ERROR, this.a, f(str, objArr));
        }
    }

    static /* synthetic */ boolean a() {
        return e();
    }

    public static void addPrinter(f fVar) {
        if (!e() || fVar == null || c.contains(fVar)) {
            return;
        }
        c.add(fVar);
    }

    public static void close() {
        if (e()) {
            for (f fVar : c) {
                fVar.close();
                removePrinter(fVar);
            }
            b = null;
            c = null;
            d = false;
            a = false;
        }
    }

    public static f createFilePrinter(Context context, long j, long j2) {
        return new com.tencent.tbs.logger.file.b(context, true, true, new com.tencent.tbs.logger.file.naming.a(), new com.tencent.tbs.logger.file.clean.b(j), new com.tencent.tbs.logger.file.backup.b(j2));
    }

    public static void d(String str, String str2) {
        if (e()) {
            b.f(str);
            b.b(str2);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.d(str2, objArr);
        }
    }

    public static void e(String str, String str2) {
        if (e()) {
            b.f(str);
            b.c(str2);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.e(str2, objArr);
        }
    }

    private static boolean e() {
        if (!a.booleanValue()) {
            new Throwable("TBSLogger has not been initialized, please call TBSLogger.initialize() first.").printStackTrace();
        }
        return a.booleanValue();
    }

    public static String getLogPath() {
        return f;
    }

    public static g getLogger(Class<?> cls) {
        g logger;
        if (cls == null) {
            new Throwable("class not null!").printStackTrace();
            return null;
        }
        synchronized (TBSLogger.class) {
            logger = getLogger(cls.getSimpleName());
        }
        return logger;
    }

    public static g getLogger(String str) {
        return new b(str);
    }

    public static void i(String str, String str2) {
        if (e()) {
            b.f(str);
            b.a(str2);
        }
    }

    public static void i(String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.a(str2, objArr);
        }
    }

    public static void initialize(Context context, String str, long j, long j2) {
        initialize(context, str, j, j2, false);
    }

    public static void initialize(Context context, String str, long j, long j2, boolean z) {
        String str2;
        try {
            if (a.booleanValue()) {
                return;
            }
            b = new b();
            ArrayList arrayList = new ArrayList();
            c = arrayList;
            arrayList.add(createFilePrinter(context.getApplicationContext(), j, j2));
            if (z) {
                c.add(new com.tencent.tbs.logger.b());
            }
            if (TextUtils.isEmpty(g)) {
                File externalFilesDir = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalFilesDir(str) : null;
                if (externalFilesDir != null) {
                    str2 = externalFilesDir.getAbsolutePath();
                } else {
                    str2 = context.getFilesDir() + File.separator + str;
                }
            } else {
                str2 = g;
            }
            f = str2;
            e = e.ALL;
            d = true;
            a = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void log(int i, String str, String str2) {
        if (e()) {
            b.f(str);
            b.a(i, str2);
        }
    }

    public static void log(int i, String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.a(i, str2, objArr);
        }
    }

    public static void logSwitch(boolean z) {
        if (e()) {
            d = z;
        }
    }

    public static void removePrinter(f fVar) {
        if (e() && fVar != null) {
            c.remove(fVar);
        }
    }

    public static void setCustomLogPath(String str) {
        g = str;
    }

    public static void setLogLevel(e eVar) {
        if (e()) {
            e = eVar;
        }
    }

    public static void v(String str, String str2) {
        if (e()) {
            b.f(str);
            b.d(str2);
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.b(str2, objArr);
        }
    }

    public static void w(String str, String str2) {
        if (e()) {
            b.f(str);
            b.e(str2);
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (e()) {
            b.f(str);
            b.c(str2, objArr);
        }
    }
}