package com.xckj.base.base;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISSPConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseView;
import java.util.Locale;

public abstract class BaseMVPWithTwoPresenterActivity<V1 extends IBaseView, P1 extends BasePresenter<V1>, V2 extends IBaseView, P2 extends BasePresenter<V2>> extends Activity {
    protected P1 p1;
    protected P2 p2;
    protected ProgressDialog progressDialog;

    public abstract P1 createPresenter1();

    public abstract P2 createPresenter2();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null && resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = resources.getConfiguration();
            configuration.fontScale = 1.0f;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        changeAppLanguage();
        P1 createPresenter1 = createPresenter1();
        this.p1 = createPresenter1;
        IBaseView iBaseView = (IBaseView) this;
        createPresenter1.attachView(iBaseView);
        P2 createPresenter2 = createPresenter2();
        this.p2 = createPresenter2;
        createPresenter2.attachView(iBaseView);
        ActivityController.addActivity(this);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.p1.detachView();
        this.p2.detachView();
        ActivityController.finishSingleActivity(this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    private void changeAppLanguage() {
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
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPWithTwoPresenterActivity.1
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast(BaseMVPWithTwoPresenterActivity.this, str);
            }
        });
    }

    public void showToastMsg(final int i) {
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPWithTwoPresenterActivity.2
            @Override // java.lang.Runnable
            public void run() {
                ToastUtil.showToast(BaseMVPWithTwoPresenterActivity.this, i);
            }
        });
    }

    public void showLoading(final int i, final boolean z) {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPWithTwoPresenterActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseMVPWithTwoPresenterActivity.this.progressDialog == null) {
                    BaseMVPWithTwoPresenterActivity.this.progressDialog = new ProgressDialog(BaseMVPWithTwoPresenterActivity.this, 3);
                }
                BaseMVPWithTwoPresenterActivity.this.progressDialog.setMessage(BaseMVPWithTwoPresenterActivity.this.getString(i));
                BaseMVPWithTwoPresenterActivity.this.progressDialog.setCancelable(z);
                BaseMVPWithTwoPresenterActivity.this.progressDialog.show();
            }
        });
    }

    public void hideLoading() {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.xckj.base.base.BaseMVPWithTwoPresenterActivity.4
            @Override // java.lang.Runnable
            public void run() {
                if (BaseMVPWithTwoPresenterActivity.this.progressDialog != null) {
                    BaseMVPWithTwoPresenterActivity.this.progressDialog.dismiss();
                }
            }
        });
    }
}