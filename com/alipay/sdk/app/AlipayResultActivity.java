package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.util.l;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class AlipayResultActivity extends Activity {
    public static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void a(int i, String str, String str2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        JSONObject jSONObject;
        Bundle bundle2;
        super.onCreate(bundle);
        try {
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPReturned", "");
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("session");
            Bundle bundleExtra = intent.getBundleExtra(l.c);
            String stringExtra2 = intent.getStringExtra("scene");
            com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPSession", stringExtra);
            if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                a(stringExtra, bundleExtra);
                return;
            }
            if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                    jSONObject = jSONObject2.getJSONObject(l.c);
                    stringExtra = jSONObject2.getString("session");
                    com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPUriSession", stringExtra);
                    bundle2 = new Bundle();
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        bundle2.putString(next, jSONObject.getString(next));
                    }
                    bundleExtra = bundle2;
                } catch (Throwable th2) {
                    th = th2;
                    bundleExtra = bundle2;
                    com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, "BSPResEx", th);
                    com.alipay.sdk.app.statistic.a.a(com.alipay.sdk.app.statistic.c.b, com.alipay.sdk.app.statistic.c.Z, th);
                    if (!TextUtils.isEmpty(stringExtra)) {
                    }
                    com.alipay.sdk.app.statistic.a.b(this, "");
                    finish();
                    return;
                }
            }
            if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                com.alipay.sdk.app.statistic.a.b(this, "");
                finish();
                return;
            }
            a(stringExtra, bundleExtra);
            com.alipay.sdk.app.statistic.a.b(this, "");
            finish();
        } catch (Throwable unused) {
            finish();
        }
    }

    private void a(String str, Bundle bundle) {
        a remove = a.remove(str);
        if (remove == null) {
            return;
        }
        try {
            remove.a(bundle.getInt("endCode"), bundle.getString(l.b), bundle.getString(l.c));
        } finally {
            finish();
        }
    }
}