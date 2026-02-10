package com.example.is.fragments;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseFragmentSimple;
import com.xckj.webviewlibrary.utils.PopupPhotoUtil;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TutoringFragment extends BaseFragmentSimple {
    public static Bitmap bitmap;
    public static ValueCallback mUploadMessage;
    private String geturl;
    private boolean isPhotoPopuShow;
    private LinearLayout linearLayout;
    private LoginResultInfoBean loginInfo;
    private PopupPhotoUtil menuWindow;
    private ISWebView message_news;
    private boolean need_pause;
    private ProgressBar progressBar;
    private ISSwipeRefreshLayout refreshView;
    private SlowlyProgressBarUtil slowlyProgressBar;
    private ImageButton titleback;
    private TextView titles;
    private String url_new;
    private View view;
    private String webviewUrl;
    private final int PHOTO = 1;
    private final int TAKE_PICTURE = 0;
    private String err_url = "file:///android_asset/error.html";
    private String localTempImgDir = "/DCIM/Camera/";
    private String localTempImgFileName = System.currentTimeMillis() + ".jpg";
    private boolean fullScreenPlayFlag = false;
    private View myView = null;
    private LinearLayout linweb = null;
    private WebChromeClient.CustomViewCallback myCallBack = null;
    private View.OnClickListener itemsOnClicks = new AnonymousClass6();
    private PopupWindow.OnDismissListener photoPopuDismissListener = new PopupWindow.OnDismissListener() { // from class: com.example.is.fragments.TutoringFragment.7
        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (TutoringFragment.mUploadMessage == null || TutoringFragment.this.isPhotoPopuShow) {
                return;
            }
            TutoringFragment.mUploadMessage.onReceiveValue(null);
            TutoringFragment.mUploadMessage = null;
        }
    };
    private View.OnKeyListener backlistener = new View.OnKeyListener() { // from class: com.example.is.fragments.TutoringFragment.8
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0 && i == 4 && TutoringFragment.this.message_news.canGoBack()) {
                if (!TutoringFragment.this.need_pause) {
                    TutoringFragment.this.message_news.goBack();
                    return true;
                }
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.setFlags(268435456);
                intent.addCategory("android.intent.category.HOME");
                if (TutoringFragment.this.getActivity() != null && AppInfoUtil.isIntentAvaileble(TutoringFragment.this.getActivity(), intent)) {
                    TutoringFragment.this.startActivity(intent);
                    return true;
                }
                ToastUtil.showToast(TutoringFragment.this.getActivity(), 2131820715);
                return true;
            }
            return false;
        }
    };

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = layoutInflater.inflate(R.layout.message_select, viewGroup, false);
        initdate();
        this.titleback.setVisibility(4);
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.TutoringFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TutoringFragment.this.fullScreenPlayFlag) {
                    TutoringFragment.this.fullScreenPlayFlag = false;
                    TutoringFragment.this.getActivity().setRequestedOrientation(1);
                    if (TutoringFragment.this.myView == null) {
                        return;
                    }
                    TutoringFragment.this.linweb.removeView(TutoringFragment.this.myView);
                    TutoringFragment.this.myView = null;
                    TutoringFragment.this.linweb.addView(TutoringFragment.this.refreshView);
                    TutoringFragment.this.myCallBack.onCustomViewHidden();
                } else if (TutoringFragment.this.message_news.canGoBack()) {
                    TutoringFragment.this.message_news.goBack();
                }
            }
        });
        ISSwipeRefreshLayout findViewById = this.view.findViewById(R.id.swipe_fresh);
        this.refreshView = findViewById;
        findViewById.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.TutoringFragment.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return TutoringFragment.this.message_news.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.TutoringFragment.3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                TutoringFragment.this.message_news.loadUrl(TutoringFragment.this.webviewUrl);
            }
        });
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        String navicolor = loginInfo.getNavicolor();
        String schoolIp = this.loginInfo.getSchoolIp();
        if (getActivity() != null) {
            StatusBarUtil.initSystemBar(getActivity(), this.linearLayout);
        }
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
        }
        if (getActivity() != null && (getActivity() instanceof TabActivity)) {
            ((TabActivity) getActivity()).changeTabColor();
        }
        this.message_news = (ISWebView) this.view.findViewById(R.id.message_news);
        this.linweb = (LinearLayout) this.view.findViewById(R.id.layouts);
        ProgressBar progressBar = (ProgressBar) this.view.findViewById(R.id.pb_progress1);
        this.progressBar = progressBar;
        progressBar.setVisibility(0);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        this.message_news.setFocusable(true);
        this.message_news.setFocusableInTouchMode(true);
        this.message_news.setScrollBarStyle(0);
        this.message_news.setVerticalScrollBarEnabled(false);
        this.message_news.getSettings().setJavaScriptEnabled(true);
        this.message_news.addJavascriptInterface(new WebAppInterface(getActivity(), this.message_news), "isphone");
        String generateUrlWithViewname = WebUrlParamUtil.generateUrlWithViewname(getActivity(), schoolIp, getString(R.string.myis_viewname_tutoring));
        this.webviewUrl = generateUrlWithViewname;
        this.message_news.loadUrl(generateUrlWithViewname);
        this.message_news.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.TutoringFragment.4
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (TutoringFragment.this.slowlyProgressBar != null) {
                    TutoringFragment.this.slowlyProgressBar.destroy();
                    TutoringFragment.this.slowlyProgressBar = null;
                    TutoringFragment.this.slowlyProgressBar = new SlowlyProgressBarUtil(TutoringFragment.this.progressBar, TutoringFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                webView.loadUrl(TutoringFragment.this.err_url + "?url_new=" + TutoringFragment.this.url_new);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                TutoringFragment.this.refreshView.setRefreshing(false);
                Matcher matcher = Pattern.compile(".*\\d+.*").matcher(webView.getTitle());
                if (webView.getTitle() == null || matcher.matches()) {
                    TutoringFragment.this.titles.setText("");
                } else {
                    TutoringFragment.this.titles.setText(webView.getTitle());
                }
                if (webView.getUrl() != null) {
                    if (!webView.getUrl().contains("&random=")) {
                        if (webView.getUrl().equals(TutoringFragment.this.webviewUrl) || webView.getUrl().equals(TutoringFragment.this.err_url) || webView.getUrl().equals("")) {
                            TutoringFragment.this.titleback.setVisibility(4);
                            TutoringFragment.this.need_pause = true;
                            return;
                        }
                        TutoringFragment.this.titleback.setVisibility(0);
                        TutoringFragment.this.need_pause = false;
                        return;
                    }
                    TutoringFragment.this.geturl = webView.getUrl().substring(0, webView.getUrl().lastIndexOf("&random="));
                    TutoringFragment tutoringFragment = TutoringFragment.this;
                    tutoringFragment.url_new = tutoringFragment.webviewUrl.substring(0, TutoringFragment.this.webviewUrl.lastIndexOf("&random="));
                    if (TutoringFragment.this.geturl.equals(TutoringFragment.this.url_new) || webView.getUrl().equals(TutoringFragment.this.err_url) || webView.getUrl().equals("")) {
                        TutoringFragment.this.titleback.setVisibility(4);
                        TutoringFragment.this.need_pause = true;
                        return;
                    }
                    TutoringFragment.this.titleback.setVisibility(0);
                    TutoringFragment.this.need_pause = false;
                }
            }
        });
        this.message_news.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.fragments.TutoringFragment.5
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                if (str != null && !str.contains("view?") && !webView.getUrl().contains(str)) {
                    TutoringFragment.this.titles.setText(str);
                }
                super.onReceivedTitle(webView, str);
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                TutoringFragment.this.isPhotoPopuShow = false;
                TutoringFragment.mUploadMessage = valueCallback;
                if (IsStringUtil.isEmpty(str2) || !str2.equals("camera")) {
                    TutoringFragment.this.menuWindow = new PopupPhotoUtil(TutoringFragment.this.getActivity(), TutoringFragment.this.itemsOnClicks, TutoringFragment.this.photoPopuDismissListener, new String[]{str}, true, false);
                } else {
                    TutoringFragment.this.menuWindow = new PopupPhotoUtil(TutoringFragment.this.getActivity(), TutoringFragment.this.itemsOnClicks, TutoringFragment.this.photoPopuDismissListener, new String[]{str}, false, false);
                }
                TutoringFragment.this.menuWindow.showAtLocation(TutoringFragment.this.getActivity().findViewById(2131362902), 81, 0, 0);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                String[] acceptTypes = fileChooserParams.getAcceptTypes();
                TutoringFragment.this.isPhotoPopuShow = false;
                TutoringFragment.mUploadMessage = valueCallback;
                boolean z = fileChooserParams.getMode() == 1;
                if (fileChooserParams.isCaptureEnabled()) {
                    TutoringFragment.this.menuWindow = new PopupPhotoUtil(TutoringFragment.this.getActivity(), TutoringFragment.this.itemsOnClicks, TutoringFragment.this.photoPopuDismissListener, acceptTypes, false, z);
                } else {
                    TutoringFragment.this.menuWindow = new PopupPhotoUtil(TutoringFragment.this.getActivity(), TutoringFragment.this.itemsOnClicks, TutoringFragment.this.photoPopuDismissListener, acceptTypes, true, z);
                }
                TutoringFragment.this.menuWindow.showAtLocation(TutoringFragment.this.getActivity().findViewById(2131362902), 81, 0, 0);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    TutoringFragment.this.progressBar.setVisibility(8);
                }
                if (TutoringFragment.this.slowlyProgressBar == null) {
                    TutoringFragment.this.slowlyProgressBar = new SlowlyProgressBarUtil(TutoringFragment.this.progressBar, TutoringFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                TutoringFragment.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                try {
                    TutoringFragment.this.fullScreenPlayFlag = true;
                    TutoringFragment.this.getActivity().setRequestedOrientation(0);
                    if (TutoringFragment.this.myView == null) {
                        TutoringFragment.this.linweb.removeView(TutoringFragment.this.refreshView);
                        TutoringFragment.this.linweb.addView(view);
                        TutoringFragment.this.myView = view;
                        TutoringFragment.this.myCallBack = customViewCallback;
                        return;
                    }
                    customViewCallback.onCustomViewHidden();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                try {
                    TutoringFragment.this.fullScreenPlayFlag = false;
                    TutoringFragment.this.getActivity().setRequestedOrientation(1);
                    if (TutoringFragment.this.myView == null) {
                        return;
                    }
                    TutoringFragment.this.linweb.removeView(TutoringFragment.this.myView);
                    TutoringFragment.this.myView = null;
                    TutoringFragment.this.linweb.addView(TutoringFragment.this.refreshView);
                    TutoringFragment.this.myCallBack.onCustomViewHidden();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.message_news.setOnKeyListener(this.backlistener);
        return this.view;
    }

    public void onResume() {
        this.message_news.onResume();
        this.message_news.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.message_news.onPause();
        this.message_news.pauseTimers();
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

    private void initdate() {
        this.titles = (TextView) this.view.findViewById(2131362902);
        this.titleback = (ImageButton) this.view.findViewById(2131362903);
        this.linearLayout = (LinearLayout) this.view.findViewById(2131362912);
    }

    public void photo() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                File file = new File(Environment.getExternalStorageDirectory() + "/" + this.localTempImgDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                Uri fileUri = FileUtils.getFileUri(getContext(), new File(file, this.localTempImgFileName));
                intent.putExtra("orientation", 0);
                intent.putExtra("output", fileUri);
                if (getActivity() != null && AppInfoUtil.isIntentAvaileble(getActivity(), intent)) {
                    startActivityForResult(intent, 1);
                    return;
                } else {
                    ToastUtil.showToast(getActivity(), 2131820715);
                    return;
                }
            } catch (ActivityNotFoundException unused) {
                ToastUtil.showToast(getActivity(), (int) R.string.toast_not_mulv);
                return;
            }
        }
        ToastUtil.showToast(getActivity(), (int) R.string.toast_not_neicun);
    }

    /* renamed from: com.example.is.fragments.TutoringFragment$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass6 implements View.OnClickListener {
        AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == 2131361909) {
                TutoringFragment.this.menuWindow.dismiss();
            } else if (id == 2131361929) {
                TutoringFragment.this.isPhotoPopuShow = true;
                TutoringFragment.this.menuWindow.dismiss();
                Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                if (TutoringFragment.this.getActivity() != null && AppInfoUtil.isIntentAvaileble(TutoringFragment.this.getActivity(), intent)) {
                    TutoringFragment.this.startActivityForResult(intent, 0);
                } else {
                    ToastUtil.showToast(TutoringFragment.this.getActivity(), 2131820715);
                }
            } else if (id != 2131361945) {
            } else {
                TutoringFragment.this.isPhotoPopuShow = true;
                TutoringFragment.this.menuWindow.dismiss();
                if (ContextCompat.checkSelfPermission(TutoringFragment.this.getActivity(), "android.permission.CAMERA") != 0 || ContextCompat.checkSelfPermission(TutoringFragment.this.getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    PermissionDialog.showPermissionDialog(TutoringFragment.this.getActivity(), TutoringFragment.this.getString(2131821555), new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.TutoringFragment.6.1
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                            AndPermission.with(TutoringFragment.this.getContext()).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.fragments.TutoringFragment.6.1.2
                                public void onAction(List<String> list) {
                                    TutoringFragment.this.photo();
                                }
                            }).onDenied(new Action() { // from class: com.example.is.fragments.TutoringFragment.6.1.1
                                public void onAction(List<String> list) {
                                    if (AndPermission.hasAlwaysDeniedPermission(TutoringFragment.this.getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                                        final SettingService permissionSetting = AndPermission.permissionSetting(TutoringFragment.this.getContext());
                                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(TutoringFragment.this.getActivity(), 2131886361);
                                        iSAlertDialog2.setTitle(2131822020);
                                        iSAlertDialog2.setMessage(TutoringFragment.this.getActivity().getString(2131821555));
                                        iSAlertDialog2.setCancelable(false);
                                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.TutoringFragment.6.1.1.1
                                            public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                iSAlertDialog3.dismiss();
                                                permissionSetting.execute();
                                            }
                                        });
                                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.TutoringFragment.6.1.1.2
                                            public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                iSAlertDialog3.dismiss();
                                                permissionSetting.cancel();
                                            }
                                        });
                                        iSAlertDialog2.show();
                                    } else {
                                        ToastUtil.showToast(TutoringFragment.this.getContext(), 2131821555);
                                    }
                                    TutoringFragment.mUploadMessage.onReceiveValue(null);
                                    TutoringFragment.mUploadMessage = null;
                                }
                            }).start();
                        }
                    }, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.TutoringFragment.6.2
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                            TutoringFragment.mUploadMessage.onReceiveValue(null);
                            TutoringFragment.mUploadMessage = null;
                        }
                    });
                } else {
                    TutoringFragment.this.photo();
                }
            }
        }
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            this.message_news.loadUrl(this.webviewUrl);
            this.message_news.onResume();
            String navicolor = this.loginInfo.getNavicolor();
            if (navicolor != null && navicolor.contains("0x")) {
                navicolor.replace("0x", "#");
            } else {
                this.linearLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
            }
            if (getActivity() != null && (getActivity() instanceof TabActivity)) {
                ((TabActivity) getActivity()).changeTabColor();
            }
        } else {
            if (this.fullScreenPlayFlag) {
                this.fullScreenPlayFlag = false;
                getActivity().setRequestedOrientation(1);
                View view = this.myView;
                if (view == null) {
                    return;
                }
                this.linweb.removeView(view);
                this.myView = null;
                this.linweb.addView(this.refreshView);
                this.myCallBack.onCustomViewHidden();
            }
            this.message_news.onPause();
        }
        super.onHiddenChanged(z);
    }

    public void onDestroy() {
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
        super.onDestroy();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ValueCallback valueCallback;
        if (i == 0) {
            if (mUploadMessage == null) {
                return;
            }
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (data == null) {
                mUploadMessage.onReceiveValue(null);
            } else if ("file".equals(data.getScheme())) {
                Uri fileUri = FileUtils.getFileUri(getContext(), CompressImageUtil.rotateImage(data.getPath()));
                if (Build.VERSION.SDK_INT >= 21) {
                    mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                } else {
                    mUploadMessage.onReceiveValue(fileUri);
                }
            } else {
                Uri fileUri2 = FileUtils.getFileUri(getContext(), CompressImageUtil.rotateImage(CompressImageUtil.changeUriToPath(getActivity(), data)));
                if (Build.VERSION.SDK_INT >= 21) {
                    mUploadMessage.onReceiveValue(new Uri[]{fileUri2});
                } else {
                    mUploadMessage.onReceiveValue(fileUri2);
                }
            }
            mUploadMessage = null;
        } else if (i == 1 && (valueCallback = mUploadMessage) != null) {
            if (i2 == -1) {
                String str = Environment.getExternalStorageDirectory() + "/" + this.localTempImgDir + "/" + this.localTempImgFileName;
                new MediaScanUtil(getActivity(), new File(str));
                Uri fileUri3 = FileUtils.getFileUri(getContext(), CompressImageUtil.rotateImage(str));
                if (Build.VERSION.SDK_INT >= 21) {
                    mUploadMessage.onReceiveValue(new Uri[]{fileUri3});
                } else {
                    mUploadMessage.onReceiveValue(fileUri3);
                }
            } else {
                valueCallback.onReceiveValue(null);
            }
            mUploadMessage = null;
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class WebAppInterface extends WebviewInterfaceUtil {
        WebAppInterface(Activity activity, ISWebView iSWebView) {
            super(activity, iSWebView, TutoringFragment.this.titles.getId());
        }
    }
}