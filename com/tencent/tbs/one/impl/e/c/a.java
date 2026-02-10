package com.tencent.tbs.one.impl.e.c;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.o;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.common.e;
import com.tencent.tbs.one.impl.common.f;
import com.tencent.tbs.one.impl.e.e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

public final class a extends com.tencent.tbs.one.impl.a.b<e<File>> {
    Context b;
    String c;
    d.a d;
    File e;
    String f;
    private Bundle g;

    public a(Context context, String str, d.a aVar, File file, Bundle bundle, String str2) {
        this.b = context;
        this.c = str;
        this.d = aVar;
        this.e = file;
        this.g = bundle;
        this.f = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.e.c.a.1
            /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0111 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Context context;
                String str;
                InputStream inputStream;
                InputStream inputStream2;
                FileOutputStream fileOutputStream;
                FileOutputStream fileOutputStream2;
                Object[] objArr;
                a aVar = a.this;
                Context context2 = aVar.b;
                d.a aVar2 = aVar.d;
                File file = aVar.e;
                File a = f.a(context2);
                String str2 = aVar2.a;
                File a2 = f.a(a, str2, "MANIFEST");
                try {
                    com.tencent.tbs.one.impl.common.e a3 = com.tencent.tbs.one.impl.common.e.a(a2);
                    int i = aVar.d.c;
                    int i2 = a3.a;
                    if (i != i2) {
                        aVar.a(417, "Failed to verify version code, expected " + i + " but was " + i2, null);
                        return;
                    }
                    com.tencent.tbs.one.impl.a.d.c(file);
                    try {
                        com.tencent.tbs.one.impl.a.d.a(a2, new File(file, "MANIFEST"));
                        e.a[] aVarArr = a3.e;
                        int length = aVarArr.length;
                        MessageDigest messageDigest = null;
                        int i3 = 0;
                        while (i3 < length) {
                            e.a aVar3 = aVarArr[i3];
                            String str3 = aVar3.a;
                            File file2 = new File(file, str3);
                            if (TextUtils.isEmpty(aVar3.e)) {
                                context = context2;
                                try {
                                    com.tencent.tbs.one.impl.a.d.a(f.a(a, str2, str3), file2);
                                } catch (IOException e) {
                                    aVar.a(312, "Failed to copy builtin component file from " + a.getAbsolutePath() + " to " + file2.getAbsolutePath(), e);
                                    return;
                                }
                            } else {
                                g.a("unzip %s from url %s", str3, aVar3.e);
                                try {
                                    inputStream2 = com.tencent.tbs.one.impl.a.d.a(context2, aVar.f, aVar3.e);
                                    try {
                                        try {
                                            objArr = new Object[1];
                                        } catch (IOException e2) {
                                            e = e2;
                                        }
                                        try {
                                            objArr[0] = inputStream2;
                                            g.a("opening inputstream %s", objArr);
                                            fileOutputStream2 = new FileOutputStream(file2);
                                        } catch (IOException e3) {
                                            e = e3;
                                            fileOutputStream = null;
                                            try {
                                                StringBuilder sb = new StringBuilder("Failed to copy builtin component file from ");
                                                context = context2;
                                                sb.append(aVar3.e);
                                                sb.append(" to ");
                                                sb.append(file2.getAbsolutePath());
                                                aVar.a(318, sb.toString(), e);
                                                fileOutputStream2 = fileOutputStream;
                                                com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                                com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                                                str = aVar3.b;
                                                if (!TextUtils.isEmpty(str)) {
                                                }
                                                i3++;
                                                context2 = context;
                                            } catch (Throwable th) {
                                                th = th;
                                                inputStream = inputStream2;
                                                inputStream2 = inputStream;
                                                fileOutputStream2 = fileOutputStream;
                                                com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                                com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream = inputStream2;
                                        fileOutputStream = null;
                                        inputStream2 = inputStream;
                                        fileOutputStream2 = fileOutputStream;
                                        com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                        com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                                        throw th;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    inputStream2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                }
                                try {
                                    com.tencent.tbs.one.impl.a.d.a(inputStream2, fileOutputStream2);
                                    context = context2;
                                } catch (IOException e5) {
                                    e = e5;
                                    fileOutputStream = fileOutputStream2;
                                    StringBuilder sb2 = new StringBuilder("Failed to copy builtin component file from ");
                                    context = context2;
                                    sb2.append(aVar3.e);
                                    sb2.append(" to ");
                                    sb2.append(file2.getAbsolutePath());
                                    aVar.a(318, sb2.toString(), e);
                                    fileOutputStream2 = fileOutputStream;
                                    com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                    com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                                    str = aVar3.b;
                                    if (!TextUtils.isEmpty(str)) {
                                    }
                                    i3++;
                                    context2 = context;
                                } catch (Throwable th4) {
                                    th = th4;
                                    com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                    com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                                    throw th;
                                }
                                com.tencent.tbs.one.impl.a.d.a(inputStream2);
                                com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                            }
                            str = aVar3.b;
                            if (!TextUtils.isEmpty(str)) {
                                if (messageDigest == null) {
                                    try {
                                        messageDigest = com.tencent.tbs.one.impl.e.f.a();
                                    } catch (TBSOneException e6) {
                                        aVar.a(e6.getErrorCode(), e6.getMessage(), e6.getCause());
                                        return;
                                    }
                                }
                                com.tencent.tbs.one.impl.e.f.a(messageDigest, file2, str);
                            }
                            i3++;
                            context2 = context;
                        }
                        aVar.a((a) com.tencent.tbs.one.impl.e.e.a(e.a.BUILTIN, file));
                    } catch (IOException e7) {
                        aVar.a(312, "Failed to copy builtin component file from " + a.getAbsolutePath() + " to " + a2.getAbsolutePath(), e7);
                    }
                } catch (TBSOneException e8) {
                    aVar.a(e8.getErrorCode(), e8.getMessage(), e8.getCause());
                }
            }
        });
    }
}