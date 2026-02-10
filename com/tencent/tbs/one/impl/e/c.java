package com.tencent.tbs.one.impl.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.tbs.one.TBSOneErrorCodes;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.e.e;
import java.io.File;

public final class c extends com.tencent.tbs.one.impl.a.c<e<File>> {
    private d.a e;
    private com.tencent.tbs.one.impl.a.b<e<File>> f;
    private File g;
    private Context h;

    public c(Context context, d.a aVar, com.tencent.tbs.one.impl.a.b<e<File>> bVar, File file, int i) {
        super(com.tencent.tbs.one.impl.common.f.e(file, ".lock"), i);
        this.e = aVar;
        this.f = bVar;
        this.g = file;
        this.h = context;
    }

    @Override // com.tencent.tbs.one.impl.a.c, com.tencent.tbs.one.impl.a.b
    public final void a(int i, String str, Throwable th) {
        File file = this.g;
        com.tencent.tbs.one.impl.a.d.b(file);
        f.f(file);
        super.a(i, str, th);
    }

    @Override // com.tencent.tbs.one.impl.a.c, com.tencent.tbs.one.impl.a.b
    public final void a(e<File> eVar) {
        com.tencent.tbs.one.impl.a.g.a("ExclusiveComponentInstallationJob finish try to doDex2oat", new Object[0]);
        File file = eVar.b;
        try {
            String str = this.e.a;
            String[] strArr = com.tencent.tbs.one.impl.common.e.a(new File(file, "MANIFEST")).c;
            if (strArr != null && strArr.length > 0 && !TextUtils.isEmpty(strArr[0])) {
                File[] fileArr = {new File(file, strArr[0])};
                com.tencent.tbs.one.impl.a.g.a("do dexopt for component %s,entryClass=%s,installDir=%s", str, fileArr[0], file);
                com.tencent.tbs.one.impl.c.a.c.a(this.h, fileArr, file.getAbsolutePath(), file.getAbsolutePath(), null, false, null, false, false);
            }
        } catch (Throwable th) {
            com.tencent.tbs.one.impl.a.g.c("exception occured in dex2oat,exception=%s", Log.getStackTraceString(th));
        }
        f.f(this.g);
        super.a((c) eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.c
    public final void a(Exception exc) {
        a(TBSOneErrorCodes.WAIT_COMPONENT_LOCK_TIMEOUT, "Failed to wait for component installation lock " + this.g, exc);
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        super.b();
        this.f.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.c
    public final void c() {
        File file = this.g;
        if (f.g(file)) {
            if (file.exists()) {
                a(e.a(e.a.EXISTING, file));
                return;
            }
            f.e(file);
        } else if (file.exists()) {
            com.tencent.tbs.one.impl.a.d.b(file);
        }
        this.f.a(new m<e<File>>() { // from class: com.tencent.tbs.one.impl.e.c.1
            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, int i2) {
                c.this.a(i2);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i, String str, Throwable th) {
                c.this.a(i, str, th);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final /* bridge */ /* synthetic */ void a(e<File> eVar) {
                c.this.a(eVar);
            }
        });
    }
}