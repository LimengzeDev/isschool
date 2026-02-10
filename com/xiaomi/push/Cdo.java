package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xiaomi.push.af;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.do  reason: invalid class name */
public class Cdo extends af.a {
    private Context a;

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f295a;

    /* renamed from: a  reason: collision with other field name */
    private com.xiaomi.push.service.ah f296a;

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo149a() {
        return "1";
    }

    public Cdo(Context context) {
        this.a = context;
        this.f295a = context.getSharedPreferences("mipush_extra", 0);
        this.f296a = com.xiaomi.push.service.ah.a(context);
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.a.getFilesDir(), "push_cdata.data");
        if (!av.c(this.a)) {
            if (file.length() > 1863680) {
                file.delete();
            }
        } else if (!m240a() && file.exists()) {
            List<go> a = a(file);
            if (!aa.a(a)) {
                int size = a.size();
                if (size > 4000) {
                    a = a.subList(size - 4000, size);
                }
                gz gzVar = new gz();
                gzVar.a(a);
                byte[] a2 = x.a(hq.a(gzVar));
                hf hfVar = new hf(ErrorCodeUtil.ERROR_UNKNOWN, false);
                hfVar.c(gq.DataCollection.f561a);
                hfVar.a(a2);
                dg m235a = dh.a().m235a();
                if (m235a != null) {
                    m235a.a(hfVar, gg.Notification, null);
                }
                a();
            }
            file.delete();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m240a() {
        if (av.d(this.a)) {
            return false;
        }
        if ((av.f(this.a) || av.e(this.a)) && !c()) {
            return true;
        }
        return (av.g(this.a) && !b()) || av.h(this.a);
    }

    private boolean b() {
        if (this.f296a.a(gl.Upload3GSwitch.a(), true)) {
            return Math.abs((System.currentTimeMillis() / 1000) - this.f295a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f296a.a(gl.Upload3GFrequency.a(), 432000)));
        }
        return false;
    }

    private boolean c() {
        if (this.f296a.a(gl.Upload4GSwitch.a(), true)) {
            return Math.abs((System.currentTimeMillis() / 1000) - this.f295a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f296a.a(gl.Upload4GFrequency.a(), 259200)));
        }
        return false;
    }

    private void a() {
        SharedPreferences.Editor edit = this.f295a.edit();
        edit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        edit.commit();
    }

    private List<go> a(File file) {
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        dg m235a = dh.a().m235a();
        String a = m235a == null ? "" : m235a.a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (dk.a) {
            try {
                File file2 = new File(this.a.getFilesDir(), "push_cdata.lock");
                x.m732a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock lock = randomAccessFile.getChannel().lock();
                    try {
                        fileInputStream = new FileInputStream(file);
                        while (fileInputStream.read(bArr) == 4) {
                            try {
                                int a2 = z.a(bArr);
                                byte[] bArr2 = new byte[a2];
                                if (fileInputStream.read(bArr2) != a2) {
                                    break;
                                }
                                byte[] a3 = dj.a(a, bArr2);
                                if (a3 != null && a3.length != 0) {
                                    go goVar = new go();
                                    hq.a(goVar, a3);
                                    arrayList.add(goVar);
                                    a(goVar);
                                }
                            } catch (Exception unused) {
                                fileLock = lock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                x.a((Closeable) fileInputStream);
                                x.a(randomAccessFile);
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                fileLock = lock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                x.a((Closeable) fileInputStream);
                                x.a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (lock != null && lock.isValid()) {
                            try {
                                lock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        x.a((Closeable) fileInputStream);
                    } catch (Exception unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Exception unused6) {
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                fileInputStream = null;
            }
            x.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a(go goVar) {
        if (goVar.f552a != gi.AppInstallList || goVar.f553a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor edit = this.f295a.edit();
        edit.putLong("dc_job_result_time_4", goVar.f551a);
        edit.putString("dc_job_result_4", bc.a(goVar.f553a));
        edit.commit();
    }
}