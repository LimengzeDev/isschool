package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;

/* compiled from: AuthReq.java */
public class b extends m {
    public String a;
    public String b;
    public String c;
    public a d;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 1;
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        this.a = bundle.getString("_wxapi_sendauth_req_scope");
        this.b = bundle.getString("_wxapi_sendauth_req_state");
        this.c = bundle.getString("_wxapi_sendauth_req_ext_data");
        a aVar = new a();
        this.d = aVar;
        aVar.b(bundle);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void b(Bundle bundle) {
        super.b(bundle);
        bundle.putString("_wxapi_sendauth_req_scope", this.a);
        bundle.putString("_wxapi_sendauth_req_state", this.b);
        bundle.putString("_wxapi_sendauth_req_ext_data", this.c);
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(bundle);
        }
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean b() {
        String str = this.a;
        if (str != null && str.length() != 0 && this.a.length() <= 1024) {
            String str2 = this.b;
            if (str2 == null || str2.length() <= 1024) {
                return true;
            }
            SSDKLog.b().a("MicroMsg.SDK.SendAuth.Req", "checkArgs fail, state is invalid");
            return false;
        }
        SSDKLog.b().a("MicroMsg.SDK.SendAuth.Req", "checkArgs fail, scope is invalid");
        return false;
    }
}