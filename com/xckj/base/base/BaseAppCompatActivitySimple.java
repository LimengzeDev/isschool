package com.xckj.base.base;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.appcompat.app.AppCompatActivity;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISSPConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.Locale;

public abstract class BaseAppCompatActivitySimple extends AppCompatActivity {
    protected ProgressDialog progressDialog;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = resources.getConfiguration();
            configuration.fontScale = 1.0f;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        changeAppLanguage();
        ActivityController.addActivity(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super.onDestroy();
        ActivityController.finishSingleActivity(this);
    }

    protected void onResume() {
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void changeAppLanguage() {
        Locale locale;
        String valueOf = String.valueOf(SPUtils.get(this, ISSPConstant.SP_LANGUAGE_STATE, ""));
        if (valueOf == null || "".equals(valueOf)) {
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
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseAppCompatActivitySimple.1
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseAppCompatActivitySimple.this, str);
            }
        });
    }

    public void showToastMsg(final int i) {
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseAppCompatActivitySimple.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast((Context) BaseAppCompatActivitySimple.this, i);
            }
        });
    }

    public void showLoading(final int i, final boolean z) {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseAppCompatActivitySimple.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAppCompatActivitySimple.this.progressDialog == null) {
                    BaseAppCompatActivitySimple.this.progressDialog = new ProgressDialog(BaseAppCompatActivitySimple.this, 3);
                }
                BaseAppCompatActivitySimple.this.progressDialog.setMessage(BaseAppCompatActivitySimple.this.getString(i));
                BaseAppCompatActivitySimple.this.progressDialog.setCancelable(z);
                BaseAppCompatActivitySimple.this.progressDialog.show();
            }
        });
    }

    public void hideLoading() {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseAppCompatActivitySimple.4
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAppCompatActivitySimple.this.progressDialog != null) {
                    BaseAppCompatActivitySimple.this.progressDialog.dismiss();
                }
            }
        });
    }
}