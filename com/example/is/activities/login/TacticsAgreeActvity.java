package com.example.is.activities.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.example.is.R;
import com.example.is.bean.jsonbean.UrlSchemeJsonBean;
import com.example.is.utils.tool.InitSDKUtil;
import com.example.is.utils.tool.ServeTacticsUtil;
import com.example.is.utils.tool.SignCheck;
import com.google.gson.Gson;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;
import java.io.File;
import java.net.URLDecoder;

public class TacticsAgreeActvity extends BaseActivitySimple {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!new SignCheck(this, "968bda605a07148d387c19e323a19a3f").check()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(getString(R.string.apk_file_exception, new Object[]{"http://app.ispt.com.cn/APP/ISandroid.apk"}));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.TacticsAgreeActvity.1
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    ActivityController.finishAll();
                    System.exit(0);
                }
            });
            iSAlertDialog.show();
        } else if (isDeviceRooted()) {
            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this, 2131886361);
            iSAlertDialog2.setTitle(2131820695);
            iSAlertDialog2.setMessage(getString(R.string.phone_is_root));
            iSAlertDialog2.setCancelable(false);
            iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.TacticsAgreeActvity.2
                public void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                    iSAlertDialog3.dismiss();
                    ActivityController.finishAll();
                    System.exit(0);
                }
            });
            iSAlertDialog2.show();
        } else {
            setTheme(R.style.AppBaseTheme);
            requestWindowFeature(1);
            setContentView(R.layout.load_image);
            StatusBarUtil.initLoadSystemBar(this);
            if (!((Boolean) SPUtils.get(this, "isAgreeTactics", false)).booleanValue()) {
                ServeTacticsUtil.showServeTacticsAlert(this, null, new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.activities.login.TacticsAgreeActvity.3
                    @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                    public void onSuccess() {
                        TacticsAgreeActvity.this.initSDKAndStartLoad();
                    }

                    @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                    public void onFailed() {
                        InputUserAndPasswordActvity.startInputUserAndPasswordActivity(TacticsAgreeActvity.this, false, false);
                        TacticsAgreeActvity.this.finish();
                    }
                });
            } else {
                initSDKAndStartLoad();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initSDKAndStartLoad() {
        if (getIntent() != null && "android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.getData() == null) {
                return;
            }
            InitSDKUtil.initSDK(getApplication());
            try {
                UrlSchemeJsonBean urlSchemeJsonBean = (UrlSchemeJsonBean) new Gson().fromJson(AESCodingUtils.aES128Decrypt_UrlSafe(URLDecoder.decode(intent.getData().getQueryParameter("key"), "UTF-8"), "1qazxsw23edczxcv"), UrlSchemeJsonBean.class);
                if (System.currentTimeMillis() - urlSchemeJsonBean.getTimestamp() >= 300000) {
                    InitSDKUtil.initSDK(getApplication());
                    startActivity(new Intent((Context) this, (Class<?>) LoadActivity.class));
                    finish();
                } else {
                    Intent intent2 = new Intent((Context) this, (Class<?>) LoadActivity.class);
                    intent2.putExtra("schoolID", urlSchemeJsonBean.getSchoolID());
                    intent2.putExtra("userId", urlSchemeJsonBean.getUserId());
                    intent2.putExtra("userPassword", urlSchemeJsonBean.getUserPassword());
                    startActivity(intent2);
                    finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
                InitSDKUtil.initSDK(getApplication());
                startActivity(new Intent((Context) this, (Class<?>) LoadActivity.class));
                finish();
            }
        } else if (getIntent() != null && "com.xctec.startAPP".equals(getIntent().getAction())) {
            InitSDKUtil.initSDK(getApplication());
            Intent intent3 = new Intent((Context) this, (Class<?>) LoadActivity.class);
            intent3.putExtra("launcherTarget", "com.xckj.ChatHome");
            startActivity(intent3);
            finish();
        } else {
            InitSDKUtil.initSDK(getApplication());
            startActivity(new Intent((Context) this, (Class<?>) LoadActivity.class));
            finish();
        }
    }

    public boolean isDeviceRooted() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su"};
        for (int i = 0; i < 4; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }
}