package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.gk;
import com.xiaomi.push.hq;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;

public class ba {
    public static final Object a = new Object();

    public static void a(final Context context, final gk gkVar) {
        if (az.a(gkVar.e())) {
            com.xiaomi.push.af.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.ba.1
                @Override // java.lang.Runnable
                public void run() {
                    RandomAccessFile randomAccessFile;
                    synchronized (ba.a) {
                        FileLock fileLock = null;
                        try {
                            try {
                                File file = new File(context.getFilesDir(), "tiny_data.lock");
                                com.xiaomi.push.x.m732a(file);
                                randomAccessFile = new RandomAccessFile(file, "rw");
                                try {
                                    try {
                                        fileLock = randomAccessFile.getChannel().lock();
                                        ba.c(context, gkVar);
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException e) {
                                                com.xiaomi.channel.commonutils.logger.b.a(e);
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        com.xiaomi.channel.commonutils.logger.b.a(e);
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException e3) {
                                                com.xiaomi.channel.commonutils.logger.b.a(e3);
                                            }
                                        }
                                        com.xiaomi.push.x.a(randomAccessFile);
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
                                    com.xiaomi.push.x.a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            randomAccessFile = null;
                        } catch (Throwable th3) {
                            th = th3;
                            randomAccessFile = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            com.xiaomi.push.x.a(randomAccessFile);
                            throw th;
                        }
                        com.xiaomi.push.x.a(randomAccessFile);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    public static void c(Context context, gk gkVar) {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream a2 = a(context);
        try {
            try {
                byte[] b = com.xiaomi.push.h.b(a2, hq.a(gkVar));
                if (b != null && b.length >= 1) {
                    if (b.length > 30720) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("TinyData write to cache file failed case too much data content item:" + gkVar.d() + "  ts:" + System.currentTimeMillis());
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a((Closeable) null);
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                    try {
                        bufferedOutputStream3.write(com.xiaomi.push.z.a(b.length));
                        bufferedOutputStream3.write(b);
                        bufferedOutputStream3.flush();
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a(bufferedOutputStream3);
                        return;
                    } catch (IOException e) {
                        bufferedOutputStream2 = bufferedOutputStream3;
                        e = e;
                        com.xiaomi.channel.commonutils.logger.b.a("TinyData write to cache file failed cause io exception item:" + gkVar.d(), e);
                        a2 = bufferedOutputStream2;
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a((Closeable) a2);
                        return;
                    } catch (Exception e2) {
                        bufferedOutputStream = bufferedOutputStream3;
                        e = e2;
                        com.xiaomi.channel.commonutils.logger.b.a("TinyData write to cache file  failed item:" + gkVar.d(), e);
                        a2 = bufferedOutputStream;
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a((Closeable) a2);
                        return;
                    } catch (Throwable th) {
                        a2 = bufferedOutputStream3;
                        th = th;
                        com.xiaomi.push.x.a((Closeable) null);
                        com.xiaomi.push.x.a(a2);
                        throw th;
                    }
                }
                com.xiaomi.channel.commonutils.logger.b.m14a("TinyData write to cache file failed case encryption fail item:" + gkVar.d() + "  ts:" + System.currentTimeMillis());
                com.xiaomi.push.x.a((Closeable) null);
                com.xiaomi.push.x.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream2 = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            a2 = null;
        }
    }

    public static byte[] a(Context context) {
        String a2 = com.xiaomi.push.o.a(context).a("mipush", "td_key", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = com.xiaomi.push.bc.a(20);
            com.xiaomi.push.o.a(context).m601a("mipush", "td_key", a2);
        }
        return a(a2);
    }

    private static byte[] a(String str) {
        byte[] copyOf = Arrays.copyOf(com.xiaomi.push.az.m127a(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }
}