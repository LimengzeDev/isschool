package com.example.is.utils.tool;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.local.JPushConstants;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.onekeyshare.ShareContentCustomizeCallback;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.alipay.sdk.util.i;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.coremedia.iso.boxes.UserBox;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.media.AudioPlayActivity;
import com.example.is.activities.media.AudioRecordActivity;
import com.example.is.activities.media.VideoPlayActivity;
import com.example.is.activities.media.VideoRecordActivity;
import com.example.is.activities.monitor.MonitorSchoolListActivity;
import com.example.is.activities.monitor.MultiChildMonitorListLibActivity;
import com.example.is.activities.monitor.NewMonitorListLibActivity;
import com.example.is.activities.monitor.NewMonitorPreviewLibActivity;
import com.example.is.activities.myis.BTActivity;
import com.example.is.activities.myis.ISFilePreviewWebviewActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.myis.ISLandscapeWebviewActivity;
import com.example.is.activities.myis.ISX5WebviewActivity;
import com.example.is.activities.myis.PhonePersonMVPActivity;
import com.example.is.activities.myis.SwitchActivity;
import com.example.is.activities.pay.PayAllActivity;
import com.example.is.activities.pay.PayGoneActivity;
import com.example.is.activities.pay.PayJifenActivity;
import com.example.is.activities.quan.QuanActivity;
import com.example.is.activities.quan.QuanConterActivity;
import com.example.is.activities.setting.ChangePsdActivity;
import com.example.is.activities.setting.ContactusActivity;
import com.example.is.activities.setting.SettingActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.activities.tool.ScanFaceActivity;
import com.example.is.activities.tool.TemperatureActivity;
import com.example.is.activities.tool.fence.HomeSchoolRouteListActivity;
import com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity;
import com.example.is.bean.jsonbean.LinkCardMessageJsonBean;
import com.example.is.bean.jsonbean.LinkMessageJsonBean;
import com.example.is.bean.jsonbean.MediaJsonBean;
import com.example.is.bean.jsonbean.SendYWMessageJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.QuanUser;
import com.example.is.service.ServiceHolder;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.AppUpdateUtil;
import com.example.is.utils.net.BlockAppUtil;
import com.example.is.utils.net.FindPackage;
import com.example.is.utils.net.RecordHttpMultipartPostUtil;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil;
import com.example.is.utils.thirdparty.zbar.lib.ScanQrcodeActivity;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.KeyboardUtil;
import com.example.is.utils.ui.badge.shortcutbadger.ShortcutBadger;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCustomMessageBody;
import com.hyphenate.chat.EMMessage;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.StreamPreviewActivity;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.xckj.base.BaseApplication;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.AutoStartAppUtil;
import com.xckj.base.Utils.tool.ClearCacheUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.tool.ServiceUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.activities.CameraActivity;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBDownloadFile;
import com.xckj.base.bean.utils.PhoneInfo;
import com.xckj.base.db.DBHelper;
import com.xckj.base.db.DownloadFileDao;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.RequestConfig;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONException;
import org.json.JSONObject;

public class WebviewInterfaceUtil {
    private static final String SyncScreenIP = "mq.rrhjy.cn";
    private static final String isVipParent = "isVipParent";
    private static String[] titlesz;
    private static String[] typesz;
    private ISApplication app;
    private TextView btn_myswitch;
    private TextView btn_student;
    private TextView btn_teacher;
    private String chatName;
    private String chatType;
    private boolean compelUpdate;
    private Activity contexts;
    private WebView defultWebView;
    private boolean isX5Web;
    private ProgressDialog loadX5Dialog;
    private String naviColorStr;
    private boolean needUpdate;
    private ProgressDialog progressDialog;
    private String schoolID;
    private String schoolIP;
    private String title;
    private int titleViewId;
    private String updatePrompt;
    private String updateUrl;
    private String userID;
    private String userImage;
    private String userName;
    private String userType;
    private String version;
    private String webServerUrl;
    private com.tencent.smtt.sdk.WebView x5WebView;
    private ImageView tipsMsg = TabActivity.tipsMessage;
    Handler handler = new Handler() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1011) {
                return;
            }
            ArrayList arrayList = (ArrayList) message.obj;
            long longValue = ((Long) arrayList.get(1)).longValue();
            String str = (String) arrayList.get(2);
            MediaJsonBean mediaJsonBean = (MediaJsonBean) new Gson().fromJson((String) arrayList.get(0), MediaJsonBean.class);
            String valueOf = String.valueOf(message.arg1);
            if (WebviewInterfaceUtil.this.isX5Web) {
                WebView webView = WebviewInterfaceUtil.this.defultWebView;
                webView.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','','" + str + "','" + String.valueOf(longValue) + "')");
                return;
            }
            com.tencent.smtt.sdk.WebView webView2 = WebviewInterfaceUtil.this.x5WebView;
            webView2.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','','" + str + "','" + String.valueOf(longValue) + "')");
        }
    };
    private double isvip_nogg = 0.0d;

    @JavascriptInterface
    public void skip(String str) {
    }

    public WebviewInterfaceUtil(Activity activity, WebView webView, int i) {
        this.isX5Web = false;
        this.contexts = activity;
        this.defultWebView = webView;
        this.titleViewId = i;
        this.isX5Web = false;
        ISApplication iSApplication = (ISApplication) activity.getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.userName = loginInfo.getUserName();
        this.chatName = loginInfo.getChatName();
        this.chatType = loginInfo.getChatType();
        this.userImage = loginInfo.getUserImage();
        this.userType = loginInfo.getUserType();
        this.schoolIP = loginInfo.getSchoolIp();
        this.webServerUrl = loginInfo.getWebServiceUrl();
        this.needUpdate = loginInfo.isNeedUpdate();
        this.compelUpdate = loginInfo.isCompelUpdate();
        this.updateUrl = loginInfo.getUpdateUrl();
        this.version = loginInfo.getVersion();
        this.updatePrompt = loginInfo.getVersionPrompt();
        this.naviColorStr = loginInfo.getNavicolor();
    }

    public WebviewInterfaceUtil(Activity activity, com.tencent.smtt.sdk.WebView webView, int i) {
        this.isX5Web = false;
        this.contexts = activity;
        this.x5WebView = webView;
        this.titleViewId = i;
        this.isX5Web = true;
        ISApplication iSApplication = (ISApplication) activity.getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.userName = loginInfo.getUserName();
        this.chatName = loginInfo.getChatName();
        this.chatType = loginInfo.getChatType();
        this.userImage = loginInfo.getUserImage();
        this.userType = loginInfo.getUserType();
        this.schoolIP = loginInfo.getSchoolIp();
        this.webServerUrl = loginInfo.getWebServiceUrl();
        this.needUpdate = loginInfo.isNeedUpdate();
        this.compelUpdate = loginInfo.isCompelUpdate();
        this.updateUrl = loginInfo.getUpdateUrl();
        this.version = loginInfo.getVersion();
        this.updatePrompt = loginInfo.getVersionPrompt();
        this.naviColorStr = loginInfo.getNavicolor();
    }

    @JavascriptInterface
    public void contactus() {
        ContactusActivity.startActivity(this.contexts);
    }

    @JavascriptInterface
    public void clearCache() {
        if (Build.VERSION.SDK_INT >= 30) {
            startClear();
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821567), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.1
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.1.2
                        public void onAction(List<String> list) {
                            WebviewInterfaceUtil.this.startClear();
                        }
                    }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.1.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821567));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.1.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.1.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821567);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            startClear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startClear() {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
        iSAlertDialog.setTitle(2131822020);
        iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_clean_cache));
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.2
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                try {
                    ClearCacheUtil.getCacheSize(WebviewInterfaceUtil.this.contexts);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ClearCacheUtil.cleanCache(WebviewInterfaceUtil.this.contexts);
                ClearCacheUtil.deleteTempFilesByDirectory(new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/update/"));
                ClearCacheUtil.deleteTempFilesByDirectory(new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/file/"));
                ClearCacheUtil.deleteFilesByDirectory(new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/"));
                ClearCacheUtil.deleteFilesByDirectory(new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/audio/"));
                ClearCacheUtil.deleteFilesByDirectory(new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/video/"));
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.clean_success);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    @JavascriptInterface
    public void changePwd() {
        ChangePsdActivity.startChangePsdActivity(this.contexts, this.schoolIP, this.schoolID, this.userID);
    }

    @JavascriptInterface
    public void changeLanguage(String str) {
        Resources resources = this.contexts.getApplication().getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -704712386:
                if (str.equals("zh-rCN")) {
                    c = 0;
                    break;
                }
                break;
            case -704711850:
                if (str.equals("zh-rTW")) {
                    c = 1;
                    break;
                }
                break;
            case 3241:
                if (str.equals("en")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                configuration.locale = Locale.SIMPLIFIED_CHINESE;
                break;
            case 1:
                configuration.locale = Locale.TRADITIONAL_CHINESE;
                break;
            case 2:
                configuration.locale = Locale.ENGLISH;
                break;
            default:
                ToastUtil.showToast(this.contexts, (int) R.string.toast_get_language_error);
                return;
        }
        SPUtils.put(this.contexts, "language_state", str);
        resources.updateConfiguration(configuration, displayMetrics);
        TabActivity.startTabActivity(this.contexts);
        ActivityController.finishAll();
    }

    @JavascriptInterface
    public void aboutis() {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
        iSAlertDialog.setIcon((int) R.drawable.isabout);
        iSAlertDialog.setTitle((int) R.string.setting_about);
        iSAlertDialog.setMessage("版本V" + AppInfoUtil.getVersionName(this.contexts));
        iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.setPositiveButton((int) R.string.setting_update, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.3
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                AppUpdateUtil.getNewVersion(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.schoolIP + ISUrlConstant.GET_VERSION_URL_WITH_SCHOOL_IP, WebviewInterfaceUtil.this.userID, WebviewInterfaceUtil.this.schoolID, true);
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    @JavascriptInterface
    public void showShareBtn(final String str, final String str2, final String str3) {
        final Button button = (Button) this.contexts.findViewById(R.id.shareBtn);
        if (button != null) {
            button.post(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.5
                @Override // java.lang.Runnable
                public void run() {
                    button.setVisibility(0);
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.5.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            OnekeyShare onekeyShare = new OnekeyShare();
                            onekeyShare.disableSSOWhenAuthorize();
                            onekeyShare.setTitle(str);
                            onekeyShare.setTitleUrl(str3);
                            onekeyShare.setText(str2);
                            onekeyShare.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
                            onekeyShare.setUrl(str3);
                            onekeyShare.setComment(str2);
                            onekeyShare.setSite(str);
                            onekeyShare.setSiteUrl(str3);
                            onekeyShare.show(WebviewInterfaceUtil.this.contexts);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ File val$mFile;

        AnonymousClass6(File file) {
            this.val$mFile = file;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request permission = AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            final File file = this.val$mFile;
            permission.onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil$6$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    WebviewInterfaceUtil.AnonymousClass6.this.m320lambda$OnClick$0$comexampleisutilstoolWebviewInterfaceUtil$6(file, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil$6$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    WebviewInterfaceUtil.AnonymousClass6.this.m321lambda$OnClick$3$comexampleisutilstoolWebviewInterfaceUtil$6(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-utils-tool-WebviewInterfaceUtil$6  reason: not valid java name */
        public /* synthetic */ void m320lambda$OnClick$0$comexampleisutilstoolWebviewInterfaceUtil$6(File file, List list) {
            WebviewInterfaceUtil.this.gotoDownloadShare(file);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-utils-tool-WebviewInterfaceUtil$6  reason: not valid java name */
        public /* synthetic */ void m321lambda$OnClick$3$comexampleisutilstoolWebviewInterfaceUtil$6(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821568));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil$6$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        WebviewInterfaceUtil.AnonymousClass6.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil$6$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        WebviewInterfaceUtil.AnonymousClass6.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821568);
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

    @JavascriptInterface
    public void share() {
        OnekeyShare onekeyShare = new OnekeyShare();
        onekeyShare.disableSSOWhenAuthorize();
        onekeyShare.setTitle(this.contexts.getString(2131820745));
        onekeyShare.setTitleUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
        Activity activity = this.contexts;
        onekeyShare.setText(activity.getString(R.string.share_text, new Object[]{activity.getString(2131820745)}));
        onekeyShare.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
        onekeyShare.setUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
        Activity activity2 = this.contexts;
        onekeyShare.setComment(activity2.getString(R.string.share_text, new Object[]{activity2.getString(2131820745)}));
        onekeyShare.setSite(this.contexts.getString(2131820745));
        onekeyShare.setSiteUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
        onekeyShare.setShareContentCustomizeCallback(new ShareContentCustomizeCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.7
            @Override // cn.sharesdk.onekeyshare.ShareContentCustomizeCallback
            public void onShare(Platform platform, Platform.ShareParams shareParams) {
                if (Wechat.NAME.equals(platform.getName()) || WechatMoments.NAME.equals(platform.getName())) {
                    shareParams.setShareType(4);
                    shareParams.setUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                    shareParams.setText(WebviewInterfaceUtil.this.contexts.getString(R.string.share_text, new Object[]{WebviewInterfaceUtil.this.contexts.getString(2131820745)}));
                    shareParams.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
                    shareParams.setTitle(WebviewInterfaceUtil.this.contexts.getString(2131820745));
                }
                if (SinaWeibo.NAME.equals(platform.getName())) {
                    shareParams.setText(WebviewInterfaceUtil.this.contexts.getString(R.string.share_text, new Object[]{WebviewInterfaceUtil.this.contexts.getString(2131820745)}));
                    shareParams.setUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                    shareParams.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
                }
                if (QQ.NAME.equals(platform.getName())) {
                    shareParams.setTitle(WebviewInterfaceUtil.this.contexts.getString(2131820745));
                    shareParams.setTitleUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                    shareParams.setText(WebviewInterfaceUtil.this.contexts.getString(R.string.share_text, new Object[]{WebviewInterfaceUtil.this.contexts.getString(2131820745)}));
                    shareParams.setUrl("http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                    shareParams.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
                }
            }
        });
        onekeyShare.show(this.contexts);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoDownloadShare(File file) {
        ISHttpUtils.download("http://app.ispt.com.cn/APP/isapp.png", null, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.8
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(File file2) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", FileUtils.getFileUri(WebviewInterfaceUtil.this.contexts, file2));
                intent.setType("image/*");
                intent.putExtra("sms_body", "http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                intent.putExtra("android.intent.extra.TEXT", "http://app.ispt.com.cn:8084/isschool/phone/appDownload.view");
                WebviewInterfaceUtil.this.contexts.startActivity(Intent.createChooser(intent, "ischool"));
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.have_not_share_data);
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.have_not_share_data);
            }
        }, file.getAbsolutePath(), false);
    }

    @JavascriptInterface
    public void goToRecord(String str, final String str2) {
        ISConstant.IS_TINKE_CALLBACK = "";
        if (str.contains("audio")) {
            AudioRecordActivity.startActivity(this.contexts, str2, "", 111);
        } else if (str.contains("video")) {
            VideoRecordActivity.startActivity(this.contexts, str2, "", 222);
        } else if (str.contains("img")) {
            if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.contexts, "android.permission.CAMERA") != 0) {
                Activity activity = this.contexts;
                PermissionDialog.showPermissionDialog(activity, activity.getString(2131821555), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.9
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.9.2
                            public void onAction(List<String> list) {
                                CameraActivity.startActivity(WebviewInterfaceUtil.this.contexts, 0, str2, 1528);
                            }
                        }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.9.1
                            public void onAction(List<String> list) {
                                if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                    ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                    iSAlertDialog2.setTitle(2131822020);
                                    iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821555));
                                    iSAlertDialog2.setCancelable(false);
                                    iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.9.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.execute();
                                        }
                                    });
                                    iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.9.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.cancel();
                                        }
                                    });
                                    iSAlertDialog2.show();
                                    return;
                                }
                                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821555);
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
                return;
            }
            CameraActivity.startActivity(this.contexts, 0, str2, 1528);
        }
    }

    @JavascriptInterface
    public void goToFaceScan(String str) {
        ScanFaceActivity.startMyActivity(this.contexts, str);
    }

    @JavascriptInterface
    public void goToRecordNew(String str, String str2, String str3) {
        if (str.contains("audio")) {
            AudioRecordActivity.startActivity(this.contexts, str2, str3, 111);
        } else if (str.contains("video")) {
            VideoRecordActivity.startActivity(this.contexts, str2, str3, 222);
        }
    }

    @JavascriptInterface
    public void goToIslearnPlay(final String str, final String str2, final String str3) {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.contexts.getSystemService("connectivity");
        NetworkInfo.State state = NetworkInfo.State.CONNECTING;
        if (connectivityManager.getNetworkInfo(0) != null) {
            state = connectivityManager.getNetworkInfo(0).getState();
        }
        if (str2 == null || str2.equals("") || !new File(str2).exists()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
            iSAlertDialog.setTitle((int) R.string.alert_title_play_internet);
            if ((str2 == null || str2.equals("")) && (str3 == null || str3.equals(""))) {
                iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_message_url_isnull));
            } else if (str2 == null || (str2.equals("") && NetworkInfo.State.CONNECTED == state)) {
                iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_message_play_internet));
            } else if (!new File(str2).exists() && NetworkInfo.State.CONNECTED == state) {
                iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_message_localfile_no_exixts));
            } else if (str.contains("audio")) {
                AudioPlayActivity.startActivity(this.contexts, str3, str2, 111);
                return;
            } else if (str.contains("video")) {
                VideoPlayActivity.startActivity(this.contexts, str2, str3, 0, 222);
                return;
            } else {
                return;
            }
            if (str3 != null && !str3.equals("")) {
                iSAlertDialog.setPositiveButton(this.contexts.getString(2131820897), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.10
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        if (str.contains("audio")) {
                            AudioPlayActivity.startActivity(WebviewInterfaceUtil.this.contexts, str3, str2, 111);
                        } else if (str.contains("video")) {
                            VideoPlayActivity.startActivity(WebviewInterfaceUtil.this.contexts, str2, str3, 0, 222);
                        }
                    }
                });
            }
            iSAlertDialog.setNegativeButton(this.contexts.getString(2131820797), (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.show();
        } else if (str.contains("audio")) {
            AudioPlayActivity.startActivity(this.contexts, str3, str2, 111);
        } else if (str.contains("video")) {
            VideoPlayActivity.startActivity(this.contexts, str2, str3, 0, 222);
        }
    }

    @JavascriptInterface
    public void goToChooseFile(String str, String str2) {
        ISConstant.ISLEARN_UUID = str2;
        ISConstant.IS_TINKE_CALLBACK = "";
        if (str.contains("audio")) {
            Intent intent = new Intent();
            intent.setAction("com.xckj.fileSelector");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(this.contexts.getPackageName());
            intent.putExtra("fileType", "audio/mp3");
            intent.putExtra("colorAccent", UIUtils.getColor(this.contexts, (int) R.color.zhuangtailan));
            if (AppInfoUtil.isIntentAvaileble(this.contexts, intent)) {
                this.contexts.startActivityForResult(intent, 7890);
            } else {
                ToastUtil.showToast(this.contexts, 2131820715);
            }
        } else if (str.contains("video")) {
            Intent intent2 = new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            if (AppInfoUtil.isIntentAvaileble(this.contexts, intent2)) {
                this.contexts.startActivityForResult(intent2, 6789);
            } else {
                ToastUtil.showToast(this.contexts, 2131820715);
            }
        }
    }

    @JavascriptInterface
    public void goToChooseNewFile(String str, String str2, String str3) {
        ISConstant.ISLEARN_UUID = str2;
        ISConstant.IS_TINKE_CALLBACK = str3;
        if (str.contains("audio")) {
            Intent intent = new Intent();
            intent.setAction("com.xckj.fileSelector");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(this.contexts.getPackageName());
            intent.putExtra("fileType", "audio/mp3");
            intent.putExtra("colorAccent", UIUtils.getColor(this.contexts, (int) R.color.zhuangtailan));
            if (AppInfoUtil.isIntentAvaileble(this.contexts, intent)) {
                this.contexts.startActivityForResult(intent, 7890);
            } else {
                ToastUtil.showToast(this.contexts, 2131820715);
            }
        } else if (str.contains("video")) {
            Intent intent2 = new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            if (AppInfoUtil.isIntentAvaileble(this.contexts, intent2)) {
                this.contexts.startActivityForResult(intent2, 6789);
            } else {
                ToastUtil.showToast(this.contexts, 2131820715);
            }
        }
    }

    @JavascriptInterface
    public void goToChooseImg(String str, final String str2, String str3) {
        FileSelect.openGalleryMuti(1527, new FunctionConfig.Builder().setMutiSelectMaxSize(Integer.valueOf(str3).intValue()).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.11
            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<PhotoInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    PhotoInfo next = it.next();
                    if (next.getPhotoPath() == null) {
                        break;
                    }
                    File file = new File(next.getPhotoPath());
                    if (file.exists() && file.isFile()) {
                        if (!FileUtils.isBitmapFile(next.getPhotoPath())) {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.toast_image_nonsupport);
                        } else {
                            arrayList2.add(file.getAbsolutePath());
                        }
                    }
                }
                Activity activity = WebviewInterfaceUtil.this.contexts;
                new RecordHttpMultipartPostUtil(activity, arrayList2, ISConstant.HTML5_ISLEARN_PREFIX + WebviewInterfaceUtil.this.contexts.getString(R.string.islearn_upload), str2, 2, WebviewInterfaceUtil.this.handler).execute(new String[0]);
            }

            public void onHanlderFailure(int i, String str4) {
                Log.e("ChooseImg", "error:" + str4);
            }
        });
    }

    @JavascriptInterface
    public void gotoPlayLiveStream(String str) {
        VideoPlayActivity.startActivity(this.contexts, null, str, 1, 1234);
    }

    @JavascriptInterface
    public void goToMonitor(boolean z, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            MonitorItemJsonBean.MonitorItem monitorItem = (MonitorItemJsonBean.MonitorItem) new Gson().fromJson(str, MonitorItemJsonBean.MonitorItem.class);
            arrayList.add(monitorItem);
            if (monitorItem.getStreamUrl() != null && monitorItem.getStreamUrl().size() > 0) {
                StreamPreviewActivity.startStreamActivity(this.contexts, arrayList, 0, true);
                return;
            }
            Intent intent = new Intent(this.contexts, NewMonitorPreviewLibActivity.class);
            intent.putExtra("positions", 0);
            if ("0".equals(monitorItem.getDefaultBitStream())) {
                intent.putExtra("which", "高清");
            } else {
                intent.putExtra("which", "标清");
            }
            intent.putExtra("monitorList", arrayList);
            this.contexts.startActivity(intent);
        } catch (Exception e) {
            ToastUtil.showToast(this.contexts, (int) R.string.toast_no_data);
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void goToMessage(String str) {
        QuanUser quanUser = new QuanUser();
        quanUser.setUserId(str);
        QuanConterActivity.startActivity(this.contexts, quanUser);
    }

    @JavascriptInterface
    public void integralRecharge(String str) {
        PayJifenActivity.startPayActivity(this.contexts, str);
    }

    @JavascriptInterface
    public void logout() {
        LoginResultInfoBean loginInfo = this.app.getLoginInfo();
        String userID = loginInfo.getUserID();
        String logininputID = loginInfo.getLogininputID();
        String phone = loginInfo.getPhone();
        UserInfoUtil.clearLoginInfo(this.contexts);
        JPushInterface.deleteAlias(this.contexts, 1);
        if (EMClient.getInstance().isConnected()) {
            EMClient.getInstance().logout(true);
        }
        if (ServiceHolder.getInstance().getHxServiceIntent() != null) {
            this.contexts.stopService(ServiceHolder.getInstance().getHxServiceIntent());
            ServiceHolder.getInstance().setHxServiceIntent(null);
        }
        ShortcutBadger.removeCount(this.contexts);
        SPUtils.put(this.contexts, "loginFlag", false);
        ActivityController.finishAllWithoutClass(this.contexts);
        if (!IsStringUtil.isEmpty(userID)) {
            if (userID.contains("F")) {
                if (BaseStringUtil.isNumeric(phone)) {
                    reLogin(false, false, phone, "");
                } else {
                    reLogin(false, false, "", "");
                }
            } else if (IsStringUtil.isEmpty(logininputID)) {
                reLogin(false, false, userID, "");
            } else {
                reLogin(false, false, logininputID, "");
            }
        } else {
            reLogin(false, false, "", "");
        }
        this.contexts.finish();
    }

    private void reLogin(final boolean z, final boolean z2, final String str, final String str2) {
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent(WebviewInterfaceUtil.this.contexts, Class.forName("com.example.is.activities.login.InputUserAndPasswordActvity").newInstance().getClass());
                    intent.putExtra("isShowClose", z);
                    intent.putExtra(ISMsgConstant.INTENT_KEY_KICK_ALERT, z2);
                    intent.putExtra(ISMsgConstant.INTENT_KEY_USERID, str);
                    intent.putExtra(ISMsgConstant.INTENT_KEY_PWD, str2);
                    intent.addFlags(268435456);
                    if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                        WebviewInterfaceUtil.this.contexts.startActivity(intent);
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @JavascriptInterface
    public void sendmsg(String str) {
        final String replaceAll = str.replaceAll("\\s*", "");
        if (replaceAll != null) {
            if (replaceAll.contains(",")) {
                final String[] split = replaceAll.split(",");
                AlertDialog.Builder builder = new AlertDialog.Builder(this.contexts);
                builder.setTitle(2131820861);
                String[] strArr = new String[split.length];
                for (int i = 0; i < split.length; i++) {
                    strArr[i] = this.contexts.getString(R.string.alert_message) + split[i];
                }
                builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.13
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        String str2 = split[i2];
                        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str2));
                        if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                            WebviewInterfaceUtil.this.contexts.startActivity(intent);
                        } else {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                        }
                    }
                });
                builder.create();
                builder.show();
                return;
            } else if (isPhoneNumber(replaceAll)) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
                iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_message) + replaceAll);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.14
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replaceAll));
                        if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                            WebviewInterfaceUtil.this.contexts.startActivity(intent);
                        } else {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.show();
                return;
            } else {
                ToastUtil.showToast(this.contexts, (int) R.string.smsmsg3);
                return;
            }
        }
        ToastUtil.showToast(this.contexts, (int) R.string.smsmsg3);
    }

    @JavascriptInterface
    public void openteamviewer() {
        Activity activity = this.contexts;
        AutoStartAppUtil.doPackageName(activity, activity.getString(R.string.package_te));
        if (AutoStartAppUtil.is_alert) {
            Activity activity2 = this.contexts;
            AutoStartAppUtil.is_alertshow(activity2, activity2.getString(R.string.msg_te), "http://app.ispt.com.cn/APP/teamviewer.apk");
        } else if (AutoStartAppUtil.no_alert) {
            String str = AutoStartAppUtil.resolveinfo.activityInfo.packageName;
            String str2 = AutoStartAppUtil.resolveinfo.activityInfo.name;
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            try {
                intent.setComponent(new ComponentName(str, str2));
                if (AppInfoUtil.isIntentAvaileble(this.contexts, intent)) {
                    this.contexts.startActivity(intent);
                } else {
                    ToastUtil.showToast(this.contexts, 2131820715);
                }
            } catch (Exception unused) {
                ToastUtil.showToast(this.contexts, (int) R.string.toast_not_te);
            }
        }
    }

    @JavascriptInterface
    public void changTitle(String str) {
        this.title = str;
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.15
            @Override // java.lang.Runnable
            public void run() {
                TextView textView = (TextView) WebviewInterfaceUtil.this.contexts.findViewById(WebviewInterfaceUtil.this.titleViewId);
                if (textView != null) {
                    textView.setText(WebviewInterfaceUtil.this.title);
                }
            }
        });
    }

    @JavascriptInterface
    public void getTitle(String str) {
        if (str != null && !str.equals("")) {
            if (str.contains(",")) {
                String[] split = str.split(",");
                String[][] strArr = (String[][]) Array.newInstance(String.class, 100, 2);
                titlesz = new String[split.length / 2];
                typesz = new String[split.length / 2];
                int length = split.length;
                for (int i = 0; i < length; i += 2) {
                    if (i % 2 == 0) {
                        int i2 = i / 2;
                        strArr[i2][0] = split[i];
                        int i3 = i + 1;
                        strArr[i2][1] = split[i3];
                        titlesz[i2] = split[i];
                        typesz[i2] = split[i3];
                    }
                }
            } else {
                titlesz[0] = str;
            }
        }
        textVisibility();
    }

    private void textVisibility() {
        this.btn_myswitch = SwitchActivity.btn_myswitch;
        this.btn_teacher = SwitchActivity.btn_teacher;
        this.btn_student = SwitchActivity.btn_student;
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.16
            @Override // java.lang.Runnable
            public void run() {
                if (WebviewInterfaceUtil.titlesz == null || WebviewInterfaceUtil.titlesz.length <= 0 || WebviewInterfaceUtil.typesz == null || WebviewInterfaceUtil.typesz.length <= 0) {
                    return;
                }
                for (int i = 0; i < WebviewInterfaceUtil.typesz.length; i++) {
                    String str = WebviewInterfaceUtil.typesz[i];
                    str.hashCode();
                    char c = 65535;
                    switch (str.hashCode()) {
                        case 48:
                            if (str.equals("0")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 49:
                            if (str.equals("1")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 50:
                            if (str.equals("2")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            WebviewInterfaceUtil.this.btn_myswitch.setVisibility(0);
                            WebviewInterfaceUtil.this.btn_myswitch.setText(WebviewInterfaceUtil.titlesz[i]);
                            break;
                        case 1:
                            WebviewInterfaceUtil.this.btn_teacher.setVisibility(0);
                            WebviewInterfaceUtil.this.btn_teacher.setText(WebviewInterfaceUtil.titlesz[i]);
                            break;
                        case 2:
                            WebviewInterfaceUtil.this.btn_student.setVisibility(0);
                            WebviewInterfaceUtil.this.btn_student.setText(WebviewInterfaceUtil.titlesz[i]);
                            break;
                    }
                }
            }
        });
    }

    @JavascriptInterface
    public void openBrowser(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        AppInfoUtil.getBrowserApp(this.contexts, BaseStringUtil.formatEncode(URLDecoder.decode(str)));
    }

    @JavascriptInterface
    public void openFile(String str) {
        openFile(str, null);
    }

    @JavascriptInterface
    public void openFile(final String str, final String str2) {
        if (Build.VERSION.SDK_INT >= 30) {
            gotoOpenFile(str, str2);
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821568), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.17
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.17.2
                        public void onAction(List<String> list) {
                            WebviewInterfaceUtil.this.gotoOpenFile(str, str2);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.17.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821568));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.17.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.17.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821568);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            gotoOpenFile(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoOpenFile(final String str, final String str2) {
        String str3;
        String str4;
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        if (FileUtils.isSupportFile(str) && !FileUtils.isBitmapFile(str) && !FileUtils.isVideoFile(str) && !FileUtils.isZIPFile(str)) {
            String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(Base64.encodeToString(str.getBytes(), 0)));
            Intent intent = new Intent(this.contexts, ISFilePreviewWebviewActivity.class);
            intent.putExtra("url", "https://kkfileview.ispt.com.cn/onlinePreview?url=" + formatEncode);
            String[] split = str.split("/");
            if (IsStringUtil.isEmpty(str2)) {
                str4 = split.length > 0 ? split[split.length - 1] : str;
            } else {
                str4 = str2;
            }
            intent.putExtra("fileName", str4);
            intent.putExtra("fileUrl", str);
            intent.putExtra("filePath", "");
            this.contexts.startActivity(intent);
            return;
        }
        String str5 = this.contexts.getExternalFilesDir(null).getAbsolutePath() + ISConstant.FILE_SAVE_DIR_USER + "/file/" + new SimpleDateFormat("yyyy_MM").format(new Date()) + "/";
        String formatEncode2 = BaseStringUtil.formatEncode(URLDecoder.decode(str));
        if ("HUAWEI MT7-CL00".equals(Build.MODEL)) {
            AppInfoUtil.getBrowserApp(this.contexts, formatEncode2);
            return;
        }
        List list = BaseApplication.getDaoSession(this.contexts).queryBuilder(DBDownloadFile.class).where(DownloadFileDao.Properties.url.eq(str), new WhereCondition[0]).orderDesc(new Property[]{DownloadFileDao.Properties.id}).list();
        if (list != null && list.size() > 0 && !IsStringUtil.isEmpty(((DBDownloadFile) list.get(0)).getPath()) && new File(((DBDownloadFile) list.get(0)).getPath()).exists()) {
            openFileInStorage(new File(((DBDownloadFile) list.get(0)).getPath()), str, str2);
            return;
        }
        String[] split2 = formatEncode2.split("/");
        if (IsStringUtil.isEmpty(str2)) {
            str3 = split2.length > 0 ? split2[split2.length - 1] : formatEncode2;
        } else {
            str3 = str2;
        }
        final String str6 = str5 + str3;
        List list2 = BaseApplication.getDaoSession(this.contexts).queryBuilder(DBDownloadFile.class).where(DownloadFileDao.Properties.filename.eq(str6), new WhereCondition[0]).orderDesc(new Property[]{DownloadFileDao.Properties.id}).list();
        String str7 = str5 + str3;
        if (list2 != null && list2.size() > 0) {
            String[] split3 = str3.split("\\.");
            String str8 = split3[split3.length - 1];
            StringBuilder sb = new StringBuilder(str3);
            sb.insert((str3.length() - str8.length()) - 1, "(" + list2.size() + ")");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str5);
            sb2.append((Object) sb);
            str7 = sb2.toString();
        }
        File file = new File(str7);
        final ProgressDialog progressDialog = new ProgressDialog(this.contexts);
        progressDialog.setProgressStyle(1);
        progressDialog.setMessage(this.contexts.getString(R.string.downloading));
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();
        File file2 = new File(str5);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        HashMap hashMap = new HashMap();
        if (this.isX5Web) {
            WebView webView = this.defultWebView;
            if (webView instanceof ISWebView) {
                hashMap.put("Cookie", ((ISWebView) webView).getCookieStr());
            }
        }
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setCacheTime(3600000);
        final Cancelable download = ISHttpUtils.download(formatEncode2, hashMap, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.18
            public void onSuccess(File file3) {
                if (file3 == null || !file3.exists() || file3.length() <= 0) {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.file_not_exist_or_is_null);
                    return;
                }
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.contexts.getString(R.string.show_file_save_path, new Object[]{file3.getPath()}));
                DBHelper.getInstance(WebviewInterfaceUtil.this.contexts).addDownloadFile(new DBDownloadFile(str, file3.getPath(), str6));
                WebviewInterfaceUtil.this.openFileInStorage(file3, str, str2);
            }

            public void onFail(int i, String str9) {
                if ("404".equals(str9)) {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.file_not_exist);
                } else {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, i);
                }
            }

            public void onFail(String str9, String str10) {
                if ("404".equals(str10)) {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.file_not_exist);
                } else {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, str9);
                }
            }

            public void onFinish() {
                progressDialog.dismiss();
            }

            public void onProgress(double d) {
                if (d >= 1.0d || !progressDialog.isShowing()) {
                    return;
                }
                progressDialog.setProgress((int) (d * 100.0d));
            }

            public void onCancelled() {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.download_file_failed);
                progressDialog.dismiss();
            }
        }, file.getAbsolutePath(), false, requestConfig);
        progressDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.19
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                download.cancel();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openFileInStorage(final File file, String str, String str2) {
        if (!FileUtils.isSupportFile(file.getPath())) {
            openInOtherApp(file, str);
        } else if (FileUtils.isBitmapFile(file.getPath())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(file.getPath());
            BigPhotoViewActivity.startActivity(this.contexts, arrayList, 0);
        } else if (FileUtils.isVideoFile(file.getPath())) {
            final ProgressDialog progressDialog = new ProgressDialog(this.contexts);
            progressDialog.setMessage(this.contexts.getString(2131821266));
            progressDialog.setCancelable(true);
            progressDialog.show();
            new Handler().postDelayed(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.20
                @Override // java.lang.Runnable
                public void run() {
                    progressDialog.dismiss();
                    HashMap hashMap = new HashMap();
                    hashMap.put("needfull", false);
                    hashMap.put("play_landscape", true);
                    VideoPlayActivity.startActivity(WebviewInterfaceUtil.this.contexts, file.getPath(), "", 0, hashMap, 1234);
                }
            }, 2000L);
        } else if (FileUtils.isZIPFile(file.getPath())) {
            openInOtherApp(file, str);
        } else {
            String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(Base64.encodeToString(str.getBytes(), 0)));
            Intent intent = new Intent(this.contexts, ISFilePreviewWebviewActivity.class);
            intent.putExtra("url", "https://kkfileview.ispt.com.cn/onlinePreview?url=" + formatEncode);
            intent.putExtra("fileName", str2);
            intent.putExtra("fileUrl", str);
            intent.putExtra("filePath", "");
            this.contexts.startActivity(intent);
        }
    }

    private void openInOtherApp(File file, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(FileUtils.getFileUri(this.contexts, file));
            intent.setFlags(1);
            intent.addFlags(268435456);
            if (AppInfoUtil.isIntentAvaileble(this.contexts, intent)) {
                this.contexts.startActivity(intent);
            } else {
                ToastUtil.showToast(this.contexts, 2131820715);
            }
        } catch (ActivityNotFoundException unused) {
            AppInfoUtil.getBrowserApp(this.contexts, str);
        }
    }

    @JavascriptInterface
    public void saveImage(final String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            startSaveImage(str);
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821568), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.21
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.21.2
                        public void onAction(List<String> list) {
                            WebviewInterfaceUtil.this.startSaveImage(str);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.21.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                iSAlertDialog2.setTitle(2131820695);
                                iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821568));
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.21.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.21.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setCloseViewVisible(false);
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821568);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            startSaveImage(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$22  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass22 implements Runnable {
        final /* synthetic */ String val$url;

        AnonymousClass22(String str) {
            this.val$url = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WebviewInterfaceUtil.this.progressDialog == null) {
                WebviewInterfaceUtil.this.progressDialog = new ProgressDialog(WebviewInterfaceUtil.this.contexts, 3);
            }
            WebviewInterfaceUtil.this.progressDialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(R.string.saveing));
            WebviewInterfaceUtil.this.progressDialog.setCancelable(true);
            WebviewInterfaceUtil.this.progressDialog.show();
            Glide.with(WebviewInterfaceUtil.this.contexts).load(this.val$url).asBitmap().toBytes().into((BitmapRequestBuilder<String, byte[]>) new SimpleTarget<byte[]>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.22.1
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                    onResourceReady((byte[]) obj, (GlideAnimation<? super byte[]>) glideAnimation);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.22.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.progressDialog != null) {
                                WebviewInterfaceUtil.this.progressDialog.dismiss();
                            }
                        }
                    });
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.contexts.getString(2131821063));
                }

                public void onResourceReady(byte[] bArr, GlideAnimation<? super byte[]> glideAnimation) {
                    try {
                        WebviewInterfaceUtil.this.savaBitmap(bArr);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSaveImage(String str) {
        this.contexts.runOnUiThread(new AnonymousClass22(str));
    }

    public void savaBitmap(byte[] bArr) {
        String str;
        FileOutputStream fileOutputStream;
        if (Build.VERSION.SDK_INT >= 30) {
            String str2 = Environment.getExternalStorageDirectory() + "/DCIM/Camera//IS" + new Date().getTime() + ".jpg";
            FileUtils.saveImageToGallery2(this.contexts, CompressImageUtil.byteToBitmap(bArr), str2);
            new MediaScanUtil(this.contexts, new File(str2));
        } else if ("mounted".equals(Environment.getExternalStorageState())) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        String str3 = ISConstant.FILE_PATH_SYSTEM_IMAGE;
                        File file = new File(str3);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        str = str3 + ("/IS" + new Date().getTime() + ".jpg");
                        fileOutputStream = new FileOutputStream(str);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e) {
                    e = e;
                }
                try {
                    fileOutputStream.write(bArr);
                    ToastUtil.showToast(this.contexts, this.contexts.getString(R.string.photo_save_to) + str);
                    new MediaScanUtil(this.contexts, new File(str));
                    this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.23
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.progressDialog != null) {
                                WebviewInterfaceUtil.this.progressDialog.dismiss();
                            }
                        }
                    });
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    ToastUtil.showToast(this.contexts, (int) R.string.photo_save_failed);
                    e.printStackTrace();
                    this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.23
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.progressDialog != null) {
                                WebviewInterfaceUtil.this.progressDialog.dismiss();
                            }
                        }
                    });
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    try {
                        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.23
                            @Override // java.lang.Runnable
                            public void run() {
                                if (WebviewInterfaceUtil.this.progressDialog != null) {
                                    WebviewInterfaceUtil.this.progressDialog.dismiss();
                                }
                            }
                        });
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } else {
            this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.24
                @Override // java.lang.Runnable
                public void run() {
                    if (WebviewInterfaceUtil.this.progressDialog != null) {
                        WebviewInterfaceUtil.this.progressDialog.dismiss();
                    }
                }
            });
            ToastUtil.showToast(this.contexts, (int) R.string.check_sd_card);
        }
    }

    @JavascriptInterface
    public void closeView() {
        this.contexts.finish();
    }

    @JavascriptInterface
    public void flashGroupList() {
        this.contexts.setResult(-1);
        this.contexts.finish();
    }

    @JavascriptInterface
    public void clearMessage() {
        Activity activity = this.contexts;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
        iSAlertDialog.setTitle(2131822020);
        iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_clean_all_chat));
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton((int) R.string.chat_clean, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil$$ExternalSyntheticLambda0
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                WebviewInterfaceUtil.this.m319lambda$clearMessage$0$comexampleisutilstoolWebviewInterfaceUtil(iSAlertDialog2, view);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$clearMessage$0$com-example-is-utils-tool-WebviewInterfaceUtil  reason: not valid java name */
    public /* synthetic */ void m319lambda$clearMessage$0$comexampleisutilstoolWebviewInterfaceUtil(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        for (EMConversation eMConversation : loadConversationList()) {
            EMClient.getInstance().chatManager().deleteConversation(eMConversation.conversationId(), true);
        }
        EaseAtMessageHelper.get(this.contexts).removeAllAtMeGroup();
    }

    private List<EMConversation> loadConversationList() {
        Map allConversations = EMClient.getInstance().chatManager().getAllConversations();
        ArrayList<Pair> arrayList = new ArrayList();
        synchronized (allConversations) {
            for (EMConversation eMConversation : allConversations.values()) {
                if (eMConversation.getAllMessages().size() != 0) {
                    arrayList.add(new Pair(Long.valueOf(eMConversation.getLastMessage().getMsgTime()), eMConversation));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            arrayList2.add((EMConversation) pair.second);
        }
        return arrayList2;
    }

    @JavascriptInterface
    public void showWebToast(String str, int i) {
        ToastUtil.showToastOneTime(this.contexts, str, i);
    }

    @JavascriptInterface
    public void showToastCloseView(String str, int i) {
        ToastUtil.showToastOneTime(this.contexts, str, i);
        this.contexts.finish();
    }

    @JavascriptInterface
    public void reload() {
        if (this.isX5Web) {
            this.x5WebView.post(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.25
                @Override // java.lang.Runnable
                public void run() {
                    if (WebviewInterfaceUtil.this.x5WebView.canGoBack()) {
                        WebviewInterfaceUtil.this.x5WebView.goBack();
                    } else {
                        WebviewInterfaceUtil.this.contexts.finish();
                    }
                }
            });
        } else {
            this.defultWebView.post(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.26
                @Override // java.lang.Runnable
                public void run() {
                    if (WebviewInterfaceUtil.this.defultWebView.canGoBack()) {
                        WebviewInterfaceUtil.this.defultWebView.goBack();
                    } else {
                        WebviewInterfaceUtil.this.contexts.finish();
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void refresh() {
        if (this.isX5Web) {
            this.x5WebView.post(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.27
                @Override // java.lang.Runnable
                public void run() {
                    WebviewInterfaceUtil.this.x5WebView.reload();
                }
            });
        } else {
            this.defultWebView.post(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.28
                @Override // java.lang.Runnable
                public void run() {
                    WebviewInterfaceUtil.this.defultWebView.reload();
                }
            });
        }
    }

    @JavascriptInterface
    public void showbadge() {
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.29
            @Override // java.lang.Runnable
            public void run() {
                if (WebviewInterfaceUtil.this.tipsMsg == null || WebviewInterfaceUtil.this.tipsMsg.getVisibility() != 4) {
                    return;
                }
                WebviewInterfaceUtil.this.tipsMsg.setVisibility(0);
            }
        });
    }

    @JavascriptInterface
    public void hidebadge() {
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.30
            @Override // java.lang.Runnable
            public void run() {
                if (WebviewInterfaceUtil.this.tipsMsg == null || WebviewInterfaceUtil.this.tipsMsg.getVisibility() != 0) {
                    return;
                }
                WebviewInterfaceUtil.this.tipsMsg.setVisibility(4);
            }
        });
    }

    @JavascriptInterface
    public void becomeVIP() {
        get_isvip();
    }

    private void get_isvip() {
        HashMap hashMap = new HashMap();
        hashMap.put("schoolid", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + this.contexts.getString(R.string.is_vip_url), hashMap, new ISHttpCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.31
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.pay_false);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                try {
                    onFailure(WebviewInterfaceUtil.this.contexts.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str) {
                if (!IsStringUtil.isEmpty(str)) {
                    if (Double.parseDouble(str) == WebviewInterfaceUtil.this.isvip_nogg) {
                        AlertUtil.showConfirmAlert(WebviewInterfaceUtil.this.contexts, 2131820695, (int) R.string.yes_vipuser, 2131820897);
                        return;
                    }
                    String valueOf = String.valueOf(SPUtils.get(WebviewInterfaceUtil.this.contexts, "yesvip_userid", ""));
                    String valueOf2 = String.valueOf(SPUtils.get(WebviewInterfaceUtil.this.contexts, "yesvip_schoolid", ""));
                    String valueOf3 = String.valueOf(SPUtils.get(WebviewInterfaceUtil.this.contexts, "yesvip_payname", ""));
                    String valueOf4 = String.valueOf(SPUtils.get(WebviewInterfaceUtil.this.contexts, "yesvip_paytype", ""));
                    if (valueOf == null || !valueOf.equals(WebviewInterfaceUtil.this.userID) || valueOf2 == null || !valueOf2.equals(WebviewInterfaceUtil.this.schoolID) || valueOf3 == null || valueOf3.equals("") || valueOf4 == null || valueOf4.equals("")) {
                        Activity activity = WebviewInterfaceUtil.this.contexts;
                        ISFirstWebviewActivity.startActvityWithViewName(activity, "getPaylistByParentpos.view", "payflag=" + str, "");
                        return;
                    }
                    AlertUtil.showConfirmAlert(WebviewInterfaceUtil.this.contexts, 2131820695, (int) R.string.pay_money, 2131820897);
                    return;
                }
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.pay_false);
            }
        });
    }

    @JavascriptInterface
    public void payVIP(String str) {
        if (str != null) {
            String[] split = str.split("@ispt@");
            if (split.length >= 3) {
                String str2 = split[0];
                String str3 = split[1];
                PayAllActivity.startPayActivity(this.contexts, str2, split[2], (String) null, (String) null, str3, ISPayConstant.PAY_FOR_VIP, "");
            }
        }
    }

    @JavascriptInterface
    public void payChatVIP(String str) {
        Log.e("cjqlog", "payChatVIP ");
        String[] split = str.split("@ispt@");
        if (split.length >= 3) {
            String str2 = split[0];
            String str3 = split[1];
            String str4 = split[2];
            try {
                if (IsStringUtil.isEmpty(str2)) {
                    str2 = "IS平台专线服务";
                }
                PayAllActivity.startPayActivity(this.contexts, URLDecoder.decode(str2, "UTF-8"), str4, "", "", str3, ISPayConstant.PAY_FOR_CHAT, "");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
    }

    @JavascriptInterface
    public void gotoMyISWithTwoParams(String str, String str2) {
        if (str == null || str.equals("")) {
            return;
        }
        if ("MonitorViewController".equals(str)) {
            String str3 = this.schoolID;
            if (str3 != null && UserInfoUtil.isEduUser(str3)) {
                Intent intent = new Intent(this.contexts, MonitorSchoolListActivity.class);
                if (str2 != null && !str2.equals("")) {
                    intent.putExtra("monitortype", str2);
                } else {
                    intent.putExtra("monitortype", str2);
                }
                intent.putExtra("schoolID", this.schoolID);
                intent.putExtra("userID", this.userID);
                this.contexts.startActivity(intent);
            } else {
                NewMonitorListLibActivity.startActivity(this.contexts);
            }
        }
        if ("NewMonitorViewController".equals(str)) {
            String str4 = this.schoolID;
            if (str4 != null && UserInfoUtil.isEduUser(str4)) {
                Intent intent2 = new Intent(this.contexts, MonitorSchoolListActivity.class);
                if (str2 != null && !str2.equals("")) {
                    intent2.putExtra("monitortype", str2);
                } else {
                    intent2.putExtra("monitortype", str2);
                }
                intent2.putExtra("schoolID", this.schoolID);
                intent2.putExtra("userID", this.userID);
                this.contexts.startActivity(intent2);
                return;
            }
            MultiChildMonitorListLibActivity.startActivity(this.contexts);
        } else if ("PlayMonitor".equals(str)) {
            NewMonitorListLibActivity.startActivity(this.contexts, str2);
        } else if ("ISFirstWebViewController".equals(str)) {
            Intent intent3 = new Intent(this.contexts, ISFirstWebviewActivity.class);
            intent3.putExtra("viewname", this.contexts.getString(R.string.myis_viewname_rayfiletest));
            this.contexts.startActivity(intent3);
        } else if ("infoquery.view".equals(str)) {
            SwitchActivity.startActivity(this.contexts);
        } else if ("CollectFingerController".equals(str)) {
            BTActivity.startActivity(this.contexts);
        } else if (str.contains("message/messageListAll.view")) {
            QuanActivity.startActivity((Context) this.contexts, false);
        } else if (str.contains("myCenter.view")) {
            SettingActivity.startActivity(this.contexts);
        } else if (str.contains("MailListViewController")) {
            PhonePersonMVPActivity.StartPhonePersonActivity(this.contexts);
        } else if (str.contains("dingweiKaoqin.view")) {
            KaoqinGroupListActivity.startMyActivity(this.contexts, 0);
        } else if (str.contains("homeschoolguardian.view")) {
            HomeSchoolRouteListActivity.startMyActivity(this.contexts);
        } else {
            ISFirstWebviewActivity.startActvityWithViewName(this.contexts, str, str2, "1");
        }
    }

    @JavascriptInterface
    public void gotoMyIS(String str) {
        if (str == null || str.equals("")) {
            return;
        }
        if ("MonitorViewController".equals(str)) {
            String str2 = this.schoolID;
            if (str2 != null && UserInfoUtil.isEduUser(str2)) {
                Intent intent = new Intent(this.contexts, MonitorSchoolListActivity.class);
                intent.putExtra("schoolID", this.schoolID);
                intent.putExtra("userID", this.userID);
                this.contexts.startActivity(intent);
                return;
            }
            NewMonitorListLibActivity.startActivity(this.contexts);
        } else if ("NewMonitorViewController".equals(str)) {
            String str3 = this.schoolID;
            if (str3 != null && UserInfoUtil.isEduUser(str3)) {
                Intent intent2 = new Intent(this.contexts, MonitorSchoolListActivity.class);
                intent2.putExtra("schoolID", this.schoolID);
                intent2.putExtra("userID", this.userID);
                this.contexts.startActivity(intent2);
                return;
            }
            MultiChildMonitorListLibActivity.startActivity(this.contexts);
        } else if ("ISFirstWebViewController".equals(str)) {
            Intent intent3 = new Intent(this.contexts, ISFirstWebviewActivity.class);
            intent3.putExtra("viewname", this.contexts.getString(R.string.myis_viewname_rayfiletest));
            this.contexts.startActivity(intent3);
        } else if ("infoquery.view".equals(str)) {
            SwitchActivity.startActivity(this.contexts);
        } else if ("CollectFingerController".equals(str)) {
            BTActivity.startActivity(this.contexts);
        } else if (str.contains("message/messageListAll.view")) {
            QuanActivity.startActivity((Context) this.contexts, false);
        } else if (str.contains("myCenter.view")) {
            SettingActivity.startActivity(this.contexts);
        } else if (str.contains("MailListViewController")) {
            PhonePersonMVPActivity.StartPhonePersonActivity(this.contexts);
        } else if ("dxOA".equals(str)) {
            Activity activity = this.contexts;
            if (FindPackage.findByPackageName(activity, activity.getString(R.string.dxoa_package)).booleanValue()) {
                Activity activity2 = this.contexts;
                FindPackage.startApp(activity2, activity2.getString(R.string.dxoa_package), this.contexts.getString(R.string.dxoa_openerror));
                return;
            }
            Activity activity3 = this.contexts;
            FindPackage.showDownloadAppAlert(activity3, activity3.getString(2131820695), this.contexts.getString(R.string.dxoa_message), ISUrlConstant.DXOA_APK_URL, this.contexts.getString(R.string.dxoa_package));
        } else if (str.contains("dingweiKaoqin.view")) {
            KaoqinGroupListActivity.startMyActivity(this.contexts, 0);
        } else if (str.contains("homeschoolguardian.view")) {
            HomeSchoolRouteListActivity.startMyActivity(this.contexts);
        } else {
            ISFirstWebviewActivity.startActvityWithViewName(this.contexts, str, "", "1");
        }
    }

    @JavascriptInterface
    public void landscapePage(String str, String str2) {
        ISLandscapeWebviewActivity.startActvityWithViewName(this.contexts, str, str2);
    }

    @JavascriptInterface
    public void openSubordinatePhoneDirectory(String str) {
        PhonePersonMVPActivity.StartPhonePersonActivity(this.contexts, str);
    }

    @JavascriptInterface
    public void gotoMyX5ISWithViewName(String str, String str2) {
        ISX5WebviewActivity.startActvityWithViewName(this.contexts, str, str2, "");
    }

    @JavascriptInterface
    public void gotoMyISLandscape(String str, String str2, String str3) {
        ISFirstWebviewActivity.startActvityWithViewName(this.contexts, str, str2, str3);
    }

    @JavascriptInterface
    public void gotoMyX5ISWithUrl(String str) {
        ISX5WebviewActivity.startActivityWithUrl(this.contexts, str, "", "");
    }

    @JavascriptInterface
    public void recognizeQrcode(String str) {
        Glide.with(this.contexts).load(str).asBitmap().dontAnimate().into((BitmapRequestBuilder<String, Bitmap>) new SimpleTarget<Bitmap>(Integer.MIN_VALUE, Integer.MIN_VALUE) { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.32
            @Override // com.bumptech.glide.request.target.Target
            public void onResourceReady(Bitmap bitmap, GlideAnimation glideAnimation) {
                RecognizeQrcodeUtil recognizeQrcodeUtil = new RecognizeQrcodeUtil(WebviewInterfaceUtil.this.contexts);
                recognizeQrcodeUtil.showAtLocation(WebviewInterfaceUtil.this.contexts.findViewById(WebviewInterfaceUtil.this.titleViewId), 81, 0, 0);
                recognizeQrcodeUtil.recognizeQrcode(bitmap);
            }
        });
    }

    @JavascriptInterface
    public void qrcodeScan(String str, String str2, String str3) {
        ScanQrcodeActivity.startActivity(this.contexts, str, str2, str3, -1);
    }

    @JavascriptInterface
    public void dakakaoqin(String str, String str2) {
        if (Build.VERSION.SDK_INT < 27) {
            requestDakakaoqin(str, str2);
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821557), new AnonymousClass33(str, str2), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.34
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.34.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
        } else if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(this.contexts)) {
            requestDakakaoqin(str, str2);
        } else {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(this.contexts.getString(2131821559));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.35
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                    if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                        WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                    }
                }
            });
            iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.36
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.36.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
            iSAlertDialog.show();
        }
    }

    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$33  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass33 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$param1;
        final /* synthetic */ String val$param2;

        AnonymousClass33(String str, String str2) {
            this.val$param1 = str;
            this.val$param2 = str2;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new AnonymousClass2()).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.1
                public void onAction(List<String> list) {
                    if (Build.VERSION.SDK_INT < 27) {
                        WebviewInterfaceUtil.this.requestDakakaoqin(AnonymousClass33.this.val$param1, AnonymousClass33.this.val$param2);
                        return;
                    }
                    if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821557));
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                            }
                        });
                        iSAlertDialog2.show();
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821557);
                    }
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            }).start();
        }

        /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$33$2  reason: invalid class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        class AnonymousClass2 implements Action {
            AnonymousClass2() {
            }

            public void onAction(List<String> list) {
                if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(WebviewInterfaceUtil.this.contexts)) {
                    WebviewInterfaceUtil.this.requestDakakaoqin(AnonymousClass33.this.val$param1, AnonymousClass33.this.val$param2);
                    return;
                }
                ISAlertDialog iSAlertDialog = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821559));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.2.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                            WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.2.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.33.2.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (WebviewInterfaceUtil.this.isX5Web) {
                                    WebviewInterfaceUtil.this.x5WebView.reload();
                                } else {
                                    WebviewInterfaceUtil.this.defultWebView.reload();
                                }
                            }
                        });
                    }
                });
                iSAlertDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestDakakaoqin(String str, String str2) {
        String str3;
        PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this.contexts);
        String str4 = this.schoolIP + this.contexts.getString(R.string.myis_kaoqin);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.app.getLoginInfo().getSchoolID());
        hashMap.put("userID", this.app.getLoginInfo().getUserID());
        hashMap.put("setid", str);
        hashMap.put("ip", phoneInfo.getWifiMAC());
        hashMap.put("mac", phoneInfo.getPhoneID());
        hashMap.put("id", str2);
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this.contexts));
        if (Build.MODEL == null) {
            str3 = this.contexts.getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str3 = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str3 = Build.MODEL;
        } else {
            str3 = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str3);
        ISHttpUtils.post(str4, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.37
            public void onCancelled() {
            }

            public void onFail(int i, String str5) {
            }

            public void onFail(String str5, String str6) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str5) {
                try {
                    final String string = new JSONObject(str5).getString("describe");
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.37.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, string);
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Object[0]);
    }

    @JavascriptInterface
    public void dakakaoqinNew(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT < 27) {
            requestDakakaoqinNew(str, str2, str3);
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821559), new AnonymousClass38(str, str2, str3), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.39
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.39.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
        } else if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(this.contexts)) {
            requestDakakaoqinNew(str, str2, str3);
        } else {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(this.contexts.getString(2131821559));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.40
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                    if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                        WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                    }
                }
            });
            iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.41
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.41.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
            iSAlertDialog.show();
        }
    }

    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$38  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass38 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$groupid;
        final /* synthetic */ String val$param1;
        final /* synthetic */ String val$param2;

        AnonymousClass38(String str, String str2, String str3) {
            this.val$param1 = str;
            this.val$param2 = str2;
            this.val$groupid = str3;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new AnonymousClass2()).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.1
                public void onAction(List<String> list) {
                    if (Build.VERSION.SDK_INT < 27) {
                        WebviewInterfaceUtil.this.requestDakakaoqinNew(AnonymousClass38.this.val$param1, AnonymousClass38.this.val$param2, AnonymousClass38.this.val$groupid);
                        return;
                    }
                    if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821559));
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                            }
                        });
                        iSAlertDialog2.show();
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821559);
                    }
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            }).start();
        }

        /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$38$2  reason: invalid class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        class AnonymousClass2 implements Action {
            AnonymousClass2() {
            }

            public void onAction(List<String> list) {
                if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(WebviewInterfaceUtil.this.contexts)) {
                    WebviewInterfaceUtil.this.requestDakakaoqinNew(AnonymousClass38.this.val$param1, AnonymousClass38.this.val$param2, AnonymousClass38.this.val$groupid);
                    return;
                }
                ISAlertDialog iSAlertDialog = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821559));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.2.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                            WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.2.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.38.2.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (WebviewInterfaceUtil.this.isX5Web) {
                                    WebviewInterfaceUtil.this.x5WebView.reload();
                                } else {
                                    WebviewInterfaceUtil.this.defultWebView.reload();
                                }
                            }
                        });
                    }
                });
                iSAlertDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestDakakaoqinNew(String str, String str2, String str3) {
        String str4;
        PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this.contexts);
        String str5 = this.schoolIP + this.contexts.getString(R.string.myis_kaoqin_new);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.app.getLoginInfo().getSchoolID());
        hashMap.put("userID", this.app.getLoginInfo().getUserID());
        hashMap.put("setid", str);
        hashMap.put("ip", phoneInfo.getWifiMAC());
        hashMap.put("mac", phoneInfo.getPhoneID());
        hashMap.put("id", str2);
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this.contexts));
        if (Build.MODEL == null) {
            str4 = this.contexts.getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str4 = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str4 = Build.MODEL;
        } else {
            str4 = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str4);
        hashMap.put("groupid", str3);
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ISHttpUtils.post(str5, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.42
            public void onCancelled() {
            }

            public void onFail(int i, String str6) {
            }

            public void onFail(String str6, String str7) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str6) {
                try {
                    final String string = new JSONObject(str6).getString("describe");
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.42.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, string);
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Object[0]);
    }

    @JavascriptInterface
    public void schoolGateGuard(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT < 27) {
            requestSchoolGateGuard(str, str2, str3);
        } else if (ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this.contexts, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            Activity activity = this.contexts;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821559), new AnonymousClass43(str, str2, str3), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.44
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.44.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
        } else if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(this.contexts)) {
            requestSchoolGateGuard(str, str2, str3);
        } else {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(this.contexts.getString(2131821559));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.45
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                    if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                        WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                    }
                }
            });
            iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.46
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.46.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            });
            iSAlertDialog.show();
        }
    }

    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$43  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass43 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$templateID;
        final /* synthetic */ String val$templateName;
        final /* synthetic */ String val$typeName;

        AnonymousClass43(String str, String str2, String str3) {
            this.val$templateID = str;
            this.val$templateName = str2;
            this.val$typeName = str3;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new AnonymousClass2()).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.1
                public void onAction(List<String> list) {
                    if (Build.VERSION.SDK_INT < 27) {
                        WebviewInterfaceUtil.this.requestSchoolGateGuard(AnonymousClass43.this.val$templateID, AnonymousClass43.this.val$templateName, AnonymousClass43.this.val$typeName);
                        return;
                    }
                    if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821559));
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                            }
                        });
                        iSAlertDialog2.show();
                    } else {
                        ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821559);
                    }
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                }
            }).start();
        }

        /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$43$2  reason: invalid class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        class AnonymousClass2 implements Action {
            AnonymousClass2() {
            }

            public void onAction(List<String> list) {
                if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(WebviewInterfaceUtil.this.contexts)) {
                    WebviewInterfaceUtil.this.requestSchoolGateGuard(AnonymousClass43.this.val$templateID, AnonymousClass43.this.val$templateName, AnonymousClass43.this.val$typeName);
                    return;
                }
                ISAlertDialog iSAlertDialog = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821559));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.2.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                            WebviewInterfaceUtil.this.contexts.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.2.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.43.2.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (WebviewInterfaceUtil.this.isX5Web) {
                                    WebviewInterfaceUtil.this.x5WebView.reload();
                                } else {
                                    WebviewInterfaceUtil.this.defultWebView.reload();
                                }
                            }
                        });
                    }
                });
                iSAlertDialog.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestSchoolGateGuard(String str, String str2, String str3) {
        String str4;
        PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this.contexts);
        String str5 = this.schoolIP + this.contexts.getString(R.string.myis_zhiqin);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.app.getLoginInfo().getSchoolID());
        hashMap.put("userID", this.app.getLoginInfo().getUserID());
        hashMap.put("templateID", str);
        hashMap.put("ip", phoneInfo.getWifiMAC());
        hashMap.put("mac", phoneInfo.getPhoneID());
        hashMap.put("templateName", str2);
        hashMap.put("typeName", str3);
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this.contexts));
        if (Build.MODEL == null) {
            str4 = this.contexts.getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str4 = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str4 = Build.MODEL;
        } else {
            str4 = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str4);
        ISHttpUtils.post(str5, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.47
            public void onCancelled() {
            }

            public void onFail(int i, String str6) {
            }

            public void onFail(String str6, String str7) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str6) {
                try {
                    final String string = new JSONObject(str6).getString("describe");
                    WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.47.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, string);
                            if (WebviewInterfaceUtil.this.isX5Web) {
                                WebviewInterfaceUtil.this.x5WebView.reload();
                            } else {
                                WebviewInterfaceUtil.this.defultWebView.reload();
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Object[0]);
    }

    @JavascriptInterface
    public void sendYWMessage(final String str, final String str2, final String str3) {
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.48
            @Override // java.lang.Runnable
            public void run() {
                Gson gson = new Gson();
                SendYWMessageJsonBean sendYWMessageJsonBean = (SendYWMessageJsonBean) gson.fromJson(str3, SendYWMessageJsonBean.class);
                if (sendYWMessageJsonBean == null) {
                    return;
                }
                EMMessage eMMessage = null;
                String msgtype = sendYWMessageJsonBean.getMsgtype();
                msgtype.hashCode();
                char c = 65535;
                switch (msgtype.hashCode()) {
                    case 115312:
                        if (msgtype.equals("txt")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3321850:
                        if (msgtype.equals("link")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1193677354:
                        if (msgtype.equals("linkCard")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        break;
                    case 1:
                        eMMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
                        EMCustomMessageBody eMCustomMessageBody = new EMCustomMessageBody("ISLinkMessage");
                        try {
                            LinkMessageJsonBean linkMessageJsonBean = (LinkMessageJsonBean) gson.fromJson(sendYWMessageJsonBean.getContent(), LinkMessageJsonBean.class);
                            HashMap hashMap = new HashMap();
                            hashMap.put("customizeMessageType", "ISLinkMessage");
                            hashMap.put("summary", "[" + sendYWMessageJsonBean.getSummary() + "]");
                            hashMap.put("linkUrl", String.valueOf(linkMessageJsonBean.getLinkUrl()));
                            hashMap.put("imgUrl", String.valueOf(linkMessageJsonBean.getImgUrl()));
                            hashMap.put("contentStr", String.valueOf(linkMessageJsonBean.getContentStr()));
                            eMCustomMessageBody.setParams(hashMap);
                            eMMessage.addBody(eMCustomMessageBody);
                            eMMessage.setTo(str);
                            if (IsStringUtil.isEmpty(str2)) {
                                eMMessage.setChatType(EMMessage.ChatType.GroupChat);
                            } else {
                                eMMessage.setChatType(EMMessage.ChatType.Chat);
                            }
                            break;
                        } catch (Exception e) {
                            e.printStackTrace();
                            break;
                        }
                    case 2:
                        eMMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
                        EMCustomMessageBody eMCustomMessageBody2 = new EMCustomMessageBody("ISLinkCardMessage");
                        try {
                            LinkCardMessageJsonBean linkCardMessageJsonBean = (LinkCardMessageJsonBean) gson.fromJson(sendYWMessageJsonBean.getContent(), LinkCardMessageJsonBean.class);
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("customizeMessageType", "ISLinkCardMessage");
                            hashMap2.put("summary", "[" + sendYWMessageJsonBean.getSummary() + "]");
                            hashMap2.put("linkUrl", String.valueOf(linkCardMessageJsonBean.getLinkUrl()));
                            hashMap2.put("imgUrl", String.valueOf(linkCardMessageJsonBean.getImgUrl()));
                            hashMap2.put("iconUrl", String.valueOf(linkCardMessageJsonBean.getIconUrl()));
                            hashMap2.put("titleStr", String.valueOf(linkCardMessageJsonBean.getTitleStr()));
                            hashMap2.put("contentStr", String.valueOf(linkCardMessageJsonBean.getContentStr()));
                            eMCustomMessageBody2.setParams(hashMap2);
                            eMMessage.addBody(eMCustomMessageBody2);
                            eMMessage.setTo(str);
                            if (IsStringUtil.isEmpty(str2)) {
                                eMMessage.setChatType(EMMessage.ChatType.GroupChat);
                            } else {
                                eMMessage.setChatType(EMMessage.ChatType.Chat);
                            }
                            break;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            break;
                        }
                    default:
                        return;
                }
                if (eMMessage != null) {
                    eMMessage.setAttribute("ChatUserId", WebviewInterfaceUtil.this.userID);
                    eMMessage.setAttribute("ChatUserNick", WebviewInterfaceUtil.this.chatName);
                    eMMessage.setAttribute("ChatUserPic", WebviewInterfaceUtil.this.userImage);
                    EMClient.getInstance().chatManager().sendMessage(eMMessage);
                }
                WebviewInterfaceUtil.this.closeView();
            }
        });
    }

    @JavascriptInterface
    public void gotoHxSingleChat(final String str, final String str2, final String str3) {
        final LoginResultInfoBean loginInfo = this.app.getLoginInfo();
        if ("1".equals(this.chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && "教师".equals(this.userType))) {
            Log.i("cjqlog", "gotoHxSingleChat ");
            if (EMClient.getInstance().isConnected()) {
                ChattingActivity.startSignChat(this.contexts, str, str2, str3);
                return;
            }
            final ProgressDialog progressDialog = new ProgressDialog(this.contexts);
            progressDialog.setMessage(this.contexts.getString(R.string.chat_init_loading));
            progressDialog.setCancelable(true);
            progressDialog.show();
            final HashMap hashMap = new HashMap();
            hashMap.put("nickname", this.chatName);
            hashMap.put("userid", this.userID);
            hashMap.put("slid", this.schoolID);
            ChatOperationUtil.initChat(this.contexts, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.49
                public void onProgress() {
                }

                public void onSuccess() {
                    progressDialog.dismiss();
                    loginInfo.setChatUserId(String.valueOf(hashMap.get("huanxinID")));
                    loginInfo.setChatPassword(String.valueOf(hashMap.get("password")));
                    loginInfo.setChatName(WebviewInterfaceUtil.this.chatName);
                    ChattingActivity.startSignChat(WebviewInterfaceUtil.this.contexts, str, str2, str3);
                }

                public void onFail() {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821470);
                    progressDialog.dismiss();
                }
            });
        } else if ("2".equals(this.chatType) || "0".equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && !"教师".equals(this.userType))) {
            ToastUtil.showToast(this.contexts, (int) R.string.no_pay_for_chat);
        } else {
            ToastUtil.showToast(this.contexts, "未知的类型");
        }
    }

    @JavascriptInterface
    public void dial(String str) {
        String replaceAll = str.replaceAll("\\s*", "");
        if (replaceAll != null) {
            if (replaceAll.contains(",")) {
                String[] split = replaceAll.split(",");
                AlertDialog.Builder builder = new AlertDialog.Builder(this.contexts);
                builder.setTitle(2131820861);
                String[] strArr = new String[split.length];
                for (int i = 0; i < split.length; i++) {
                    strArr[i] = this.contexts.getString(R.string.alert_dial) + split[i];
                }
                builder.setItems(strArr, new AnonymousClass50(split));
                builder.create();
                builder.show();
                return;
            } else if (isPhoneNumber(replaceAll)) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
                iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_dial) + replaceAll);
                iSAlertDialog.setPositiveButton(2131820897, new AnonymousClass51(replaceAll));
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.show();
                return;
            } else {
                ToastUtil.showToast(this.contexts, (int) R.string.smsmsg3);
                return;
            }
        }
        ToastUtil.showToast(this.contexts, (int) R.string.smsmsg3);
    }

    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$50  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass50 implements DialogInterface.OnClickListener {
        final /* synthetic */ String[] val$phoneArrays;

        AnonymousClass50(String[] strArr) {
            this.val$phoneArrays = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String str = this.val$phoneArrays[i];
            final Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + str));
            if (ContextCompat.checkSelfPermission(WebviewInterfaceUtil.this.contexts, "android.permission.CALL_PHONE") != 0) {
                PermissionDialog.showPermissionDialog(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.contexts.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.50.1
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.CALL_PHONE"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.50.1.2
                            public void onAction(List<String> list) {
                                if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                                    WebviewInterfaceUtil.this.contexts.startActivity(intent);
                                } else {
                                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                                }
                            }
                        }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.50.1.1
                            public void onAction(List<String> list) {
                                if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.CALL_PHONE"})) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                    ISAlertDialog iSAlertDialog2 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                    iSAlertDialog2.setTitle(2131820695);
                                    iSAlertDialog2.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821552));
                                    iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.50.1.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.execute();
                                        }
                                    });
                                    iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.50.1.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            iSAlertDialog3.dismiss();
                                            permissionSetting.cancel();
                                        }
                                    });
                                    iSAlertDialog2.show();
                                    return;
                                }
                                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821552);
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                WebviewInterfaceUtil.this.contexts.startActivity(intent);
            } else {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
            }
        }
    }

    /* renamed from: com.example.is.utils.tool.WebviewInterfaceUtil$51  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass51 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$finalPhone;

        AnonymousClass51(String str) {
            this.val$finalPhone = str;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            final Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + this.val$finalPhone));
            if (ContextCompat.checkSelfPermission(WebviewInterfaceUtil.this.contexts, "android.permission.CALL_PHONE") != 0) {
                PermissionDialog.showPermissionDialog(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.contexts.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.51.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        iSAlertDialog2.dismiss();
                        AndPermission.with(WebviewInterfaceUtil.this.contexts).permission(new String[]{"android.permission.CALL_PHONE"}).onGranted(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.51.1.2
                            public void onAction(List<String> list) {
                                if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                                    WebviewInterfaceUtil.this.contexts.startActivity(intent);
                                } else {
                                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
                                }
                            }
                        }).onDenied(new Action() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.51.1.1
                            public void onAction(List<String> list) {
                                if (AndPermission.hasAlwaysDeniedPermission(WebviewInterfaceUtil.this.contexts, new String[]{"android.permission.CALL_PHONE"})) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(WebviewInterfaceUtil.this.contexts);
                                    ISAlertDialog iSAlertDialog3 = new ISAlertDialog(WebviewInterfaceUtil.this.contexts, 2131886361);
                                    iSAlertDialog3.setTitle(2131820695);
                                    iSAlertDialog3.setMessage(WebviewInterfaceUtil.this.contexts.getString(2131821552));
                                    iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.51.1.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting.execute();
                                        }
                                    });
                                    iSAlertDialog3.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.51.1.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting.cancel();
                                        }
                                    });
                                    iSAlertDialog3.show();
                                    return;
                                }
                                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131821552);
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else if (AppInfoUtil.isIntentAvaileble(WebviewInterfaceUtil.this.contexts, intent)) {
                WebviewInterfaceUtil.this.contexts.startActivity(intent);
            } else {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, 2131820715);
            }
        }
    }

    private boolean isPhoneNumber(String str) {
        return Pattern.compile("^[1]([3-8]{1}[0-9]{1})[0-9]{8}$").matcher(str).find();
    }

    @JavascriptInterface
    public void showBigImage(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        BigPhotoViewActivity.startActivity(this.contexts, arrayList, 0);
    }

    @JavascriptInterface
    public void showBigImageNew(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (str2 != null) {
            Collections.addAll(arrayList, str2.split(i.b));
        }
        int i = 0;
        if (str != null && BaseStringUtil.isNumeric(str)) {
            i = Integer.parseInt(str);
        }
        BigPhotoViewActivity.startActivity(this.contexts, arrayList, i);
    }

    @JavascriptInterface
    public void wxAuth(String str) {
        Platform platform = ShareSDK.getPlatform(Wechat.NAME);
        if (platform.isAuthValid()) {
            bindingUnionID(platform.getDb().get("unionid"));
        } else {
            platform.setPlatformActionListener(new PlatformActionListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.52
                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onCancel(Platform platform2, int i) {
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onError(Platform platform2, int i, Throwable th) {
                    th.printStackTrace();
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onComplete(Platform platform2, int i, HashMap<String, Object> hashMap) {
                    if (i == 8) {
                        WebviewInterfaceUtil.this.bindingUnionID(platform2.getDb().get("unionid"));
                    }
                }
            });
        }
        platform.SSOSetting(false);
        platform.showUser(null);
    }

    @JavascriptInterface
    public void shareISLearn(String str, String str2, String str3) {
        Platform[] platformList;
        OnekeyShare onekeyShare = new OnekeyShare();
        for (Platform platform : ShareSDK.getPlatformList()) {
            if (!Wechat.NAME.equals(platform.getName()) && !WechatMoments.NAME.equals(platform.getName())) {
                onekeyShare.addHiddenPlatform(platform.getName());
            }
        }
        onekeyShare.disableSSOWhenAuthorize();
        onekeyShare.setTitle(str3);
        onekeyShare.setText(str3);
        if (str == null || str.equals("")) {
            onekeyShare.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
        } else {
            onekeyShare.setImageUrl(str);
        }
        onekeyShare.setUrl(str2);
        onekeyShare.setSilent(true);
        onekeyShare.show(this.contexts);
    }

    @JavascriptInterface
    public void goToIslearnPay(String str, String str2, String str3, String str4, String str5) {
        try {
            String decode = URLDecoder.decode(str2, "UTF-8");
            HashMap hashMap = new HashMap();
            hashMap.put("productUUid", str3);
            hashMap.put("userUUid", str5);
            PayAllActivity.startPayActivity(this.contexts, decode, str4, (String) null, (String) null, "永久有效", ISPayConstant.PAY_FOR_STUDY, hashMap);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void goToIsshopPay(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            String decode = URLDecoder.decode(str2, "UTF-8");
            HashMap hashMap = new HashMap();
            hashMap.put("productId", str3);
            hashMap.put(UserBox.TYPE, str6);
            hashMap.put("addressId", str4);
            PayAllActivity.startPayActivity(this.contexts, decode, str5, (String) null, (String) null, "永久有效", ISPayConstant.PAY_FOR_SHOPPING, hashMap);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void aliH5Pay(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
        } catch (UnsupportedEncodingException e) {
            e = e;
        }
        try {
            PayGoneActivity.startPayActivity(this.contexts, URLDecoder.decode(str, "UTF-8"), str2, "", "", str3, str4, str5, str6);
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void goToPayWithTarget(String str, String str2, String str3, String str4, String str5) {
        try {
            PayAllActivity.startPayActivity(this.contexts, URLDecoder.decode(str, "UTF-8"), str2, "", "", str3, str4, str5);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindingUnionID(String str) {
        final ProgressDialog progressDialog = new ProgressDialog(this.contexts);
        progressDialog.setMessage(this.contexts.getString(R.string.islearn_toast_binding));
        progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("unionid", str);
        hashMap.put("schoolid", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.post(ISConstant.HTML5_ISLEARN_PREFIX + this.contexts.getString(R.string.islearn_binding_unionid), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.53
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                try {
                    String string = new JSONObject(str2).getString("flag");
                    if (string == null || !"true".equals(string)) {
                        return;
                    }
                    ((ISFirstWebviewActivity) WebviewInterfaceUtil.this.contexts).mWebView.loadUrl("javascript:;wxAuth();");
                } catch (JSONException e) {
                    e.printStackTrace();
                    progressDialog.dismiss();
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.islearn_toast_binding_fail);
                }
            }

            public void onFail(String str2, String str3) {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.islearn_toast_binding_fail);
            }

            public void onFail(int i, String str2) {
                ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.islearn_toast_binding_fail);
            }

            public void onFinish() {
                progressDialog.dismiss();
            }
        }, new Object[0]);
    }

    @JavascriptInterface
    public void exit(String str) {
        Calendar calendar = Calendar.getInstance();
        String str2 = "" + calendar.get(1) + (calendar.get(2) + 1) + calendar.get(5);
        if (str2.equals("")) {
            return;
        }
        back_home(str2);
    }

    @JavascriptInterface
    public void openGroup() {
        QuanActivity.startActivity((Context) this.contexts, false);
    }

    @JavascriptInterface
    public void openApk(String str, String str2) {
        if (IsStringUtil.isEmpty(str2)) {
            return;
        }
        if (str == null) {
            str = "";
        }
        BlockAppUtil.startSanAPK(this.contexts, str2, str);
    }

    @JavascriptInterface
    public void gotoPlay(String str) {
        String[] split = str.split("@ispt@");
        if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith("rtmp://") || str.startsWith(JPushConstants.HTTPS_PRE) || str.startsWith("rtsp://")) {
            gotoPlayer(str, "");
        } else if (split.length >= 5) {
            String str2 = split[0];
            final String decode = URLDecoder.decode(split[1]);
            final String str3 = split[2];
            String str4 = split[3];
            String str5 = split[4];
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("schoolIDforPay", str4);
                jSONObject.put("userIDforPay", str5);
                jSONObject.put("videoid", str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Activity activity = this.contexts;
            ISAlertDialog.createDialog(activity, 2131820695, activity.getString(R.string.class_video_need_pay, new Object[]{str3}), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.54
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    PayAllActivity.startPayActivity(WebviewInterfaceUtil.this.contexts, decode, str3, "", "", "永久有效", ISPayConstant.PAY_FOR_VIDEO, jSONObject.toString());
                }
            }, 2131820797, (ISAlertDialog.OnClickListener) null).show();
        }
    }

    @JavascriptInterface
    public void gotoPlayer(String str, String str2) {
        if (str == null || str.equals("")) {
            return;
        }
        if (FileUtils.isVideoFile(str.split("\\?")[0])) {
            HashMap hashMap = new HashMap();
            hashMap.put("needfull", false);
            hashMap.put("play_landscape", true);
            VideoPlayActivity.startActivity(this.contexts, null, str, 0, hashMap, 1234);
            return;
        }
        ToastUtil.showToast(this.contexts, (int) R.string.is_not_video);
    }

    @JavascriptInterface
    public void gotosetting() {
        Intent intent = new Intent();
        intent.setAction("android.settings.WIFI_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this.contexts, intent)) {
            this.contexts.startActivity(intent);
        } else {
            ToastUtil.showToast(this.contexts, 2131820715);
        }
    }

    @JavascriptInterface
    public void updateFollow(String str, String str2) {
        if (IsStringUtil.isEmpty(str2)) {
            return;
        }
        ISApplication iSApplication = (ISApplication) this.contexts.getApplication();
        if (str2.equals("0")) {
            iSApplication.getQuanAttentionChangeMap().put(str, "unfollow");
        } else if (str2.equals("1")) {
            iSApplication.getQuanAttentionChangeMap().put(str, "attention");
            Log.e("cjqlog", "updateFollow ");
        }
    }

    @JavascriptInterface
    public void gotoBluetoothTemperature() {
        TemperatureActivity.startActivity(this.contexts);
    }

    private void back_home(String str) {
        final String md5Coding = MDCodingUtil.md5Coding("ispad" + str);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.contexts);
        builder.setTitle(R.string.alert_quit);
        final View inflate = LayoutInflater.from(this.contexts).inflate(R.layout.back_home_layout, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.back_home_ed);
        builder.setView(inflate);
        editText.setInputType(0);
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.55
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                EditText editText2 = editText;
                editText2.setSelection(editText2.getText().toString().length());
                if (KeyboardUtil.keyboardView != null) {
                    KeyboardUtil.showKeyboard();
                    return false;
                }
                new KeyboardUtil(inflate, WebviewInterfaceUtil.this.contexts, editText);
                KeyboardUtil.showKeyboard();
                return false;
            }
        });
        builder.setNegativeButton(2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.56
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = editText.getText().toString();
                String substring = md5Coding.substring(0, 6);
                if (obj.equals("")) {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.pwd_empty_and_entry);
                } else if (obj.equals(substring)) {
                    ISConstant.SHOW_NAR = true;
                    PhoneInfoUtil.showBar(WebviewInterfaceUtil.this.contexts);
                    BlockAppUtil.startSanAPK(WebviewInterfaceUtil.this.contexts, "com.xckj.blockapp", "http://app.ispt.com.cn/APP/block.apk");
                }
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setPositiveButton(2131820797, new DialogInterface.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.57
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                KeyboardUtil.keyboardView = null;
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    @JavascriptInterface
    public void gotoSyncScreen() {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + this.contexts.getString(R.string.method_get_class_ip), hashMap, new ISHttpCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.58
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.58.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Intent intent = new Intent("com.bcts.interface.synscreen.user");
                            intent.putExtra("opt_type", PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START);
                            intent.putExtra("uuidString", WebviewInterfaceUtil.this.schoolID + "_" + WebviewInterfaceUtil.this.userID);
                            intent.putExtra("roleid", "0");
                            intent.putExtra("synctime", Long.toString(System.currentTimeMillis()));
                            intent.putExtra("localfirst", false);
                            intent.putExtra("classserviceip", WebviewInterfaceUtil.SyncScreenIP);
                            intent.setPackage("com.bcts.homework");
                            ServiceUtil.startService(WebviewInterfaceUtil.this.contexts, intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.sync_screen_failed);
                        }
                    }
                });
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                try {
                    onFailure(WebviewInterfaceUtil.this.contexts.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(final String str) {
                WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.58.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Intent intent = new Intent("com.bcts.interface.synscreen.user");
                            intent.putExtra("opt_type", PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START);
                            intent.putExtra("uuidString", WebviewInterfaceUtil.this.schoolID + "_" + WebviewInterfaceUtil.this.userID);
                            intent.putExtra("roleid", "0");
                            intent.putExtra("synctime", Long.toString(System.currentTimeMillis()));
                            intent.putExtra("localfirst", false);
                            intent.putExtra("classserviceip", str);
                            intent.setPackage("com.bcts.homework");
                            ServiceUtil.startService(WebviewInterfaceUtil.this.contexts, intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                            ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.sync_screen_failed);
                        }
                    }
                });
            }
        });
    }

    @JavascriptInterface
    public void revocationTactics() {
        SPUtils.put(this.contexts, "isAgreeTactics", false);
        ActivityController.finishAll();
    }

    @JavascriptInterface
    public void loadWXMiniProgram(final String str, final String str2) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
        iSAlertDialog.setIcon((int) R.drawable.isabout);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(this.contexts.getString(R.string.alert_will_goto_wx_mini_program));
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.59
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                IWXAPI createWXAPI = WXAPIFactory.createWXAPI(WebviewInterfaceUtil.this.contexts, "wx76b33beb9b123912");
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = str;
                req.path = str2;
                req.miniprogramType = 0;
                createWXAPI.sendReq(req);
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    @JavascriptInterface
    public void shareUrlToWechat(String str, String str2) {
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this.contexts, "wx76b33beb9b123912", false);
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = str;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        wXMediaMessage.title = str2;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = System.currentTimeMillis() + "";
        req.message = wXMediaMessage;
        req.scene = 0;
        createWXAPI.sendReq(req);
    }

    @JavascriptInterface
    public void unSupportFunctionAlert(final String str) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.contexts, 2131886361);
        iSAlertDialog.setIcon((int) R.drawable.isabout);
        iSAlertDialog.setTitle((int) R.string.nonsupport_function);
        iSAlertDialog.setMessage(this.contexts.getString(R.string.support_in_some_version, new Object[]{str}));
        iSAlertDialog.setNegativeButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.setPositiveButton((int) R.string.setting_update, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.60
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                if (!WebviewInterfaceUtil.this.needUpdate) {
                    ToastUtil.showToast(WebviewInterfaceUtil.this.contexts, (int) R.string.toast_zuixin);
                    return;
                }
                AppUpdateUtil.showUpdateAlert(WebviewInterfaceUtil.this.contexts, WebviewInterfaceUtil.this.contexts.getString(R.string.updateAlert), WebviewInterfaceUtil.this.updatePrompt, Float.parseFloat(WebviewInterfaceUtil.this.version), "http://app.ispt.com.cn/APP/ISandroid.apk".replace(".apk", "") + "_" + str + ".apk", WebviewInterfaceUtil.this.compelUpdate);
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    @JavascriptInterface
    public void reloadX5() {
        QbSdk.reset(this.contexts);
        QbSdk.setDownloadWithoutWifi(true);
        final QbSdk.PreInitCallback preInitCallback = new QbSdk.PreInitCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.61
            public void onCoreInitFinished() {
            }

            public void onViewInitFinished(boolean z) {
                Log.e(PushConstants.EXTRA_APPLICATION_PENDING_INTENT, " onViewInitFinished is " + z);
            }
        };
        QbSdk.setTbsListener(new TbsListener() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.62
            public void onDownloadProgress(int i) {
            }

            public void onDownloadFinish(int i) {
                WebviewInterfaceUtil.this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.62.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (WebviewInterfaceUtil.this.loadX5Dialog != null) {
                            WebviewInterfaceUtil.this.loadX5Dialog.dismiss();
                        }
                    }
                });
            }

            public void onInstallFinish(int i) {
                QbSdk.initX5Environment(WebviewInterfaceUtil.this.contexts.getApplicationContext(), new QbSdk.PreInitCallback() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.62.2
                    public void onCoreInitFinished() {
                    }

                    public void onViewInitFinished(boolean z) {
                        Log.e("cjqlog", "onCoreInitFinished " + z);
                    }
                });
                QbSdk.initX5Environment(WebviewInterfaceUtil.this.contexts, preInitCallback);
            }
        });
        TbsDownloader.startDownload(this.contexts, true);
        this.contexts.runOnUiThread(new Runnable() { // from class: com.example.is.utils.tool.WebviewInterfaceUtil.63
            @Override // java.lang.Runnable
            public void run() {
                if (WebviewInterfaceUtil.this.loadX5Dialog == null) {
                    WebviewInterfaceUtil.this.loadX5Dialog = new ProgressDialog(WebviewInterfaceUtil.this.contexts, 3);
                }
                WebviewInterfaceUtil.this.loadX5Dialog.setMessage(WebviewInterfaceUtil.this.contexts.getString(R.string.open_file_load_for_x5));
                WebviewInterfaceUtil.this.loadX5Dialog.setCancelable(false);
                WebviewInterfaceUtil.this.loadX5Dialog.show();
            }
        });
    }
}