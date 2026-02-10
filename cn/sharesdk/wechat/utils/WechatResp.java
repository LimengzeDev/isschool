package cn.sharesdk.wechat.utils;

import android.os.Bundle;

public abstract class WechatResp {
    public int g;
    public String h;
    public String i;
    public String j;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ErrCode {
        public static final int ERR_AUTH_DENIED = -4;
        public static final int ERR_BAN = -6;
        public static final int ERR_COMM = -1;
        public static final int ERR_OK = 0;
        public static final int ERR_SENT_FAILED = -3;
        public static final int ERR_UNSUPPORT = -5;
        public static final int ERR_USER_CANCEL = -2;
    }

    public abstract int a();

    public void b(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", a());
        bundle.putInt("_wxapi_baseresp_errcode", this.g);
        bundle.putString("_wxapi_baseresp_errstr", this.h);
        bundle.putString("_wxapi_baseresp_transaction", this.i);
        bundle.putString("_wxapi_baseresp_openId", this.j);
    }

    public void a(Bundle bundle) {
        this.g = bundle.getInt("_wxapi_baseresp_errcode");
        this.h = bundle.getString("_wxapi_baseresp_errstr");
        this.i = bundle.getString("_wxapi_baseresp_transaction");
        this.j = bundle.getString("_wxapi_baseresp_openId");
    }
}