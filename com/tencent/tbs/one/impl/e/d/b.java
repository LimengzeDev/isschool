package com.tencent.tbs.one.impl.e.d;

import android.content.Context;
import com.tencent.tbs.one.TBSOneCallback;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.d.a;
import com.tencent.tbs.one.impl.e.e;
import com.tencent.tbs.one.optional.TBSOneRuntimeExtension;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public final class b extends com.tencent.tbs.one.impl.a.b<e<d>> implements a.InterfaceC0049a {
    com.tencent.tbs.one.impl.d.a b;
    int c;
    private Context d;
    private String e;
    private String f;
    private File g;

    public b(Context context, String str, String str2, File file) {
        this.d = context;
        this.e = str;
        this.f = str2;
        this.g = file;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        com.tencent.tbs.one.impl.d.a aVar = new com.tencent.tbs.one.impl.d.a(this.d, this.f);
        this.b = aVar;
        aVar.f = this;
        aVar.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.e.d.b.1
            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, int i2) {
                b.this.a(i2);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, String str, Throwable th) {
                b bVar = b.this;
                bVar.b = null;
                bVar.a(i, str, th);
            }
        });
    }

    @Override // com.tencent.tbs.one.impl.d.a.InterfaceC0049a
    public final void a(int i, Map<String, List<String>> map, InputStream inputStream) {
        int shouldInterceptDEPSResponse;
        Context context = this.d;
        String str = this.f;
        final String str2 = this.e;
        final File file = this.g;
        g.a("[%s] Receiving DEPS response: [%d] %s", str2, Integer.valueOf(i), map);
        if (i != 200 || inputStream == null) {
            a(210, "Invalid DEPS response stream, url: " + str + ", statusCode: " + i, (Throwable) null);
            return;
        }
        TBSOneRuntimeExtension a = com.tencent.tbs.one.impl.common.a.a(context, str2);
        if (a != null && (shouldInterceptDEPSResponse = a.shouldInterceptDEPSResponse(str2, null, inputStream, file, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.d.b.2
            @Override // com.tencent.tbs.one.TBSOneCallback
            public final /* synthetic */ void onCompleted(Void r4) {
                g.a("[%s] Finished intercepting DEPS download stream by runtime extension", str2);
                b.this.c = 0;
                try {
                    b.this.a((b) e.a(e.a.EXTENSION, d.a(file)));
                } catch (TBSOneException e) {
                    b.this.a(e.getErrorCode(), e.getMessage(), e.getCause());
                }
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onError(int i2, String str3) {
                b bVar = b.this;
                bVar.c = 0;
                bVar.a(i2, str3, (Throwable) null);
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onProgressChanged(int i2, int i3) {
                b.this.a(i3);
            }
        })) != 0) {
            g.a("[%s] Intercepted DEPS download stream by runtime extension", str2);
            this.c = shouldInterceptDEPSResponse;
            return;
        }
        try {
            a((b) e.a(e.a.ONLINE, d.a(com.tencent.tbs.one.impl.a.d.a(inputStream, "utf-8", file))));
        } catch (TBSOneException e) {
            a(e.getErrorCode(), e.getMessage(), e.getCause());
        } catch (IOException e2) {
            a(305, "Failed to download online DEPS from " + str + " to " + file.getAbsolutePath(), e2);
        }
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        TBSOneRuntimeExtension a;
        super.b();
        com.tencent.tbs.one.impl.d.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
        if (this.c == 0 || (a = com.tencent.tbs.one.impl.common.a.a(this.d, this.e)) == null) {
            return;
        }
        a.cancel(this.c);
    }
}