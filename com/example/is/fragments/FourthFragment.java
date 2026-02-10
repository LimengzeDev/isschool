package com.example.is.fragments;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.setting.AccountManagerMVPActivity;
import com.example.is.activities.setting.SettingActivity;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.base.BaseFragmentSimple;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class FourthFragment extends BaseFragmentSimple {
    LinearLayout linearLayout;
    private LoginResultInfoBean loginInfo;
    private ISWebView myisWeb;
    private ProgressBar progressBar;
    private ISSwipeRefreshLayout refreshView;
    private String schoolID;
    private SlowlyProgressBarUtil slowlyProgressBar;
    TextView titleview;
    private String userID;
    public Map<String, String> webViewHead = new HashMap();
    private String webviewUrl;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.myiswebview_layout, viewGroup, false);
        this.titleview = (TextView) inflate.findViewById(R.id.titleNoBack);
        this.linearLayout = (LinearLayout) inflate.findViewById(R.id.pop_lin);
        Button button = (Button) inflate.findViewById(R.id.logoutBtn);
        Button button2 = (Button) inflate.findViewById(R.id.my_setting_btn);
        ISSwipeRefreshLayout findViewById = inflate.findViewById(R.id.swipe_fresh);
        this.refreshView = findViewById;
        findViewById.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.FourthFragment$$ExternalSyntheticLambda2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public final boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return FourthFragment.this.m302lambda$onCreateView$0$comexampleisfragmentsFourthFragment(swipeRefreshLayout, view);
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.FourthFragment$$ExternalSyntheticLambda3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                FourthFragment.this.m303lambda$onCreateView$1$comexampleisfragmentsFourthFragment();
            }
        });
        this.titleview.setGravity(17);
        this.myisWeb = (ISWebView) inflate.findViewById(R.id.myis_webview);
        this.progressBar = (ProgressBar) inflate.findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        String navicolor = loginInfo.getNavicolor();
        String schoolIp = this.loginInfo.getSchoolIp();
        this.schoolID = this.loginInfo.getSchoolID();
        this.userID = this.loginInfo.getUserID();
        setHeadData();
        if (getActivity() != null) {
            StatusBarUtil.initSystemBar(getActivity(), this.linearLayout);
        }
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        if (getActivity() != null && (getActivity() instanceof TabActivity)) {
            ((TabActivity) getActivity()).changeTabColor();
        }
        this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(getActivity(), schoolIp, getString(R.string.myis_viewname_myis));
        setHeadData();
        this.myisWeb.loadUrl(this.webviewUrl, this.webViewHead);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FourthFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FourthFragment.this.m304lambda$onCreateView$2$comexampleisfragmentsFourthFragment(view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.FourthFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FourthFragment.this.m305lambda$onCreateView$3$comexampleisfragmentsFourthFragment(view);
            }
        });
        this.myisWeb.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.fragments.FourthFragment.1
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                if (str == null || str.contains("view?") || webView.getUrl().contains(str)) {
                    return;
                }
                FourthFragment.this.titleview.setText(str);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (!FourthFragment.this.isAdded() || FourthFragment.this.getActivity() == null || FourthFragment.this.getActivity().isFinishing()) {
                    return;
                }
                if (i >= 100) {
                    FourthFragment.this.progressBar.setVisibility(8);
                }
                if (FourthFragment.this.slowlyProgressBar == null && FourthFragment.this.getActivity() != null) {
                    FourthFragment fourthFragment = FourthFragment.this;
                    fourthFragment.slowlyProgressBar = new SlowlyProgressBarUtil(fourthFragment.progressBar, FourthFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                FourthFragment.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }
        });
        this.myisWeb.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.FourthFragment.2
            boolean isloading;

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.isloading = true;
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (this.isloading) {
                    this.isloading = false;
                    FourthFragment.this.refreshView.setRefreshing(false);
                    super.onPageFinished(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str != null && !str.equals("")) {
                    if (!str.contains("mailto:")) {
                        if (FourthFragment.this.slowlyProgressBar != null) {
                            FourthFragment.this.slowlyProgressBar.destroy();
                            FourthFragment.this.slowlyProgressBar = null;
                            FourthFragment.this.slowlyProgressBar = new SlowlyProgressBarUtil(FourthFragment.this.progressBar, FourthFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                        }
                        super.shouldOverrideUrlLoading(webView, str);
                    } else {
                        String replace = str.replace("mailto:", "");
                        if (Pattern.compile("^\\s*\\w+(?:\\.?[\\w-]+)*@[a-zA-Z0-9]+(?:[-.][a-zA-Z0-9]+)*\\.[a-zA-Z]+\\s*$").matcher(replace).matches()) {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("plain/text");
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{replace});
                            intent.putExtra("android.intent.extra.SUBJECT", "");
                            intent.putExtra("android.intent.extra.TEXT", "");
                            if (FourthFragment.this.getActivity() != null && AppInfoUtil.isIntentAvaileble(FourthFragment.this.getActivity(), intent)) {
                                FourthFragment fourthFragment = FourthFragment.this;
                                fourthFragment.startActivity(Intent.createChooser(intent, fourthFragment.getString(R.string.choose_email_send_app)));
                            } else {
                                ToastUtil.showToast(FourthFragment.this.getActivity(), 2131820715);
                            }
                        }
                    }
                }
                return false;
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCreateView$0$com-example-is-fragments-FourthFragment  reason: not valid java name */
    public /* synthetic */ boolean m302lambda$onCreateView$0$comexampleisfragmentsFourthFragment(SwipeRefreshLayout swipeRefreshLayout, View view) {
        return this.myisWeb.getScrollY() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCreateView$1$com-example-is-fragments-FourthFragment  reason: not valid java name */
    public /* synthetic */ void m303lambda$onCreateView$1$comexampleisfragmentsFourthFragment() {
        setHeadData();
        this.myisWeb.loadUrl(this.webviewUrl, this.webViewHead);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCreateView$2$com-example-is-fragments-FourthFragment  reason: not valid java name */
    public /* synthetic */ void m304lambda$onCreateView$2$comexampleisfragmentsFourthFragment(View view) {
        AccountManagerMVPActivity.startActivity(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onCreateView$3$com-example-is-fragments-FourthFragment  reason: not valid java name */
    public /* synthetic */ void m305lambda$onCreateView$3$comexampleisfragmentsFourthFragment(View view) {
        SettingActivity.startActivity(getActivity());
    }

    private void setHeadData() {
        if (getActivity() == null) {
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
        this.myisWeb.onResume();
        this.myisWeb.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.myisWeb.onPause();
        this.myisWeb.pauseTimers();
        super.onPause();
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            String navicolor = this.loginInfo.getNavicolor();
            if (navicolor != null && navicolor.contains("0x")) {
                navicolor.replace("0x", "#");
            } else {
                this.linearLayout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
            }
            if (getActivity() != null && (getActivity() instanceof TabActivity)) {
                ((TabActivity) getActivity()).changeTabColor();
            }
        }
        super.onHiddenChanged(z);
    }

    public void onDestroyView() {
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
        super.onDestroyView();
    }
}