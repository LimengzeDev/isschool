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
import com.xckj.base.base.BasePresenter;
import java.util.Locale;

public abstract class BaseMVPFragment<V, P extends BasePresenter<V>> extends Fragment {
    protected ProgressDialog baseProgressDialog;
    protected P p;

    public abstract P createPersenter();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = resources.getConfiguration();
            configuration.fontScale = 1.0f;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        changeAppLanguage();
        P createPersenter = createPersenter();
        this.p = createPersenter;
        createPersenter.attachView(this);
    }

    public void onDestroy() {
        super.onDestroy();
        this.p.detachView();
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
        if (IsStringUtil.isEmpty(str) || getActivity() == null || !isAdded()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPFragment.1
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseMVPFragment.this.getActivity(), str);
            }
        });
    }

    public void showToastMsg(final int i) {
        if (getActivity() == null || !isAdded()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPFragment.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseMVPFragment.this.getActivity(), i);
            }
        });
    }

    public void showLoading(final int i, final boolean z) {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPFragment.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseMVPFragment.this.baseProgressDialog == null) {
                    BaseMVPFragment.this.baseProgressDialog = new ProgressDialog(BaseMVPFragment.this.getActivity(), 3);
                }
                BaseMVPFragment.this.baseProgressDialog.setMessage(BaseMVPFragment.this.getString(i));
                BaseMVPFragment.this.baseProgressDialog.setCancelable(z);
                BaseMVPFragment.this.baseProgressDialog.show();
            }
        });
    }

    public void hideLoading() {
        if (!isAdded() || getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPFragment.4
            @Override // java.lang.Runnable
            public void run() {
                if (BaseMVPFragment.this.baseProgressDialog != null) {
                    BaseMVPFragment.this.baseProgressDialog.dismiss();
                }
            }
        });
    }
}