package com.tencent.tbs.one.impl.c.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.o;
import com.tencent.tbs.one.optional.TBSOneStandaloneService;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.PathClassLoader;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public final class c {
    private static Boolean a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File a(String str, String str2) {
        return new File(str, str2 + ".opt");
    }

    public static ClassLoader a(final Context context, File[] fileArr, final String str, final String str2, ClassLoader classLoader, boolean z, String[] strArr, boolean z2, boolean z3) {
        ClassLoader eVar;
        boolean z4;
        if (fileArr[0].getAbsolutePath().contains("fusion")) {
            File file = fileArr[0];
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    String name = file.getName();
                    String replace = name.replace(".jar", ".odex");
                    String replace2 = name.replace(".jar", ".vdex");
                    String replace3 = name.replace(".jar", ".art");
                    String parent = file.getParent();
                    File file2 = new File(parent + File.separator + "oat" + File.separator + "arm64" + File.separator + replace);
                    if (file2.exists()) {
                        com.tencent.tbs.one.impl.a.d.b(file2);
                    }
                    File file3 = new File(parent + File.separator + "oat" + File.separator + "arm64" + File.separator + replace2);
                    if (file3.exists()) {
                        com.tencent.tbs.one.impl.a.d.b(file3);
                    }
                    File file4 = new File(parent + File.separator + "oat" + File.separator + "arm64" + File.separator + replace3);
                    if (file4.exists()) {
                        com.tencent.tbs.one.impl.a.d.b(file4);
                    }
                    g.a("deleteOdexFileIfNeeded finished odexFile=" + file2.getAbsolutePath() + " vdexFile=" + file3.getAbsolutePath() + " artFile=" + file4.getAbsolutePath(), new Object[0]);
                } catch (Exception e) {
                    g.a("Exception in deleteOdexFileIfNeeded", e.getMessage());
                }
            }
        }
        g.a("DexUtils createClassLoader isSealedClassLoaderDisabled = " + z + ", isAsyncDexOptimizationEnabled = " + z2, new Object[0]);
        g.a("Creating class loader from %s, optimizedDirectory: %s, librarySearchPath: %s, parent: %s, unsealedPackages: %s, isAsyncDexOptimizationEnabled: %b", fileArr[0].getAbsolutePath(), str, str2, classLoader, strArr, Boolean.valueOf(z2));
        if (z2) {
            if (a == null) {
                int i = Build.VERSION.SDK_INT;
                if (i < 21 || i > 25) {
                    g.a("API level %d does not support dex optimization", Integer.valueOf(i));
                } else {
                    String property = System.getProperty("java.vm.version");
                    if (property == null || !property.startsWith(ISMsgConstant.CHAT_TYPE_CHARGE_NO)) {
                        g.a("VM version %s does not support dex optimization", property);
                    } else {
                        g.a("API level %d and VM version %s supports dex optimization", Integer.valueOf(i), property);
                        z4 = true;
                        a = Boolean.valueOf(z4);
                    }
                }
                z4 = false;
                a = Boolean.valueOf(z4);
            }
            if (a.booleanValue()) {
                String name2 = fileArr[0].getName();
                boolean exists = a(str, name2).exists();
                Object[] objArr = new Object[2];
                objArr[0] = name2;
                objArr[1] = exists ? "has" : "has not";
                g.a("The dex %s %s optimized", objArr);
                if ((exists && b(str, name2)) ? false : true) {
                    if (z) {
                        eVar = new PathClassLoader(a(fileArr), str2, classLoader);
                    } else {
                        String absolutePath = fileArr[0].getAbsolutePath();
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        int i2 = Build.VERSION.SDK_INT;
                        String a2 = ((i2 == 31 || i2 == 32) && z3) ? a(absolutePath, applicationInfo.targetSdkVersion) : absolutePath;
                        if (Build.VERSION.SDK_INT >= 34 && applicationInfo.targetSdkVersion >= 34) {
                            new File(a2).setReadOnly();
                        }
                        eVar = new e(a2, null, str2, classLoader, strArr);
                    }
                    final File file5 = fileArr[0];
                    o.c(new Runnable() { // from class: com.tencent.tbs.one.impl.c.a.c.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.a("Starting standalone service to optimize dex %s", file5.getAbsolutePath());
                            Intent intent = new Intent(context, TBSOneStandaloneService.class);
                            intent.putExtra(TBSOneStandaloneService.IMPL_CLASS_NAME_KEY, b.class.getName());
                            intent.putExtra("dexPath", file5.getAbsolutePath());
                            intent.putExtra("dexName", file5.getName());
                            intent.putExtra("optimizedDirectory", str);
                            intent.putExtra("librarySearchPath", str2);
                            context.startService(intent);
                        }
                    });
                    return eVar;
                }
            }
        }
        if (z) {
            return new f(a(fileArr), str, str2, classLoader);
        }
        String absolutePath2 = fileArr[0].getAbsolutePath();
        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
        int i3 = Build.VERSION.SDK_INT;
        String a3 = ((i3 == 31 || i3 == 32) && z3) ? a(absolutePath2, applicationInfo2.targetSdkVersion) : absolutePath2;
        if (Build.VERSION.SDK_INT >= 34 && applicationInfo2.targetSdkVersion >= 34) {
            new File(a3).setReadOnly();
        }
        g.a("dexFilePath = %s", a3);
        return new e(a3, str, str2, classLoader, strArr);
    }

    private static String a(String str, int i) {
        Object th;
        BufferedReader bufferedReader;
        int i2 = Build.VERSION.SDK_INT;
        if ((i2 == 31 || i2 == 32) && i >= 29 && str != null) {
            File file = new File(str);
            File file2 = new File(file.getParent(), file.getName().replace(".", ""));
            if (!file2.exists()) {
                InputStreamReader inputStreamReader = null;
                try {
                    InputStreamReader inputStreamReader2 = new InputStreamReader(Runtime.getRuntime().exec("ln -s " + str + " " + file2.getAbsolutePath()).getInputStream());
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader2);
                        do {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamReader = inputStreamReader2;
                                try {
                                    g.c("[TBS]", "create PrivateDex failed : " + th);
                                    return str;
                                } finally {
                                    a(bufferedReader);
                                    a(inputStreamReader);
                                }
                            }
                        } while (bufferedReader.readLine() != null);
                        a(bufferedReader);
                        a(inputStreamReader2);
                        if (!file2.exists()) {
                            g.b("[TBS]", "PrivateDex not exist, after ln -s " + str);
                            return str;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
            }
            return file2.getAbsolutePath();
        }
        return str;
    }

    private static String a(File[] fileArr) {
        String absolutePath = fileArr[0].getAbsolutePath();
        if (fileArr.length >= 2) {
            for (int i = 1; i < fileArr.length; i++) {
                if (fileArr[i] != null && fileArr[i].exists()) {
                    absolutePath = absolutePath + Constants.COLON_SEPARATOR + fileArr[i].getAbsolutePath();
                }
            }
            g.a("Creating class loader from: " + absolutePath, new Object[0]);
        }
        return absolutePath;
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean b(String str, String str2) {
        int lastIndexOf;
        String name = new File(str2).getName();
        String[] strArr = (TextUtils.isEmpty(name) || (lastIndexOf = name.lastIndexOf(46)) <= 0) ? new String[]{name, null} : new String[]{name.substring(0, lastIndexOf), name.substring(lastIndexOf + 1)};
        File file = new File(str, strArr[0] + ".dex");
        if (!file.exists()) {
            g.a("The odex file %s does not exist", file.getAbsolutePath());
            return true;
        } else if (!d.a(file)) {
            g.a("The odex file %s is not a elf file", file.getAbsolutePath());
            return true;
        } else {
            try {
                new d(file);
                g.a("The odex file %s is well-kept", file.getAbsolutePath());
                return true;
            } catch (IOException unused) {
                g.a("The odex file %s has broken", file.getAbsolutePath());
                return false;
            }
        }
    }
}