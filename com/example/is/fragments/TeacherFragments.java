package com.example.is.fragments;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.base.BaseFragmentSimple;

public class TeacherFragments extends BaseFragmentSimple {
    private View view;
    private ISWebView web;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = layoutInflater.inflate(R.layout.fragment_student, viewGroup, false);
        initdata();
        this.web.addJavascriptInterface(new WebviewInterfaceUtil(getActivity(), this.web, 0), "isphone");
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        String schoolID = loginInfo.getSchoolID();
        String userID = loginInfo.getUserID();
        String schoolIp = loginInfo.getSchoolIp();
        String encryptedPassword = loginInfo.getEncryptedPassword();
        String string = getString(R.string.myis_viewname_select);
        PackageInfo packageInfo = getPackageInfo(getActivity());
        String str = packageInfo != null ? packageInfo.versionName : "";
        this.web.loadUrl(schoolIp + "/phone/" + string + "?sl_id=" + schoolID + "&userid=" + userID + "&t=" + encryptedPassword + "&sys=android&version=" + str + "&type=0");
        this.web.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.TeacherFragments.1
        });
        this.web.setWebChromeClient(new ISWebChromeClient());
        return this.view;
    }

    public void onResume() {
        this.web.onResume();
        this.web.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.web.onPause();
        this.web.pauseTimers();
        super.onPause();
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

    public void initdata() {
        this.web = (ISWebView) this.view.findViewById(R.id.webview);
    }
}