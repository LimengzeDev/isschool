package com.xckj.chaozhou.wxapi;

import android.content.Intent;
import android.os.Bundle;
import com.example.is.activities.TabActivity;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Constant.ISSPConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.BroadcastUtil;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;

public class WXPayEntryActivity extends BaseActivitySimple implements IWXAPIEventHandler {
    private IWXAPI api;

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912");
        this.api = createWXAPI;
        createWXAPI.handleIntent(getIntent(), this);
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.api.handleIntent(intent, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        if (baseResp.getType() == 5) {
            PayResp payResp = (PayResp) baseResp;
            if (payResp.errCode == 0) {
                String str = payResp.extData;
                str.hashCode();
                if (str.equals("VIP")) {
                    getApplication().getLoginInfo().setIsVip(0);
                    ToastUtil.showToast(getApplicationContext(), 2131821218);
                    SPUtils.put(this, ISSPConstant.SP_FLAG_VIP, 0);
                    ActivityController.finishAllWithoutClass(TabActivity.class);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("action.is.wxpay_callback");
                BroadcastUtil.sendIsBroadcast(this, intent);
                finish();
            } else if (payResp.errCode == -2) {
                showToastMsg(2131821534);
                finish();
            } else {
                finish();
            }
        }
    }
}