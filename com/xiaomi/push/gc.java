package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

public class gc {
    private static boolean a = false;

    public static void a(Context context, gf gfVar) {
        af.a(context).a(new a(context, gfVar));
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class a implements Runnable {
        private Context a;

        /* renamed from: a  reason: collision with other field name */
        private gf f520a;

        public a(Context context, gf gfVar) {
            this.f520a = gfVar;
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            gc.c(this.a, this.f520a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, gf gfVar) {
        RandomAccessFile randomAccessFile;
        File file;
        if (!a) {
            a = true;
            File file2 = new File(context.getFilesDir(), "tiny_data.data");
            if (!file2.exists()) {
                com.xiaomi.channel.commonutils.logger.b.m14a("TinyData no ready file to get data.");
                return;
            }
            a(context);
            byte[] a2 = com.xiaomi.push.service.ba.a(context);
            FileLock fileLock = null;
            try {
                try {
                    File file3 = new File(context.getFilesDir(), "tiny_data.lock");
                    x.m732a(file3);
                    randomAccessFile = new RandomAccessFile(file3, "rw");
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        file2.renameTo(new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data"));
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e) {
                                e = e;
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                                x.a(randomAccessFile);
                                file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                                if (file.exists()) {
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e3) {
                                e = e3;
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                                x.a(randomAccessFile);
                                file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                                if (file.exists()) {
                                }
                            }
                        }
                        x.a(randomAccessFile);
                        file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
                        if (file.exists()) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e4) {
                            com.xiaomi.channel.commonutils.logger.b.a(e4);
                        }
                    }
                    x.a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                randomAccessFile = null;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
                if (fileLock != null) {
                    fileLock.release();
                }
                x.a(randomAccessFile);
                throw th;
            }
            x.a(randomAccessFile);
            file = new File(context.getFilesDir() + "/tdReadTemp/tiny_data.data");
            if (file.exists()) {
                com.xiaomi.channel.commonutils.logger.b.m14a("TinyData no ready file to get data.");
                return;
            }
            a(context, gfVar, file, a2);
            gb.a(false);
            b(context);
            a = false;
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("TinyData extractTinyData is running");
    }

    private static void a(Context context, gf gfVar, File file, byte[] bArr) {
        int a2;
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[4];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                loop0: while (true) {
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        try {
                            int read = bufferedInputStream2.read(bArr2);
                            if (read == -1) {
                                break loop0;
                            } else if (read != 4) {
                                com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause lengthBuffer error. size:" + read);
                                break loop0;
                            } else {
                                a2 = z.a(bArr2);
                                if (a2 < 1 || a2 > 30720) {
                                    break loop0;
                                }
                                byte[] bArr3 = new byte[a2];
                                int read2 = bufferedInputStream2.read(bArr3);
                                if (read2 != a2) {
                                    com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause buffer size not equal length. size:" + read2 + "__length:" + a2);
                                    break loop0;
                                }
                                byte[] a3 = h.a(bArr, bArr3);
                                if (a3 != null && a3.length != 0) {
                                    gk gkVar = new gk();
                                    hq.a(gkVar, a3);
                                    gkVar.a("item_size", String.valueOf(a3.length));
                                    arrayList.add(gkVar);
                                    i++;
                                    i2 += a3.length;
                                    if (i >= 8 || i2 >= 30720) {
                                    }
                                }
                                com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause decrypt fail");
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            x.a((Closeable) bufferedInputStream);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            x.a((Closeable) bufferedInputStream);
                            throw th;
                        }
                    }
                    gd.a(context, gfVar, arrayList);
                    arrayList.clear();
                }
                com.xiaomi.channel.commonutils.logger.b.d("TinyData read from cache file failed cause lengthBuffer < 1 || too big. length:" + a2);
                gd.a(context, gfVar, arrayList);
                if (file != null && file.exists() && !file.delete()) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("TinyData delete reading temp file failed");
                }
                x.a((Closeable) bufferedInputStream2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void a(Context context) {
        File file = new File(context.getFilesDir() + "/tdReadTemp");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private static void b(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 4).edit();
        edit.putLong("last_tiny_data_upload_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }
}