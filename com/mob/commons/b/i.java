package com.mob.commons.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.mob.tools.MobLog;
import java.util.ArrayList;

public class i extends h {
    private a c;
    private BroadcastReceiver d;

    public i(Context context) {
        super(context);
        this.c = new a(com.mob.commons.a.l.a("004Cel4eEejed"));
    }

    @Override // com.mob.commons.b.h
    public synchronized String d() {
        if (this.a == null) {
            return null;
        }
        return a(this.a.getApplicationContext(), this.c, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
        if (r9 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
        if (r9 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(Context context, a aVar, boolean z) {
        Cursor cursor;
        String str;
        if (aVar == null) {
            return null;
        }
        if (z || !aVar.a()) {
            try {
                cursor = context.getContentResolver().query(Uri.parse(com.mob.commons.a.l.a("036d9elHfjgfjlmmdAelegemeg>g_ejheehemfg%h;fdeg(g;emelMkgf<ejedgjedfiEm")), null, null, new String[]{aVar.a}, null);
                if (cursor != null) {
                    try {
                        cursor.moveToFirst();
                        int columnIndex = cursor.getColumnIndex(com.mob.commons.a.l.a("005>eeHehTeh!g"));
                        if (columnIndex >= 0) {
                            str = cursor.getString(columnIndex);
                            aVar.a(str);
                        } else {
                            str = null;
                        }
                        if (!z) {
                            int columnIndex2 = cursor.getColumnIndex(com.mob.commons.a.l.a("007g(fjZkRejek*g ed"));
                            if (columnIndex2 >= 0) {
                                aVar.a(cursor.getLong(columnIndex2));
                            }
                            int columnIndex3 = cursor.getColumnIndex(com.mob.commons.a.l.a("004dVeled(g"));
                            if (columnIndex3 >= 0 && cursor.getInt(columnIndex3) != 1000) {
                                e();
                            }
                        }
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            MobLog.getInstance().d(th);
                        } catch (Throwable th2) {
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } else {
            return aVar.c;
        }
    }

    private void e() {
        try {
            if (this.d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(com.mob.commons.a.l.a("044d4elegemegHg^ejheehemfgWh+fdegMg]emelUkgf6ejedemgefegdffhifheihihmhjfheiffgmeifeglgefhjehj"));
                this.d = new BroadcastReceiver() { // from class: com.mob.commons.b.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean z = false;
                            if (intent.getIntExtra(com.mob.commons.a.l.a("016Qel]kgfDffedfhelWj[ejfgfdhd=he@fk"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(com.mob.commons.a.l.a("017+el^kgf;ffedhm_ed_fi e7fkRgZgfejgjJj"))) != null) {
                                z = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (z && (stringExtra = intent.getStringExtra(com.mob.commons.a.l.a("0108el1kgfSffedgdfd1kg"))) != null && stringExtra.equals(com.mob.commons.a.l.a("004IelVeYejed"))) {
                                i.this.c.a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                if (Build.VERSION.SDK_INT < 33) {
                    this.a.registerReceiver(this.d, intentFilter, com.mob.commons.a.l.a("048d2elegemegHgIejheehemfgNh6fdeg+g2emel8kgf6ejedem(kgNekegejgjgjejelSfOemhihmhjfheiffgmeifeglgefhjehj"), null);
                } else {
                    this.a.registerReceiver(this.d, intentFilter, com.mob.commons.a.l.a("048dSelegemeg1gCejheehemfg.hYfdeg>gVemelMkgf=ejedemNkgEekegejgjgjejelLfQemhihmhjfheiffgmeifeglgefhjehj"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private String a;
        private long b;
        private String c;

        public a(String str) {
            this.a = str;
        }

        public void a(long j) {
            this.b = j;
        }

        public void a(String str) {
            this.c = str;
        }

        public boolean a() {
            return this.b > System.currentTimeMillis();
        }
    }
}