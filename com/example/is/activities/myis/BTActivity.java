package com.example.is.activities.myis;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.l;
import com.bumptech.glide.Glide;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.FingerSelectUserJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.CommonHttpCallback;
import com.zkteco.android.biometric.core.device.TransportType;
import com.zkteco.android.biometric.core.utils.LogHelper;
import com.zkteco.android.biometric.module.fingerprintreader.FingerprintCaptureListener;
import com.zkteco.android.biometric.module.fingerprintreader.FingerprintSensor;
import com.zkteco.android.biometric.module.fingerprintreader.FingprintFactory;
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService;
import com.zkteco.android.biometric.module.fingerprintreader.exception.FingerprintException;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class BTActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final int PID = 288;
    private static final int VID = 6997;
    public static boolean homebl = false;
    public static int intBTStatus = -1;
    private Button btn1;
    private Button cai;
    private String collectUrl;
    private String collectUrlteinfo;
    private LinearLayout layout;
    private ImageView mImage;
    private String resultstr;
    private String resultuser;
    private String resultuserName;
    private String resultuserimage;
    private String schoolID;
    private String sendString;
    private TextView title;
    private ImageButton titleBack;
    private TextView tv_info;
    private TextView tv_mo;
    private String userID;
    private ImageView userimage;
    private EditText mEditText = null;
    private int fingerno = 0;
    private FingerprintSensor fingerprintSensor = null;
    private boolean bstart = false;
    private int enrollidx = 0;
    private byte[][] regtemparray = (byte[][]) Array.newInstance(byte.class, 3, 2048);
    private byte[] lastRegTemp = new byte[2048];

    static /* synthetic */ int access$008(BTActivity bTActivity) {
        int i = bTActivity.enrollidx;
        bTActivity.enrollidx = i + 1;
        return i;
    }

    static /* synthetic */ int access$708(BTActivity bTActivity) {
        int i = bTActivity.fingerno;
        bTActivity.fingerno = i + 1;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.bt_layout);
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        String schoolIp = loginInfo.getSchoolIp();
        initdate();
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.title.setText(R.string.fingerprint_collection);
        this.userimage.setBackgroundResource(R.drawable.userbt);
        startFingerprintSensor();
        setBtStatus(1);
        this.collectUrl = schoolIp + getString(R.string.getcollecturl);
        this.collectUrlteinfo = schoolIp + getString(R.string.teinfo);
        this.btn1.setOnClickListener(this);
        this.cai.setOnClickListener(this);
        this.titleBack.setOnClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startFingerprintSensor() {
        LogHelper.setLevel(5);
        HashMap hashMap = new HashMap();
        hashMap.put("param.key.vid", Integer.valueOf((int) VID));
        hashMap.put("param.key.pid", 288);
        FingerprintSensor createFingerprintSensor = FingprintFactory.createFingerprintSensor(this, TransportType.USB, hashMap);
        this.fingerprintSensor = createFingerprintSensor;
        if (createFingerprintSensor != null) {
            intBTStatus = 3;
        }
    }

    public void monitorFinger() throws FingerprintException {
        try {
            if (this.bstart) {
                return;
            }
            this.fingerprintSensor.open(0);
            this.fingerprintSensor.setFingerprintCaptureListener(0, new AnonymousClass1());
            this.fingerprintSensor.startCapture(0);
            this.bstart = true;
        } catch (FingerprintException unused) {
            showToastMsg(R.string.get_finger_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.BTActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements FingerprintCaptureListener {
        public void captureOK(byte[] bArr) {
        }

        AnonymousClass1() {
        }

        public void captureError(final FingerprintException fingerprintException) {
            BTActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.myis.BTActivity.1.1
                @Override // java.lang.Runnable
                public void run() {
                    LogHelper.d("captureError  errno=" + fingerprintException.getErrorCode() + ",Internal error code: " + fingerprintException.getInternalErrorCode() + ",message=" + fingerprintException.getMessage());
                }
            });
        }

        public void extractError(int i) {
            BTActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.myis.BTActivity.1.2
                @Override // java.lang.Runnable
                public void run() {
                    BTActivity.this.showToastMsg(R.string.get_finger_failed);
                }
            });
        }

        public void extractOK(final byte[] bArr) {
            BTActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.myis.BTActivity.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BTActivity.this.enrollidx <= 0 || ZKFingerService.verify(BTActivity.this.regtemparray[BTActivity.this.enrollidx - 1], bArr) > 0) {
                        if (BTActivity.this.enrollidx < 3) {
                            System.arraycopy(bArr, 0, BTActivity.this.regtemparray[BTActivity.this.enrollidx], 0, 2048);
                            BTActivity.access$008(BTActivity.this);
                            if (BTActivity.this.enrollidx == 3) {
                                byte[] bArr2 = new byte[2048];
                                int merge = ZKFingerService.merge(BTActivity.this.regtemparray[0], BTActivity.this.regtemparray[1], BTActivity.this.regtemparray[2], bArr2);
                                if (merge <= 0) {
                                    BTActivity.this.clearFinger();
                                    BTActivity.this.showToastMsg(R.string.Acquisition_failure);
                                    return;
                                }
                                ZKFingerService.save(bArr2, "ISTeFinger" + BTActivity.this.userID);
                                System.arraycopy(bArr2, 0, BTActivity.this.lastRegTemp, 0, merge);
                                BTActivity.this.sendString = "";
                                StringBuilder sb = new StringBuilder();
                                for (int i = 0; i < 2048; i++) {
                                    sb.append((int) bArr2[i]);
                                    sb.append(",");
                                }
                                BTActivity.this.sendString = sb.toString();
                                HashMap hashMap = new HashMap();
                                hashMap.put("schoolid", BTActivity.this.schoolID);
                                hashMap.put("userid", BTActivity.this.userID);
                                hashMap.put("finger", BTActivity.this.sendString);
                                hashMap.put("teno", BTActivity.this.resultuser);
                                hashMap.put("fingerno", String.valueOf(BTActivity.this.fingerno));
                                ISHttpUtils.post(BTActivity.this.collectUrl, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.BTActivity.1.3.1
                                    public void onCancelled() {
                                    }

                                    public void onFinish() {
                                    }

                                    public void onProgress(double d) {
                                    }

                                    public void onSuccess(String str) {
                                        JSONObject jSONObject;
                                        Iterator<String> keys;
                                        HashMap hashMap2 = new HashMap();
                                        if (str != null) {
                                            try {
                                                if (!str.equals("") && (keys = (jSONObject = new JSONObject(str)).keys()) != null) {
                                                    while (keys.hasNext()) {
                                                        String next = keys.next();
                                                        hashMap2.put(next, jSONObject.get(next).toString());
                                                    }
                                                }
                                            } catch (JSONException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        if (hashMap2.size() > 0) {
                                            BTActivity.this.resultstr = (String) hashMap2.get(l.c);
                                            if (BTActivity.this.resultstr == null || BTActivity.this.resultstr.equals("")) {
                                                BTActivity.this.tv_info.setText(2131821470);
                                                return;
                                            } else if (BTActivity.this.fingerno == 0) {
                                                TextView textView = BTActivity.this.tv_info;
                                                textView.setText(BTActivity.this.resultstr + BTActivity.this.getString(R.string.change_finger));
                                                BTActivity.access$708(BTActivity.this);
                                                BTActivity.this.enrollidx = 0;
                                                BTActivity.this.clearFinger();
                                                return;
                                            } else {
                                                BTActivity.this.tv_info.setText(BTActivity.this.resultstr);
                                                BTActivity.this.fingerno = 0;
                                                BTActivity.this.enrollidx = 0;
                                                BTActivity.this.clearFinger();
                                                return;
                                            }
                                        }
                                        BTActivity.this.tv_info.setText(2131821470);
                                    }

                                    public void onFail(String str, String str2) {
                                        BTActivity.this.tv_info.setText(R.string.register_fail);
                                    }

                                    public void onFail(int i2, String str) {
                                        BTActivity.this.tv_info.setText(R.string.register_fail);
                                    }
                                }, new Object[0]);
                                return;
                            }
                            BTActivity.this.showToastMsg(BTActivity.this.getString(R.string.need_place_more, new Object[]{Integer.valueOf(3 - BTActivity.this.enrollidx)}));
                            return;
                        }
                        Log.e("enrollidx", "enrollidx>=3");
                        BTActivity.this.showToastMsg(R.string.click_too_fast);
                        return;
                    }
                    BTActivity.this.showToastMsg(R.string.place_finger);
                }
            });
        }
    }

    private void initdate() {
        this.btn1 = (Button) findViewById(R.id.button1);
        this.mEditText = (EditText) findViewById(R.id.btNameText);
        this.tv_mo = (TextView) findViewById(R.id.tv_mo);
        this.cai = (Button) findViewById(R.id.cai);
        this.title = (TextView) findViewById(2131362902);
        this.tv_info = (TextView) findViewById(R.id.tv_info);
        this.userimage = (ImageView) findViewById(R.id.userimage);
        this.mImage = (ImageView) findViewById(2131362281);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.titleBack = (ImageButton) findViewById(2131362903);
    }

    public void onResume() {
        super.onResume();
        homebl = true;
    }

    public void setBtStatus(int i) {
        this.mImage.setVisibility(0);
        if (i == 0) {
            this.mImage.setBackgroundResource(R.drawable.openbt);
        } else {
            this.mImage.setBackgroundResource(R.drawable.close);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131361953) {
            clearFinger();
            String obj = this.mEditText.getText().toString();
            if (!obj.equals("")) {
                this.tv_info.setText("");
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                HashMap hashMap = new HashMap();
                hashMap.put("schoolid", this.schoolID);
                hashMap.put("teno", obj);
                ISHttpUtils.post(this.collectUrlteinfo, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.BTActivity.2
                    public void onCancelled() {
                    }

                    public void onFail(int i, String str) {
                    }

                    public void onFail(String str, String str2) {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str) {
                        if (str != null) {
                            try {
                                if (str.equals("")) {
                                    return;
                                }
                                FingerSelectUserJsonBean fingerSelectUserJsonBean = (FingerSelectUserJsonBean) new Gson().fromJson(str, FingerSelectUserJsonBean.class);
                                String jtflag = fingerSelectUserJsonBean.getJtflag();
                                String sub_no = fingerSelectUserJsonBean.getSub_no();
                                BTActivity.this.resultuser = fingerSelectUserJsonBean.getUserID();
                                BTActivity.this.resultuserName = fingerSelectUserJsonBean.getUserName();
                                BTActivity.this.resultuserimage = fingerSelectUserJsonBean.getUserImg();
                                if (BTActivity.this.resultuser == null || BTActivity.this.resultuser.equals("") || BTActivity.this.resultuserName == null || BTActivity.this.resultuserName.equals("")) {
                                    BTActivity.this.tv_mo.setText(R.string.no_people);
                                } else if (jtflag == null || !jtflag.equals("1") || sub_no == null) {
                                    TextView textView = BTActivity.this.tv_mo;
                                    textView.setText(BTActivity.this.resultuser + "\n" + BTActivity.this.resultuserName);
                                } else {
                                    TextView textView2 = BTActivity.this.tv_mo;
                                    textView2.setText(sub_no + "\n" + BTActivity.this.resultuserName);
                                }
                                if (BTActivity.this.resultuserimage == null || BTActivity.this.resultuserimage.equals("")) {
                                    BTActivity.this.userimage.setImageDrawable(BTActivity.this.getResources().getDrawable(R.drawable.userbt));
                                } else {
                                    Glide.with((FragmentActivity) BTActivity.this).load(BTActivity.this.resultuserimage).placeholder((int) R.drawable.userbt).error((int) R.drawable.userbt).crossFade().into(BTActivity.this.userimage);
                                }
                                BTActivity.this.showToastMsg(R.string.query_success);
                            } catch (Exception e) {
                                e.printStackTrace();
                                BTActivity.this.showToastMsg(2131821470);
                            }
                        }
                    }
                }, new Object[0]);
                return;
            }
            showToastMsg(R.string.input_is_empty);
        } else if (id != 2131361956) {
            if (id != 2131362903) {
                return;
            }
            finish();
        } else {
            String str = this.resultuser;
            if (str != null && !str.equals("")) {
                if (intBTStatus != 3) {
                    ToastUtil.showToast(this, (int) R.string.device_disconnected);
                    return;
                }
                this.tv_info.setText(R.string.please_place_to_fingerprints);
                this.enrollidx = 0;
                clearFinger();
                try {
                    monitorFinger();
                    return;
                } catch (FingerprintException e) {
                    e.printStackTrace();
                    return;
                }
            }
            showToastMsg(R.string.no_objects_collected);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFinger() {
        ZKFingerService.clear();
        this.lastRegTemp = new byte[2048];
        this.regtemparray = null;
        this.regtemparray = (byte[][]) Array.newInstance(byte.class, 3, 2048);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, BTActivity.class));
    }
}