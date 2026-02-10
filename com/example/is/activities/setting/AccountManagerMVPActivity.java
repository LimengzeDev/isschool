package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.company.NetSDK.CtrlType;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.login.InputUserAndPasswordActvity;
import com.example.is.adapter.AccountManagerAdapter;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.AccoutManagerPresenter;
import com.example.is.view.IAccoutView;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenu;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuCreator;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuItem;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuListView;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.base.bean.dbbean.DBAccount;
import com.xckj.base.db.DBHelper;
import java.util.List;
import java.util.Map;

public class AccountManagerMVPActivity extends BaseMVPActivity<IAccoutView, AccoutManagerPresenter> implements IAccoutView {
    private static final String FLAG_RESULT_ERROR = "0";
    private static final String FLAG_RESULT_OK = "1";
    private static final String KEY_FLAG = "flag";
    private static final String KEY_MSG = "msg";
    private static final String KEY_NEED_CHANGE_PWD = "errorPswCheck";
    private AccountManagerAdapter accountAdapter;
    private List<DBAccount> accountList;
    private ImageButton backBtn;
    private InputLoginInfoBean loginInfo = new InputLoginInfoBean();
    private SwipeMenuListView lv_accouListView;
    private DBAccount mAccount;
    private TextView titleView;
    private LinearLayout title_layout;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViews();
        initData();
        initViews();
        setListener();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void queryAccountList() {
        this.accountList = DBHelper.getInstance(this).getAllAccount();
    }

    public void findViews() {
        requestWindowFeature(1);
        setContentView(R.layout.account_list);
        this.lv_accouListView = findViewById(R.id.lv_account_list);
        this.title_layout = (LinearLayout) findViewById(2131362912);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.titleView = (TextView) findViewById(2131362902);
    }

    public void initData() {
        queryAccountList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initViews() {
        StatusBarUtil.initSystemBar(this, this.title_layout);
        this.titleView.setText(2131820686);
        AccountManagerAdapter accountManagerAdapter = new AccountManagerAdapter(this, 0, this.accountList);
        this.accountAdapter = accountManagerAdapter;
        this.lv_accouListView.setAdapter(accountManagerAdapter);
        initSwipeListView();
    }

    private void initSwipeListView() {
        SwipeMenuCreator swipeMenuCreator = new SwipeMenuCreator() { // from class: com.example.is.activities.setting.AccountManagerMVPActivity.1
            public void create(SwipeMenu swipeMenu) {
                if (swipeMenu.getViewType() == 2) {
                    SwipeMenuItem swipeMenuItem = new SwipeMenuItem(AccountManagerMVPActivity.this);
                    swipeMenuItem.setBackground(new ColorDrawable(Color.rgb((int) CtrlType.SDK_CTRL_INFRARED_KEY, 63, 37)));
                    swipeMenuItem.setWidth(AccountManagerMVPActivity.this.dp2px(90));
                    swipeMenuItem.setTitle((int) R.string.delete);
                    swipeMenuItem.setTitleSize(18);
                    swipeMenuItem.setTitleColor(-1);
                    swipeMenu.addMenuItem(swipeMenuItem);
                }
            }
        };
        this.lv_accouListView.setSwipeDirection(1);
        this.lv_accouListView.setMenuCreator(swipeMenuCreator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public void setListener() {
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.AccountManagerMVPActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityController.finishSingleActivity(AccountManagerMVPActivity.this);
            }
        });
        this.lv_accouListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.setting.AccountManagerMVPActivity.3
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                int itemViewType = AccountManagerMVPActivity.this.accountAdapter.getItemViewType(i);
                DBAccount selectedItem = AccountManagerMVPActivity.this.accountAdapter.getSelectedItem();
                DBAccount item = AccountManagerMVPActivity.this.accountAdapter.getItem(i);
                if (itemViewType == 0) {
                    InputUserAndPasswordActvity.startInputUserAndPasswordActivity(AccountManagerMVPActivity.this, true, false);
                } else if (itemViewType == 1) {
                    ((AccoutManagerPresenter) AccountManagerMVPActivity.this.p).logoutAndClearDb(selectedItem);
                } else {
                    ISApplication iSApplication = (ISApplication) AccountManagerMVPActivity.this.getApplication();
                    if ("学生".equals(iSApplication.getLoginInfo().getUserType()) && iSApplication.getStartTime() > 0) {
                        SPUtils.put(AccountManagerMVPActivity.this, "residueStartTime", Long.valueOf(iSApplication.getStartTime()));
                        SPUtils.put(AccountManagerMVPActivity.this, "residueEndTime", Long.valueOf(System.currentTimeMillis()));
                    }
                    AccountManagerMVPActivity.this.mAccount = item;
                    String userID = AccountManagerMVPActivity.this.mAccount.getUserID();
                    String userPassword = AccountManagerMVPActivity.this.mAccount.getUserPassword();
                    String encryptedPassword = AccountManagerMVPActivity.this.mAccount.getEncryptedPassword();
                    String phoneNo = AccountManagerMVPActivity.this.mAccount.getPhoneNo();
                    String schoolID = AccountManagerMVPActivity.this.mAccount.getSchoolID();
                    String ext = AccountManagerMVPActivity.this.mAccount.getExt();
                    String loginInputID = AccountManagerMVPActivity.this.mAccount.getLoginInputID();
                    String loginInterfaceIP = AccountManagerMVPActivity.this.mAccount.getLoginInterfaceIP();
                    AccountManagerMVPActivity.this.loginInfo.setSchoolId(schoolID);
                    AccountManagerMVPActivity.this.loginInfo.setPassword(userPassword);
                    AccountManagerMVPActivity.this.loginInfo.setEncryptedPassword(encryptedPassword);
                    AccountManagerMVPActivity.this.loginInfo.setUserId(userID);
                    AccountManagerMVPActivity.this.loginInfo.setPhone(phoneNo);
                    AccountManagerMVPActivity.this.loginInfo.setToken(ext);
                    AccountManagerMVPActivity.this.loginInfo.setLoginInputID(loginInputID);
                    if (ISConstant.DEBUG_MODE) {
                        String valueOf = String.valueOf(SPUtils.get(AccountManagerMVPActivity.this, "customIP", ""));
                        if (!IsStringUtil.isEmpty(valueOf) && !"http://app.ispt.com.cn:8084/isschool".equals(valueOf) && valueOf.endsWith("/isschool")) {
                            loginInterfaceIP = valueOf;
                        }
                    }
                    AccountManagerMVPActivity.this.loginInfo.setLoginInterfaceIP(loginInterfaceIP);
                    AccountManagerMVPActivity.this.loginInfo.setAPPVersion(AppInfoUtil.getVersionName(AccountManagerMVPActivity.this));
                    if (!IsStringUtil.isEmpty(ext) && !IsStringUtil.isEmpty(loginInterfaceIP)) {
                        AccountManagerMVPActivity.this.showLoading(R.string.login_next, false);
                        ((AccoutManagerPresenter) AccountManagerMVPActivity.this.p).sendToGetConfig(AccountManagerMVPActivity.this.loginInfo);
                        return;
                    }
                    AccountManagerMVPActivity.this.loginFail(R.string.please_relogin);
                }
            }
        });
        this.lv_accouListView.setOnMenuItemClickListener(new SwipeMenuListView.OnMenuItemClickListener() { // from class: com.example.is.activities.setting.AccountManagerMVPActivity.4
            public boolean onMenuItemClick(int i, SwipeMenu swipeMenu, int i2) {
                AccountManagerMVPActivity.this.lv_accouListView.CloseMenu();
                int itemViewType = AccountManagerMVPActivity.this.accountAdapter.getItemViewType(i);
                DBAccount item = AccountManagerMVPActivity.this.accountAdapter.getItem(i);
                if (itemViewType == 2) {
                    ((AccoutManagerPresenter) AccountManagerMVPActivity.this.p).clearDb(item);
                    AccountManagerMVPActivity.this.accountAdapter.refresh();
                    return false;
                }
                return false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IAccoutView
    public void loginFail(int i) {
        String loginInputID;
        hideLoading();
        showToastMsg(i);
        if (IsStringUtil.isEmpty(this.loginInfo.getLoginInputID())) {
            loginInputID = this.loginInfo.getUserId();
        } else {
            loginInputID = this.loginInfo.getLoginInputID();
        }
        String password = this.loginInfo.getPassword();
        String phone = this.loginInfo.getPhone();
        if (!IsStringUtil.isEmpty(loginInputID) && !IsStringUtil.isEmpty(password)) {
            if (loginInputID.contains("F")) {
                if (BaseStringUtil.isNumeric(phone)) {
                    InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, phone, password);
                } else {
                    InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, "", "");
                }
            } else {
                InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, loginInputID, password);
            }
        } else {
            InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, "", "");
        }
        ActivityController.finishAll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IAccoutView
    public void loginFail(String str) {
        String loginInputID;
        hideLoading();
        showToastMsg(str);
        if (IsStringUtil.isEmpty(this.loginInfo.getLoginInputID())) {
            loginInputID = this.loginInfo.getUserId();
        } else {
            loginInputID = this.loginInfo.getLoginInputID();
        }
        String password = this.loginInfo.getPassword();
        String phone = this.loginInfo.getPhone();
        if (!IsStringUtil.isEmpty(loginInputID) && !IsStringUtil.isEmpty(password)) {
            if (loginInputID.contains("F")) {
                if (BaseStringUtil.isNumeric(phone)) {
                    InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, phone, password);
                } else {
                    InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, "", "");
                }
            } else {
                InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, loginInputID, password);
            }
        } else {
            InputUserAndPasswordActvity.startInputUserAndPasswordActivityWithUserInfo(this, false, false, "", "");
        }
        ActivityController.finishAll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IAccoutView
    public void logoutFinish() {
        ((ISApplication) getApplication()).setLoginInfo(new LoginResultInfoBean());
        InputUserAndPasswordActvity.startInputUserAndPasswordActivity(this, false, false);
        ActivityController.finishAll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public AccoutManagerPresenter m159createPersenter() {
        return new AccoutManagerPresenter(this);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, AccountManagerMVPActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IAccoutView
    public void getLoginConfig(Map<String, Object> map) {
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
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.AccountManagerMVPActivity.5
                /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.example.is.activities.setting.AccountManagerMVPActivity] */
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    String str;
                    iSAlertDialog2.dismiss();
                    if (ISConstant.DEBUG_MODE) {
                        String valueOf3 = String.valueOf(SPUtils.get(AccountManagerMVPActivity.this, "customIP", ""));
                        if (!IsStringUtil.isEmpty(valueOf3) && !"http://app.ispt.com.cn:8084/isschool".equals(valueOf3) && valueOf3.endsWith("/isschool")) {
                            str = valueOf3;
                            ?? r1 = AccountManagerMVPActivity.this;
                            ChangePsdActivity.startChangePsdActivity(r1, str, ((AccountManagerMVPActivity) r1).loginInfo.getSchoolId(), AccountManagerMVPActivity.this.loginInfo.getUserId(), AccountManagerMVPActivity.this.loginInfo.getPassword(), false);
                        }
                    }
                    str = "http://app.ispt.com.cn:8084/isschool";
                    ?? r12 = AccountManagerMVPActivity.this;
                    ChangePsdActivity.startChangePsdActivity(r12, str, ((AccountManagerMVPActivity) r12).loginInfo.getSchoolId(), AccountManagerMVPActivity.this.loginInfo.getUserId(), AccountManagerMVPActivity.this.loginInfo.getPassword(), false);
                }
            });
            iSAlertDialog.show();
            return;
        }
        String valueOf3 = String.valueOf(map.get(KEY_FLAG));
        if (IsStringUtil.isEmpty(valueOf3)) {
            loginFail(2131821470);
        } else if ("1".equals(valueOf3)) {
            ((AccoutManagerPresenter) this.p).saveLoginInfo(this.loginInfo, map);
        } else if ("0".equals(valueOf3)) {
            loginFail(String.valueOf(map.get("msg")));
        } else {
            loginFail(2131821624);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IAccoutView
    public void loginSuccess() {
        ActivityController.finishAllWithoutClass(this);
        TabActivity.startTabActivity(this);
        finish();
    }
}