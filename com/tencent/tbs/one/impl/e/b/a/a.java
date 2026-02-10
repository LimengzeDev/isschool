package com.tencent.tbs.one.impl.e.b.a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.one.TBSOneException;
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
    private Bundle f;
    private String g;

    public a(Context context, String str, d.a aVar, File file, Bundle bundle, String str2) {
        this.b = context;
        this.c = str;
        this.d = aVar;
        this.e = file;
        this.f = bundle;
        this.g = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.e.b.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                e.a[] aVarArr;
                a aVar = a.this;
                Context context = aVar.b;
                String str = aVar.c;
                d.a aVar2 = aVar.d;
                File file = aVar.e;
                File a = f.a(context);
                com.tencent.tbs.one.impl.a.d.c(file);
                File file2 = new File(file, "MANIFEST");
                String str2 = "webkit/repo/" + str + "/components/" + aVar2.a + "/" + aVar2.c;
                try {
                    InputStream open = aVar.b.getAssets().open(str2 + "/MANIFEST");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    com.tencent.tbs.one.impl.a.d.a(open, fileOutputStream);
                    com.tencent.tbs.one.impl.a.d.a(fileOutputStream);
                    com.tencent.tbs.one.impl.common.e a2 = com.tencent.tbs.one.impl.common.e.a(file2);
                    int i = aVar.d.c;
                    int i2 = a2.a;
                    MessageDigest messageDigest = null;
                    if (i != i2) {
                        aVar.a(417, "Failed to verify version code, expected " + i + " but was " + i2, null);
                        return;
                    }
                    for (e.a aVar3 : a2.e) {
                        String str3 = aVar3.a;
                        File file3 = new File(file, str3);
                        String str4 = str2 + "/" + str3;
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                            com.tencent.tbs.one.impl.a.d.a(aVar.b.getAssets().open(str4), fileOutputStream2);
                            com.tencent.tbs.one.impl.a.d.a(fileOutputStream2);
                            String str5 = aVar3.b;
                            if (!TextUtils.isEmpty(str5)) {
                                if (messageDigest == null) {
                                    try {
                                        messageDigest = com.tencent.tbs.one.impl.e.f.a();
                                    } catch (TBSOneException e) {
                                        aVar.a(e.getErrorCode(), e.getMessage(), e.getCause());
                                        return;
                                    }
                                }
                                com.tencent.tbs.one.impl.e.f.a(messageDigest, file3, str5);
                            }
                        } catch (IOException e2) {
                            aVar.a(326, "Failed to copy builtin component file from " + a.getAbsolutePath() + " to " + file3.getAbsolutePath(), e2);
                            return;
                        }
                    }
                    aVar.a((a) com.tencent.tbs.one.impl.e.e.a(e.a.BUILTIN_ASSETS, file));
                } catch (Throwable th) {
                    aVar.a(327, th.getMessage(), th.getCause());
                }
            }
        });
    }
}