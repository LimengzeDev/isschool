package com.example.is.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISNormalWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseFragmentSimple;
import java.util.Random;

public class SettingFragmentWebview extends BaseFragmentSimple {
    private String err_url = "file:///android_asset/error.html";
    private String schoolID;
    private String schoolIP;
    private ISWebView settingWeb;
    private TextView titles;
    private String userID;
    private int value;
    private String version;
    private String viewName;
    private String webviewUrl;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.settings_layout_main, viewGroup, false);
        this.titles = (TextView) inflate.findViewById(2131362902);
        this.settingWeb = (ISWebView) inflate.findViewById(R.id.home_webview);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(2131362912);
        ImageButton imageButton = (ImageButton) inflate.findViewById(2131362903);
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        StatusBarUtil.initSystemBar(getActivity(), linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            linearLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.SettingFragmentWebview.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SettingFragmentWebview.this.getActivity().finish();
            }
        });
        this.settingWeb.setFocusable(true);
        this.settingWeb.setFocusableInTouchMode(true);
        this.viewName = getString(R.string.myis_viewname_mycenter);
        this.value = new Random().nextInt(899999) + 100000;
        PackageInfo packageInfo = getPackageInfo(getActivity());
        if (packageInfo != null) {
            this.version = packageInfo.versionName;
        } else {
            this.version = "";
        }
        String generateUrlWithViewname = WebUrlParamUtil.generateUrlWithViewname(getActivity(), this.schoolIP, this.viewName);
        this.webviewUrl = generateUrlWithViewname;
        this.settingWeb.loadUrl(generateUrlWithViewname);
        this.settingWeb.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.SettingFragmentWebview.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                Intent intent = new Intent(SettingFragmentWebview.this.getActivity(), ISNormalWebviewActivity.class);
                intent.putExtra("url", str);
                SettingFragmentWebview.this.startActivity(intent);
                return true;
            }
        });
        this.settingWeb.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.fragments.SettingFragmentWebview.3
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                if (str != null && !str.contains("view?") && !webView.getUrl().contains(str)) {
                    SettingFragmentWebview.this.titles.setText(str);
                }
                super.onReceivedTitle(webView, str);
            }
        });
        return inflate;
    }

    private static PackageInfo getPackageInfo(Context context) {
        PackageInfo packageInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            synchronized (context.getApplicationContext()) {
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 16384);
            }
            return packageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void onResume() {
        this.settingWeb.onResume();
        this.settingWeb.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.settingWeb.onPause();
        this.settingWeb.pauseTimers();
        super.onPause();
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            this.value = new Random().nextInt(899999) + 100000;
            String generateUrlWithViewname = WebUrlParamUtil.generateUrlWithViewname(getActivity(), this.schoolIP, this.viewName);
            this.webviewUrl = generateUrlWithViewname;
            this.settingWeb.loadUrl(generateUrlWithViewname);
            Log.e("随机数", "***onHiddenChanged" + this.webviewUrl);
        }
        super.onHiddenChanged(z);
    }
}