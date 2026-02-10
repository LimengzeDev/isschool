package com.example.is.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import cn.jiguang.internal.JConstants;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.activities.login.InputUserAndPasswordActvity;
import com.example.is.activities.monitor.MultiChildMonitorListLibActivity;
import com.example.is.activities.monitor.NewMonitorListLibActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.myis.ISNormalWebviewActivity;
import com.example.is.activities.myis.PhonePersonMVPActivity;
import com.example.is.activities.pay.PayAllActivity;
import com.example.is.activities.quan.QuanActivity;
import com.example.is.activities.setting.SettingActivity;
import com.example.is.activities.tool.BindWXWebviewActivity;
import com.example.is.activities.tool.fence.HomeSchoolRouteListActivity;
import com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity;
import com.example.is.adapter.ChangeSchoolAdapter;
import com.example.is.adapter.DesktopFirstAdapter;
import com.example.is.adapter.DesktopSecondAdapter;
import com.example.is.adapter.DesktopThirdAdapter;
import com.example.is.bean.jsonbean.ChangeSchoolJsonBean;
import com.example.is.bean.jsonbean.DesktopFirstJsonBean;
import com.example.is.bean.jsonbean.DesktopSecondJsonBean;
import com.example.is.bean.jsonbean.DesktopThirdJsonBean;
import com.example.is.bean.jsonbean.GetWxDataJsonBean;
import com.example.is.bean.jsonbean.HomePageJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.fragments.FirstFragment;
import com.example.is.presenter.FirstFragmentPresenter;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.FindPackage;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity;
import com.example.is.utils.tool.DataHolder;
import com.example.is.utils.tool.UserInfoUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.example.is.utils.ui.PopupViewPagerUtil;
import com.example.is.utils.ui.PopupWebviewUtil;
import com.example.is.view.IFirstFragmentView;
import com.google.gson.Gson;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshScrollView;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.NoScrollGridView;
import com.xckj.base.Utils.ui.customView.NoScrollListViewUtil;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseMVPFragment;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.RequestConfig;
import com.xckj.isptchat.utils.EaseCommonUtils;
import com.xckj.isptchat.utils.EasePushUtils;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class FirstFragment extends BaseMVPFragment<IFirstFragmentView, FirstFragmentPresenter> implements PullToRefreshBase.OnRefreshListener<ScrollView>, IFirstFragmentView {
    private static final String CLEAN_POSTITION = "position";
    private static final String GET_WX_FLAG_FAIL = "0";
    private static final String GET_WX_FLAG_SUCC = "1";
    private static final String TAG = "FirstFragment";
    private CleanTipsReceiver CleanReceiver;
    private UpdateUIBroadcastReceiver HxReceiver;
    private ISApplication app;
    private ArrayList<ChangeSchoolJsonBean> changeSchoolList;
    private RelativeLayout changeSchoolView;
    private String chatImg;
    private String chatPayMoney;
    private String chatType;
    private RelativeLayout contactFeedbackView;
    private DesktopFirstAdapter firstAdapter;
    private String getListInfoUrl;
    private String getWxDataUrl;
    private String initChatGroupUrl;
    private String initChatUserUrl;
    private RelativeLayout layout;
    private LoginResultInfoBean loginInfo;
    private NoScrollGridView mFirstGridView;
    private NoScrollListViewUtil mListView;
    private NoScrollGridView mSecondGridView;
    private IsEMMessageListener messageListener;
    private String navicolor;
    private PopupWindow pop;
    private String posName;
    private String schoolID;
    private String schoolIP;
    private String schoolName;
    private PullToRefreshScrollView scrollView;
    private DesktopSecondAdapter secondAdapter;
    private DesktopThirdAdapter thirdAdapter;
    private ISAvatarImageView userHeadView;
    private String userID;
    private String userImg;
    private TextView userJobView;
    private String userName;
    private TextView userNameView;
    private TextView userSchoolView;
    private String userType;
    private IconFontTextView wxIcon;
    private String wxImage;
    private RelativeLayout wxLayout;
    private TextView wxStateView;
    private String wxflag;
    private ArrayList<DesktopFirstJsonBean> firstList = new ArrayList<>();
    private ArrayList<DesktopSecondJsonBean> secondList = new ArrayList<>();
    private ArrayList<DesktopThirdJsonBean> downList = new ArrayList<>();
    private boolean isRefreshing = false;
    protected boolean isConflict = false;
    private boolean isShowingVPNAlert = false;
    private boolean adertBeenShown = false;
    private ChangeSchoolJsonBean selectBean = null;
    private AdapterView.OnItemClickListener firstItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.FirstFragment.6
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (FastDoubleClickUtil.fastDoubleClick()) {
                return;
            }
            FirstFragment firstFragment = FirstFragment.this;
            firstFragment.gotoMyIs(((DesktopFirstJsonBean) firstFragment.firstList.get(i)).getViewname(), ((DesktopFirstJsonBean) FirstFragment.this.firstList.get(i)).getParam());
        }
    };
    private AdapterView.OnItemClickListener secondItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.FirstFragment.7
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (FastDoubleClickUtil.fastDoubleClick()) {
                return;
            }
            FirstFragment firstFragment = FirstFragment.this;
            firstFragment.gotoMyIs(((DesktopSecondJsonBean) firstFragment.secondList.get(i)).getViewname(), ((DesktopSecondJsonBean) FirstFragment.this.secondList.get(i)).getParam());
        }
    };
    private AdapterView.OnItemClickListener downItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.FirstFragment.8
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (FastDoubleClickUtil.fastDoubleClick()) {
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("sl_id", FirstFragment.this.schoolID);
            hashMap.put("userID", FirstFragment.this.userID);
            hashMap.put("iconName", ((DesktopThirdJsonBean) FirstFragment.this.downList.get(i)).getTitle());
            FirstFragment firstFragment = FirstFragment.this;
            firstFragment.cancelTips(FirstFragment.this.schoolIP + FirstFragment.this.getString(R.string.shouye_method_clean_tips), hashMap, i);
        }
    };
    private int trySetHxContent = 0;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.desktop_fragment, viewGroup, false);
        findViews(inflate);
        ISApplication iSApplication = (ISApplication) getActivity().getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.loginInfo = loginInfo;
        this.schoolID = loginInfo.getSchoolID();
        this.schoolName = this.loginInfo.getSchoolName();
        this.userID = this.loginInfo.getUserID();
        this.userName = this.loginInfo.getUserName();
        this.posName = this.loginInfo.getPosname();
        this.userImg = this.loginInfo.getUserImage();
        this.navicolor = this.loginInfo.getNavicolor();
        this.userType = this.loginInfo.getUserType();
        this.chatType = this.loginInfo.getChatType();
        this.chatPayMoney = this.loginInfo.getChatPayMoney();
        this.chatImg = this.loginInfo.getChatPhoto();
        this.schoolIP = this.loginInfo.getSchoolIp();
        this.changeSchoolList = this.loginInfo.getChangeSchoolList();
        initViews();
        setListener();
        setReceiver();
        this.getListInfoUrl = this.schoolIP + getString(R.string.shouye_method_get_info) + "?userID=" + this.userID;
        this.getListInfoUrl = WebUrlParamUtil.generateUrlWithUrl(getActivity(), this.getListInfoUrl);
        StringBuilder sb = new StringBuilder();
        sb.append(this.schoolIP);
        sb.append(getString(R.string.shouye_method_get_wx));
        this.getWxDataUrl = sb.toString();
        this.initChatGroupUrl = this.schoolIP + getString(R.string.method_init_group);
        this.initChatUserUrl = this.schoolIP + getString(R.string.method_init_user);
        showLoading(R.string.load_please_wait, false);
        int intValue = IsStringUtil.isEmpty(this.loginInfo.getChatAdStatus()) ? 0 : Integer.valueOf(this.loginInfo.getChatAdStatus()).intValue();
        long longValue = ((Long) SPUtils.get(getActivity(), "autoChatAdvertTime", 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (intValue > 0 && "2".equals(this.chatType) && (longValue <= 0 || currentTimeMillis - longValue > intValue * 86400000)) {
            showPayChatWindow();
            SPUtils.put(getActivity(), "autoChatAdvertTime", Long.valueOf(currentTimeMillis));
        }
        return inflate;
    }

    public void onResume() {
        if (!isHidden()) {
            getData(this.getListInfoUrl);
            home_ktvip();
        }
        super.onResume();
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            getData(this.getListInfoUrl);
            home_ktvip();
            this.scrollView.setFocusableInTouchMode(true);
        } else {
            PopupWebviewUtil.getInstance().hidePop();
        }
        super.onHiddenChanged(z);
    }

    public void onDestroyView() {
        if (this.CleanReceiver != null && getActivity() != null) {
            getActivity().unregisterReceiver(this.CleanReceiver);
        }
        if (this.messageListener != null) {
            EMClient.getInstance().chatManager().removeMessageListener(this.messageListener);
        }
        super.onDestroyView();
    }

    private void findViews(View view) {
        this.layout = (RelativeLayout) view.findViewById(R.id.layout_title);
        this.scrollView = view.findViewById(R.id.scroll_desktop);
        this.wxStateView = (TextView) view.findViewById(R.id.wx_state_text);
        this.wxIcon = view.findViewById(R.id.wx_icon_image);
        this.wxLayout = (RelativeLayout) view.findViewById(R.id.wechat_attch_info);
        this.userHeadView = (ISAvatarImageView) view.findViewById(R.id.user_head);
        this.userNameView = (TextView) view.findViewById(R.id.user_name);
        this.userJobView = (TextView) view.findViewById(R.id.user_job);
        this.userSchoolView = (TextView) view.findViewById(R.id.user_school);
        this.changeSchoolView = (RelativeLayout) view.findViewById(R.id.rl_change_user_status);
        this.contactFeedbackView = (RelativeLayout) view.findViewById(R.id.rl_contact_feedback);
        this.mFirstGridView = view.findViewById(R.id.first_grid);
        this.mSecondGridView = view.findViewById(R.id.second_grid);
        this.mListView = view.findViewById(R.id.thirdly_list);
    }

    private void initViews() {
        if (getActivity() != null) {
            StatusBarUtil.initSystemBar(getActivity(), this.layout);
            this.userNameView.setText(this.userName);
            StringBuilder sb = new StringBuilder();
            if (!IsStringUtil.isEmpty(this.posName)) {
                sb.append(this.posName);
            } else {
                sb.append(this.userType);
            }
            this.userJobView.setText(sb);
            if (!IsStringUtil.isEmpty(this.schoolName)) {
                this.userSchoolView.setText(this.schoolName);
            }
            ArrayList<ChangeSchoolJsonBean> arrayList = this.changeSchoolList;
            if (arrayList != null && arrayList.size() >= 1) {
                this.changeSchoolView.setVisibility(0);
            } else {
                this.changeSchoolView.setVisibility(8);
            }
            this.changeSchoolView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FirstFragment.this.showChangeSchoolWindow();
                }
            });
            this.contactFeedbackView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent(FirstFragment.this.getActivity(), ISNormalWebviewActivity.class);
                    intent.putExtra("url", WebUrlParamUtil.generateUrlWithViewname(FirstFragment.this.getActivity(), FirstFragment.this.loginInfo.getSchoolIp(), "feedback.view"));
                    FirstFragment.this.startActivity(intent);
                }
            });
            ImageViewSetUtil.setISUserAvaterWithoutLogo(getActivity(), this.userHeadView, new UserHeadBean(this.userID, this.userName, this.userImg, this.userType, IsStringUtil.getBadgeColorByUserType(getActivity(), this.userType)));
            this.userJobView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FirstFragment.this.m292lambda$initViews$0$comexampleisfragmentsFirstFragment(view);
                }
            });
            this.userSchoolView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FirstFragment.this.m293lambda$initViews$1$comexampleisfragmentsFirstFragment(view);
                }
            });
            this.userNameView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FirstFragment.this.m294lambda$initViews$2$comexampleisfragmentsFirstFragment(view);
                }
            });
            DesktopFirstAdapter desktopFirstAdapter = new DesktopFirstAdapter(this.firstList, getActivity());
            this.firstAdapter = desktopFirstAdapter;
            this.mFirstGridView.setAdapter(desktopFirstAdapter);
            DesktopSecondAdapter desktopSecondAdapter = new DesktopSecondAdapter(this.secondList, getActivity());
            this.secondAdapter = desktopSecondAdapter;
            this.mSecondGridView.setAdapter(desktopSecondAdapter);
            DesktopThirdAdapter desktopThirdAdapter = new DesktopThirdAdapter(this.downList, getActivity());
            this.thirdAdapter = desktopThirdAdapter;
            this.mListView.setAdapter(desktopThirdAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m292lambda$initViews$0$comexampleisfragmentsFirstFragment(View view) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(getActivity(), 2131886361);
        iSAlertDialog.setTitle(this.userJobView.getText());
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m293lambda$initViews$1$comexampleisfragmentsFirstFragment(View view) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(getActivity(), 2131886361);
        iSAlertDialog.setTitle(this.userSchoolView.getText());
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$2$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m294lambda$initViews$2$comexampleisfragmentsFirstFragment(View view) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(getActivity(), 2131886361);
        iSAlertDialog.setTitle(this.userNameView.getText());
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    private void setListener() {
        this.mFirstGridView.setOnItemClickListener(this.firstItemClickListener);
        this.mSecondGridView.setOnItemClickListener(this.secondItemClickListener);
        this.mListView.setOnItemClickListener(this.downItemClickListener);
        this.scrollView.setOnRefreshListener(this);
    }

    private void setReceiver() {
        if (EMClient.getInstance().isConnected()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("action.update.unread");
            if (this.HxReceiver == null) {
                this.HxReceiver = new UpdateUIBroadcastReceiver();
                getActivity().registerReceiver(this.HxReceiver, intentFilter);
            }
        }
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(ISBroadcastConstant.CLEAN_TIPS);
        if (this.CleanReceiver != null || getActivity() == null) {
            return;
        }
        this.CleanReceiver = new CleanTipsReceiver();
        getActivity().registerReceiver(this.CleanReceiver, intentFilter2);
    }

    public void onRefresh(PullToRefreshBase<ScrollView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        getData(this.getListInfoUrl);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 10598) {
                try {
                    String string = new JSONObject(intent.getStringExtra("scan_extra")).getString("url");
                    if (!IsStringUtil.isEmpty(string)) {
                        ISFirstWebviewActivity.startActivityWithUrl(getActivity(), string, "", "");
                    } else {
                        showToastMsg(R.string.qrcode_no_url);
                    }
                } catch (Exception e) {
                    showToastMsg(R.string.qrcode_no_url);
                    e.printStackTrace();
                }
            } else if (i == 58285) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(getActivity(), 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(getString(R.string.chat_pay_success_and_exit));
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda5
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        FirstFragment.lambda$onActivityResult$3(iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setCloseViewVisible(false);
                iSAlertDialog.show();
                this.chatType = PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START;
                this.loginInfo.setChatType(PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START);
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onActivityResult$3(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        System.exit(0);
    }

    public void setUpView(ArrayList<DesktopFirstJsonBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0 || arrayList.size() > 10) {
            this.mFirstGridView.setVisibility(8);
            return;
        }
        this.mFirstGridView.setVisibility(0);
        this.firstList.clear();
        this.firstList.addAll(arrayList);
        this.firstAdapter.notifyDataSetChanged();
    }

    public void setSecondView(ArrayList<DesktopSecondJsonBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0 || arrayList.size() > 4) {
            this.mSecondGridView.setVisibility(8);
            return;
        }
        this.mSecondGridView.setVisibility(0);
        this.secondList.clear();
        this.secondList.addAll(arrayList);
        this.secondAdapter.notifyDataSetChanged();
    }

    public void setDownView(ArrayList<DesktopThirdJsonBean> arrayList) {
        this.downList.clear();
        if (arrayList == null || arrayList.size() <= 0) {
            this.thirdAdapter.notifyDataSetChanged();
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            DesktopThirdJsonBean desktopThirdJsonBean = arrayList.get(i);
            if (desktopThirdJsonBean.getViewName().contains("ISHuanxinGroupChatViewController")) {
                if (!IsStringUtil.isEmpty(this.chatType) && !"0".equals(this.chatType) && (!PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) || "教师".equals(this.userType))) {
                    if (!"2".equals(this.chatType)) {
                        m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(desktopThirdJsonBean);
                    }
                }
            }
            this.downList.add(desktopThirdJsonBean);
        }
        setHuanxinBadge(String.valueOf(0));
        Iterator<DesktopThirdJsonBean> it = this.downList.iterator();
        while (it.hasNext() && !it.next().isNew()) {
        }
        if (getActivity() != null) {
            this.thirdAdapter.notifyDataSetChanged();
        }
    }

    private void getData(String str) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        String quanInfoParam = WebUrlParamUtil.getQuanInfoParam(getActivity(), str);
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setReadTimeout(15000);
        requestConfig.setConnectTimeout(15000);
        requestConfig.setNeedCache(false);
        ISHttpUtils.get(quanInfoParam, null, null, new CommonHttpCallback<String>() { // from class: com.example.is.fragments.FirstFragment.3
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (FirstFragment.this.isRefreshing) {
                    FirstFragment.this.isRefreshing = false;
                    FirstFragment.this.scrollView.onRefreshComplete();
                }
                FirstFragment.this.hideLoading();
                FirstFragment.this.dealData(str2);
                FirstFragment.this.getWXData();
            }

            public void onFail(String str2, String str3) {
                FirstFragment.this.showToastMsg(str2);
            }

            public void onFail(int i, String str2) {
                FirstFragment.this.showToastMsg(i);
            }

            public void onFinish() {
                if (FirstFragment.this.isRefreshing) {
                    FirstFragment.this.isRefreshing = false;
                    FirstFragment.this.scrollView.onRefreshComplete();
                }
                FirstFragment.this.hideLoading();
            }
        }, requestConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getWXData() {
        if (IsStringUtil.isEmpty(this.wxflag)) {
            new Thread(new Runnable() { // from class: com.example.is.fragments.FirstFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    HashMap hashMap = new HashMap();
                    hashMap.put("sl_id", FirstFragment.this.schoolID);
                    hashMap.put("userID", FirstFragment.this.userID);
                    ISHttpUtils.post(FirstFragment.this.getWxDataUrl, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.fragments.FirstFragment.4.1
                        public void onCancelled() {
                        }

                        public void onFinish() {
                        }

                        public void onProgress(double d) {
                        }

                        public void onSuccess(String str) {
                            GetWxDataJsonBean getWxDataJsonBean = (GetWxDataJsonBean) new Gson().fromJson(str, GetWxDataJsonBean.class);
                            FirstFragment.this.wxflag = getWxDataJsonBean.getWxflag();
                            FirstFragment.this.wxImage = getWxDataJsonBean.getWxheadimgurl();
                            SPUtils.put(FirstFragment.this.getActivity(), "wxBindingImg", FirstFragment.this.wxImage);
                            SPUtils.put(FirstFragment.this.getActivity(), "wxFlag", FirstFragment.this.wxflag);
                            FirstFragment.this.loginInfo.setWxBindingImg(FirstFragment.this.wxImage);
                            FirstFragment.this.loginInfo.setWxFlag(FirstFragment.this.wxflag);
                            FirstFragment.this.setWxUI();
                        }

                        public void onFail(String str, String str2) {
                            FirstFragment.this.setWxUI();
                        }

                        public void onFail(int i, String str) {
                            FirstFragment.this.setWxUI();
                        }
                    }, new Object[0]);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public void dealData(String str) {
        HomePageJsonBean homePageJsonBean = (HomePageJsonBean) new Gson().fromJson(str, HomePageJsonBean.class);
        ArrayList<DesktopThirdJsonBean> arrayList = homePageJsonBean.getDownList() == null ? new ArrayList<>() : homePageJsonBean.getDownList();
        ArrayList<DesktopFirstJsonBean> arrayList2 = homePageJsonBean.getUpList() == null ? new ArrayList<>() : homePageJsonBean.getUpList();
        ArrayList<DesktopFirstJsonBean> arrayList3 = homePageJsonBean.getAddUp() == null ? new ArrayList<>() : homePageJsonBean.getAddUp();
        ArrayList<DesktopSecondJsonBean> arrayList4 = homePageJsonBean.getMiddle() == null ? new ArrayList<>() : homePageJsonBean.getMiddle();
        ArrayList arrayList5 = arrayList2;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            arrayList5 = arrayList2;
            if (size > 5) {
                ArrayList arrayList6 = new ArrayList();
                for (int i = 0; i < 5; i++) {
                    arrayList6.add(arrayList2.get(i));
                }
                arrayList5 = arrayList6;
            }
        }
        arrayList5.addAll(arrayList3);
        ArrayList<DesktopFirstJsonBean> arrayList7 = arrayList5;
        if (arrayList5 != 0) {
            int size2 = arrayList5.size();
            arrayList7 = arrayList5;
            if (size2 > 9) {
                ArrayList<DesktopFirstJsonBean> arrayList8 = new ArrayList<>();
                for (int i2 = 0; i2 < 9; i2++) {
                    arrayList8.add((DesktopFirstJsonBean) arrayList5.get(i2));
                }
                arrayList7 = arrayList8;
            }
        }
        if (arrayList3.size() > 0 || !UserInfoUtil.isEduUser(this.schoolID)) {
            arrayList7.add(new DesktopFirstJsonBean(getString(R.string.edit), "selfModule.view", "", ""));
        }
        Iterator<DesktopFirstJsonBean> it = arrayList7.iterator();
        while (it.hasNext()) {
            DesktopFirstJsonBean next = it.next();
            if (next == null || IsStringUtil.isEmpty(next.getMname())) {
                it.remove();
            }
        }
        Iterator<DesktopSecondJsonBean> it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            DesktopSecondJsonBean next2 = it2.next();
            if (next2 == null || IsStringUtil.isEmpty(next2.getMname())) {
                it2.remove();
            }
        }
        setUpView(arrayList7);
        setSecondView(arrayList4);
        setDownView(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTips(String str, Map<String, Object> map, final int i) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.fragments.FirstFragment.5
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if ("true".equals(str2)) {
                    FirstFragment firstFragment = FirstFragment.this;
                    firstFragment.gotoMyIs(((DesktopThirdJsonBean) firstFragment.downList.get(i)).getViewName(), ((DesktopThirdJsonBean) FirstFragment.this.downList.get(i)).getParams());
                    ((DesktopThirdJsonBean) FirstFragment.this.downList.get(i)).setNew(false);
                    FirstFragment.this.thirdAdapter.notifyDataSetChanged();
                    Iterator it = FirstFragment.this.downList.iterator();
                    while (it.hasNext() && !((DesktopThirdJsonBean) it.next()).isNew()) {
                    }
                    return;
                }
                FirstFragment.this.showToastMsg(2131821470);
            }

            public void onFail(String str2, String str3) {
                FirstFragment.this.showToastMsg(str2);
            }

            public void onFail(int i2, String str2) {
                FirstFragment.this.showToastMsg(i2);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHuanxinBadge(String str) {
        if (BaseStringUtil.isNumeric(str)) {
            if (Integer.parseInt(str) > 0) {
                Iterator<DesktopThirdJsonBean> it = this.downList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DesktopThirdJsonBean next = it.next();
                    if (next.getViewName().contains("ISHuanxinGroupChatViewController")) {
                        next.setNew(true);
                        m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(next);
                        break;
                    }
                }
            } else {
                Iterator<DesktopThirdJsonBean> it2 = this.downList.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    DesktopThirdJsonBean next2 = it2.next();
                    if (next2.getViewName().contains("ISHuanxinGroupChatViewController")) {
                        next2.setNew(false);
                        if (z) {
                            break;
                        }
                    }
                    if (next2.isNew()) {
                        z = true;
                    }
                }
            }
        }
        this.thirdAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setHxContent */
    public void m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(final DesktopThirdJsonBean desktopThirdJsonBean) {
        if (EMClient.getInstance().isConnected()) {
            this.trySetHxContent = 0;
            desktopThirdJsonBean.setUnCount(String.valueOf(EMClient.getInstance().chatManager().getUnreadMessageCount()));
            List<EMConversation> loadConversationList = loadConversationList();
            if (loadConversationList != null && loadConversationList.size() != 0) {
                EMConversation eMConversation = loadConversationList.get(0);
                if (eMConversation != null && eMConversation.getAllMsgCount() != 0) {
                    setlastMessage(eMConversation.getLastMessage(), desktopThirdJsonBean);
                } else {
                    desktopThirdJsonBean.setContent(getString(R.string.no_chat_message));
                }
            } else {
                desktopThirdJsonBean.setContent(getString(R.string.no_chat_message));
            }
            if (this.messageListener == null) {
                this.messageListener = new IsEMMessageListener(desktopThirdJsonBean);
                EMClient.getInstance().chatManager().addMessageListener(this.messageListener);
                return;
            }
            return;
        }
        desktopThirdJsonBean.setContent(getString(R.string.no_chat_message));
        if (this.trySetHxContent <= 3) {
            new Thread(new Runnable() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    FirstFragment.this.m296lambda$setHxContent$5$comexampleisfragmentsFirstFragment(desktopThirdJsonBean);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setHxContent$5$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m296lambda$setHxContent$5$comexampleisfragmentsFirstFragment(final DesktopThirdJsonBean desktopThirdJsonBean) {
        try {
            Thread.sleep(1000L);
            if (getActivity() != null) {
                getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        FirstFragment.this.m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(desktopThirdJsonBean);
                    }
                });
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void gotoMyIs(String str, String str2) {
        if (getActivity() == null || getActivity().isFinishing() || IsStringUtil.isEmpty(str)) {
            showToastMsg(R.string.no_more_data);
        } else if (str.contains("yxpQrCode")) {
            if (ContextCompat.checkSelfPermission(getActivity(), "android.permission.CAMERA") != 0 || ContextCompat.checkSelfPermission(getActivity(), "android.permission.READ_PHONE_STATE") != 0) {
                PermissionDialog.showPermissionDialog(getActivity(), getString(2131821576), new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.9
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        AndPermission.with(FirstFragment.this.getActivity()).permission(new String[]{"android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}).onGranted(new Action() { // from class: com.example.is.fragments.FirstFragment.9.2
                            public void onAction(List<String> list) {
                                FirstFragment.this.startActivityForResult(new Intent(FirstFragment.this.getActivity(), ScanQrcodeActivity.class), 10598);
                            }
                        }).onDenied(new Action() { // from class: com.example.is.fragments.FirstFragment.9.1
                            public void onAction(List<String> list) {
                                if (list.contains("android.permission.CAMERA")) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(FirstFragment.this.getActivity());
                                    ISAlertDialog iSAlertDialog2 = new ISAlertDialog(FirstFragment.this.getActivity(), 2131886361);
                                    iSAlertDialog2.setTitle(2131822020);
                                    iSAlertDialog2.setMessage(FirstFragment.this.getActivity().getString(2131821554));
                                    iSAlertDialog2.setCancelable(false);
                                    iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.9.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.execute();
                                        }
                                    });
                                    iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.9.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.cancel();
                                        }
                                    });
                                    iSAlertDialog2.show();
                                } else if (list.contains("android.permission.READ_PHONE_STATE")) {
                                    final SettingService permissionSetting2 = AndPermission.permissionSetting(FirstFragment.this.getActivity());
                                    ISAlertDialog iSAlertDialog3 = new ISAlertDialog(FirstFragment.this.getActivity(), 2131886361);
                                    iSAlertDialog3.setTitle(2131822020);
                                    iSAlertDialog3.setMessage(FirstFragment.this.getActivity().getString(2131821563));
                                    iSAlertDialog3.setCancelable(false);
                                    iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.9.1.3
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view2) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting2.execute();
                                        }
                                    });
                                    iSAlertDialog3.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.9.1.4
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view2) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting2.cancel();
                                        }
                                    });
                                    iSAlertDialog3.show();
                                } else {
                                    ToastUtil.showToast(FirstFragment.this.getActivity(), 2131821554);
                                }
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else {
                startActivityForResult(new Intent(getActivity(), ScanQrcodeActivity.class), 10598);
            }
        } else if (str.contains("ISHuanxinGroupChatViewController")) {
            String chatType = this.loginInfo.getChatType();
            this.chatType = chatType;
            if ("1".equals(chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && "教师".equals(this.userType))) {
                gotoChatActivity();
            } else if ("2".equals(this.chatType)) {
                showPayChatWindow();
            } else {
                showToastMsg("未知的类型");
            }
        } else if ("MonitorViewController".equals(str)) {
            NewMonitorListLibActivity.startActivity(getActivity());
            insertMonitorLog();
        } else if ("NewMonitorViewController".equals(str)) {
            MultiChildMonitorListLibActivity.startActivity(getActivity());
            insertMonitorLog();
        } else if ("message/messageListAll.view".contains(str)) {
            QuanActivity.startActivity((Context) getActivity(), false);
        } else if ("dxOA".equals(str)) {
            if (FindPackage.findByPackageName(getActivity(), getActivity().getString(R.string.dxoa_package)).booleanValue()) {
                FindPackage.startApp(getActivity(), getActivity().getString(R.string.dxoa_package), getActivity().getString(R.string.dxoa_openerror));
            } else {
                FindPackage.showDownloadAppAlert(getActivity(), getActivity().getString(2131820695), getActivity().getString(R.string.dxoa_message), ISUrlConstant.DXOA_APK_URL, getActivity().getString(R.string.dxoa_package));
            }
        } else if (str.contains("myCenter.view")) {
            SettingActivity.startActivity(getActivity());
        } else if (str.contains("MailListViewController")) {
            PhonePersonMVPActivity.StartPhonePersonActivity(getActivity());
        } else if (str.contains("dingweiKaoqin.view")) {
            KaoqinGroupListActivity.startMyActivity(getActivity(), 0);
        } else if (str.contains("homeschoolguardian.view")) {
            HomeSchoolRouteListActivity.startMyActivity(getActivity());
        } else if (str2 != null && !str2.equals("")) {
            Intent intent = new Intent(getActivity(), ISFirstWebviewActivity.class);
            intent.putExtra("viewname", str);
            intent.putExtra("param", str2);
            startActivity(intent);
        } else {
            Intent intent2 = new Intent(getActivity(), ISFirstWebviewActivity.class);
            intent2.putExtra("viewname", str);
            startActivity(intent2);
        }
    }

    private void showPayChatWindow() {
        PopupViewPagerUtil.getInstance().showPop(getActivity(), this.loginInfo.getChatAd());
        PopupViewPagerUtil.getInstance().setBtnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstFragment.this.m297lambda$showPayChatWindow$6$comexampleisfragmentsFirstFragment(view);
            }
        });
        PopupViewPagerUtil.getInstance().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.fragments.FirstFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FirstFragment.this.m298lambda$showPayChatWindow$7$comexampleisfragmentsFirstFragment(dialogInterface);
            }
        });
        this.isShowingVPNAlert = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showPayChatWindow$6$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m297lambda$showPayChatWindow$6$comexampleisfragmentsFirstFragment(View view) {
        String chatPayName = DataHolder.getInstance().getPayChatJsonBean().getChatPayName();
        String chatPayValidity = DataHolder.getInstance().getPayChatJsonBean().getChatPayValidity();
        String chatPayMoney = DataHolder.getInstance().getPayChatJsonBean().getChatPayMoney();
        if (IsStringUtil.isEmpty(chatPayMoney)) {
            showToastMsg(R.string.pay_no_price);
            return;
        }
        try {
            if (IsStringUtil.isEmpty(chatPayName)) {
                chatPayName = "IS平台专线服务";
            }
            PayAllActivity.startPayActivity((Fragment) this, URLDecoder.decode(chatPayName, "UTF-8"), chatPayMoney, "", "", chatPayValidity, ISPayConstant.PAY_FOR_CHAT, "");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showPayChatWindow$7$com-example-is-fragments-FirstFragment  reason: not valid java name */
    public /* synthetic */ void m298lambda$showPayChatWindow$7$comexampleisfragmentsFirstFragment(DialogInterface dialogInterface) {
        this.isShowingVPNAlert = false;
    }

    private void gotoChatActivity() {
        if (getActivity() == null || !isAdded()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            initChat();
        } else if (ContextCompat.checkSelfPermission(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(getActivity(), getString(2131821566), new AnonymousClass10(), (ISAlertDialog.OnClickListener) null);
        } else {
            initChat();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.fragments.FirstFragment$10  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass10 implements ISAlertDialog.OnClickListener {
        AnonymousClass10() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(FirstFragment.this.getActivity()).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.fragments.FirstFragment$10$$ExternalSyntheticLambda0
                public final void onAction(List list) {
                    FirstFragment.AnonymousClass10.this.m300lambda$OnClick$0$comexampleisfragmentsFirstFragment$10(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.fragments.FirstFragment$10$$ExternalSyntheticLambda1
                public final void onAction(List list) {
                    FirstFragment.AnonymousClass10.this.m301lambda$OnClick$1$comexampleisfragmentsFirstFragment$10(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-fragments-FirstFragment$10  reason: not valid java name */
        public /* synthetic */ void m300lambda$OnClick$0$comexampleisfragmentsFirstFragment$10(List list) {
            FirstFragment.this.initChat();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$1$com-example-is-fragments-FirstFragment$10  reason: not valid java name */
        public /* synthetic */ void m301lambda$OnClick$1$comexampleisfragmentsFirstFragment$10(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(FirstFragment.this.getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(FirstFragment.this.getActivity());
                ISAlertDialog.createDialog(FirstFragment.this.getContext(), 2131820695, FirstFragment.this.getString(2131821566), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.10.1
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        permissionSetting.execute();
                        iSAlertDialog.dismiss();
                    }
                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.10.2
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        permissionSetting.cancel();
                        iSAlertDialog.dismiss();
                    }
                }).show();
                return;
            }
            ToastUtil.showToast(FirstFragment.this.getActivity(), 2131821566);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initChat() {
        showLoading(R.string.chat_init_loading, true);
        final HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.userName + this.userType);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(getActivity(), this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.fragments.FirstFragment.11
            public void onProgress() {
            }

            public void onSuccess() {
                FirstFragment.this.hideLoading();
                if (FirstFragment.this.app != null && FirstFragment.this.app.getLoginInfo() != null) {
                    LoginResultInfoBean loginInfo = FirstFragment.this.app.getLoginInfo();
                    loginInfo.setChatUserId(String.valueOf(hashMap.get("huanxinID")));
                    loginInfo.setChatPassword(String.valueOf(hashMap.get("password")));
                    loginInfo.setChatName(FirstFragment.this.userName + FirstFragment.this.userType);
                    ChatActivity.startChatActivity(FirstFragment.this.getActivity());
                    EasePushUtils.getToken(FirstFragment.this.getActivity());
                    return;
                }
                FirstFragment.this.showToastMsg(2131821470);
            }

            public void onFail() {
                FirstFragment.this.hideLoading();
                FirstFragment.this.showToastMsg(2131821470);
            }
        });
    }

    private void insertMonitorLog() {
        new Thread(new Runnable() { // from class: com.example.is.fragments.FirstFragment.12
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("privid", "18001");
                hashMap.put("userid", FirstFragment.this.userID);
                hashMap.put("sl_id", FirstFragment.this.schoolID);
                hashMap.put("username", FirstFragment.this.userName);
                hashMap.put("usertype", FirstFragment.this.userType);
                ISHttpUtils.post(FirstFragment.this.schoolIP + FirstFragment.this.getString(R.string.method_monitor_insert_history), null, hashMap, new CommonHttpCallback() { // from class: com.example.is.fragments.FirstFragment.12.1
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

                    public void onSuccess(Object obj) {
                    }
                }, new Object[0]);
            }
        }).start();
    }

    /* renamed from: createPersenter */
    public FirstFragmentPresenter m299createPersenter() {
        return new FirstFragmentPresenter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWxUI() {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.FirstFragment.13
            @Override // java.lang.Runnable
            public void run() {
                if (IsStringUtil.isEmpty(FirstFragment.this.wxflag) || !FirstFragment.this.wxflag.equals("1")) {
                    FirstFragment.this.wxIcon.setTextColor(UIUtils.getColor(FirstFragment.this.getContext(), (int) R.color.default_title_text_color));
                    FirstFragment.this.wxStateView.setTextColor(UIUtils.getColor(FirstFragment.this.getContext(), (int) R.color.default_title_text_color));
                    FirstFragment.this.wxIcon.setText(2131821191);
                    FirstFragment.this.wxStateView.setText(R.string.wx_is_not_bind);
                    FirstFragment.this.wxLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.13.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            FragmentActivity activity = FirstFragment.this.getActivity();
                            BindWXWebviewActivity.startActivityWithUrl(activity, FirstFragment.this.schoolIP + FirstFragment.this.getString(R.string.view_name_bind_weixin), "");
                        }
                    });
                    return;
                }
                FirstFragment.this.wxIcon.setTextColor(UIUtils.getColor(FirstFragment.this.getContext(), (int) R.color.wechat_green));
                FirstFragment.this.wxStateView.setTextColor(UIUtils.getColor(FirstFragment.this.getContext(), (int) R.color.wechat_green));
                FirstFragment.this.wxIcon.setText(2131821192);
                FirstFragment.this.wxStateView.setText(R.string.wx_is_bind);
                FirstFragment.this.wxLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.13.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AlertUtil.showConfirmAlert(FirstFragment.this.getContext(), 2131820695, (int) R.string.alert_is_real_bind_wx, 2131820897);
                    }
                });
            }
        });
    }

    public void home_ktvip() {
        if (getActivity() == null || getActivity().isFinishing() || this.isShowingVPNAlert) {
            return;
        }
        final int isNeedShowAdvert = this.loginInfo.isNeedShowAdvert();
        final String advertshowUrl = this.loginInfo.getAdvertshowUrl();
        final int isRepeatAdvert = this.loginInfo.isRepeatAdvert();
        int isVip = ((ISApplication) getActivity().getApplication()).getLoginInfo().getIsVip();
        if ("家长".equals(this.userType) && isVip == 2) {
            PopupWebviewUtil.getInstance().showPop(getActivity(), WebUrlParamUtil.generateUrlWithViewname(getActivity(), this.schoolIP, "vipinfonew.view") + "&payflag=2");
            PopupWebviewUtil.getInstance().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.fragments.FirstFragment.14
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (FirstFragment.this.getActivity() == null || FirstFragment.this.getActivity().isFinishing() || isNeedShowAdvert != 1 || IsStringUtil.isEmpty(advertshowUrl)) {
                        return;
                    }
                    if (isRepeatAdvert == 0 && FirstFragment.this.adertBeenShown) {
                        return;
                    }
                    PopupWebviewUtil.getInstance().showPop(FirstFragment.this.getActivity(), WebUrlParamUtil.generateUrlWithUrl(FirstFragment.this.getActivity(), advertshowUrl));
                    FirstFragment.this.adertBeenShown = true;
                }
            });
        } else if (isNeedShowAdvert != 1 || IsStringUtil.isEmpty(advertshowUrl)) {
        } else {
            if (isRepeatAdvert == 0 && this.adertBeenShown) {
                return;
            }
            PopupWebviewUtil.getInstance().showPop(getActivity(), WebUrlParamUtil.generateUrlWithUrl(getActivity(), advertshowUrl));
            this.adertBeenShown = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showChangeSchoolWindow() {
        if (this.pop == null) {
            this.pop = new PopupWindow();
        }
        View inflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(R.layout.change_school, (ViewGroup) null);
        NoScrollListViewUtil findViewById = inflate.findViewById(R.id.lv_change_school);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(R.id.layout);
        this.pop.setContentView(inflate);
        this.pop.setWidth(-1);
        this.pop.setHeight(-2);
        this.pop.setOutsideTouchable(true);
        this.pop.setBackgroundDrawable(new BitmapDrawable());
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FirstFragment.this.pop.dismiss();
            }
        });
        ((Button) inflate.findViewById(2131361914)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FirstFragment.this.pop.dismiss();
            }
        });
        ((TextView) inflate.findViewById(2131362005)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FirstFragment.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FirstFragment.this.pop.dismiss();
            }
        });
        final ChangeSchoolAdapter changeSchoolAdapter = new ChangeSchoolAdapter(this.changeSchoolList, getActivity(), this.loginInfo);
        findViewById.setAdapter(changeSchoolAdapter);
        int i = 0;
        while (true) {
            if (i >= this.changeSchoolList.size()) {
                break;
            } else if (this.changeSchoolList.get(i).getCurrent() == 1) {
                changeSchoolAdapter.setSelect(i);
                break;
            } else {
                i++;
            }
        }
        findViewById.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.fragments.FirstFragment.18
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                FirstFragment firstFragment = FirstFragment.this;
                firstFragment.selectBean = (ChangeSchoolJsonBean) firstFragment.changeSchoolList.get(i2);
                if (1 == FirstFragment.this.selectBean.getCurrent()) {
                    return;
                }
                changeSchoolAdapter.setSelect(i2);
                String password = FirstFragment.this.loginInfo.getPassword();
                try {
                    password = AESCodingUtils.aES128Decrypt_UrlSafe(FirstFragment.this.selectBean.getPassword(), "1qazxsw23edczxcv");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                InputUserAndPasswordActvity.startInputUserAndPasswordActivityAndChangeSchool(FirstFragment.this.getActivity(), FirstFragment.this.selectBean.getUserId(), password, FirstFragment.this.selectBean.getSchoolId());
                FirstFragment.this.pop.dismiss();
                FirstFragment.this.getActivity().finish();
            }
        });
        this.pop.showAtLocation(relativeLayout, 81, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class IsEMMessageListener implements EMMessageListener {
        private DesktopThirdJsonBean downItem;

        public /* synthetic */ void onGroupMessageRead(List list) {
            EMMessageListener.-CC.$default$onGroupMessageRead(this, list);
        }

        public void onMessageChanged(EMMessage eMMessage, Object obj) {
        }

        public void onMessageDelivered(List<EMMessage> list) {
        }

        public void onMessageRead(List<EMMessage> list) {
        }

        public void onMessageRecalled(List<EMMessage> list) {
        }

        public /* synthetic */ void onReactionChanged(List list) {
            EMMessageListener.-CC.$default$onReactionChanged(this, list);
        }

        public /* synthetic */ void onReadAckForGroupMessageUpdated() {
            EMMessageListener.-CC.$default$onReadAckForGroupMessageUpdated(this);
        }

        IsEMMessageListener(DesktopThirdJsonBean desktopThirdJsonBean) {
            this.downItem = desktopThirdJsonBean;
        }

        public void onMessageReceived(List<EMMessage> list) {
            FirstFragment.this.m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(this.downItem);
        }

        public void onCmdMessageReceived(List<EMMessage> list) {
            for (EMMessage eMMessage : list) {
                EMCmdMessageBody body = eMMessage.getBody();
                if ((body instanceof EMCmdMessageBody) && "revockMessage".equals(body.action())) {
                    String stringAttribute = eMMessage.getStringAttribute("revockMessageId", "");
                    eMMessage.getStringAttribute("ChatUserNick", "");
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId());
                    EMMessage message = EMClient.getInstance().chatManager().getMessage(stringAttribute);
                    message.setAttribute("isUserRevoke", "1");
                    conversation.updateMessage(message);
                    conversation.markMessageAsRead(stringAttribute);
                }
            }
            FirstFragment.this.m295lambda$setHxContent$4$comexampleisfragmentsFirstFragment(this.downItem);
        }
    }

    private void setlastMessage(EMMessage eMMessage, DesktopThirdJsonBean desktopThirdJsonBean) {
        String str;
        if (desktopThirdJsonBean == null) {
            return;
        }
        if (eMMessage == null || eMMessage.getBody() == null) {
            desktopThirdJsonBean.setContent(getString(R.string.latest_message));
            desktopThirdJsonBean.setLastTime("");
            return;
        }
        String stringAttribute = eMMessage.getStringAttribute("ChatUserNick", "");
        desktopThirdJsonBean.setLastTime(getSendTime(eMMessage.getMsgTime()));
        if (IsStringUtil.isEmpty(stringAttribute)) {
            str = EaseCommonUtils.getMessageDigest(eMMessage, getContext());
        } else {
            str = stringAttribute + ":" + EaseCommonUtils.getMessageDigest(eMMessage, getContext());
        }
        if (IsStringUtil.isEmpty(str)) {
            desktopThirdJsonBean.setContent(getString(R.string.latest_message));
        } else {
            desktopThirdJsonBean.setContent(str);
        }
        ArrayList<DesktopThirdJsonBean> arrayList = this.downList;
        if (arrayList != null && arrayList.size() > 0) {
            DesktopThirdJsonBean desktopThirdJsonBean2 = null;
            Iterator<DesktopThirdJsonBean> it = this.downList.iterator();
            while (it.hasNext()) {
                DesktopThirdJsonBean next = it.next();
                if (next.getViewName().equals(desktopThirdJsonBean.getViewName())) {
                    desktopThirdJsonBean2 = next;
                }
            }
            if (desktopThirdJsonBean2 != null) {
                int indexOf = this.downList.indexOf(desktopThirdJsonBean2);
                DesktopThirdJsonBean desktopThirdJsonBean3 = new DesktopThirdJsonBean();
                desktopThirdJsonBean3.setUnCount(desktopThirdJsonBean.getUnCount());
                desktopThirdJsonBean3.setContent(desktopThirdJsonBean.getContent());
                desktopThirdJsonBean3.setImagePath(desktopThirdJsonBean.getImagePath());
                desktopThirdJsonBean3.setLastTime(desktopThirdJsonBean.getLastTime());
                desktopThirdJsonBean3.setNew(desktopThirdJsonBean.isNew());
                desktopThirdJsonBean3.setParams(desktopThirdJsonBean.getParams());
                desktopThirdJsonBean3.setTitle(desktopThirdJsonBean.getTitle());
                desktopThirdJsonBean3.setViewName(desktopThirdJsonBean.getViewName());
                this.downList.remove(desktopThirdJsonBean2);
                this.downList.add(indexOf, desktopThirdJsonBean3);
            }
        }
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.FirstFragment.19
                @Override // java.lang.Runnable
                public void run() {
                    FirstFragment.this.thirdAdapter.notifyDataSetChanged();
                }
            });
        }
    }

    private String getSendTime(long j) {
        long time = new Date(System.currentTimeMillis()).getTime() - j;
        if (time < 0 || time <= JConstants.MIN) {
            return "刚刚";
        }
        if (time <= JConstants.HOUR) {
            return String.valueOf((int) (time / JConstants.MIN)) + "分钟前";
        } else if (time <= JConstants.DAY) {
            return String.valueOf((int) (time / JConstants.HOUR)) + "小时前";
        } else {
            return String.valueOf((int) (time / JConstants.DAY)) + "天前";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class UpdateUIBroadcastReceiver extends BroadcastReceiver {
        private UpdateUIBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("action.update.unread")) {
                FirstFragment.this.setHuanxinBadge(intent.getStringExtra("unread"));
            }
        }
    }

    protected List<EMConversation> loadConversationList() {
        Map allConversations = EMClient.getInstance().chatManager().getAllConversations();
        ArrayList<Pair<Long, EMConversation>> arrayList = new ArrayList();
        synchronized (allConversations) {
            for (EMConversation eMConversation : allConversations.values()) {
                if (eMConversation.getAllMessages().size() != 0) {
                    arrayList.add(new Pair<>(Long.valueOf(eMConversation.getLastMessage().getMsgTime()), eMConversation));
                }
            }
        }
        try {
            sortConversationByLastChatTime(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair<Long, EMConversation> pair : arrayList) {
            arrayList2.add((EMConversation) pair.second);
        }
        return arrayList2;
    }

    private void sortConversationByLastChatTime(List<Pair<Long, EMConversation>> list) {
        Collections.sort(list, new Comparator<Pair<Long, EMConversation>>() { // from class: com.example.is.fragments.FirstFragment.20
            @Override // java.util.Comparator
            public int compare(Pair<Long, EMConversation> pair, Pair<Long, EMConversation> pair2) {
                if (((Long) pair.first).equals(pair2.first)) {
                    return 0;
                }
                return ((Long) pair2.first).longValue() > ((Long) pair.first).longValue() ? 1 : -1;
            }
        });
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class CleanTipsReceiver extends BroadcastReceiver {
        public CleanTipsReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra;
            if (!ISBroadcastConstant.CLEAN_TIPS.equals(intent.getAction()) || (intExtra = intent.getIntExtra(FirstFragment.CLEAN_POSTITION, -1)) <= 0) {
                return;
            }
            ((DesktopThirdJsonBean) FirstFragment.this.downList.get(intExtra)).setNew(false);
            FirstFragment.this.setDownView(new ArrayList<>(FirstFragment.this.downList));
        }
    }
}