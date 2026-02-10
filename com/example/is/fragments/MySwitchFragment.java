package com.example.is.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.xckj.base.base.BaseFragmentSimple;

public class MySwitchFragment extends BaseFragmentSimple {
    private View view;
    private ISWebView web;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = layoutInflater.inflate(R.layout.fragment_student, viewGroup, false);
        initdata();
        this.web.addJavascriptInterface(new WebviewInterfaceUtil(getActivity(), this.web, 0), "isphone");
        String schoolIp = ((ISApplication) getActivity().getApplication()).getLoginInfo().getSchoolIp();
        String string = getString(R.string.myis_viewname_select);
        this.web.loadUrl(WebUrlParamUtil.generateUrlWithViewname(getActivity(), schoolIp, string) + "&type=2");
        this.web.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.MySwitchFragment.1
        });
        this.web.setWebChromeClient(new ISWebChromeClient());
        return this.view;
    }

    public void initdata() {
        this.web = (ISWebView) this.view.findViewById(R.id.webview);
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
}