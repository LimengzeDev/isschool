package com.example.is.fragments;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.HomePresenter;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.PopupWebviewUtil;
import com.example.is.view.IHomeView;
import com.google.gson.Gson;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.base.BaseMVPFragment;
import java.util.HashMap;
import java.util.Map;

public class HomeFragment extends BaseMVPFragment<IHomeView, HomePresenter> implements IHomeView {
    private String baseUrl;
    ImageView iconView;
    private LoginResultInfoBean loginInfo;
    ISWebView mWebview;
    private ISSwipeRefreshLayout refreshView;
    private String schoolID;
    private String schoolIP;
    RelativeLayout titleLayout;
    TextView titleView;
    private String token;
    private String userID;
    private String userType;
    LinearLayout weatherLayout;
    TextView weatherView;
    private Map<String, String> webViewHead = new HashMap();
    private double isvip_nogg = 0.0d;
    private double novip_nogg = 1.0d;
    private double novip_isgg = 2.0d;

    @Override // com.example.is.view.IHomeView
    public void showWxImage(String str) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.home_select, viewGroup, false);
        initViews(inflate);
        getWeatherAndWxImage();
        this.refreshView.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.HomeFragment.1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return HomeFragment.this.mWebview.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.HomeFragment.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                HomeFragment.this.setHeadData();
                HomeFragment.this.mWebview.loadUrl(HomeFragment.this.baseUrl, HomeFragment.this.webViewHead);
            }
        });
        this.mWebview.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.mWebview.addJavascriptInterface(new WebviewInterfaceUtil(getActivity(), this.mWebview, 0), "isphone");
        StatusBarUtil.initSystemBar(getActivity(), this.titleLayout);
        this.mWebview.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.fragments.HomeFragment.3
        });
        this.mWebview.setWebViewClient(new WebViewClient() { // from class: com.example.is.fragments.HomeFragment.4
            boolean isloading;

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.isloading = true;
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (this.isloading) {
                    this.isloading = false;
                    HomeFragment.this.refreshView.setRefreshing(false);
                }
                if (webView.getTitle() != null && !webView.getTitle().contains("view?") && webView.getUrl() != null && !webView.getUrl().contains(webView.getTitle())) {
                    String title = webView.getTitle();
                    if (title.contains("IS")) {
                        title = title.replace("IS", "IS");
                    }
                    HomeFragment.this.titleView.setText(title);
                }
                super.onPageFinished(webView, str);
            }
        });
        loadHomeUrl();
        return inflate;
    }

    private void initViews(View view) {
        this.titleLayout = (RelativeLayout) view.findViewById(R.id.web_title_layout);
        this.weatherView = (TextView) view.findViewById(R.id.weather_text);
        this.weatherLayout = (LinearLayout) view.findViewById(R.id.location_layout);
        this.iconView = (ImageView) view.findViewById(R.id.logo_home);
        this.titleView = (TextView) view.findViewById(2131362902);
        this.mWebview = (ISWebView) view.findViewById(R.id.home_webview);
        this.refreshView = view.findViewById(R.id.swipe_fresh);
        this.weatherLayout.setVisibility(8);
        this.weatherView.setVisibility(8);
        this.iconView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeadData() {
        if (IsStringUtil.isEmpty(this.schoolID) || IsStringUtil.isEmpty(this.userID) || getActivity() == null) {
            return;
        }
        try {
            this.webViewHead.clear();
            String valueOf = String.valueOf(System.currentTimeMillis());
            String json = new Gson().toJson(new WebViewTokenJsonBean(this.schoolID, this.userID, "isapp", AppInfoUtil.getVersionName(getActivity())));
            String encryptToAES128 = AESCodingUtils.encryptToAES128(json, MDCodingUtil.md5Coding("isphone" + valueOf).substring(0, 16));
            if (IsStringUtil.isEmpty(encryptToAES128)) {
                return;
            }
            this.webViewHead.put("isapp-token", encryptToAES128);
            this.webViewHead.put("isapp-timestamp", valueOf);
            this.webViewHead.put("isapp-proversion", "1");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onResume() {
        this.mWebview.onResume();
        this.mWebview.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.mWebview.onPause();
        this.mWebview.pauseTimers();
        super.onPause();
    }

    private static PackageInfo getPackageInfo(Context context) {
        PackageInfo packageInfo;
        synchronized (context.getApplicationContext()) {
            try {
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return packageInfo;
    }

    private void loadHomeUrl() {
        String str;
        if (IsStringUtil.isEmpty(this.baseUrl)) {
            showToastMsg(2131821470);
        }
        if (!IsStringUtil.isEmpty(this.token)) {
            str = WebUrlParamUtil.generateUrlWithUrl(getActivity(), this.baseUrl);
        } else {
            str = this.baseUrl;
        }
        Log.e("guggle", "=====url:" + str);
        setHeadData();
        this.mWebview.loadUrl(str, this.webViewHead);
        if (IsStringUtil.isEmpty(this.userType) || !this.userType.equals("家长")) {
            return;
        }
        get_isvip();
    }

    public void get_isvip() {
        HashMap hashMap = new HashMap();
        hashMap.put("schoolid", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + getString(R.string.is_vip_url), hashMap, new ISHttpCallback() { // from class: com.example.is.fragments.HomeFragment.5
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                HomeFragment.this.showToastMsg(R.string.pay_false);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                try {
                    onFailure(HomeFragment.this.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str) {
                if (!IsStringUtil.isEmpty(str)) {
                    double parseDouble = Double.parseDouble(str);
                    if (parseDouble != HomeFragment.this.isvip_nogg) {
                        if (parseDouble != HomeFragment.this.novip_nogg) {
                            if (parseDouble == HomeFragment.this.novip_isgg) {
                                PopupWebviewUtil.getInstance().showPop(HomeFragment.this.getActivity(), HomeFragment.this.schoolIP + "/phone/vipinfo.view");
                                Log.e("home_VIP", "不是VIP,有提示!");
                                return;
                            }
                            Log.e("home_VIP", "都没有");
                            return;
                        }
                        Log.e("home_VIP", "不是VIP,无提示!");
                        return;
                    }
                    Log.e("home_VIP", "您已经开通了IS会员,无需再次开通!");
                    return;
                }
                HomeFragment.this.showToastMsg(R.string.pay_false);
            }
        });
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            String navicolor = this.loginInfo.getNavicolor();
            if (navicolor != null && navicolor.contains("0x")) {
                navicolor.replace("0x", "#");
            }
            if (getActivity() != null && (getActivity() instanceof TabActivity)) {
                ((TabActivity) getActivity()).changeTabColor();
            }
            getWeatherAndWxImage();
            loadHomeUrl();
        } else {
            PopupWebviewUtil.getInstance().hidePop();
        }
        super.onHiddenChanged(z);
    }

    private void getWeatherAndWxImage() {
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        this.userType = loginInfo.getUserType();
        this.schoolID = this.loginInfo.getSchoolID();
        this.userID = this.loginInfo.getUserID();
        String navicolor = this.loginInfo.getNavicolor();
        this.schoolIP = this.loginInfo.getSchoolIp();
        String wxBindingImg = this.loginInfo.getWxBindingImg();
        this.token = this.loginInfo.getToken();
        String generateUrlWithUrl = WebUrlParamUtil.generateUrlWithUrl(getActivity(), this.loginInfo.getHomeUrl());
        this.baseUrl = generateUrlWithUrl;
        if (IsStringUtil.isEmpty(generateUrlWithUrl)) {
            this.baseUrl = ISUrlConstant.XFONLINE_URL;
        }
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
        }
        if (getActivity() != null && (getActivity() instanceof TabActivity)) {
            ((TabActivity) getActivity()).changeTabColor();
        }
        showWxImage(wxBindingImg);
    }

    @Override // com.example.is.view.IHomeView
    public void showWeather(String str) {
        this.weatherView.setText(str);
        Log.e("cjqlog", "showWeather ");
    }

    /* renamed from: createPersenter */
    public HomePresenter m307createPersenter() {
        return new HomePresenter(getActivity());
    }
}