package com.mob.commons.b;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.mob.commons.C0112r;
import com.mob.commons.b.h;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;

public class p extends h {
    private a c;
    private String d;

    public p(Context context) {
        super(context);
        this.c = null;
        this.d = "100215079";
        if (!TextUtils.isEmpty(C0112r.j)) {
            this.d = C0112r.j;
        }
        NLog mobLog = MobLog.getInstance();
        mobLog.d("oamt vivo appid: " + this.d, new Object[0]);
    }

    @Override // com.mob.commons.b.h
    protected h.b b() {
        h.b bVar = new h.b();
        bVar.a = a(0);
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(int i) {
        Cursor cursor;
        String b = b(i);
        if (b == null) {
            return null;
        }
        try {
            cursor = this.a.getContentResolver().query(Uri.parse(b), null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        String string = cursor.getString(cursor.getColumnIndex(com.mob.commons.l.a("005$ff)fiBfi]h")));
                        try {
                            c(i);
                        } catch (Throwable unused) {
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        MobLog.getInstance().d(th);
                    } finally {
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        try {
                            c(i);
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
        try {
            c(i);
        } catch (Throwable unused4) {
            return null;
        }
    }

    private String b(int i) {
        if (i == 0) {
            return com.mob.commons.l.a("051eBfm,gkhgkmnneIfmfhfnfffkfffmfnfffhhkfnggfeinflfmfffkfe:h^fl2n3ggfe=hgk)fkghfk@h!flggfe4n1ijhfgghn");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i) {
        try {
            String a2 = a(i);
            if (i == 0) {
                a(a2);
            }
        } catch (Throwable unused) {
        }
    }

    private void c(int i) {
        if (i == 0 && this.c == null) {
            this.c = new a(this, 0);
            this.a.getContentResolver().registerContentObserver(Uri.parse(b(0)), true, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a extends ContentObserver {
        private int a;
        private p b;

        public a(p pVar, int i) {
            super(null);
            this.a = i;
            this.b = pVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            p pVar = this.b;
            if (pVar != null) {
                pVar.a(z, this.a);
            }
        }
    }
}