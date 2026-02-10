package com.example.is.activities.myis;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.SimpleAdapter;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.l;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISLandscapeWebviewActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.jsonbean.MediaJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.media.MediaUtils;
import com.example.is.utils.net.RecordHttpMultipartPostUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.pay.alipay.PayResult;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.AndroidBug5497Workaround;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.MovableUnfoldButton;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.bean.utils.PhoneInfo;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.webviewlibrary.utils.PopupPhotoUtil;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import top.zibin.luban.OnCompressListener;

public class ISLandscapeWebviewActivity extends BaseActivitySimple {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String INTENT_KEY_PARAM = "param";
    private static final String INTENT_KEY_PARTURL = "parturl";
    private static final String INTENT_KEY_URL = "url";
    private static final String INTENT_KEY_VIEWNAME = "viewname";
    private static final int NO_REFRESH = 100;
    private static final int PHOTO = 1;
    public static final int REC_AUDIO = 111;
    public static final int REC_VIDEO = 222;
    public static final int SELECT_AUDIO = 7890;
    public static final int SELECT_VIDEO = 6789;
    private static final int TAKE_PICTURE = 2;
    public static ISLandscapeWebviewActivity activity;
    public static Bitmap bitmap;
    private SimpleAdapter adapter;
    private AdapterView.OnItemClickListener clickListener;
    private String edit_url;
    private Handler handler;
    private String intentParam;
    private String intentParturl;
    private String intentUrl;
    private String intentViewname;
    private boolean isNewIntent;
    private boolean isPhotoPopuShow;
    private boolean isloadWXpay;
    private View.OnClickListener itemsOnClicks;
    private LinearLayout linweb;
    private String localTempImgFileName;
    private String localThumbnailFileName;
    private ValueCallback mUploadMessage;
    public ISWebView mWebView;
    private PopupPhotoUtil menuWindow;
    private WebChromeClient.CustomViewCallback myCallBack;
    private View myView;
    private String navicolor;
    private boolean needFinish;
    private boolean needRefresh;
    private String nowURL;
    private ArrayList<Map<String, Object>> oList;
    private String[][] optBtnArray;
    private boolean param_bl;
    private PopupWindow.OnDismissListener photoPopuDismissListener;
    private PopupWindow popupWindow;
    ProgressBar progressBar;
    Receiver receiver;
    private String schoolID;
    private String schoolIP;
    private int skipType;
    SlowlyProgressBarUtil slowlyProgressBar;
    private String[] strList;
    private MovableUnfoldButton unfoldBtn;
    private String userID;
    private String userType;
    private String webviewUrl;
    private WindowManager windowManager;
    private final int INTENT_SKIP_BY_URL = 1;
    private final int INTENT_SKIP_BY_VIEWNAME = 2;
    private final int INTENT_SKIP_BY_PARTURL = 3;
    public Map<String, String> webViewHead = new HashMap();
    private int selectedType = 0;
    private int[] drawable = {R.drawable.sharefriend, R.drawable.notice_lo, R.drawable.notice, R.drawable.news};
    private int[] studentvalue = {R.drawable.sharefriend, R.drawable.sextrement, R.drawable.scriticst};
    private int[] scorequeryph = {R.drawable.stustart};
    private String localTempImgDir = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";

    private static /* synthetic */ boolean lambda$initViews$0(View view) {
        return true;
    }

    public ISLandscapeWebviewActivity() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        this.localTempImgFileName = sb.toString();
        this.localThumbnailFileName = "temp_" + this.localTempImgFileName;
        this.isloadWXpay = false;
        this.myView = null;
        this.linweb = null;
        this.myCallBack = null;
        this.needRefresh = false;
        this.needFinish = false;
        this.isNewIntent = false;
        this.clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.3
            /* JADX WARN: Type inference failed for: r5v1, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r7v2, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                StringBuilder sb2 = new StringBuilder();
                ?? r5 = ISLandscapeWebviewActivity.this;
                sb2.append(WebUrlParamUtil.generateUrlWithViewname(r5, ((ISLandscapeWebviewActivity) r5).schoolIP, "add.view"));
                sb2.append(ISLandscapeWebviewActivity.this.intentParam);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder();
                ?? r7 = ISLandscapeWebviewActivity.this;
                sb4.append(WebUrlParamUtil.generateUrlWithViewname(r7, ((ISLandscapeWebviewActivity) r7).schoolIP, "add.view"));
                sb4.append(ISLandscapeWebviewActivity.this.intentParam);
                sb4.append("&rfgroup=share");
                String sb5 = sb4.toString();
                ISLandscapeWebviewActivity.this.selectedType = i;
                if (ISLandscapeWebviewActivity.this.selectedType != 0 || !"rayfile.view".equals(ISLandscapeWebviewActivity.this.intentViewname)) {
                    if (ISLandscapeWebviewActivity.this.selectedType != 0 || !"rayfiles.view".equals(ISLandscapeWebviewActivity.this.intentViewname)) {
                        if ("news.view".equals(ISLandscapeWebviewActivity.this.intentViewname)) {
                            if (ISLandscapeWebviewActivity.this.selectedType == 0) {
                                ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + ISLandscapeWebviewActivity.this.webviewUrl + "');");
                            } else {
                                ISWebView iSWebView = ISLandscapeWebviewActivity.this.mWebView;
                                iSWebView.loadUrl("javascript:;window.location.replace('" + (ISLandscapeWebviewActivity.this.webviewUrl + (ISLandscapeWebviewActivity.this.selectedType - 1)) + "');");
                            }
                        } else if ("address.view".equals(ISLandscapeWebviewActivity.this.intentViewname)) {
                            if (ISLandscapeWebviewActivity.this.getString(R.string.chat_title_phone_contact).equals(ISLandscapeWebviewActivity.this.strList[i])) {
                                ISLandscapeWebviewActivity.this.selectedType = 0;
                            } else {
                                ISLandscapeWebviewActivity.this.selectedType = i + 1;
                            }
                            String str = ISLandscapeWebviewActivity.this.webviewUrl + ISLandscapeWebviewActivity.this.selectedType + (i < ISLandscapeWebviewActivity.this.optBtnArray.length ? ISLandscapeWebviewActivity.this.optBtnArray[i][1] : "");
                            ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + str + "');");
                        } else if (ISLandscapeWebviewActivity.this.intentViewname.contains("dkkq.view") || ISLandscapeWebviewActivity.this.intentViewname.contains("dkkqNew.view")) {
                            ISLandscapeWebviewActivity iSLandscapeWebviewActivity = ISLandscapeWebviewActivity.this;
                            iSLandscapeWebviewActivity.showSendInfoAlert(iSLandscapeWebviewActivity.selectedType);
                        } else {
                            ISWebView iSWebView2 = ISLandscapeWebviewActivity.this.mWebView;
                            iSWebView2.loadUrl("javascript:;window.location.replace('" + (ISLandscapeWebviewActivity.this.webviewUrl + ISLandscapeWebviewActivity.this.selectedType) + "');");
                        }
                    } else {
                        ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + sb5 + "');");
                    }
                } else {
                    ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + sb3 + "');");
                }
                ISLandscapeWebviewActivity.this.param_bl = true;
                ISLandscapeWebviewActivity.this.popupWindow.dismiss();
            }
        };
        this.handler = new Handler() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.10
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                RecordHttpMultipartPostUtil recordHttpMultipartPostUtil;
                int i = message.what;
                if (i == 666) {
                    File file = (File) message.obj;
                    int i2 = message.arg1;
                    if (file != null && file.exists() && file.isFile()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(file.getAbsolutePath());
                        if (ISConstant.IS_TINKE_CALLBACK != null && !ISConstant.IS_TINKE_CALLBACK.equals("")) {
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(ISLandscapeWebviewActivity.this, arrayList, ISConstant.IS_TINKE_CALLBACK, ISConstant.ISLEARN_UUID, i2, ISLandscapeWebviewActivity.this.handler);
                        } else {
                            BaseActivitySimple baseActivitySimple = ISLandscapeWebviewActivity.this;
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(baseActivitySimple, arrayList, ISConstant.HTML5_ISLEARN_PREFIX + ISLandscapeWebviewActivity.this.getString(R.string.islearn_upload), ISConstant.ISLEARN_UUID, i2, ISLandscapeWebviewActivity.this.handler);
                        }
                        recordHttpMultipartPostUtil.execute(new String[0]);
                    }
                } else if (i == 1001) {
                    Map map = (Map) message.obj;
                    PayResult payResult = new PayResult(map);
                    try {
                        map.put("tradeno", new JSONObject(payResult.getResult()).getJSONObject("alipay_trade_app_pay_response").getString(c.ad));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String resultStatus = payResult.getResultStatus();
                    if (TextUtils.equals(resultStatus, "9000")) {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.toast_yes_pay);
                        ISLandscapeWebviewActivity.this.doActionAfterPay(map);
                    } else if (TextUtils.equals(resultStatus, "8000")) {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.toast_zhifu_yes);
                    } else if (TextUtils.equals(resultStatus, "6001")) {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.pay_cancel);
                    } else if (TextUtils.equals(resultStatus, "6002")) {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131821470);
                    } else {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.toast_zhifu_not);
                    }
                } else if (i == 1011) {
                    ArrayList arrayList2 = (ArrayList) message.obj;
                    long longValue = ((Long) arrayList2.get(1)).longValue();
                    String str = (String) arrayList2.get(2);
                    MediaJsonBean mediaJsonBean = (MediaJsonBean) new Gson().fromJson((String) arrayList2.get(0), MediaJsonBean.class);
                    String valueOf = String.valueOf(message.arg1);
                    if ("0".equals(valueOf)) {
                        ISWebView iSWebView = ISLandscapeWebviewActivity.this.mWebView;
                        iSWebView.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','" + mediaJsonBean.getImgPath() + "','" + str + "','" + String.valueOf(longValue) + "')");
                    } else {
                        ISWebView iSWebView2 = ISLandscapeWebviewActivity.this.mWebView;
                        iSWebView2.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','','" + str + "','" + String.valueOf(longValue) + "')");
                    }
                } else if (i == 1012) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.upload_failed);
                }
                super.handleMessage(message);
            }
        };
        this.itemsOnClicks = new View.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.11
            /* JADX WARN: Type inference failed for: r4v28, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                switch (view.getId()) {
                    case 2131361909:
                        ISLandscapeWebviewActivity.this.isPhotoPopuShow = false;
                        ISLandscapeWebviewActivity.this.menuWindow.dismiss();
                        return;
                    case R.id.btn_pick_file /* 2131361927 */:
                        ISLandscapeWebviewActivity.this.isPhotoPopuShow = true;
                        ISLandscapeWebviewActivity.this.menuWindow.dismiss();
                        Intent intent = new Intent();
                        intent.setAction("com.xckj.fileSelector");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setPackage(ISLandscapeWebviewActivity.this.getPackageName());
                        intent.putExtra("colorAccent", UIUtils.getColor(ISLandscapeWebviewActivity.this, (int) R.color.zhuangtailan));
                        if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent)) {
                            ISLandscapeWebviewActivity.this.startActivityForResult(intent, 1191);
                            return;
                        } else {
                            ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
                            return;
                        }
                    case R.id.btn_pick_photo /* 2131361929 */:
                        ISLandscapeWebviewActivity.this.isPhotoPopuShow = true;
                        ISLandscapeWebviewActivity.this.menuWindow.dismiss();
                        FileSelect.openGallerySingle(2, new FunctionConfig.Builder().setEnableVideo(false).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.11.3
                            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                                if (ISLandscapeWebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                if (arrayList == null || arrayList.size() == 0) {
                                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.choose_photo_again);
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                    return;
                                }
                                String photoPath = arrayList.get(0).getPhotoPath();
                                if (!FileUtils.isBitmapFile(photoPath)) {
                                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.nonsupport_photo_format);
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                    return;
                                }
                                Uri fileUri = FileUtils.getFileUri(ISLandscapeWebviewActivity.this, CompressImageUtil.rotateImage(photoPath));
                                if (Build.VERSION.SDK_INT >= 21) {
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                                } else {
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(fileUri);
                                }
                                ISLandscapeWebviewActivity.this.mUploadMessage = null;
                            }

                            public void onHanlderFailure(int i, String str) {
                                Log.e("ChooseImg", "error:" + str);
                                if (ISLandscapeWebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                ISLandscapeWebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.btn_pick_photo_more /* 2131361930 */:
                        ISLandscapeWebviewActivity.this.isPhotoPopuShow = true;
                        ISLandscapeWebviewActivity.this.menuWindow.dismiss();
                        FileSelect.openGalleryMuti(2, new FunctionConfig.Builder().setMutiSelectMaxSize(9).setEnableVideo(false).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.11.4
                            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                                if (ISLandscapeWebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                if (arrayList == null || arrayList.size() == 0) {
                                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.choose_photo_again);
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                    return;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                if (Build.VERSION.SDK_INT >= 21) {
                                    Iterator<PhotoInfo> it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        String photoPath = it.next().getPhotoPath();
                                        if (!FileUtils.isBitmapFile(photoPath)) {
                                            ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.nonsupport_photo_format);
                                        } else {
                                            arrayList2.add(FileUtils.getFileUri(ISLandscapeWebviewActivity.this, CompressImageUtil.rotateImage(photoPath)));
                                        }
                                    }
                                } else {
                                    arrayList2.add(FileUtils.getFileUri(ISLandscapeWebviewActivity.this, CompressImageUtil.rotateImage(arrayList.get(0).getPhotoPath())));
                                }
                                if (Build.VERSION.SDK_INT >= 21) {
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue((Uri[]) arrayList2.toArray(new Uri[arrayList2.size()]));
                                } else {
                                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(arrayList2.get(0));
                                }
                                ISLandscapeWebviewActivity.this.mUploadMessage = null;
                            }

                            public void onHanlderFailure(int i, String str) {
                                Log.e("ChooseImg", "error:" + str);
                                if (ISLandscapeWebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                ISLandscapeWebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.btn_take_photo /* 2131361945 */:
                        ISLandscapeWebviewActivity.this.isPhotoPopuShow = true;
                        ISLandscapeWebviewActivity.this.menuWindow.dismiss();
                        if (ContextCompat.checkSelfPermission(ISLandscapeWebviewActivity.this, "android.permission.CAMERA") == 0 && ContextCompat.checkSelfPermission(ISLandscapeWebviewActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                            if (ISLandscapeWebviewActivity.this.nowURL != null && ISLandscapeWebviewActivity.this.nowURL.contains("uploadhomework.view")) {
                                AllCameraActivity.startActivity((Activity) ISLandscapeWebviewActivity.this);
                                return;
                            } else {
                                ISLandscapeWebviewActivity.this.photo();
                                return;
                            }
                        }
                        ?? r4 = ISLandscapeWebviewActivity.this;
                        PermissionDialog.showPermissionDialog((Activity) r4, r4.getString(2131821555), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.11.2
                            public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                                ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                                ISLandscapeWebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.deleteBtn /* 2131362044 */:
                        ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:showDel()");
                        return;
                    case R.id.editBtn /* 2131362062 */:
                        ISLandscapeWebviewActivity iSLandscapeWebviewActivity = ISLandscapeWebviewActivity.this;
                        iSLandscapeWebviewActivity.edit_url = ISLandscapeWebviewActivity.this.webviewUrl + "&edit=yes";
                        ISLandscapeWebviewActivity.this.setHeadData();
                        ISLandscapeWebviewActivity.this.mWebView.loadUrl(ISLandscapeWebviewActivity.this.edit_url, ISLandscapeWebviewActivity.this.webViewHead);
                        ISLandscapeWebviewActivity.this.param_bl = true;
                        return;
                    default:
                        return;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.example.is.activities.myis.ISLandscapeWebviewActivity$11$1  reason: invalid class name */
            /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
            public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
                AnonymousClass1() {
                }

                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(ISLandscapeWebviewActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$11$1$$ExternalSyntheticLambda2
                        public final void onAction(List list) {
                            ISLandscapeWebviewActivity.AnonymousClass11.AnonymousClass1.this.m113lambda$OnClick$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$11$1(list);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$11$1$$ExternalSyntheticLambda3
                        public final void onAction(List list) {
                            ISLandscapeWebviewActivity.AnonymousClass11.AnonymousClass1.this.m114lambda$OnClick$3$comexampleisactivitiesmyisISLandscapeWebviewActivity$11$1(list);
                        }
                    }).start();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$0$com-example-is-activities-myis-ISLandscapeWebviewActivity$11$1  reason: not valid java name */
                public /* synthetic */ void m113lambda$OnClick$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$11$1(List list) {
                    if (ISLandscapeWebviewActivity.this.nowURL != null && ISLandscapeWebviewActivity.this.nowURL.contains("uploadhomework.view")) {
                        AllCameraActivity.startActivity((Activity) ISLandscapeWebviewActivity.this);
                    } else {
                        ISLandscapeWebviewActivity.this.photo();
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$3$com-example-is-activities-myis-ISLandscapeWebviewActivity$11$1  reason: not valid java name */
                public /* synthetic */ void m114lambda$OnClick$3$comexampleisactivitiesmyisISLandscapeWebviewActivity$11$1(List list) {
                    if (AndPermission.hasAlwaysDeniedPermission(ISLandscapeWebviewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(ISLandscapeWebviewActivity.this);
                        ISAlertDialog iSAlertDialog = new ISAlertDialog(ISLandscapeWebviewActivity.this, 2131886361);
                        iSAlertDialog.setTitle(2131822020);
                        iSAlertDialog.setMessage(ISLandscapeWebviewActivity.this.getString(2131821555));
                        iSAlertDialog.setCancelable(false);
                        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$11$1$$ExternalSyntheticLambda0
                            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                                ISLandscapeWebviewActivity.AnonymousClass11.AnonymousClass1.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                            }
                        });
                        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$11$1$$ExternalSyntheticLambda1
                            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                                ISLandscapeWebviewActivity.AnonymousClass11.AnonymousClass1.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                            }
                        });
                        iSAlertDialog.show();
                    } else {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131821555);
                    }
                    ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                    ISLandscapeWebviewActivity.this.mUploadMessage = null;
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
        };
        this.photoPopuDismissListener = new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.12
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (ISLandscapeWebviewActivity.this.mUploadMessage == null || ISLandscapeWebviewActivity.this.isPhotoPopuShow) {
                    return;
                }
                ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                ISLandscapeWebviewActivity.this.mUploadMessage = null;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().addFlags(1024);
        setContentView(R.layout.webview_landscape);
        findViews();
        initData(bundle);
        initViews();
        setListener();
        this.receiver = new Receiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.is.pay");
        registerReceiver(this.receiver, intentFilter);
        AndroidBug5497Workaround.assistActivity(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        if (intent != null) {
            this.intentViewname = changeText(intent.getStringExtra(INTENT_KEY_VIEWNAME));
            this.intentParam = changeText(intent.getStringExtra(INTENT_KEY_PARAM));
            this.intentUrl = changeText(intent.getStringExtra("url"));
            this.intentParturl = changeText(intent.getStringExtra(INTENT_KEY_PARTURL));
        }
        if (!IsStringUtil.isEmpty(this.intentUrl)) {
            this.skipType = 1;
            this.webviewUrl = WebUrlParamUtil.generateUrlWithUrl(this, this.intentUrl) + this.intentParam;
        } else if (!IsStringUtil.isEmpty(this.intentParturl)) {
            this.skipType = 3;
            this.webviewUrl = WebUrlParamUtil.generateUrlWithParurl(this, this.schoolIP, this.intentParturl) + this.intentParam;
        } else {
            this.skipType = 2;
        }
        if (this.skipType == 2 && this.intentViewname.contains("islearn.view")) {
            this.needRefresh = false;
        }
        int i = this.skipType;
        if (i != 1 && i != 3) {
            if ("教师".equals(this.userType)) {
                if (getString(R.string.myis_viewname_curriculum).equals(this.intentViewname)) {
                    this.intentViewname = getString(R.string.myis_viewname_teachercurriculum);
                }
                if (getString(R.string.myis_viewname_gaokaotest).equals(this.intentViewname)) {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaoteachertest);
                }
            } else if (getString(R.string.myis_viewname_gaokaotest).equals(this.intentViewname)) {
                if (this.selectedType == 1) {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaoteachertest);
                } else {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaotest);
                }
            }
            this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, this.intentViewname) + this.intentParam;
            if ("booth.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "add.view") + this.intentParam + "&rffid=phone";
            } else if ("classlog2.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "classlog.view") + "&type=2";
            }
        }
        this.isNewIntent = true;
        setHeadData();
        this.mWebView.loadUrl(this.webviewUrl, this.webViewHead);
        super.onNewIntent(intent);
    }

    private void findViews() {
        this.linweb = (LinearLayout) findViewById(R.id.layouts);
        this.mWebView = (ISWebView) findViewById(R.id.is_webview);
        this.progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        this.unfoldBtn = (MovableUnfoldButton) findViewById(R.id.movableUnfoldButton);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        if (bundle != null) {
            this.intentViewname = changeText(bundle.getString(INTENT_KEY_VIEWNAME));
            this.intentParam = changeText(bundle.getString(INTENT_KEY_PARAM));
            this.intentUrl = changeText(bundle.getString("url"));
            this.intentParturl = changeText(bundle.getString(INTENT_KEY_PARTURL));
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.intentViewname = changeText(intent.getStringExtra(INTENT_KEY_VIEWNAME));
                this.intentParam = changeText(intent.getStringExtra(INTENT_KEY_PARAM));
                this.intentUrl = changeText(intent.getStringExtra("url"));
                this.intentParturl = changeText(intent.getStringExtra(INTENT_KEY_PARTURL));
            }
        }
        if (!IsStringUtil.isEmpty(this.intentUrl)) {
            this.skipType = 1;
        } else if (!IsStringUtil.isEmpty(this.intentParturl)) {
            this.skipType = 3;
        } else {
            this.skipType = 2;
        }
        if (this.skipType == 2 && this.intentViewname.contains("islearn.view")) {
            this.needRefresh = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setHeadData() {
        try {
            this.webViewHead.clear();
            String valueOf = String.valueOf(System.currentTimeMillis());
            String json = new Gson().toJson(new WebViewTokenJsonBean(this.schoolID, this.userID, "isapp", AppInfoUtil.getVersionName(this)));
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

    private String changeText(Object obj) {
        return obj != null ? obj.toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        if (this.intentViewname.contains("dkkqNew.view")) {
            checkPhoneId();
        }
        this.unfoldBtn.setmRotatable(true);
        this.unfoldBtn.setmScale(1.0f);
        this.unfoldBtn.setLength(250);
        WebSettings settings = this.mWebView.getSettings();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        this.mWebView.addJavascriptInterface(new WebAppInterface(this, this.mWebView), "isphone");
        this.mWebView.setWebViewClient(new AnonymousClass1());
        this.mWebView.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.2
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.2.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str) {
                        ISLandscapeWebviewActivity.startActivityWithUrl(ISLandscapeWebviewActivity.this, str, "");
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r3v1, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                ISLandscapeWebviewActivity.this.isPhotoPopuShow = false;
                ISLandscapeWebviewActivity.this.mUploadMessage = valueCallback;
                if (!IsStringUtil.isEmpty(str2) && str2.equals("camera")) {
                    ISLandscapeWebviewActivity iSLandscapeWebviewActivity = ISLandscapeWebviewActivity.this;
                    ?? r3 = ISLandscapeWebviewActivity.this;
                    iSLandscapeWebviewActivity.menuWindow = new PopupPhotoUtil((Activity) r3, ((ISLandscapeWebviewActivity) r3).itemsOnClicks, ISLandscapeWebviewActivity.this.photoPopuDismissListener, new String[]{str}, false, false);
                } else {
                    ISLandscapeWebviewActivity iSLandscapeWebviewActivity2 = ISLandscapeWebviewActivity.this;
                    ?? r32 = ISLandscapeWebviewActivity.this;
                    iSLandscapeWebviewActivity2.menuWindow = new PopupPhotoUtil((Activity) r32, ((ISLandscapeWebviewActivity) r32).itemsOnClicks, ISLandscapeWebviewActivity.this.photoPopuDismissListener, new String[]{str}, true, false);
                }
                ISLandscapeWebviewActivity.this.menuWindow.showAtLocation(ISLandscapeWebviewActivity.this.findViewById(2131362902), 81, 0, 0);
                ISLandscapeWebviewActivity.this.needRefresh = false;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r1v1, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                String[] acceptTypes = fileChooserParams.getAcceptTypes();
                boolean z = fileChooserParams.getMode() == 1;
                if (fileChooserParams.isCaptureEnabled()) {
                    ISLandscapeWebviewActivity iSLandscapeWebviewActivity = ISLandscapeWebviewActivity.this;
                    ?? r1 = ISLandscapeWebviewActivity.this;
                    iSLandscapeWebviewActivity.menuWindow = new PopupPhotoUtil((Activity) r1, ((ISLandscapeWebviewActivity) r1).itemsOnClicks, ISLandscapeWebviewActivity.this.photoPopuDismissListener, acceptTypes, false, z);
                } else {
                    ISLandscapeWebviewActivity iSLandscapeWebviewActivity2 = ISLandscapeWebviewActivity.this;
                    ?? r12 = ISLandscapeWebviewActivity.this;
                    iSLandscapeWebviewActivity2.menuWindow = new PopupPhotoUtil((Activity) r12, ((ISLandscapeWebviewActivity) r12).itemsOnClicks, ISLandscapeWebviewActivity.this.photoPopuDismissListener, acceptTypes, true, z);
                }
                ISLandscapeWebviewActivity.this.mUploadMessage = valueCallback;
                ISLandscapeWebviewActivity.this.menuWindow.showAtLocation(ISLandscapeWebviewActivity.this.findViewById(2131362902), 81, 0, 0);
                ISLandscapeWebviewActivity.this.needRefresh = false;
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    ISLandscapeWebviewActivity.this.progressBar.setVisibility(8);
                }
                if (ISLandscapeWebviewActivity.this.slowlyProgressBar == null) {
                    ISLandscapeWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISLandscapeWebviewActivity.this.progressBar, ISLandscapeWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                ISLandscapeWebviewActivity.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }
        });
        int i = this.skipType;
        if (i == 1) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithUrl(this, this.intentUrl) + this.intentParam;
        } else if (i == 3) {
            this.webviewUrl = WebUrlParamUtil.generateUrlWithParurl(this, this.schoolIP, this.intentParturl) + this.intentParam;
        } else {
            if ("教师".equals(this.userType)) {
                if (getString(R.string.myis_viewname_curriculum).equals(this.intentViewname)) {
                    this.intentViewname = getString(R.string.myis_viewname_teachercurriculum);
                }
                if (getString(R.string.myis_viewname_gaokaotest).equals(this.intentViewname)) {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaoteachertest);
                }
            } else if (getString(R.string.myis_viewname_gaokaotest).equals(this.intentViewname)) {
                if (this.selectedType == 1) {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaoteachertest);
                } else {
                    this.intentViewname = getString(R.string.myis_viewname_gaokaotest);
                }
            }
            this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, this.intentViewname) + this.intentParam;
            if ("booth.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "add.view") + this.intentParam + "&rffid=phone";
            } else if ("classlog2.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "classlog.view") + "&type=2";
            }
        }
        Log.e("guggle", "webviewUrl:" + this.webviewUrl);
        setHeadData();
        this.mWebView.loadUrl(this.webviewUrl, this.webViewHead);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISLandscapeWebviewActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 extends ISWebViewClient {
        AnonymousClass1() {
        }

        /* JADX WARN: Type inference failed for: r7v15, types: [com.example.is.activities.myis.ISLandscapeWebviewActivity, android.app.Activity] */
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("weixin://wap/pay?")) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent)) {
                        ISLandscapeWebviewActivity.this.startActivity(intent);
                    } else {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
                    }
                    ISLandscapeWebviewActivity.this.needRefresh = false;
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    ISLandscapeWebviewActivity.this.showToastMsg(2131821505);
                    ISLandscapeWebviewActivity.this.mWebView.goBack();
                    return true;
                }
            }
            if (str.startsWith("alipays://platformapi/startApp")) {
                try {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent2)) {
                        ISLandscapeWebviewActivity.this.startActivity(intent2);
                    } else {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    ISLandscapeWebviewActivity.this.showToastMsg(2131821502);
                    ISLandscapeWebviewActivity.this.mWebView.goBack();
                    return true;
                }
            } else if (str.startsWith("tel:")) {
                final Intent intent3 = new Intent("android.intent.action.CALL", Uri.parse(str));
                if (ContextCompat.checkSelfPermission(ISLandscapeWebviewActivity.this, "android.permission.CALL_PHONE") != 0) {
                    ?? r7 = ISLandscapeWebviewActivity.this;
                    PermissionDialog.showPermissionDialog((Activity) r7, r7.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1
                        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            iSAlertDialog.dismiss();
                            AndPermission.with(ISLandscapeWebviewActivity.this).permission(new String[]{"android.permission.CALL_PHONE"}).rationale(new Rationale() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1.3
                                public void showRationale(Context context, List<String> list, RequestExecutor requestExecutor) {
                                    PermissionDialog.showPermissionDialog(ISLandscapeWebviewActivity.this, ISLandscapeWebviewActivity.this.getString(2131821552), requestExecutor, (ISAlertDialog.OnClickListener) null);
                                }
                            }).onGranted(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1.2
                                public void onAction(List<String> list) {
                                    if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent3)) {
                                        ISLandscapeWebviewActivity.this.startActivity(intent3);
                                    } else {
                                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
                                    }
                                }
                            }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1.1
                                public void onAction(List<String> list) {
                                    if (AndPermission.hasAlwaysDeniedPermission(ISLandscapeWebviewActivity.this, new String[]{"android.permission.CALL_PHONE"})) {
                                        final SettingService permissionSetting = AndPermission.permissionSetting(ISLandscapeWebviewActivity.this);
                                        ISAlertDialog.createDialog(ISLandscapeWebviewActivity.this, 2131820695, ISLandscapeWebviewActivity.this.getString(2131821552), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1.1.1
                                            public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                                permissionSetting.execute();
                                                iSAlertDialog2.dismiss();
                                            }
                                        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.1.1.1.2
                                            public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                                permissionSetting.cancel();
                                                iSAlertDialog2.dismiss();
                                            }
                                        }).show();
                                        return;
                                    }
                                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131821552);
                                }
                            }).start();
                        }
                    }, (ISAlertDialog.OnClickListener) null);
                } else if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent3)) {
                    ISLandscapeWebviewActivity.this.startActivity(intent3);
                } else {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
                }
                return true;
            } else if (!str.startsWith("newtab:")) {
                ISLandscapeWebviewActivity.this.nowURL = str;
                if (ISLandscapeWebviewActivity.this.slowlyProgressBar != null) {
                    ISLandscapeWebviewActivity.this.slowlyProgressBar.destroy();
                    ISLandscapeWebviewActivity.this.slowlyProgressBar = null;
                    ISLandscapeWebviewActivity iSLandscapeWebviewActivity = ISLandscapeWebviewActivity.this;
                    iSLandscapeWebviewActivity.slowlyProgressBar = new SlowlyProgressBarUtil(iSLandscapeWebviewActivity.progressBar, ISLandscapeWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
            } else {
                String replace = str.replace("newtab:", "");
                if (FileUtils.isBitmapFile(replace)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(replace);
                    BigPhotoViewActivity.startActivity(ISLandscapeWebviewActivity.this, arrayList, 0);
                } else {
                    ISLandscapeWebviewActivity.startActivityWithUrl(ISLandscapeWebviewActivity.this, replace, "");
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ISLandscapeWebviewActivity.this.nowURL = str;
            boolean unused = ISLandscapeWebviewActivity.this.param_bl;
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (str.contains(ISPayConstant.WX_PAY_CANCEL_URL)) {
                if (ISLandscapeWebviewActivity.this.isloadWXpay) {
                    ISLandscapeWebviewActivity.this.isloadWXpay = false;
                    ISLandscapeWebviewActivity.this.webviewback();
                } else {
                    ISLandscapeWebviewActivity.this.isloadWXpay = true;
                }
            }
            if (!IsStringUtil.isEmpty(ISLandscapeWebviewActivity.this.nowURL) && !str.equals(ISLandscapeWebviewActivity.this.nowURL)) {
                super.onPageFinished(webView, str);
                return;
            }
            webView.loadUrl("javascript: var allLinks = document.getElementsByTagName('a'); if (allLinks) {var i;for (i=0; i<allLinks.length; i++) {var link = allLinks[i];var target = link.getAttribute('target'); if (target && target == '_blank') {link.href = 'newtab:'+link.href;link.setAttribute('target','_self');}}}");
            if (str.contains("navi=0")) {
                ISLandscapeWebviewActivity.this.needRefresh = true;
            } else if (str.contains("navi=1")) {
                ISLandscapeWebviewActivity.this.needRefresh = true;
            }
            ISLandscapeWebviewActivity.this.param_bl = false;
            super.onPageFinished(webView, str);
        }
    }

    private void setListener() {
        this.unfoldBtn.addElement(R.drawable.floating_back, R.color.bg_floating_back, new View.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISLandscapeWebviewActivity.this.m105lambda$setListener$1$comexampleisactivitiesmyisISLandscapeWebviewActivity(view);
            }
        });
        this.unfoldBtn.addElement(R.drawable.floating_close, R.color.bg_floating_close, new View.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISLandscapeWebviewActivity.this.m106lambda$setListener$2$comexampleisactivitiesmyisISLandscapeWebviewActivity(view);
            }
        });
        this.unfoldBtn.addElement(R.drawable.floating_browser, R.color.bg_floating_browser, new View.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISLandscapeWebviewActivity.this.m107lambda$setListener$3$comexampleisactivitiesmyisISLandscapeWebviewActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$1$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m105lambda$setListener$1$comexampleisactivitiesmyisISLandscapeWebviewActivity(View view) {
        webviewback();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$2$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m106lambda$setListener$2$comexampleisactivitiesmyisISLandscapeWebviewActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$3$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m107lambda$setListener$3$comexampleisactivitiesmyisISLandscapeWebviewActivity(View view) {
        openBrowser(this.webviewUrl);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_VIEWNAME, BaseStringUtil.getUnNullString(this.intentViewname));
        bundle.putString(INTENT_KEY_PARAM, BaseStringUtil.getUnNullString(this.intentParam));
        bundle.putString("url", BaseStringUtil.getUnNullString(this.intentUrl));
        bundle.putString(INTENT_KEY_PARTURL, BaseStringUtil.getUnNullString(this.intentParturl));
        super.onSaveInstanceState(bundle);
    }

    public void webviewback() {
        if (this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void openBrowser(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        AppInfoUtil.getBrowserApp(this, BaseStringUtil.formatEncode(URLDecoder.decode(str)));
    }

    protected void onPause() {
        this.mWebView.onPause();
        this.mWebView.pauseTimers();
        super.onPause();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    protected void onResume() {
        if (this.isNewIntent) {
            this.isNewIntent = false;
            super.onResume();
            this.mWebView.onResume();
            this.mWebView.resumeTimers();
            return;
        }
        if (this.needFinish) {
            finish();
        } else {
            if (this.needRefresh) {
                this.mWebView.reload();
            }
            this.mWebView.onResume();
            this.mWebView.resumeTimers();
        }
        super.onResume();
    }

    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.receiver);
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$4$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m108lambda$showSendInfoAlert$4$comexampleisactivitiesmyisISLandscapeWebviewActivity(PhoneInfo phoneInfo, ISAlertDialog iSAlertDialog, View view) {
        String str;
        iSAlertDialog.dismiss();
        String str2 = this.schoolIP + getString(R.string.method_send_phone_only);
        HashMap hashMap = new HashMap();
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this));
        hashMap.put("imsiNo", PhoneInfoUtil.getImsi(this));
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userID", this.userID);
        hashMap.put("mac", phoneInfo.getPhoneID());
        if (Build.MODEL == null) {
            str = getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str = Build.MODEL;
        } else {
            str = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str);
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                } else {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                }
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, str3);
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, i);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISLandscapeWebviewActivity$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 implements ISAlertDialog.OnClickListener {
        AnonymousClass5() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(ISLandscapeWebviewActivity.this).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda4
                public final void onAction(List list) {
                    ISLandscapeWebviewActivity.AnonymousClass5.this.m118lambda$OnClick$2$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda5
                public final void onAction(List list) {
                    ISLandscapeWebviewActivity.AnonymousClass5.this.m119lambda$OnClick$5$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.example.is.activities.myis.ISLandscapeWebviewActivity] */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-myis-ISLandscapeWebviewActivity$5  reason: not valid java name */
        public /* synthetic */ void m118lambda$OnClick$2$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(List list) {
            if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(ISLandscapeWebviewActivity.this)) {
                ISLandscapeWebviewActivity.this.showSendWifiInfoAlert();
                return;
            }
            ?? r0 = ISLandscapeWebviewActivity.this;
            ISAlertDialog createDialog = ISAlertDialog.createDialog((Context) r0, 2131820695, r0.getString(2131821559), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda0
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISLandscapeWebviewActivity.AnonymousClass5.this.m117lambda$OnClick$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-myis-ISLandscapeWebviewActivity$5  reason: not valid java name */
        public /* synthetic */ void m117lambda$OnClick$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            if (AppInfoUtil.isIntentAvaileble(ISLandscapeWebviewActivity.this, intent)) {
                ISLandscapeWebviewActivity.this.startActivityForResult(intent, 0);
            } else {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131820715);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.example.is.activities.myis.ISLandscapeWebviewActivity] */
        /* renamed from: lambda$OnClick$5$com-example-is-activities-myis-ISLandscapeWebviewActivity$5  reason: not valid java name */
        public /* synthetic */ void m119lambda$OnClick$5$comexampleisactivitiesmyisISLandscapeWebviewActivity$5(List list) {
            if (Build.VERSION.SDK_INT < 27) {
                ISLandscapeWebviewActivity.this.showSendWifiInfoAlert();
            } else if (AndPermission.hasAlwaysDeniedPermission(ISLandscapeWebviewActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(ISLandscapeWebviewActivity.this);
                ?? r1 = ISLandscapeWebviewActivity.this;
                ISAlertDialog.createDialog((Context) r1, 2131820695, r1.getString(2131821559), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        ISLandscapeWebviewActivity.AnonymousClass5.lambda$OnClick$3(permissionSetting, iSAlertDialog, view);
                    }
                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$5$$ExternalSyntheticLambda2
                    public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        ISLandscapeWebviewActivity.AnonymousClass5.lambda$OnClick$4(permissionSetting, iSAlertDialog, view);
                    }
                }).show();
            } else {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131821559);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$3(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.execute();
            iSAlertDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$4(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.cancel();
            iSAlertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$6$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m109lambda$showSendInfoAlert$6$comexampleisactivitiesmyisISLandscapeWebviewActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this, intent)) {
            startActivityForResult(intent, 0);
        } else {
            ToastUtil.showToast(this, 2131820715);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showSendInfoAlert(int i) {
        if (i == 0) {
            final PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this);
            ISAlertDialog.createDialog(this, 2131820695, getString(R.string.alert_phone_only) + phoneInfo.getPhoneID(), (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda7
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISLandscapeWebviewActivity.this.m108lambda$showSendInfoAlert$4$comexampleisactivitiesmyisISLandscapeWebviewActivity(phoneInfo, iSAlertDialog, view);
                }
            }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda9
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            }).show();
        } else if (i != 1) {
            if (i != 2) {
                return;
            }
            PhoneInfo phoneInfo2 = PhoneInfoUtil.getPhoneInfo(this);
            ISAlertDialog.createDialog(this, 2131820695, getString(R.string.alert_phone_only) + phoneInfo2.getPhoneID(), (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda5
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISLandscapeWebviewActivity.this.m110lambda$showSendInfoAlert$8$comexampleisactivitiesmyisISLandscapeWebviewActivity(iSAlertDialog, view);
                }
            }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda6
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISLandscapeWebviewActivity.this.m111lambda$showSendInfoAlert$9$comexampleisactivitiesmyisISLandscapeWebviewActivity(iSAlertDialog, view);
                }
            }).show();
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821559), new AnonymousClass5(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.6
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    if (Build.VERSION.SDK_INT < 27) {
                        ISLandscapeWebviewActivity.this.showSendWifiInfoAlert();
                    } else {
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, 2131821559);
                    }
                }
            });
        } else if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(this)) {
            showSendWifiInfoAlert();
        } else {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(2131821559), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda4
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISLandscapeWebviewActivity.this.m109lambda$showSendInfoAlert$6$comexampleisactivitiesmyisISLandscapeWebviewActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda10
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$8$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m110lambda$showSendInfoAlert$8$comexampleisactivitiesmyisISLandscapeWebviewActivity(ISAlertDialog iSAlertDialog, View view) {
        String str;
        iSAlertDialog.dismiss();
        String str2 = this.schoolIP + getString(R.string.myis_kaoqin_update_phone_id);
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("mac", PhoneInfoUtil.getPhoneSerialNo(this).toLowerCase());
        hashMap.put("sign", MDCodingUtil.md5Coding(PhoneInfoUtil.getPhoneSerialNo(this) + "isphone"));
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this));
        hashMap.put("imsiNo", PhoneInfoUtil.getImsi(this));
        if (Build.MODEL == null) {
            str = getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str = Build.MODEL;
        } else {
            str = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str);
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.7
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("0".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                    return;
                }
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                ISLandscapeWebviewActivity.this.finish();
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, str3);
                ISLandscapeWebviewActivity.this.finish();
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, i);
                ISLandscapeWebviewActivity.this.finish();
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showSendInfoAlert$9$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m111lambda$showSendInfoAlert$9$comexampleisactivitiesmyisISLandscapeWebviewActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showSendWifiInfoAlert() {
        final PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this);
        if (IsStringUtil.isEmpty(phoneInfo.getWifiMAC()) || PhoneInfoUtil.getNetType(this) != 1) {
            ToastUtil.showToast(this, (int) R.string.toast_no_wifi);
            return;
        }
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(getString(R.string.alert_wifi_info, new Object[]{phoneInfo.getWifiMAC(), phoneInfo.getWifiSSID()}));
        iSAlertDialog.setPositiveButton((int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda8
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                ISLandscapeWebviewActivity.this.m112lambda$showSendWifiInfoAlert$10$comexampleisactivitiesmyisISLandscapeWebviewActivity(phoneInfo, iSAlertDialog2, view);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$$ExternalSyntheticLambda1
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.setEditVisibility(true);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendWifiInfoAlert$10$com-example-is-activities-myis-ISLandscapeWebviewActivity  reason: not valid java name */
    public /* synthetic */ void m112lambda$showSendWifiInfoAlert$10$comexampleisactivitiesmyisISLandscapeWebviewActivity(PhoneInfo phoneInfo, ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        String obj = iSAlertDialog.getEditView().getText().toString();
        if (obj.length() >= 50) {
            ToastUtil.showToast(this, (int) R.string.toast_remake_50);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("ip", phoneInfo.getWifiMAC());
        hashMap.put("wifiname", phoneInfo.getWifiSSID());
        hashMap.put("configure", obj);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userID", this.userID);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_send_phone_only), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.8
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                } else {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                }
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, str);
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(ISLandscapeWebviewActivity.this, i);
            }
        }, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        String uriToPath;
        char c = 65535;
        if (i == 1) {
            if (this.mUploadMessage == null) {
                return;
            }
            if (i2 == -1) {
                String str = this.localTempImgDir + this.localTempImgFileName;
                new MediaScanUtil(this, new File(str));
                File rotateImage = CompressImageUtil.rotateImage(str);
                ArrayList arrayList = new ArrayList();
                arrayList.add(rotateImage.getAbsolutePath());
                CompressImageUtil.compressImageFile(this, arrayList, this.localTempImgDir, new OnCompressListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.9
                    public void onStart() {
                    }

                    public void onSuccess(File file) {
                        Uri fileUri = FileUtils.getFileUri(ISLandscapeWebviewActivity.this, file);
                        if (Build.VERSION.SDK_INT >= 21) {
                            ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                        } else {
                            ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(fileUri);
                        }
                        ISLandscapeWebviewActivity.this.mUploadMessage = null;
                    }

                    public void onError(Throwable th) {
                        ISLandscapeWebviewActivity.this.mUploadMessage.onReceiveValue(null);
                        ISLandscapeWebviewActivity.this.mUploadMessage = null;
                    }
                });
                return;
            }
            ToastUtil.showToast(this, (int) R.string.take_photo_again);
            this.mUploadMessage.onReceiveValue(null);
            this.mUploadMessage = null;
            return;
        }
        if (i != 2) {
            switch (i) {
                case 100:
                    this.needRefresh = false;
                    return;
                case 111:
                    if (i2 == -1) {
                        ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra(l.c);
                        long longValue = ((Long) arrayList2.get(1)).longValue();
                        int intExtra = intent.getIntExtra(e.p, 1);
                        MediaJsonBean mediaJsonBean = (MediaJsonBean) new Gson().fromJson((String) arrayList2.get(0), MediaJsonBean.class);
                        this.mWebView.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + intExtra + "','','" + ((String) arrayList2.get(2)) + "','" + String.valueOf(longValue) + "')");
                    }
                    this.needRefresh = false;
                    return;
                case 222:
                    if (i2 == -1) {
                        ArrayList arrayList3 = (ArrayList) intent.getSerializableExtra(l.c);
                        long longValue2 = ((Long) arrayList3.get(1)).longValue();
                        int intExtra2 = intent.getIntExtra(e.p, 0);
                        MediaJsonBean mediaJsonBean2 = (MediaJsonBean) new Gson().fromJson((String) arrayList3.get(0), MediaJsonBean.class);
                        this.mWebView.loadUrl("javascript:showZp('" + mediaJsonBean2.getFileName() + "','" + mediaJsonBean2.getLocalUrl() + "','" + mediaJsonBean2.getUrl() + "','" + intExtra2 + "','" + mediaJsonBean2.getImgPath() + "','" + ((String) arrayList3.get(2)) + "','" + String.valueOf(longValue2) + "')");
                    }
                    this.needRefresh = false;
                    return;
                case 1012:
                    ToastUtil.showToast(this, (int) R.string.chat_send_upload_file_fail);
                    return;
                case 1191:
                    ValueCallback valueCallback = this.mUploadMessage;
                    if (valueCallback == null) {
                        return;
                    }
                    if (intent == null) {
                        valueCallback.onReceiveValue(null);
                        return;
                    }
                    String stringExtra = intent.getStringExtra("path");
                    if (IsStringUtil.isEmpty(stringExtra)) {
                        showToastMsg(R.string.toast_not_file);
                        this.mUploadMessage.onReceiveValue(null);
                    } else {
                        File file = new File(stringExtra);
                        if (!file.exists() || !file.isFile() || file.length() <= 0) {
                            showToastMsg(R.string.toast_not_file);
                            this.mUploadMessage.onReceiveValue(null);
                            return;
                        }
                        Uri fileUri = FileUtils.getFileUri(this, file);
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                        } else {
                            this.mUploadMessage.onReceiveValue(fileUri);
                        }
                    }
                    this.mUploadMessage = null;
                    return;
                case 1528:
                    if (i2 != -1 || intent == null) {
                        showToastMsg(R.string.take_photo_fail);
                        return;
                    }
                    int intExtra3 = intent.getIntExtra("file_type", 0);
                    String stringExtra2 = intent.getStringExtra("file_path");
                    String stringExtra3 = intent.getStringExtra("camera_extra");
                    if (IsStringUtil.isEmpty(stringExtra2) || IsStringUtil.isEmpty(stringExtra3) || intExtra3 != 1) {
                        showToastMsg(R.string.take_photo_fail);
                        return;
                    }
                    File file2 = new File(stringExtra2);
                    if (file2.exists() && file2.isFile()) {
                        if (!FileUtils.isBitmapFile(stringExtra2)) {
                            showToastMsg(R.string.toast_image_nonsupport);
                            return;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(file2.getAbsolutePath());
                        new RecordHttpMultipartPostUtil(this, arrayList4, ISConstant.HTML5_ISLEARN_PREFIX + getString(R.string.islearn_upload), stringExtra3, 2, this.handler).execute(new String[0]);
                        return;
                    }
                    return;
                case 5633:
                    break;
                case 6789:
                    if (i2 == -1) {
                        Uri data = intent != null ? intent.getData() : null;
                        if (data == null) {
                            ToastUtil.showToast(this, (int) R.string.no_choose_info);
                        } else {
                            if (!IsStringUtil.isEmpty(data.getScheme()) && data.getScheme().contains("file")) {
                                uriToPath = data.getPath();
                            } else {
                                uriToPath = MediaUtils.uriToPath(this, data, "video");
                            }
                            chooseResule(uriToPath, "video");
                        }
                    }
                    this.needRefresh = false;
                    return;
                case 7890:
                    if (i2 == -1) {
                        String stringExtra4 = intent.getStringExtra("path");
                        if (IsStringUtil.isEmpty(stringExtra4)) {
                            showToastMsg(R.string.toast_not_file);
                            this.mUploadMessage.onReceiveValue(null);
                        } else {
                            chooseResule(stringExtra4, "audio");
                        }
                    }
                    this.needRefresh = false;
                    return;
                case 49587:
                    this.mWebView.loadUrl("javascript:refreshPage()");
                    return;
                case 58285:
                    if (i2 == -1) {
                        String stringExtra5 = intent.getStringExtra("payfor");
                        stringExtra5.hashCode();
                        switch (stringExtra5.hashCode()) {
                            case 84989:
                                if (stringExtra5.equals(ISPayConstant.PAY_FOR_VIP)) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 79238569:
                                if (stringExtra5.equals(ISPayConstant.PAY_FOR_STUDY)) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 438165864:
                                if (stringExtra5.equals(ISPayConstant.PAY_FOR_SHOPPING)) {
                                    c = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                finish();
                                return;
                            case 1:
                                this.needRefresh = false;
                                this.mWebView.loadUrl("javascript:;returnShow('" + intent.getStringExtra("productUUid") + "')");
                                return;
                            case 2:
                                this.needRefresh = false;
                                this.mWebView.loadUrl("javascript:;paySuccess()");
                                return;
                            default:
                                showToastMsg(R.string.toast_yes_pay);
                                String stringExtra6 = intent.getStringExtra("callbackurl");
                                if (!IsStringUtil.isEmpty(stringExtra6)) {
                                    setHeadData();
                                    this.mWebView.loadUrl(WebUrlParamUtil.generateUrlWithUrl(this, stringExtra6), this.webViewHead);
                                    this.needRefresh = false;
                                    return;
                                }
                                this.needRefresh = true;
                                return;
                        }
                    }
                    return;
                default:
                    return;
            }
        }
        if (this.mUploadMessage == null) {
            return;
        }
        Uri data2 = (intent == null || i2 != -1) ? null : intent.getData();
        if (data2 == null) {
            showToastMsg(R.string.toast_not_neicun);
            this.mUploadMessage.onReceiveValue(null);
        } else if ("file".equals(data2.getScheme())) {
            Uri fileUri2 = FileUtils.getFileUri(this, CompressImageUtil.rotateImage(data2.getPath()));
            if (Build.VERSION.SDK_INT >= 21) {
                this.mUploadMessage.onReceiveValue(new Uri[]{fileUri2});
            } else {
                this.mUploadMessage.onReceiveValue(fileUri2);
            }
        } else {
            Uri fileUri3 = FileUtils.getFileUri(this, CompressImageUtil.rotateImage(CompressImageUtil.changeUriToPath(this, data2)));
            if (Build.VERSION.SDK_INT >= 21) {
                this.mUploadMessage.onReceiveValue(new Uri[]{fileUri3});
            } else {
                this.mUploadMessage.onReceiveValue(fileUri3);
            }
        }
        this.mUploadMessage = null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getResources().getConfiguration().orientation == 2) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
        } else if (getResources().getConfiguration().orientation == 1) {
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.flags &= -1025;
            getWindow().setAttributes(attributes2);
            getWindow().clearFlags(512);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void chooseResule(String str, String str2) {
        int i;
        if (str2.contains("audio")) {
            i = 1;
        } else {
            i = str2.contains("video") ? 0 : -1;
        }
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        String[] split = str.split("\\.");
        if ((i == 1 && "mp3".equals(split[split.length - 1])) || (i == 0 && "mp4".equals(split[split.length - 1]))) {
            File file = new File(str);
            if (!file.exists() || !file.isFile() || file.length() <= 0) {
                showToastMsg(R.string.toast_not_file);
                return;
            }
            Message message = new Message();
            message.what = 666;
            message.obj = file;
            message.arg1 = i;
            this.handler.sendMessage(message);
            return;
        }
        ToastUtil.showToast(this, (int) R.string.only_mp3_nad_mp4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void photo() {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File file = new File(this.localTempImgDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("orientation", 0);
                intent.putExtra("android.intent.extra.videoQuality", 1);
                intent.putExtra("output", FileUtils.getFileUri(this, new File(file, this.localTempImgFileName)));
                if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                    startActivityForResult(intent, 1);
                    return;
                } else {
                    ToastUtil.showToast(this, 2131820715);
                    return;
                }
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                ToastUtil.showToast(this, (int) R.string.toast_not_mulv);
                return;
            }
        }
        ToastUtil.showToast(this, (int) R.string.toast_not_neicun);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class WebAppInterface extends WebviewInterfaceUtil {
        WebAppInterface(Activity activity, ISWebView iSWebView) {
            super(activity, iSWebView, 0);
        }

        @Override // com.example.is.utils.tool.WebviewInterfaceUtil
        @JavascriptInterface
        public void showBigImage(String str) {
            ISLandscapeWebviewActivity.this.needRefresh = false;
            super.showBigImage(str);
        }

        @Override // com.example.is.utils.tool.WebviewInterfaceUtil
        @JavascriptInterface
        public void openBrowser(String str) {
            ISLandscapeWebviewActivity.this.needFinish = true;
            super.openBrowser(str);
        }

        @JavascriptInterface
        public void showAlert(String str) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(ISLandscapeWebviewActivity.this, 2131886361);
            iSAlertDialog.setMessage(ISLandscapeWebviewActivity.this.getString(R.string.not_dutyTeacher));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$WebAppInterface$$ExternalSyntheticLambda0
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    ISLandscapeWebviewActivity.WebAppInterface.this.m120lambda$showAlert$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$WebAppInterface(iSAlertDialog2, view);
                }
            });
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$showAlert$0$com-example-is-activities-myis-ISLandscapeWebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m120lambda$showAlert$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$WebAppInterface(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            ISLandscapeWebviewActivity.this.finish();
        }
    }

    private boolean isPhoneNumber(String str) {
        return Pattern.compile("^[1]([3-8][0-9])[0-9]{8}$").matcher(str).find();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String writeFile(Intent intent) {
        FileOutputStream fileOutputStream;
        File file = new File(this.localTempImgDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        Bitmap bitmap2 = (Bitmap) intent.getExtras().get("data");
        File file2 = new File(file, this.localThumbnailFileName);
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            bitmap2.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.close();
            fileOutputStream2 = compressFormat;
        } catch (FileNotFoundException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
                fileOutputStream2 = fileOutputStream2;
            }
            return file2.getAbsolutePath();
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        return file2.getAbsolutePath();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.mWebView.canGoBack()) {
            webviewback();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doActionAfterPay(Map<String, String> map) {
        String str = map.get("payFrom");
        str.hashCode();
        if (str.equals("pay_from_jifen")) {
            HashMap hashMap = new HashMap();
            hashMap.put("uid", map.get("payuserid"));
            hashMap.put("product_id", map.get("payid"));
            hashMap.put("payType", map.get("paytype"));
            hashMap.put("ua_id", map.get("addressId"));
            hashMap.put("order_payNum", map.get("tradeno"));
            ISHttpUtils.post(ISConstant.HTML5_ISSHOP_PREFIX + getString(R.string.method_jifen_online), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.14
                public void onCancelled() {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                    try {
                        if (new JSONObject(str2).getBoolean("flag")) {
                            ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.isshop_toast_pay_success);
                            ISLandscapeWebviewActivity.this.mWebView.loadUrl("javascript:;paySuccess()");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                    }
                }

                public void onFail(String str2, String str3) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.isshop_toast_pay_fail);
                }

                public void onFail(int i, String str2) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.isshop_toast_pay_fail);
                }
            }, new Object[0]);
        } else if (str.equals("pay_from_is_learn")) {
            final String str2 = map.get("payid");
            HashMap hashMap2 = new HashMap();
            hashMap2.put("la_uuid", str2);
            hashMap2.put("u_uuid", map.get("payuserid"));
            hashMap2.put("lo_price", map.get("price"));
            hashMap2.put("lo_num", map.get("tradeno"));
            hashMap2.put("lo_type", map.get("paytype"));
            ISHttpUtils.post(ISConstant.HTML5_ISLEARN_PREFIX + getString(R.string.islearn_zhifupay), null, hashMap2, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity.13
                public void onCancelled() {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str3) {
                    try {
                        if (new JSONObject(str3).getBoolean("flag")) {
                            ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.islearn_toast_subscribe_success);
                            ISWebView iSWebView = ISLandscapeWebviewActivity.this.mWebView;
                            iSWebView.loadUrl("javascript:;returnShow('" + str2 + "')");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                    }
                }

                public void onFail(String str3, String str4) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                }

                public void onFail(int i, String str3) {
                    ToastUtil.showToast(ISLandscapeWebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                }
            }, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkPhoneId() {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("mac", PhoneInfoUtil.getPhoneSerialNo(this));
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ISHttpUtils.post(this.schoolIP + getString(R.string.myis_kaoqin_check_phone_id), null, hashMap, new AnonymousClass15(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISLandscapeWebviewActivity$15  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass15 extends CommonHttpCallback<String> {
        public void onCancelled() {
        }

        public void onFinish() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass15() {
        }

        public void onSuccess(String str) {
            final UpdatePhoneIdJsonBean updatePhoneIdJsonBean = (UpdatePhoneIdJsonBean) new Gson().fromJson(str, UpdatePhoneIdJsonBean.class);
            if (1 == updatePhoneIdJsonBean.getFlag() || 3 == updatePhoneIdJsonBean.getFlag()) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(ISLandscapeWebviewActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(updatePhoneIdJsonBean.getMsg());
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$15$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISLandscapeWebviewActivity.AnonymousClass15.this.m115lambda$onSuccess$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$15(updatePhoneIdJsonBean, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$15$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISLandscapeWebviewActivity.AnonymousClass15.this.m116lambda$onSuccess$1$comexampleisactivitiesmyisISLandscapeWebviewActivity$15(updatePhoneIdJsonBean, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setCloseViewVisible(false);
                iSAlertDialog.show();
            } else if (2 == updatePhoneIdJsonBean.getFlag()) {
                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ISLandscapeWebviewActivity.this, 2131886361);
                iSAlertDialog2.setTitle(2131820695);
                iSAlertDialog2.setMessage(updatePhoneIdJsonBean.getMsg());
                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISLandscapeWebviewActivity$15$$ExternalSyntheticLambda2
                    public final void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                        iSAlertDialog3.dismiss();
                    }
                });
                iSAlertDialog2.setCancelable(false);
                iSAlertDialog2.setCloseViewVisible(false);
                iSAlertDialog2.show();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$0$com-example-is-activities-myis-ISLandscapeWebviewActivity$15  reason: not valid java name */
        public /* synthetic */ void m115lambda$onSuccess$0$comexampleisactivitiesmyisISLandscapeWebviewActivity$15(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            if (1 == updatePhoneIdJsonBean.getFlag()) {
                ISLandscapeWebviewActivity.this.showSendInfoAlert(2);
            } else if (3 == updatePhoneIdJsonBean.getFlag()) {
                ISLandscapeWebviewActivity.this.showSendInfoAlert(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$1$com-example-is-activities-myis-ISLandscapeWebviewActivity$15  reason: not valid java name */
        public /* synthetic */ void m116lambda$onSuccess$1$comexampleisactivitiesmyisISLandscapeWebviewActivity$15(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            if (1 == updatePhoneIdJsonBean.getFlag()) {
                ISLandscapeWebviewActivity.this.finish();
            }
        }

        public void onFail(String str, String str2) {
            ToastUtil.showToast(ISLandscapeWebviewActivity.this, str);
        }

        public void onFail(int i, String str) {
            ToastUtil.showToast(ISLandscapeWebviewActivity.this, i);
        }
    }

    public static Intent getIntentWithUrl(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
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
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public static void startActivityForResultWithUrl(Fragment fragment, String str, String str2) {
        Intent intent = new Intent(fragment.getContext(), ISLandscapeWebviewActivity.class);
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
        fragment.startActivityForResult(intent, 35624);
    }

    public static void startActivityForResultWithUrl(Activity activity2, String str, String str2) {
        Intent intent = new Intent(activity2, ISLandscapeWebviewActivity.class);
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
        activity2.startActivityForResult(intent, 35624);
    }

    public static void startActivityWithUrl(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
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
        context.startActivity(intent);
    }

    public static void startActivityWithUrl(Context context, String str, String str2, boolean z) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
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
        context.startActivity(intent);
    }

    public static void startActvityWithParurl(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
        if (str != null) {
            intent.putExtra(INTENT_KEY_PARTURL, str);
        } else {
            intent.putExtra(INTENT_KEY_PARTURL, "");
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
        context.startActivity(intent);
    }

    public static Intent getIntentWithViewName(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
        if (str != null) {
            intent.putExtra(INTENT_KEY_VIEWNAME, str);
        } else {
            intent.putExtra(INTENT_KEY_VIEWNAME, "");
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
        return intent;
    }

    public static void startActvityWithViewName(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISLandscapeWebviewActivity.class);
        if (str != null) {
            intent.putExtra(INTENT_KEY_VIEWNAME, str);
        } else {
            intent.putExtra(INTENT_KEY_VIEWNAME, "");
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
        context.startActivity(intent);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            HashMap hashMap = new HashMap();
            hashMap.put("aliresult", intent.getStringExtra("aliresult"));
            hashMap.put("payname", intent.getStringExtra("payname"));
            hashMap.put("payid", intent.getStringExtra("payid"));
            hashMap.put("payuserid", intent.getStringExtra("payuserid"));
            hashMap.put("price", intent.getStringExtra("price"));
            hashMap.put("paytype", intent.getStringExtra("paytype"));
            hashMap.put("tradeno", intent.getStringExtra("tradeno"));
            hashMap.put("payFrom", intent.getStringExtra("payFrom"));
            hashMap.put("addressId", intent.getStringExtra("addressId"));
            hashMap.putAll((Map) intent.getSerializableExtra("payresult"));
            Message message = new Message();
            message.what = 1001;
            message.obj = hashMap;
            ISLandscapeWebviewActivity.this.handler.sendMessage(message);
        }
    }
}