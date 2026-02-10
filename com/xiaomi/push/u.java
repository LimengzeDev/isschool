package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class u {
    private static final Set<String> a = Collections.synchronizedSet(new HashSet());

    /* renamed from: a  reason: collision with other field name */
    private Context f1066a;

    /* renamed from: a  reason: collision with other field name */
    private RandomAccessFile f1067a;

    /* renamed from: a  reason: collision with other field name */
    private String f1068a;

    /* renamed from: a  reason: collision with other field name */
    private FileLock f1069a;

    private u(Context context) {
        this.f1066a = context;
    }

    public static u a(Context context, File file) {
        com.xiaomi.channel.commonutils.logger.b.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = a;
        if (set.add(str)) {
            u uVar = new u(context);
            uVar.f1068a = str;
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                uVar.f1067a = randomAccessFile;
                uVar.f1069a = randomAccessFile.getChannel().lock();
                com.xiaomi.channel.commonutils.logger.b.c("Locked: " + str + " :" + uVar.f1069a);
                if (uVar.f1069a == null) {
                    RandomAccessFile randomAccessFile2 = uVar.f1067a;
                    if (randomAccessFile2 != null) {
                        x.a(randomAccessFile2);
                    }
                    set.remove(uVar.f1068a);
                }
                return uVar;
            } catch (Throwable th) {
                if (uVar.f1069a == null) {
                    RandomAccessFile randomAccessFile3 = uVar.f1067a;
                    if (randomAccessFile3 != null) {
                        x.a(randomAccessFile3);
                    }
                    a.remove(uVar.f1068a);
                }
                throw th;
            }
        }
        throw new IOException("abtain lock failure");
    }

    public void a() {
        com.xiaomi.channel.commonutils.logger.b.c("unLock: " + this.f1069a);
        FileLock fileLock = this.f1069a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f1069a.release();
            } catch (IOException unused) {
            }
            this.f1069a = null;
        }
        RandomAccessFile randomAccessFile = this.f1067a;
        if (randomAccessFile != null) {
            x.a(randomAccessFile);
        }
        a.remove(this.f1068a);
    }
}