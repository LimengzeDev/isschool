package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;

/* compiled from: NearbyDeleteHandler.java */
public final class t extends b<String, Integer> {
    private Context k;
    private String l;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return j();
    }

    public t(Context context, String str) {
        super(context, str);
        this.k = context;
        this.l = str;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    protected final String a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(bi.f(this.k));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.l);
        return stringBuffer.toString();
    }

    private static Integer j() throws AMapException {
        return 0;
    }

    @Override // com.amap.api.col.s.dd
    public final String h() {
        return h.c() + "/nearby/data/delete";
    }
}