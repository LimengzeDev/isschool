package com.monitor.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.monitorlib.R;
import com.monitor.entity.DahuaMonitor;
import com.monitor.entity.HaikangMonitor;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.entity.PlayBackItemBean;
import com.monitor.ui.customView.ZFTimeLine;
import com.monitor.utils.MonitorOperationManager;
import com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker;
import com.xckj.base.Utils.thirdparty.dateTimePicker.LineConfig;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

public abstract class MonitorPlayBackActivity extends BaseActivitySimple {
    protected static final String KEY_MONITOR_ITEM = "item";
    protected ImageButton backBtn;
    protected Button button;
    private AudioManager mAudioManager;
    private MonitorItemJsonBean.MonitorItem monitorItem;
    private MonitorOperationManager monitorOperationManager;
    private double nowMultiple;
    private TextView nowSelectTime;
    private ArrayList<PlayBackItemBean> playBackFileList;
    protected IconFontTextView playBtn;
    protected IconFontTextView selectTimeBtn;
    protected IconFontTextView slowBtn;
    protected IconFontTextView speedBtn;
    protected TextView speedMultipleView;
    private SurfaceHolder surfaceHolder;
    private SurfaceHolder surfaceHolder2;
    private LinearLayout surfaceLayout;
    private SurfaceView surfaceView;
    private SurfaceView surfaceView2;
    private ZFTimeLine timeSelectLine;
    protected TextView title;
    protected LinearLayout titleLayout;
    protected final long TIMER_INTERVAL = 60000;
    protected final String WHICH_STR = IMonitor.MONITOR_HIGH_DEFINITION;
    protected final int PLAY_STATE_NO_PLAY = -1;
    protected final int PLAY_STATE_PREVIEW = 0;
    protected final int PLAY_STATE_PLAY_BACK = 1;
    protected final int PLAY_STATE_PLAY_BACK_PAUSE = 2;
    private final double MULTIPLE_SPEED_1 = 1.0d;
    private final double MULTIPLE_SPEED_2 = 2.0d;
    private final double MULTIPLE_SPEED_4 = 4.0d;
    private final double MULTIPLE_SPEED_8 = 8.0d;
    private final double MULTIPLE_SPEED_16 = 16.0d;
    private final double MULTIPLE_SLOW_2 = 0.5d;
    private final double MULTIPLE_SLOW_4 = 0.25d;
    private final double MULTIPLE_SLOW_8 = 0.125d;
    private final double MULTIPLE_SLOW_16 = 0.0625d;
    private long firstItemStartTime = -1;
    private long lastItemEndTime = System.currentTimeMillis();
    private int playState = -1;
    private long lastSetTimerDate = -1;
    private boolean needReSetSurface = true;
    private DateFormat df = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss", Locale.CHINA);
    private boolean isChangeStartTime = false;
    private boolean isChangeEndTime = false;
    private Handler TimerHandler = new Handler();
    Runnable myTimerRun = new Runnable() { // from class: com.monitor.ui.MonitorPlayBackActivity.15
        @Override // java.lang.Runnable
        public void run() {
            MonitorPlayBackActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MonitorPlayBackActivity.15.1
                @Override // java.lang.Runnable
                public void run() {
                }
            });
            MonitorPlayBackActivity monitorPlayBackActivity = MonitorPlayBackActivity.this;
            monitorPlayBackActivity.setTimeListener(monitorPlayBackActivity.nowMultiple, -1L);
        }
    };

    protected abstract void initOtherData();

    protected abstract void initOtherView();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFormat(-3);
        setContentView(R.layout.activity_monitor_play_back);
        findView();
        if (!initData(bundle)) {
            showToastMsg(R.string.get_monitor_data_failed_and_try_again);
            finish();
            return;
        }
        initOtherData();
        initViews();
        initOtherView();
        if (initeActivity()) {
            return;
        }
        finish();
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putSerializable(KEY_MONITOR_ITEM, this.monitorItem);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        MonitorOperationManager monitorOperationManager;
        int i = this.playState;
        if (i == 0) {
            stopPreview();
            this.playState = -1;
        } else if (i == 1 && (monitorOperationManager = this.monitorOperationManager) != null) {
            monitorOperationManager.playbackControl(IMonitor.CONTROL_COMMAND_PLAYBACK_PAUSE);
            this.playState = 2;
            this.playBtn.setText(R.string.icon_font_btn_play);
            cleanTimeListener();
        }
        super.onPause();
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.hideLoading();
            stopPreview();
        }
        this.TimerHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    private void findView() {
        this.titleLayout = (LinearLayout) findViewById(R.id.title_layout);
        this.title = (TextView) findViewById(R.id.title_monitor);
        this.backBtn = (ImageButton) findViewById(R.id.titleBack);
        this.button = (Button) findViewById(R.id.optionBtn);
        this.selectTimeBtn = (IconFontTextView) findViewById(R.id.playbackBtn);
        this.surfaceLayout = (LinearLayout) findViewById(R.id.playback_Sur_layout);
        this.surfaceView = (SurfaceView) findViewById(R.id.playback_Sur_Player);
        this.surfaceView2 = (SurfaceView) findViewById(R.id.playback_Sur_Player2);
        this.surfaceHolder = this.surfaceView.getHolder();
        this.surfaceHolder2 = this.surfaceView2.getHolder();
        this.timeSelectLine = (ZFTimeLine) findViewById(R.id.time_select_line);
        this.nowSelectTime = (TextView) findViewById(R.id.text_select_time);
        this.playBtn = (IconFontTextView) findViewById(R.id.play_btn);
        this.slowBtn = (IconFontTextView) findViewById(R.id.slow_btn);
        this.speedBtn = (IconFontTextView) findViewById(R.id.speed_btn);
        this.speedMultipleView = (TextView) findViewById(R.id.text_multiple_playback_speed);
        findViewById(R.id.voiceTalkBtn).setVisibility(8);
        findViewById(R.id.playbackBtn).setVisibility(8);
    }

    protected boolean initData(Bundle bundle) {
        if (bundle != null) {
            this.monitorItem = (MonitorItemJsonBean.MonitorItem) bundle.getSerializable(KEY_MONITOR_ITEM);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.monitorItem = (MonitorItemJsonBean.MonitorItem) intent.getSerializableExtra(KEY_MONITOR_ITEM);
            } else {
                this.monitorItem = null;
            }
        }
        if (this.monitorItem == null) {
            return false;
        }
        this.monitorOperationManager = MonitorOperationManager.getInstance();
        getPlayBackFileList(System.currentTimeMillis() - 86400000, System.currentTimeMillis());
        return true;
    }

    private void initViews() {
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorPlayBackActivity.this.finishActivity();
            }
        });
        this.title.setText(R.string.title_playback);
        this.button.setVisibility(8);
        this.selectTimeBtn.setVisibility(0);
        this.selectTimeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorPlayBackActivity.this.showPlaybackWindow();
            }
        });
        TextView textView = this.nowSelectTime;
        textView.setText(getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + this.df.format(new Date()));
        int i = getResources().getDisplayMetrics().widthPixels;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.surfaceView.getLayoutParams();
        layoutParams.height = (int) (((double) i) * 0.75d);
        this.surfaceView.setLayoutParams(layoutParams);
        this.surfaceView2.setLayoutParams(layoutParams);
        this.timeSelectLine.setListener(new ZFTimeLine.OnTimeLineListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.3
            @Override // com.monitor.ui.customView.ZFTimeLine.OnTimeLineListener
            public void didMoveToDate(long j) {
                MonitorPlayBackActivity.this.startPlayBack(j);
            }

            @Override // com.monitor.ui.customView.ZFTimeLine.OnTimeLineListener
            public void onDateChange(long j) {
                TextView textView2 = MonitorPlayBackActivity.this.nowSelectTime;
                textView2.setText(MonitorPlayBackActivity.this.getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + MonitorPlayBackActivity.this.df.format(new Date(j)));
            }

            @Override // com.monitor.ui.customView.ZFTimeLine.OnTimeLineListener
            public void onStartTouch() {
                MonitorPlayBackActivity.this.playState = -1;
            }
        });
        this.playBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPlayBackActivity.this.playState != 0) {
                    if (MonitorPlayBackActivity.this.playState == 1) {
                        if (MonitorPlayBackActivity.this.monitorOperationManager != null) {
                            MonitorPlayBackActivity.this.monitorOperationManager.playbackControl(IMonitor.CONTROL_COMMAND_PLAYBACK_PAUSE);
                            MonitorPlayBackActivity.this.playState = 2;
                            MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_play);
                            MonitorPlayBackActivity.this.cleanTimeListener();
                            return;
                        }
                        return;
                    } else if (MonitorPlayBackActivity.this.playState == 2) {
                        if (MonitorPlayBackActivity.this.monitorOperationManager != null) {
                            MonitorPlayBackActivity.this.monitorOperationManager.playbackControl(IMonitor.CONTROL_COMMAND_PLAYBACK_RESTART);
                            MonitorPlayBackActivity.this.playState = 1;
                            MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_pause);
                            MonitorPlayBackActivity monitorPlayBackActivity = MonitorPlayBackActivity.this;
                            monitorPlayBackActivity.setTimeListener(monitorPlayBackActivity.nowMultiple, -1L);
                            return;
                        }
                        return;
                    } else {
                        MonitorPlayBackActivity monitorPlayBackActivity2 = MonitorPlayBackActivity.this;
                        monitorPlayBackActivity2.startPlayBack(monitorPlayBackActivity2.timeSelectLine.getCurrentInterval());
                        return;
                    }
                }
                MonitorPlayBackActivity.this.stopPreview();
                MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_play);
            }
        });
        this.slowBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPlayBackActivity.this.nowMultiple <= 0.0625d || MonitorPlayBackActivity.this.monitorOperationManager == null) {
                    return;
                }
                MonitorPlayBackActivity.this.monitorOperationManager.playbackControl(IMonitor.CONTROL_COMMAND_PLAYBACK_SLOW);
                MonitorPlayBackActivity.this.nowMultiple /= 2.0d;
                MonitorPlayBackActivity monitorPlayBackActivity = MonitorPlayBackActivity.this;
                monitorPlayBackActivity.changeSpeedMultiple(monitorPlayBackActivity.nowMultiple, -1L);
                MonitorPlayBackActivity.this.playState = 1;
                MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_pause);
            }
        });
        this.speedBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPlayBackActivity.this.nowMultiple >= 16.0d || MonitorPlayBackActivity.this.monitorOperationManager == null) {
                    return;
                }
                MonitorPlayBackActivity.this.monitorOperationManager.playbackControl(IMonitor.CONTROL_COMMAND_PLAYBACK_SPEED);
                MonitorPlayBackActivity.this.nowMultiple *= 2.0d;
                MonitorPlayBackActivity monitorPlayBackActivity = MonitorPlayBackActivity.this;
                monitorPlayBackActivity.changeSpeedMultiple(monitorPlayBackActivity.nowMultiple, -1L);
                MonitorPlayBackActivity.this.playState = 1;
                MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_pause);
            }
        });
        String monitorType = this.monitorItem.getMonitorType();
        monitorType.hashCode();
        char c = 65535;
        switch (monitorType.hashCode()) {
            case -1206486047:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HUAMAI)) {
                    c = 0;
                    break;
                }
                break;
            case 95345495:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_DAHUA)) {
                    c = 1;
                    break;
                }
                break;
            case 688384031:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HAIKANG)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.surfaceView2.setVisibility(8);
                this.surfaceView.setVisibility(8);
                return;
            case 1:
                this.surfaceView2.setVisibility(8);
                this.surfaceView.setVisibility(0);
                return;
            case 2:
                this.surfaceView2.setVisibility(0);
                this.surfaceView.setVisibility(8);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void getPlayBackFileList(long j, long j2) {
        String monitorType = this.monitorItem.getMonitorType();
        monitorType.hashCode();
        char c = 65535;
        switch (monitorType.hashCode()) {
            case -1206486047:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HUAMAI)) {
                    c = 0;
                    break;
                }
                break;
            case 95345495:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_DAHUA)) {
                    c = 1;
                    break;
                }
                break;
            case 688384031:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HAIKANG)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                break;
            case 1:
                if (!(this.monitorOperationManager.getMonitor() instanceof DahuaMonitor)) {
                    this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.surfaceView));
                    break;
                }
                break;
            case 2:
                if (!(this.monitorOperationManager.getMonitor() instanceof HaikangMonitor)) {
                    this.monitorOperationManager.setIMonitor(new HaikangMonitor(this, this.surfaceView2));
                    break;
                }
                break;
            default:
                showToastMsg(getString(R.string.monitor_toast_have_not_monitor_type));
                return;
        }
        this.monitorOperationManager.getPlayBackInfo(this.monitorItem, j, j2, new IMonitor.GetPlayBackInfoCallBack() { // from class: com.monitor.ui.MonitorPlayBackActivity.7
            @Override // com.monitor.entity.IMonitor.GetPlayBackInfoCallBack
            public void getDataSuccess(ArrayList<PlayBackItemBean> arrayList) {
                if (arrayList != null && arrayList.size() > 0) {
                    MonitorPlayBackActivity.this.playBackFileList = arrayList;
                    if (MonitorPlayBackActivity.this.playBackFileList.size() == 0) {
                        MonitorPlayBackActivity.this.firstItemStartTime = -1L;
                        MonitorPlayBackActivity.this.lastItemEndTime = System.currentTimeMillis();
                    } else {
                        MonitorPlayBackActivity monitorPlayBackActivity = MonitorPlayBackActivity.this;
                        monitorPlayBackActivity.firstItemStartTime = ((PlayBackItemBean) monitorPlayBackActivity.playBackFileList.get(0)).getStartTime();
                        MonitorPlayBackActivity monitorPlayBackActivity2 = MonitorPlayBackActivity.this;
                        monitorPlayBackActivity2.lastItemEndTime = ((PlayBackItemBean) monitorPlayBackActivity2.playBackFileList.get(MonitorPlayBackActivity.this.playBackFileList.size() - 1)).getEndTime();
                    }
                    MonitorPlayBackActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MonitorPlayBackActivity.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MonitorPlayBackActivity.this.timeSelectLine.setCalstuff(MonitorPlayBackActivity.this.playBackFileList);
                            if (MonitorPlayBackActivity.this.firstItemStartTime > -1) {
                                MonitorPlayBackActivity.this.timeSelectLine.moveTodate(MonitorPlayBackActivity.this.firstItemStartTime);
                                TextView textView = MonitorPlayBackActivity.this.nowSelectTime;
                                textView.setText(MonitorPlayBackActivity.this.getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + MonitorPlayBackActivity.this.df.format(new Date(MonitorPlayBackActivity.this.firstItemStartTime)));
                            }
                        }
                    });
                    return;
                }
                MonitorPlayBackActivity.this.showToastMsg(R.string.playback_no_data);
            }

            @Override // com.monitor.entity.IMonitor.GetPlayBackInfoCallBack
            public void getDataFailed() {
                MonitorPlayBackActivity.this.showToastMsg(R.string.playback_no_data);
            }
        });
    }

    public boolean onKeyDown(int i) {
        AudioManager audioManager;
        if (i == 4) {
            finishActivity();
        } else if (i == 24) {
            AudioManager audioManager2 = this.mAudioManager;
            if (audioManager2 != null) {
                audioManager2.adjustStreamVolume(3, 1, 1);
            }
        } else if (i == 25 && (audioManager = this.mAudioManager) != null) {
            audioManager.adjustStreamVolume(3, -1, 1);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startPlayBack(long j) {
        boolean z;
        final long j2;
        if (this.firstItemStartTime == -1) {
            startPreview();
        } else if (j >= this.lastItemEndTime) {
            if (this.playState != 0) {
                startPreview();
                TextView textView = this.nowSelectTime;
                textView.setText(getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + this.df.format(new Date(this.lastItemEndTime)));
                this.timeSelectLine.moveTodate(this.lastItemEndTime);
            }
        } else {
            int i = this.playState;
            if (i != -1 && i != 2) {
                TextView textView2 = this.nowSelectTime;
                textView2.setText(getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + this.df.format(new Date(j)));
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            Iterator<PlayBackItemBean> it = this.playBackFileList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                PlayBackItemBean next = it.next();
                long startTime = next.getStartTime();
                long endTime = next.getEndTime();
                int i2 = (j > startTime ? 1 : (j == startTime ? 0 : -1));
                if (i2 >= 0 && j <= endTime) {
                    z = true;
                    break;
                } else if (i2 < 0 && startTime < currentTimeMillis) {
                    currentTimeMillis = startTime;
                }
            }
            if (z) {
                j2 = j;
            } else {
                this.timeSelectLine.moveTodate(currentTimeMillis);
                j2 = currentTimeMillis;
            }
            if (!initeActivity()) {
                finish();
                return;
            }
            if (IMonitor.MONITOR_TYPE_DAHUA.equals(this.monitorItem.getMonitorType()) && this.needReSetSurface) {
                int i3 = getResources().getDisplayMetrics().widthPixels;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.surfaceView.getLayoutParams();
                layoutParams.height = (int) (i3 * 0.75d);
                this.surfaceLayout.removeView(this.surfaceView);
                SurfaceView surfaceView = new SurfaceView(this);
                this.surfaceView = surfaceView;
                surfaceView.setLayoutParams(layoutParams);
                this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.surfaceView));
                this.surfaceHolder.addCallback(this.monitorOperationManager.getSurfaceCallback(this.surfaceView));
                this.surfaceLayout.addView(this.surfaceView);
                this.needReSetSurface = false;
            }
            TextView textView3 = this.nowSelectTime;
            textView3.setText(getString(R.string.playback_start_time) + Constants.COLON_SEPARATOR + this.df.format(new Date(j2)));
            Log.e("cjqlog", "startPlayBack startTime：" + j2 + "endTime: " + this.lastItemEndTime);
            this.monitorOperationManager.playbackMonitor(this.monitorItem, IMonitor.MONITOR_HIGH_DEFINITION, j2, this.lastItemEndTime, new IMonitor.PlayBackCallBack() { // from class: com.monitor.ui.MonitorPlayBackActivity.8
                @Override // com.monitor.entity.IMonitor.PlayBackCallBack
                public void PlayBackSuccess() {
                    MonitorPlayBackActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MonitorPlayBackActivity.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MonitorPlayBackActivity.this.changeSpeedMultiple(1.0d, j2);
                            MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_pause);
                            MonitorPlayBackActivity.this.playState = 1;
                        }
                    });
                }

                @Override // com.monitor.entity.IMonitor.PlayBackCallBack
                public void refreshPlayBackProgress(final long j3) {
                    MonitorPlayBackActivity.this.runOnUiThread(new Runnable() { // from class: com.monitor.ui.MonitorPlayBackActivity.8.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MonitorPlayBackActivity.this.nowSelectTime.setText(MonitorPlayBackActivity.this.df.format(new Date(j3)));
                            MonitorPlayBackActivity.this.timeSelectLine.moveTodate(j3);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startPreview() {
        String monitorType = this.monitorItem.getMonitorType();
        monitorType.hashCode();
        char c = 65535;
        switch (monitorType.hashCode()) {
            case -1206486047:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HUAMAI)) {
                    c = 0;
                    break;
                }
                break;
            case 95345495:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_DAHUA)) {
                    c = 1;
                    break;
                }
                break;
            case 688384031:
                if (monitorType.equals(IMonitor.MONITOR_TYPE_HAIKANG)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                break;
            case 1:
                if (!(this.monitorOperationManager.getMonitor() instanceof DahuaMonitor)) {
                    this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.surfaceView));
                }
                this.surfaceView2.setVisibility(8);
                this.surfaceView.setVisibility(0);
                break;
            case 2:
                if (!(this.monitorOperationManager.getMonitor() instanceof HaikangMonitor)) {
                    this.monitorOperationManager.setIMonitor(new HaikangMonitor(this, this.surfaceView2));
                }
                this.surfaceView.setVisibility(8);
                this.surfaceView2.setVisibility(0);
                break;
            default:
                showToastMsg(getString(R.string.monitor_toast_have_not_monitor_type));
                break;
        }
        if (!initeActivity()) {
            finish();
            return;
        }
        sound();
        this.monitorOperationManager.loginAndPlayDevice(this.monitorItem, IMonitor.MONITOR_HIGH_DEFINITION, true);
        this.playState = 0;
        changeSpeedMultiple(1.0d, System.currentTimeMillis());
        this.playBtn.setText(R.string.icon_font_btn_pause);
    }

    protected void stopPreview() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.stopVoiceTalk();
            this.monitorOperationManager.stopPlay();
            this.monitorOperationManager.stopPlayBack();
            this.monitorOperationManager.Cleanup();
            this.playState = -1;
            cleanTimeListener();
        }
    }

    private boolean initeActivity() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            if (monitorOperationManager.getMonitor() instanceof HaikangMonitor) {
                this.surfaceHolder2.addCallback(this.monitorOperationManager.getSurfaceCallback(this.surfaceView2));
                return true;
            }
            this.surfaceHolder.addCallback(this.monitorOperationManager.getSurfaceCallback(this.surfaceView));
            return true;
        }
        return true;
    }

    private void sound() {
        this.mAudioManager = (AudioManager) getSystemService(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPlaybackWindow() {
        MonitorItemJsonBean.MonitorItem monitorItem = this.monitorItem;
        if (monitorItem == null || IsStringUtil.isEmpty(monitorItem.getMonitorType()) || (!IMonitor.MONITOR_TYPE_HAIKANG.equals(this.monitorItem.getMonitorType()) && !IMonitor.MONITOR_TYPE_DAHUA.equals(this.monitorItem.getMonitorType()))) {
            showToastMsg(R.string.monitor_toast_have_not_monitor_type);
            return;
        }
        this.isChangeEndTime = false;
        this.isChangeStartTime = false;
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
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorPlayBackActivity.this.onYearMonthDayTimePicker(textView, textView2, true);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorPlayBackActivity.this.onYearMonthDayTimePicker(textView, textView2, false);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String charSequence = textView.getText().toString();
                String charSequence2 = textView2.getText().toString();
                if (create.isShowing()) {
                    create.dismiss();
                }
                if (IsStringUtil.isEmpty(charSequence)) {
                    MonitorPlayBackActivity.this.showToastMsg(R.string.please_select_playback_start_time);
                    return;
                }
                if (IsStringUtil.isEmpty(charSequence2)) {
                    charSequence2 = format;
                }
                try {
                    Date parse = simpleDateFormat.parse(charSequence);
                    Date parse2 = simpleDateFormat.parse(charSequence2);
                    if (parse2.getTime() <= parse.getTime()) {
                        MonitorPlayBackActivity.this.showToastMsg(R.string.select_playback_error_time);
                        return;
                    }
                    MonitorPlayBackActivity.this.stopPreview();
                    MonitorPlayBackActivity.this.playBtn.setText(R.string.icon_font_btn_play);
                    MonitorPlayBackActivity.this.getPlayBackFileList(parse.getTime(), parse2.getTime());
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) inflate.findViewById(R.id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (create.isShowing()) {
                    create.dismiss();
                }
            }
        });
        ((ImageView) inflate.findViewById(R.id.close_view)).setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.13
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
        dateTimePicker.setOnDateTimePickListener(new DateTimePicker.OnYearMonthDayTimePickListener() { // from class: com.monitor.ui.MonitorPlayBackActivity.14
            @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.OnYearMonthDayTimePickListener
            public void onDateTimePicked(String str, String str2, String str3, String str4, String str5) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(Integer.parseInt(str), Integer.parseInt(str2) - 1, Integer.parseInt(str3), Integer.parseInt(str4), Integer.parseInt(str5));
                Calendar calendar3 = Calendar.getInstance();
                if (z) {
                    MonitorPlayBackActivity.this.isChangeStartTime = true;
                    TextView textView3 = textView;
                    textView3.setText(calendar2.get(1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (calendar2.get(2) + 1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + calendar2.get(5) + " " + calendar2.get(11) + Constants.COLON_SEPARATOR + calendar2.get(12));
                    if (MonitorPlayBackActivity.this.isChangeEndTime) {
                        return;
                    }
                    calendar3.setTimeInMillis(calendar2.getTimeInMillis() + 86400000);
                    TextView textView4 = textView2;
                    textView4.setText(calendar3.get(1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (calendar3.get(2) + 1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + calendar3.get(5) + " " + calendar3.get(11) + Constants.COLON_SEPARATOR + calendar3.get(12));
                    return;
                }
                MonitorPlayBackActivity.this.isChangeEndTime = true;
                TextView textView5 = textView2;
                textView5.setText(calendar2.get(1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (calendar2.get(2) + 1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + calendar2.get(5) + " " + calendar2.get(11) + Constants.COLON_SEPARATOR + calendar2.get(12));
                if (MonitorPlayBackActivity.this.isChangeStartTime) {
                    return;
                }
                calendar3.setTimeInMillis(calendar2.getTimeInMillis() - 86400000);
                TextView textView6 = textView;
                textView6.setText(calendar3.get(1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + (calendar3.get(2) + 1) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + calendar3.get(5) + " " + calendar3.get(11) + Constants.COLON_SEPARATOR + calendar3.get(12));
            }
        });
        dateTimePicker.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSpeedMultiple(double d, long j) {
        this.nowMultiple = d;
        if (d == 1.0d) {
            this.speedMultipleView.setText(R.string.playback_speed_1);
        } else if (d == 2.0d) {
            this.speedMultipleView.setText(R.string.playback_speed_2);
        } else if (d == 4.0d) {
            this.speedMultipleView.setText(R.string.playback_speed_4);
        } else if (d == 8.0d) {
            this.speedMultipleView.setText(R.string.playback_speed_8);
        } else if (d == 16.0d) {
            this.speedMultipleView.setText(R.string.playback_speed_16);
        } else if (d == 0.5d) {
            this.speedMultipleView.setText(R.string.playback_slow_2);
        } else if (d == 0.25d) {
            this.speedMultipleView.setText(R.string.playback_slow_4);
        } else if (d == 0.125d) {
            this.speedMultipleView.setText(R.string.playback_slow_8);
        } else if (d == 0.0625d) {
            this.speedMultipleView.setText(R.string.playback_slow_16);
        } else {
            this.speedMultipleView.setText(R.string.playback_speed_1);
            return;
        }
        setTimeListener(d, j);
    }

    public void finishActivity() {
        stopPreview();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeListener(double d, long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.lastSetTimerDate;
        long j2 = 60000;
        if (j > 0) {
            j2 = 60000 - (j % 60000);
        } else if (currentTimeMillis >= 2000 && currentTimeMillis < 60000) {
            j2 = 60000 - currentTimeMillis;
        }
        this.TimerHandler.removeCallbacks(this.myTimerRun);
        this.TimerHandler.postDelayed(this.myTimerRun, (int) (j2 / d));
        this.lastSetTimerDate = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanTimeListener() {
        this.TimerHandler.removeCallbacks(this.myTimerRun);
        this.lastSetTimerDate = -1L;
    }
}