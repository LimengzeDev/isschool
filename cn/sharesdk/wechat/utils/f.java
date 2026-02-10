package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.wechat.utils.WXMediaMessage;

/* compiled from: ShowMessageFromWechatResp.java */
public class f extends m {
    public WXMediaMessage a;
    public String b;
    public String c;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 4;
    }

    public f(Bundle bundle) {
        a(bundle);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        this.b = bundle.getString("_wxapi_showmessage_req_lang");
        this.c = bundle.getString("_wxapi_showmessage_req_country");
        this.a = WXMediaMessage.a.a(bundle);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void b(Bundle bundle) {
        Bundle a = WXMediaMessage.a.a(this.a);
        super.b(a);
        bundle.putString("_wxapi_showmessage_req_lang", this.b);
        bundle.putString("_wxapi_showmessage_req_country", this.c);
        bundle.putAll(a);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean b() {
        WXMediaMessage wXMediaMessage = this.a;
        if (wXMediaMessage == null) {
            SSDKLog.b().a("checkArgs fail, message is null", new Object[0]);
            return false;
        }
        return wXMediaMessage.a();
    }
}