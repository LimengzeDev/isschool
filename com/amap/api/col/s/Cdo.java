package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: HeaderAddStrategy.java */
/* renamed from: com.amap.api.col.s.do  reason: invalid class name */
public final class Cdo extends ds {
    private Context a;
    private String b;
    private cq e;
    private Object[] f;

    public Cdo(Context context, ds dsVar, cq cqVar, String str, Object... objArr) {
        super(dsVar);
        this.a = context;
        this.b = str;
        this.e = cqVar;
        this.f = objArr;
    }

    @Override // com.amap.api.col.s.ds
    protected final byte[] a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String a = bu.a(bArr);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        String a2 = bu.a(this.e.b(bu.a(b())));
        return bu.a("{\"pinfo\":\"" + a2 + "\",\"els\":[" + a + "]}");
    }

    private String b() {
        try {
            return String.format(bu.c(this.b), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            cj.c(th, "ofm", "gpj");
            return "";
        }
    }
}