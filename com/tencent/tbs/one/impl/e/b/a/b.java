package com.tencent.tbs.one.impl.e.b.a;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.impl.a.o;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.e.e;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public final class b extends com.tencent.tbs.one.impl.a.b<e<d>> {
    Context b;
    String c;
    File d;

    public b(Context context, String str, File file) {
        this.b = context;
        this.c = str;
        this.d = file;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.e.b.a.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                Context context = bVar.b;
                String str = bVar.c;
                File file = bVar.d;
                try {
                    AssetManager assets = context.getAssets();
                    InputStream open = assets.open("webkit/repo/" + str + "/DEPS");
                    if (open == null) {
                        bVar.a(324, "Failed to install deps from assets: webkit/repo/DEPS", new Throwable());
                        return;
                    }
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(open);
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    com.tencent.tbs.one.impl.a.d.a(bufferedInputStream, bufferedOutputStream);
                    com.tencent.tbs.one.impl.a.d.a(bufferedOutputStream);
                    com.tencent.tbs.one.impl.a.d.a(bufferedInputStream);
                    try {
                        bVar.a((b) e.a(e.a.BUILTIN_ASSETS, d.a(file)));
                    } catch (TBSOneException e) {
                        bVar.a(e.getErrorCode(), e.getMessage(), e.getCause());
                    }
                } catch (Throwable th) {
                    bVar.a(325, th.getMessage(), th.getCause());
                }
            }
        });
    }
}