package com.sina.weibo.sdk.web.b;

import android.content.Context;
import android.os.Bundle;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.web.WebData;

public abstract class b {
    protected Context Z;
    protected WebData aC;
    protected String aD;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void onComplete();

        void onError(String str);
    }

    protected abstract void a(Bundle bundle);

    public void a(a aVar) {
    }

    protected abstract void b(Bundle bundle);

    public abstract String getUrl();

    public boolean t() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b() {
    }

    public b(AuthInfo authInfo, int i, String str, String str2) {
        this.aC = new WebData(authInfo, i, str, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        this.aD = sb.toString();
    }

    public final WebData u() {
        return this.aC;
    }

    public final void setContext(Context context) {
        this.Z = context;
    }

    public final Bundle writeToBundle(Bundle bundle) {
        bundle.putParcelable("web_data", this.aC);
        int type = this.aC.getType();
        if (type == 1) {
            bundle.putInt("web_type", 1);
        } else if (type == 2) {
            bundle.putInt("web_type", 2);
        } else if (type == 3) {
            bundle.putInt("web_type", 3);
        }
        bundle.putString("_weibo_transaction", this.aD);
        a(bundle);
        return bundle;
    }

    public final void readFromBundle(Bundle bundle) {
        this.aC = (WebData) bundle.getParcelable("web_data");
        this.aD = bundle.getString("_weibo_transaction");
        b(bundle);
    }
}