package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* compiled from: AuthResp.java */
public class c extends WechatResp {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public boolean f = false;

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public int a() {
        return 1;
    }

    public c(Bundle bundle) {
        a(bundle);
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void a(Bundle bundle) {
        super.a(bundle);
        this.a = bundle.getString("_wxapi_sendauth_resp_token");
        this.b = bundle.getString("_wxapi_sendauth_resp_state");
        this.c = bundle.getString("_wxapi_sendauth_resp_url");
        this.d = bundle.getString("_wxapi_sendauth_resp_lang");
        this.e = bundle.getString("_wxapi_sendauth_resp_country");
        this.f = bundle.getBoolean("_wxapi_sendauth_resp_auth_result");
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void b(Bundle bundle) {
        super.b(bundle);
        bundle.putString("_wxapi_sendauth_resp_token", this.a);
        bundle.putString("_wxapi_sendauth_resp_state", this.b);
        bundle.putString("_wxapi_sendauth_resp_url", this.c);
        bundle.putString("_wxapi_sendauth_resp_lang", this.d);
        bundle.putString("_wxapi_sendauth_resp_country", this.e);
        bundle.putBoolean("_wxapi_sendauth_resp_auth_result", this.f);
    }
}