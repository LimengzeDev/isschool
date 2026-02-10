package com.tencent.tbs.logger.file.naming;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class a implements d {
    ThreadLocal<SimpleDateFormat> a = new C0040a();

    /* renamed from: com.tencent.tbs.logger.file.naming.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class C0040a extends ThreadLocal<SimpleDateFormat> {
        C0040a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        }
    }

    @Override // com.tencent.tbs.logger.file.naming.d
    public String a(com.tencent.tbs.logger.d dVar) {
        long currentTimeMillis = dVar != null ? dVar.a : System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = this.a.get();
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        return simpleDateFormat.format(new Date(currentTimeMillis));
    }

    @Override // com.tencent.tbs.logger.file.naming.d
    public boolean a() {
        return true;
    }
}