package com.huawei.hms.hatool;

import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public class d1 implements g {
    private String a;
    private String b;
    private String c;
    private List<b1> d;

    public d1(List<b1> list, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    private void a() {
        d.a(q0.i(), "backup_event", n1.a(this.a, this.c, this.b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<b1> list = this.d;
        if (list == null || list.size() == 0) {
            v.d("hmsSdk", "failed events is empty");
            return;
        }
        if (c0.a(q0.i(), "cached_v2_1", q0.k() * ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)) {
            v.e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.b);
            return;
        }
        String a = n1.a(this.a, this.c);
        List<b1> list2 = c1.b(q0.i(), "cached_v2_1", a).get(a);
        if (list2 != null && list2.size() != 0) {
            this.d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        for (b1 b1Var : this.d) {
            try {
                jSONArray.put(b1Var.d());
            } catch (JSONException unused) {
                v.e("hmsSdk", "event to json error");
            }
        }
        String jSONArray2 = jSONArray.toString();
        if (jSONArray2.length() > q0.h() * ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) {
            v.e("hmsSdk", "this failed data is too long,can not writing it");
            this.d = null;
            return;
        }
        v.d("hmsSdk", "data send failed, write to cache file...reqID:" + this.b);
        d.b(q0.i(), "cached_v2_1", a, jSONArray2);
        a();
    }
}