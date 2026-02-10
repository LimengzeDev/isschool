package com.example.xinfengis.wxapi;

import android.content.Intent;
import android.os.Bundle;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.BroadcastUtil;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;

public class WXPayEntryActivity extends BaseActivitySimple implements IWXAPIEventHandler {
    private IWXAPI api;

    public void onReq(BaseReq baseReq) {
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public void onResp(BaseResp baseResp) {
        if (baseResp.getType() == 5) {
            PayResp payResp = (PayResp) baseResp;
            if (payResp.errCode == 0) {
                String str = payResp.extData;
                str.hashCode();
                if (str.equals(ISPayConstant.PAY_FOR_VIP)) {
                    ((ISApplication) getApplication()).getLoginInfo().setIsVip(0);
                    ToastUtil.showToast(getApplicationContext(), (int) R.string.is_vipuser);
                    SPUtils.put(this, "vipFlag", 0);
                    ActivityController.finishAllWithoutClass(TabActivity.class);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction(ISBroadcastConstant.WX_PAY_CALLBACK);
                BroadcastUtil.sendIsBroadcast(this, intent);
                finish();
            } else if (payResp.errCode == -2) {
                showToastMsg(R.string.pay_cancel);
                finish();
            } else {
                finish();
            }
        }
    }
}