package com.example.is.activities.myis;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.l;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISX5WebviewActivity;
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
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.AndroidBug5497Workaround;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.gson.Gson;
import com.monitor.utils.X5WebView;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.export.external.interfaces.PermissionRequest;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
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
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import top.zibin.luban.OnCompressListener;

public class ISX5WebviewActivity extends BaseActivitySimple {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String INTENT_KEY_ORIENTATION = "orientation";
    private static final String INTENT_KEY_PARAM = "param";
    private static final String INTENT_KEY_PARTURL = "parturl";
    private static final String INTENT_KEY_SHOWBTN = "showBtn";
    private static final String INTENT_KEY_URL = "url";
    private static final String INTENT_KEY_VIEWNAME = "viewname";
    private static final int NO_REFRESH = 100;
    private static final int PHOTO = 1;
    public static final int REC_AUDIO = 111;
    public static final int REC_VIDEO = 222;
    public static final int SELECT_AUDIO = 7890;
    public static final int SELECT_VIDEO = 6789;
    private static final int TAKE_PICTURE = 2;
    public static ISX5WebviewActivity activity;
    public static Bitmap bitmap;
    private static String nowURL;
    private SimpleAdapter adapter;
    private ImageButton backBtn;
    private AdapterView.OnItemClickListener clickListener;
    private ImageButton editBtn;
    private String edit_url;
    private boolean fullScreenPlayFlag;
    private Handler handler;
    private String intentParam;
    private String intentParturl;
    private String intentUrl;
    private String intentViewname;
    private boolean isNewIntent;
    private boolean isPhotoPopuShow;
    private boolean isShowTitle;
    private boolean isloadWXpay;
    private View.OnClickListener itemsOnClicks;
    private RelativeLayout layout;
    private LinearLayout linweb;
    private String localTempImgFileName;
    private String localThumbnailFileName;
    private ValueCallback mUploadMessage;
    public X5WebView mWebView;
    private PopupPhotoUtil menuWindow;
    private IX5WebChromeClient.CustomViewCallback myCallBack;
    private View myView;
    private String navicolor;
    private boolean needFinish;
    private boolean needRefresh;
    private ArrayList<Map<String, Object>> oList;
    private ImageButton optBtn;
    private String[][] optBtnArray;
    private String orientation;
    private boolean param_bl;
    private PopupWindow.OnDismissListener photoPopuDismissListener;
    private PopupWindow popupWindow;
    ProgressBar progressBar;
    Receiver receiver;
    private String schoolID;
    private String schoolIP;
    private boolean showBtn;
    private int skipType;
    SlowlyProgressBarUtil slowlyProgressBar;
    private int statusBarHeight;
    private View statusBarView;
    private String[] strList;
    private IconFontTextView titleClose;
    private TextView titleView;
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

    private static /* synthetic */ boolean lambda$initViews$1(View view) {
        return true;
    }

    public ISX5WebviewActivity() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        this.localTempImgFileName = sb.toString();
        this.localThumbnailFileName = "temp_" + this.localTempImgFileName;
        this.isloadWXpay = false;
        this.myView = null;
        this.linweb = null;
        this.myCallBack = null;
        this.fullScreenPlayFlag = false;
        this.needRefresh = false;
        this.needFinish = false;
        this.isNewIntent = false;
        this.isShowTitle = true;
        this.clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.4
            /* JADX WARN: Type inference failed for: r5v1, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r7v2, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                StringBuilder sb2 = new StringBuilder();
                ?? r5 = ISX5WebviewActivity.this;
                sb2.append(WebUrlParamUtil.generateUrlWithViewname(r5, ((ISX5WebviewActivity) r5).schoolIP, "add.view"));
                sb2.append(ISX5WebviewActivity.this.intentParam);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder();
                ?? r7 = ISX5WebviewActivity.this;
                sb4.append(WebUrlParamUtil.generateUrlWithViewname(r7, ((ISX5WebviewActivity) r7).schoolIP, "add.view"));
                sb4.append(ISX5WebviewActivity.this.intentParam);
                sb4.append("&rfgroup=share");
                String sb5 = sb4.toString();
                ISX5WebviewActivity.this.selectedType = i;
                if (ISX5WebviewActivity.this.selectedType != 0 || !"rayfile.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                    if (ISX5WebviewActivity.this.selectedType != 0 || !"rayfiles.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                        if ("news.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                            if (ISX5WebviewActivity.this.selectedType == 0) {
                                ISX5WebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + ISX5WebviewActivity.this.webviewUrl + "');");
                            } else {
                                X5WebView x5WebView = ISX5WebviewActivity.this.mWebView;
                                x5WebView.loadUrl("javascript:;window.location.replace('" + (ISX5WebviewActivity.this.webviewUrl + (ISX5WebviewActivity.this.selectedType - 1)) + "');");
                            }
                        } else if ("address.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                            if (ISX5WebviewActivity.this.getString(R.string.chat_title_phone_contact).equals(ISX5WebviewActivity.this.strList[i])) {
                                ISX5WebviewActivity.this.selectedType = 0;
                            } else {
                                ISX5WebviewActivity.this.selectedType = i + 1;
                            }
                            String str = ISX5WebviewActivity.this.webviewUrl + ISX5WebviewActivity.this.selectedType + (i < ISX5WebviewActivity.this.optBtnArray.length ? ISX5WebviewActivity.this.optBtnArray[i][1] : "");
                            ISX5WebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + str + "');");
                        } else if (ISX5WebviewActivity.this.intentViewname.contains("dkkq.view") || ISX5WebviewActivity.this.intentViewname.contains("dkkqNew.view")) {
                            ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                            iSX5WebviewActivity.showSendInfoAlert(iSX5WebviewActivity.selectedType);
                        } else {
                            X5WebView x5WebView2 = ISX5WebviewActivity.this.mWebView;
                            x5WebView2.loadUrl("javascript:;window.location.replace('" + (ISX5WebviewActivity.this.webviewUrl + ISX5WebviewActivity.this.selectedType) + "');");
                        }
                    } else {
                        ISX5WebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + sb5 + "');");
                    }
                } else {
                    ISX5WebviewActivity.this.mWebView.loadUrl("javascript:;window.location.replace('" + sb3 + "');");
                }
                ISX5WebviewActivity.this.param_bl = true;
                ISX5WebviewActivity.this.popupWindow.dismiss();
            }
        };
        this.handler = new Handler() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.11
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
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(ISX5WebviewActivity.this, arrayList, ISConstant.IS_TINKE_CALLBACK, ISConstant.ISLEARN_UUID, i2, ISX5WebviewActivity.this.handler);
                        } else {
                            BaseActivitySimple baseActivitySimple = ISX5WebviewActivity.this;
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(baseActivitySimple, arrayList, ISConstant.HTML5_ISLEARN_PREFIX + ISX5WebviewActivity.this.getString(R.string.islearn_upload), ISConstant.ISLEARN_UUID, i2, ISX5WebviewActivity.this.handler);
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
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.toast_yes_pay);
                        ISX5WebviewActivity.this.doActionAfterPay(map);
                    } else if (TextUtils.equals(resultStatus, "8000")) {
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.toast_zhifu_yes);
                    } else if (TextUtils.equals(resultStatus, "6001")) {
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.pay_cancel);
                    } else if (TextUtils.equals(resultStatus, "6002")) {
                        ToastUtil.showToast(ISX5WebviewActivity.this, 2131821470);
                    } else {
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.toast_zhifu_not);
                    }
                } else if (i == 1011) {
                    ArrayList arrayList2 = (ArrayList) message.obj;
                    long longValue = ((Long) arrayList2.get(1)).longValue();
                    String str = (String) arrayList2.get(2);
                    MediaJsonBean mediaJsonBean = (MediaJsonBean) new Gson().fromJson((String) arrayList2.get(0), MediaJsonBean.class);
                    String valueOf = String.valueOf(message.arg1);
                    if ("0".equals(valueOf)) {
                        X5WebView x5WebView = ISX5WebviewActivity.this.mWebView;
                        x5WebView.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','" + mediaJsonBean.getImgPath() + "','" + str + "','" + String.valueOf(longValue) + "')");
                    } else {
                        X5WebView x5WebView2 = ISX5WebviewActivity.this.mWebView;
                        x5WebView2.loadUrl("javascript:showZp('" + mediaJsonBean.getFileName() + "','" + mediaJsonBean.getLocalUrl() + "','" + mediaJsonBean.getUrl() + "','" + valueOf + "','','" + str + "','" + String.valueOf(longValue) + "')");
                    }
                } else if (i == 1012) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.upload_failed);
                }
                super.handleMessage(message);
            }
        };
        this.itemsOnClicks = new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.12
            /* JADX WARN: Type inference failed for: r6v28, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                switch (view.getId()) {
                    case 2131361909:
                        ISX5WebviewActivity.this.isPhotoPopuShow = false;
                        ISX5WebviewActivity.this.menuWindow.dismiss();
                        return;
                    case R.id.btn_pick_file /* 2131361927 */:
                    case R.id.btn_pick_file_more /* 2131361928 */:
                        ISX5WebviewActivity.this.isPhotoPopuShow = true;
                        ISX5WebviewActivity.this.menuWindow.dismiss();
                        Intent intent = new Intent();
                        intent.setAction("com.xckj.fileSelector");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setPackage(ISX5WebviewActivity.this.getPackageName());
                        intent.putExtra("colorAccent", UIUtils.getColor(ISX5WebviewActivity.this, (int) R.color.zhuangtailan));
                        if (view.getId() == 2131361928) {
                            intent.putExtra("maxCount", 9);
                        }
                        if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent)) {
                            ISX5WebviewActivity.this.startActivityForResult(intent, 1191);
                            return;
                        } else {
                            ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
                            return;
                        }
                    case R.id.btn_pick_photo /* 2131361929 */:
                        ISX5WebviewActivity.this.isPhotoPopuShow = true;
                        ISX5WebviewActivity.this.menuWindow.dismiss();
                        FileSelect.openGallerySingle(2, new FunctionConfig.Builder().setEnableVideo(false).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.12.3
                            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                                if (ISX5WebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                if (arrayList == null || arrayList.size() == 0) {
                                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.choose_photo_again);
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                    return;
                                }
                                String photoPath = arrayList.get(0).getPhotoPath();
                                if (!FileUtils.isBitmapFile(photoPath)) {
                                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.nonsupport_photo_format);
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                    return;
                                }
                                Uri fileUri = FileUtils.getFileUri(ISX5WebviewActivity.this, CompressImageUtil.rotateImage(photoPath));
                                if (Build.VERSION.SDK_INT >= 21) {
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                                } else {
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue(fileUri);
                                }
                                ISX5WebviewActivity.this.mUploadMessage = null;
                            }

                            public void onHanlderFailure(int i, String str) {
                                Log.e("ChooseImg", "error:" + str);
                                if (ISX5WebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                ISX5WebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.btn_pick_photo_more /* 2131361930 */:
                        ISX5WebviewActivity.this.isPhotoPopuShow = true;
                        ISX5WebviewActivity.this.menuWindow.dismiss();
                        FileSelect.openGalleryMuti(2, new FunctionConfig.Builder().setMutiSelectMaxSize(9).setEnableVideo(false).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.12.4
                            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                                if (ISX5WebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                if (arrayList == null || arrayList.size() == 0) {
                                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.choose_photo_again);
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                    ISX5WebviewActivity.this.mUploadMessage = null;
                                    return;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                if (Build.VERSION.SDK_INT >= 21) {
                                    Iterator<PhotoInfo> it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        String photoPath = it.next().getPhotoPath();
                                        if (!FileUtils.isBitmapFile(photoPath)) {
                                            ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.nonsupport_photo_format);
                                        } else {
                                            arrayList2.add(FileUtils.getFileUri(ISX5WebviewActivity.this, CompressImageUtil.rotateImage(photoPath)));
                                        }
                                    }
                                } else {
                                    arrayList2.add(FileUtils.getFileUri(ISX5WebviewActivity.this, CompressImageUtil.rotateImage(arrayList.get(0).getPhotoPath())));
                                }
                                if (Build.VERSION.SDK_INT >= 21) {
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Uri[]) arrayList2.toArray(new Uri[arrayList2.size()]));
                                } else {
                                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue(arrayList2.get(0));
                                }
                                ISX5WebviewActivity.this.mUploadMessage = null;
                            }

                            public void onHanlderFailure(int i, String str) {
                                Log.e("ChooseImg", "error:" + str);
                                if (ISX5WebviewActivity.this.mUploadMessage == null) {
                                    return;
                                }
                                ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                ISX5WebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.btn_take_photo /* 2131361945 */:
                        ISX5WebviewActivity.this.isPhotoPopuShow = true;
                        ISX5WebviewActivity.this.menuWindow.dismiss();
                        if (ContextCompat.checkSelfPermission(ISX5WebviewActivity.this, "android.permission.CAMERA") == 0 && ContextCompat.checkSelfPermission(ISX5WebviewActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                            if (ISX5WebviewActivity.nowURL != null && ISX5WebviewActivity.nowURL.contains("uploadhomework.view")) {
                                AllCameraActivity.startActivity((Activity) ISX5WebviewActivity.this);
                                return;
                            } else {
                                ISX5WebviewActivity.this.photo();
                                return;
                            }
                        }
                        ?? r6 = ISX5WebviewActivity.this;
                        PermissionDialog.showPermissionDialog((Activity) r6, r6.getString(2131821555), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.12.2
                            public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                                ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                                ISX5WebviewActivity.this.mUploadMessage = null;
                            }
                        });
                        return;
                    case R.id.deleteBtn /* 2131362044 */:
                        ISX5WebviewActivity.this.mWebView.loadUrl("javascript:showDel()");
                        return;
                    case R.id.editBtn /* 2131362062 */:
                        ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                        iSX5WebviewActivity.edit_url = ISX5WebviewActivity.this.webviewUrl + "&edit=yes";
                        ISX5WebviewActivity.this.setHeadData();
                        ISX5WebviewActivity.this.mWebView.loadUrl(ISX5WebviewActivity.this.edit_url, ISX5WebviewActivity.this.webViewHead);
                        ISX5WebviewActivity.this.optBtn.setVisibility(4);
                        ISX5WebviewActivity.this.param_bl = true;
                        return;
                    default:
                        return;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.example.is.activities.myis.ISX5WebviewActivity$12$1  reason: invalid class name */
            /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
            public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
                AnonymousClass1() {
                }

                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(ISX5WebviewActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$12$1$$ExternalSyntheticLambda2
                        public final void onAction(List list) {
                            ISX5WebviewActivity.AnonymousClass12.AnonymousClass1.this.m128lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$12$1(list);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$12$1$$ExternalSyntheticLambda3
                        public final void onAction(List list) {
                            ISX5WebviewActivity.AnonymousClass12.AnonymousClass1.this.m129lambda$OnClick$3$comexampleisactivitiesmyisISX5WebviewActivity$12$1(list);
                        }
                    }).start();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$0$com-example-is-activities-myis-ISX5WebviewActivity$12$1  reason: not valid java name */
                public /* synthetic */ void m128lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$12$1(List list) {
                    if (ISX5WebviewActivity.nowURL != null && ISX5WebviewActivity.nowURL.contains("uploadhomework.view")) {
                        AllCameraActivity.startActivity((Activity) ISX5WebviewActivity.this);
                    } else {
                        ISX5WebviewActivity.this.photo();
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$3$com-example-is-activities-myis-ISX5WebviewActivity$12$1  reason: not valid java name */
                public /* synthetic */ void m129lambda$OnClick$3$comexampleisactivitiesmyisISX5WebviewActivity$12$1(List list) {
                    if (AndPermission.hasAlwaysDeniedPermission(ISX5WebviewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(ISX5WebviewActivity.this);
                        ISAlertDialog iSAlertDialog = new ISAlertDialog(ISX5WebviewActivity.this, 2131886361);
                        iSAlertDialog.setTitle(2131822020);
                        iSAlertDialog.setMessage(ISX5WebviewActivity.this.getString(2131821555));
                        iSAlertDialog.setCancelable(false);
                        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$12$1$$ExternalSyntheticLambda0
                            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                                ISX5WebviewActivity.AnonymousClass12.AnonymousClass1.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                            }
                        });
                        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$12$1$$ExternalSyntheticLambda1
                            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                                ISX5WebviewActivity.AnonymousClass12.AnonymousClass1.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                            }
                        });
                        iSAlertDialog.show();
                    } else {
                        ToastUtil.showToast(ISX5WebviewActivity.this, 2131821555);
                    }
                    ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                    ISX5WebviewActivity.this.mUploadMessage = null;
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
        this.photoPopuDismissListener = new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.13
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (ISX5WebviewActivity.this.mUploadMessage == null || ISX5WebviewActivity.this.isPhotoPopuShow) {
                    return;
                }
                ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                ISX5WebviewActivity.this.mUploadMessage = null;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.webview_x5);
        findViews();
        initData(bundle);
        initViews();
        setListener();
        this.receiver = new Receiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.is.pay");
        registerReceiver(this.receiver, intentFilter);
        AndroidBug5497Workaround.assistActivity(this);
        listenKeyboardVisible();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        if (intent != null) {
            this.showBtn = intent.getBooleanExtra(INTENT_KEY_SHOWBTN, true);
            this.orientation = changeText(intent.getStringExtra(INTENT_KEY_ORIENTATION));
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
        if (this.skipType == 2) {
            if (this.intentViewname.contains("islearn.view")) {
                this.layout.setVisibility(8);
                this.needRefresh = false;
            }
            this.isShowTitle = !this.intentParam.contains("navi=0");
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
            if ("pageonline.view".equals(this.intentViewname)) {
                finish();
                if (!IsStringUtil.isEmpty(this.webviewUrl)) {
                    AppInfoUtil.getBrowserApp(this, this.webviewUrl);
                }
            } else if ("booth.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "add.view") + this.intentParam + "&rffid=phone";
            } else if ("classlog2.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "classlog.view") + "&type=2";
            } else {
                String str = this.intentParam;
                if (str != null) {
                    Show_hide(str);
                }
            }
        }
        this.isNewIntent = true;
        setHeadData();
        this.mWebView.loadUrl(this.webviewUrl, this.webViewHead);
        super.onNewIntent(intent);
    }

    private void findViews() {
        this.titleView = (TextView) findViewById(2131362902);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.titleClose = findViewById(R.id.titleClose);
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.statusBarView = findViewById(R.id.status_bar_view);
        this.optBtn = (ImageButton) findViewById(2131362559);
        this.editBtn = (ImageButton) findViewById(R.id.editBtn);
        this.linweb = (LinearLayout) findViewById(R.id.layouts);
        this.mWebView = findViewById(R.id.is_webview);
        this.progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        this.statusBarHeight = StatusBarUtil.getStatusBarHeight(this);
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        if (bundle != null) {
            this.showBtn = bundle.getBoolean(INTENT_KEY_SHOWBTN, true);
            this.orientation = changeText(bundle.getString(INTENT_KEY_ORIENTATION));
            this.intentViewname = changeText(bundle.getString(INTENT_KEY_VIEWNAME));
            this.intentParam = changeText(bundle.getString(INTENT_KEY_PARAM));
            this.intentUrl = changeText(bundle.getString("url"));
            this.intentParturl = changeText(bundle.getString(INTENT_KEY_PARTURL));
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.showBtn = intent.getBooleanExtra(INTENT_KEY_SHOWBTN, true);
                this.orientation = changeText(intent.getStringExtra(INTENT_KEY_ORIENTATION));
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
        if (this.skipType == 2) {
            if (this.intentViewname.contains("islearn.view")) {
                this.layout.setVisibility(8);
                this.statusBarView.setVisibility(0);
                this.needRefresh = false;
            }
            this.isShowTitle = !this.intentParam.contains("navi=0");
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

    private void listenKeyboardVisible() {
        final View decorView = getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.1
            private int oldDiff;
            private final Rect r = new Rect();

            /* JADX WARN: Type inference failed for: r1v4, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                decorView.getWindowVisibleDisplayFrame(this.r);
                int height = decorView.getRootView().getHeight() - this.r.height();
                boolean z = height > 250 || height < 75;
                if (height != this.oldDiff) {
                    if (z) {
                        ISX5WebviewActivity.this.linweb.setPadding(0, 0, 0, 0);
                    } else {
                        ?? r1 = ISX5WebviewActivity.this;
                        StatusBarUtil.initNaviBar((Activity) r1, ((ISX5WebviewActivity) r1).linweb);
                    }
                    this.oldDiff = height;
                }
            }
        });
    }

    private String changeText(Object obj) {
        return obj != null ? obj.toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        if (this.intentViewname.contains("dkkqNew.view")) {
            checkPhoneId();
        }
        StatusBarUtil.initSystemBar(this, this.layout);
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                ISX5WebviewActivity.this.m121lambda$initViews$0$comexampleisactivitiesmyisISX5WebviewActivity();
            }
        }, 500L);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        this.titleClose.setVisibility(0);
        if (IsStringUtil.isEmpty(this.orientation)) {
            this.orientation = "1";
        }
        setOrientation(this.orientation);
        this.mWebView.setVerticalScrollBarEnabled(false);
        this.mWebView.setScrollBarStyle(0);
        this.mWebView.addJavascriptInterface(new WebAppInterface(this, this.mWebView, this.titleView), "isphone");
        this.mWebView.setWebViewClient(new AnonymousClass2());
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.3
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.3.1
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str2) {
                        ISX5WebviewActivity.startActivityWithUrl(ISX5WebviewActivity.this, str2, "", "");
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            public void onReceivedTitle(WebView webView, String str2) {
                if (str2 != null && !str2.contains("view?") && webView.getUrl() != null && !webView.getUrl().contains(str2)) {
                    String title = webView.getTitle();
                    if (title.contains("IS")) {
                        title = title.replaceAll("IS", "IS");
                    }
                    ISX5WebviewActivity.this.titleView.setText(title);
                }
                super.onReceivedTitle(webView, str2);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r3v1, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            public void openFileChooser(ValueCallback<Uri> valueCallback, String str2, String str3) {
                ISX5WebviewActivity.this.isPhotoPopuShow = false;
                ISX5WebviewActivity.this.mUploadMessage = valueCallback;
                if (!IsStringUtil.isEmpty(str3) && str3.equals("camera")) {
                    ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                    ?? r3 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity.menuWindow = new PopupPhotoUtil((Activity) r3, ((ISX5WebviewActivity) r3).itemsOnClicks, ISX5WebviewActivity.this.photoPopuDismissListener, new String[]{str2}, false, false);
                } else {
                    ISX5WebviewActivity iSX5WebviewActivity2 = ISX5WebviewActivity.this;
                    ?? r32 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity2.menuWindow = new PopupPhotoUtil((Activity) r32, ((ISX5WebviewActivity) r32).itemsOnClicks, ISX5WebviewActivity.this.photoPopuDismissListener, new String[]{str2}, true, false);
                }
                ISX5WebviewActivity.this.menuWindow.showAtLocation(ISX5WebviewActivity.this.findViewById(2131362902), 81, 0, 0);
                ISX5WebviewActivity.this.needRefresh = false;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r1v1, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                String[] acceptTypes = fileChooserParams.getAcceptTypes();
                boolean z = fileChooserParams.getMode() == 1;
                if (fileChooserParams.isCaptureEnabled()) {
                    ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                    ?? r1 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity.menuWindow = new PopupPhotoUtil((Activity) r1, ((ISX5WebviewActivity) r1).itemsOnClicks, ISX5WebviewActivity.this.photoPopuDismissListener, acceptTypes, false, z);
                } else {
                    ISX5WebviewActivity iSX5WebviewActivity2 = ISX5WebviewActivity.this;
                    ?? r12 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity2.menuWindow = new PopupPhotoUtil((Activity) r12, ((ISX5WebviewActivity) r12).itemsOnClicks, ISX5WebviewActivity.this.photoPopuDismissListener, acceptTypes, true, z);
                }
                ISX5WebviewActivity.this.mUploadMessage = valueCallback;
                ISX5WebviewActivity.this.menuWindow.showAtLocation(ISX5WebviewActivity.this.findViewById(2131362902), 81, 0, 0);
                ISX5WebviewActivity.this.needRefresh = false;
                return true;
            }

            public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
                Log.e("cjqlog", "onPermissionRequestCanceled ");
                super.onPermissionRequestCanceled(permissionRequest);
            }

            public void onPermissionRequest(final PermissionRequest permissionRequest) {
                String[] resources;
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                for (String str2 : permissionRequest.getResources()) {
                    str2.hashCode();
                    if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                        sb.append(ISX5WebviewActivity.this.getString(R.string.qrcode_camera));
                        sb.append(",");
                        arrayList.add("android.permission.CAMERA");
                    } else if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        sb.append(ISX5WebviewActivity.this.getString(R.string.audio_record));
                        sb.append(",");
                        arrayList.add("android.permission.RECORD_AUDIO");
                    }
                }
                if (arrayList.size() <= 0) {
                    permissionRequest.deny();
                    return;
                }
                String valueOf = String.valueOf(SPUtils.get(ISX5WebviewActivity.this, "audioPermission", ""));
                String valueOf2 = String.valueOf(SPUtils.get(ISX5WebviewActivity.this, "videoPermission", ""));
                if (valueOf.contains(permissionRequest.getOrigin().getAuthority())) {
                    arrayList.remove("android.permission.RECORD_AUDIO");
                }
                if (valueOf2.contains(permissionRequest.getOrigin().getAuthority())) {
                    arrayList.remove("android.permission.CAMERA");
                }
                if (arrayList.size() <= 0) {
                    permissionRequest.grant(permissionRequest.getResources());
                } else if (sb.length() > 0) {
                    String substring = sb.substring(0, sb.length() - 2);
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(ISX5WebviewActivity.this, 2131886361);
                    iSAlertDialog.setTitle(2131820695);
                    iSAlertDialog.setMessage(ISX5WebviewActivity.this.getString(2131821577, new Object[]{permissionRequest.getOrigin().getAuthority(), substring}));
                    iSAlertDialog.setCancelable(false);
                    iSAlertDialog.setPositiveButton(2131820897, new AnonymousClass2(arrayList, permissionRequest, valueOf, valueOf2));
                    iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.3.3
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                            iSAlertDialog2.dismiss();
                            permissionRequest.deny();
                        }
                    });
                    iSAlertDialog.show();
                } else {
                    permissionRequest.deny();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.example.is.activities.myis.ISX5WebviewActivity$3$2  reason: invalid class name */
            /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
            public class AnonymousClass2 implements ISAlertDialog.OnClickListener {
                final /* synthetic */ String val$audioHost;
                final /* synthetic */ ArrayList val$permissionList;
                final /* synthetic */ PermissionRequest val$request;
                final /* synthetic */ String val$videoHost;

                AnonymousClass2(ArrayList arrayList, PermissionRequest permissionRequest, String str, String str2) {
                    this.val$permissionList = arrayList;
                    this.val$request = permissionRequest;
                    this.val$audioHost = str;
                    this.val$videoHost = str2;
                }

                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    ArrayList arrayList = this.val$permissionList;
                    Request rationale = AndPermission.with(ISX5WebviewActivity.this).permission((String[]) arrayList.toArray(new String[arrayList.size()])).rationale(new Rationale() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$3$2$$ExternalSyntheticLambda4
                        public final void showRationale(Context context, List list, RequestExecutor requestExecutor) {
                            ISX5WebviewActivity.AnonymousClass3.AnonymousClass2.this.m133lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$3$2(context, list, requestExecutor);
                        }
                    });
                    final PermissionRequest permissionRequest = this.val$request;
                    final ArrayList arrayList2 = this.val$permissionList;
                    final String str = this.val$audioHost;
                    final String str2 = this.val$videoHost;
                    Request onGranted = rationale.onGranted(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$3$2$$ExternalSyntheticLambda3
                        public final void onAction(List list) {
                            ISX5WebviewActivity.AnonymousClass3.AnonymousClass2.this.m134lambda$OnClick$1$comexampleisactivitiesmyisISX5WebviewActivity$3$2(permissionRequest, arrayList2, str, str2, list);
                        }
                    });
                    final PermissionRequest permissionRequest2 = this.val$request;
                    onGranted.onDenied(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$3$2$$ExternalSyntheticLambda2
                        public final void onAction(List list) {
                            ISX5WebviewActivity.AnonymousClass3.AnonymousClass2.this.m135lambda$OnClick$4$comexampleisactivitiesmyisISX5WebviewActivity$3$2(permissionRequest2, list);
                        }
                    }).start();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$0$com-example-is-activities-myis-ISX5WebviewActivity$3$2  reason: not valid java name */
                public /* synthetic */ void m133lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$3$2(Context context, List list, RequestExecutor requestExecutor) {
                    PermissionDialog.showPermissionDialog(ISX5WebviewActivity.this, ISX5WebviewActivity.this.getString(2131821559), requestExecutor, (ISAlertDialog.OnClickListener) null);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$1$com-example-is-activities-myis-ISX5WebviewActivity$3$2  reason: not valid java name */
                public /* synthetic */ void m134lambda$OnClick$1$comexampleisactivitiesmyisISX5WebviewActivity$3$2(PermissionRequest permissionRequest, ArrayList arrayList, String str, String str2, List list) {
                    permissionRequest.grant(permissionRequest.getResources());
                    if (arrayList.contains("android.permission.RECORD_AUDIO")) {
                        BaseActivitySimple baseActivitySimple = ISX5WebviewActivity.this;
                        SPUtils.put(baseActivitySimple, "audioPermission", str + permissionRequest.getOrigin().getAuthority() + "\n");
                    }
                    if (arrayList.contains("android.permission.CAMERA")) {
                        BaseActivitySimple baseActivitySimple2 = ISX5WebviewActivity.this;
                        SPUtils.put(baseActivitySimple2, "videoPermission", str2 + permissionRequest.getOrigin().getAuthority() + "\n");
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$OnClick$4$com-example-is-activities-myis-ISX5WebviewActivity$3$2  reason: not valid java name */
                public /* synthetic */ void m135lambda$OnClick$4$comexampleisactivitiesmyisISX5WebviewActivity$3$2(PermissionRequest permissionRequest, List list) {
                    final SettingService permissionSetting = AndPermission.permissionSetting(ISX5WebviewActivity.this);
                    ISAlertDialog.createDialog(ISX5WebviewActivity.this, 2131820695, ISX5WebviewActivity.this.getString(2131820795), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$3$2$$ExternalSyntheticLambda0
                        public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            ISX5WebviewActivity.AnonymousClass3.AnonymousClass2.lambda$OnClick$2(permissionSetting, iSAlertDialog, view);
                        }
                    }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$3$2$$ExternalSyntheticLambda1
                        public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            ISX5WebviewActivity.AnonymousClass3.AnonymousClass2.lambda$OnClick$3(permissionSetting, iSAlertDialog, view);
                        }
                    }).show();
                    permissionRequest.deny();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public static /* synthetic */ void lambda$OnClick$2(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
                    settingService.execute();
                    iSAlertDialog.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public static /* synthetic */ void lambda$OnClick$3(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
                    settingService.cancel();
                    iSAlertDialog.dismiss();
                }
            }

            public void onShowCustomView(View view, IX5WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                ISX5WebviewActivity.this.fullScreenPlayFlag = true;
                ISX5WebviewActivity.this.setRequestedOrientation(0);
                if (ISX5WebviewActivity.this.myView == null) {
                    ISX5WebviewActivity.this.linweb.removeAllViews();
                    ISX5WebviewActivity.this.linweb.addView(view);
                    ISX5WebviewActivity.this.myView = view;
                    ISX5WebviewActivity.this.myCallBack = customViewCallback;
                    return;
                }
                customViewCallback.onCustomViewHidden();
            }

            public void onHideCustomView() {
                super.onHideCustomView();
                ISX5WebviewActivity.this.fullScreenPlayFlag = false;
                ISX5WebviewActivity.this.setRequestedOrientation(1);
                if (ISX5WebviewActivity.this.myView == null) {
                    return;
                }
                ISX5WebviewActivity.this.linweb.removeView(ISX5WebviewActivity.this.myView);
                ISX5WebviewActivity.this.myView = null;
                ISX5WebviewActivity.this.linweb.addView(ISX5WebviewActivity.this.layout);
                ISX5WebviewActivity.this.linweb.addView(ISX5WebviewActivity.this.mWebView);
                ISX5WebviewActivity.this.myCallBack.onCustomViewHidden();
            }

            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    ISX5WebviewActivity.this.progressBar.setVisibility(8);
                }
                if (ISX5WebviewActivity.this.slowlyProgressBar == null) {
                    ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                    iSX5WebviewActivity.slowlyProgressBar = new SlowlyProgressBarUtil(iSX5WebviewActivity.progressBar, ISX5WebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                ISX5WebviewActivity.this.slowlyProgressBar.setProgress(i);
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
            if ("pageonline.view".equals(this.intentViewname)) {
                finish();
                if (!IsStringUtil.isEmpty(this.webviewUrl)) {
                    AppInfoUtil.getBrowserApp(this, this.webviewUrl);
                }
            } else if ("booth.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "add.view") + this.intentParam + "&rffid=phone";
            } else if ("classlog2.view".equals(this.intentViewname)) {
                this.webviewUrl = WebUrlParamUtil.generateUrlWithViewname(this, this.schoolIP, "classlog.view") + "&type=2";
            } else {
                String str2 = this.intentParam;
                if (str2 != null) {
                    Show_hide(str2);
                }
            }
        }
        Log.e("guggle", "webviewUrl:" + this.webviewUrl);
        setHeadData();
        this.mWebView.loadUrl(this.webviewUrl, this.webViewHead);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initViews$0$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m121lambda$initViews$0$comexampleisactivitiesmyisISX5WebviewActivity() {
        StatusBarUtil.initNaviBar(this, this.linweb);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISX5WebviewActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 extends WebViewClient {
        AnonymousClass2() {
        }

        /* JADX WARN: Type inference failed for: r7v15, types: [com.example.is.activities.myis.ISX5WebviewActivity, android.app.Activity] */
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("weixin://wap/pay?")) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent)) {
                        ISX5WebviewActivity.this.startActivity(intent);
                    } else {
                        ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
                    }
                    ISX5WebviewActivity.this.needRefresh = false;
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    ISX5WebviewActivity.this.showToastMsg(2131821505);
                    ISX5WebviewActivity.this.mWebView.goBack();
                    return true;
                }
            }
            if (str.startsWith("alipays://platformapi/startApp")) {
                try {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent2)) {
                        ISX5WebviewActivity.this.startActivity(intent2);
                    } else {
                        ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    ISX5WebviewActivity.this.showToastMsg(2131821502);
                    ISX5WebviewActivity.this.mWebView.goBack();
                    return true;
                }
            } else if (str.startsWith("tel:")) {
                final Intent intent3 = new Intent("android.intent.action.CALL", Uri.parse(str));
                if (ContextCompat.checkSelfPermission(ISX5WebviewActivity.this, "android.permission.CALL_PHONE") != 0) {
                    ?? r7 = ISX5WebviewActivity.this;
                    PermissionDialog.showPermissionDialog((Activity) r7, r7.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1
                        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            iSAlertDialog.dismiss();
                            AndPermission.with(ISX5WebviewActivity.this).permission(new String[]{"android.permission.CALL_PHONE"}).rationale(new Rationale() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1.3
                                public void showRationale(Context context, List<String> list, RequestExecutor requestExecutor) {
                                    PermissionDialog.showPermissionDialog(ISX5WebviewActivity.this, ISX5WebviewActivity.this.getString(2131821552), requestExecutor, (ISAlertDialog.OnClickListener) null);
                                }
                            }).onGranted(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1.2
                                public void onAction(List<String> list) {
                                    if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent3)) {
                                        ISX5WebviewActivity.this.startActivity(intent3);
                                    } else {
                                        ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
                                    }
                                }
                            }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1.1
                                public void onAction(List<String> list) {
                                    if (AndPermission.hasAlwaysDeniedPermission(ISX5WebviewActivity.this, new String[]{"android.permission.CALL_PHONE"})) {
                                        final SettingService permissionSetting = AndPermission.permissionSetting(ISX5WebviewActivity.this);
                                        ISAlertDialog.createDialog(ISX5WebviewActivity.this, 2131820695, ISX5WebviewActivity.this.getString(2131821552), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1.1.1
                                            public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                                permissionSetting.execute();
                                                iSAlertDialog2.dismiss();
                                            }
                                        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.2.1.1.2
                                            public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                                permissionSetting.cancel();
                                                iSAlertDialog2.dismiss();
                                            }
                                        }).show();
                                        return;
                                    }
                                    ToastUtil.showToast(ISX5WebviewActivity.this, 2131821552);
                                }
                            }).start();
                        }
                    }, (ISAlertDialog.OnClickListener) null);
                } else if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent3)) {
                    ISX5WebviewActivity.this.startActivity(intent3);
                } else {
                    ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
                }
                return true;
            } else if (!str.startsWith("newtab:")) {
                String unused = ISX5WebviewActivity.nowURL = str;
                if (ISX5WebviewActivity.this.slowlyProgressBar != null) {
                    ISX5WebviewActivity.this.slowlyProgressBar.destroy();
                    ISX5WebviewActivity.this.slowlyProgressBar = null;
                    ISX5WebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISX5WebviewActivity.this.progressBar, ISX5WebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
            } else {
                String replace = str.replace("newtab:", "");
                if (FileUtils.isBitmapFile(replace)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(replace);
                    BigPhotoViewActivity.startActivity(ISX5WebviewActivity.this, arrayList, 0);
                } else {
                    ISX5WebviewActivity.startActivityWithUrl(ISX5WebviewActivity.this, replace, "", "");
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String unused = ISX5WebviewActivity.nowURL = str;
            if (!ISX5WebviewActivity.this.param_bl) {
                ISX5WebviewActivity.this.Show_hide(str);
            }
            super.onPageStarted(webView, str, bitmap);
        }

        public void onPageFinished(WebView webView, String str) {
            if (str.contains(ISPayConstant.WX_PAY_CANCEL_URL)) {
                if (ISX5WebviewActivity.this.isloadWXpay) {
                    ISX5WebviewActivity.this.isloadWXpay = false;
                    ISX5WebviewActivity.this.webviewback();
                } else {
                    ISX5WebviewActivity.this.isloadWXpay = true;
                }
            }
            if (!IsStringUtil.isEmpty(ISX5WebviewActivity.nowURL) && !str.equals(ISX5WebviewActivity.nowURL)) {
                super.onPageFinished(webView, str);
                return;
            }
            if (webView.getTitle() != null && !webView.getTitle().contains("view?") && webView.getUrl() != null && !webView.getUrl().contains(webView.getTitle())) {
                String title = webView.getTitle();
                if (title.contains("IS")) {
                    title = title.replace("IS", "IS");
                }
                ISX5WebviewActivity.this.titleView.setText(title);
            }
            webView.loadUrl("javascript: var allLinks = document.getElementsByTagName('a'); if (allLinks) {var i;for (i=0; i<allLinks.length; i++) {var link = allLinks[i];var target = link.getAttribute('target'); if (target && target == '_blank') {link.href = 'newtab:'+link.href;link.setAttribute('target','_self');}}}");
            if (str.contains("navi=0")) {
                ISX5WebviewActivity.this.isShowTitle = false;
                ISX5WebviewActivity.this.needRefresh = true;
            } else if (str.contains("navi=1")) {
                ISX5WebviewActivity.this.isShowTitle = true;
                ISX5WebviewActivity.this.needRefresh = true;
            }
            if (ISX5WebviewActivity.this.isShowTitle) {
                ISX5WebviewActivity.this.layout.setVisibility(0);
                ISX5WebviewActivity.this.statusBarView.setVisibility(8);
            } else {
                ISX5WebviewActivity.this.layout.setVisibility(8);
                ISX5WebviewActivity.this.statusBarView.setVisibility(0);
            }
            ISX5WebviewActivity.this.param_bl = false;
            if (str.contains("&edit=yes")) {
                ISX5WebviewActivity.this.mWebView.post(new Runnable() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ISX5WebviewActivity.AnonymousClass2.this.m132lambda$onPageFinished$0$comexampleisactivitiesmyisISX5WebviewActivity$2();
                    }
                });
            }
            super.onPageFinished(webView, str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onPageFinished$0$com-example-is-activities-myis-ISX5WebviewActivity$2  reason: not valid java name */
        public /* synthetic */ void m132lambda$onPageFinished$0$comexampleisactivitiesmyisISX5WebviewActivity$2() {
            ISX5WebviewActivity.this.editBtn.setVisibility(4);
        }
    }

    private void setListener() {
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISX5WebviewActivity.this.m122lambda$setListener$2$comexampleisactivitiesmyisISX5WebviewActivity(view);
            }
        });
        this.titleClose.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISX5WebviewActivity.this.m123lambda$setListener$3$comexampleisactivitiesmyisISX5WebviewActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$2$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m122lambda$setListener$2$comexampleisactivitiesmyisISX5WebviewActivity(View view) {
        if (this.fullScreenPlayFlag) {
            this.fullScreenPlayFlag = false;
            setRequestedOrientation(1);
            View view2 = this.myView;
            if (view2 == null) {
                return;
            }
            this.linweb.removeView(view2);
            this.myView = null;
            this.linweb.addView(this.layout);
            this.linweb.addView(this.mWebView);
            this.myCallBack.onCustomViewHidden();
            return;
        }
        webviewback();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$3$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m123lambda$setListener$3$comexampleisactivitiesmyisISX5WebviewActivity(View view) {
        finish();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean(INTENT_KEY_SHOWBTN, this.showBtn);
        bundle.putString(INTENT_KEY_ORIENTATION, BaseStringUtil.getUnNullString(this.orientation));
        bundle.putString(INTENT_KEY_VIEWNAME, BaseStringUtil.getUnNullString(this.intentViewname));
        bundle.putString(INTENT_KEY_PARAM, BaseStringUtil.getUnNullString(this.intentParam));
        bundle.putString("url", BaseStringUtil.getUnNullString(this.intentUrl));
        bundle.putString(INTENT_KEY_PARTURL, BaseStringUtil.getUnNullString(this.intentParturl));
        super.onSaveInstanceState(bundle);
    }

    public void setOrientation(String str) {
        if (str.equals("0")) {
            if (getRequestedOrientation() != 0) {
                setRequestedOrientation(0);
            }
        } else if (getRequestedOrientation() != 1) {
            setRequestedOrientation(1);
        }
    }

    public void Show_hide(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        if (str.contains("email/detaillist.json") && this.showBtn) {
            this.editBtn.setVisibility(8);
            this.optBtn.setVisibility(8);
            return;
        }
        if (str.contains("optbtn=1") && this.showBtn) {
            this.optBtn.setVisibility(0);
            this.optBtn.setBackgroundResource(R.drawable.android_btn_opt);
        }
        if (str.contains("editbtn=1") && this.showBtn) {
            this.editBtn.setVisibility(0);
            this.editBtn.setImageResource(R.drawable.edit);
            this.editBtn.setOnClickListener(this.itemsOnClicks);
        }
    }

    public void webviewback() {
        if (this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            finish();
        }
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
        X5WebView x5WebView = this.mWebView;
        if (x5WebView != null && x5WebView.getUrl().contains("/phone/monitorNew.view")) {
            this.mWebView.loadUrl("javascript:window.vm.talkStop()");
            this.mWebView.reload();
        }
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
    /* renamed from: lambda$showSendInfoAlert$4$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m124lambda$showSendInfoAlert$4$comexampleisactivitiesmyisISX5WebviewActivity(PhoneInfo phoneInfo, ISAlertDialog iSAlertDialog, View view) {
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
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.5
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                } else {
                    ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                }
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(ISX5WebviewActivity.this, str3);
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(ISX5WebviewActivity.this, i);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISX5WebviewActivity$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 implements ISAlertDialog.OnClickListener {
        AnonymousClass6() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(ISX5WebviewActivity.this).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda4
                public final void onAction(List list) {
                    ISX5WebviewActivity.AnonymousClass6.this.m137lambda$OnClick$2$comexampleisactivitiesmyisISX5WebviewActivity$6(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda5
                public final void onAction(List list) {
                    ISX5WebviewActivity.AnonymousClass6.this.m138lambda$OnClick$5$comexampleisactivitiesmyisISX5WebviewActivity$6(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-myis-ISX5WebviewActivity$6  reason: not valid java name */
        public /* synthetic */ void m137lambda$OnClick$2$comexampleisactivitiesmyisISX5WebviewActivity$6(List list) {
            if (Build.VERSION.SDK_INT < 27 || PhoneInfoUtil.isLocationEnabled(ISX5WebviewActivity.this)) {
                ISX5WebviewActivity.this.showSendWifiInfoAlert();
                return;
            }
            ?? r0 = ISX5WebviewActivity.this;
            ISAlertDialog createDialog = ISAlertDialog.createDialog((Context) r0, 2131820695, r0.getString(2131821559), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda0
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISX5WebviewActivity.AnonymousClass6.this.m136lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$6(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-myis-ISX5WebviewActivity$6  reason: not valid java name */
        public /* synthetic */ void m136lambda$OnClick$0$comexampleisactivitiesmyisISX5WebviewActivity$6(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            if (AppInfoUtil.isIntentAvaileble(ISX5WebviewActivity.this, intent)) {
                ISX5WebviewActivity.this.startActivityForResult(intent, 0);
            } else {
                ToastUtil.showToast(ISX5WebviewActivity.this, 2131820715);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* renamed from: lambda$OnClick$5$com-example-is-activities-myis-ISX5WebviewActivity$6  reason: not valid java name */
        public /* synthetic */ void m138lambda$OnClick$5$comexampleisactivitiesmyisISX5WebviewActivity$6(List list) {
            if (Build.VERSION.SDK_INT < 27) {
                ISX5WebviewActivity.this.showSendWifiInfoAlert();
            } else if (AndPermission.hasAlwaysDeniedPermission(ISX5WebviewActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(ISX5WebviewActivity.this);
                ?? r1 = ISX5WebviewActivity.this;
                ISAlertDialog.createDialog((Context) r1, 2131820695, r1.getString(2131821559), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        ISX5WebviewActivity.AnonymousClass6.lambda$OnClick$3(permissionSetting, iSAlertDialog, view);
                    }
                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$6$$ExternalSyntheticLambda2
                    public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        ISX5WebviewActivity.AnonymousClass6.lambda$OnClick$4(permissionSetting, iSAlertDialog, view);
                    }
                }).show();
            } else {
                ToastUtil.showToast(ISX5WebviewActivity.this, 2131821559);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showSendInfoAlert(int i) {
        if (i == 0) {
            final PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this);
            ISAlertDialog.createDialog(this, 2131820695, getString(R.string.alert_phone_only) + phoneInfo.getPhoneID(), (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda4
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISX5WebviewActivity.this.m124lambda$showSendInfoAlert$4$comexampleisactivitiesmyisISX5WebviewActivity(phoneInfo, iSAlertDialog, view);
                }
            }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda6
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            }).show();
        } else if (i == 1) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                PermissionDialog.showPermissionDialog(this, getString(2131821559), new AnonymousClass6(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.7
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        if (Build.VERSION.SDK_INT < 27) {
                            ISX5WebviewActivity.this.showSendWifiInfoAlert();
                        }
                        iSAlertDialog.dismiss();
                    }
                });
            } else {
                showSendWifiInfoAlert();
            }
        } else if (i != 2) {
        } else {
            PhoneInfo phoneInfo2 = PhoneInfoUtil.getPhoneInfo(this);
            ISAlertDialog.createDialog(this, 2131820695, getString(R.string.alert_phone_only) + phoneInfo2.getPhoneID(), (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda2
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISX5WebviewActivity.this.m125lambda$showSendInfoAlert$6$comexampleisactivitiesmyisISX5WebviewActivity(iSAlertDialog, view);
                }
            }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    ISX5WebviewActivity.this.m126lambda$showSendInfoAlert$7$comexampleisactivitiesmyisISX5WebviewActivity(iSAlertDialog, view);
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$6$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m125lambda$showSendInfoAlert$6$comexampleisactivitiesmyisISX5WebviewActivity(ISAlertDialog iSAlertDialog, View view) {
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
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.8
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("0".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                    return;
                }
                ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                ISX5WebviewActivity.this.finish();
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(ISX5WebviewActivity.this, str3);
                ISX5WebviewActivity.this.finish();
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(ISX5WebviewActivity.this, i);
                ISX5WebviewActivity.this.finish();
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showSendInfoAlert$7$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m126lambda$showSendInfoAlert$7$comexampleisactivitiesmyisISX5WebviewActivity(ISAlertDialog iSAlertDialog, View view) {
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
        iSAlertDialog.setPositiveButton((int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda5
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                ISX5WebviewActivity.this.m127lambda$showSendWifiInfoAlert$8$comexampleisactivitiesmyisISX5WebviewActivity(phoneInfo, iSAlertDialog2, view);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$$ExternalSyntheticLambda7
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.setEditVisibility(true);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendWifiInfoAlert$8$com-example-is-activities-myis-ISX5WebviewActivity  reason: not valid java name */
    public /* synthetic */ void m127lambda$showSendWifiInfoAlert$8$comexampleisactivitiesmyisISX5WebviewActivity(PhoneInfo phoneInfo, ISAlertDialog iSAlertDialog, View view) {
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
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_send_phone_only), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.9
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                } else {
                    ToastUtil.showToast(ISX5WebviewActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                }
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(ISX5WebviewActivity.this, str);
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(ISX5WebviewActivity.this, i);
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
                CompressImageUtil.compressImageFile(this, arrayList, this.localTempImgDir, new OnCompressListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.10
                    public void onStart() {
                    }

                    public void onSuccess(File file) {
                        Uri fileUri = FileUtils.getFileUri(ISX5WebviewActivity.this, file);
                        if (Build.VERSION.SDK_INT >= 21) {
                            ISX5WebviewActivity.this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
                        } else {
                            ISX5WebviewActivity.this.mUploadMessage.onReceiveValue(fileUri);
                        }
                        ISX5WebviewActivity.this.mUploadMessage = null;
                    }

                    public void onError(Throwable th) {
                        ISX5WebviewActivity.this.mUploadMessage.onReceiveValue((Object) null);
                        ISX5WebviewActivity.this.mUploadMessage = null;
                    }
                });
                return;
            }
            ToastUtil.showToast(this, (int) R.string.take_photo_again);
            this.mUploadMessage.onReceiveValue((Object) null);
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
                        valueCallback.onReceiveValue((Object) null);
                        return;
                    }
                    String stringExtra = intent.getStringExtra("path");
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("pathList");
                    if (IsStringUtil.isEmpty(stringExtra) && stringArrayListExtra == null && stringArrayListExtra.size() <= 0) {
                        showToastMsg(R.string.toast_not_file);
                        this.mUploadMessage.onReceiveValue((Object) null);
                    } else if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<String> it = stringArrayListExtra.iterator();
                        while (it.hasNext()) {
                            File file = new File(it.next());
                            if (file.exists()) {
                                if (file.isFile() & (file.length() > 0)) {
                                    arrayList4.add(FileUtils.getFileUri(this, file));
                                }
                            }
                        }
                        this.mUploadMessage.onReceiveValue(arrayList4.toArray(new Uri[arrayList4.size()]));
                    } else if (!IsStringUtil.isEmpty(stringExtra)) {
                        File file2 = new File(stringExtra);
                        if (!file2.exists() || !file2.isFile() || file2.length() <= 0) {
                            showToastMsg(R.string.toast_not_file);
                            this.mUploadMessage.onReceiveValue((Object) null);
                            return;
                        }
                        this.mUploadMessage.onReceiveValue(new Uri[]{FileUtils.getFileUri(this, file2)});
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
                    File file3 = new File(stringExtra2);
                    if (file3.exists() && file3.isFile()) {
                        if (!FileUtils.isBitmapFile(stringExtra2)) {
                            showToastMsg(R.string.toast_image_nonsupport);
                            return;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(file3.getAbsolutePath());
                        new RecordHttpMultipartPostUtil(this, arrayList5, ISConstant.HTML5_ISLEARN_PREFIX + getString(R.string.islearn_upload), stringExtra3, 2, this.handler).execute(new String[0]);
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
                            this.mUploadMessage.onReceiveValue((Object) null);
                        } else {
                            chooseResule(stringExtra4, "audio");
                        }
                    }
                    this.needRefresh = false;
                    return;
                case 10598:
                    if (i2 != -1 || intent == null) {
                        return;
                    }
                    String stringExtra5 = intent.getStringExtra("scan_extra");
                    this.mWebView.loadUrl("javascript:ISCallback(" + stringExtra5 + ")");
                    return;
                case 49587:
                    this.mWebView.loadUrl("javascript:refreshPage()");
                    return;
                case 58285:
                    if (i2 == -1) {
                        String stringExtra6 = intent.getStringExtra("payfor");
                        stringExtra6.hashCode();
                        switch (stringExtra6.hashCode()) {
                            case 84989:
                                if (stringExtra6.equals(ISPayConstant.PAY_FOR_VIP)) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 79238569:
                                if (stringExtra6.equals(ISPayConstant.PAY_FOR_STUDY)) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 438165864:
                                if (stringExtra6.equals(ISPayConstant.PAY_FOR_SHOPPING)) {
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
                                String stringExtra7 = intent.getStringExtra("callbackurl");
                                if (!IsStringUtil.isEmpty(stringExtra7)) {
                                    setHeadData();
                                    this.mWebView.loadUrl(WebUrlParamUtil.generateUrlWithUrl(this, stringExtra7), this.webViewHead);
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
            this.mUploadMessage.onReceiveValue((Object) null);
        } else if ("file".equals(data2.getScheme())) {
            Uri fileUri = FileUtils.getFileUri(this, CompressImageUtil.rotateImage(data2.getPath()));
            if (Build.VERSION.SDK_INT >= 21) {
                this.mUploadMessage.onReceiveValue(new Uri[]{fileUri});
            } else {
                this.mUploadMessage.onReceiveValue(fileUri);
            }
        } else {
            Uri fileUri2 = FileUtils.getFileUri(this, CompressImageUtil.rotateImage(CompressImageUtil.changeUriToPath(this, data2)));
            if (Build.VERSION.SDK_INT >= 21) {
                this.mUploadMessage.onReceiveValue(new Uri[]{fileUri2});
            } else {
                this.mUploadMessage.onReceiveValue(fileUri2);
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
                intent.putExtra(INTENT_KEY_ORIENTATION, 0);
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
        static final /* synthetic */ boolean $assertionsDisabled = false;

        WebAppInterface(Activity activity, X5WebView x5WebView, TextView textView) {
            super(activity, (WebView) x5WebView, textView.getId());
        }

        @JavascriptInterface
        public void setSurface(String str, Surface surface) {
            SimpleExoPlayer build = new SimpleExoPlayer.Builder(ISX5WebviewActivity.this).build();
            build.setMediaItem(MediaItem.fromUri(str));
            build.prepare();
            build.play();
            build.setVideoSurface(surface);
        }

        @Override // com.example.is.utils.tool.WebviewInterfaceUtil
        @JavascriptInterface
        public void showBigImage(String str) {
            ISX5WebviewActivity.this.needRefresh = false;
            super.showBigImage(str);
        }

        @Override // com.example.is.utils.tool.WebviewInterfaceUtil
        @JavascriptInterface
        public void openBrowser(String str) {
            ISX5WebviewActivity.this.needFinish = true;
            super.openBrowser(str);
        }

        public void getoneoptbtn(String str, final String str2) {
            if (str != null && str2 != null) {
                ISX5WebviewActivity.this.mWebView.post(new Runnable() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ISX5WebviewActivity.WebAppInterface.this.m143lambda$getoneoptbtn$0$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface();
                    }
                });
            }
            String[] split = str.split(",");
            ISX5WebviewActivity.this.optBtnArray = (String[][]) Array.newInstance(String.class, 100, 2);
            ISX5WebviewActivity.this.strList = new String[split.length / 2];
            int length = split.length;
            for (int i = 0; i < length; i += 2) {
                if (i % 2 == 0) {
                    int i2 = i / 2;
                    ISX5WebviewActivity.this.optBtnArray[i2][0] = split[i];
                    ISX5WebviewActivity.this.optBtnArray[i2][1] = split[i + 1];
                    ISX5WebviewActivity.this.strList[i2] = split[i];
                }
            }
            if (ISX5WebviewActivity.this.optBtn.getBackground().equals(ISX5WebviewActivity.this.getResources().getDrawable(17301566))) {
                ISX5WebviewActivity.this.setHeadData();
                ISX5WebviewActivity.this.mWebView.loadUrl(ISX5WebviewActivity.this.edit_url, ISX5WebviewActivity.this.webViewHead);
            } else if (ISX5WebviewActivity.this.strList.length != 0) {
                ISX5WebviewActivity.this.optBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ISX5WebviewActivity.WebAppInterface.this.m144lambda$getoneoptbtn$1$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(str2, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getoneoptbtn$0$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m143lambda$getoneoptbtn$0$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface() {
            if (ISX5WebviewActivity.this.showBtn) {
                ISX5WebviewActivity.this.optBtn.setVisibility(0);
                ISX5WebviewActivity.this.optBtn.setBackgroundResource(R.drawable.android_btn_opt);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getoneoptbtn$1$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m144lambda$getoneoptbtn$1$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(String str, View view) {
            showPopupWindowvn(10, 10, str);
        }

        @JavascriptInterface
        public void getOptBtn(String str) {
            ISX5WebviewActivity.this.mWebView.post(new Runnable() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    ISX5WebviewActivity.WebAppInterface.this.m140lambda$getOptBtn$3$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface();
                }
            });
            if (str != null) {
                ISX5WebviewActivity.this.mWebView.post(new Runnable() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ISX5WebviewActivity.WebAppInterface.this.m141lambda$getOptBtn$4$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface();
                    }
                });
            }
            String[] split = str.split(",");
            ISX5WebviewActivity.this.optBtnArray = (String[][]) Array.newInstance(String.class, 100, 2);
            ISX5WebviewActivity.this.strList = new String[split.length / 2];
            int length = split.length;
            for (int i = 0; i < length; i += 2) {
                if (i % 2 == 0) {
                    int i2 = i / 2;
                    ISX5WebviewActivity.this.optBtnArray[i2][0] = split[i];
                    ISX5WebviewActivity.this.optBtnArray[i2][1] = split[i + 1];
                    ISX5WebviewActivity.this.strList[i2] = split[i];
                }
            }
            if (ISX5WebviewActivity.this.optBtn.getBackground().equals(ISX5WebviewActivity.this.getResources().getDrawable(17301566))) {
                ISX5WebviewActivity.this.setHeadData();
                ISX5WebviewActivity.this.mWebView.loadUrl(ISX5WebviewActivity.this.edit_url, ISX5WebviewActivity.this.webViewHead);
            } else if (ISX5WebviewActivity.this.strList.length != 0) {
                ISX5WebviewActivity.this.optBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ISX5WebviewActivity.WebAppInterface.this.m142lambda$getOptBtn$5$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getOptBtn$3$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m140lambda$getOptBtn$3$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface() {
            if (ISX5WebviewActivity.this.showBtn) {
                ISX5WebviewActivity.this.optBtn.setVisibility(0);
                ISX5WebviewActivity.this.optBtn.setBackgroundResource(R.drawable.android_btn_opt);
                ISX5WebviewActivity.this.optBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ISX5WebviewActivity.WebAppInterface.this.m139lambda$getOptBtn$2$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getOptBtn$2$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m139lambda$getOptBtn$2$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(View view) {
            showPopupWindow(10, 10, 2.5f, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getOptBtn$4$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m141lambda$getOptBtn$4$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface() {
            if (ISX5WebviewActivity.this.showBtn) {
                ISX5WebviewActivity.this.optBtn.setVisibility(0);
                ISX5WebviewActivity.this.optBtn.setBackgroundResource(R.drawable.android_btn_opt);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$getOptBtn$5$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m142lambda$getOptBtn$5$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(View view) {
            showPopupWindow(10, 10, 2.5f, false);
        }

        /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* JADX WARN: Type inference failed for: r8v1, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* JADX WARN: Type inference failed for: r8v3, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* JADX WARN: Type inference failed for: r8v4, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        void showPopupWindow(int i, int i2, float f, boolean z) {
            initdata();
            if (ISX5WebviewActivity.this.oList != null && ISX5WebviewActivity.this.oList.size() != 0) {
                if (!"news.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                    if (!"email.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                        if (!"classestimate.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                            if ("scorequery.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                                ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                                ?? r8 = ISX5WebviewActivity.this;
                                iSX5WebviewActivity.adapter = new SimpleAdapter(r8, ((ISX5WebviewActivity) r8).oList, R.layout.list_activity, new String[]{"drawable", "strList"}, new int[]{2131362281, 2131362015});
                            } else {
                                ISX5WebviewActivity iSX5WebviewActivity2 = ISX5WebviewActivity.this;
                                ?? r82 = ISX5WebviewActivity.this;
                                iSX5WebviewActivity2.adapter = new SimpleAdapter(r82, ((ISX5WebviewActivity) r82).oList, R.layout.list_activity, new String[]{"strList"}, new int[]{2131362015});
                            }
                        } else {
                            ISX5WebviewActivity iSX5WebviewActivity3 = ISX5WebviewActivity.this;
                            ?? r83 = ISX5WebviewActivity.this;
                            iSX5WebviewActivity3.adapter = new SimpleAdapter(r83, ((ISX5WebviewActivity) r83).oList, R.layout.list_activity, new String[]{"drawable", "strList"}, new int[]{2131362281, 2131362015});
                        }
                    } else {
                        ISX5WebviewActivity iSX5WebviewActivity4 = ISX5WebviewActivity.this;
                        ?? r84 = ISX5WebviewActivity.this;
                        iSX5WebviewActivity4.adapter = new SimpleAdapter(r84, ((ISX5WebviewActivity) r84).oList, R.layout.list_activity, new String[]{"drawable", "strList"}, new int[]{2131362281, 2131362015});
                    }
                } else {
                    ISX5WebviewActivity iSX5WebviewActivity5 = ISX5WebviewActivity.this;
                    ?? r85 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity5.adapter = new SimpleAdapter(r85, ((ISX5WebviewActivity) r85).oList, R.layout.list_activity, new String[]{"drawable", "strList"}, new int[]{2131362281, 2131362015});
                }
                ListView listView = new ListView(ISX5WebviewActivity.this);
                listView.setAdapter((ListAdapter) ISX5WebviewActivity.this.adapter);
                listView.setOnItemClickListener(ISX5WebviewActivity.this.clickListener);
                listView.setOverScrollMode(2);
                if (!z) {
                    if (ISX5WebviewActivity.this.navicolor != null && ISX5WebviewActivity.this.navicolor.contains("#")) {
                        listView.setBackgroundColor(Color.parseColor(ISX5WebviewActivity.this.navicolor));
                    } else {
                        listView.setBackgroundColor(ISX5WebviewActivity.this.getResources().getColor(R.color.zhuangtailan));
                    }
                    listView.setDivider(new ColorDrawable(-1));
                    listView.setDividerHeight(2);
                } else {
                    listView.setBackgroundResource(R.drawable.pop_bg);
                    listView.setDividerHeight(0);
                }
                ISX5WebviewActivity.this.popupWindow = new PopupWindow((Context) ISX5WebviewActivity.this);
                listView.measure(0, 0);
                ISX5WebviewActivity iSX5WebviewActivity6 = ISX5WebviewActivity.this;
                iSX5WebviewActivity6.windowManager = (WindowManager) iSX5WebviewActivity6.getSystemService("window");
                int width = ISX5WebviewActivity.this.windowManager.getDefaultDisplay().getWidth();
                int height = (int) (ISX5WebviewActivity.this.windowManager.getDefaultDisplay().getHeight() * 0.6d);
                if (getListHeight(listView) <= height) {
                    ISX5WebviewActivity.this.popupWindow.setHeight(-2);
                } else {
                    ISX5WebviewActivity.this.popupWindow.setHeight(height);
                }
                ISX5WebviewActivity.this.popupWindow.setWidth((int) (width / f));
                ISX5WebviewActivity.this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
                ISX5WebviewActivity.this.popupWindow.setOutsideTouchable(true);
                ISX5WebviewActivity.this.popupWindow.setFocusable(true);
                ISX5WebviewActivity.this.popupWindow.setContentView(listView);
                ISX5WebviewActivity.this.popupWindow.showAsDropDown(ISX5WebviewActivity.this.optBtn, i, i2);
                return;
            }
            ISX5WebviewActivity.this.showToastMsg(2131820784);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        /* JADX WARN: Type inference failed for: r5v2, types: [android.content.Context, com.example.is.activities.myis.ISX5WebviewActivity] */
        void showPopupWindowvn(int i, int i2, String str) {
            initdata();
            if (ISX5WebviewActivity.this.oList != null && ISX5WebviewActivity.this.oList.size() != 0) {
                ISX5WebviewActivity.this.setHeadData();
                ISX5WebviewActivity.this.mWebView.loadUrl(str, ISX5WebviewActivity.this.webViewHead);
                if ("news.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                    ISX5WebviewActivity iSX5WebviewActivity = ISX5WebviewActivity.this;
                    ?? r5 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity.adapter = new SimpleAdapter(r5, ((ISX5WebviewActivity) r5).oList, R.layout.list_activity, new String[]{"drawable", "strList"}, new int[]{2131362281, 2131362015});
                } else {
                    ISX5WebviewActivity iSX5WebviewActivity2 = ISX5WebviewActivity.this;
                    ?? r52 = ISX5WebviewActivity.this;
                    iSX5WebviewActivity2.adapter = new SimpleAdapter(r52, ((ISX5WebviewActivity) r52).oList, R.layout.list_activity, new String[]{"strList"}, new int[]{2131362015});
                }
                ListView listView = new ListView(ISX5WebviewActivity.this);
                listView.setAdapter((ListAdapter) ISX5WebviewActivity.this.adapter);
                listView.setOnItemClickListener(ISX5WebviewActivity.this.clickListener);
                listView.setOverScrollMode(2);
                if (ISX5WebviewActivity.this.navicolor != null && ISX5WebviewActivity.this.navicolor.contains("#")) {
                    listView.setBackgroundColor(Color.parseColor(ISX5WebviewActivity.this.navicolor));
                } else {
                    listView.setBackgroundColor(ISX5WebviewActivity.this.getResources().getColor(R.color.zhuangtailan));
                }
                listView.setDivider(new ColorDrawable(-1));
                listView.setDividerHeight(2);
                ISX5WebviewActivity.this.popupWindow = new PopupWindow((Context) ISX5WebviewActivity.this);
                listView.measure(0, 0);
                ISX5WebviewActivity iSX5WebviewActivity3 = ISX5WebviewActivity.this;
                iSX5WebviewActivity3.windowManager = (WindowManager) iSX5WebviewActivity3.getSystemService("window");
                int width = ISX5WebviewActivity.this.windowManager.getDefaultDisplay().getWidth();
                ISX5WebviewActivity.this.popupWindow.setHeight(-2);
                ISX5WebviewActivity.this.popupWindow.setWidth(width / 2);
                ISX5WebviewActivity.this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
                ISX5WebviewActivity.this.popupWindow.setOutsideTouchable(true);
                ISX5WebviewActivity.this.popupWindow.setFocusable(true);
                ISX5WebviewActivity.this.popupWindow.setContentView(listView);
                ISX5WebviewActivity.this.popupWindow.showAsDropDown(ISX5WebviewActivity.this.optBtn, i, i2);
                return;
            }
            ISX5WebviewActivity.this.showToastMsg(2131820784);
        }

        private int getListHeight(ListView listView) {
            ListAdapter adapter = listView.getAdapter();
            if (adapter == null) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, listView);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            return i;
        }

        public void initdata() {
            String[] strArr;
            ISX5WebviewActivity.this.oList = new ArrayList();
            int length = ISX5WebviewActivity.this.strList.length;
            int i = 0;
            if ("news.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                if (length != ISX5WebviewActivity.this.drawable.length) {
                    ISX5WebviewActivity.this.oList.clear();
                    return;
                }
                while (i < length) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("drawable", Integer.valueOf(ISX5WebviewActivity.this.drawable[i]));
                    hashMap.put("strList", ISX5WebviewActivity.this.strList[i]);
                    ISX5WebviewActivity.this.oList.add(hashMap);
                    i++;
                }
            } else if ("email.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                String[] strArr2 = ISX5WebviewActivity.this.strList;
                int length2 = strArr2.length;
                while (i < length2) {
                    String str = strArr2[i];
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("strList", str);
                    ISX5WebviewActivity.this.oList.add(hashMap2);
                    i++;
                }
            } else if ("classestimate.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                if (length != ISX5WebviewActivity.this.studentvalue.length) {
                    ISX5WebviewActivity.this.oList.clear();
                    return;
                }
                while (i < length) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("drawable", Integer.valueOf(ISX5WebviewActivity.this.studentvalue[i]));
                    hashMap3.put("strList", ISX5WebviewActivity.this.strList[i]);
                    ISX5WebviewActivity.this.oList.add(hashMap3);
                    i++;
                }
            } else if ("scorequery.view".equals(ISX5WebviewActivity.this.intentViewname)) {
                for (String str2 : ISX5WebviewActivity.this.strList) {
                    HashMap hashMap4 = new HashMap();
                    hashMap4.put("drawable", Integer.valueOf(ISX5WebviewActivity.this.scorequeryph[0]));
                    hashMap4.put("strList", str2);
                    ISX5WebviewActivity.this.oList.add(hashMap4);
                }
            } else {
                String[] strArr3 = ISX5WebviewActivity.this.strList;
                int length3 = strArr3.length;
                while (i < length3) {
                    String str3 = strArr3[i];
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("strList", str3);
                    ISX5WebviewActivity.this.oList.add(hashMap5);
                    i++;
                }
            }
        }

        @JavascriptInterface
        public void showAlert(String str) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(ISX5WebviewActivity.this, 2131886361);
            iSAlertDialog.setMessage(ISX5WebviewActivity.this.getString(R.string.not_dutyTeacher));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$WebAppInterface$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    ISX5WebviewActivity.WebAppInterface.this.m145lambda$showAlert$6$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(iSAlertDialog2, view);
                }
            });
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$showAlert$6$com-example-is-activities-myis-ISX5WebviewActivity$WebAppInterface  reason: not valid java name */
        public /* synthetic */ void m145lambda$showAlert$6$comexampleisactivitiesmyisISX5WebviewActivity$WebAppInterface(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            ISX5WebviewActivity.this.finish();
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
        if (map == null) {
            return;
        }
        String str = map.get("payFrom");
        str.hashCode();
        if (str.equals("pay_from_jifen")) {
            HashMap hashMap = new HashMap();
            hashMap.put("uid", map.get("payuserid"));
            hashMap.put("product_id", map.get("payid"));
            hashMap.put("payType", map.get("paytype"));
            hashMap.put("ua_id", map.get("addressId"));
            hashMap.put("order_payNum", map.get("tradeno"));
            ISHttpUtils.post(ISConstant.HTML5_ISSHOP_PREFIX + getString(R.string.method_jifen_online), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.15
                public void onCancelled() {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                    try {
                        if (new JSONObject(str2).getBoolean("flag")) {
                            ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.isshop_toast_pay_success);
                            ISX5WebviewActivity.this.mWebView.loadUrl("javascript:;paySuccess()");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                    }
                }

                public void onFail(String str2, String str3) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.isshop_toast_pay_fail);
                }

                public void onFail(int i, String str2) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.isshop_toast_pay_fail);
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
            ISHttpUtils.post(ISConstant.HTML5_ISLEARN_PREFIX + getString(R.string.islearn_zhifupay), null, hashMap2, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISX5WebviewActivity.14
                public void onCancelled() {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str3) {
                    try {
                        if (new JSONObject(str3).getBoolean("flag")) {
                            ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.islearn_toast_subscribe_success);
                            X5WebView x5WebView = ISX5WebviewActivity.this.mWebView;
                            x5WebView.loadUrl("javascript:;returnShow('" + str2 + "')");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                    }
                }

                public void onFail(String str3, String str4) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
                }

                public void onFail(int i, String str3) {
                    ToastUtil.showToast(ISX5WebviewActivity.this, (int) R.string.islearn_toast_subscribe_fail);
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
        ISHttpUtils.post(this.schoolIP + getString(R.string.myis_kaoqin_check_phone_id), null, hashMap, new AnonymousClass16(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.myis.ISX5WebviewActivity$16  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass16 extends CommonHttpCallback<String> {
        public void onCancelled() {
        }

        public void onFinish() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass16() {
        }

        public void onSuccess(String str) {
            final UpdatePhoneIdJsonBean updatePhoneIdJsonBean = (UpdatePhoneIdJsonBean) new Gson().fromJson(str, UpdatePhoneIdJsonBean.class);
            if (1 == updatePhoneIdJsonBean.getFlag() || 3 == updatePhoneIdJsonBean.getFlag()) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(ISX5WebviewActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(updatePhoneIdJsonBean.getMsg());
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$16$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISX5WebviewActivity.AnonymousClass16.this.m130lambda$onSuccess$0$comexampleisactivitiesmyisISX5WebviewActivity$16(updatePhoneIdJsonBean, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$16$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISX5WebviewActivity.AnonymousClass16.this.m131lambda$onSuccess$1$comexampleisactivitiesmyisISX5WebviewActivity$16(updatePhoneIdJsonBean, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setCloseViewVisible(false);
                iSAlertDialog.show();
            } else if (2 == updatePhoneIdJsonBean.getFlag()) {
                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ISX5WebviewActivity.this, 2131886361);
                iSAlertDialog2.setTitle(2131820695);
                iSAlertDialog2.setMessage(updatePhoneIdJsonBean.getMsg());
                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISX5WebviewActivity$16$$ExternalSyntheticLambda2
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
        /* renamed from: lambda$onSuccess$0$com-example-is-activities-myis-ISX5WebviewActivity$16  reason: not valid java name */
        public /* synthetic */ void m130lambda$onSuccess$0$comexampleisactivitiesmyisISX5WebviewActivity$16(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            if (1 == updatePhoneIdJsonBean.getFlag()) {
                ISX5WebviewActivity.this.showSendInfoAlert(2);
            } else if (3 == updatePhoneIdJsonBean.getFlag()) {
                ISX5WebviewActivity.this.showSendInfoAlert(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$1$com-example-is-activities-myis-ISX5WebviewActivity$16  reason: not valid java name */
        public /* synthetic */ void m131lambda$onSuccess$1$comexampleisactivitiesmyisISX5WebviewActivity$16(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            if (1 == updatePhoneIdJsonBean.getFlag()) {
                ISX5WebviewActivity.this.finish();
            }
        }

        public void onFail(String str, String str2) {
            ToastUtil.showToast(ISX5WebviewActivity.this, str);
        }

        public void onFail(int i, String str) {
            ToastUtil.showToast(ISX5WebviewActivity.this, i);
        }
    }

    public static Intent getIntentWithUrl(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public static void startActivityForResultWithUrl(Fragment fragment, String str, String str2, String str3) {
        Intent intent = new Intent(fragment.getContext(), ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        fragment.startActivityForResult(intent, 35624);
    }

    public static void startActivityForResultWithUrl(Activity activity2, String str, String str2, String str3) {
        Intent intent = new Intent(activity2, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        activity2.startActivityForResult(intent, 35624);
    }

    public static void startActivityWithUrl(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        context.startActivity(intent);
    }

    public static void startActivityWithUrl(Context context, String str, String str2, String str3, boolean z) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        intent.putExtra(INTENT_KEY_SHOWBTN, z);
        context.startActivity(intent);
    }

    public static void startActvityWithParurl(Context context, String str, String str2) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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

    public static Intent getIntentWithViewName(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
        }
        return intent;
    }

    public static void startActvityWithViewName(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ISX5WebviewActivity.class);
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
        if (str3 != null) {
            intent.putExtra(INTENT_KEY_ORIENTATION, str3);
        } else {
            intent.putExtra(INTENT_KEY_ORIENTATION, "");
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
            ISX5WebviewActivity.this.handler.sendMessage(message);
        }
    }
}