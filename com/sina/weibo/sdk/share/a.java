package com.sina.weibo.sdk.share;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.sina.weibo.BuildConfig;
import com.sina.weibo.sdk.b.a;
import com.xckj.base.Constant.ISKeyConstant;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Calendar;

public final class a {
    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0139 A[EDGE_INSN: B:101:0x0139->B:50:0x0139 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6 A[Catch: all -> 0x015c, Exception -> 0x015f, TryCatch #10 {Exception -> 0x015f, all -> 0x015c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x000f, B:9:0x0017, B:23:0x0098, B:33:0x00c0, B:35:0x00c6, B:39:0x00dd, B:40:0x00e4, B:31:0x00bc, B:68:0x0158, B:69:0x015b), top: B:100:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0121 A[Catch: all -> 0x014d, Exception -> 0x0151, TryCatch #12 {Exception -> 0x0151, all -> 0x014d, blocks: (B:41:0x00fc, B:43:0x0121, B:44:0x0124), top: B:97:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0134 A[Catch: all -> 0x0149, Exception -> 0x014b, LOOP:0: B:47:0x012d->B:49:0x0134, LOOP_END, TryCatch #13 {Exception -> 0x014b, all -> 0x0149, blocks: (B:46:0x012b, B:47:0x012d, B:49:0x0134, B:50:0x0139), top: B:95:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0158 A[Catch: all -> 0x015c, Exception -> 0x015f, TRY_ENTER, TryCatch #10 {Exception -> 0x015f, all -> 0x015c, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x000f, B:9:0x0017, B:23:0x0098, B:33:0x00c0, B:35:0x00c6, B:39:0x00dd, B:40:0x00e4, B:31:0x00bc, B:68:0x0158, B:69:0x015b), top: B:100:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187 A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #12 {Exception -> 0x0183, blocks: (B:78:0x017f, B:82:0x0187), top: B:93:0x017f }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, Uri uri, int i) {
        FileOutputStream fileOutputStream;
        Cursor cursor;
        String str;
        BufferedInputStream bufferedInputStream;
        File file;
        byte[] bArr;
        int read;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            a.C0027a e = com.sina.weibo.sdk.b.a.e(context);
            String str2 = e != null ? e.packageName : "";
            if (TextUtils.isEmpty(str2)) {
                str2 = BuildConfig.APPLICATION_ID;
            }
            String str3 = "/Android/data/" + str2 + "/files/.composerTem/";
            new File(Environment.getExternalStorageDirectory().getAbsolutePath() + str3).mkdirs();
            Calendar calendar = Calendar.getInstance();
            try {
                if (ISKeyConstant.IMG_UPLOAD_KEY_FILE.equals(uri.getScheme())) {
                    str = calendar.getTimeInMillis() + uri.getLastPathSegment();
                    cursor = null;
                } else {
                    cursor = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                    if (cursor != null) {
                        try {
                            try {
                                if (cursor.moveToFirst()) {
                                    str = cursor.getString(cursor.getColumnIndex("_display_name"));
                                }
                            } catch (Exception e2) {
                                e = e2;
                                com.sina.weibo.sdk.b.c.b("WBShareTag", "share util and exception is " + e.getMessage());
                                e.printStackTrace();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                str = null;
                                if (TextUtils.isEmpty(str)) {
                                }
                                bufferedInputStream = new BufferedInputStream(new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()));
                                file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + str3 + str);
                                if (file.exists()) {
                                }
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    bArr = new byte[1444];
                                    while (true) {
                                        read = bufferedInputStream.read(bArr);
                                        if (read != -1) {
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    String path = file.getPath();
                                    try {
                                        bufferedInputStream.close();
                                        fileOutputStream.close();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                    return path;
                                } catch (Exception e4) {
                                    e = e4;
                                    bufferedInputStream2 = bufferedInputStream;
                                    try {
                                        com.sina.weibo.sdk.b.c.b("WBShareTag", "share util and error is " + e.getMessage());
                                        throw new Throwable(e);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (bufferedInputStream2 != null) {
                                            try {
                                                bufferedInputStream2.close();
                                            } catch (Exception e5) {
                                                e5.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedInputStream2 = bufferedInputStream;
                                    if (bufferedInputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    str = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Exception e6) {
                e = e6;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
                if (cursor != null) {
                }
                throw th;
            }
            if (TextUtils.isEmpty(str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(Calendar.getInstance().getTimeInMillis());
                sb.append(i == 0 ? "_sdk_temp.mp4" : "_sdk_temp.jpg");
                str = sb.toString();
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()));
            try {
                file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + str3 + str);
                if (file.exists()) {
                    file.delete();
                }
                fileOutputStream = new FileOutputStream(file);
                bArr = new byte[1444];
                while (true) {
                    read = bufferedInputStream.read(bArr);
                    if (read != -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                String path2 = file.getPath();
                bufferedInputStream.close();
                fileOutputStream.close();
                return path2;
            } catch (Exception e7) {
                e = e7;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Exception e8) {
            e = e8;
            fileOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
    }
}