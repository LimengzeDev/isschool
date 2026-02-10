package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.presenter.ChangePsdPresenter;
import com.example.is.view.IChangePsdView;
import com.xckj.base.Utils.tool.BroadcastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseMVPActivity;

public class ChangePsdActivity extends BaseMVPActivity<IChangePsdView, ChangePsdPresenter> implements IChangePsdView {
    private static final String KEY_NEED_SHOW_OLD_PASSWORD = "needShowOldPwd";
    private static final String KEY_OLD_PASSWORD = "oldPwd";
    private static final String KEY_SCHOOL_ID = "schoolId";
    private static final String KEY_SCHOOL_IP = "schoolIp";
    private static final String KEY_USER_ID = "userId";
    private ImageButton backView;
    private Button commitBtn;
    private LinearLayout layout;
    private EditText newPsdText;
    private EditText oldPsdText;
    private TextView pwdStrengthHint;
    private String schoolID;
    private String schoolIP;
    private String thisSchoolId;
    private String thisUserId;
    private TextView titleView;
    private String userID;
    private EditText verifyPsdText;
    private boolean needShowOldPwd = true;
    private String defultOldPwd = "";
    private String pwdRule = "";
    private String ruleAlert = "";

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_change_psd);
        findViews();
        initData(bundle);
        initViews();
    }

    private void findViews() {
        this.oldPsdText = (EditText) findViewById(R.id.et_psd_old);
        this.newPsdText = (EditText) findViewById(R.id.et_psd_new);
        this.verifyPsdText = (EditText) findViewById(R.id.et_psd_verify);
        this.pwdStrengthHint = (TextView) findViewById(R.id.hint_pwd_strength_too_low);
        this.commitBtn = (Button) findViewById(R.id.btn_commit);
        this.titleView = (TextView) findViewById(2131362902);
        this.backView = (ImageButton) findViewById(2131362903);
        this.layout = (LinearLayout) findViewById(2131362912);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.thisUserId = loginInfo.getUserID();
        this.thisSchoolId = loginInfo.getSchoolID();
        if (bundle != null) {
            this.defultOldPwd = bundle.getString(KEY_OLD_PASSWORD);
            this.needShowOldPwd = bundle.getBoolean(KEY_NEED_SHOW_OLD_PASSWORD);
            this.schoolID = bundle.getString(KEY_SCHOOL_ID);
            this.userID = bundle.getString(KEY_USER_ID);
            this.schoolIP = bundle.getString(KEY_SCHOOL_IP);
        } else if (getIntent() != null) {
            this.defultOldPwd = getIntent().getStringExtra(KEY_OLD_PASSWORD);
            this.needShowOldPwd = getIntent().getBooleanExtra(KEY_NEED_SHOW_OLD_PASSWORD, true);
            this.schoolID = getIntent().getStringExtra(KEY_SCHOOL_ID);
            this.userID = getIntent().getStringExtra(KEY_USER_ID);
            this.schoolIP = getIntent().getStringExtra(KEY_SCHOOL_IP);
        }
        if (IsStringUtil.isEmpty(this.schoolID) || IsStringUtil.isEmpty(this.userID) || IsStringUtil.isEmpty(this.schoolIP)) {
            showToastMsg(2131820918);
        }
        ((ChangePsdPresenter) this.p).getPwdRule(this.schoolIP + getString(R.string.method_get_psd_rule), this.schoolID, this.userID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        if (!IsStringUtil.isEmpty(this.defultOldPwd)) {
            this.oldPsdText.setText(this.defultOldPwd);
        } else {
            this.needShowOldPwd = true;
        }
        if (!this.needShowOldPwd) {
            this.oldPsdText.setVisibility(8);
        }
        StatusBarUtil.initSystemBar(this, this.layout);
        this.titleView.setText(R.string.title_change_pwd);
        this.backView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ChangePsdActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChangePsdActivity.this.finish();
            }
        });
        this.commitBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ChangePsdActivity.2
            /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.example.is.activities.setting.ChangePsdActivity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r2 = ChangePsdActivity.this;
                SoftInputUtil.hideSoftInput((Context) r2, ((ChangePsdActivity) r2).verifyPsdText);
                ChangePsdActivity.this.commitRequest();
            }
        });
        this.oldPsdText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.setting.ChangePsdActivity.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.toString().contains(" ")) {
                    String str = "";
                    for (String str2 : charSequence.toString().split(" ")) {
                        str = str + str2;
                    }
                    ChangePsdActivity.this.oldPsdText.setText(str);
                    ChangePsdActivity.this.oldPsdText.setSelection(i);
                }
            }
        });
        this.newPsdText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.setting.ChangePsdActivity.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.toString().contains(" ")) {
                    String str = "";
                    for (String str2 : charSequence.toString().split(" ")) {
                        str = str + str2;
                    }
                    ChangePsdActivity.this.newPsdText.setText(str);
                    ChangePsdActivity.this.newPsdText.setSelection(i);
                }
                if (IsStringUtil.isEmpty(ChangePsdActivity.this.pwdRule)) {
                    return;
                }
                ChangePsdActivity.this.pwdStrengthHint.setVisibility(IsStringUtil.isEmpty(charSequence) || charSequence.toString().matches(ChangePsdActivity.this.pwdRule) ? 8 : 0);
                if (IsStringUtil.isEmpty(ChangePsdActivity.this.ruleAlert)) {
                    ChangePsdActivity.this.pwdStrengthHint.setText(R.string.input_psd_strength_is_low);
                } else {
                    ChangePsdActivity.this.pwdStrengthHint.setText(ChangePsdActivity.this.ruleAlert);
                }
            }
        });
        this.verifyPsdText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.setting.ChangePsdActivity.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.toString().contains(" ")) {
                    String str = "";
                    for (String str2 : charSequence.toString().split(" ")) {
                        str = str + str2;
                    }
                    ChangePsdActivity.this.verifyPsdText.setText(str);
                    ChangePsdActivity.this.verifyPsdText.setSelection(i);
                }
            }
        });
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(KEY_OLD_PASSWORD, this.defultOldPwd);
        bundle.putBoolean(KEY_NEED_SHOW_OLD_PASSWORD, this.needShowOldPwd);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitRequest() {
        String obj = this.oldPsdText.getText().toString();
        String obj2 = this.newPsdText.getText().toString();
        String obj3 = this.verifyPsdText.getText().toString();
        if (IsStringUtil.isEmpty(obj)) {
            showToastMsg(R.string.old_pwd_is_empty);
        } else if (IsStringUtil.isEmpty(obj2)) {
            showToastMsg(R.string.new_pwd_is_empty);
        } else if (obj2.length() > 15) {
            showToastMsg(R.string.pwd_is_too_long);
        } else if (!obj2.equals(obj3)) {
            showToastMsg(R.string.twice_pwd_is_different);
        } else if (obj2.equals(obj)) {
            showToastMsg(R.string.old_new_pwd_is_same);
        } else {
            ((ChangePsdPresenter) this.p).changePsd(this.schoolIP + getString(R.string.method_change_psd), this.schoolID, this.userID, this.oldPsdText.getText().toString(), this.newPsdText.getText().toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public ChangePsdPresenter m160createPersenter() {
        return new ChangePsdPresenter(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IChangePsdView
    public void logout() {
        Intent intent = new Intent();
        intent.setAction(ISBroadcastConstant.LOGIN_LOG_OUT);
        BroadcastUtil.sendIsBroadcast(this, intent);
    }

    @Override // com.example.is.view.IChangePsdView
    public void setPwdRule(FlagJsonBean flagJsonBean) {
        if (flagJsonBean != null) {
            this.pwdRule = flagJsonBean.getResult();
            this.ruleAlert = flagJsonBean.getMsg();
        }
    }

    public static void startChangePsdActivity(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ChangePsdActivity.class);
        intent.putExtra(KEY_SCHOOL_IP, str);
        intent.putExtra(KEY_SCHOOL_ID, str2);
        intent.putExtra(KEY_USER_ID, str3);
        context.startActivity(intent);
    }

    public static void startChangePsdActivity(Context context, String str, String str2, String str3, String str4, boolean z) {
        Intent intent = new Intent(context, ChangePsdActivity.class);
        intent.putExtra(KEY_OLD_PASSWORD, str4);
        intent.putExtra(KEY_NEED_SHOW_OLD_PASSWORD, z);
        intent.putExtra(KEY_SCHOOL_IP, str);
        intent.putExtra(KEY_SCHOOL_ID, str2);
        intent.putExtra(KEY_USER_ID, str3);
        context.startActivity(intent);
    }
}