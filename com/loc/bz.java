package com.loc;

import com.hyphenate.util.HanziToPinyin;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* compiled from: StatisticsPubDataStrategy.java */
public final class bz extends ca {
    public bz() {
    }

    public bz(ca caVar) {
        super(caVar);
    }

    @Override // com.loc.ca
    protected final byte[] a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] a = x.a(stringBuffer.toString());
        byte[] bArr2 = new byte[a.length + bArr.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, 0, bArr2, a.length, bArr.length);
        return bArr2;
    }
}