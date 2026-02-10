package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* compiled from: AuthOptions.java */
public class a {
    public String a;
    public int b = -1;

    public void a(Bundle bundle) {
        bundle.putString("_wxapi_sendauth_options_callback_classname", this.a);
        bundle.putInt("_wxapi_sendauth_options_callback_flags", this.b);
    }

    public void b(Bundle bundle) {
        this.a = n.a(bundle, "_wxapi_sendauth_options_callback_classname");
        this.b = n.a(bundle, "_wxapi_sendauth_options_callback_flags", -1);
    }
}