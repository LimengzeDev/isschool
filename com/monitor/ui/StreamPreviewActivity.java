package com.monitor.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.example.monitorlib.R;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.utils.WebViewJavaScriptFunction;
import com.monitor.utils.X5WebView;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseActivitySimple;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class StreamPreviewActivity extends BaseActivitySimple {
    private static final String INTENT_KEY_ISVIP = "isVip";
    private static final String INTENT_KEY_ITEMS = "items";
    private static final String INTENT_KEY_POSITION = "position";
    private static final String TAG = "StreamPreviewActivity";
    private int position;
    protected ProgressDialog progressDialog;
    private String userID;
    private String userRight;
    private String userType;
    private String whichStr;
    private X5WebView x5Web;
    public final long INTERVAL_GET_MONITOR_INFO = 600000;
    public final String functionMonitorParent = "getFMVideoDevice";
    private ArrayList<MonitorItemJsonBean.MonitorItem> monitorItemList = new ArrayList<>();
    private Boolean isVip = false;
    Timer timer = new Timer();
    TimerTask task = null;

    public boolean onKeyDown(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_stream_monitor);
        findView();
        if (bundle != null) {
            this.whichStr = bundle.getString("m_iPort");
            this.userRight = bundle.getString("userRight");
            this.userID = bundle.getString("userID");
            this.userType = bundle.getString("userType");
            this.isVip = Boolean.valueOf(bundle.getBoolean(INTENT_KEY_ISVIP));
            this.position = bundle.getInt(INTENT_KEY_POSITION);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.isVip = Boolean.valueOf(intent.getBooleanExtra(INTENT_KEY_ISVIP, false));
                this.userType = intent.getStringExtra("userType");
                this.userID = intent.getStringExtra("userID");
                this.userRight = intent.getStringExtra("userRight");
                this.position = intent.getIntExtra(INTENT_KEY_POSITION, 0);
                ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = (ArrayList) intent.getSerializableExtra(INTENT_KEY_ITEMS);
                this.monitorItemList = arrayList;
                if (arrayList == null || arrayList.size() <= 0) {
                    Toast.makeText((Context) this, R.string.monitor_toast_preview_url_isnull, 0).show();
                    finish();
                }
            } else {
                showToastMsg(R.string.get_limit_of_play_and_back);
                finish();
            }
        }
        previewBystream();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        isFinishing();
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        this.whichStr = bundle.getString("m_iPort");
        this.userRight = bundle.getString("userRight");
        this.userID = bundle.getString("userID");
        this.userType = bundle.getString("userType");
        this.isVip = Boolean.valueOf(bundle.getBoolean(INTENT_KEY_ISVIP));
        this.position = bundle.getInt(INTENT_KEY_POSITION);
        super.onRestoreInstanceState(bundle);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("whichStr", this.whichStr);
        bundle.putString("userRight", this.userRight);
        bundle.putString("userID", this.userID);
        bundle.putString("userType", this.userType);
        bundle.putBoolean(INTENT_KEY_ISVIP, this.isVip.booleanValue());
        bundle.putInt(INTENT_KEY_POSITION, this.position);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        X5WebView x5WebView = this.x5Web;
        if (x5WebView != null && x5WebView.getVisibility() == 0) {
            this.x5Web.onPause();
        }
        Log.e(TAG, "onPause");
        super.onPause();
    }

    public void onStop() {
        super.onStop();
    }

    private void findView() {
        X5WebView x5WebView = (X5WebView) findViewById(R.id.webview_pre);
        this.x5Web = x5WebView;
        x5WebView.getView().setOverScrollMode(2);
        this.x5Web.getSettings().setSavePassword(false);
        this.x5Web.getSettings().setAllowContentAccess(false);
        this.x5Web.getSettings().setGeolocationEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.x5Web.getSettings().setMixedContentMode(0);
        }
        initX5Web();
        this.x5Web.addJavascriptInterface(new WebViewJavaScriptFunction() { // from class: com.monitor.ui.StreamPreviewActivity.1
            @Override // com.monitor.utils.WebViewJavaScriptFunction
            public void onJsFunctionCalled(String str) {
            }
        }, "isphone");
    }

    private void initX5Web() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("standardFullScreen", false);
        bundle.putBoolean("supportLiteWnd", false);
        bundle.putInt("DefaultVideoScreen", 2);
        if (this.x5Web.getX5WebViewExtension() != null) {
            this.x5Web.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        }
    }

    private void previewBystream() {
        if (this.isVip.booleanValue()) {
            X5WebView x5WebView = this.x5Web;
            if (x5WebView != null) {
                x5WebView.setVisibility(0);
                this.x5Web.loadUrl(this.monitorItemList.get(this.position).getStreamUrl().get(0));
            }
            addTimerTask(600000L, 600000L);
        }
    }

    private void addTimerTask(long j, long j2) {
        if (this.timer != null) {
            TimerTask timerTask = this.task;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.monitor.ui.StreamPreviewActivity.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                }
            };
            this.task = timerTask2;
            this.timer.schedule(timerTask2, j, j2);
        }
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showVIPAlert(String str) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, R.style.ISDialogTheme);
        iSAlertDialog.setTitle(R.string.alert);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.show();
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void showLoading(final int i, final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.monitor.ui.StreamPreviewActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (StreamPreviewActivity.this.progressDialog == null) {
                    StreamPreviewActivity.this.progressDialog = new ProgressDialog(StreamPreviewActivity.this);
                }
                StreamPreviewActivity.this.progressDialog.setMessage(StreamPreviewActivity.this.getString(i));
                StreamPreviewActivity.this.progressDialog.setCancelable(z);
                StreamPreviewActivity.this.progressDialog.show();
            }
        });
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void hideLoading() {
        if (isFinishing() || this.progressDialog == null) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.monitor.ui.StreamPreviewActivity.4
            @Override // java.lang.Runnable
            public void run() {
                StreamPreviewActivity.this.progressDialog.dismiss();
            }
        });
    }

    public static void startStreamActivity(Context context, ArrayList<MonitorItemJsonBean.MonitorItem> arrayList, int i, boolean z) {
        Intent intent = new Intent(context, StreamPreviewActivity.class);
        intent.putExtra(INTENT_KEY_ITEMS, arrayList);
        intent.putExtra(INTENT_KEY_POSITION, i);
        intent.putExtra(INTENT_KEY_ISVIP, z);
        context.startActivity(intent);
    }
}