package com.example.is.utils.thirdparty.zbar.lib;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.ScanBoxView;
import cn.bingoogolapple.qrcode.zbar.ZBarView;
import cn.jpush.android.local.JPushConstants;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.jsonbean.ScanIsHttpJsonBean;
import com.example.is.bean.jsonbean.ScanIsJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class ScanQrcodeActivity extends BaseActivitySimple {
    private IconFontTextView addZoom;
    AlertDialog alertDialog;
    private ISApplication app;
    private String btnName;
    private String btnUrl;
    private IconFontTextView minusZoom;
    private String navicolor;
    private Button optionBtn;
    private String phone;
    QRCodeView qrCodeView;
    private String scanUrl;
    private String schoolID;
    private String schoolIP;
    private SeekBar seekZoom;
    private LinearLayout titleLayout;
    private String userID;
    private String userPsd;
    private String userType;
    private TextView webBtn;
    private final int FLAG_OPTION_BTN_GONE = -1;
    String[] permissions = {"android.permission.CAMERA", "android.permission.VIBRATE"};
    private final int permissionCode = 100;
    private boolean optBtnVisible = true;

    /* JADX WARN: Multi-variable type inference failed */
    private void checkPermission() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = this.permissions;
            if (i >= strArr.length) {
                break;
            }
            if (ContextCompat.checkSelfPermission(this, strArr[i]) != 0) {
                arrayList.add(this.permissions[i]);
            }
            i++;
        }
        if (arrayList.size() <= 0) {
            bindEvent();
        } else {
            ActivityCompat.requestPermissions(this, this.permissions, 100);
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (100 == i) {
            boolean z = false;
            for (int i2 : iArr) {
                if (i2 == -1) {
                    z = true;
                }
            }
            if (z) {
                permissionDialog();
            } else {
                bindEvent();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void permissionDialog() {
        if (this.alertDialog == null) {
            this.alertDialog = new AlertDialog.Builder(this).setTitle("提示信息").setMessage("当前应用缺少必要权限，该功能暂时无法使用。如若需要，请单击【确定】按钮前往设置中心进行权限授权。").setPositiveButton("设置", new DialogInterface.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ScanQrcodeActivity.this.cancelPermissionDialog();
                    ScanQrcodeActivity.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + ScanQrcodeActivity.this.getPackageName())));
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ScanQrcodeActivity.this.cancelPermissionDialog();
                }
            }).create();
        }
        this.alertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelPermissionDialog() {
        this.alertDialog.cancel();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_qrcode);
        setRequestedOrientation(1);
        getDatas(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            checkPermission();
        } else {
            bindEvent();
        }
    }

    private void getDatas(Bundle bundle) {
        ISApplication iSApplication = (ISApplication) getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.userType = loginInfo.getUserType();
        this.userPsd = loginInfo.getEncryptedPassword();
        this.phone = loginInfo.getPhone();
        this.schoolIP = loginInfo.getSchoolIp();
        this.navicolor = loginInfo.getNavicolor();
        Intent intent = getIntent();
        if (bundle != null) {
            this.btnName = bundle.getString("scanBtnName");
            this.btnUrl = bundle.getString("btnLinkUrl");
            this.scanUrl = bundle.getString("isScanLinkUrl");
            if (bundle.getInt("optionBtnVisible") == -1) {
                this.optBtnVisible = false;
            }
        } else if (intent != null) {
            this.btnName = intent.getStringExtra("scanBtnName");
            this.btnUrl = intent.getStringExtra("btnLinkUrl");
            this.scanUrl = intent.getStringExtra("isScanLinkUrl");
            if (intent.getIntExtra("optionBtnVisible", 0) == -1) {
                this.optBtnVisible = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bindEvent() {
        this.qrCodeView = (ZBarView) findViewById(R.id.zbarview);
        this.titleLayout = (LinearLayout) findViewById(2131362912);
        this.seekZoom = (SeekBar) findViewById(R.id.progress_camera_zoom);
        this.addZoom = findViewById(R.id.icon_add_zoom);
        this.minusZoom = findViewById(R.id.icon_minus_zoom);
        this.webBtn = (TextView) findViewById(R.id.btn_scan_data);
        this.optionBtn = (Button) findViewById(2131362559);
        this.qrCodeView.setDelegate(new QRCodeView.Delegate() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.3
            @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
            public void onScanQRCodeSuccess(String str) {
                ScanQrcodeActivity.this.vibrate();
                ScanQrcodeActivity.this.qrCodeView.stopSpot();
                ScanQrcodeActivity.this.handleDecode(str);
            }

            @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
            public void onCameraAmbientBrightnessChanged(boolean z) {
                String tipText = ScanQrcodeActivity.this.qrCodeView.getScanBoxView().getTipText();
                if (z) {
                    if (tipText.contains("\n环境过暗，请打开闪光灯")) {
                        return;
                    }
                    ScanBoxView scanBoxView = ScanQrcodeActivity.this.qrCodeView.getScanBoxView();
                    scanBoxView.setTipText(tipText + "\n环境过暗，请打开闪光灯");
                } else if (tipText.contains("\n环境过暗，请打开闪光灯")) {
                    ScanQrcodeActivity.this.qrCodeView.getScanBoxView().setTipText(tipText.substring(0, tipText.indexOf("\n环境过暗，请打开闪光灯")));
                }
            }

            @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
            public void onScanQRCodeOpenCameraError() {
                Toast.makeText((Context) ScanQrcodeActivity.this, (CharSequence) "错误", 0).show();
            }
        });
        this.qrCodeView.startCamera();
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        if (this.optBtnVisible) {
            this.optionBtn.setVisibility(0);
        } else {
            this.optionBtn.setVisibility(8);
        }
        this.optionBtn.setText(R.string.qrcode_entrance);
        this.optionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Glide.with((FragmentActivity) ScanQrcodeActivity.this).load(Environment.getExternalStorageDirectory() + "/Tencent/QQ_Images/-6dd0dd7f6aef3c4e.png").asBitmap().dontAnimate().into((BitmapRequestBuilder<String, Bitmap>) new SimpleTarget<Bitmap>(Integer.MIN_VALUE, Integer.MIN_VALUE) { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.4.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onResourceReady(Bitmap bitmap, GlideAnimation glideAnimation) {
                        ScanQrcodeActivity.this.qrCodeView.decodeQRCode(bitmap);
                    }
                });
            }
        });
        findViewById(2131362903).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ScanQrcodeActivity.this.finish();
            }
        });
        if (!IsStringUtil.isEmpty(this.btnName)) {
            this.webBtn.setVisibility(0);
            this.webBtn.setText(this.btnName);
            this.webBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FastDoubleClickUtil.fastDoubleClick() || IsStringUtil.isEmpty(ScanQrcodeActivity.this.btnUrl)) {
                        return;
                    }
                    BaseActivitySimple baseActivitySimple = ScanQrcodeActivity.this;
                    ISFirstWebviewActivity.startActivityWithUrl(baseActivitySimple, ScanQrcodeActivity.this.schoolIP + ScanQrcodeActivity.this.btnUrl, "", "");
                }
            });
        } else {
            this.webBtn.setVisibility(8);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String string = getString(R.string.scan_text, new Object[]{"ischool"});
            Log.e("cjqlog", string);
            this.qrCodeView.setTooltipText(string);
        }
    }

    protected void onStart() {
        super.onStart();
        this.qrCodeView.startCamera();
        this.qrCodeView.startSpotAndShowRect();
    }

    protected void onStop() {
        this.qrCodeView.stopCamera();
        super.onStop();
    }

    protected void onDestroy() {
        this.qrCodeView.onDestroy();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vibrate() {
        ((Vibrator) getSystemService("vibrator")).vibrate(200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleDecode(String str) {
        String str2;
        String str3;
        if (str != null) {
            if (IsStringUtil.isEmpty(str)) {
                ToastUtil.showToast(this, "Scan failed!");
                finish();
            } else if (str.startsWith("qrcodelosttime")) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(getString(R.string.qrcode_losttime));
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.7
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        ScanQrcodeActivity.this.finish();
                    }
                });
                iSAlertDialog.show();
            } else if (str.startsWith("qrcode")) {
                String str4 = this.schoolIP + getString(R.string.qrcode_login_url);
                HashMap hashMap = new HashMap();
                hashMap.put("qrcschoolid", this.schoolID);
                if ("家长".equals(this.userType)) {
                    hashMap.put("qrcuserid", this.phone);
                } else {
                    hashMap.put("qrcuserid", this.userID);
                }
                if (!IsStringUtil.isEmpty(this.userPsd)) {
                    hashMap.put("encryptFlag", String.valueOf(1));
                    hashMap.put("qrcpassword", this.userPsd);
                }
                hashMap.put("qrcwaterid", str);
                ISHttpUtils.HttpStatusPostRequest(str4, hashMap, new ISHttpCallback() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.8
                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onFailure(String str5) {
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        if (IsStringUtil.isEmpty(str5)) {
                            iSAlertDialog2.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginfaile));
                        } else {
                            iSAlertDialog2.setMessage(str5);
                        }
                        iSAlertDialog2.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                        iSAlertDialog2.show();
                    }

                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onFailure(int i) {
                        try {
                            onFailure(ScanQrcodeActivity.this.getString(i));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onSuccess(String str5) {
                        if ("1".equals(str5)) {
                            final ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                            iSAlertDialog2.setTitle(2131820695);
                            iSAlertDialog2.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginsucess));
                            iSAlertDialog2.show();
                            final Timer timer = new Timer();
                            timer.schedule(new TimerTask() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.8.1
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    iSAlertDialog2.dismiss();
                                    ScanQrcodeActivity.this.finish();
                                    timer.cancel();
                                }
                            }, 2000L);
                            return;
                        }
                        ISAlertDialog iSAlertDialog3 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                        iSAlertDialog3.setTitle(2131820695);
                        iSAlertDialog3.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginfaile));
                        iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.8.2
                            public void OnClick(ISAlertDialog iSAlertDialog4, View view) {
                                iSAlertDialog4.dismiss();
                                ScanQrcodeActivity.this.finish();
                            }
                        });
                        iSAlertDialog3.show();
                    }
                });
            } else if (str.contains("qrcode") && str.contains("&response")) {
                String substring = str.substring(str.indexOf("qrcode"), str.indexOf("&response"));
                if (substring.contains("qrcodelosttime")) {
                    ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this, 2131886361);
                    iSAlertDialog2.setTitle(2131820695);
                    iSAlertDialog2.setMessage(getString(R.string.qrcode_losttime));
                    iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.9
                        public void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                            iSAlertDialog3.dismiss();
                            ScanQrcodeActivity.this.finish();
                        }
                    });
                    iSAlertDialog2.show();
                    return;
                }
                String str5 = this.schoolIP + getString(R.string.qrcode_login_url);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("qrcschoolid", this.schoolID);
                if ("家长".equals(this.userType)) {
                    hashMap2.put("qrcuserid", this.phone);
                } else {
                    hashMap2.put("qrcuserid", this.userID);
                }
                if (!IsStringUtil.isEmpty(this.userPsd)) {
                    hashMap2.put("encryptFlag", String.valueOf(1));
                    hashMap2.put("qrcpassword", this.userPsd);
                }
                hashMap2.put("qrcwaterid", substring);
                ISHttpUtils.HttpStatusPostRequest(str5, hashMap2, new ISHttpCallback() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.10
                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onFailure(String str6) {
                        ISAlertDialog iSAlertDialog3 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                        iSAlertDialog3.setTitle(2131820695);
                        if (IsStringUtil.isEmpty(str6)) {
                            iSAlertDialog3.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginfaile));
                        } else {
                            iSAlertDialog3.setMessage(str6);
                        }
                        iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.10.1
                            public void OnClick(ISAlertDialog iSAlertDialog4, View view) {
                                iSAlertDialog4.dismiss();
                                ScanQrcodeActivity.this.finish();
                            }
                        });
                        iSAlertDialog3.show();
                    }

                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onFailure(int i) {
                        try {
                            onFailure(ScanQrcodeActivity.this.getString(i));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.example.is.utils.net.http.ISHttpCallback
                    public void onSuccess(String str6) {
                        if ("1".equals(str6)) {
                            final ISAlertDialog iSAlertDialog3 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                            iSAlertDialog3.setTitle(2131820695);
                            iSAlertDialog3.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginsucess));
                            iSAlertDialog3.show();
                            final Timer timer = new Timer();
                            timer.schedule(new TimerTask() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.10.2
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    iSAlertDialog3.dismiss();
                                    ScanQrcodeActivity.this.finish();
                                    timer.cancel();
                                }
                            }, 2000L);
                            return;
                        }
                        ISAlertDialog iSAlertDialog4 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                        iSAlertDialog4.setTitle(2131820695);
                        iSAlertDialog4.setMessage(ScanQrcodeActivity.this.getString(R.string.qrcode_loginfaile));
                        iSAlertDialog4.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.10.3
                            public void OnClick(ISAlertDialog iSAlertDialog5, View view) {
                                iSAlertDialog5.dismiss();
                                ScanQrcodeActivity.this.finish();
                            }
                        });
                        iSAlertDialog4.show();
                    }
                });
            } else if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
                ISFirstWebviewActivity.startActivityWithUrl(this, str, "", "");
                finish();
            } else if (str.toLowerCase().contains("is智慧平台")) {
                try {
                    ScanIsJsonBean scanIsJsonBean = (ScanIsJsonBean) new Gson().fromJson(str, ScanIsJsonBean.class);
                    if (scanIsJsonBean.getPtName().toLowerCase().equals("is智慧平台")) {
                        parseIsAppQrcode(scanIsJsonBean);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    ToastUtil.showToast(this, getString(2131821503));
                    finish();
                }
            } else if (str.toLowerCase().contains("is新平台")) {
                ScanIsHttpJsonBean scanIsHttpJsonBean = (ScanIsHttpJsonBean) new Gson().fromJson(str, ScanIsHttpJsonBean.class);
                if (TextUtils.isEmpty(scanIsHttpJsonBean.getUrl())) {
                    return;
                }
                getResultData(scanIsHttpJsonBean.getUrl());
            } else {
                if (IsStringUtil.isEmpty(this.scanUrl)) {
                    str2 = this.schoolIP + getString(R.string.view_scan_insert_watch);
                } else {
                    str2 = this.schoolIP + this.scanUrl;
                }
                if (str2.contains("?")) {
                    str3 = str2 + "&serialNum=" + str;
                } else {
                    str3 = str2 + "?serialNum=" + str;
                }
                ISFirstWebviewActivity.startActivityWithUrl(this, str3, "", "");
                finish();
            }
        }
    }

    private void getResultData(String str) {
        ISHttpUtils.get(str, null, null, new CommonHttpCallback<String>() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.11
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity] */
            public void onSuccess(String str2) {
                try {
                    ScanIsJsonBean scanIsJsonBean = (ScanIsJsonBean) new Gson().fromJson(str2, ScanIsJsonBean.class);
                    if (scanIsJsonBean.getPtName().toLowerCase().equals("is智慧平台")) {
                        ScanQrcodeActivity.this.parseIsAppQrcode(scanIsJsonBean);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    ?? r3 = ScanQrcodeActivity.this;
                    ToastUtil.showToast((Context) r3, r3.getString(2131821503));
                    ScanQrcodeActivity.this.finish();
                }
            }

            public void onFail(String str2, String str3) {
                ScanQrcodeActivity.this.showToastMsg(str2);
            }

            public void onFail(int i, String str2) {
                ScanQrcodeActivity.this.showToastMsg(i);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity$12  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass12 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ ScanIsJsonBean val$bean;

        AnonymousClass12(ScanIsJsonBean scanIsJsonBean) {
            this.val$bean = scanIsJsonBean;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(ScanQrcodeActivity.this).permission(new String[]{"android.permission.READ_PHONE_STATE"}).onGranted(new Action() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.12.2
                public void onAction(List<String> list) {
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    try {
                        if (AnonymousClass12.this.val$bean.getPtName().toLowerCase().equals("is智慧平台")) {
                            if (AnonymousClass12.this.val$bean.getVersion() <= 2) {
                                if (!IsStringUtil.isEmpty(AnonymousClass12.this.val$bean.getEncryptionPeople())) {
                                    if (IsStringUtil.isEmpty(ScanQrcodeActivity.this.scanUrl)) {
                                        str3 = ScanQrcodeActivity.this.schoolIP + ScanQrcodeActivity.this.getString(R.string.view_scan_write_user_data);
                                    } else {
                                        str3 = ScanQrcodeActivity.this.schoolIP + ScanQrcodeActivity.this.scanUrl;
                                    }
                                    if (str3.contains("?")) {
                                        str4 = str3 + "&ptName=" + AnonymousClass12.this.val$bean.getPtName() + "&version=" + AnonymousClass12.this.val$bean.getVersion() + "&encryptionPeople=" + AnonymousClass12.this.val$bean.getEncryptionPeople();
                                    } else {
                                        str4 = str3 + "?ptName=" + AnonymousClass12.this.val$bean.getPtName() + "&version=" + AnonymousClass12.this.val$bean.getVersion() + "&encryptionPeople=" + AnonymousClass12.this.val$bean.getEncryptionPeople();
                                    }
                                    ISFirstWebviewActivity.startActivityWithUrl(ScanQrcodeActivity.this, str4, "", "");
                                    return;
                                } else if (IsStringUtil.isEmpty(AnonymousClass12.this.val$bean.getData())) {
                                    return;
                                } else {
                                    if (!IsStringUtil.isEmpty(ScanQrcodeActivity.this.scanUrl)) {
                                        if (IsStringUtil.isEmpty(ScanQrcodeActivity.this.scanUrl)) {
                                            str = ScanQrcodeActivity.this.schoolIP + ScanQrcodeActivity.this.getString(R.string.view_scan_write_user_data);
                                        } else {
                                            str = ScanQrcodeActivity.this.schoolIP + ScanQrcodeActivity.this.scanUrl;
                                        }
                                        if (str.contains("?")) {
                                            str2 = str + "&ptName=" + AnonymousClass12.this.val$bean.getPtName() + "&version=" + AnonymousClass12.this.val$bean.getVersion() + "&data=" + AnonymousClass12.this.val$bean.getData();
                                        } else {
                                            str2 = str + "?ptName=" + AnonymousClass12.this.val$bean.getPtName() + "&version=" + AnonymousClass12.this.val$bean.getVersion() + "&data=" + AnonymousClass12.this.val$bean.getData();
                                        }
                                        ISFirstWebviewActivity.startActivityWithUrl(ScanQrcodeActivity.this, str2, "", "");
                                        return;
                                    }
                                    Intent intent = new Intent();
                                    if (!IsStringUtil.isEmpty(AnonymousClass12.this.val$bean.getData())) {
                                        intent.putExtra("scan_extra", AnonymousClass12.this.val$bean.getData());
                                    }
                                    ScanQrcodeActivity.this.setResult(-1, intent);
                                    ScanQrcodeActivity.this.finish();
                                    return;
                                }
                            }
                            ToastUtil.showToast(ScanQrcodeActivity.this, ScanQrcodeActivity.this.getString(2131821616));
                            ScanQrcodeActivity.this.finish();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        ToastUtil.showToast(ScanQrcodeActivity.this, ScanQrcodeActivity.this.getString(2131821503));
                        ScanQrcodeActivity.this.finish();
                    }
                }
            }).onDenied(new Action() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.12.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(ScanQrcodeActivity.this, new String[]{"android.permission.READ_PHONE_STATE"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(ScanQrcodeActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ScanQrcodeActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131822020);
                        iSAlertDialog2.setMessage(ScanQrcodeActivity.this.getString(2131821563));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.12.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                                ScanQrcodeActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.12.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                                ScanQrcodeActivity.this.finish();
                            }
                        });
                        return;
                    }
                    ToastUtil.showToast(ScanQrcodeActivity.this, 2131821554);
                    ScanQrcodeActivity.this.finish();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void parseIsAppQrcode(ScanIsJsonBean scanIsJsonBean) {
        String str;
        String str2;
        String str3;
        String str4;
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821576), new AnonymousClass12(scanIsJsonBean), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity.13
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    ScanQrcodeActivity.this.finish();
                }
            });
            return;
        }
        try {
            if (scanIsJsonBean.getPtName().toLowerCase().equals("is智慧平台")) {
                if (scanIsJsonBean.getVersion() <= 2) {
                    if (!IsStringUtil.isEmpty(scanIsJsonBean.getEncryptionPeople())) {
                        if (IsStringUtil.isEmpty(this.scanUrl)) {
                            str3 = this.schoolIP + getString(R.string.view_scan_write_user_data);
                        } else {
                            str3 = this.schoolIP + this.scanUrl;
                        }
                        if (str3.contains("?")) {
                            str4 = str3 + "&ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&encryptionPeople=" + scanIsJsonBean.getEncryptionPeople();
                        } else {
                            str4 = str3 + "?ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&encryptionPeople=" + scanIsJsonBean.getEncryptionPeople();
                        }
                        ISFirstWebviewActivity.startActivityWithUrl(this, str4, "", "");
                        return;
                    } else if (IsStringUtil.isEmpty(scanIsJsonBean.getData())) {
                        return;
                    } else {
                        if (!IsStringUtil.isEmpty(this.scanUrl)) {
                            if (IsStringUtil.isEmpty(this.scanUrl)) {
                                str = this.schoolIP + getString(R.string.view_scan_write_user_data);
                            } else {
                                str = this.schoolIP + this.scanUrl;
                            }
                            if (str.contains("?")) {
                                str2 = str + "&ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&data=" + scanIsJsonBean.getData();
                            } else {
                                str2 = str + "?ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&data=" + scanIsJsonBean.getData();
                            }
                            ISFirstWebviewActivity.startActivityWithUrl(this, str2, "", "");
                            return;
                        }
                        Intent intent = new Intent();
                        if (!IsStringUtil.isEmpty(scanIsJsonBean.getData())) {
                            intent.putExtra("scan_extra", scanIsJsonBean.getData());
                        }
                        setResult(-1, intent);
                        finish();
                        return;
                    }
                }
                ToastUtil.showToast(this, getString(2131821616));
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtil.showToast(this, getString(2131821503));
            finish();
        }
    }

    public static void startActivity(Activity activity, String str, String str2, String str3, int i) {
        Intent intent = new Intent(activity, ScanQrcodeActivity.class);
        intent.putExtra("optionBtnVisible", i);
        intent.putExtra("scanBtnName", str);
        intent.putExtra("btnLinkUrl", str2);
        intent.putExtra("isScanLinkUrl", str3);
        activity.startActivityForResult(intent, 10598);
    }
}