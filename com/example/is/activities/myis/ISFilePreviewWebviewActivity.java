package com.example.is.activities.myis;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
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
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.activities.tool.LatelyFileListActivity;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.BaseApplication;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBDownloadFile;
import com.xckj.base.db.DBHelper;
import com.xckj.base.db.DownloadFileDao;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.RequestConfig;
import java.io.File;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.WhereCondition;

public class ISFilePreviewWebviewActivity extends BaseActivitySimple {
    private static final String INTENT_KEY_URL = "url";
    private ImageButton backBtn;
    private String btnColor;
    private String chatName;
    private String chatType;
    private String fileName;
    private String filePath;
    private String fileUrl;
    private RelativeLayout layout;
    private LoginResultInfoBean loginInfo;
    private ISWebView newsWeb;
    private ArrayList<Map<String, Object>> oList;
    private ImageButton optBtn;
    private PopupWindow popupWindow;
    private ProgressBar progressBar;
    private String schoolID;
    private String schoolIP;
    private SlowlyProgressBarUtil slowlyProgressBar;
    private TextView titleView;
    private String url;
    private String userID;
    private String userType;
    private static final String OPT_LATELY = "最近打开";
    private static final String OPT_SHARE_CHAT = "文件转发";
    private static final String OPT_SHARE_OTHER = "文件分享";
    private static final String OPT_ADD_FAVORITE = "添加收藏";
    private static final String OPT_OTHER_APP = "外部查看";
    private static final String[] OPT_STRS = {OPT_LATELY, OPT_SHARE_CHAT, OPT_SHARE_OTHER, OPT_ADD_FAVORITE, OPT_OTHER_APP};
    private static final int[] OPT_ICON_RES_IDS = {2131821131, 2131821132, 2131821133, 2131821130, 2131821187};
    public Map<String, String> webViewHead = new HashMap();
    private boolean fullScreenPlayFlag = false;
    private View myView = null;
    private LinearLayout linweb = null;
    private WebChromeClient.CustomViewCallback myCallBack = null;
    private AdapterView.OnItemClickListener clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.5
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            String valueOf = String.valueOf(((Map) ISFilePreviewWebviewActivity.this.oList.get(i)).get("strList"));
            valueOf.hashCode();
            char c = 65535;
            switch (valueOf.hashCode()) {
                case 715917784:
                    if (valueOf.equals(ISFilePreviewWebviewActivity.OPT_OTHER_APP)) {
                        c = 0;
                        break;
                    }
                    break;
                case 794394612:
                    if (valueOf.equals(ISFilePreviewWebviewActivity.OPT_SHARE_OTHER)) {
                        c = 1;
                        break;
                    }
                    break;
                case 794883188:
                    if (valueOf.equals(ISFilePreviewWebviewActivity.OPT_SHARE_CHAT)) {
                        c = 2;
                        break;
                    }
                    break;
                case 821714846:
                    if (valueOf.equals(ISFilePreviewWebviewActivity.OPT_LATELY)) {
                        c = 3;
                        break;
                    }
                    break;
                case 859930142:
                    if (valueOf.equals(ISFilePreviewWebviewActivity.OPT_ADD_FAVORITE)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    ISFilePreviewWebviewActivity.this.downloadFile(new DownloadFileCallBack() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.5.4
                        @Override // com.example.is.activities.myis.ISFilePreviewWebviewActivity.DownloadFileCallBack
                        public void downloadSuccess(File file) {
                            ISFilePreviewWebviewActivity.this.openInOtherApp(new File(ISFilePreviewWebviewActivity.this.filePath), ISFilePreviewWebviewActivity.this.fileUrl);
                        }
                    });
                    break;
                case 1:
                    ISFilePreviewWebviewActivity.this.downloadFile(new DownloadFileCallBack() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.5.2
                        @Override // com.example.is.activities.myis.ISFilePreviewWebviewActivity.DownloadFileCallBack
                        public void downloadSuccess(File file) {
                            IWXAPI createWXAPI = WXAPIFactory.createWXAPI(ISFilePreviewWebviewActivity.this, "wx76b33beb9b123912", false);
                            WXFileObject wXFileObject = new WXFileObject();
                            wXFileObject.filePath = FileUtils.getWeiChartFileUri(ISFilePreviewWebviewActivity.this, file);
                            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXFileObject);
                            wXMediaMessage.title = ISFilePreviewWebviewActivity.this.fileName;
                            SendMessageToWX.Req req = new SendMessageToWX.Req();
                            req.transaction = System.currentTimeMillis() + "";
                            req.message = wXMediaMessage;
                            req.scene = 0;
                            createWXAPI.sendReq(req);
                        }
                    });
                    break;
                case 2:
                    ISFilePreviewWebviewActivity.this.downloadFile(new DownloadFileCallBack() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.5.1
                        @Override // com.example.is.activities.myis.ISFilePreviewWebviewActivity.DownloadFileCallBack
                        public void downloadSuccess(File file) {
                            if (!"1".equals(ISFilePreviewWebviewActivity.this.chatType) && !PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(ISFilePreviewWebviewActivity.this.chatType) && (!PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(ISFilePreviewWebviewActivity.this.chatType) || !"教师".equals(ISFilePreviewWebviewActivity.this.userType))) {
                                if ("2".equals(ISFilePreviewWebviewActivity.this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(ISFilePreviewWebviewActivity.this.chatType) && !"教师".equals(ISFilePreviewWebviewActivity.this.userType))) {
                                    ISFilePreviewWebviewActivity.this.showToastMsg(R.string.no_pay_for_chat);
                                    return;
                                } else {
                                    ISFilePreviewWebviewActivity.this.showToastMsg("未知的类型");
                                    return;
                                }
                            }
                            ChatShareUtil.NEED_SEND_TO_CHAT = true;
                            ChatShareUtil.MSG_TYPE_NEED_SEND = ChatShareUtil.MSG_TYPE.MSG_TYPE_FILE;
                            ChatShareUtil.MSG_DATA_NEED_SEND = ISFilePreviewWebviewActivity.this.filePath;
                            ISFilePreviewWebviewActivity.this.opChatActivity();
                        }
                    });
                    break;
                case 3:
                    ISFilePreviewWebviewActivity.this.startActivity(new Intent((Context) ISFilePreviewWebviewActivity.this, (Class<?>) LatelyFileListActivity.class));
                    break;
                case 4:
                    ISFilePreviewWebviewActivity.this.downloadFile(new DownloadFileCallBack() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.5.3
                        @Override // com.example.is.activities.myis.ISFilePreviewWebviewActivity.DownloadFileCallBack
                        public void downloadSuccess(File file) {
                            ISFilePreviewWebviewActivity.this.showFileNameConfirmAlert();
                        }
                    });
                    break;
            }
            ISFilePreviewWebviewActivity.this.popupWindow.dismiss();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface DownloadFileCallBack {
        void downloadSuccess(File file);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.webview);
        findViews();
        initData(bundle, getIntent());
        initView();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initData(null, intent);
        initView();
    }

    private void findViews() {
        this.linweb = (LinearLayout) findViewById(R.id.layouts);
        this.titleView = (TextView) findViewById(2131362902);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.optBtn = (ImageButton) findViewById(2131362559);
    }

    private void initData(Bundle bundle, Intent intent) {
        if (bundle != null) {
            this.url = bundle.getString("url");
            this.fileName = bundle.getString("fileName");
            this.fileUrl = bundle.getString("fileUrl");
            this.filePath = bundle.getString("filePath");
        } else if (intent != null) {
            this.url = intent.getStringExtra("url");
            this.fileName = intent.getStringExtra("fileName");
            this.fileUrl = intent.getStringExtra("fileUrl");
            this.filePath = intent.getStringExtra("filePath");
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        this.btnColor = loginInfo.getBtnColor();
        this.chatType = this.loginInfo.getChatType();
        this.userID = this.loginInfo.getUserID();
        this.userType = this.loginInfo.getUserType();
        this.schoolID = this.loginInfo.getSchoolID();
        this.schoolIP = this.loginInfo.getSchoolIp();
        insertOpenData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView() {
        StatusBarUtil.initSystemBar(this, this.layout);
        if (!IsStringUtil.isEmpty(this.fileName)) {
            this.titleView.setText(this.fileName);
        }
        this.optBtn.setVisibility(0);
        this.optBtn.setBackgroundResource(R.drawable.android_btn_opt);
        this.optBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISFilePreviewWebviewActivity.this.showOptWindow();
            }
        });
        this.newsWeb = (ISWebView) findViewById(R.id.is_webview);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.progressBar = progressBar;
        this.slowlyProgressBar = new SlowlyProgressBarUtil(progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ISFilePreviewWebviewActivity.this.fullScreenPlayFlag) {
                    ISFilePreviewWebviewActivity.this.fullScreenPlayFlag = false;
                    ISFilePreviewWebviewActivity.this.setRequestedOrientation(1);
                    if (ISFilePreviewWebviewActivity.this.myView == null) {
                        return;
                    }
                    ISFilePreviewWebviewActivity.this.linweb.removeView(ISFilePreviewWebviewActivity.this.myView);
                    ISFilePreviewWebviewActivity.this.myView = null;
                    ISFilePreviewWebviewActivity.this.linweb.addView(ISFilePreviewWebviewActivity.this.newsWeb);
                    ISFilePreviewWebviewActivity.this.myCallBack.onCustomViewHidden();
                    return;
                }
                ISFilePreviewWebviewActivity.this.webviewback();
            }
        });
        this.newsWeb.getSettings().setBuiltInZoomControls(true);
        this.newsWeb.getSettings().setSupportZoom(true);
        setHeadData();
        Log.e("guggle", "webviewUrl:" + this.url);
        this.newsWeb.loadUrl(BaseStringUtil.getUnNullString(this.url), this.webViewHead);
        this.newsWeb.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (ISFilePreviewWebviewActivity.this.slowlyProgressBar != null) {
                    ISFilePreviewWebviewActivity.this.slowlyProgressBar.destroy();
                    ISFilePreviewWebviewActivity.this.slowlyProgressBar = null;
                    ISFilePreviewWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISFilePreviewWebviewActivity.this.progressBar, ISFilePreviewWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }
        });
        this.newsWeb.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    ISFilePreviewWebviewActivity.this.progressBar.setVisibility(8);
                    super.onProgressChanged(webView, i);
                    return;
                }
                if (ISFilePreviewWebviewActivity.this.slowlyProgressBar == null) {
                    ISFilePreviewWebviewActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(ISFilePreviewWebviewActivity.this.progressBar, ISFilePreviewWebviewActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                ISFilePreviewWebviewActivity.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.4.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str) {
                        ISFirstWebviewActivity.startActivityWithUrl(ISFilePreviewWebviewActivity.this, str, "", "");
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void insertOpenData() {
        String valueOf = String.valueOf(SPUtils.get(this, "fileLately", ""));
        if (valueOf != null) {
            if (valueOf.contains("\n" + this.fileUrl + "\t")) {
                return;
            }
        }
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        SPUtils.put(this, "fileLately", valueOf + "\n" + this.fileUrl + "\t" + format + "\t" + this.fileName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setHeadData() {
        try {
            this.webViewHead.clear();
            String valueOf = String.valueOf(System.currentTimeMillis());
            String json = new Gson().toJson(new WebViewTokenJsonBean(this.loginInfo.getSchoolID(), this.loginInfo.getUserID(), "isapp", AppInfoUtil.getVersionName(this)));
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

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("fileName", this.fileName);
        bundle.putString("fileUrl", this.fileUrl);
        bundle.putString("filePath", this.filePath);
        bundle.putString("url", this.url);
        super.onSaveInstanceState(bundle);
    }

    public void webviewback() {
        if (this.newsWeb.canGoBack()) {
            this.newsWeb.goBack();
        } else {
            finish();
        }
    }

    protected void onResume() {
        this.newsWeb.onResume();
        this.newsWeb.resumeTimers();
        super.onResume();
    }

    protected void onPause() {
        if (this.fullScreenPlayFlag) {
            this.fullScreenPlayFlag = false;
            setRequestedOrientation(1);
            View view = this.myView;
            if (view == null) {
                return;
            }
            this.linweb.removeView(view);
            this.myView = null;
            this.linweb.addView(this.newsWeb);
            this.myCallBack.onCustomViewHidden();
        }
        this.newsWeb.onPause();
        this.newsWeb.pauseTimers();
        super.onPause();
    }

    protected void onDestroy() {
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
        super.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.newsWeb.canGoBack()) {
            webviewback();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showOptWindow() {
        this.oList = new ArrayList<>();
        int i = 0;
        while (true) {
            String[] strArr = OPT_STRS;
            if (i >= strArr.length) {
                break;
            }
            String str = strArr[i];
            int[] iArr = OPT_ICON_RES_IDS;
            String string = iArr.length > i ? getString(iArr[i]) : "";
            HashMap hashMap = new HashMap();
            hashMap.put("strList", str);
            hashMap.put("strIcon", string);
            this.oList.add(hashMap);
            i++;
        }
        SimpleAdapter simpleAdapter = new SimpleAdapter(this, this.oList, R.layout.layout_file_preview_opt_item, new String[]{"strList", "strIcon"}, new int[]{2131362828, R.id.icon_view});
        ListView listView = new ListView(this);
        listView.setAdapter((ListAdapter) simpleAdapter);
        listView.setOnItemClickListener(this.clickListener);
        listView.setOverScrollMode(2);
        String str2 = this.btnColor;
        if (str2 != null && str2.contains("#")) {
            listView.setBackgroundColor(Color.parseColor(this.btnColor));
        } else {
            listView.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        listView.setDivider(new ColorDrawable(-1));
        listView.setDividerHeight(2);
        this.popupWindow = new PopupWindow((Context) this);
        listView.measure(0, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = (int) (windowManager.getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.popupWindow.setWidth((int) (width / 3.0f));
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.showAsDropDown(this.optBtn, 0, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showFileNameConfirmAlert() {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131822020);
        iSAlertDialog.setMessage(getString(R.string.need_set_favorite_name));
        iSAlertDialog.setEditVisibility(true);
        iSAlertDialog.getEditView().setText(this.fileName);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.6
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                String obj = iSAlertDialog2.getEditView().getText().toString();
                if (IsStringUtil.isEmpty(obj)) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(R.string.need_set_favorite_name);
                    return;
                }
                iSAlertDialog2.dismiss();
                ISFilePreviewWebviewActivity.this.uploadFileToFavorites(obj, new File(ISFilePreviewWebviewActivity.this.filePath));
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.7
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void opChatActivity() {
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog(this);
        }
        this.progressDialog.setMessage(getString(R.string.chat_init_loading));
        this.progressDialog.setCancelable(false);
        this.progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.chatName);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(this, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.8
            public void onProgress() {
            }

            public void onSuccess() {
                if (ISFilePreviewWebviewActivity.this.progressDialog != null) {
                    ISFilePreviewWebviewActivity.this.progressDialog.dismiss();
                }
                ChatActivity.startChatActivity(ISFilePreviewWebviewActivity.this);
                ISFilePreviewWebviewActivity.this.finish();
            }

            public void onFail() {
                if (ISFilePreviewWebviewActivity.this.progressDialog != null) {
                    ISFilePreviewWebviewActivity.this.progressDialog.dismiss();
                }
                ISFilePreviewWebviewActivity.this.showToastMsg(2131821470);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFileToFavorites(String str, File file) {
        if (file == null) {
            showToastMsg(R.string.file_not_exist_or_is_null);
        } else if (IsStringUtil.isEmpty(str)) {
            showToastMsg(R.string.need_set_favorite_name);
        } else {
            showLoading(2131821266, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new KeyValue("file", file));
            arrayList.add(new KeyValue("sl_id", this.schoolID));
            arrayList.add(new KeyValue("userid", this.userID));
            arrayList.add(new KeyValue("fileName", str));
            arrayList.add(new KeyValue("fileExt", this.fileName));
            ISHttpUtils.upload(this.schoolIP + getString(R.string.method_file_add_favorite), null, arrayList, new CommonHttpCallback<String>() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.9
                public void onCancelled() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                    IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str2, IntFlagJsonBean.class);
                    if (intFlagJsonBean == null || IsStringUtil.isEmpty(intFlagJsonBean.getMsg())) {
                        return;
                    }
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(ISFilePreviewWebviewActivity.this, 2131886361);
                    iSAlertDialog.setTitle(2131822020);
                    iSAlertDialog.setMessage(intFlagJsonBean.getMsg());
                    iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                    iSAlertDialog.setCloseViewVisible(true);
                    iSAlertDialog.show();
                }

                public void onFail(String str2, String str3) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(str2);
                }

                public void onFail(int i, String str2) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(i);
                }

                public void onFinish() {
                    ISFilePreviewWebviewActivity.this.hideLoading();
                }
            }, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void openInOtherApp(File file, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(FileUtils.getFileUri(this, file));
            intent.setFlags(1);
            intent.addFlags(268435456);
            if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                startActivity(intent);
            } else {
                ToastUtil.showToast(this, 2131820715);
            }
        } catch (ActivityNotFoundException unused) {
            AppInfoUtil.getBrowserApp(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void downloadFile(final DownloadFileCallBack downloadFileCallBack) {
        String str = getExternalFilesDir(null).getAbsolutePath() + ISConstant.FILE_SAVE_DIR_USER + "/file/" + new SimpleDateFormat("yyyy_MM").format(new Date()) + "/";
        String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(this.fileUrl));
        List list = BaseApplication.getDaoSession(this).queryBuilder(DBDownloadFile.class).where(DownloadFileDao.Properties.url.eq(this.fileUrl), new WhereCondition[0]).orderDesc(new Property[]{DownloadFileDao.Properties.id}).list();
        if (list != null && list.size() > 0 && !IsStringUtil.isEmpty(((DBDownloadFile) list.get(0)).getPath()) && new File(((DBDownloadFile) list.get(0)).getPath()).exists()) {
            File file = new File(((DBDownloadFile) list.get(0)).getPath());
            this.filePath = file.getAbsolutePath();
            downloadFileCallBack.downloadSuccess(file);
            return;
        }
        final String str2 = str + this.fileName;
        List list2 = BaseApplication.getDaoSession(this).queryBuilder(DBDownloadFile.class).where(DownloadFileDao.Properties.filename.eq(str2), new WhereCondition[0]).orderDesc(new Property[]{DownloadFileDao.Properties.id}).list();
        String str3 = str + this.fileName;
        if (list2 != null && list2.size() > 0) {
            String[] split = this.fileName.split("\\.");
            String str4 = split[split.length - 1];
            StringBuilder sb = new StringBuilder(this.fileName);
            sb.insert((this.fileName.length() - str4.length()) - 1, "(" + list2.size() + ")");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append((Object) sb);
            str3 = sb2.toString();
        }
        File file2 = new File(str3);
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setProgressStyle(1);
        progressDialog.setMessage(getString(R.string.downloading));
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();
        File file3 = new File(str);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        HashMap hashMap = new HashMap();
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setCacheTime(3600000);
        final Cancelable download = ISHttpUtils.download(formatEncode, hashMap, null, new CommonHttpCallback<File>() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.10
            public void onSuccess(File file4) {
                if (file4 == null || !file4.exists() || file4.length() <= 0) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(R.string.file_not_exist_or_is_null);
                    return;
                }
                ISFilePreviewWebviewActivity iSFilePreviewWebviewActivity = ISFilePreviewWebviewActivity.this;
                iSFilePreviewWebviewActivity.showToastMsg(iSFilePreviewWebviewActivity.getString(R.string.show_file_save_path, new Object[]{file4.getPath()}));
                DBHelper.getInstance(ISFilePreviewWebviewActivity.this).addDownloadFile(new DBDownloadFile(ISFilePreviewWebviewActivity.this.fileUrl, file4.getPath(), str2));
                ISFilePreviewWebviewActivity.this.filePath = file4.getAbsolutePath();
                downloadFileCallBack.downloadSuccess(file4);
            }

            public void onFail(int i, String str5) {
                if ("404".equals(str5)) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(R.string.file_not_exist);
                } else {
                    ISFilePreviewWebviewActivity.this.showToastMsg(i);
                }
            }

            public void onFail(String str5, String str6) {
                if ("404".equals(str6)) {
                    ISFilePreviewWebviewActivity.this.showToastMsg(R.string.file_not_exist);
                } else {
                    ISFilePreviewWebviewActivity.this.showToastMsg(str5);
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
                ISFilePreviewWebviewActivity.this.showToastMsg(R.string.download_file_failed);
                progressDialog.dismiss();
            }
        }, file2.getAbsolutePath(), false, requestConfig);
        progressDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.myis.ISFilePreviewWebviewActivity.11
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                download.cancel();
            }
        });
    }
}