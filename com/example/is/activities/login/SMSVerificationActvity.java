package com.example.is.activities.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.presenter.SmsLoginPresenter;
import com.example.is.utils.tool.ServeTacticsUtil;
import com.example.is.view.ISMSView;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseMVPActivity;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class SMSVerificationActvity extends BaseMVPActivity<ISMSView, SmsLoginPresenter> implements ISMSView {
    private static final String FLAG_RESULT_ERROR = "0";
    private static final String FLAG_RESULT_OK = "1";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_MSG = "msg";
    private static final String KEY_NEED_SMS = "loginSmsCheck";
    private static final String KEY_REQUEST_INFO = "requestInfo";
    private ImageButton closeBtn;
    private TextView getSmsBtn;
    private TextView loginBtn;
    private String loginIP;
    private EditText pwdInput;
    private Timer timer;
    private String token;
    private TextView userInput;
    private final int REGAIN_SMS = 60;
    private InputLoginInfoBean requestLoginInfo = new InputLoginInfoBean();
    private int residueTime = 0;

    static /* synthetic */ int access$710(SMSVerificationActvity sMSVerificationActvity) {
        int i = sMSVerificationActvity.residueTime;
        sMSVerificationActvity.residueTime = i - 1;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.sms_verification);
        StatusBarUtil.setTransparent(this);
        StatusBarUtil.setLightMode(this);
        initData(bundle);
        initViews();
        setListener();
        if (((Boolean) SPUtils.get(this, "isAgreeTactics", false)).booleanValue()) {
            return;
        }
        ServeTacticsUtil.showServeTacticsAlert(this, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        if (bundle != null) {
            this.requestLoginInfo = (InputLoginInfoBean) bundle.getSerializable(KEY_REQUEST_INFO);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.requestLoginInfo = (InputLoginInfoBean) intent.getSerializableExtra(KEY_REQUEST_INFO);
            } else {
                showToastMsg(2131821106);
                finish();
                return;
            }
        }
        InputLoginInfoBean inputLoginInfoBean = this.requestLoginInfo;
        if (inputLoginInfoBean == null) {
            showToastMsg(2131821106);
            finish();
            return;
        }
        inputLoginInfoBean.setAPPVersion(AppInfoUtil.getVersionName(this));
        this.loginIP = this.requestLoginInfo.getLoginInterfaceIP();
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this, "customIP", ""));
            if ("http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                return;
            }
            this.loginIP = valueOf;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public SmsLoginPresenter m75createPersenter() {
        return new SmsLoginPresenter(this);
    }

    private void initViews() {
        this.closeBtn = (ImageButton) findViewById(2131362903);
        this.userInput = (TextView) findViewById(R.id.UserInput);
        this.pwdInput = (EditText) findViewById(R.id.passwordInput);
        this.loginBtn = (TextView) findViewById(R.id.loginButton);
        this.getSmsBtn = (TextView) findViewById(R.id.get_sms);
        InputLoginInfoBean inputLoginInfoBean = this.requestLoginInfo;
        if (inputLoginInfoBean != null) {
            String smsPhone = inputLoginInfoBean.getSmsPhone();
            if (!IsStringUtil.isEmpty(smsPhone) && !"null".equals(smsPhone)) {
                this.userInput.setText(smsPhone.replace(smsPhone.substring(3, 7), "****"));
            } else {
                this.userInput.setText(this.requestLoginInfo.getUserId());
            }
        } else {
            showToastMsg(2131821106);
            finish();
        }
        this.closeBtn.setVisibility(0);
    }

    private void setListener() {
        this.loginBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.SMSVerificationActvity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!IsStringUtil.isEmpty(SMSVerificationActvity.this.token)) {
                    SMSVerificationActvity.this.requestLoginInfo.setSmsCode(SMSVerificationActvity.this.pwdInput.getText().toString());
                    ((SmsLoginPresenter) SMSVerificationActvity.this.p).loginWithSms(SMSVerificationActvity.this.requestLoginInfo);
                    return;
                }
                SMSVerificationActvity.this.showToastMsg(R.string.sms_code_no_token);
            }
        });
        this.closeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.SMSVerificationActvity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SMSVerificationActvity.this.finish();
            }
        });
        this.getSmsBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.SMSVerificationActvity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick() || SMSVerificationActvity.this.requestLoginInfo == null || IsStringUtil.isEmpty(SMSVerificationActvity.this.loginIP)) {
                    return;
                }
                ((SmsLoginPresenter) SMSVerificationActvity.this.p).getSms(SMSVerificationActvity.this.loginIP + ISUrlConstant.GET_SMS_CODE, SMSVerificationActvity.this.requestLoginInfo);
                SMSVerificationActvity.this.startTimer();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        this.residueTime = 60;
        this.getSmsBtn.setEnabled(false);
        this.timer = new Timer();
        this.timer.schedule(new TimerTask() { // from class: com.example.is.activities.login.SMSVerificationActvity.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                SMSVerificationActvity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.SMSVerificationActvity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SMSVerificationActvity.access$710(SMSVerificationActvity.this);
                        if (SMSVerificationActvity.this.residueTime <= 0) {
                            SMSVerificationActvity.this.timer.cancel();
                            SMSVerificationActvity.this.getSmsBtn.setEnabled(true);
                            SMSVerificationActvity.this.getSmsBtn.setText(R.string.get_sms_code);
                            return;
                        }
                        SMSVerificationActvity.this.getSmsBtn.setEnabled(false);
                        TextView textView = SMSVerificationActvity.this.getSmsBtn;
                        textView.setText(SMSVerificationActvity.this.residueTime + " (s)");
                    }
                });
            }
        }, 0L, 1000L);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        InputLoginInfoBean inputLoginInfoBean = this.requestLoginInfo;
        if (inputLoginInfoBean != null) {
            bundle.putSerializable(KEY_REQUEST_INFO, inputLoginInfoBean);
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCurrentFocus() != null && getCurrentFocus().getWindowToken() != null) {
            SoftInputUtil.hideSoftInput(this, (View) null);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.example.is.view.ISMSView
    public void getSmsSuccess(String str) {
        this.requestLoginInfo.setSmsVerifyToken(str);
        this.token = str;
    }

    @Override // com.example.is.view.ISMSView
    public void getLoginConfig(Map<String, Object> map) {
        if (map == null) {
            loginFail(2131821470);
            return;
        }
        String valueOf = String.valueOf(map.get(KEY_NEED_SMS));
        if (!IsStringUtil.isEmpty(valueOf) && "1".equals(valueOf)) {
            hideLoading();
            String valueOf2 = String.valueOf(map.get("msg"));
            if (IsStringUtil.isEmpty(valueOf2)) {
                valueOf2 = getString(2131821470);
            }
            loginFail(valueOf2);
            return;
        }
        String valueOf3 = String.valueOf(map.get(KEY_FLAG));
        if (IsStringUtil.isEmpty(valueOf3)) {
            loginFail(2131821470);
        } else if ("1".equals(valueOf3)) {
            ((SmsLoginPresenter) this.p).saveLoginInfo(this.requestLoginInfo, map);
        } else if ("0".equals(valueOf3)) {
            loginFail(String.valueOf(map.get("msg")));
        } else {
            loginFail(2131821624);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ISMSView
    public void loginSuccess() {
        TabActivity.startTabActivity(this);
    }

    public void loginFail(int i) {
        hideLoading();
        showToastMsg(i);
    }

    public void loginFail(String str) {
        hideLoading();
        showToastMsg(str);
    }

    public static void startSmsActivity(Context context, InputLoginInfoBean inputLoginInfoBean) {
        Intent intent = new Intent(context, SMSVerificationActvity.class);
        intent.putExtra(KEY_REQUEST_INFO, inputLoginInfoBean);
        context.startActivity(intent);
    }
}