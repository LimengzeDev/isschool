package com.example.is.activities.monitor;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import cn.jiguang.internal.JConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.bean.jsonbean.WebViewTokenJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.ISWebChromeClient;
import com.example.is.utils.tool.ISWebViewClient;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.tool.WebviewInterfaceUtil;
import com.example.is.utils.ui.ISWebView;
import com.example.is.utils.ui.SlowlyProgressBarUtil;
import com.google.gson.Gson;
import com.monitor.entity.MonitorItemJsonBean;
import com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker;
import com.xckj.base.Utils.thirdparty.dateTimePicker.LineConfig;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.base.BaseActivitySimple;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MonitorStreamPlayBackLibActivity extends BaseActivitySimple {
    protected static final String KEY_MONITOR_ITEM = "monitorItem";
    private static String nowURL;
    private ImageButton backBtn;
    private String baseWebViewUrl;
    protected Button button;
    private LinearLayout layout;
    public ISWebView mWebView;
    private MonitorItemJsonBean.MonitorItem monitorItem;
    private String navicolor;
    ProgressBar progressBar;
    private String schoolID;
    private String schoolIP;
    protected IconFontTextView selectTimeBtn;
    SlowlyProgressBarUtil slowlyProgressBar;
    private TextView titleView;
    private String userID;
    private String userRight;
    private String userType;
    private WindowManager windowManager;
    protected final String URL_STREAM_PLAY_BACK = "/data/commons/enumsinfo/showStreamHistory.view";
    public Map<String, String> webViewHead = new HashMap();
    private boolean fullScreenPlayFlag = false;
    private View myView = null;
    private LinearLayout linweb = null;
    private WebChromeClient.CustomViewCallback myCallBack = null;
    private DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    private boolean isChangeStartTime = false;
    private boolean isChangeEndTime = false;

    private static /* synthetic */ boolean lambda$initViews$1(View view) {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.stream_play_back_activity);
        findViews();
        initData(bundle);
        initViews();
        setListener();
    }

    private void findViews() {
        this.titleView = (TextView) findViewById(2131362914);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.button = (Button) findViewById(2131362559);
        this.selectTimeBtn = findViewById(2131362582);
        this.linweb = (LinearLayout) findViewById(R.id.layouts);
        this.mWebView = (ISWebView) findViewById(R.id.is_webview);
        this.progressBar = (ProgressBar) findViewById(R.id.pb_progress1);
        this.slowlyProgressBar = new SlowlyProgressBarUtil(this.progressBar, getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        if (bundle != null) {
            this.monitorItem = bundle.getSerializable(KEY_MONITOR_ITEM);
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.monitorItem = intent.getSerializableExtra(KEY_MONITOR_ITEM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        StatusBarUtil.initSystemBar(this, this.layout);
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MonitorStreamPlayBackLibActivity.this.m76lambda$initViews$0$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity();
            }
        }, 500L);
        this.titleView.setText(2131821976);
        this.layout.setBackgroundResource(R.drawable.bg_title);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        this.button.setVisibility(8);
        this.selectTimeBtn.setVisibility(0);
        this.mWebView.setVerticalScrollBarEnabled(false);
        this.mWebView.setScrollBarStyle(0);
        this.mWebView.addJavascriptInterface(new WebviewInterfaceUtil((Activity) this, (WebView) this.mWebView, 0), "isphone");
        this.mWebView.setWebViewClient(new ISWebViewClient() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                if (!str2.startsWith("newtab:")) {
                    String unused = MonitorStreamPlayBackLibActivity.nowURL = str2;
                    if (MonitorStreamPlayBackLibActivity.this.slowlyProgressBar != null) {
                        MonitorStreamPlayBackLibActivity.this.slowlyProgressBar.destroy();
                        MonitorStreamPlayBackLibActivity.this.slowlyProgressBar = null;
                        MonitorStreamPlayBackLibActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(MonitorStreamPlayBackLibActivity.this.progressBar, MonitorStreamPlayBackLibActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                    }
                    return super.shouldOverrideUrlLoading(webView, str2);
                }
                String replace = str2.replace("newtab:", "");
                if (FileUtils.isBitmapFile(replace)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(replace);
                    BigPhotoViewActivity.startActivity(MonitorStreamPlayBackLibActivity.this, arrayList, 0);
                    return true;
                }
                ISFirstWebviewActivity.startActivityWithUrl(MonitorStreamPlayBackLibActivity.this, replace, "", "");
                return true;
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                String unused = MonitorStreamPlayBackLibActivity.nowURL = str2;
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // com.example.is.utils.tool.ISWebViewClient, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                if (!IsStringUtil.isEmpty(MonitorStreamPlayBackLibActivity.nowURL) && !str2.equals(MonitorStreamPlayBackLibActivity.nowURL)) {
                    super.onPageFinished(webView, str2);
                    return;
                }
                webView.loadUrl("javascript: var allLinks = document.getElementsByTagName('a'); if (allLinks) {var i;for (i=0; i<allLinks.length; i++) {var link = allLinks[i];var target = link.getAttribute('target'); if (target && target == '_blank') {link.href = 'newtab:'+link.href;link.setAttribute('target','_self');}}}");
                super.onPageFinished(webView, str2);
            }
        });
        this.mWebView.setWebChromeClient(new ISWebChromeClient() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.2
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.2.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str2) {
                        ISFirstWebviewActivity.startActivityWithUrl(MonitorStreamPlayBackLibActivity.this, str2, "", "");
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str2) {
                super.onReceivedTitle(webView, str2);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                MonitorStreamPlayBackLibActivity.this.fullScreenPlayFlag = true;
                MonitorStreamPlayBackLibActivity.this.setRequestedOrientation(0);
                if (MonitorStreamPlayBackLibActivity.this.myView == null) {
                    MonitorStreamPlayBackLibActivity.this.linweb.removeAllViews();
                    MonitorStreamPlayBackLibActivity.this.linweb.addView(view);
                    MonitorStreamPlayBackLibActivity.this.myView = view;
                    MonitorStreamPlayBackLibActivity.this.myCallBack = customViewCallback;
                    return;
                }
                customViewCallback.onCustomViewHidden();
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                super.onHideCustomView();
                MonitorStreamPlayBackLibActivity.this.fullScreenPlayFlag = false;
                MonitorStreamPlayBackLibActivity.this.setRequestedOrientation(1);
                if (MonitorStreamPlayBackLibActivity.this.myView == null) {
                    return;
                }
                MonitorStreamPlayBackLibActivity.this.linweb.removeView(MonitorStreamPlayBackLibActivity.this.myView);
                MonitorStreamPlayBackLibActivity.this.myView = null;
                MonitorStreamPlayBackLibActivity.this.linweb.addView(MonitorStreamPlayBackLibActivity.this.layout);
                MonitorStreamPlayBackLibActivity.this.linweb.addView(MonitorStreamPlayBackLibActivity.this.mWebView);
                MonitorStreamPlayBackLibActivity.this.myCallBack.onCustomViewHidden();
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i >= 100) {
                    MonitorStreamPlayBackLibActivity.this.progressBar.setVisibility(8);
                }
                if (MonitorStreamPlayBackLibActivity.this.slowlyProgressBar == null) {
                    MonitorStreamPlayBackLibActivity.this.slowlyProgressBar = new SlowlyProgressBarUtil(MonitorStreamPlayBackLibActivity.this.progressBar, MonitorStreamPlayBackLibActivity.this.getWindowManager().getDefaultDisplay().getWidth()).setViewHeight(2);
                }
                MonitorStreamPlayBackLibActivity.this.slowlyProgressBar.setProgress(i);
                super.onProgressChanged(webView, i);
            }
        });
        StringBuilder sb = new StringBuilder(this.schoolIP);
        sb.append("/data/commons/enumsinfo/showStreamHistory.view");
        MonitorItemJsonBean.MonitorItem monitorItem = this.monitorItem;
        if (monitorItem != null && !IsStringUtil.isEmpty((CharSequence) monitorItem.getStreamUrl().get(0))) {
            String[] split = ((String) this.monitorItem.getStreamUrl().get(0)).split("\\?");
            if (split.length >= 2) {
                sb.append("?");
                sb.append(split[split.length - 1]);
                this.baseWebViewUrl = sb.toString();
            } else {
                this.baseWebViewUrl = WebUrlParamUtil.generateUrlWithUrl(this, sb.toString());
            }
        }
        setHeadData();
        showPlaybackWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initViews$0$com-example-is-activities-monitor-MonitorStreamPlayBackLibActivity  reason: not valid java name */
    public /* synthetic */ void m76lambda$initViews$0$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity() {
        StatusBarUtil.initNaviBar(this, this.linweb);
    }

    private void setListener() {
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonitorStreamPlayBackLibActivity.this.m77lambda$setListener$2$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity(view);
            }
        });
        this.selectTimeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonitorStreamPlayBackLibActivity.this.m78lambda$setListener$3$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$2$com-example-is-activities-monitor-MonitorStreamPlayBackLibActivity  reason: not valid java name */
    public /* synthetic */ void m77lambda$setListener$2$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity(View view) {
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
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setListener$3$com-example-is-activities-monitor-MonitorStreamPlayBackLibActivity  reason: not valid java name */
    public /* synthetic */ void m78lambda$setListener$3$comexampleisactivitiesmonitorMonitorStreamPlayBackLibActivity(View view) {
        showPlaybackWindow();
    }

    public void webviewback() {
        if (this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            finish();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable(KEY_MONITOR_ITEM, this.monitorItem);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setHeadData() {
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

    /* JADX WARN: Multi-variable type inference failed */
    private void showPlaybackWindow() {
        if (this.monitorItem == null) {
            showToastMsg(2131821388);
            return;
        }
        this.isChangeEndTime = false;
        this.isChangeStartTime = false;
        AlertDialog.Builder builder = new AlertDialog.Builder(this, 2131886851);
        View inflate = LayoutInflater.from(this).inflate(2131558661, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(2131362773);
        final TextView textView2 = (TextView) inflate.findViewById(2131362085);
        Button button = (Button) inflate.findViewById(2131361914);
        ImageView imageView = (ImageView) inflate.findViewById(2131362005);
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        create.show();
        final String format = this.df.format(new Date());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorStreamPlayBackLibActivity.this.onYearMonthDayTimePicker(textView, textView2, true);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorStreamPlayBackLibActivity.this.onYearMonthDayTimePicker(textView, textView2, false);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String charSequence = textView.getText().toString();
                String charSequence2 = textView2.getText().toString();
                if (create.isShowing()) {
                    create.dismiss();
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    MonitorStreamPlayBackLibActivity.this.showToastMsg(2131821620);
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence2)) {
                    charSequence2 = format;
                }
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    Date parse = simpleDateFormat.parse(charSequence);
                    Date parse2 = simpleDateFormat.parse(charSequence2);
                    if (parse2.getTime() <= parse.getTime()) {
                        MonitorStreamPlayBackLibActivity.this.showToastMsg(2131821714);
                        return;
                    }
                    MonitorStreamPlayBackLibActivity.this.mWebView.loadUrl(MonitorStreamPlayBackLibActivity.this.baseWebViewUrl + "&beginTime=" + MonitorStreamPlayBackLibActivity.this.df.format(parse).replace(" ", "T") + "%2B08:00&endTime=" + MonitorStreamPlayBackLibActivity.this.df.format(parse2).replace(" ", "T") + "%2B08:00", MonitorStreamPlayBackLibActivity.this.webViewHead);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) inflate.findViewById(2131361909)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onYearMonthDayTimePicker(final TextView textView, final TextView textView2, final boolean z) {
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(1);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(5);
        if (calendar.get(9) == 0) {
            i = calendar.get(10);
        } else {
            i = calendar.get(10) + 12;
        }
        int i5 = i;
        int i6 = calendar.get(12);
        DateTimePicker dateTimePicker = new DateTimePicker(this, 3);
        dateTimePicker.setActionButtonTop(false);
        dateTimePicker.setDateRangeStart(i2 - 10, i3, i4);
        dateTimePicker.setDateRangeEnd(i2, i3, i4);
        if (z && textView != null) {
            IsStringUtil.isEmpty(textView.getText());
        }
        dateTimePicker.setSelectedItem(i2, i3, i4, i5, i6);
        dateTimePicker.setTimeRangeStart(0, 0);
        dateTimePicker.setTimeRangeEnd(i5, i6);
        dateTimePicker.setCanLinkage(true);
        dateTimePicker.setTitleText(2131821710);
        dateTimePicker.setWeightEnable(true);
        dateTimePicker.setWheelModeEnable(true);
        dateTimePicker.setCanLoop(false);
        LineConfig lineConfig = new LineConfig();
        lineConfig.setColor(-16776961);
        lineConfig.setAlpha(100);
        lineConfig.setVisible(true);
        dateTimePicker.setLineConfig(lineConfig);
        dateTimePicker.setLabel((String) null, (String) null, (String) null, (String) null, (String) null);
        dateTimePicker.setOnDateTimePickListener(new DateTimePicker.OnYearMonthDayTimePickListener() { // from class: com.example.is.activities.monitor.MonitorStreamPlayBackLibActivity.8
            public void onDateTimePicked(String str, String str2, String str3, String str4, String str5) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(Integer.parseInt(str), Integer.parseInt(str2) - 1, Integer.parseInt(str3), Integer.parseInt(str4), Integer.parseInt(str5));
                Calendar calendar3 = Calendar.getInstance();
                if (z) {
                    MonitorStreamPlayBackLibActivity.this.isChangeStartTime = true;
                    TextView textView3 = textView;
                    textView3.setText(calendar2.get(1) + "-" + (calendar2.get(2) + 1) + "-" + calendar2.get(5) + " " + calendar2.get(11) + ":" + calendar2.get(12));
                    if (MonitorStreamPlayBackLibActivity.this.isChangeEndTime) {
                        return;
                    }
                    calendar3.setTimeInMillis(calendar2.getTimeInMillis() + JConstants.DAY);
                    TextView textView4 = textView2;
                    textView4.setText(calendar3.get(1) + "-" + (calendar3.get(2) + 1) + "-" + calendar3.get(5) + " " + calendar3.get(11) + ":" + calendar3.get(12));
                    return;
                }
                MonitorStreamPlayBackLibActivity.this.isChangeEndTime = true;
                TextView textView5 = textView2;
                textView5.setText(calendar2.get(1) + "-" + (calendar2.get(2) + 1) + "-" + calendar2.get(5) + " " + calendar2.get(11) + ":" + calendar2.get(12));
                if (MonitorStreamPlayBackLibActivity.this.isChangeStartTime) {
                    return;
                }
                calendar3.setTimeInMillis(calendar2.getTimeInMillis() - JConstants.DAY);
                TextView textView6 = textView;
                textView6.setText(calendar3.get(1) + "-" + (calendar3.get(2) + 1) + "-" + calendar3.get(5) + " " + calendar3.get(11) + ":" + calendar3.get(12));
            }
        });
        dateTimePicker.show();
    }

    protected void onPause() {
        this.mWebView.onPause();
        this.mWebView.pauseTimers();
        super.onPause();
    }

    public void onResume() {
        this.mWebView.onResume();
        this.mWebView.resumeTimers();
        super.onResume();
    }

    protected void onStop() {
        this.mWebView.reload();
        super.onStop();
    }

    protected void onDestroy() {
        super.onDestroy();
        SlowlyProgressBarUtil slowlyProgressBarUtil = this.slowlyProgressBar;
        if (slowlyProgressBarUtil != null) {
            slowlyProgressBarUtil.destroy();
            this.slowlyProgressBar = null;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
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

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public static Intent getJumpIntent(Context context, MonitorItemJsonBean.MonitorItem monitorItem) {
        Intent intent = new Intent(context, MonitorStreamPlayBackLibActivity.class);
        intent.putExtra(KEY_MONITOR_ITEM, (Serializable) monitorItem);
        return intent;
    }
}