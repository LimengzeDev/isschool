package com.example.is.wxapi;

import android.content.Intent;
import android.os.Bundle;
import cn.sharesdk.wechat.utils.WXMediaMessage;
import cn.sharesdk.wechat.utils.WechatHandlerActivity;
import com.example.is.ISApplication;
import com.example.is.activities.login.TacticsAgreeActvity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.jsonbean.WechatOpenAppExtJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.OpenAppUtil;
import com.google.gson.Gson;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;

public class WXEntryActivity extends WechatHandlerActivity implements IWXAPIEventHandler {
    private IWXAPI api;

    @Override // cn.sharesdk.wechat.utils.WechatHandlerActivity
    public void onShowMessageFromWXReq(WXMediaMessage wXMediaMessage) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.wechat.utils.WechatHandlerActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912", false);
        this.api = createWXAPI;
        createWXAPI.handleIntent(getIntent(), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.wechat.utils.WechatHandlerActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.api.handleIntent(intent, this);
        finish();
    }

    public void onReq(BaseReq baseReq) {
        if (baseReq.getType() == 4 && (baseReq instanceof ShowMessageFromWX.Req)) {
            WechatOpenAppExtJsonBean wechatOpenAppExtJsonBean = (WechatOpenAppExtJsonBean) new Gson().fromJson(((ShowMessageFromWX.Req) baseReq).message.messageExt, WechatOpenAppExtJsonBean.class);
            if (wechatOpenAppExtJsonBean != null) {
                LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
                String viewFlag = wechatOpenAppExtJsonBean.getViewFlag();
                viewFlag.hashCode();
                if (viewFlag.equals("webview")) {
                    if (loginInfo.isLoginFlag()) {
                        ISFirstWebviewActivity.startActivityWithUrl(this, BaseStringUtil.getUnNullString(wechatOpenAppExtJsonBean.getViewParam()), "", "");
                    } else {
                        OpenAppUtil.OPEN_APP_LAUNCHER_FLAG = wechatOpenAppExtJsonBean.getViewFlag();
                        OpenAppUtil.OPEN_APP_LAUNCHER_PARAM = BaseStringUtil.getUnNullString(wechatOpenAppExtJsonBean.getViewParam());
                        startActivity(new Intent(this, TacticsAgreeActvity.class));
                    }
                } else {
                    startActivity(new Intent(this, TacticsAgreeActvity.class));
                }
            } else {
                startActivity(new Intent(this, TacticsAgreeActvity.class));
            }
        }
        finish();
    }

    public void onResp(BaseResp baseResp) {
        if (baseResp.getType() == 2) {
            finish();
            return;
        }
        int i = baseResp.errCode;
        if (i == -4) {
            ToastUtil.showToast(this, "拒绝了微信登录");
            finish();
        } else if (i == -2) {
            ToastUtil.showToast(this, "取消了微信登录");
            finish();
        } else if (i == 0) {
            finish();
        } else {
            ToastUtil.showToast(this, "微信登录失败");
            finish();
        }
    }

    @Override // cn.sharesdk.wechat.utils.WechatHandlerActivity
    public void onGetMessageFromWXReq(WXMediaMessage wXMediaMessage) {
        synchronized (getApplication()) {
            startActivity(getPackageManager().getLaunchIntentForPackage(getPackageName()));
        }
    }
}