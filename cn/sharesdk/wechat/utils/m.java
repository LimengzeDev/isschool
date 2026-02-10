package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* compiled from: WechatReq.java */
public abstract class m {
    public String e;
    public String f;

    public abstract int a();

    public abstract boolean b();

    public void b(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", a());
        bundle.putString("_wxapi_basereq_transaction", this.e);
        bundle.putString("_wxapi_basereq_openid", this.f);
    }

    public void a(Bundle bundle) {
        this.e = n.a(bundle, "_wxapi_basereq_transaction");
        this.f = n.a(bundle, "_wxapi_basereq_openid");
    }
}