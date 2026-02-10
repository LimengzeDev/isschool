package com.example.is.utils.thirdparty.zbar.lib;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.zbar.ZBarView;
import cn.jpush.android.local.JPushConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.jsonbean.ScanIsJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

public class RecognizeQrcodeUtil extends PopupWindow {
    private Activity activity;
    private ZBarView mZBarView;
    private String phone;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String userPsd;
    private String userType;
    private String webServerUrl;

    public RecognizeQrcodeUtil(Activity activity) {
        this.activity = activity;
        LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.userType = loginInfo.getUserType();
        this.userPsd = loginInfo.getEncryptedPassword();
        this.phone = loginInfo.getPhone();
        this.schoolIP = loginInfo.getSchoolIp();
        this.webServerUrl = loginInfo.getWebServiceUrl();
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.layout_recognize_qrcode, (ViewGroup) null);
        this.mZBarView = (ZBarView) inflate.findViewById(R.id.zbarview);
        setContentView(inflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (RecognizeQrcodeUtil.this.mZBarView != null) {
                    RecognizeQrcodeUtil.this.mZBarView.onDestroy();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 implements Runnable {
        Bitmap bitmap;
        final /* synthetic */ Bitmap val$mBitmap;

        AnonymousClass2(Bitmap bitmap) {
            this.val$mBitmap = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.bitmap = this.val$mBitmap;
                RecognizeQrcodeUtil.this.mZBarView.setDelegate(new QRCodeView.Delegate() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.2.1
                    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
                    public void onScanQRCodeSuccess(String str) {
                        RecognizeQrcodeUtil.this.mZBarView.stopSpot();
                        if (str == null || str.isEmpty()) {
                            ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, (int) R.string.recognize_failed);
                        } else {
                            RecognizeQrcodeUtil.this.handleDecode(str);
                        }
                        AnonymousClass2.this.bitmap.recycle();
                        RecognizeQrcodeUtil.this.dismiss();
                    }

                    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
                    public void onCameraAmbientBrightnessChanged(boolean z) {
                        Log.e("cjqlog", "onCameraAmbientBrightnessChanged ");
                    }

                    @Override // cn.bingoogolapple.qrcode.core.QRCodeView.Delegate
                    public void onScanQRCodeOpenCameraError() {
                        Log.e("cjqlog", "onScanQRCodeOpenCameraError ");
                    }
                });
                RecognizeQrcodeUtil.this.mZBarView.startCamera();
                RecognizeQrcodeUtil.this.mZBarView.startSpotAndShowRect();
                RecognizeQrcodeUtil.this.mZBarView.decodeQRCode(this.bitmap);
            } catch (Exception e) {
                e.printStackTrace();
                ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, (int) R.string.recognize_failed);
                RecognizeQrcodeUtil.this.dismiss();
            }
        }
    }

    public void recognizeQrcode(Bitmap bitmap) {
        new Thread(new AnonymousClass2(bitmap)).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$result;

        AnonymousClass3(String str) {
            this.val$result = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            RecognizeQrcodeUtil.this.mZBarView.stopSpot();
            RecognizeQrcodeUtil.this.mZBarView.stopCamera();
            String str2 = this.val$result;
            if (str2 != null) {
                if (IsStringUtil.isEmpty(str2)) {
                    ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, "Scan failed!");
                } else if (this.val$result.startsWith("qrcodelosttime")) {
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                    iSAlertDialog.setTitle(2131820695);
                    iSAlertDialog.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_losttime));
                    iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                    iSAlertDialog.show();
                } else if (this.val$result.startsWith("qrcode")) {
                    String str3 = RecognizeQrcodeUtil.this.schoolIP + RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_login_url);
                    HashMap hashMap = new HashMap();
                    hashMap.put("qrcschoolid", RecognizeQrcodeUtil.this.schoolID);
                    if ("家长".equals(RecognizeQrcodeUtil.this.userType)) {
                        hashMap.put("qrcuserid", RecognizeQrcodeUtil.this.phone);
                    } else {
                        hashMap.put("qrcuserid", RecognizeQrcodeUtil.this.userID);
                    }
                    if (!IsStringUtil.isEmpty(RecognizeQrcodeUtil.this.userPsd)) {
                        hashMap.put("encryptFlag", String.valueOf(1));
                        hashMap.put("qrcpassword", RecognizeQrcodeUtil.this.userPsd);
                    }
                    hashMap.put("qrcwaterid", this.val$result);
                    ISHttpUtils.HttpStatusPostRequest(str3, hashMap, new ISHttpCallback() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.3.1
                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onFailure(String str4) {
                            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                            iSAlertDialog2.setTitle(2131820695);
                            if (IsStringUtil.isEmpty(str4)) {
                                iSAlertDialog2.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginfaile));
                            } else {
                                iSAlertDialog2.setMessage(str4);
                            }
                            iSAlertDialog2.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                            iSAlertDialog2.show();
                        }

                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onFailure(int i) {
                            try {
                                onFailure(RecognizeQrcodeUtil.this.activity.getString(i));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onSuccess(String str4) {
                            if ("1".equals(str4)) {
                                final ISAlertDialog iSAlertDialog2 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                                iSAlertDialog2.setTitle(2131820695);
                                iSAlertDialog2.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginsucess));
                                iSAlertDialog2.show();
                                final Timer timer = new Timer();
                                timer.schedule(new TimerTask() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.3.1.1
                                    @Override // java.util.TimerTask, java.lang.Runnable
                                    public void run() {
                                        iSAlertDialog2.dismiss();
                                        RecognizeQrcodeUtil.this.activity.finish();
                                        timer.cancel();
                                    }
                                }, 2000L);
                                return;
                            }
                            ISAlertDialog iSAlertDialog3 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                            iSAlertDialog3.setTitle(2131820695);
                            iSAlertDialog3.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginfaile));
                            iSAlertDialog3.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                            iSAlertDialog3.show();
                        }
                    });
                } else if (this.val$result.contains("qrcode") && this.val$result.contains("&response")) {
                    String str4 = this.val$result;
                    String substring = str4.substring(str4.indexOf("qrcode"), this.val$result.indexOf("&response"));
                    if (substring.contains("qrcodelosttime")) {
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        iSAlertDialog2.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_losttime));
                        iSAlertDialog2.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                        iSAlertDialog2.show();
                        return;
                    }
                    String str5 = RecognizeQrcodeUtil.this.schoolIP + RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_login_url);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("qrcschoolid", RecognizeQrcodeUtil.this.schoolID);
                    if ("家长".equals(RecognizeQrcodeUtil.this.userType)) {
                        hashMap2.put("qrcuserid", RecognizeQrcodeUtil.this.phone);
                    } else {
                        hashMap2.put("qrcuserid", RecognizeQrcodeUtil.this.userID);
                    }
                    if (!IsStringUtil.isEmpty(RecognizeQrcodeUtil.this.userPsd)) {
                        hashMap2.put("encryptFlag", String.valueOf(1));
                        hashMap2.put("qrcpassword", RecognizeQrcodeUtil.this.userPsd);
                    }
                    hashMap2.put("qrcwaterid", substring);
                    ISHttpUtils.HttpStatusPostRequest(str5, hashMap2, new ISHttpCallback() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.3.2
                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onFailure(String str6) {
                            ISAlertDialog iSAlertDialog3 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                            iSAlertDialog3.setTitle(2131820695);
                            if (IsStringUtil.isEmpty(str6)) {
                                iSAlertDialog3.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginfaile));
                            } else {
                                iSAlertDialog3.setMessage(str6);
                            }
                            iSAlertDialog3.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                            iSAlertDialog3.show();
                        }

                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onFailure(int i) {
                            try {
                                onFailure(RecognizeQrcodeUtil.this.activity.getString(i));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override // com.example.is.utils.net.http.ISHttpCallback
                        public void onSuccess(String str6) {
                            if ("1".equals(str6)) {
                                final ISAlertDialog iSAlertDialog3 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                                iSAlertDialog3.setTitle(2131820695);
                                iSAlertDialog3.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginsucess));
                                iSAlertDialog3.show();
                                final Timer timer = new Timer();
                                timer.schedule(new TimerTask() { // from class: com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil.3.2.1
                                    @Override // java.util.TimerTask, java.lang.Runnable
                                    public void run() {
                                        iSAlertDialog3.dismiss();
                                        RecognizeQrcodeUtil.this.activity.finish();
                                        timer.cancel();
                                    }
                                }, 2000L);
                                return;
                            }
                            ISAlertDialog iSAlertDialog4 = new ISAlertDialog(RecognizeQrcodeUtil.this.activity, 2131886361);
                            iSAlertDialog4.setTitle(2131820695);
                            iSAlertDialog4.setMessage(RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_loginfaile));
                            iSAlertDialog4.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                            iSAlertDialog4.show();
                        }
                    });
                } else if (this.val$result.startsWith(JPushConstants.HTTP_PRE) || this.val$result.startsWith(JPushConstants.HTTPS_PRE)) {
                    ISFirstWebviewActivity.startActivityWithUrl(RecognizeQrcodeUtil.this.activity, this.val$result, "", "");
                    RecognizeQrcodeUtil.this.activity.finish();
                } else if (!this.val$result.toLowerCase().contains("is智慧平台")) {
                    ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, RecognizeQrcodeUtil.this.activity.getString(R.string.qrcode_other, new Object[]{RecognizeQrcodeUtil.this.activity.getString(2131820745)}));
                } else {
                    try {
                        ScanIsJsonBean scanIsJsonBean = (ScanIsJsonBean) new Gson().fromJson(this.val$result, ScanIsJsonBean.class);
                        if (scanIsJsonBean.getPtName().toLowerCase().equals("is智慧平台")) {
                            if (scanIsJsonBean.getVersion() > 2) {
                                ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, RecognizeQrcodeUtil.this.activity.getString(2131821616));
                                return;
                            }
                            String str6 = RecognizeQrcodeUtil.this.schoolIP + RecognizeQrcodeUtil.this.activity.getString(R.string.view_scan_write_user_data);
                            if (str6.contains("?")) {
                                str = str6 + "&ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&encryptionPeople=" + scanIsJsonBean.getEncryptionPeople();
                            } else {
                                str = str6 + "?ptName=" + scanIsJsonBean.getPtName() + "&version=" + scanIsJsonBean.getVersion() + "&encryptionPeople=" + scanIsJsonBean.getEncryptionPeople();
                            }
                            ISFirstWebviewActivity.startActivityWithUrl(RecognizeQrcodeUtil.this.activity, str, "", "");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        ToastUtil.showToast(RecognizeQrcodeUtil.this.activity, RecognizeQrcodeUtil.this.activity.getString(2131821503));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDecode(String str) {
        this.activity.runOnUiThread(new AnonymousClass3(str));
    }
}