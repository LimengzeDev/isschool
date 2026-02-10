package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Environment;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DiskCachManager.java */
public class u {
    private Context a;
    private String c;
    private ba b = null;
    private final int d = 128;

    private byte[] a(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & ViewCompat.MEASURED_STATE_MASK) >> 24)};
    }

    public u(Context context, boolean z, an anVar) {
        this.c = "/sdcard/Amap/RMap";
        this.a = context;
        if (anVar == null) {
            return;
        }
        if (z) {
            this.c = context.getFilesDir().getPath();
        } else {
            boolean z2 = false;
            if (anVar.m != null && !anVar.m.equals("")) {
                File file = new File(anVar.m);
                boolean exists = file.exists();
                z2 = !exists ? file.mkdirs() : exists;
                this.c = anVar.m;
            }
            if (!z2) {
                this.c = a(this.a, this.c, anVar);
            }
        }
        bg.a().b("cache_path", this.c);
    }

    public static String a(Context context, String str, an anVar) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return context.getFilesDir().getPath();
        }
        File file = new File(cm.b(context), anVar.b);
        if (!file.exists()) {
            file.mkdir();
        }
        return file.toString() + "/";
    }

    private String[] a(bs bsVar, boolean z) {
        int i = (bsVar.b / 128) / 10;
        int i2 = (bsVar.c / 128) / 10;
        String[] strArr = new String[2];
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append("/");
            sb.append(bsVar.d);
            sb.append("/");
            sb.append(i);
            sb.append("/");
            sb.append(i2);
            sb.append("/");
            if (!z) {
                File file = new File(sb.toString());
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            sb.append(bsVar.c());
            strArr[0] = sb.toString() + ".idx";
            strArr[1] = sb.toString() + ".dat";
        } catch (Throwable th) {
            cm.a(th, "CachManager", "getCachFileName");
        }
        return strArr;
    }

    public void a(ba baVar) {
        this.b = baVar;
    }

    private void a(byte[] bArr) {
        if (bArr == null || bArr.length != 4) {
            return;
        }
        byte b = bArr[0];
        bArr[0] = bArr[3];
        bArr[3] = b;
        byte b2 = bArr[1];
        bArr[1] = bArr[2];
        bArr[2] = b2;
    }

    private int b(byte[] bArr) {
        return ((bArr[3] << 24) & ViewCompat.MEASURED_STATE_MASK) | (bArr[0] & 255) | ((bArr[1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((bArr[2] << 16) & 16711680);
    }

    private int a(int i, int i2) {
        return ((i % 128) * 128) + (i2 % 128);
    }

    public int a(bs bsVar) {
        String[] a;
        int a2;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        try {
            a = a(bsVar, true);
        } catch (Throwable th) {
            cm.a(th, "CachManager", "getTileFromCach");
            return -1;
        }
        if (a != null && a.length == 2 && !a[0].equals("") && !Arrays.equals(a, new String[a.length])) {
            File file = new File(a[0]);
            if (file.exists() && (a2 = a(bsVar.b, bsVar.c)) >= 0) {
                try {
                    randomAccessFile = new RandomAccessFile(file, "r");
                } catch (FileNotFoundException e) {
                    cm.a(e, "CachManager", "getTileFromCach");
                    randomAccessFile = null;
                }
                if (randomAccessFile == null) {
                    return -1;
                }
                try {
                    randomAccessFile.seek(a2 * 4);
                } catch (IOException e2) {
                    cm.a(e2, "CachManager", "getTileFromCach");
                }
                byte[] bArr = new byte[4];
                try {
                    randomAccessFile.read(bArr, 0, 4);
                } catch (IOException e3) {
                    cm.a(e3, "CachManager", "getTileFromCach");
                }
                a(bArr);
                int b = b(bArr);
                randomAccessFile.close();
                if (b < 0) {
                    return -1;
                }
                File file2 = new File(a[1]);
                if (file2.exists()) {
                    try {
                        randomAccessFile2 = new RandomAccessFile(file2, "r");
                    } catch (FileNotFoundException e4) {
                        cm.a(e4, "CachManager", "getTileFromCach");
                        randomAccessFile2 = null;
                    }
                    if (randomAccessFile2 == null) {
                        return -1;
                    }
                    try {
                        randomAccessFile2.seek(b);
                    } catch (IOException e5) {
                        cm.a(e5, "CachManager", "getTileFromCach");
                    }
                    try {
                        randomAccessFile2.read(bArr, 0, 4);
                    } catch (IOException e6) {
                        cm.a(e6, "CachManager", "getTileFromCach");
                    }
                    a(bArr);
                    int b2 = b(bArr);
                    if (b2 <= 0 || b2 > 204800) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e7) {
                            cm.a(e7, "CachManager", "getTileFromCach");
                        }
                    } else {
                        byte[] bArr2 = new byte[b2];
                        randomAccessFile2.read(bArr2, 0, b2);
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e8) {
                            cm.a(e8, "CachManager", "getTileFromCach");
                        }
                        ba baVar = this.b;
                        if (baVar == null) {
                            return -1;
                        }
                        return baVar.a(bArr2, null, true, null, bsVar.c());
                    }
                    cm.a(th, "CachManager", "getTileFromCach");
                    return -1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public synchronized boolean a(byte[] bArr, bs bsVar) {
        boolean z;
        if (bArr == null) {
            return false;
        }
        int length = bArr.length;
        if (length <= 0) {
            return false;
        }
        String[] a = a(bsVar, false);
        if (a != null && a.length == 2 && !a[0].equals("") && !Arrays.equals(a, new String[a.length])) {
            File file = new File(a[1]);
            if (file.exists() || file.createNewFile()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rws");
                if (randomAccessFile == null) {
                    return false;
                }
                byte[] a2 = a(length);
                a(a2);
                long length2 = randomAccessFile.length();
                randomAccessFile.seek(length2);
                randomAccessFile.write(a2);
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                File file2 = new File(a[0]);
                if (!file2.exists()) {
                    try {
                        z = file2.createNewFile();
                    } catch (IOException e) {
                        cm.a(e, "CachManager", "addDataToCach");
                        z = false;
                    }
                    if (!z) {
                        return false;
                    }
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rws");
                if (randomAccessFile2 == null) {
                    return false;
                }
                if (randomAccessFile2.length() == 0) {
                    byte[] bArr2 = new byte[65536];
                    Arrays.fill(bArr2, (byte) -1);
                    randomAccessFile2.write(bArr2);
                }
                int a3 = a(bsVar.b, bsVar.c);
                if (a3 < 0) {
                    randomAccessFile2.close();
                    return false;
                }
                randomAccessFile2.seek(a3 * 4);
                byte[] a4 = a((int) length2);
                a(a4);
                randomAccessFile2.write(a4);
                randomAccessFile2.close();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(final String str) {
        new Thread(new Runnable() { // from class: com.amap.api.mapcore2d.u.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    u.b(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }).start();
    }

    public static boolean b(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                return c(str);
            }
            return d(str);
        }
        return false;
    }

    public static boolean c(String str) {
        File file = new File(str);
        if (file.isFile() && file.exists()) {
            file.delete();
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        if (!str.endsWith(File.separator)) {
            str = str + File.separator;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            boolean z = true;
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isFile()) {
                    z = c(listFiles[i].getAbsolutePath());
                    if (!z) {
                        break;
                    }
                } else {
                    z = d(listFiles[i].getAbsolutePath());
                    if (!z) {
                        break;
                    }
                }
            }
            if (z && file.delete()) {
                return true;
            }
        }
        return false;
    }
}