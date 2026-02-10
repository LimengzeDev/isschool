package com.example.is.activities;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import cn.jpush.android.api.JPushInterface;
import com.example.is.BuildConfigConstant;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.pay.PayAllActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.tab.TabBarItemBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.tool.DataHolder;
import com.example.is.utils.tool.OpenAppUtil;
import com.example.is.utils.ui.PopupViewPagerUtil;
import com.example.is.utils.ui.badge.badgeNew.BadgerManger;
import com.hihonor.push.sdk.HonorPushClient;
import com.hyphenate.chat.EMClient;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.base.IBaseModel;
import com.xckj.isptchat.utils.EasePushUtils;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class TabActivity extends BaseActivitySimple implements View.OnClickListener {
    public static ImageView tipsMessage;
    private String AddrStrs;
    private String Latitudes;
    private int btnColor;
    private String chatImg;
    private String chatName;
    private String chatPayMoney;
    private String chatType;
    private TabBarItemBean fifthItem;
    private TabBarItemBean firstItem;
    private TabBarItemBean fourthItem;
    private FragmentManager fragmentManager;
    private String homeUrl;
    public ImageView home_tips;
    public TextView hxBadgeView;
    public boolean is_fanti;
    private LoginResultInfoBean loginInfo;
    private String lontitudes;
    private int naviColor;
    private ProgressDialog progressDialog;
    private String schoolID;
    private String schoolIP;
    private TabBarItemBean secondItem;
    private TabBarItemBean sixItem;
    private int tabBtnUnselectedTextColor;
    private TabBarItemBean thirdItem;
    private UpdateUIBroadcastReceiver updateUIBroadReceiver;
    private String userID;
    private String userType;
    private final String SETTINGS_ACTION = "android.settings.APPLICATION_DETAILS_SETTINGS";
    private final String CHAT_PAY_FROM_LIST = "com.example.is.fragments.FirstFragment";
    private final String CHAT_PAY_FROM_TAB = "com.example.is.activities.TabActivity";
    private final String insertLocation = "insertLocation";
    private boolean contactVisibile = true;
    private int show_position = 0;
    private int last_position = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        super.onCreate(bundle);
        requestWindowFeature(1);
        StatusBarUtil.setTransparentForWindow(this);
        StatusBarUtil.addTranslucentView(this, 0);
        NotificationManagerCompat.from(this).areNotificationsEnabled();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        this.schoolID = loginInfo.getSchoolID();
        this.userID = this.loginInfo.getUserID();
        this.userType = this.loginInfo.getUserType();
        this.schoolIP = this.loginInfo.getSchoolIp();
        this.chatType = this.loginInfo.getChatType();
        this.chatPayMoney = this.loginInfo.getChatPayMoney();
        this.chatName = this.loginInfo.getChatName();
        this.chatImg = this.loginInfo.getChatPhoto();
        String navicolor = this.loginInfo.getNavicolor();
        String btnColor = this.loginInfo.getBtnColor();
        this.homeUrl = this.loginInfo.getHomeUrl();
        this.contactVisibile = this.loginInfo.getContactVisibility();
        if (navicolor != null && navicolor.contains("0x")) {
            this.naviColor = Color.parseColor(navicolor.replace("0x", "#"));
        } else {
            this.naviColor = UIUtils.getColor(this, (int) R.color.zhuangtailan);
        }
        if (btnColor != null && btnColor.contains("0x")) {
            this.btnColor = Color.parseColor(btnColor.replace("0x", "#"));
        } else {
            this.btnColor = UIUtils.getColor(this, (int) R.color.default_btn_bg);
        }
        setContentView(R.layout.tab_layout);
        this.tabBtnUnselectedTextColor = UIUtils.getColor(this, (int) R.color.tab_text_unselect);
        initViews();
        this.fragmentManager = getSupportFragmentManager();
        bindpush();
        setTabSelection(0);
        if (TextUtils.isEmpty(OpenAppUtil.OPEN_APP_LAUNCHER_FLAG)) {
            return;
        }
        String str = OpenAppUtil.OPEN_APP_LAUNCHER_FLAG;
        str.hashCode();
        if (str.equals("webview")) {
            ISFirstWebviewActivity.startActivityWithUrl(this, BaseStringUtil.getUnNullString(OpenAppUtil.OPEN_APP_LAUNCHER_PARAM), "", "");
        }
        OpenAppUtil.OPEN_APP_LAUNCHER_FLAG = "";
        OpenAppUtil.OPEN_APP_LAUNCHER_PARAM = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bindpush() {
        if (JPushInterface.isPushStopped(getApplicationContext())) {
            JPushInterface.resumePush(getApplicationContext());
        }
        Context applicationContext = getApplicationContext();
        JPushInterface.setAlias(applicationContext, 1, this.schoolID + "_" + this.userID);
        if (Build.MANUFACTURER.toUpperCase().contains("OPPO") || Build.MANUFACTURER.toUpperCase().contains("ONEPLUS") || Build.MANUFACTURER.toUpperCase().contains("REALME")) {
            return;
        }
        if ((Build.BRAND.toUpperCase().contains("HONOR") && HonorPushClient.getInstance().checkSupportHonorPush(this)) || Build.MANUFACTURER.toUpperCase().contains("HUAWEI") || Build.MANUFACTURER.toUpperCase().contains("VIVO") || !Build.MANUFACTURER.toUpperCase().contains("XIAOMI")) {
            return;
        }
        Context applicationContext2 = getApplicationContext();
        MiPushClient.setAlias(applicationContext2, this.schoolID + "_" + this.userID, "");
    }

    protected void onDestroy() {
        FragmentTransaction beginTransaction = this.fragmentManager.beginTransaction();
        removeOtherFragment(beginTransaction);
        beginTransaction.commitAllowingStateLoss();
        UpdateUIBroadcastReceiver updateUIBroadcastReceiver = this.updateUIBroadReceiver;
        if (updateUIBroadcastReceiver != null) {
            unregisterReceiver(updateUIBroadcastReceiver);
        }
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x018f, code lost:
        if ("教师".equals(r37.userType) != false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initViews() {
        View view;
        int i;
        ArrayList arrayList;
        View view2;
        View findViewById = findViewById(R.id.first_layout);
        View findViewById2 = findViewById(R.id.second_layout);
        View findViewById3 = findViewById(R.id.third_layout);
        View findViewById4 = findViewById(R.id.fourth_layout);
        View findViewById5 = findViewById(R.id.fifth_layout);
        View findViewById6 = findViewById(R.id.six_layout);
        ImageView imageView = (ImageView) findViewById(R.id.first_msg_tips);
        ImageView imageView2 = (ImageView) findViewById(R.id.second_msg_tips);
        ImageView imageView3 = (ImageView) findViewById(R.id.third_msg_tips);
        ImageView imageView4 = (ImageView) findViewById(R.id.fourth_msg_tips);
        ImageView imageView5 = (ImageView) findViewById(R.id.fifth_msg_tips);
        ImageView imageView6 = (ImageView) findViewById(R.id.six_msg_tips);
        TextView textView = (TextView) findViewById(R.id.first_msg_num_tips);
        TextView textView2 = (TextView) findViewById(R.id.second_msg_num_tips);
        TextView textView3 = (TextView) findViewById(R.id.third_msg_num_tips);
        TextView textView4 = (TextView) findViewById(R.id.fourth_msg_num_tips);
        TextView textView5 = (TextView) findViewById(R.id.fifth_msg_num_tips);
        TextView textView6 = (TextView) findViewById(R.id.six_msg_num_tips);
        IconFontTextView findViewById7 = findViewById(R.id.first_image_text);
        IconFontTextView findViewById8 = findViewById(R.id.second_image_text);
        IconFontTextView findViewById9 = findViewById(R.id.third_image_text);
        IconFontTextView findViewById10 = findViewById(R.id.fourth_image_text);
        IconFontTextView findViewById11 = findViewById(R.id.fifth_image_text);
        IconFontTextView findViewById12 = findViewById(R.id.six_image_text);
        TextView textView7 = (TextView) findViewById(R.id.first_text);
        TextView textView8 = (TextView) findViewById(R.id.second_text);
        TextView textView9 = (TextView) findViewById(R.id.third_text);
        TextView textView10 = (TextView) findViewById(R.id.fourth_text);
        TextView textView11 = (TextView) findViewById(R.id.fifth_text);
        TextView textView12 = (TextView) findViewById(R.id.six_text);
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        findViewById3.setOnClickListener(this);
        findViewById4.setOnClickListener(this);
        findViewById5.setOnClickListener(this);
        findViewById6.setOnClickListener(this);
        ArrayList arrayList2 = new ArrayList();
        if (!IsStringUtil.isEmpty(this.homeUrl) && !"com.example.is.fragments.HomeFragment".equals(BuildConfigConstant.TAB_BAR_ARRAY[0])) {
            arrayList2.add("com.example.is.fragments.HomeFragment");
        }
        Collections.addAll(arrayList2, BuildConfigConstant.TAB_BAR_ARRAY);
        if (IsStringUtil.isEmpty(this.chatType)) {
            view = findViewById4;
        } else {
            view = findViewById4;
            if (!"0".equals(this.chatType)) {
                if (!"2".equals(this.chatType)) {
                    if (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType)) {
                    }
                    if (!this.contactVisibile) {
                        arrayList2.remove("com.example.is.fragments.PhoneContactFragment");
                    }
                    i = 0;
                    while (i < arrayList2.size()) {
                        TabBarItemBean initTabBar = initTabBar((String) arrayList2.get(i));
                        if (initTabBar == null) {
                            arrayList = arrayList2;
                            view2 = findViewById5;
                        } else {
                            if (i != 0) {
                                arrayList = arrayList2;
                                if (i == 1) {
                                    initTabBar.setIconImage(findViewById8);
                                    initTabBar.setLayout(findViewById2);
                                    initTabBar.setNameView(textView8);
                                    initTabBar.setTipsView(imageView2);
                                    initTabBar.setTipsNumView(textView2);
                                    this.secondItem = initTabBar;
                                } else if (i == 2) {
                                    initTabBar.setIconImage(findViewById9);
                                    initTabBar.setLayout(findViewById3);
                                    initTabBar.setNameView(textView9);
                                    initTabBar.setTipsView(imageView3);
                                    initTabBar.setTipsNumView(textView3);
                                    this.thirdItem = initTabBar;
                                } else if (i == 3) {
                                    initTabBar.setIconImage(findViewById10);
                                    initTabBar.setLayout(view);
                                    initTabBar.setNameView(textView10);
                                    initTabBar.setTipsView(imageView4);
                                    initTabBar.setTipsNumView(textView4);
                                    this.fourthItem = initTabBar;
                                } else if (i == 4) {
                                    initTabBar.setIconImage(findViewById11);
                                    initTabBar.setLayout(findViewById5);
                                    initTabBar.setNameView(textView11);
                                    initTabBar.setTipsView(imageView5);
                                    initTabBar.setTipsNumView(textView5);
                                    this.fifthItem = initTabBar;
                                } else if (i != 5) {
                                    return;
                                } else {
                                    initTabBar.setIconImage(findViewById12);
                                    initTabBar.setLayout(findViewById6);
                                    initTabBar.setNameView(textView12);
                                    initTabBar.setTipsView(imageView6);
                                    initTabBar.setTipsNumView(textView6);
                                    this.sixItem = initTabBar;
                                }
                            } else {
                                arrayList = arrayList2;
                                initTabBar.setIconImage(findViewById7);
                                initTabBar.setLayout(findViewById);
                                initTabBar.setNameView(textView7);
                                initTabBar.setTipsView(imageView);
                                initTabBar.setTipsNumView(textView);
                                this.firstItem = initTabBar;
                            }
                            view2 = findViewById5;
                            initTabBar.getLayout().setVisibility(0);
                            initTabBar.getNameView().setText(initTabBar.getTabBarNmae());
                            initTabBar.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
                            initTabBar.getIconImage().setText(initTabBar.getUnSelectStringId());
                            if ("com.example.is.fragments.FirstFragment".equals(initTabBar.getFragmentName())) {
                                this.home_tips = initTabBar.getTipsView();
                            } else if ("com.example.is.fragments.ChatFragment".equals(initTabBar.getFragmentName())) {
                                this.hxBadgeView = initTabBar.getTipsNumView();
                            }
                        }
                        i++;
                        arrayList2 = arrayList;
                        findViewById5 = view2;
                    }
                }
            }
        }
        arrayList2.remove("com.example.is.fragments.ChatFragment");
        if (!this.contactVisibile) {
        }
        i = 0;
        while (i < arrayList2.size()) {
        }
    }

    private TabBarItemBean initTabBar(String str) {
        TabBarItemBean tabBarItemBean = new TabBarItemBean();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -821348286:
                if (str.equals("com.example.is.fragments.FirstFragment")) {
                    c = 0;
                    break;
                }
                break;
            case -370495251:
                if (str.equals("com.example.is.fragments.HomeFragment")) {
                    c = 1;
                    break;
                }
                break;
            case -306002330:
                if (str.equals("com.example.is.fragments.ChatFragment")) {
                    c = 2;
                    break;
                }
                break;
            case 305204474:
                if (str.equals("com.example.is.fragments.TutoringFragment")) {
                    c = 3;
                    break;
                }
                break;
            case 1575568377:
                if (str.equals("com.example.is.fragments.ThirdFragment")) {
                    c = 4;
                    break;
                }
                break;
            case 1640874464:
                if (str.equals("com.example.is.fragments.PhoneContactFragment")) {
                    c = 5;
                    break;
                }
                break;
            case 2059209640:
                if (str.equals("com.example.is.fragments.FourthFragment")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                tabBarItemBean.setSelectStringId(2131821172);
                tabBarItemBean.setUnSelectStringId(2131821173);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_first_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 1:
                tabBarItemBean.setSelectStringId(2131821186);
                tabBarItemBean.setUnSelectStringId(2131821187);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_home_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 2:
                tabBarItemBean.setSelectStringId(2131821166);
                tabBarItemBean.setUnSelectStringId(2131821167);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_chat_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 3:
                tabBarItemBean.setSelectStringId(2131821184);
                tabBarItemBean.setUnSelectStringId(2131821185);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_tutoring_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 4:
                tabBarItemBean.setSelectStringId(2131821170);
                tabBarItemBean.setUnSelectStringId(2131821171);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_third_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 5:
                tabBarItemBean.setSelectStringId(2131821168);
                tabBarItemBean.setUnSelectStringId(2131821169);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_contact_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            case 6:
                tabBarItemBean.setSelectStringId(2131821174);
                tabBarItemBean.setUnSelectStringId(2131821175);
                tabBarItemBean.setTabBarNmae(getString(R.string.tabBar_name_fourth_fragment));
                tabBarItemBean.setFragmentName(str);
                break;
            default:
                return null;
        }
        return tabBarItemBean;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class UpdateUIBroadcastReceiver extends BroadcastReceiver {
        private UpdateUIBroadcastReceiver() {
        }

        /* synthetic */ UpdateUIBroadcastReceiver(TabActivity tabActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("action.update.unread".equals(intent.getAction())) {
                TabActivity.this.setHuanxinBadge();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setHuanxinBadge() {
        int unreadMessageCount = EMClient.getInstance().chatManager().getUnreadMessageCount();
        TextView textView = this.hxBadgeView;
        if (textView != null) {
            if (unreadMessageCount > 0) {
                this.hxBadgeView.setText(unreadMessageCount > 99 ? "99+" : String.valueOf(unreadMessageCount));
                this.hxBadgeView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        BadgerManger.addBadgerNum(this, unreadMessageCount);
    }

    protected void onResume() {
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = resources.getConfiguration();
            configuration.fontScale = 1.0f;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        changeTabColor();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action.update.unread");
        if (this.updateUIBroadReceiver == null) {
            UpdateUIBroadcastReceiver updateUIBroadcastReceiver = new UpdateUIBroadcastReceiver(this, null);
            this.updateUIBroadReceiver = updateUIBroadcastReceiver;
            registerReceiver(updateUIBroadcastReceiver, intentFilter);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.TabActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TabActivity.this.setHuanxinBadge();
            }
        }, 1500L);
        if (ChatShareUtil.NEED_SEND_TO_CHAT) {
            ChatShareUtil.NEED_SEND_TO_CHAT = false;
            ChatShareUtil.MSG_TYPE_NEED_SEND = "";
            ChatShareUtil.MSG_DATA_NEED_SEND = "";
        }
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void changeTabColor() {
        String navicolor = this.loginInfo.getNavicolor();
        String btnColor = this.loginInfo.getBtnColor();
        if (navicolor != null && navicolor.contains("0x")) {
            this.naviColor = Color.parseColor(navicolor.replace("0x", "#"));
        } else {
            this.naviColor = UIUtils.getColor(this, (int) R.color.zhuangtailan);
        }
        if (btnColor != null && btnColor.contains("0x")) {
            this.btnColor = Color.parseColor(btnColor.replace("0x", "#"));
        } else {
            this.btnColor = UIUtils.getColor(this, (int) R.color.default_btn_bg);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.last_position = this.show_position;
        switch (view.getId()) {
            case R.id.fifth_layout /* 2131362159 */:
                if (this.show_position != 4) {
                    this.show_position = 4;
                    setTabSelection(4);
                    return;
                }
                return;
            case R.id.first_layout /* 2131362176 */:
                if (this.show_position != 0) {
                    this.show_position = 0;
                    setTabSelection(0);
                    return;
                }
                return;
            case R.id.fourth_layout /* 2131362197 */:
                if (this.show_position != 3) {
                    this.show_position = 3;
                    setTabSelection(3);
                    return;
                }
                return;
            case R.id.second_layout /* 2131362713 */:
                if (this.show_position != 1) {
                    this.show_position = 1;
                    setTabSelection(1);
                    return;
                }
                return;
            case R.id.six_layout /* 2131362742 */:
                if (this.show_position != 5) {
                    this.show_position = 5;
                    setTabSelection(5);
                    return;
                }
                return;
            case R.id.third_layout /* 2131362892 */:
                if (this.show_position != 2) {
                    this.show_position = 2;
                    setTabSelection(2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void setTabSelection(int i) {
        TabBarItemBean tabBarItemBean;
        if (i == 0) {
            tabBarItemBean = this.firstItem;
        } else if (i == 1) {
            tabBarItemBean = this.secondItem;
        } else if (i == 2) {
            tabBarItemBean = this.thirdItem;
        } else if (i == 3) {
            tabBarItemBean = this.fourthItem;
        } else if (i == 4) {
            tabBarItemBean = this.fifthItem;
        } else {
            tabBarItemBean = i != 5 ? null : this.sixItem;
        }
        if (tabBarItemBean != null && "com.example.is.fragments.ChatFragment".equals(tabBarItemBean.getFragmentName())) {
            String chatType = this.loginInfo.getChatType();
            this.chatType = chatType;
            if ("1".equals(chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && "教师".equals(this.userType))) {
                gotoChatActivity(tabBarItemBean);
                return;
            } else if ("2".equals(this.chatType)) {
                this.show_position = this.last_position;
                showPayChatWindow();
                return;
            } else {
                this.show_position = this.last_position;
                showToastMsg("未知的类型");
                return;
            }
        }
        setFragment(tabBarItemBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setFragment(TabBarItemBean tabBarItemBean) {
        if (tabBarItemBean == null || isFinishing()) {
            return;
        }
        FragmentTransaction beginTransaction = this.fragmentManager.beginTransaction();
        ((Boolean) SPUtils.get(this, "loginFlag", false)).booleanValue();
        clearSelection();
        hideFragments(beginTransaction);
        tabBarItemBean.getIconImage().setTextColor(this.btnColor);
        tabBarItemBean.getIconImage().setText(tabBarItemBean.getSelectStringId());
        tabBarItemBean.getNameView().setTextColor(this.btnColor);
        tipsMessage = tabBarItemBean.getTipsView();
        try {
            if (tabBarItemBean.getFragment() == null) {
                tabBarItemBean.setFragment((Fragment) Class.forName(tabBarItemBean.getFragmentName()).newInstance());
                beginTransaction.add(2131362015, tabBarItemBean.getFragment());
                if ("com.example.is.fragments.PhoneContactFragment".equals(tabBarItemBean.getFragmentName())) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("needTitle", true);
                    bundle.putBoolean("needBack", false);
                    tabBarItemBean.getFragment().setArguments(bundle);
                }
            } else {
                beginTransaction.show(tabBarItemBean.getFragment());
            }
            if (isFinishing()) {
                return;
            }
            beginTransaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void clearSelection() {
        TabBarItemBean tabBarItemBean = this.firstItem;
        if (tabBarItemBean != null) {
            tabBarItemBean.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.firstItem.getIconImage().setText(this.firstItem.getUnSelectStringId());
            this.firstItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
        TabBarItemBean tabBarItemBean2 = this.secondItem;
        if (tabBarItemBean2 != null) {
            tabBarItemBean2.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.secondItem.getIconImage().setText(this.secondItem.getUnSelectStringId());
            this.secondItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
        TabBarItemBean tabBarItemBean3 = this.thirdItem;
        if (tabBarItemBean3 != null) {
            tabBarItemBean3.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.thirdItem.getIconImage().setText(this.thirdItem.getUnSelectStringId());
            this.thirdItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
        TabBarItemBean tabBarItemBean4 = this.fourthItem;
        if (tabBarItemBean4 != null) {
            tabBarItemBean4.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.fourthItem.getIconImage().setText(this.fourthItem.getUnSelectStringId());
            this.fourthItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
        TabBarItemBean tabBarItemBean5 = this.fifthItem;
        if (tabBarItemBean5 != null) {
            tabBarItemBean5.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.fifthItem.getIconImage().setText(this.fifthItem.getUnSelectStringId());
            this.fifthItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
        TabBarItemBean tabBarItemBean6 = this.sixItem;
        if (tabBarItemBean6 != null) {
            tabBarItemBean6.getIconImage().setTextColor(UIUtils.getColor(this, (int) R.color.tab_bar_gray));
            this.sixItem.getIconImage().setText(this.sixItem.getUnSelectStringId());
            this.sixItem.getNameView().setTextColor(this.tabBtnUnselectedTextColor);
        }
    }

    private void hideFragments(FragmentTransaction fragmentTransaction) {
        TabBarItemBean tabBarItemBean = this.firstItem;
        if (tabBarItemBean != null && tabBarItemBean.getFragment() != null) {
            fragmentTransaction.hide(this.firstItem.getFragment());
        }
        TabBarItemBean tabBarItemBean2 = this.secondItem;
        if (tabBarItemBean2 != null && tabBarItemBean2.getFragment() != null) {
            fragmentTransaction.hide(this.secondItem.getFragment());
        }
        TabBarItemBean tabBarItemBean3 = this.thirdItem;
        if (tabBarItemBean3 != null && tabBarItemBean3.getFragment() != null) {
            fragmentTransaction.hide(this.thirdItem.getFragment());
        }
        TabBarItemBean tabBarItemBean4 = this.fourthItem;
        if (tabBarItemBean4 != null && tabBarItemBean4.getFragment() != null) {
            fragmentTransaction.hide(this.fourthItem.getFragment());
        }
        TabBarItemBean tabBarItemBean5 = this.fifthItem;
        if (tabBarItemBean5 != null && tabBarItemBean5.getFragment() != null) {
            fragmentTransaction.hide(this.fifthItem.getFragment());
        }
        TabBarItemBean tabBarItemBean6 = this.sixItem;
        if (tabBarItemBean6 == null || tabBarItemBean6.getFragment() == null) {
            return;
        }
        fragmentTransaction.hide(this.sixItem.getFragment());
    }

    private void removeOtherFragment(FragmentTransaction fragmentTransaction) {
        TabBarItemBean tabBarItemBean = this.firstItem;
        if (tabBarItemBean != null && tabBarItemBean.getFragment() != null) {
            fragmentTransaction.hide(this.firstItem.getFragment());
        }
        TabBarItemBean tabBarItemBean2 = this.secondItem;
        if (tabBarItemBean2 != null && tabBarItemBean2.getFragment() != null) {
            fragmentTransaction.remove(this.secondItem.getFragment());
            this.secondItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean3 = this.thirdItem;
        if (tabBarItemBean3 != null && tabBarItemBean3.getFragment() != null) {
            fragmentTransaction.remove(this.thirdItem.getFragment());
            this.thirdItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean4 = this.fourthItem;
        if (tabBarItemBean4 != null && tabBarItemBean4.getFragment() != null) {
            fragmentTransaction.remove(this.fourthItem.getFragment());
            this.fourthItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean5 = this.fifthItem;
        if (tabBarItemBean5 != null && tabBarItemBean5.getFragment() != null) {
            fragmentTransaction.remove(this.fifthItem.getFragment());
            this.fifthItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean6 = this.sixItem;
        if (tabBarItemBean6 == null || tabBarItemBean6.getFragment() == null) {
            return;
        }
        fragmentTransaction.remove(this.sixItem.getFragment());
        this.sixItem.setFragment(null);
    }

    private void removeAllFragment(FragmentTransaction fragmentTransaction) {
        TabBarItemBean tabBarItemBean = this.firstItem;
        if (tabBarItemBean != null && tabBarItemBean.getFragment() != null) {
            fragmentTransaction.remove(this.firstItem.getFragment());
            this.firstItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean2 = this.secondItem;
        if (tabBarItemBean2 != null && tabBarItemBean2.getFragment() != null) {
            fragmentTransaction.remove(this.secondItem.getFragment());
            this.secondItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean3 = this.thirdItem;
        if (tabBarItemBean3 != null && tabBarItemBean3.getFragment() != null) {
            fragmentTransaction.remove(this.thirdItem.getFragment());
            this.thirdItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean4 = this.fourthItem;
        if (tabBarItemBean4 != null && tabBarItemBean4.getFragment() != null) {
            fragmentTransaction.remove(this.fourthItem.getFragment());
            this.fourthItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean5 = this.fifthItem;
        if (tabBarItemBean5 != null && tabBarItemBean5.getFragment() != null) {
            fragmentTransaction.remove(this.fifthItem.getFragment());
            this.fifthItem.setFragment(null);
        }
        TabBarItemBean tabBarItemBean6 = this.sixItem;
        if (tabBarItemBean6 == null || tabBarItemBean6.getFragment() == null) {
            return;
        }
        fragmentTransaction.remove(this.sixItem.getFragment());
        this.sixItem.setFragment(null);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 58285 && intent != null && i2 == -1) {
            String stringExtra = intent.getStringExtra("payfor");
            stringExtra.hashCode();
            if (stringExtra.equals(ISPayConstant.PAY_FOR_CHAT)) {
                this.chatType = PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START;
                this.loginInfo.setChatType(PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START);
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            try {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.setFlags(268435456);
                intent.addCategory("android.intent.category.HOME");
                if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                    startActivity(intent);
                    return true;
                }
                ToastUtil.showToast(this, 2131820715);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return super.onKeyDown(i, keyEvent);
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        super.onBackPressed();
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.HOME");
            if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                startActivity(intent);
            } else {
                ToastUtil.showToast(this, 2131820715);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showPayChatWindow() {
        PopupViewPagerUtil.getInstance().showPop(this, this.loginInfo.getChatAd());
        PopupViewPagerUtil.getInstance().setBtnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.TabActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabActivity.this.m32lambda$showPayChatWindow$0$comexampleisactivitiesTabActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showPayChatWindow$0$com-example-is-activities-TabActivity  reason: not valid java name */
    public /* synthetic */ void m32lambda$showPayChatWindow$0$comexampleisactivitiesTabActivity(View view) {
        String chatPayName = DataHolder.getInstance().getPayChatJsonBean().getChatPayName();
        String chatPayValidity = DataHolder.getInstance().getPayChatJsonBean().getChatPayValidity();
        String chatPayMoney = DataHolder.getInstance().getPayChatJsonBean().getChatPayMoney();
        try {
            if (IsStringUtil.isEmpty(chatPayName)) {
                chatPayName = "IS平台专线服务";
            }
            PayAllActivity.startPayActivity((Activity) this, URLDecoder.decode(chatPayName, "UTF-8"), chatPayMoney, "", "", chatPayValidity, ISPayConstant.PAY_FOR_CHAT, "");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gotoChatActivity(TabBarItemBean tabBarItemBean) {
        if (Build.VERSION.SDK_INT >= 30) {
            initChat(tabBarItemBean);
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821566), new AnonymousClass1(tabBarItemBean), (ISAlertDialog.OnClickListener) null);
        } else {
            initChat(tabBarItemBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.TabActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ TabBarItemBean val$tabBarItem;

        AnonymousClass1(TabBarItemBean tabBarItemBean) {
            this.val$tabBarItem = tabBarItemBean;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request permission = AndPermission.with(TabActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            final TabBarItemBean tabBarItemBean = this.val$tabBarItem;
            permission.onGranted(new Action() { // from class: com.example.is.activities.TabActivity$1$$ExternalSyntheticLambda1
                public final void onAction(List list) {
                    TabActivity.AnonymousClass1.this.m33lambda$OnClick$0$comexampleisactivitiesTabActivity$1(tabBarItemBean, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.TabActivity$1$$ExternalSyntheticLambda0
                public final void onAction(List list) {
                    TabActivity.AnonymousClass1.this.m34lambda$OnClick$1$comexampleisactivitiesTabActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-TabActivity$1  reason: not valid java name */
        public /* synthetic */ void m33lambda$OnClick$0$comexampleisactivitiesTabActivity$1(TabBarItemBean tabBarItemBean, List list) {
            TabActivity.this.initChat(tabBarItemBean);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.example.is.activities.TabActivity] */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-TabActivity$1  reason: not valid java name */
        public /* synthetic */ void m34lambda$OnClick$1$comexampleisactivitiesTabActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(TabActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(TabActivity.this);
                ?? r1 = TabActivity.this;
                ISAlertDialog.createDialog((Context) r1, 2131820695, r1.getString(2131821566), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.TabActivity.1.1
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        permissionSetting.execute();
                        iSAlertDialog.dismiss();
                    }
                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.TabActivity.1.2
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        permissionSetting.cancel();
                        iSAlertDialog.dismiss();
                    }
                }).show();
            } else {
                TabActivity.this.showToastMsg(2131821566);
            }
            TabActivity tabActivity = TabActivity.this;
            tabActivity.show_position = tabActivity.last_position;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initChat(final TabBarItemBean tabBarItemBean) {
        if (EMClient.getInstance().isConnected()) {
            if (!(this.schoolID + "_" + this.userID).toUpperCase().equals(EMClient.getInstance().getCurrentUser().toUpperCase())) {
                EMClient.getInstance().logout(true);
                showToastMsg(R.string.chat_current_user_error);
                return;
            }
        }
        if (EMClient.getInstance().isConnected()) {
            setFragment(tabBarItemBean);
            return;
        }
        showLoading(R.string.chat_init_loading, true);
        final HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.chatName);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(this, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.activities.TabActivity.2
            public void onProgress() {
            }

            public void onSuccess() {
                TabActivity.this.hideLoading();
                TabActivity.this.loginInfo.setChatUserId(String.valueOf(hashMap.get("huanxinID")));
                TabActivity.this.loginInfo.setChatPassword(String.valueOf(hashMap.get("password")));
                TabActivity.this.loginInfo.setChatName(TabActivity.this.chatName);
                TabActivity.this.setFragment(tabBarItemBean);
                EasePushUtils.getToken(TabActivity.this);
            }

            public void onFail() {
                TabActivity.this.showToastMsg(2131821470);
                TabActivity.this.hideLoading();
                TabActivity tabActivity = TabActivity.this;
                tabActivity.show_position = tabActivity.last_position;
            }
        });
    }

    public static void startTabActivity(Context context) {
        context.startActivity(new Intent(context, TabActivity.class));
    }
}