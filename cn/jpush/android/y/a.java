package cn.jpush.android.y;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.l;
import cn.jpush.android.ad.m;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class a {
    private static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Map<String, String> e = new ConcurrentHashMap();
    private String a;
    private Resources b;
    private ClassLoader c;

    private static PackageInfo a(Context context, String str) {
        return context.getPackageManager().getPackageArchiveInfo(str, 1);
    }

    public static a a(Context context) {
        try {
            Object dyInfo = JCoreHelper.getDyInfo(context, 2);
            Logger.d("LoadedResource", "load resouce:" + dyInfo);
            if (dyInfo != null && (dyInfo instanceof Map)) {
                Map map = (Map) dyInfo;
                String str = (String) map.get("p");
                Logger.d("LoadedResource", "jpush dex path:" + str);
                if (!TextUtils.isEmpty(str)) {
                    return a(context, str, (String) map.get("o"), (String) map.get("l"), false);
                }
            }
        } catch (Throwable th) {
            Logger.ww("LoadedResource", "l r failed:" + th.getMessage());
        }
        Logger.d("LoadedResource", "load resource failed");
        return null;
    }

    private static a a(Context context, String str, String str2, String str3, boolean z) {
        String a = a(context, str, z);
        PackageInfo a2 = a(context, a);
        if (a2 == null) {
            Logger.d("LoadedResource", "info is null");
            return null;
        }
        Logger.d("LoadedResource", "pkg name:" + a2.packageName);
        AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
        AssetManager.class.getMethod("addAssetPath", String.class).invoke(assetManager, a);
        Resources resources = new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
        a aVar = new a();
        aVar.a(resources);
        aVar.a(a2.packageName);
        aVar.a(new b(a, str2, str3, context.getClassLoader()));
        a(context, str, a, z);
        Logger.d("LoadedResource", "build resource:" + a + ", o: " + str);
        return aVar;
    }

    private static String a(Context context, String str, boolean z) {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                if (!z && JConstants.SDK_VERSION_INT >= 440) {
                    m.a((Closeable) null);
                    m.a((Closeable) null);
                    return str;
                }
                String c = c(str);
                Map<String, String> map = e;
                if (map.containsKey(c)) {
                    Logger.d("LoadedResource", "use d f cache");
                    String str2 = map.get(c);
                    m.a((Closeable) null);
                    m.a((Closeable) null);
                    return str2;
                }
                String c2 = c(cn.jpush.android.ad.a.c(context));
                if (TextUtils.isEmpty(c2)) {
                    Logger.w("LoadedResource", "process name to hash failed");
                    m.a((Closeable) null);
                    m.a((Closeable) null);
                    return str;
                }
                File file = new File(str);
                String c3 = c(c2 + file.getName());
                if (TextUtils.isEmpty(c3)) {
                    Logger.w("LoadedResource", "process + fileName to hash failed");
                    m.a((Closeable) null);
                    m.a((Closeable) null);
                    return str;
                }
                File file2 = new File(context.getCacheDir() + File.separator + ".p", c2 + File.separator + c3 + ".d");
                if (file2.exists()) {
                    file2.delete();
                }
                file2.getParentFile().mkdirs();
                file2.createNewFile();
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read == -1) {
                            file2.setReadOnly();
                            e.put(c, file2.getAbsolutePath());
                            Logger.d("LoadedResource", "fix d success, name: " + file2.getName());
                            String absolutePath = file2.getAbsolutePath();
                            m.a(fileOutputStream);
                            m.a((Closeable) fileInputStream2);
                            return absolutePath;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    Throwable th3 = th;
                    fileInputStream = fileInputStream2;
                    th = th3;
                    try {
                        Logger.w("LoadedResource", "fix d file failed, " + th.getMessage());
                        return str;
                    } finally {
                        m.a(fileOutputStream2);
                        m.a((Closeable) fileInputStream);
                    }
                }
            }
            m.a((Closeable) null);
            m.a((Closeable) null);
            return str;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = d;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    private static void a(Context context, String str, String str2, boolean z) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (z || JConstants.SDK_VERSION_INT < 440) {
            try {
                String c = c(str);
                Map<String, String> map = e;
                if (!map.containsKey(c) || TextUtils.equals(str, str2)) {
                    return;
                }
                map.remove(c);
                File file = new File(str2);
                if (file.exists()) {
                    file.delete();
                    Logger.d("LoadedResource", "d d file success:" + file.getAbsolutePath());
                }
            } catch (Throwable th) {
                Logger.w("LoadedResource", "d dex f failed, " + th.getMessage());
            }
        }
    }

    private static String c(String str) {
        if (str != null && !"".equals(str)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(l.a);
                messageDigest.update(str.getBytes());
                return a(messageDigest.digest());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public int a(String str, String str2) {
        String str3 = this.a + ".R$" + str;
        Logger.d("LoadedResource", "resource class:" + str3 + ",fieldName:" + str2);
        try {
            return ((Integer) this.c.loadClass(str3).getField(str2).get(null)).intValue();
        } catch (Throwable th) {
            Logger.ww("LoadedResource", "[getResourceID] failed:" + th.getMessage());
            return 0;
        }
    }

    public void a(Resources resources) {
        this.b = resources;
    }

    public void a(ClassLoader classLoader) {
        this.c = classLoader;
    }

    public void a(String str) {
        this.a = str;
    }

    public Class b(String str) {
        try {
            return this.c.loadClass(str);
        } catch (ClassNotFoundException e2) {
            Logger.ww("LoadedResource", "[getClass] failed:" + e2.getMessage());
            return null;
        }
    }
}