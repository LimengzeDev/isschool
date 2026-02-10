package com.example.is.activities.login;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import android.widget.TextView;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.JPushConstants;
import com.bumptech.glide.Glide;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.setting.ChangePsdActivity;
import com.example.is.adapter.DistrictAdapter;
import com.example.is.adapter.SchoolAdapter;
import com.example.is.adapter.UserSelectAdapter;
import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.bean.utils.DebugAlertBean;
import com.example.is.presenter.InputUserAndPwdPresenter;
import com.example.is.presenter.SchoolPresenter;
import com.example.is.utils.net.AppUpdateUtil;
import com.example.is.utils.tool.InitSDKUtil;
import com.example.is.utils.tool.ServeTacticsUtil;
import com.example.is.view.IInputUserAndPwdView;
import com.example.is.view.ISchoolView;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseMVPWithTwoPresenterActivity;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class InputUserAndPasswordActvity extends BaseMVPWithTwoPresenterActivity<IInputUserAndPwdView, InputUserAndPwdPresenter, ISchoolView, SchoolPresenter> implements IInputUserAndPwdView, ISchoolView {
    private static final String FLAG_ONE_SCHOOL_USERS = "2";
    private static final String FLAG_ONE_USER = "1";
    private static final String FLAG_RESULT_ERROR = "0";
    private static final String FLAG_RESULT_OK = "1";
    private static final String FLAG_USERS_PHONE_LOGIN = "3";
    private static final String FLAG_USERS_STUDENT_LOGIN = "5";
    private static final String FLAG_USERS_TEACHER_LOGIN = "4";
    private static final String FLAG_USER_PASSWORD_ERROR = "0";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_MSG = "msg";
    private static final String KEY_NEED_CHANGE_PWD = "errorPswCheck";
    private static final String KEY_NEED_SMS = "loginSmsCheck";
    private static final String KEY_RESULT = "result";
    private static final String KEY_SCHOOLID = "schoolid";
    private static final String KEY_SMS_PHONE = "loginCheckTel";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_USERID = "userid";
    private static final int LOGIN_STATE_PASSWORD = 0;
    private static final int LOGIN_STATE_SMS = 1;
    private TextView SmsLoginBtn;
    private EditText SmsPwdInput;
    public EditText SmsUserInput;
    private ImageView autoLoginImage;
    private RelativeLayout autoLoginLayout;
    private TextView btnGetSmsCode;
    private TextView changeLoginWay;
    private Spinner citySelect;
    private ImageButton closeBtn;
    private Spinner districtSelect;
    private TextView forgetPwdBtn;
    private long getSmsInterval;
    private ImageView inputPhoneCloseBtn;
    private TextView inputPhoneConfirmBtn;
    private EditText inputPhoneInput;
    private PopupWindow inputPhonePopView;
    private TextView loginBtn;
    private List<DBDistrict> mProvinceList;
    private List<String> mSchoolIDList;
    private TextView optionText;
    private RelativeLayout parentLayout;
    private Spinner provinceSelect;
    private EditText pwdInput;
    private TableLayout pwdLoginTabLayout;
    private Button schoolLoginBtn;
    private Spinner schoolSelect;
    private ImageButton schoolSelectCloseBtn;
    private PopupWindow schoolSelectPopView;
    private String selectedSchoolID;
    private int selectedUIType;
    private TableLayout smsLoginTabLayout;
    private View titleClickBtn;
    public EditText userInput;
    private UserSelectAdapter userSelectAdapter;
    private View userSelectCloseBtn;
    private ListView userSelectListView;
    private PopupWindow userSelectPopView;
    private final int EXIT_MAX_CLICK = 10;
    private final int UI_TYPE_PRONVINCE = 0;
    private final int UI_TYPE_CITY = 1;
    private final int UI_TYPE_COUNTY = 2;
    private final int UI_TYPE_SCHOOL = 3;
    private int loginState = 0;
    private InputLoginInfoBean requestLoginInfo = new InputLoginInfoBean();
    private ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> userList = new ArrayList<>();
    boolean isShowCloseBtn = false;
    boolean autoLogin = false;
    private String nowLanguage = "";
    private Locale defaultLanguage = null;
    private int debugIPMode = 0;
    Handler GetSmsBtnEnabledHandler = new Handler();
    Runnable GetSmsBtnEnabledRunnable = new Runnable() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.23
        @Override // java.lang.Runnable
        public void run() {
            InputUserAndPasswordActvity.this.getSmsInterval -= 1000;
            if (InputUserAndPasswordActvity.this.getSmsInterval <= 0) {
                InputUserAndPasswordActvity.this.btnGetSmsCode.setEnabled(true);
                InputUserAndPasswordActvity.this.btnGetSmsCode.setText(R.string.get_sms_code);
                return;
            }
            InputUserAndPasswordActvity.this.btnGetSmsCode.setEnabled(false);
            InputUserAndPasswordActvity.this.btnGetSmsCode.setText((InputUserAndPasswordActvity.this.getSmsInterval / 1000) + " S");
            InputUserAndPasswordActvity.this.GetSmsBtnEnabledHandler.postDelayed(InputUserAndPasswordActvity.this.GetSmsBtnEnabledRunnable, 1000L);
        }
    };
    private View.OnClickListener changeIpClickListener = new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.27
        int clickNum = 0;
        long lastClickTime = 0;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.lastClickTime > 1000) {
                this.clickNum = 0;
            }
            this.lastClickTime = currentTimeMillis;
            int i = this.clickNum;
            if (i < 10) {
                this.clickNum = i + 1;
                return;
            }
            this.clickNum = 0;
            ISAlertDialog iSAlertDialog = new ISAlertDialog(InputUserAndPasswordActvity.this, 2131886361);
            iSAlertDialog.setTitle(InputUserAndPasswordActvity.this.getString(R.string.debug_input_pwd));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.27.1
                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                    iSAlertDialog2.dismiss();
                    Calendar calendar = Calendar.getInstance();
                    int i2 = calendar.get(1);
                    int i3 = calendar.get(5);
                    String md5Coding = MDCodingUtil.md5Coding("isphone" + i2 + (calendar.get(2) + 1) + i3);
                    String obj = iSAlertDialog2.getEditView().getText().toString();
                    String substring = md5Coding.substring(0, 6);
                    if (!obj.equals("")) {
                        if (obj.equals(substring)) {
                            InputUserAndPasswordActvity.this.showDebugAlert();
                            return;
                        }
                        return;
                    }
                    InputUserAndPasswordActvity.this.showToastMsg(R.string.pwd_empty_and_entry);
                }
            });
            iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.setEditVisibility(true);
            iSAlertDialog.show();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkInputIp(String str) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.login_new_layout);
        StatusBarUtil.setTransparent(this);
        StatusBarUtil.setLightMode(this);
        initData();
        initViews(bundle);
        setListener();
        if (((Boolean) SPUtils.get(this, "isAgreeTactics", false)).booleanValue()) {
            getNewVersion(bundle);
        }
    }

    private void initData() {
        this.defaultLanguage = getResources().getConfiguration().locale;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews(Bundle bundle) {
        boolean z;
        this.parentLayout = (RelativeLayout) findViewById(R.id.layout_login);
        this.closeBtn = (ImageButton) findViewById(2131362903);
        this.titleClickBtn = findViewById(R.id.click_view);
        this.optionText = (TextView) findViewById(R.id.optionText);
        this.userInput = (EditText) findViewById(R.id.UserInput);
        this.pwdInput = (EditText) findViewById(R.id.passwordInput);
        this.loginBtn = (TextView) findViewById(R.id.loginButton);
        this.forgetPwdBtn = (TextView) findViewById(R.id.fg_psd);
        this.changeLoginWay = (TextView) findViewById(R.id.change_login_way);
        this.smsLoginTabLayout = (TableLayout) findViewById(R.id.loginTable_sms);
        this.pwdLoginTabLayout = (TableLayout) findViewById(R.id.loginTable);
        this.btnGetSmsCode = (TextView) findViewById(R.id.get_sms);
        this.SmsUserInput = (EditText) findViewById(R.id.UserPhoneInput);
        this.SmsPwdInput = (EditText) findViewById(R.id.passwordInput_sms);
        this.SmsLoginBtn = (TextView) findViewById(R.id.loginButton_sms);
        this.autoLoginLayout = (RelativeLayout) findViewById(R.id.loading_layout);
        this.autoLoginImage = (ImageView) findViewById(R.id.iv_loading);
        String str = "";
        if (bundle != null) {
            String string = bundle.getString(ISMsgConstant.INTENT_KEY_USERID);
            String string2 = bundle.getString(ISMsgConstant.INTENT_KEY_PWD);
            if (!IsStringUtil.isEmpty(string)) {
                this.userInput.setText(string);
            }
            if (!IsStringUtil.isEmpty(string2)) {
                this.pwdInput.setText(string2);
            }
            boolean z2 = bundle.getBoolean("isShowClose", false);
            this.isShowCloseBtn = z2;
            if (z2) {
                this.closeBtn.setVisibility(0);
            } else {
                this.closeBtn.setVisibility(8);
            }
            z = bundle.getBoolean("showLoginAlert", false);
            String string3 = bundle.getString("loginAlertMessage");
            this.autoLogin = bundle.getBoolean("autoLogin", false);
            this.selectedSchoolID = bundle.getString(ISMsgConstant.INTENT_KEY_SELECT_SCHOOL_ID, "");
            str = string3;
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(ISMsgConstant.INTENT_KEY_USERID);
                String stringExtra2 = intent.getStringExtra(ISMsgConstant.INTENT_KEY_PWD);
                if (!IsStringUtil.isEmpty(stringExtra)) {
                    this.userInput.setText(stringExtra);
                }
                if (!IsStringUtil.isEmpty(stringExtra2)) {
                    this.pwdInput.setText(stringExtra2);
                }
                boolean booleanExtra = intent.getBooleanExtra("isShowClose", false);
                this.isShowCloseBtn = booleanExtra;
                if (booleanExtra) {
                    this.closeBtn.setVisibility(0);
                } else {
                    this.closeBtn.setVisibility(8);
                }
                z = intent.getBooleanExtra("showLoginAlert", false);
                str = intent.getStringExtra("loginAlertMessage");
                this.autoLogin = intent.getBooleanExtra("autoLogin", false);
                this.selectedSchoolID = intent.getStringExtra(ISMsgConstant.INTENT_KEY_SELECT_SCHOOL_ID);
            } else {
                z = false;
            }
        }
        if (!IsStringUtil.isEmpty(this.userInput.getText()) && !IsStringUtil.isEmpty(this.pwdInput.getText())) {
            changeLoginBtnStyle(true);
        } else {
            changeLoginBtnStyle(false);
        }
        if (!IsStringUtil.isEmpty(this.SmsUserInput.getText()) && !IsStringUtil.isEmpty(this.SmsPwdInput.getText())) {
            changeSmsLoginBtnStyle(true);
        } else {
            changeSmsLoginBtnStyle(false);
        }
        if (z) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(getString(2131820695));
            iSAlertDialog.setMessage(str);
            iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.setCancelable(true);
            iSAlertDialog.show();
        }
        showOptionText(this.nowLanguage);
        if (!this.autoLogin || IsStringUtil.isEmpty(this.selectedSchoolID)) {
            return;
        }
        this.autoLoginLayout.setVisibility(0);
        Glide.with((Activity) this).load(Integer.valueOf((int) R.drawable.loading_change_school)).asGif().fitCenter().into(this.autoLoginImage);
        this.requestLoginInfo.cleanInfo();
        this.requestLoginInfo.setAPPVersion(AppInfoUtil.getVersionName(this));
        String valueOf = String.valueOf(this.userInput.getText());
        this.requestLoginInfo.setPassword(String.valueOf(this.pwdInput.getText()));
        this.requestLoginInfo.setLanguage(this.nowLanguage);
        if (!IsStringUtil.isEmpty(valueOf)) {
            this.requestLoginInfo.setLoginInputID(valueOf);
        }
        this.requestLoginInfo.setSchoolId(this.selectedSchoolID);
        ((InputUserAndPwdPresenter) this.p1).sendToGetLoginFlag(this.requestLoginInfo);
    }

    private void setListener() {
        this.btnGetSmsCode.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                String obj = InputUserAndPasswordActvity.this.SmsUserInput.getText().toString();
                if (!IsStringUtil.isEmpty(obj) && IsStringUtil.isPhoneNumber(obj)) {
                    ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).requestSmsCode(obj);
                    InputUserAndPasswordActvity.this.btnGetSmsCode.setEnabled(false);
                    InputUserAndPasswordActvity.this.getSmsInterval = JConstants.MIN;
                    TextView textView = InputUserAndPasswordActvity.this.btnGetSmsCode;
                    textView.setText((InputUserAndPasswordActvity.this.getSmsInterval / 1000) + " S");
                    InputUserAndPasswordActvity.this.GetSmsBtnEnabledHandler.postDelayed(InputUserAndPasswordActvity.this.GetSmsBtnEnabledRunnable, 1000L);
                    InputUserAndPasswordActvity.this.SmsPwdInput.requestFocus();
                    return;
                }
                InputUserAndPasswordActvity.this.showToastMsg(R.string.inputPhoneNum);
            }
        });
        this.loginBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.2
            /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context, com.example.is.activities.login.InputUserAndPasswordActvity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.requestLoginInfo.cleanInfo();
                InputUserAndPasswordActvity.this.requestLoginInfo.setAPPVersion(AppInfoUtil.getVersionName(InputUserAndPasswordActvity.this));
                if (!((Boolean) SPUtils.get(InputUserAndPasswordActvity.this, "isAgreeTactics", false)).booleanValue()) {
                    ServeTacticsUtil.showServeTacticsAlert(InputUserAndPasswordActvity.this, null, new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.2.1
                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onFailed() {
                        }

                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onSuccess() {
                            InitSDKUtil.initSDK(InputUserAndPasswordActvity.this.getApplication());
                        }
                    });
                    return;
                }
                ?? r3 = InputUserAndPasswordActvity.this;
                SoftInputUtil.hideSoftInput((Context) r3, ((InputUserAndPasswordActvity) r3).pwdInput);
                String valueOf = String.valueOf(InputUserAndPasswordActvity.this.userInput.getText());
                InputUserAndPasswordActvity.this.requestLoginInfo.setPassword(String.valueOf(InputUserAndPasswordActvity.this.pwdInput.getText()));
                InputUserAndPasswordActvity.this.requestLoginInfo.setLanguage(InputUserAndPasswordActvity.this.nowLanguage);
                if (!IsStringUtil.isEmpty(valueOf)) {
                    InputUserAndPasswordActvity.this.requestLoginInfo.setLoginInputID(valueOf);
                }
                ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).sendToGetLoginFlag(InputUserAndPasswordActvity.this.requestLoginInfo);
            }
        });
        this.SmsLoginBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.3
            /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context, com.example.is.activities.login.InputUserAndPasswordActvity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.requestLoginInfo.cleanInfoWithoutSms();
                InputUserAndPasswordActvity.this.requestLoginInfo.setAPPVersion(AppInfoUtil.getVersionName(InputUserAndPasswordActvity.this));
                if (!((Boolean) SPUtils.get(InputUserAndPasswordActvity.this, "isAgreeTactics", false)).booleanValue()) {
                    ServeTacticsUtil.showServeTacticsAlert(InputUserAndPasswordActvity.this, null, new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.3.1
                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onFailed() {
                        }

                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onSuccess() {
                            InitSDKUtil.initSDK(InputUserAndPasswordActvity.this.getApplication());
                        }
                    });
                    return;
                }
                ?? r3 = InputUserAndPasswordActvity.this;
                SoftInputUtil.hideSoftInput((Context) r3, ((InputUserAndPasswordActvity) r3).SmsPwdInput);
                String valueOf = String.valueOf(InputUserAndPasswordActvity.this.SmsUserInput.getText());
                InputUserAndPasswordActvity.this.requestLoginInfo.setPassword("");
                InputUserAndPasswordActvity.this.requestLoginInfo.setSmsCode(String.valueOf(InputUserAndPasswordActvity.this.SmsPwdInput.getText()));
                InputUserAndPasswordActvity.this.requestLoginInfo.setLanguage(InputUserAndPasswordActvity.this.nowLanguage);
                if (!IsStringUtil.isEmpty(valueOf)) {
                    InputUserAndPasswordActvity.this.requestLoginInfo.setLoginInputID(valueOf);
                }
                ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).sendToGetLoginFlagBySms(InputUserAndPasswordActvity.this.requestLoginInfo);
            }
        });
        this.changeLoginWay.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (InputUserAndPasswordActvity.this.loginState == 1) {
                    InputUserAndPasswordActvity.this.smsLoginTabLayout.setVisibility(8);
                    InputUserAndPasswordActvity.this.pwdLoginTabLayout.setVisibility(0);
                    InputUserAndPasswordActvity.this.loginBtn.setVisibility(0);
                    InputUserAndPasswordActvity.this.SmsLoginBtn.setVisibility(8);
                    InputUserAndPasswordActvity.this.forgetPwdBtn.setVisibility(0);
                    InputUserAndPasswordActvity.this.changeLoginWay.setText(R.string.login_by_sms);
                    if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.SmsUserInput.getText().toString())) {
                        InputUserAndPasswordActvity.this.userInput.setText(InputUserAndPasswordActvity.this.SmsUserInput.getText().toString());
                        InputUserAndPasswordActvity.this.userInput.setSelection(InputUserAndPasswordActvity.this.userInput.getText().length());
                    }
                    InputUserAndPasswordActvity.this.loginState = 0;
                    return;
                }
                InputUserAndPasswordActvity.this.smsLoginTabLayout.setVisibility(0);
                InputUserAndPasswordActvity.this.pwdLoginTabLayout.setVisibility(8);
                InputUserAndPasswordActvity.this.loginBtn.setVisibility(8);
                InputUserAndPasswordActvity.this.SmsLoginBtn.setVisibility(0);
                InputUserAndPasswordActvity.this.forgetPwdBtn.setVisibility(8);
                InputUserAndPasswordActvity.this.changeLoginWay.setText(R.string.login_by_password);
                if (IsStringUtil.isPhoneNumber(InputUserAndPasswordActvity.this.userInput.getText().toString().trim())) {
                    InputUserAndPasswordActvity.this.SmsUserInput.setText(InputUserAndPasswordActvity.this.userInput.getText().toString());
                    InputUserAndPasswordActvity.this.SmsUserInput.setSelection(InputUserAndPasswordActvity.this.SmsUserInput.getText().length());
                } else {
                    InputUserAndPasswordActvity.this.SmsUserInput.setText("");
                }
                InputUserAndPasswordActvity.this.loginState = 1;
            }
        });
        this.forgetPwdBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!((Boolean) SPUtils.get(InputUserAndPasswordActvity.this, "isAgreeTactics", false)).booleanValue()) {
                    ServeTacticsUtil.showServeTacticsAlert(InputUserAndPasswordActvity.this, null, new ServeTacticsUtil.ServeTacticsCallBack() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.5.1
                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onFailed() {
                        }

                        @Override // com.example.is.utils.tool.ServeTacticsUtil.ServeTacticsCallBack
                        public void onSuccess() {
                            InitSDKUtil.initSDK(InputUserAndPasswordActvity.this.getApplication());
                        }
                    });
                } else {
                    ForgetPasswordActivity.startActivity(InputUserAndPasswordActvity.this);
                }
            }
        });
        this.closeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (InputUserAndPasswordActvity.this.defaultLanguage != null) {
                    Resources resources = InputUserAndPasswordActvity.this.getResources();
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    Configuration configuration = resources.getConfiguration();
                    configuration.locale = InputUserAndPasswordActvity.this.defaultLanguage;
                    resources.updateConfiguration(configuration, displayMetrics);
                }
                InputUserAndPasswordActvity.this.finish();
            }
        });
        this.optionText.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.showLanguageList();
            }
        });
        this.titleClickBtn.setOnClickListener(this.changeIpClickListener);
        this.userInput.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.8
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.pwdInput.getText())) {
                    if (IsStringUtil.isEmpty(charSequence)) {
                        InputUserAndPasswordActvity.this.changeLoginBtnStyle(false);
                    } else {
                        InputUserAndPasswordActvity.this.changeLoginBtnStyle(true);
                    }
                }
                if ("".contentEquals(charSequence) && i == 0 && i2 > 0) {
                    InputUserAndPasswordActvity.this.requestLoginInfo.setLoginInputID("");
                }
            }
        });
        this.pwdInput.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.9
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.userInput.getText())) {
                    if (IsStringUtil.isEmpty(charSequence)) {
                        InputUserAndPasswordActvity.this.changeLoginBtnStyle(false);
                    } else {
                        InputUserAndPasswordActvity.this.changeLoginBtnStyle(true);
                    }
                }
                if ("".contentEquals(charSequence) && i == 0 && i2 > 0) {
                    InputUserAndPasswordActvity.this.requestLoginInfo.setPassword("");
                }
            }
        });
        this.SmsUserInput.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.10
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.SmsPwdInput.getText())) {
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    InputUserAndPasswordActvity.this.changeSmsLoginBtnStyle(false);
                } else {
                    InputUserAndPasswordActvity.this.changeSmsLoginBtnStyle(true);
                }
            }
        });
        this.SmsPwdInput.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.11
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.SmsUserInput.getText())) {
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    InputUserAndPasswordActvity.this.changeSmsLoginBtnStyle(false);
                } else {
                    InputUserAndPasswordActvity.this.changeSmsLoginBtnStyle(true);
                }
            }
        });
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && this.defaultLanguage != null) {
            Resources resources = getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Configuration configuration = resources.getConfiguration();
            configuration.locale = this.defaultLanguage;
            resources.updateConfiguration(configuration, displayMetrics);
        }
        return super.onKeyDown(i, keyEvent);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        if (!"".equals(String.valueOf(this.userInput.getText()))) {
            bundle.putString(ISMsgConstant.INTENT_KEY_USERID, String.valueOf(this.userInput.getText()));
        }
        if (!"".equals(String.valueOf(this.pwdInput.getText()))) {
            bundle.putString(ISMsgConstant.INTENT_KEY_PWD, String.valueOf(this.pwdInput.getText()));
        }
        bundle.putBoolean("isShowClose", false);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showLanguageList() {
        final String[] strArr = {getString(R.string.language_english), getString(R.string.language_simplified_chinese)};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.select_language);
        builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.12
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                Resources resources = InputUserAndPasswordActvity.this.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                Configuration configuration = resources.getConfiguration();
                String str = strArr[i];
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case 60895824:
                        if (str.equals("English")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 962033677:
                        if (str.equals("简体中文")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1001611501:
                        if (str.equals("繁體中文")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        configuration.locale = Locale.ENGLISH;
                        InputUserAndPasswordActvity.this.nowLanguage = "en";
                        break;
                    case 1:
                        configuration.locale = Locale.SIMPLIFIED_CHINESE;
                        InputUserAndPasswordActvity.this.nowLanguage = "zh-rCN";
                        break;
                    case 2:
                        configuration.locale = Locale.TRADITIONAL_CHINESE;
                        InputUserAndPasswordActvity.this.nowLanguage = "zh-rTW";
                        break;
                    default:
                        ToastUtil.showToast(InputUserAndPasswordActvity.this, (int) R.string.toast_get_language_error);
                        return;
                }
                resources.updateConfiguration(configuration, displayMetrics);
                InputUserAndPasswordActvity inputUserAndPasswordActvity = InputUserAndPasswordActvity.this;
                inputUserAndPasswordActvity.changeLanguage(inputUserAndPasswordActvity.nowLanguage);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeLoginBtnStyle(boolean z) {
        if (z) {
            this.loginBtn.setBackgroundResource(R.drawable.shape_btn_login_cancelable);
        } else {
            this.loginBtn.setBackgroundResource(R.drawable.shape_btn_login_disable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSmsLoginBtnStyle(boolean z) {
        if (z) {
            this.SmsLoginBtn.setBackgroundResource(R.drawable.shape_btn_login_cancelable);
        } else {
            this.SmsLoginBtn.setBackgroundResource(R.drawable.shape_btn_login_disable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showOptionText(String str) {
        String str2;
        if (IsStringUtil.isEmpty(str)) {
            str = String.valueOf(SPUtils.get(this, "language_state", ""));
        }
        int hashCode = str.hashCode();
        if (hashCode == -704712386) {
            str2 = "zh-rCN";
        } else if (hashCode != -704711850) {
            if (hashCode == 3241) {
                str2 = "en";
            }
            this.optionText.setVisibility(0);
            this.optionText.setText(R.string.select_language);
        } else {
            str2 = "zh-rTW";
        }
        str.equals(str2);
        this.optionText.setVisibility(0);
        this.optionText.setText(R.string.select_language);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeLanguage(String str) {
        this.forgetPwdBtn = (TextView) findViewById(R.id.fg_psd);
        this.userInput.setHint(R.string.inputUserPrompt);
        this.pwdInput.setHint(R.string.inputPasswordPrompt);
        this.loginBtn.setText(R.string.login);
        this.forgetPwdBtn.setText(R.string.fg_psd);
        ((TextView) findViewById(R.id.tv_welcome)).setText(R.string.login_welcome);
        this.changeLoginWay.setText(R.string.login_by_sms);
        this.btnGetSmsCode.setText(R.string.get_sms_code);
        this.SmsUserInput.setHint(R.string.inputPhoneNum);
        this.SmsPwdInput.setHint(R.string.inputSMS_Prompt);
        this.SmsLoginBtn.setText(R.string.login);
        showOptionText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void getLoginFlag(LoginGetFlagJsonBean loginGetFlagJsonBean) {
        LoginGetFlagJsonBean.LoginUserInfoBean loginUserInfoBean;
        if (loginGetFlagJsonBean == null) {
            hideLoading();
            showToastMsg(2131821470);
            return;
        }
        String flag = loginGetFlagJsonBean.getFlag();
        if (IsStringUtil.isEmpty(flag)) {
            hideLoading();
            showToastMsg(2131821470);
        } else if ("0".equals(flag)) {
            hideLoading();
            if (IsStringUtil.isEmpty(loginGetFlagJsonBean.getMsg())) {
                ToastUtil.showToast(this, this.loginState == 1 ? R.string.loginSmsError : R.string.loginError);
            } else {
                ToastUtil.showToast(this, loginGetFlagJsonBean.getMsg());
            }
        } else if ("1".equals(flag)) {
            if (loginGetFlagJsonBean.getResult() == null || loginGetFlagJsonBean.getResult().size() <= 0 || (loginUserInfoBean = loginGetFlagJsonBean.getResult().get(0)) == null) {
                return;
            }
            this.requestLoginInfo.setSchoolId(String.valueOf(loginUserInfoBean.getSchoolid()));
            this.requestLoginInfo.setUserId(String.valueOf(loginUserInfoBean.getUserid()));
            this.requestLoginInfo.setPhone(String.valueOf(loginUserInfoBean.getTel()));
            this.requestLoginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.requestLoginInfo.setLoginInterfaceIP(String.valueOf(loginUserInfoBean.getWebServerHttp()));
            if (!IsStringUtil.isEmpty(loginUserInfoBean.getMixPassword())) {
                this.requestLoginInfo.setEncryptedPassword(loginUserInfoBean.getMixPassword());
            }
            if (IsStringUtil.isEmpty(this.requestLoginInfo.getSchoolId())) {
                showToastMsg(2131821470);
            } else {
                ((InputUserAndPwdPresenter) this.p1).sendToGetConfig(this.requestLoginInfo);
            }
        } else if ("2".equals(flag)) {
            this.requestLoginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.userList = loginGetFlagJsonBean.getResult();
            ((InputUserAndPwdPresenter) this.p1).getUserSelectInfoList(loginGetFlagJsonBean.getResult());
        } else if ("3".equals(flag)) {
            this.requestLoginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.userList = loginGetFlagJsonBean.getResult();
            ((InputUserAndPwdPresenter) this.p1).getSchoolSelectInfoList(loginGetFlagJsonBean.getResult());
        } else if ("4".equals(flag)) {
            this.requestLoginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.userList = loginGetFlagJsonBean.getResult();
            hideLoading();
            showInputPhone();
        } else if (FLAG_USERS_STUDENT_LOGIN.equals(flag)) {
            this.requestLoginInfo.setToken(loginGetFlagJsonBean.getToken());
            this.userList = loginGetFlagJsonBean.getResult();
            ((InputUserAndPwdPresenter) this.p1).getSchoolSelectInfoList(loginGetFlagJsonBean.getResult());
        } else {
            hideLoading();
            showToastMsg(2131821624);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void getLoginConfig(final Map<String, Object> map) {
        if (map == null) {
            loginFail(2131821470);
            return;
        }
        String valueOf = String.valueOf(map.get(KEY_NEED_CHANGE_PWD));
        if (!IsStringUtil.isEmpty(valueOf) && "1".equals(valueOf)) {
            hideLoading();
            String valueOf2 = String.valueOf(map.get("msg"));
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(valueOf2);
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.13
                /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.example.is.activities.login.InputUserAndPasswordActvity] */
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    String str;
                    iSAlertDialog2.dismiss();
                    String valueOf3 = !IsStringUtil.isEmpty(String.valueOf(map.get("webserverhttp"))) ? String.valueOf(map.get("webserverhttp")) : "http://app.ispt.com.cn:8084/isschool";
                    if (ISConstant.DEBUG_MODE) {
                        String valueOf4 = String.valueOf(SPUtils.get(InputUserAndPasswordActvity.this, "customIP", ""));
                        if (!IsStringUtil.isEmpty(valueOf4) && !"http://app.ispt.com.cn:8084/isschool".equals(valueOf4) && valueOf4.endsWith("/isschool")) {
                            str = valueOf4;
                            ?? r1 = InputUserAndPasswordActvity.this;
                            ChangePsdActivity.startChangePsdActivity(r1, str, ((InputUserAndPasswordActvity) r1).requestLoginInfo.getSchoolId(), InputUserAndPasswordActvity.this.requestLoginInfo.getUserId(), InputUserAndPasswordActvity.this.requestLoginInfo.getPassword(), false);
                        }
                    }
                    str = valueOf3;
                    ?? r12 = InputUserAndPasswordActvity.this;
                    ChangePsdActivity.startChangePsdActivity(r12, str, ((InputUserAndPasswordActvity) r12).requestLoginInfo.getSchoolId(), InputUserAndPasswordActvity.this.requestLoginInfo.getUserId(), InputUserAndPasswordActvity.this.requestLoginInfo.getPassword(), false);
                }
            });
            iSAlertDialog.show();
            return;
        }
        String valueOf3 = String.valueOf(map.get(KEY_NEED_SMS));
        if (!IsStringUtil.isEmpty(valueOf3) && "1".equals(valueOf3)) {
            hideLoading();
            this.requestLoginInfo.setSmsPhone(String.valueOf(map.get(KEY_SMS_PHONE)));
            SMSVerificationActvity.startSmsActivity(this, this.requestLoginInfo);
            return;
        }
        String valueOf4 = String.valueOf(map.get(KEY_FLAG));
        if (IsStringUtil.isEmpty(valueOf4)) {
            loginFail(2131821470);
        } else if ("1".equals(valueOf4)) {
            ((InputUserAndPwdPresenter) this.p1).saveLoginInfo(this.requestLoginInfo, map);
        } else if ("0".equals(valueOf4)) {
            loginFail(String.valueOf(map.get("msg")));
        } else {
            loginFail(2131821624);
        }
    }

    public static void startInputUserAndPasswordActivity(Context context, boolean z, boolean z2) {
        Intent intent = new Intent(context, InputUserAndPasswordActvity.class);
        intent.putExtra("isShowClose", z);
        intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, z2);
        context.startActivity(intent);
    }

    public static void startInputUserAndPasswordActivityWithUserInfo(Context context, boolean z, boolean z2, String str, String str2) {
        Intent intent = new Intent(context, InputUserAndPasswordActvity.class);
        intent.putExtra("isShowClose", z);
        intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, z2);
        intent.putExtra(ISMsgConstant.INTENT_KEY_USERID, str);
        intent.putExtra(ISMsgConstant.INTENT_KEY_PWD, str2);
        context.startActivity(intent);
    }

    public static void startInputUserAndPasswordActivityAndChangeSchool(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, InputUserAndPasswordActvity.class);
        intent.putExtra("isShowClose", false);
        intent.putExtra("autoLogin", true);
        intent.putExtra(ISMsgConstant.INTENT_KEY_USERID, str);
        intent.putExtra(ISMsgConstant.INTENT_KEY_PWD, str2);
        intent.putExtra(ISMsgConstant.INTENT_KEY_SELECT_SCHOOL_ID, str3);
        context.startActivity(intent);
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void showInputPhone() {
        View inflate = getLayoutInflater().inflate(R.layout.input_phone_num, (ViewGroup) null);
        this.inputPhoneCloseBtn = (ImageView) inflate.findViewById(R.id.img_close);
        this.inputPhoneInput = (EditText) inflate.findViewById(R.id.edit_phone);
        this.inputPhoneConfirmBtn = (TextView) inflate.findViewById(R.id.tv_sure);
        this.inputPhonePopView = new PopupWindow(inflate, -2, -2);
        setPopupClickListener();
        this.inputPhonePopView.setFocusable(true);
        this.inputPhonePopView.setOutsideTouchable(false);
        backgroundAlpha(0.3f);
        this.inputPhonePopView.setAnimationStyle(R.anim.anim_popupwindow_show);
        this.inputPhonePopView.showAtLocation(getWindow().getDecorView(), 17, 30, 0);
    }

    public void backgroundAlpha(float f) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.alpha = f;
        getWindow().setAttributes(attributes);
        getWindow().addFlags(2);
    }

    private void setPopupClickListener() {
        this.inputPhoneCloseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.hideInputPhone();
            }
        });
        this.inputPhoneConfirmBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.15
            /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, com.example.is.activities.login.InputUserAndPasswordActvity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r5 = InputUserAndPasswordActvity.this;
                SoftInputUtil.hideSoftInput((Context) r5, ((InputUserAndPasswordActvity) r5).inputPhoneInput);
                InputUserAndPasswordActvity.this.requestLoginInfo.setPhone(String.valueOf(InputUserAndPasswordActvity.this.inputPhoneInput.getText()));
                if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.requestLoginInfo.getPhone())) {
                    if (BaseStringUtil.isNumeric(InputUserAndPasswordActvity.this.requestLoginInfo.getPhone()) && InputUserAndPasswordActvity.this.requestLoginInfo.getPhone().length() >= 11) {
                        ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList = new ArrayList<>();
                        Iterator it = InputUserAndPasswordActvity.this.userList.iterator();
                        while (it.hasNext()) {
                            LoginGetFlagJsonBean.LoginUserInfoBean loginUserInfoBean = (LoginGetFlagJsonBean.LoginUserInfoBean) it.next();
                            if (InputUserAndPasswordActvity.this.requestLoginInfo.getPhone().equals(loginUserInfoBean.getTel())) {
                                arrayList.add(loginUserInfoBean);
                            }
                        }
                        if (arrayList.size() > 1) {
                            InputUserAndPasswordActvity.this.hideInputPhone();
                            ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).getSchoolSelectInfoList(arrayList);
                            return;
                        } else if (arrayList.size() == 1) {
                            InputUserAndPasswordActvity.this.requestLoginInfo.setSchoolId(arrayList.get(0).getSchoolid());
                            InputUserAndPasswordActvity.this.requestLoginInfo.setUserId(arrayList.get(0).getUserid());
                            InputUserAndPasswordActvity.this.requestLoginInfo.setPhone(String.valueOf(arrayList.get(0).getTel()));
                            InputUserAndPasswordActvity.this.requestLoginInfo.setLoginInterfaceIP(String.valueOf(arrayList.get(0).getWebServerHttp()));
                            if (!IsStringUtil.isEmpty(String.valueOf(arrayList.get(0).getMixPassword()))) {
                                InputUserAndPasswordActvity.this.requestLoginInfo.setEncryptedPassword(String.valueOf(arrayList.get(0).getMixPassword()));
                            }
                            if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.requestLoginInfo.getSchoolId())) {
                                ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).sendToGetConfig(InputUserAndPasswordActvity.this.requestLoginInfo);
                                return;
                            } else {
                                InputUserAndPasswordActvity.this.showToastMsg(2131821470);
                                return;
                            }
                        } else {
                            InputUserAndPasswordActvity.this.showToastMsg(R.string.login_input_phone_error);
                            return;
                        }
                    }
                    InputUserAndPasswordActvity.this.showToastMsg(R.string.please_input_right_phone);
                    return;
                }
                InputUserAndPasswordActvity.this.showToastMsg(R.string.please_input_right_phone);
            }
        });
        this.inputPhonePopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.16
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                InputUserAndPasswordActvity.this.backgroundAlpha(1.0f);
            }
        });
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void hideInputPhone() {
        PopupWindow popupWindow = this.inputPhonePopView;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.inputPhonePopView.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void loginSuccess() {
        TabActivity.startTabActivity(this);
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void showUserSelectView(List<UserSelectInfoJsonBean> list) {
        View inflate = getLayoutInflater().inflate(R.layout.select_user, (ViewGroup) null);
        this.userSelectCloseBtn = inflate.findViewById(R.id.ib_select_user_close);
        this.userSelectListView = (ListView) inflate.findViewById(R.id.lv_user);
        this.userSelectPopView = new PopupWindow(inflate, -2, -2);
        initUserSelectPopView(list);
        this.userSelectPopView.setFocusable(true);
        this.userSelectPopView.setOutsideTouchable(true);
        backgroundAlpha(0.3f);
        this.userSelectPopView.setAnimationStyle(R.anim.anim_popupwindow_show);
        this.userSelectPopView.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initUserSelectPopView(List<UserSelectInfoJsonBean> list) {
        UserSelectAdapter userSelectAdapter = new UserSelectAdapter(this, 0, list);
        this.userSelectAdapter = userSelectAdapter;
        this.userSelectListView.setAdapter((ListAdapter) userSelectAdapter);
        this.userSelectListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.17
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                InputUserAndPasswordActvity.this.hideUserSelectView();
                UserSelectInfoJsonBean selectedItem = InputUserAndPasswordActvity.this.userSelectAdapter.getSelectedItem(i);
                InputUserAndPasswordActvity.this.requestLoginInfo.setSchoolId(selectedItem.getSchoolId());
                InputUserAndPasswordActvity.this.requestLoginInfo.setUserId(selectedItem.getUserId());
                InputUserAndPasswordActvity.this.requestLoginInfo.setPhone(String.valueOf(selectedItem.getPhone()));
                InputUserAndPasswordActvity.this.requestLoginInfo.setLoginInterfaceIP(String.valueOf(selectedItem.getWebServerHttp()));
                if (!IsStringUtil.isEmpty(String.valueOf(selectedItem.getEncryptedPassword()))) {
                    InputUserAndPasswordActvity.this.requestLoginInfo.setEncryptedPassword(String.valueOf(selectedItem.getEncryptedPassword()));
                }
                if (!IsStringUtil.isEmpty(InputUserAndPasswordActvity.this.requestLoginInfo.getSchoolId())) {
                    ((InputUserAndPwdPresenter) InputUserAndPasswordActvity.this.p1).sendToGetConfig(InputUserAndPasswordActvity.this.requestLoginInfo);
                } else {
                    InputUserAndPasswordActvity.this.showToastMsg(2131821470);
                }
            }
        });
        this.userSelectCloseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.hideUserSelectView();
            }
        });
        this.userSelectPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.19
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                InputUserAndPasswordActvity.this.backgroundAlpha(1.0f);
            }
        });
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void hideUserSelectView() {
        PopupWindow popupWindow = this.userSelectPopView;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.userSelectPopView.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void showSchoolSelectView(List<DBDistrict> list, List<String> list2) {
        View inflate = getLayoutInflater().inflate(R.layout.select_school_layout, (ViewGroup) null);
        this.schoolSelectCloseBtn = (ImageButton) inflate.findViewById(2131362903);
        this.provinceSelect = (Spinner) inflate.findViewById(R.id.provinceSelect);
        this.citySelect = (Spinner) inflate.findViewById(R.id.citySelect);
        this.districtSelect = (Spinner) inflate.findViewById(R.id.districtSelect);
        this.schoolSelect = (Spinner) inflate.findViewById(R.id.schoolSelect);
        this.schoolLoginBtn = (Button) inflate.findViewById(R.id.loginButton);
        this.schoolSelectPopView = new PopupWindow(inflate, (int) (UIUtils.getScreenWidth(this) * 0.8d), (int) (UIUtils.getScreenHeight(this) * 0.8d));
        backgroundAlpha(0.3f);
        initSchoolSelectPopView();
        this.mProvinceList = list;
        this.mSchoolIDList = list2;
        ((SchoolPresenter) this.p2).initDBSchoolListByProvinceListAndSchoolList(this, new DBDistrict("0", "0", 0L, "0"), 0, 0, list, list2);
        this.schoolSelectPopView.setFocusable(true);
        this.schoolSelectPopView.setOutsideTouchable(false);
        this.schoolSelectPopView.setAnimationStyle(R.anim.anim_popupwindow_show);
        this.schoolSelectPopView.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
        this.schoolSelectPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity$$ExternalSyntheticLambda1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                InputUserAndPasswordActvity.this.m70lambda$showSchoolSelectView$0$comexampleisactivitiesloginInputUserAndPasswordActvity();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showSchoolSelectView$0$com-example-is-activities-login-InputUserAndPasswordActvity  reason: not valid java name */
    public /* synthetic */ void m70lambda$showSchoolSelectView$0$comexampleisactivitiesloginInputUserAndPasswordActvity() {
        backgroundAlpha(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void showSchoolSelectView(List<DBSchool> list) {
        View inflate = getLayoutInflater().inflate(R.layout.select_school_this_page_layout, (ViewGroup) null);
        this.schoolSelectCloseBtn = (ImageButton) inflate.findViewById(2131362903);
        this.schoolSelect = (Spinner) inflate.findViewById(R.id.schoolSelect);
        this.schoolLoginBtn = (Button) inflate.findViewById(R.id.loginButton);
        this.schoolSelectPopView = new PopupWindow(inflate, (int) (UIUtils.getScreenWidth(this) * 0.8d), (int) (UIUtils.getScreenHeight(this) * 0.8d));
        backgroundAlpha(0.3f);
        initSchoolSelectPopView();
        showSchoolFromDb(list, 0);
        this.schoolSelectPopView.setFocusable(true);
        this.schoolSelectPopView.setOutsideTouchable(false);
        this.schoolSelectPopView.setAnimationStyle(R.anim.anim_popupwindow_show);
        this.schoolSelectPopView.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
        this.schoolSelectPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity$$ExternalSyntheticLambda2
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                InputUserAndPasswordActvity.this.m71lambda$showSchoolSelectView$1$comexampleisactivitiesloginInputUserAndPasswordActvity();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showSchoolSelectView$1$com-example-is-activities-login-InputUserAndPasswordActvity  reason: not valid java name */
    public /* synthetic */ void m71lambda$showSchoolSelectView$1$comexampleisactivitiesloginInputUserAndPasswordActvity() {
        backgroundAlpha(1.0f);
    }

    private void initSchoolSelectPopView() {
        Spinner spinner = this.provinceSelect;
        if (spinner != null) {
            spinner.setEnabled(false);
        }
        Spinner spinner2 = this.citySelect;
        if (spinner2 != null) {
            spinner2.setEnabled(false);
        }
        Spinner spinner3 = this.districtSelect;
        if (spinner3 != null) {
            spinner3.setEnabled(false);
        }
        Spinner spinner4 = this.schoolSelect;
        if (spinner4 != null) {
            spinner4.setEnabled(false);
        }
        this.schoolSelectCloseBtn.setVisibility(0);
        this.schoolSelectCloseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.20
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputUserAndPasswordActvity.this.hideSchoolSelectView();
            }
        });
        this.schoolLoginBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputUserAndPasswordActvity.this.m69lambda$initSchoolSelectPopView$2$comexampleisactivitiesloginInputUserAndPasswordActvity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initSchoolSelectPopView$2$com-example-is-activities-login-InputUserAndPasswordActvity  reason: not valid java name */
    public /* synthetic */ void m69lambda$initSchoolSelectPopView$2$comexampleisactivitiesloginInputUserAndPasswordActvity(View view) {
        if (IsStringUtil.isEmpty(this.selectedSchoolID)) {
            showToastMsg(R.string.login_school_no);
            return;
        }
        ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList = new ArrayList<>();
        Iterator<LoginGetFlagJsonBean.LoginUserInfoBean> it = this.userList.iterator();
        while (it.hasNext()) {
            LoginGetFlagJsonBean.LoginUserInfoBean next = it.next();
            if (this.selectedSchoolID.equals(next.getSchoolid())) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 1) {
            hideSchoolSelectView();
            ((InputUserAndPwdPresenter) this.p1).getUserSelectInfoList(arrayList);
        } else if (arrayList.size() == 1) {
            this.requestLoginInfo.setSchoolId(this.selectedSchoolID);
            this.requestLoginInfo.setUserId(arrayList.get(0).getUserid());
            this.requestLoginInfo.setPhone(String.valueOf(arrayList.get(0).getTel()));
            this.requestLoginInfo.setLoginInterfaceIP(String.valueOf(arrayList.get(0).getWebServerHttp()));
            if (!IsStringUtil.isEmpty(String.valueOf(arrayList.get(0).getMixPassword()))) {
                this.requestLoginInfo.setEncryptedPassword(String.valueOf(arrayList.get(0).getMixPassword()));
            }
            if (IsStringUtil.isEmpty(this.requestLoginInfo.getSchoolId())) {
                showToastMsg(2131821470);
            } else {
                ((InputUserAndPwdPresenter) this.p1).sendToGetConfig(this.requestLoginInfo);
            }
        } else {
            ToastUtil.showToast(this, (int) R.string.have_not_school);
        }
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void hideSchoolSelectView() {
        PopupWindow popupWindow = this.schoolSelectPopView;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.schoolSelectPopView.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ISchoolView
    public void showDistrictFromDb(final List<DBDistrict> list, int i) {
        final Spinner spinner;
        if (i == 0) {
            spinner = this.provinceSelect;
        } else if (i == 1) {
            spinner = this.citySelect;
        } else if (i == 2) {
            spinner = this.districtSelect;
        } else {
            spinner = this.provinceSelect;
        }
        DistrictAdapter districtAdapter = new DistrictAdapter(this, 0, list);
        districtAdapter.setDropDownViewResource(R.layout.layout_spinner_item);
        spinner.setAdapter((SpinnerAdapter) districtAdapter);
        spinner.setEnabled(true);
        if (list == null || list.size() == 0) {
            showToastMsg(2131821470);
        } else {
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.21
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                    String dt_pid = ((DBDistrict) list.get(i2)).getDt_pid();
                    if (spinner.equals(InputUserAndPasswordActvity.this.provinceSelect)) {
                        InputUserAndPasswordActvity.this.selectedUIType = 0;
                        ((SchoolPresenter) InputUserAndPasswordActvity.this.p2).initDBSchoolListByProvinceListAndSchoolList(InputUserAndPasswordActvity.this, (DBDistrict) list.get(i2), InputUserAndPasswordActvity.this.selectedUIType, 1, InputUserAndPasswordActvity.this.mProvinceList, InputUserAndPasswordActvity.this.mSchoolIDList);
                    } else if (!spinner.equals(InputUserAndPasswordActvity.this.citySelect)) {
                        if (spinner.equals(InputUserAndPasswordActvity.this.districtSelect)) {
                            ((SchoolPresenter) InputUserAndPasswordActvity.this.p2).initDBSchoolListByProvinceListAndSchoolList(InputUserAndPasswordActvity.this, (DBDistrict) list.get(i2), (dt_pid == null || dt_pid.equals("")) ? InputUserAndPasswordActvity.this.selectedUIType : 2, 3, InputUserAndPasswordActvity.this.mProvinceList, InputUserAndPasswordActvity.this.mSchoolIDList);
                        }
                    } else {
                        if (dt_pid == null || dt_pid.equals("")) {
                            InputUserAndPasswordActvity.this.selectedUIType = 0;
                        } else {
                            InputUserAndPasswordActvity.this.selectedUIType = 1;
                        }
                        ((SchoolPresenter) InputUserAndPasswordActvity.this.p2).initDBSchoolListByProvinceListAndSchoolList(InputUserAndPasswordActvity.this, (DBDistrict) list.get(i2), InputUserAndPasswordActvity.this.selectedUIType, 2, InputUserAndPasswordActvity.this.mProvinceList, InputUserAndPasswordActvity.this.mSchoolIDList);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ISchoolView
    public void showSchoolFromDb(final List<DBSchool> list, int i) {
        SchoolAdapter schoolAdapter = new SchoolAdapter(this, 0, list);
        schoolAdapter.setDropDownViewResource(R.layout.layout_spinner_item);
        this.schoolSelect.setAdapter((SpinnerAdapter) schoolAdapter);
        this.schoolSelect.setEnabled(true);
        this.schoolSelect.setSelection(i, true);
        if (list == null || list.size() == 0) {
            showToastMsg(R.string.login_school_no);
            return;
        }
        this.selectedSchoolID = list.get(0).getSl_id();
        this.schoolSelect.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.22
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                InputUserAndPasswordActvity.this.selectedSchoolID = ((DBSchool) list.get(i2)).getSl_id();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getNewVersion(Bundle bundle) {
        String str;
        String str2 = null;
        if (bundle != null) {
            str2 = bundle.getString(ISMsgConstant.INTENT_KEY_USERID);
            str = bundle.getString(ISMsgConstant.INTENT_KEY_PWD);
        } else {
            str = null;
        }
        if (IsStringUtil.isEmpty(str2) && IsStringUtil.isEmpty(str) && ((Long) SPUtils.get(this, "dbVersion_time", 0L)).longValue() <= 0) {
            AppUpdateUtil.getNewVersion(this, ISUrlConstant.GET_VERSION_URL, "", "", false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPresenter1 */
    public InputUserAndPwdPresenter m72createPresenter1() {
        return new InputUserAndPwdPresenter(this);
    }

    /* renamed from: createPresenter2 */
    public SchoolPresenter m73createPresenter2() {
        return new SchoolPresenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCurrentFocus() != null && getCurrentFocus().getWindowToken() != null) {
            SoftInputUtil.hideSoftInput(this, (View) null);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void loginFail(int i) {
        hideLoading();
        showToastMsg(i);
        this.autoLoginLayout.setVisibility(8);
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void loginFail(String str) {
        hideLoading();
        showToastMsg(str);
        this.autoLoginLayout.setVisibility(8);
    }

    @Override // com.example.is.view.IInputUserAndPwdView
    public void getSmsCodeSuccess(String str) {
        this.requestLoginInfo.setSmsLoginToken(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void getSmsCodeFail(String str) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setIcon((int) R.drawable.isabout);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.24
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
        this.btnGetSmsCode.setEnabled(true);
        this.btnGetSmsCode.setText(R.string.get_sms_code);
        this.GetSmsBtnEnabledHandler.removeCallbacks(this.GetSmsBtnEnabledRunnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IInputUserAndPwdView
    public void getSmsCodeFail(int i) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setIcon((int) R.drawable.isabout);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(getString(i));
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.25
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
        this.btnGetSmsCode.setEnabled(true);
        this.btnGetSmsCode.setText(R.string.get_sms_code);
        this.GetSmsBtnEnabledHandler.removeCallbacks(this.GetSmsBtnEnabledRunnable);
    }

    public void showLoading(final int i, final boolean z) {
        if (isFinishing() || this.autoLogin) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.26
            @Override // java.lang.Runnable
            public void run() {
                if (InputUserAndPasswordActvity.this.progressDialog == null) {
                    InputUserAndPasswordActvity.this.progressDialog = new ProgressDialog(InputUserAndPasswordActvity.this, 3);
                }
                InputUserAndPasswordActvity.this.progressDialog.setMessage(InputUserAndPasswordActvity.this.getString(i));
                InputUserAndPasswordActvity.this.progressDialog.setCancelable(z);
                InputUserAndPasswordActvity.this.progressDialog.show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showDebugAlert() {
        final List<DebugAlertBean> initDebugList = getInitDebugList(this);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        int size = initDebugList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = initDebugList.get(i).getName() + "(" + initDebugList.get(i).getUrl() + ")";
        }
        builder.setSingleChoiceItems(strArr, 0, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.28
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                InputUserAndPasswordActvity.this.debugIPMode = i2;
            }
        });
        final EditText editText = new EditText(this);
        editText.setHint("自定义IP(例:http://192.168.0.140:8080/isschool)");
        builder.setView(editText);
        builder.setPositiveButton(2131820897, (DialogInterface.OnClickListener) null);
        builder.setNegativeButton(2131820797, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.29
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        builder.setCancelable(false);
        final AlertDialog create = builder.create();
        if (create.getWindow() != null) {
            create.getWindow().setSoftInputMode(4);
        }
        create.show();
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.30
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SoftInputUtil.hideSoftInput(InputUserAndPasswordActvity.this, editText);
                String valueOf = String.valueOf(editText.getText());
                if (!IsStringUtil.isEmpty(valueOf)) {
                    if (InputUserAndPasswordActvity.this.checkInputIp(valueOf)) {
                        if (!valueOf.startsWith("http")) {
                            valueOf = JPushConstants.HTTP_PRE + valueOf;
                        }
                        SPUtils.put(InputUserAndPasswordActvity.this, "customIP", valueOf);
                        ISConstant.DEBUG_MODE = true;
                        SPUtils.put(InputUserAndPasswordActvity.this, "debugMode", Boolean.valueOf(ISConstant.DEBUG_MODE));
                        create.dismiss();
                        InputUserAndPasswordActvity.this.parentLayout.startAnimation(AnimationUtils.loadAnimation(InputUserAndPasswordActvity.this, R.anim.anim_zoom_exit));
                        new Thread(new Runnable() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.30.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    Thread.sleep(1000L);
                                    ActivityController.finishAll();
                                    System.exit(0);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                            }
                        }).start();
                        return;
                    }
                    ToastUtil.showToast(InputUserAndPasswordActvity.this, "请输入正确的ip!");
                    return;
                }
                SPUtils.put(InputUserAndPasswordActvity.this, "customIP", ((DebugAlertBean) initDebugList.get(InputUserAndPasswordActvity.this.debugIPMode)).getUrl());
                ISConstant.DEBUG_MODE = InputUserAndPasswordActvity.this.debugIPMode != 0;
                SPUtils.put(InputUserAndPasswordActvity.this, "debugMode", Boolean.valueOf(ISConstant.DEBUG_MODE));
                create.dismiss();
                InputUserAndPasswordActvity.this.parentLayout.startAnimation(AnimationUtils.loadAnimation(InputUserAndPasswordActvity.this, R.anim.anim_zoom_exit));
                new Thread(new Runnable() { // from class: com.example.is.activities.login.InputUserAndPasswordActvity.30.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                            ActivityController.finishAll();
                            System.exit(0);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            }
        });
    }

    private List<DebugAlertBean> getInitDebugList(Context context) {
        ArrayList arrayList = new ArrayList();
        DebugAlertBean debugAlertBean = new DebugAlertBean();
        debugAlertBean.setUrl("http://app.ispt.com.cn:8084/isschool");
        debugAlertBean.setName("正式URL");
        arrayList.add(debugAlertBean);
        String valueOf = String.valueOf(SPUtils.get(context, "customIP", ""));
        if (!IsStringUtil.isEmpty(valueOf)) {
            DebugAlertBean debugAlertBean2 = new DebugAlertBean();
            debugAlertBean2.setUrl(valueOf);
            debugAlertBean2.setName("上次使用的IP");
            arrayList.add(debugAlertBean2);
        }
        return arrayList;
    }
}