package com.example.is.activities.tool;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.BindWXWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class BindWXWebviewActivity extends BaseActivitySimple {
    private static final String INTENT_KEY_PARAM = "param";
    private static final String INTENT_KEY_PARTURL = "parturl";
    private static final String INTENT_KEY_URL = "url";
    public static Bitmap bitmap;
    private Button attentionBtn;
    private ImageButton backBtn;
    private String intentParam;
    private String intentParturl;
    private String intentUrl;
    private RelativeLayout layout;
    public ISWebView mWebView;
    private String navicolor;
    ProgressBar progressBar;
    private String schoolID;
    private String schoolIP;
    SlowlyProgressBarUtil slowlyProgressBar;
    private IconFontTextView titleClose;
    private TextView titleView;
    private String userID;
    private String webviewUrl;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.webview_attention);
        findViews();
        initData(bundle);
        initViews();
        setListener();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        if (intent != null) {
            this.intentParam = changeText(intent.getStringExtra(INTENT_KEY_PARAM));
            this.intentUrl = changeText(intent.getStringExtra("url"));
            this.intentParturl = changeText(intent.getStringExtra(INTENT_KEY_PARTURL));
        }
        if (!IsStringUtil.isEmpty(this.intentUrl)) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithUrl(this, this.intentUrl) + this.intentParam + "&type=";
        } else if (!IsStringUtil.isEmpty(this.intentParturl)) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithParurl(this, this.schoolIP, this.intentParturl) + this.intentParam + "&type=";
        }
        this.mWebView.loadUrl(this.webviewUrl);
        super.onNewIntent(intent);
    }

    private void findViews() {
        this.titleView = (TextView) findViewById(2131362902);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.titleClose = findViewById(R.id.titleClose);
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.mWebView = (ISWebView) findViewById(R.id.is_webview);
        this.attentionBtn = (Button) findViewById(R.id.attentionBtn);
        this.progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        if (bundle != null) {
            this.intentParam = changeText(bundle.getString(INTENT_KEY_PARAM));
            this.intentUrl = changeText(bundle.getString("url"));
            this.intentParturl = changeText(bundle.getString(INTENT_KEY_PARTURL));
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.intentParam = changeText(intent.getStringExtra(INTENT_KEY_PARAM));
            this.intentUrl = changeText(intent.getStringExtra("url"));
            this.intentParturl = changeText(intent.getStringExtra(INTENT_KEY_PARTURL));
        }
    }

    private String changeText(Object obj) {
        return obj != null ? obj.toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        StatusBarUtil.initSystemBar(this, this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        this.titleClose.setVisibility(0);
        this.mWebView.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.activities.tool.BindWXWebviewActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                if (BindWXWebviewActivity.this.slowlyProgressBar != null) {
                    BindWXWebviewActivity.this.slowlyProgressBar.destroy();
                    BindWXWebviewActivity.this.slowlyProgressBar = null;
                    BindWXWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(BindWXWebviewActivity.this.progressBar, BindWXWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                return super.shouldOverrideUrlLoading(webView, str2);
            }
        });
        this.mWebView.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.tool.BindWXWebviewActivity.2
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str2) {
                if (str2 != null && !str2.contains("view?") && !webView.getUrl().contains(str2)) {
                    BindWXWebviewActivity.this.titleView.setText(str2);
                }
                super.onReceivedTitle(webView, str2);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    BindWXWebviewActivity.this.progressBar.setVisibility(8);
                }
                if (BindWXWebviewActivity.this.slowlyProgressBar == null) {
                    BindWXWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(BindWXWebviewActivity.this.progressBar, BindWXWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                BindWXWebviewActivity.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }
        });
        if (!IsStringUtil.isEmpty(this.intentUrl)) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithUrl(this, this.intentUrl) + this.intentParam + "&type=";
        } else if (!IsStringUtil.isEmpty(this.intentParturl)) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithParurl(this, this.schoolIP, this.intentParturl) + this.intentParam + "&type=";
        }
        Log.e("guggle", "webviewUrl:" + this.webviewUrl);
        this.mWebView.loadUrl(this.webviewUrl);
    }

    private void setListener() {
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindWXWebviewActivity.this.m161lambda$setListener$0$comexampleisactivitiestoolBindWXWebviewActivity(view);
            }
        });
        this.titleClose.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindWXWebviewActivity.this.m162lambda$setListener$1$comexampleisactivitiestoolBindWXWebviewActivity(view);
            }
        });
        this.attentionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BindWXWebviewActivity.this.m163lambda$setListener$2$comexampleisactivitiestoolBindWXWebviewActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$0$com-example-is-activities-tool-BindWXWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m161lambda$setListener$0$comexampleisactivitiestoolBindWXWebviewActivity(View view) {
        webviewback();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$1$com-example-is-activities-tool-BindWXWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m162lambda$setListener$1$comexampleisactivitiestoolBindWXWebviewActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$2$com-example-is-activities-tool-BindWXWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m163lambda$setListener$2$comexampleisactivitiestoolBindWXWebviewActivity(View view) {
        showLoading(R.string.alert_get_qr_code, true);
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_binding_weixin), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.tool.BindWXWebviewActivity.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                BindWXWebviewActivity.this.downloadImg(((BindImgBean) new Gson().fromJson(str, BindImgBean.class)).getFilepath());
            }

            public void onFail(String str, String str2) {
                BindWXWebviewActivity.this.hideLoading();
                BindWXWebviewActivity.this.showToastMsg(str);
            }

            public void onFail(int i, String str) {
                BindWXWebviewActivity.this.hideLoading();
                BindWXWebviewActivity.this.showToastMsg(i);
            }
        }, new Object[0]);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_PARAM, BaseStringUtil.getUnNullString(this.intentParam));
        bundle.putString("url", BaseStringUtil.getUnNullString(this.intentUrl));
        bundle.putString(INTENT_KEY_PARTURL, BaseStringUtil.getUnNullString(this.intentParturl));
        super.onSaveInstanceState(bundle);
    }

    public void setOrientation(String str) {
        if ("0".equals(str) && getRequestedOrientation() != 0) {
            setRequestedOrientation(0);
        } else {
            setRequestedOrientation(1);
        }
    }

    public void webviewback() {
        if (this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            finish();
        }
    }

    protected void onResume() {
        this.mWebView.onResume();
        this.mWebView.resumeTimers();
        super.onResume();
    }

    protected void onPause() {
        this.mWebView.onPause();
        this.mWebView.pauseTimers();
        super.onPause();
    }

    protected void onDestroy() {
        super.onDestroy();
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.mWebView.canGoBack()) {
            webviewback();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void downloadImg(String str) {
        if (IsStringUtil.isEmpty(str)) {
            hideLoading();
        } else if (Build.VERSION.SDK_INT >= 30) {
            startDownload(str);
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821576), new AnonymousClass4(str), (ISAlertDialog.OnClickListener) null);
        } else {
            startDownload(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.BindWXWebviewActivity$4  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass4 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$imageUrl;

        AnonymousClass4(String str) {
            this.val$imageUrl = str;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request permission = AndPermission.with(BindWXWebviewActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            final String str = this.val$imageUrl;
            permission.onGranted(new Action() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$4$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    BindWXWebviewActivity.AnonymousClass4.this.m164lambda$OnClick$0$comexampleisactivitiestoolBindWXWebviewActivity$4(str, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$4$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    BindWXWebviewActivity.AnonymousClass4.this.m165lambda$OnClick$3$comexampleisactivitiestoolBindWXWebviewActivity$4(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-BindWXWebviewActivity$4  reason: not valid java name */
        public /* synthetic */ void m164lambda$OnClick$0$comexampleisactivitiestoolBindWXWebviewActivity$4(String str, List list) {
            BindWXWebviewActivity.this.startDownload(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-activities-tool-BindWXWebviewActivity$4  reason: not valid java name */
        public /* synthetic */ void m165lambda$OnClick$3$comexampleisactivitiestoolBindWXWebviewActivity$4(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(BindWXWebviewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(BindWXWebviewActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(BindWXWebviewActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(BindWXWebviewActivity.this.getString(2131821568));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$4$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        BindWXWebviewActivity.AnonymousClass4.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.BindWXWebviewActivity$4$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        BindWXWebviewActivity.AnonymousClass4.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(BindWXWebviewActivity.this, 2131821568);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$2(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startDownload(String str) {
        final String str2 = Environment.getExternalStorageDirectory() + "/DCIM/Camera/" + this.schoolID + "_" + this.userID + "-" + new SimpleDateFormat("yyyyMMddHHmmSS").format(new Date()) + ".jpg";
        ISHttpUtils.download(str, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.activities.tool.BindWXWebviewActivity.5
            public void onProgress(double d) {
            }

            public void onSuccess(File file) {
                FileUtils.saveImageToGallery2(BindWXWebviewActivity.this, CompressImageUtil.byteToBitmap(FileUtils.readFile2byte(file)), str2);
                new MediaScanUtil(BindWXWebviewActivity.this, new File(str2));
                BindWXWebviewActivity.this.startWXScan();
            }

            public void onFail(String str3, String str4) {
                BindWXWebviewActivity.this.showToastMsg(str3);
            }

            public void onFail(int i, String str3) {
                BindWXWebviewActivity.this.showToastMsg(i);
            }

            public void onFinish() {
                BindWXWebviewActivity.this.hideLoading();
            }

            public void onCancelled() {
                BindWXWebviewActivity.this.hideLoading();
                BindWXWebviewActivity.this.showToastMsg(2131821469);
            }
        }, getExternalFilesDir("/DCIM/Camera/").getAbsolutePath() + this.schoolID + "_" + this.userID + "-" + new SimpleDateFormat("yyyyMMddHHmmSS").format(new Date()) + ".jpg", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startWXScan() {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
            intent.putExtra("LauncherUI.From.Scaner.Shortcut", true);
            intent.setFlags(335544320);
            intent.setAction("android.intent.action.VIEW");
            if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                startActivity(intent);
            } else {
                showToastMsg(2131820715);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void startActivityWithUrl(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, BindWXWebviewActivity.class);
        if (str != null) {
            intent.putExtra("url", str);
        } else {
            intent.putExtra("url", "");
        }
        if (str2 != null) {
            if (str2.startsWith(a.b)) {
                intent.putExtra(INTENT_KEY_PARAM, str2);
            } else {
                intent.putExtra(INTENT_KEY_PARAM, a.b + str2);
            }
        } else {
            intent.putExtra(INTENT_KEY_PARAM, "");
        }
        activity.startActivityForResult(intent, 12486);
    }
}