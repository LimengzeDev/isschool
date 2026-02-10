package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;

public class ad {
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9 A[Catch: all -> 0x00ed, IOException -> 0x00f0, LOOP:0: B:42:0x00d3->B:44:0x00d9, LOOP_END, TRY_LEAVE, TryCatch #7 {IOException -> 0x00f0, all -> 0x00ed, blocks: (B:41:0x00cf, B:42:0x00d3, B:44:0x00d9), top: B:71:0x00cf }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean b(Context context, String str, long j) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2;
        File file = new File(context.getFilesDir(), "/.vdevdir/");
        if (w.m731a(file)) {
            File file2 = new File(file, "lcfp");
            ArrayList<String> arrayList = new ArrayList();
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = str + Constants.COLON_SEPARATOR + context.getPackageName() + Constants.ACCEPT_TIME_SEPARATOR_SP + currentTimeMillis;
            if (file2.exists()) {
                try {
                    bufferedReader2 = new BufferedReader(new FileReader(file2));
                    while (true) {
                        try {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                String[] split = readLine.split(Constants.COLON_SEPARATOR);
                                if (split.length == 2) {
                                    if (TextUtils.equals(split[0], String.valueOf(str))) {
                                        String[] split2 = split[1].split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        if (split2.length == 2) {
                                            long parseLong = Long.parseLong(split2[1]);
                                            if (!TextUtils.equals(split2[0], context.getPackageName()) && ((float) Math.abs(currentTimeMillis - parseLong)) < ((float) (1000 * j)) * 0.9f) {
                                                x.a(bufferedReader2);
                                                return false;
                                            }
                                        }
                                    } else {
                                        arrayList.add(readLine);
                                    }
                                }
                            } catch (Exception unused) {
                                arrayList.clear();
                                x.a(bufferedReader2);
                                arrayList.add(str2);
                                bufferedWriter2 = new BufferedWriter(new FileWriter(file2));
                                while (r0.hasNext()) {
                                }
                                x.a(bufferedWriter2);
                                return true;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            x.a(bufferedReader);
                            throw th;
                        }
                    }
                } catch (Exception unused2) {
                    bufferedReader2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    x.a(bufferedReader);
                    throw th;
                }
            } else if (!x.m732a(file2)) {
                return true;
            }
            arrayList.add(str2);
            try {
                bufferedWriter2 = new BufferedWriter(new FileWriter(file2));
            } catch (IOException e) {
                e = e;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
            }
            try {
                for (String str3 : arrayList) {
                    bufferedWriter2.write(str3);
                    bufferedWriter2.newLine();
                    bufferedWriter2.flush();
                }
                x.a(bufferedWriter2);
            } catch (IOException e2) {
                e = e2;
                bufferedWriter = bufferedWriter2;
                try {
                    com.xiaomi.channel.commonutils.logger.b.d(e.toString());
                    x.a(bufferedWriter);
                    return true;
                } catch (Throwable th4) {
                    th = th4;
                    x.a(bufferedWriter);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedWriter = bufferedWriter2;
                x.a(bufferedWriter);
                throw th;
            }
            return true;
        }
        return true;
    }

    public static boolean a(Context context, String str, long j) {
        RandomAccessFile randomAccessFile;
        FileLock fileLock = null;
        try {
            File file = new File(context.getFilesDir(), "/.vdevdir/");
            if (!w.m731a(file)) {
                x.a((Closeable) null);
                return true;
            }
            File file2 = new File(file, "lcfp.lock");
            x.m732a(file2);
            randomAccessFile = new RandomAccessFile(file2, "rw");
            try {
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    boolean b = b(context, str, j);
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    x.a(randomAccessFile);
                    return b;
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    x.a(randomAccessFile);
                    return true;
                }
            } catch (Throwable th) {
                th = th;
                if (fileLock != null && fileLock.isValid()) {
                    try {
                        fileLock.release();
                    } catch (IOException unused3) {
                    }
                }
                x.a(randomAccessFile);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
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
    }
}