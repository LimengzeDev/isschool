package com.example.is.activities.tool;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.EntranceQRcodePresenter;
import com.example.is.view.IEntranceQRcodeView;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseMVPActivity;
import java.util.HashMap;

public class EntranceQRCodeActivity extends BaseMVPActivity<IEntranceQRcodeView, EntranceQRcodePresenter> implements IEntranceQRcodeView {
    private TextView contentRefreshText;
    private TextView iconRefreshText;
    private ImageView qrcodeView;
    private LinearLayout refreshQRcode;
    private String schoolID;
    private String schoolIP;
    private String userID;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_entrance_qrcode);
        initViews();
        initData(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        this.qrcodeView = (ImageView) findViewById(R.id.img_qr_code);
        this.refreshQRcode = (LinearLayout) findViewById(R.id.layout_refresh_qrcode);
        this.iconRefreshText = (TextView) findViewById(R.id.icon_refresh_state);
        this.contentRefreshText = (TextView) findViewById(R.id.text_refresh_state);
        StatusBarUtil.initSystemBar(this, (LinearLayout) findViewById(2131362912));
        ((TextView) findViewById(2131362902)).setText(R.string.title_entrance_qrcode);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.EntranceQRCodeActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EntranceQRCodeActivity.this.finish();
            }
        });
        this.refreshQRcode.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.EntranceQRCodeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                EntranceQRCodeActivity.this.getQRcodeData();
            }
        });
        this.qrcodeView.setImageResource(R.drawable.entrance_fail);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userID = loginInfo.getUserID();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        getQRcodeData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getQRcodeData() {
        setRefreshState(1);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        ((EntranceQRcodePresenter) this.p).getEntranceQRcode(this.schoolIP + getString(R.string.method_get_entrance_qr_code), hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IEntranceQRcodeView
    public void getQRceodeSuccWithUrl(String str) {
        Glide.with((Activity) this).load(str).asBitmap().placeholder((int) R.drawable.entrance_fail).error((int) R.drawable.entrance_fail).centerCrop().into(this.qrcodeView);
        setRefreshState(2);
    }

    @Override // com.example.is.view.IEntranceQRcodeView
    public void getQRceodeSuccWithBase64(String str) {
        this.qrcodeView.setImageBitmap(stringtoBitmap(str));
        setRefreshState(2);
    }

    @Override // com.example.is.view.IEntranceQRcodeView
    public void getQRceodeFail(String str) {
        showToastMsg(str);
        setRefreshState(-1);
    }

    @Override // com.example.is.view.IEntranceQRcodeView
    public void getQRceodeFail(int i) {
        showToastMsg(i);
        setRefreshState(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRefreshState(final int i) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.EntranceQRCodeActivity.3
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    EntranceQRCodeActivity.this.refreshQRcode.setEnabled(true);
                    EntranceQRCodeActivity.this.iconRefreshText.setText(2131821155);
                    EntranceQRCodeActivity.this.contentRefreshText.setText(R.string.refresh_qrcode);
                } else if (i2 == 1) {
                    EntranceQRCodeActivity.this.refreshQRcode.setEnabled(false);
                    EntranceQRCodeActivity.this.iconRefreshText.setText(2131821157);
                    EntranceQRCodeActivity.this.contentRefreshText.setText(R.string.refresh_qrcode_loading);
                } else if (i2 != 2) {
                    EntranceQRCodeActivity.this.refreshQRcode.setEnabled(true);
                    EntranceQRCodeActivity.this.iconRefreshText.setText(2131821117);
                    EntranceQRCodeActivity.this.contentRefreshText.setText(R.string.refresh_qrcode_fail);
                    new Thread(new Runnable() { // from class: com.example.is.activities.tool.EntranceQRCodeActivity.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(2500L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            EntranceQRCodeActivity.this.setRefreshState(0);
                        }
                    }).start();
                } else {
                    EntranceQRCodeActivity.this.refreshQRcode.setEnabled(true);
                    EntranceQRCodeActivity.this.iconRefreshText.setText(2131821156);
                    EntranceQRCodeActivity.this.contentRefreshText.setText(R.string.refresh_qrcode_succ);
                    new Thread(new Runnable() { // from class: com.example.is.activities.tool.EntranceQRCodeActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(2500L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            EntranceQRCodeActivity.this.setRefreshState(0);
                        }
                    }).start();
                }
            }
        });
    }

    public Bitmap stringtoBitmap(String str) {
        try {
            byte[] decode = Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: createPersenter */
    public EntranceQRcodePresenter m169createPersenter() {
        return new EntranceQRcodePresenter();
    }

    public static void startEntranceQRcodeActivity(Context context) {
        context.startActivity(new Intent(context, EntranceQRCodeActivity.class));
    }
}