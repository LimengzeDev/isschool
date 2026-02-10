package com.loc;

import android.util.Base64;
import com.google.common.net.HttpHeaders;
import java.nio.charset.StandardCharsets;

/* compiled from: CollectionUploader.java */
public final class cv {
    public static boolean a(byte[] bArr) {
        String str;
        if (bArr != null) {
            byte[] bArr2 = null;
            try {
                ec ecVar = new ec();
                ecVar.b.put(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
                ecVar.b.put("aps_c_src", Base64.encodeToString(ec.a().getBytes(), 2));
                ecVar.b.put("aps_c_key", Base64.encodeToString(ec.b().getBytes(), 2));
                ecVar.d = bArr;
                if (cm.a) {
                    str = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
                } else {
                    str = (cm.b ? "https://" : "http://") + "cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
                }
                ecVar.a = str;
                ed a = dq.b().a(ecVar);
                if (a != null && a.a == 200) {
                    bArr2 = a.c;
                }
                if (bArr2 != null) {
                    return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
                }
                return false;
            } catch (Exception e) {
                eb.a(e);
                return false;
            }
        }
        return false;
    }
}