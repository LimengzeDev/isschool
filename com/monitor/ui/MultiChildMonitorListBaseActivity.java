package com.monitor.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.monitorlib.R;
import com.monitor.callback.IGetMonitorLeftGroupCallBack;
import com.monitor.callback.IGetMonitorRightItemCallBack;
import com.monitor.callback.IPermissionCheckCallBack;
import com.monitor.entity.DahuaMonitor;
import com.monitor.entity.HaikangMonitor;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.utils.MonitorOperationManager;
import com.monitor.utils.MuliLeftAdapter;
import com.monitor.utils.RightAdapter;
import com.monitor.utils.WebViewJavaScriptFunction;
import com.monitor.utils.X5WebView;
import com.monitor.utils.treeDirectory.MultiChildrenBean;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebChromeClient;
import com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker;
import com.xckj.base.Utils.thirdparty.dateTimePicker.LineConfig;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public abstract class MultiChildMonitorListBaseActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final long INTERVAL_GET_MONITOR_INFO = 600000;
    private static final int REQUEST_FULL = 7890;
    private static final int REQUEST_PLAY_BACK = 7650;
    private static final int REQUEST_STREAM_PLAY_BACK = 7651;
    private static final String TAG = "PreviewFragment";
    private MuliLeftAdapter adapter_left;
    private RightAdapter adapter_right;
    protected ImageButton backBtn;
    protected Button button;
    protected TextView changePathBtn;
    private boolean is_pause;
    private boolean is_talking;
    private LinearLayout listLayout;
    private ListView listView_left;
    private ListView listView_right;
    private AudioManager mAudioManager;
    protected DrawerLayout mDrawerLayout;
    private MonitorOperationManager monitorOperationManager;
    protected TextView monitorPathView;
    protected IconFontTextView playbackBtn;
    private int positions_right;
    protected RecyclerView sideMenu;
    protected IconFontTextView streamPlaybackBtn;
    private SurfaceHolder surfaceHolder;
    private SurfaceHolder surfaceHolder2;
    private SurfaceView surfaceView;
    private SurfaceView surfaceView2;
    protected TextView title;
    protected LinearLayout titleLayout;
    private boolean video_bl;
    protected IconFontTextView voiceTalkBtn;
    private String whichStr;
    private X5WebView x5Web;
    private long play_limit_time = -1;
    protected ArrayList<MultiChildrenBean> monitorGroupList = new ArrayList<>();
    protected ArrayList<MonitorItemJsonBean.MonitorItem> monitorItemList = new ArrayList<>();
    public boolean soundswith = false;
    Timer limtimer = new Timer();
    TimerTask limtask = null;
    Timer timer = new Timer();
    TimerTask task = null;
    protected IGetMonitorLeftGroupCallBack getGroupsCallBack = new IGetMonitorLeftGroupCallBack() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.14
        @Override // com.monitor.callback.IGetMonitorLeftGroupCallBack
        public void getDataFail(String str) {
            MultiChildMonitorListBaseActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.14.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiChildMonitorListBaseActivity.this.monitorGroupList = null;
                    MultiChildMonitorListBaseActivity.this.monitorItemList = null;
                    MultiChildMonitorListBaseActivity.this.listView_left.setAdapter((ListAdapter) null);
                    MultiChildMonitorListBaseActivity.this.listView_right.setAdapter((ListAdapter) null);
                    MultiChildMonitorListBaseActivity.this.hideLoading();
                    MultiChildMonitorListBaseActivity.this.showToastMsg(MultiChildMonitorListBaseActivity.this.getString(R.string.monitor_toast_not_mon));
                }
            });
        }

        @Override // com.monitor.callback.IGetMonitorLeftGroupCallBack
        public void getDataSucc(final ArrayList<MultiChildrenBean> arrayList, final String str) {
            MultiChildMonitorListBaseActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.14.2
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        MultiChildMonitorListBaseActivity.this.monitorGroupList = arrayList;
                        MultiChildMonitorListBaseActivity.this.setLeftListView(str);
                        return;
                    }
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.monitor_toast_not_mon);
                }
            });
        }
    };
    private IGetMonitorRightItemCallBack getItemsCallBack = new IGetMonitorRightItemCallBack() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.15
        @Override // com.monitor.callback.IGetMonitorRightItemCallBack
        public void getDataFail() {
            MultiChildMonitorListBaseActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.15.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiChildMonitorListBaseActivity.this.monitorItemList = null;
                    MultiChildMonitorListBaseActivity.this.listView_right.setAdapter((ListAdapter) null);
                    MultiChildMonitorListBaseActivity.this.hideLoading();
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.monitor_toast_not_zi);
                }
            });
        }

        @Override // com.monitor.callback.IGetMonitorRightItemCallBack
        public void getDataSucc(final ArrayList<MonitorItemJsonBean.MonitorItem> arrayList, final String str) {
            MultiChildMonitorListBaseActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.15.2
                @Override // java.lang.Runnable
                public void run() {
                    MultiChildMonitorListBaseActivity.this.setRightListView(arrayList, str);
                }
            });
        }
    };
    private IPermissionCheckCallBack canGotoFullCallback = new IPermissionCheckCallBack() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.30
        @Override // com.monitor.callback.IPermissionCheckCallBack
        public void onHaveNotPermission() {
            MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.monitor_have_not_permission);
        }

        @Override // com.monitor.callback.IPermissionCheckCallBack
        public void onHavePermission() {
            MultiChildMonitorListBaseActivity.this.gotoFullPreviewActivity();
        }
    };
    private IPermissionCheckCallBack canPlayStreamCallback = new IPermissionCheckCallBack() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.31
        @Override // com.monitor.callback.IPermissionCheckCallBack
        public void onHaveNotPermission() {
        }

        @Override // com.monitor.callback.IPermissionCheckCallBack
        public void onHavePermission() {
            if (MultiChildMonitorListBaseActivity.this.x5Web != null) {
                MultiChildMonitorListBaseActivity.this.surfaceView.setVisibility(8);
                MultiChildMonitorListBaseActivity.this.surfaceView2.setVisibility(8);
                MultiChildMonitorListBaseActivity.this.x5Web.setVisibility(0);
                MultiChildMonitorListBaseActivity.this.x5Web.loadUrl(MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right).getStreamUrl().get(0));
                MultiChildMonitorListBaseActivity multiChildMonitorListBaseActivity = MultiChildMonitorListBaseActivity.this;
                multiChildMonitorListBaseActivity.changeBtnText(MultiChildMonitorListBaseActivity.this.getString(R.string.monitor_line_jisu) + 1);
            }
        }
    };

    public abstract void OnTestPlayOver();

    public abstract void canGotoFullPreview(IPermissionCheckCallBack iPermissionCheckCallBack);

    public abstract Intent canGotoPlayBack(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract Intent canGotoStreamPlayBack(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract void canKeepPlay();

    public abstract long canPlayMonitor();

    public abstract void canPlayStream(IPermissionCheckCallBack iPermissionCheckCallBack);

    public abstract String getDefultVideoStatus(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract Intent getFullPreViewIntent(Activity activity);

    public abstract void getMonitorAllGroups(IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack);

    public abstract void getMonitorGroups(String str, String str2, IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack);

    public abstract void getMonitorItems(MultiChildrenBean multiChildrenBean, IGetMonitorRightItemCallBack iGetMonitorRightItemCallBack);

    protected abstract void initData();

    protected abstract void initView();

    public abstract boolean isShowPlayBackBtn(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract boolean isShowStreamPlayBackBtn(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract boolean isShowVoiceTalkBtn(MonitorItemJsonBean.MonitorItem monitorItem);

    public abstract void onClickPlay();

    public abstract boolean setSoundswith(MonitorItemJsonBean.MonitorItem monitorItem);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFormat(-3);
        setContentView(R.layout.activity_monitor_list);
        this.monitorOperationManager = MonitorOperationManager.getInstance();
        findView();
        initData();
        if (bundle != null) {
            this.whichStr = bundle.getString("m_iPort");
            this.positions_right = bundle.getInt("positions_right");
        }
        initView();
        getMonitorAllGroups(this.getGroupsCallBack);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        this.whichStr = bundle.getString("m_iPort");
        this.positions_right = bundle.getInt("positions_right");
        super.onRestoreInstanceState(bundle);
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("whichStr", this.whichStr);
        bundle.putInt("positions_right", this.positions_right);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == REQUEST_FULL && i2 == -1) {
            this.whichStr = intent.getStringExtra("which");
            int intExtra = intent.getIntExtra("positions", this.positions_right);
            this.positions_right = intExtra;
            RightAdapter rightAdapter = this.adapter_right;
            if (rightAdapter != null) {
                rightAdapter.changeSelected(intExtra);
            }
            ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = this.positions_right;
                if (size > i3) {
                    changeTitle(this.monitorItemList.get(i3).getMonitorName());
                }
            }
            this.monitorOperationManager.setIMonitor(null);
            StartPreview();
            this.is_pause = false;
        } else if (i == REQUEST_PLAY_BACK) {
            this.monitorOperationManager.setIMonitor(null);
            StartPreview();
            this.is_pause = false;
        }
        if (IMonitor.MONITOR_HIGH_DEFINITION.equals(this.whichStr)) {
            changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
        } else if (IMonitor.MONITOR_STANDARD_DEFINITION.equals(this.whichStr)) {
            changeBtnText(getString(R.string.monitor_ming_refresh_new));
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        this.x5Web.resumeTimers();
        if (this.is_pause && (this.surfaceView.getVisibility() == 0 || this.surfaceView2.getVisibility() == 0)) {
            ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
            if (arrayList != null && arrayList.size() > this.positions_right) {
                if (0 == canPlayMonitor()) {
                    showToastMsg(R.string.monitor_have_not_permission);
                } else {
                    this.monitorOperationManager.setIMonitor(null);
                    StartPreview();
                }
            }
            this.is_pause = false;
        }
        super.onResume();
    }

    public void onPause() {
        if (!this.video_bl) {
            stopPreview();
            this.monitorOperationManager.setIMonitor(null);
            this.is_pause = true;
        }
        X5WebView x5WebView = this.x5Web;
        if (x5WebView != null && x5WebView.getVisibility() == 0) {
            this.x5Web.reload();
            this.x5Web.pauseTimers();
        }
        Log.e(TAG, "onPause");
        super.onPause();
    }

    public void onStop() {
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void findView() {
        this.titleLayout = (LinearLayout) findViewById(R.id.title_layout);
        this.title = (TextView) findViewById(R.id.title_monitor);
        this.backBtn = (ImageButton) findViewById(R.id.titleBack);
        this.button = (Button) findViewById(R.id.optionBtn);
        this.playbackBtn = (IconFontTextView) findViewById(R.id.playbackBtn);
        this.streamPlaybackBtn = (IconFontTextView) findViewById(R.id.streamPlaybackBtn);
        this.voiceTalkBtn = (IconFontTextView) findViewById(R.id.voiceTalkBtn);
        this.surfaceView = (SurfaceView) findViewById(R.id.lib_Sur_Player);
        this.surfaceView2 = (SurfaceView) findViewById(R.id.lib_Sur_Player2);
        this.surfaceHolder = this.surfaceView.getHolder();
        this.surfaceHolder2 = this.surfaceView2.getHolder();
        this.changePathBtn = (TextView) findViewById(R.id.tv_change_text);
        this.monitorPathView = (TextView) findViewById(R.id.tv_path_text);
        this.changePathBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.mDrawerLayout.openDrawer(8388611);
            }
        });
        this.listLayout = (LinearLayout) findViewById(R.id.layout_list);
        this.listView_left = (ListView) findViewById(R.id.lv_jiankong_left);
        this.listView_right = (ListView) findViewById(R.id.lv_jiankong_right);
        this.sideMenu = findViewById(R.id.recycler_view);
        this.mDrawerLayout = findViewById(R.id.drawer_layout);
        this.x5Web = (X5WebView) findViewById(R.id.webview_pre);
        this.surfaceView.setOnClickListener(this);
        this.surfaceView2.setOnClickListener(this);
        int i = getResources().getDisplayMetrics().widthPixels;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.surfaceView.getLayoutParams();
        int i2 = (int) (i * 0.7d);
        layoutParams.height = i2;
        this.surfaceView.setLayoutParams(layoutParams);
        this.surfaceView2.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.x5Web.getLayoutParams();
        layoutParams2.height = i2;
        this.x5Web.setLayoutParams(layoutParams2);
        this.x5Web.getView().setOverScrollMode(0);
        this.x5Web.getSettings().setSavePassword(false);
        this.x5Web.getSettings().setAllowContentAccess(false);
        this.x5Web.getSettings().setGeolocationEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.x5Web.getSettings().setMixedContentMode(0);
        }
        initX5Web();
        this.x5Web.addJavascriptInterface(new WebViewJavaScriptFunction() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.2
            @Override // com.monitor.utils.WebViewJavaScriptFunction
            public void onJsFunctionCalled(String str) {
            }
        }, "isphone");
        this.x5Web.setWebChromeClient(new WebChromeClient() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.3
            IX5WebChromeClient.CustomViewCallback callback;
            View myNormalView;
            View myVideoView;

            @Override // com.tencent.smtt.sdk.WebChromeClient
            public void onShowCustomView(View view, IX5WebChromeClient.CustomViewCallback customViewCallback) {
                List allChildViews = MultiChildMonitorListBaseActivity.this.getAllChildViews(view);
                if (allChildViews.size() == 26) {
                    ((View) allChildViews.get(12)).setVisibility(4);
                    ((View) allChildViews.get(13)).setVisibility(4);
                    ((View) allChildViews.get(14)).setVisibility(4);
                    ((View) allChildViews.get(23)).setVisibility(4);
                } else if (allChildViews.size() == 29) {
                    ((View) allChildViews.get(15)).setVisibility(4);
                    ((View) allChildViews.get(16)).setVisibility(4);
                    ((View) allChildViews.get(17)).setVisibility(4);
                    ((View) allChildViews.get(26)).setVisibility(4);
                } else if (allChildViews.size() == 35 && (allChildViews.get(13) instanceof ImageView)) {
                    ((View) allChildViews.get(13)).setVisibility(4);
                }
                MultiChildMonitorListBaseActivity.this.setRequestedOrientation(0);
                X5WebView x5WebView = MultiChildMonitorListBaseActivity.this.x5Web;
                ViewGroup viewGroup = (ViewGroup) x5WebView.getParent();
                viewGroup.removeView(x5WebView);
                viewGroup.addView(view);
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                layoutParams3.height = -1;
                view.setLayoutParams(layoutParams3);
                MultiChildMonitorListBaseActivity.this.titleLayout.setVisibility(8);
                MultiChildMonitorListBaseActivity.this.listLayout.setVisibility(8);
                this.myVideoView = view;
                this.myNormalView = x5WebView;
                this.callback = customViewCallback;
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient
            public void onHideCustomView() {
                MultiChildMonitorListBaseActivity.this.titleLayout.setVisibility(0);
                MultiChildMonitorListBaseActivity.this.listLayout.setVisibility(0);
                MultiChildMonitorListBaseActivity.this.setRequestedOrientation(1);
                IX5WebChromeClient.CustomViewCallback customViewCallback = this.callback;
                if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                    this.callback = null;
                }
                View view = this.myVideoView;
                if (view != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    viewGroup.removeView(this.myVideoView);
                    viewGroup.addView(this.myNormalView, 0);
                }
            }
        });
        this.title.setText(R.string.monitor_title);
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.finish();
            }
        });
        this.button.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity multiChildMonitorListBaseActivity = MultiChildMonitorListBaseActivity.this;
                multiChildMonitorListBaseActivity.changeRefresh(multiChildMonitorListBaseActivity.button.getText().toString());
            }
        });
        this.playbackBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.showPlaybackWindow();
            }
        });
        this.streamPlaybackBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.showStreamPlaybackWindow();
            }
        });
        this.voiceTalkBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AndPermission.with((Activity) MultiChildMonitorListBaseActivity.this).permission(Permission.RECORD_AUDIO, Permission.WRITE_EXTERNAL_STORAGE).onGranted(new Action() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.8.2
                    @Override // com.yanzhenjie.permission.Action
                    public void onAction(List<String> list) {
                        if (MultiChildMonitorListBaseActivity.this.monitorItemList != null && MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right) != null && !IsStringUtil.isEmpty(MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right).getMonitorType()) && IMonitor.MONITOR_TYPE_HAIKANG.equals(MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right).getMonitorType())) {
                            if (MultiChildMonitorListBaseActivity.this.is_talking) {
                                MultiChildMonitorListBaseActivity.this.monitorOperationManager.stopVoiceTalk();
                                MultiChildMonitorListBaseActivity.this.voiceTalkBtn.setText(R.string.icon_font_monitor_voice_talk);
                                MultiChildMonitorListBaseActivity.this.voiceTalkBtn.setTextColor(UIUtils.getColor(MultiChildMonitorListBaseActivity.this, R.color.monitor_title_text));
                                MultiChildMonitorListBaseActivity.this.is_talking = false;
                                return;
                            } else if (MultiChildMonitorListBaseActivity.this.monitorOperationManager.startVoiceTalk()) {
                                MultiChildMonitorListBaseActivity.this.voiceTalkBtn.setText(R.string.icon_font_monitor_voice_talking);
                                MultiChildMonitorListBaseActivity.this.voiceTalkBtn.setTextColor(UIUtils.getColor(MultiChildMonitorListBaseActivity.this, R.color.orangered));
                                MultiChildMonitorListBaseActivity.this.is_talking = true;
                                return;
                            } else {
                                return;
                            }
                        }
                        MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.monitor_toast_have_not_monitor_type);
                    }
                }).onDenied(new Action() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.8.1
                    @Override // com.yanzhenjie.permission.Action
                    public void onAction(List<String> list) {
                        if (AndPermission.hasAlwaysDeniedPermission((Activity) MultiChildMonitorListBaseActivity.this, Permission.RECORD_AUDIO, Permission.WRITE_EXTERNAL_STORAGE)) {
                            final SettingService permissionSetting = AndPermission.permissionSetting((Activity) MultiChildMonitorListBaseActivity.this);
                            ISAlertDialog iSAlertDialog = new ISAlertDialog(MultiChildMonitorListBaseActivity.this, R.style.ISDialogTheme);
                            iSAlertDialog.setTitle(R.string.toast_tishi);
                            iSAlertDialog.setMessage(MultiChildMonitorListBaseActivity.this.getString(R.string.permission_no_talk_permission));
                            iSAlertDialog.setCancelable(false);
                            iSAlertDialog.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.8.1.1
                                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                    iSAlertDialog2.dismiss();
                                    permissionSetting.execute();
                                }
                            });
                            iSAlertDialog.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.8.1.2
                                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                    iSAlertDialog2.dismiss();
                                    permissionSetting.cancel();
                                }
                            });
                            iSAlertDialog.show();
                            return;
                        }
                        MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.permission_no_talk_permission);
                    }
                }).start();
            }
        });
        this.sideMenu.setLayoutManager(new LinearLayoutManager(this));
        this.sideMenu.addItemDecoration(new DividerItemDecoration(this, 1));
    }

    private void initX5Web() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("standardFullScreen", true);
        bundle.putBoolean("supportLiteWnd", false);
        bundle.putInt("DefaultVideoScreen", 1);
        if (this.x5Web.getX5WebViewExtension() != null) {
            this.x5Web.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setLeftListView(String str) {
        ArrayList<MultiChildrenBean> arrayList = this.monitorGroupList;
        if (arrayList != null && arrayList.size() != 0) {
            if (IsStringUtil.isEmpty(this.monitorGroupList.get(0).getName())) {
                showToastMsg(R.string.monitor_toast_not_mon);
                return;
            }
            MuliLeftAdapter muliLeftAdapter = new MuliLeftAdapter(this, this.monitorGroupList);
            this.adapter_left = muliLeftAdapter;
            this.listView_left.setAdapter((ListAdapter) muliLeftAdapter);
            this.listView_left.setDivider(new ColorDrawable(Color.rgb(221, 221, 221)));
            this.listView_left.setDividerHeight(1);
            this.listView_left.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.9
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    if (!FastDoubleClickUtil.fastDoubleClick()) {
                        if (MultiChildMonitorListBaseActivity.this.adapter_left != null) {
                            MultiChildMonitorListBaseActivity.this.adapter_left.changeSelected(i);
                        }
                        if (MultiChildMonitorListBaseActivity.this.monitorGroupList == null || MultiChildMonitorListBaseActivity.this.monitorGroupList.size() <= i) {
                            return;
                        }
                        MultiChildMonitorListBaseActivity multiChildMonitorListBaseActivity = MultiChildMonitorListBaseActivity.this;
                        multiChildMonitorListBaseActivity.getMonitorItems(multiChildMonitorListBaseActivity.monitorGroupList.get(i), MultiChildMonitorListBaseActivity.this.getItemsCallBack);
                        return;
                    }
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.click_is_fast);
                }
            });
            ArrayList<MultiChildrenBean> arrayList2 = this.monitorGroupList;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                return;
            }
            for (int i = 0; i < this.monitorGroupList.size(); i++) {
                if (str.equals(this.monitorGroupList.get(i).getId())) {
                    MuliLeftAdapter muliLeftAdapter2 = this.adapter_left;
                    if (muliLeftAdapter2 != null) {
                        muliLeftAdapter2.changeSelected(i);
                    }
                    getMonitorItems(this.monitorGroupList.get(i), this.getItemsCallBack);
                    return;
                }
            }
            return;
        }
        showToastMsg(R.string.monitor_toast_not_mon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showPreviewWay() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions_right;
            if (size <= i) {
                return;
            }
            final MonitorItemJsonBean.MonitorItem monitorItem = this.monitorItemList.get(i);
            final int size2 = (monitorItem.getStreamUrl() == null || monitorItem.getStreamUrl().size() <= 0) ? 0 : monitorItem.getStreamUrl().size();
            int i2 = size2 + 3;
            String[] strArr = new String[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 < size2) {
                    strArr[i3] = getString(R.string.monitor_toast_jisu) + (i3 + 1) + getString(R.string.monitor_toast_tui);
                } else if (i3 == size2) {
                    strArr[i3] = getString(R.string.monitor_toast_qingxi);
                } else if (i3 == size2 + 1) {
                    strArr[i3] = getString(R.string.monitor_toast_liuchang);
                } else if (i3 == size2 + 2) {
                    strArr[i3] = getString(R.string.monitor_alert_cancel);
                }
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(R.string.monitor_toast_qin);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.10
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i4) {
                    if (monitorItem.getStreamUrl() == null || monitorItem.getStreamUrl().size() <= 0) {
                        return;
                    }
                    int i5 = size2;
                    if (i4 < i5) {
                        MultiChildMonitorListBaseActivity.this.stopPreview();
                        MultiChildMonitorListBaseActivity multiChildMonitorListBaseActivity = MultiChildMonitorListBaseActivity.this;
                        multiChildMonitorListBaseActivity.canPlayStream(multiChildMonitorListBaseActivity.canPlayStreamCallback);
                        MultiChildMonitorListBaseActivity multiChildMonitorListBaseActivity2 = MultiChildMonitorListBaseActivity.this;
                        if (multiChildMonitorListBaseActivity2.isShowStreamPlayBackBtn(multiChildMonitorListBaseActivity2.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right))) {
                            MultiChildMonitorListBaseActivity.this.streamPlaybackBtn.setVisibility(0);
                        } else {
                            MultiChildMonitorListBaseActivity.this.streamPlaybackBtn.setVisibility(8);
                        }
                        MultiChildMonitorListBaseActivity.this.playbackBtn.setVisibility(8);
                        MultiChildMonitorListBaseActivity.this.voiceTalkBtn.setVisibility(8);
                    } else if (i4 == i5) {
                        if (MultiChildMonitorListBaseActivity.this.x5Web != null && MultiChildMonitorListBaseActivity.this.x5Web.getVisibility() == 0) {
                            MultiChildMonitorListBaseActivity.this.x5Web.loadUrl("about:blank");
                            MultiChildMonitorListBaseActivity.this.x5Web.setVisibility(8);
                        }
                        MultiChildMonitorListBaseActivity.this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                        MultiChildMonitorListBaseActivity.this.StartPreview();
                    } else if (i4 == i5 + 1) {
                        if (MultiChildMonitorListBaseActivity.this.x5Web != null && MultiChildMonitorListBaseActivity.this.x5Web.getVisibility() == 0) {
                            MultiChildMonitorListBaseActivity.this.x5Web.loadUrl("about:blank");
                            MultiChildMonitorListBaseActivity.this.x5Web.setVisibility(8);
                        }
                        MultiChildMonitorListBaseActivity.this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                        MultiChildMonitorListBaseActivity.this.StartPreview();
                    } else if (i4 != i5 + 2 || MultiChildMonitorListBaseActivity.this.adapter_right == null) {
                    } else {
                        MultiChildMonitorListBaseActivity.this.adapter_right.notifyDataSetChanged();
                    }
                }
            });
            builder.create().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void gotoFullPreviewActivity() {
        Intent fullPreViewIntent = getFullPreViewIntent(this);
        fullPreViewIntent.putExtra("positions", this.positions_right);
        fullPreViewIntent.putExtra("which", this.whichStr);
        fullPreViewIntent.putExtra("monitorList", this.monitorItemList);
        startActivityForResult(fullPreViewIntent, REQUEST_FULL);
    }

    private void previewBystream() {
        stopPreview();
        canPlayStream(this.canPlayStreamCallback);
        if (isShowStreamPlayBackBtn(this.monitorItemList.get(this.positions_right))) {
            this.streamPlaybackBtn.setVisibility(0);
        } else {
            this.streamPlaybackBtn.setVisibility(8);
        }
        this.playbackBtn.setVisibility(8);
        this.voiceTalkBtn.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void StartPreview() {
        String str;
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions_right;
            if (size < i || this.monitorItemList.get(i) == null) {
                return;
            }
            this.streamPlaybackBtn.setVisibility(8);
            if (isShowPlayBackBtn(this.monitorItemList.get(this.positions_right))) {
                this.playbackBtn.setVisibility(0);
            } else {
                this.playbackBtn.setVisibility(8);
            }
            if (isShowVoiceTalkBtn(this.monitorItemList.get(this.positions_right))) {
                this.voiceTalkBtn.setVisibility(0);
            } else {
                this.voiceTalkBtn.setVisibility(8);
            }
            this.x5Web.loadUrl("about:blank");
            this.x5Web.setVisibility(8);
            this.surfaceView.setVisibility(0);
            this.surfaceView2.setVisibility(8);
            ArrayList<MonitorItemJsonBean.MonitorItem> arrayList2 = this.monitorItemList;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                return;
            }
            String monitorType = this.monitorItemList.get(this.positions_right).getMonitorType();
            if (IsStringUtil.isEmpty(monitorType) || !this.monitorOperationManager.checkMonitorData(this.monitorItemList.get(this.positions_right))) {
                showToastMsg(getString(R.string.monitor_toast_monitor_config_error));
                return;
            }
            this.surfaceView.setVisibility(8);
            if (IMonitor.MONITOR_TYPE_HAIKANG.equals(monitorType)) {
                if (!(this.monitorOperationManager.getMonitor() instanceof HaikangMonitor)) {
                    this.monitorOperationManager.setIMonitor(new HaikangMonitor(this, this.surfaceView2));
                }
                this.surfaceView2.setVisibility(0);
            } else if (IMonitor.MONITOR_TYPE_DAHUA.equals(monitorType)) {
                if (!(this.monitorOperationManager.getMonitor() instanceof DahuaMonitor)) {
                    this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.surfaceView));
                }
                this.surfaceView.setVisibility(0);
            } else if (!IMonitor.MONITOR_TYPE_HUAMAI.equals(monitorType)) {
                this.surfaceView.setVisibility(0);
                showToastMsg(getString(R.string.monitor_toast_have_not_monitor_type));
                return;
            }
            ArrayList<MonitorItemJsonBean.MonitorItem> arrayList3 = this.monitorItemList;
            if (arrayList3 == null || arrayList3.size() <= this.positions_right) {
                showToastMsg(getString(R.string.monitor_toast_preview_url_isnull));
            } else if (!initeActivity()) {
                finish();
            } else {
                settingPlaySound();
                long j = this.play_limit_time;
                if (j > 0) {
                    addLimtimerTask(j);
                } else {
                    addTimerTask(INTERVAL_GET_MONITOR_INFO, INTERVAL_GET_MONITOR_INFO);
                }
                if (IsStringUtil.isEmpty(this.whichStr)) {
                    ArrayList<MonitorItemJsonBean.MonitorItem> arrayList4 = this.monitorItemList;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        int i2 = this.positions_right;
                        if (size2 > i2) {
                            str = this.monitorItemList.get(i2).getDefaultBitStream();
                            if (str != null) {
                                str.hashCode();
                                if (str.equals("0")) {
                                    this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                                    changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
                                } else if (str.equals("1")) {
                                    this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                                    changeBtnText(getString(R.string.monitor_ming_refresh_new));
                                } else {
                                    this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                                    changeBtnText(getString(R.string.monitor_ming_refresh_new));
                                }
                            }
                        }
                    }
                    str = "1";
                    if (str != null) {
                    }
                } else if (IMonitor.MONITOR_HIGH_DEFINITION.equals(this.whichStr)) {
                    changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
                } else if (IMonitor.MONITOR_STANDARD_DEFINITION.equals(this.whichStr)) {
                    changeBtnText(getString(R.string.monitor_ming_refresh_new));
                }
                this.monitorOperationManager.loginAndPlayDevice(this.monitorItemList.get(this.positions_right), this.whichStr, this.soundswith);
            }
        }
    }

    private boolean initeActivity() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            if (monitorOperationManager.getMonitor() instanceof HaikangMonitor) {
                this.surfaceHolder2.addCallback(this.monitorOperationManager.getSurfaceCallback(this.surfaceView2));
            } else {
                this.surfaceHolder.addCallback(this.monitorOperationManager.getSurfaceCallback(this.surfaceView));
            }
        }
        Log.e(TAG, "----------initeActivity------");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setRightListView(ArrayList<MonitorItemJsonBean.MonitorItem> arrayList, String str) {
        if (arrayList == null || arrayList.size() <= 0) {
            this.listView_right.setAdapter((ListAdapter) null);
            MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
            if (monitorOperationManager != null && monitorOperationManager.getPlayState()) {
                stopPreview();
            }
            showToastMsg(R.string.monitor_toast_not_zi);
            return;
        }
        this.monitorItemList = arrayList;
        RightAdapter rightAdapter = new RightAdapter(this, this.monitorItemList);
        this.adapter_right = rightAdapter;
        this.listView_right.setAdapter((ListAdapter) rightAdapter);
        this.listView_right.setDivider(new ColorDrawable(Color.rgb((int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_FAIL)));
        this.listView_right.setDividerHeight(1);
        this.listView_right.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.11
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (!FastDoubleClickUtil.fastDoubleClick()) {
                    MultiChildMonitorListBaseActivity.this.clickPlay(i);
                } else {
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.click_is_fast);
                }
            }
        });
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (int i = 0; i < this.monitorItemList.size(); i++) {
            if (str.equals(this.monitorItemList.get(i).getMonitorID())) {
                clickPlay(i);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickPlay(int i) {
        RightAdapter rightAdapter = this.adapter_right;
        if (rightAdapter != null) {
            rightAdapter.changeSelected(i);
        }
        this.positions_right = i;
        long canPlayMonitor = canPlayMonitor();
        if (0 == canPlayMonitor) {
            showToastMsg(R.string.monitor_have_not_permission);
            return;
        }
        if (canPlayMonitor > 0) {
            this.play_limit_time = canPlayMonitor;
        }
        if ("0".equals(getDefultVideoStatus(this.monitorItemList.get(i))) && this.monitorItemList.get(i).getStreamUrl() != null && this.monitorItemList.get(i).getStreamUrl().size() > 0) {
            previewBystream();
        } else {
            X5WebView x5WebView = this.x5Web;
            if (x5WebView != null && x5WebView.getVisibility() == 0) {
                this.x5Web.loadUrl("about:blank");
                this.x5Web.setVisibility(8);
            }
            ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
            String defaultBitStream = (arrayList == null || arrayList.size() <= i) ? "1" : this.monitorItemList.get(i).getDefaultBitStream();
            defaultBitStream.hashCode();
            if (defaultBitStream.equals("0")) {
                this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
            } else if (defaultBitStream.equals("1")) {
                this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                changeBtnText(getString(R.string.monitor_ming_refresh_new));
            } else {
                this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                changeBtnText(getString(R.string.monitor_ming_refresh_new));
            }
            StartPreview();
        }
        onClickPlay();
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList2 = this.monitorItemList;
        if (arrayList2 == null || arrayList2.size() <= i) {
            return;
        }
        changeTitle(this.monitorItemList.get(i).getMonitorName());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.lib_Sur_Player || id == R.id.lib_Sur_Player2) {
            X5WebView x5WebView = this.x5Web;
            if (x5WebView != null && x5WebView.getVisibility() == 0) {
                showToastMsg(R.string.click_lower_right_in_topSpeed);
                return;
            }
            MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
            if (monitorOperationManager != null && monitorOperationManager.getPlayState()) {
                canGotoFullPreview(this.canGotoFullCallback);
            } else {
                showToastMsg(R.string.choose_monitor_to_full);
            }
        }
    }

    public void changeRefresh(String str) {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions_right;
            if (size < i || this.monitorItemList.get(i) == null) {
                return;
            }
            if (FastDoubleClickUtil.fastDoubleClick()) {
                showToastMsg(R.string.click_is_fast);
                return;
            }
            X5WebView x5WebView = this.x5Web;
            if (x5WebView != null && x5WebView.getVisibility() == 0) {
                showPreviewWay();
                return;
            }
            MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
            if (monitorOperationManager == null || !monitorOperationManager.getPlayState()) {
                if (this.monitorItemList.get(this.positions_right).getStreamUrl() == null || this.monitorItemList.get(this.positions_right).getStreamUrl().size() <= 0) {
                    if (str.contains(getString(R.string.monitor_ming_refresh_qingxi))) {
                        changeBtnText(getString(R.string.monitor_ming_refresh_new));
                        this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                        return;
                    } else if (str.contains(getString(R.string.monitor_ming_refresh_new))) {
                        changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
                        this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                        return;
                    } else {
                        return;
                    }
                }
                showPreviewWay();
            } else if (this.monitorItemList.get(this.positions_right).getStreamUrl() == null || this.monitorItemList.get(this.positions_right).getStreamUrl().size() <= 0) {
                if (str.contains(getString(R.string.monitor_ming_refresh_new))) {
                    changeBtnText(getString(R.string.monitor_ming_refresh_qingxi));
                    this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                } else if (str.contains(getString(R.string.monitor_ming_refresh_qingxi))) {
                    changeBtnText(getString(R.string.monitor_ming_refresh_new));
                    this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                }
                this.monitorOperationManager.changeRefresh(this.whichStr);
            } else {
                showPreviewWay();
            }
        }
    }

    private void addLimtimerTask(long j) {
        if (this.limtimer != null) {
            TimerTask timerTask = this.limtask;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.12
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (MultiChildMonitorListBaseActivity.this.video_bl) {
                        return;
                    }
                    if (MultiChildMonitorListBaseActivity.this.monitorOperationManager != null) {
                        MultiChildMonitorListBaseActivity.this.monitorOperationManager.stopPlay();
                    }
                    MultiChildMonitorListBaseActivity.this.video_bl = true;
                    MultiChildMonitorListBaseActivity.this.OnTestPlayOver();
                }
            };
            this.limtask = timerTask2;
            this.limtimer.schedule(timerTask2, j);
        }
    }

    private void addTimerTask(long j, long j2) {
        if (this.timer != null) {
            TimerTask timerTask = this.task;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.13
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (MultiChildMonitorListBaseActivity.this.video_bl) {
                        return;
                    }
                    MultiChildMonitorListBaseActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.13.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MultiChildMonitorListBaseActivity.this.canKeepPlay();
                        }
                    });
                }
            };
            this.task = timerTask2;
            this.timer.schedule(timerTask2, j, j2);
        }
    }

    private void changeTitle(final String str) {
        runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.16
            @Override // java.lang.Runnable
            public void run() {
                MultiChildMonitorListBaseActivity.this.title.setText(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeBtnText(final String str) {
        runOnUiThread(new Runnable() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.17
            @Override // java.lang.Runnable
            public void run() {
                MultiChildMonitorListBaseActivity.this.button.setText(str);
            }
        });
    }

    private void sound() {
        this.mAudioManager = (AudioManager) getSystemService(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO);
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.hideLoading();
        }
        MonitorOperationManager.cleanInstance();
        this.video_bl = true;
        X5WebView x5WebView = this.x5Web;
        if (x5WebView != null) {
            x5WebView.destroy();
        }
        super.onDestroy();
    }

    private void settingPlaySound() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions_right;
            if (size < i || this.monitorItemList.get(i) == null) {
                return;
            }
            boolean soundswith = setSoundswith(this.monitorItemList.get(this.positions_right));
            this.soundswith = soundswith;
            if (soundswith) {
                sound();
            }
        }
    }

    protected void stopPreview() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.stopVoiceTalk();
            this.monitorOperationManager.stopPlay();
            this.monitorOperationManager.stopPlayBack();
            this.monitorOperationManager.Cleanup();
        }
    }

    public void finishActivity() {
        stopPreview();
        this.video_bl = true;
        finish();
    }

    public boolean onKeyDown(int i) {
        AudioManager audioManager;
        AudioManager audioManager2;
        if (i == 4) {
            finishActivity();
        } else if (i != 24) {
            if (i == 25 && this.soundswith && (audioManager2 = this.mAudioManager) != null) {
                audioManager2.adjustStreamVolume(3, -1, 1);
            }
        } else if (this.soundswith && (audioManager = this.mAudioManager) != null) {
            audioManager.adjustStreamVolume(3, 1, 1);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<View> getAllChildViews(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                arrayList.add(childAt);
                arrayList.addAll(getAllChildViews(childAt));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showVoiceTalkWindow() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList == null || arrayList.get(this.positions_right) == null || IsStringUtil.isEmpty(this.monitorItemList.get(this.positions_right).getMonitorType()) || !IMonitor.MONITOR_TYPE_HAIKANG.equals(this.monitorItemList.get(this.positions_right).getMonitorType())) {
            showToastMsg(R.string.monitor_toast_have_not_monitor_type);
            return;
        }
        View inflate = LayoutInflater.from(this).inflate(R.layout.voice_talk_alert, (ViewGroup) null);
        final ImageView imageView = (ImageView) inflate.findViewById(R.id.voice_talk_btn);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MultiChildMonitorListBaseActivity.this.is_talking) {
                    MultiChildMonitorListBaseActivity.this.monitorOperationManager.stopVoiceTalk();
                    imageView.setImageResource(R.drawable.voice_talking);
                    MultiChildMonitorListBaseActivity.this.is_talking = false;
                } else if (MultiChildMonitorListBaseActivity.this.monitorOperationManager.startVoiceTalk()) {
                    imageView.setImageResource(R.drawable.voice_talk);
                    MultiChildMonitorListBaseActivity.this.is_talking = true;
                }
            }
        });
        AlertDialog create = new AlertDialog.Builder(this).create();
        Window window = create.getWindow();
        if (window != null) {
            window.getAttributes().y = 200;
            window.setGravity(81);
        }
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.19
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (MultiChildMonitorListBaseActivity.this.is_talking) {
                    MultiChildMonitorListBaseActivity.this.monitorOperationManager.stopVoiceTalk();
                    MultiChildMonitorListBaseActivity.this.is_talking = false;
                }
            }
        });
        create.show();
        create.setContentView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPlaybackWindow() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList == null || arrayList.get(this.positions_right) == null || IsStringUtil.isEmpty(this.monitorItemList.get(this.positions_right).getMonitorType()) || (!IMonitor.MONITOR_TYPE_HAIKANG.equals(this.monitorItemList.get(this.positions_right).getMonitorType()) && !IMonitor.MONITOR_TYPE_DAHUA.equals(this.monitorItemList.get(this.positions_right).getMonitorType()))) {
            showToastMsg(R.string.monitor_toast_have_not_monitor_type);
            return;
        }
        Intent canGotoPlayBack = canGotoPlayBack(this.monitorItemList.get(this.positions_right));
        if (canGotoPlayBack != null) {
            startActivityForResult(canGotoPlayBack, REQUEST_PLAY_BACK);
            stopPreview();
            this.monitorOperationManager.setIMonitor(null);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.transparentAlertDialog);
        View inflate = LayoutInflater.from(this).inflate(R.layout.monitor_playback_window_layout, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(R.id.start_time);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.end_time);
        Button button = (Button) inflate.findViewById(R.id.btn_confirm);
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        create.show();
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        final String format = simpleDateFormat.format(new Date());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.20
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.onYearMonthDayTimePicker(textView);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.21
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.onYearMonthDayTimePicker(textView2);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String charSequence = textView.getText().toString();
                String charSequence2 = textView2.getText().toString();
                if (create.isShowing()) {
                    create.dismiss();
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.please_select_playback_start_time);
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence2)) {
                    charSequence2 = format;
                }
                try {
                    Date parse = simpleDateFormat.parse(charSequence);
                    Date parse2 = simpleDateFormat.parse(charSequence2);
                    if (parse2.getTime() <= parse.getTime()) {
                        MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.select_playback_error_time);
                        return;
                    }
                    MultiChildMonitorListBaseActivity.this.monitorOperationManager.playbackMonitor(MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right), MultiChildMonitorListBaseActivity.this.whichStr, parse.getTime(), parse2.getTime(), null);
                    MultiChildMonitorListBaseActivity.this.changeBtnText("");
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) inflate.findViewById(R.id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
        ((ImageView) inflate.findViewById(R.id.close_view)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.24
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showStreamPlaybackWindow() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList == null || arrayList.get(this.positions_right) == null) {
            showToastMsg(R.string.monitor_toast_have_not_monitor_type);
            return;
        }
        Intent canGotoStreamPlayBack = canGotoStreamPlayBack(this.monitorItemList.get(this.positions_right));
        if (canGotoStreamPlayBack != null) {
            startActivityForResult(canGotoStreamPlayBack, REQUEST_STREAM_PLAY_BACK);
            stopPreview();
            X5WebView x5WebView = this.x5Web;
            if (x5WebView != null && x5WebView.getVisibility() == 0) {
                this.x5Web.loadUrl("about:blank");
            }
            this.monitorOperationManager.setIMonitor(null);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.transparentAlertDialog);
        View inflate = LayoutInflater.from(this).inflate(R.layout.monitor_playback_window_layout, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(R.id.start_time);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.end_time);
        Button button = (Button) inflate.findViewById(R.id.btn_confirm);
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        create.show();
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        final String format = simpleDateFormat.format(new Date());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.25
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.onYearMonthDayTimePicker(textView);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.26
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiChildMonitorListBaseActivity.this.onYearMonthDayTimePicker(textView2);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.27
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String charSequence = textView.getText().toString();
                String charSequence2 = textView2.getText().toString();
                if (create.isShowing()) {
                    create.dismiss();
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.please_select_playback_start_time);
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence2)) {
                    charSequence2 = format;
                }
                try {
                    Date parse = simpleDateFormat.parse(charSequence);
                    Date parse2 = simpleDateFormat.parse(charSequence2);
                    if (parse2.getTime() <= parse.getTime()) {
                        MultiChildMonitorListBaseActivity.this.showToastMsg(R.string.select_playback_error_time);
                        return;
                    }
                    MultiChildMonitorListBaseActivity.this.monitorOperationManager.playbackMonitor(MultiChildMonitorListBaseActivity.this.monitorItemList.get(MultiChildMonitorListBaseActivity.this.positions_right), MultiChildMonitorListBaseActivity.this.whichStr, parse.getTime(), parse2.getTime(), null);
                    MultiChildMonitorListBaseActivity.this.changeBtnText("");
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) inflate.findViewById(R.id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.28
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
        ((ImageView) inflate.findViewById(R.id.close_view)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.29
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onYearMonthDayTimePicker(final TextView textView) {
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
        dateTimePicker.setSelectedItem(i2, i3, i4, i5, i6);
        dateTimePicker.setTimeRangeStart(0, 0);
        dateTimePicker.setTimeRangeEnd(i5, i6);
        dateTimePicker.setCanLinkage(true);
        dateTimePicker.setTitleText(R.string.select_date_time);
        dateTimePicker.setWeightEnable(true);
        dateTimePicker.setWheelModeEnable(true);
        dateTimePicker.setCanLoop(false);
        LineConfig lineConfig = new LineConfig();
        lineConfig.setColor(-16776961);
        lineConfig.setAlpha(100);
        lineConfig.setVisible(true);
        dateTimePicker.setLineConfig(lineConfig);
        dateTimePicker.setLabel(null, null, null, null, null);
        dateTimePicker.setOnDateTimePickListener(new DateTimePicker.OnYearMonthDayTimePickListener() { // from class: com.monitor.ui.MultiChildMonitorListBaseActivity.32
            @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.OnYearMonthDayTimePickListener
            public void onDateTimePicked(String str, String str2, String str3, String str4, String str5) {
                TextView textView2 = textView;
                textView2.setText(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str3 + " " + str4 + Constants.COLON_SEPARATOR + str5);
            }
        });
        dateTimePicker.show();
    }

    public String getNowMonitorType() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions_right;
            return (size < i || this.monitorItemList.get(i) == null) ? "" : this.monitorItemList.get(this.positions_right).getMonitorType();
        }
        return "";
    }
}