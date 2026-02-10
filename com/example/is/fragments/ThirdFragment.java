package com.example.is.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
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
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ThirdFragment extends BaseFragmentSimple {
    public static ValueCallback mUploadMessage;
    private View.OnKeyListener backlistener;
    private String geturl;
    private boolean isPhotoPopuShow;
    private View.OnClickListener itemsOnClicks;
    private LinearLayout linearLayout;
    private String localTempImgFileName;
    private LoginResultInfoBean loginInfo;
    private PopupPhotoUtil menuWindow;
    private ISWebView message_news;
    private boolean need_pause;
    private PopupWindow.OnDismissListener photoPopuDismissListener;
    private ProgressBar progressBar;
    private ISSwipeRefreshLayout refreshView;
    private String schoolID;
    private String schoolIP;
    private SlowlyProgressBarUtil slowlyProgressBar;
    private ImageButton titleback;
    private TextView titles;
    private String url_new;
    private String userID;
    private View view;
    private String viewName;
    private String webviewUrl;
    private final int PHOTO = 1;
    private final int TAKE_PICTURE = 0;
    public Map<String, String> webViewHead = new HashMap();
    private String err_url = "file:///android_asset/error.html";
    private String localTempImgDir = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";

    public ThirdFragment() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        this.localTempImgFileName = sb.toString();
        this.itemsOnClicks = new AnonymousClass6();
        this.photoPopuDismissListener = new PopupWindow.OnDismissListener() { // from class: com.example.is.fragments.ThirdFragment.7
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (ThirdFragment.mUploadMessage == null || ThirdFragment.this.isPhotoPopuShow) {
                    return;
                }
                ThirdFragment.mUploadMessage.onReceiveValue(null);
                ThirdFragment.mUploadMessage = null;
            }
        };
        this.backlistener = new View.OnKeyListener() { // from class: com.example.is.fragments.ThirdFragment.8
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0 && i == 4 && ThirdFragment.this.message_news.canGoBack()) {
                    if (!ThirdFragment.this.need_pause) {
                        ThirdFragment.this.message_news.goBack();
                        return true;
                    }
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.setFlags(268435456);
                    intent.addCategory("android.intent.category.HOME");
                    if (ThirdFragment.this.getActivity() != null && AppInfoUtil.isIntentAvaileble(ThirdFragment.this.getActivity(), intent)) {
                        ThirdFragment.this.startActivity(intent);
                        return true;
                    }
                    ToastUtil.showToast(ThirdFragment.this.getActivity(), 2131820715);
                    return true;
                }
                return false;
            }
        };
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = layoutInflater.inflate(R.layout.message_select, viewGroup, false);
        initdate();
        this.titleback.setVisibility(4);
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.ThirdFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ThirdFragment.this.message_news.canGoBack()) {
                    ThirdFragment.this.message_news.goBack();
                }
            }
        });
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = this.loginInfo.getSchoolIp();
        this.schoolID = this.loginInfo.getSchoolID();
        this.userID = this.loginInfo.getUserID();
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
        }
        if (getActivity() != null && (getActivity() instanceof TabActivity)) {
            ((TabActivity) getActivity()).changeTabColor();
        }
        this.message_news = (ISWebView) this.view.findViewById(R.id.message_news);
        this.progressBar = (ProgressBar) this.view.findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        this.message_news.setFocusable(true);
        this.message_news.setFocusableInTouchMode(true);
        this.viewName = getString(R.string.myis_viewname_message);
        this.webviewUrl = WebUrlParamUtil.getQuanInfoParam(getActivity(), WebUrlParamUtil.generateUrlWithViewname(getActivity(), this.schoolIP, this.viewName));
        setHeadData();
        this.message_news.loadUrl(this.webviewUrl, this.webViewHead);
        this.message_news.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.fragments.ThirdFragment.2
            boolean isloading;

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                webView.loadUrl(ThirdFragment.this.err_url + "?url_new=" + ThirdFragment.this.url_new);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (ThirdFragment.this.slowlyProgressBar != null) {
                    ThirdFragment.this.slowlyProgressBar.destroy();
                    ThirdFragment.this.slowlyProgressBar = null;
                    ThirdFragment thirdFragment = ThirdFragment.this;
                    thirdFragment.slowlyProgressBar = new SlowlyProgressBarUtil(thirdFragment.progressBar, ThirdFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.isloading = true;
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (this.isloading) {
                    this.isloading = false;
                    ThirdFragment.this.refreshView.setRefreshing(false);
                    if (webView.getTitle() == null || webView.getTitle().contains("view?")) {
                        ThirdFragment.this.titles.setText("");
                    } else {
                        ThirdFragment.this.titles.setText(webView.getTitle());
                    }
                    if (webView.getUrl() != null) {
                        if (!webView.getUrl().contains("&random=")) {
                            if (webView.getUrl().equals(ThirdFragment.this.webviewUrl) || webView.getUrl().equals(ThirdFragment.this.err_url) || webView.getUrl().equals("")) {
                                ThirdFragment.this.titleback.setVisibility(4);
                                ThirdFragment.this.need_pause = true;
                            } else {
                                ThirdFragment.this.titleback.setVisibility(0);
                                ThirdFragment.this.need_pause = false;
                            }
                        } else {
                            ThirdFragment.this.geturl = webView.getUrl().substring(0, webView.getUrl().lastIndexOf("&random="));
                            ThirdFragment thirdFragment = ThirdFragment.this;
                            thirdFragment.url_new = thirdFragment.webviewUrl.substring(0, ThirdFragment.this.webviewUrl.lastIndexOf("&random="));
                            if (ThirdFragment.this.geturl.equals(ThirdFragment.this.url_new) || webView.getUrl().equals(ThirdFragment.this.err_url) || webView.getUrl().equals("")) {
                                ThirdFragment.this.titleback.setVisibility(4);
                                ThirdFragment.this.need_pause = true;
                            } else {
                                ThirdFragment.this.titleback.setVisibility(0);
                                ThirdFragment.this.need_pause = false;
                            }
                        }
                    }
                    super.onPageFinished(webView, str);
                }
            }
        });
        this.message_news.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.fragments.ThirdFragment.3
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                if (str != null && !str.contains("view?") && !webView.getUrl().contains(str)) {
                    ThirdFragment.this.titles.setText(str);
                }
                super.onReceivedTitle(webView, str);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (!ThirdFragment.this.isAdded() || ThirdFragment.this.getActivity() == null || ThirdFragment.this.getActivity().isFinishing()) {
                    return;
                }
                if (i >= 100) {
                    ThirdFragment.this.progressBar.setVisibility(8);
                }
                if (ThirdFragment.this.slowlyProgressBar == null) {
                    ThirdFragment.this.slowlyProgressBar = new SlowlyProgressBarUtil(ThirdFragment.this.progressBar, ThirdFragment.this.getActivity().getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                ThirdFragment.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                ThirdFragment.this.isPhotoPopuShow = false;
                ThirdFragment.mUploadMessage = valueCallback;
                if (IsStringUtil.isEmpty(str2) || !str2.equals("camera")) {
                    ThirdFragment.this.menuWindow = new PopupPhotoUtil(ThirdFragment.this.getActivity(), ThirdFragment.this.itemsOnClicks, ThirdFragment.this.photoPopuDismissListener, new String[]{str}, true, false);
                } else {
                    ThirdFragment.this.menuWindow = new PopupPhotoUtil(ThirdFragment.this.getActivity(), ThirdFragment.this.itemsOnClicks, ThirdFragment.this.photoPopuDismissListener, new String[]{str}, false, false);
                }
                ThirdFragment.this.menuWindow.showAtLocation(ThirdFragment.this.getActivity().findViewById(2131362902), 81, 0, 0);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                String[] acceptTypes = fileChooserParams.getAcceptTypes();
                ThirdFragment.this.isPhotoPopuShow = false;
                ThirdFragment.mUploadMessage = valueCallback;
                boolean z = fileChooserParams.getMode() == 1;
                if (fileChooserParams.isCaptureEnabled()) {
                    ThirdFragment.this.menuWindow = new PopupPhotoUtil(ThirdFragment.this.getActivity(), ThirdFragment.this.itemsOnClicks, ThirdFragment.this.photoPopuDismissListener, acceptTypes, false, z);
                } else {
                    ThirdFragment.this.menuWindow = new PopupPhotoUtil(ThirdFragment.this.getActivity(), ThirdFragment.this.itemsOnClicks, ThirdFragment.this.photoPopuDismissListener, acceptTypes, true, z);
                }
                ThirdFragment.this.menuWindow.showAtLocation(ThirdFragment.this.getActivity().findViewById(2131362902), 81, 0, 0);
                return true;
            }
        });
        this.message_news.setOnKeyListener(this.backlistener);
        return this.view;
    }

    private void initdate() {
        this.titles = (TextView) this.view.findViewById(2131362902);
        this.titleback = (ImageButton) this.view.findViewById(2131362903);
        this.linearLayout = (LinearLayout) this.view.findViewById(2131362912);
        ISSwipeRefreshLayout findViewById = this.view.findViewById(R.id.swipe_fresh);
        this.refreshView = findViewById;
        findViewById.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.ThirdFragment.4
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return ThirdFragment.this.message_news.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.ThirdFragment.5
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                String generateUrlWithViewname = WebUrlParamUtil.generateUrlWithViewname(ThirdFragment.this.getActivity(), ThirdFragment.this.schoolIP, ThirdFragment.this.viewName);
                ThirdFragment thirdFragment = ThirdFragment.this;
                thirdFragment.webviewUrl = WebUrlParamUtil.getQuanInfoParam(thirdFragment.getActivity(), generateUrlWithViewname);
                ThirdFragment.this.setHeadData();
                ThirdFragment.this.message_news.loadUrl(ThirdFragment.this.webviewUrl, ThirdFragment.this.webViewHead);
            }
        });
        if (getActivity() != null) {
            StatusBarUtil.initSystemBar(getActivity(), this.linearLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeadData() {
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
        this.message_news.onResume();
        this.message_news.resumeTimers();
        super.onResume();
    }

    public void onPause() {
        this.message_news.onPause();
        this.message_news.pauseTimers();
        super.onPause();
    }

    public void photo() {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File file = new File(this.localTempImgDir);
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

    /* renamed from: com.example.is.fragments.ThirdFragment$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass6 implements View.OnClickListener {
        AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == 2131361909) {
                ThirdFragment.this.menuWindow.dismiss();
            } else if (id == 2131361929) {
                ThirdFragment.this.isPhotoPopuShow = true;
                ThirdFragment.this.menuWindow.dismiss();
                Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                if (ThirdFragment.this.getActivity() != null && AppInfoUtil.isIntentAvaileble(ThirdFragment.this.getActivity(), intent)) {
                    ThirdFragment.this.startActivityForResult(intent, 0);
                } else {
                    ToastUtil.showToast(ThirdFragment.this.getActivity(), 2131820715);
                }
            } else if (id != 2131361945) {
            } else {
                ThirdFragment.this.isPhotoPopuShow = true;
                ThirdFragment.this.menuWindow.dismiss();
                if (ContextCompat.checkSelfPermission(ThirdFragment.this.getActivity(), "android.permission.CAMERA") != 0 || ContextCompat.checkSelfPermission(ThirdFragment.this.getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    PermissionDialog.showPermissionDialog(ThirdFragment.this.getActivity(), ThirdFragment.this.getString(2131821555), new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ThirdFragment.6.1
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                            AndPermission.with(ThirdFragment.this.getContext()).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.fragments.ThirdFragment.6.1.2
                                public void onAction(List<String> list) {
                                    ThirdFragment.this.photo();
                                }
                            }).onDenied(new Action() { // from class: com.example.is.fragments.ThirdFragment.6.1.1
                                public void onAction(List<String> list) {
                                    if (AndPermission.hasAlwaysDeniedPermission(ThirdFragment.this.getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                                        final SettingService permissionSetting = AndPermission.permissionSetting(ThirdFragment.this.getContext());
                                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ThirdFragment.this.getActivity(), 2131886361);
                                        iSAlertDialog2.setTitle(2131822020);
                                        iSAlertDialog2.setMessage(ThirdFragment.this.getActivity().getString(2131821555));
                                        iSAlertDialog2.setCancelable(false);
                                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ThirdFragment.6.1.1.1
                                            public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                iSAlertDialog3.dismiss();
                                                permissionSetting.execute();
                                            }
                                        });
                                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ThirdFragment.6.1.1.2
                                            public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                iSAlertDialog3.dismiss();
                                                permissionSetting.cancel();
                                            }
                                        });
                                        iSAlertDialog2.show();
                                    } else {
                                        ToastUtil.showToast(ThirdFragment.this.getContext(), 2131821555);
                                    }
                                    ThirdFragment.mUploadMessage.onReceiveValue(null);
                                    ThirdFragment.mUploadMessage = null;
                                }
                            }).start();
                        }
                    }, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ThirdFragment.6.2
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                            ThirdFragment.mUploadMessage.onReceiveValue(null);
                            ThirdFragment.mUploadMessage = null;
                        }
                    });
                } else {
                    ThirdFragment.this.photo();
                }
            }
        }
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
                String str = this.localTempImgDir + "/" + this.localTempImgFileName;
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

    public void onHiddenChanged(boolean z) {
        if (!z) {
            String navicolor = this.loginInfo.getNavicolor();
            if (navicolor != null && navicolor.contains("0x")) {
                navicolor.replace("0x", "#");
            } else {
                this.linearLayout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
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