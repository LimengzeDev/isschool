package com.xckj.base.base;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.fragment.app.Fragment;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISSPConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.Locale;

public abstract class BaseFragmentSimple extends Fragment {
    protected ProgressDialog progressDialog;

    public void onCreate(Bundle bundle) {
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = resources.getConfiguration();
            configuration.fontScale = 1.0f;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        changeAppLanguage();
        super.onCreate(bundle);
    }

    public void changeAppLanguage() {
        String valueOf;
        Locale locale;
        if (!isAdded() || getActivity() == null || (valueOf = String.valueOf(SPUtils.get(getActivity(), ISSPConstant.SP_LANGUAGE_STATE, ""))) == null || "".equals(valueOf)) {
            return;
        }
        valueOf.hashCode();
        char c = 65535;
        switch (valueOf.hashCode()) {
            case -704712386:
                if (valueOf.equals(ISConstant.LANGUAGE_STATE_SIMPLIFIED_CHINESE)) {
                    c = 0;
                    break;
                }
                break;
            case -704711850:
                if (valueOf.equals(ISConstant.LANGUAGE_STATE_TRADITIONAL_CHINESE)) {
                    c = 1;
                    break;
                }
                break;
            case 3241:
                if (valueOf.equals(ISConstant.LANGUAGE_STATE_ENGLISH)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                locale = Locale.SIMPLIFIED_CHINESE;
                break;
            case 1:
                locale = Locale.TRADITIONAL_CHINESE;
                break;
            case 2:
                locale = Locale.ENGLISH;
                break;
            default:
                locale = Locale.getDefault();
                break;
        }
        Resources resources = getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        resources.updateConfiguration(configuration, displayMetrics);
    }

    public void showToastMsg(final String str) {
        if (!isAdded() || getActivity() == null || IsStringUtil.isEmpty(str)) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseFragmentSimple.1
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseFragmentSimple.this.getActivity(), str);
            }
        });
    }

    public void showToastMsg(final int i) {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseFragmentSimple.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseFragmentSimple.this.getActivity(), i);
            }
        });
    }

    public void showLoading(final int i, final boolean z) {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseFragmentSimple.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseFragmentSimple.this.progressDialog == null) {
                    BaseFragmentSimple.this.progressDialog = new ProgressDialog(BaseFragmentSimple.this.getActivity());
                }
                BaseFragmentSimple.this.progressDialog.setMessage(BaseFragmentSimple.this.getString(i));
                BaseFragmentSimple.this.progressDialog.setCancelable(z);
                BaseFragmentSimple.this.progressDialog.show();
            }
        });
    }

    public void hideLoading() {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseFragmentSimple.4
            @Override // java.lang.Runnable
            public void run() {
                if (BaseFragmentSimple.this.progressDialog == null || BaseFragmentSimple.this.getActivity() == null || BaseFragmentSimple.this.getActivity().isFinishing()) {
                    return;
                }
                BaseFragmentSimple.this.progressDialog.dismiss();
            }
        });
    }
}