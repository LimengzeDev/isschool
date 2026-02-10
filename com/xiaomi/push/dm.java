package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.af;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

public abstract class dm extends af.a {
    protected int a;

    /* renamed from: a  reason: collision with other field name */
    protected Context f294a;

    public abstract gi a();

    public abstract String b();

    /* renamed from: b  reason: collision with other method in class */
    protected boolean m238b() {
        return true;
    }

    /* renamed from: c  reason: collision with other method in class */
    protected boolean m239c() {
        return false;
    }

    public dm(Context context, int i) {
        this.a = i;
        this.f294a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String b = b();
        if (TextUtils.isEmpty(b)) {
            return;
        }
        if (m237a()) {
            com.xiaomi.channel.commonutils.logger.b.m14a("DC run job mutual: " + a());
            return;
        }
        dg m235a = dh.a().m235a();
        String a = m235a == null ? "" : m235a.a();
        if (!TextUtils.isEmpty(a) && m238b()) {
            if (m239c()) {
                SharedPreferences sharedPreferences = this.f294a.getSharedPreferences("mipush_extra", 0);
                if (bc.a(b).equals(sharedPreferences.getString(d(), null))) {
                    long j = sharedPreferences.getLong(c(), 0L);
                    int a2 = com.xiaomi.push.service.ah.a(this.f294a).a(gl.DCJobUploadRepeatedInterval.a(), 604800);
                    if ((System.currentTimeMillis() - j) / 1000 < this.a) {
                        return;
                    }
                    if ((System.currentTimeMillis() - j) / 1000 < a2) {
                        b = "same_" + j;
                    }
                }
            }
            go goVar = new go();
            goVar.a(b);
            goVar.a(System.currentTimeMillis());
            goVar.a(a());
            a(this.f294a, goVar, a);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    protected boolean m237a() {
        return dj.a(this.f294a, String.valueOf(a()), this.a);
    }

    public static void a(Context context, go goVar) {
        dg m235a = dh.a().m235a();
        String a = m235a == null ? "" : m235a.a();
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(goVar.a())) {
            return;
        }
        a(context, goVar, a);
    }

    private static void a(Context context, go goVar, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] b = dj.b(str, hq.a(goVar));
        if (b == null || b.length == 0) {
            return;
        }
        synchronized (dk.a) {
            FileLock fileLock = null;
            BufferedOutputStream bufferedOutputStream2 = null;
            fileLock = null;
            fileLock = null;
            fileLock = null;
            try {
                try {
                    File file = new File(context.getFilesDir(), "push_cdata.lock");
                    x.m732a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        FileLock lock = randomAccessFile.getChannel().lock();
                        try {
                            File file2 = new File(context.getFilesDir(), "push_cdata.data");
                            if (w.m731a(file2)) {
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2, true));
                                try {
                                    bufferedOutputStream.write(z.a(b.length));
                                    bufferedOutputStream.write(b);
                                    bufferedOutputStream.flush();
                                    file2.setLastModified(0L);
                                    bufferedOutputStream2 = bufferedOutputStream;
                                } catch (IOException e) {
                                    e = e;
                                    fileLock = lock;
                                    try {
                                        e.printStackTrace();
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        x.a(bufferedOutputStream);
                                        x.a(randomAccessFile);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fileLock != null && fileLock.isValid()) {
                                            try {
                                                fileLock.release();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        x.a(bufferedOutputStream);
                                        x.a(randomAccessFile);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileLock = lock;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    x.a(bufferedOutputStream);
                                    x.a(randomAccessFile);
                                    throw th;
                                }
                            }
                            if (lock != null && lock.isValid()) {
                                try {
                                    lock.release();
                                } catch (IOException unused3) {
                                }
                            }
                            x.a(bufferedOutputStream2);
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            x.a(randomAccessFile);
        }
    }

    private String c() {
        return "dc_job_result_time_" + a();
    }

    private String d() {
        return "dc_job_result_" + a();
    }
}