package com.huawei.hms.hatool;

import com.heytap.mcssdk.constant.Constants;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

public class m1 {
    private static m1 b = new m1();
    private a a = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a {
        String a;
        String b;
        long c = 0;

        a() {
        }

        void a(long j) {
            m1.this.a.c = j;
        }

        void a(String str) {
            m1.this.a.b = str;
        }

        void b(String str) {
            m1.this.a.a = str;
        }
    }

    public static m1 d() {
        return b;
    }

    public String a() {
        return this.a.b;
    }

    public void a(String str, String str2) {
        long b2 = b();
        String b3 = w0.b(str, str2);
        if (b3 == null || b3.isEmpty()) {
            v.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (b2 == 0) {
            b2 = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - b2 <= Constants.MILLS_OF_LAUNCH_INTERVAL) {
            return;
        }
        String generateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        String a2 = h0.a(b3, generateSecureRandomStr);
        this.a.a(b2);
        this.a.b(generateSecureRandomStr);
        this.a.a(a2);
    }

    public long b() {
        return this.a.c;
    }

    public String c() {
        return this.a.a;
    }
}