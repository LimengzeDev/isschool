package com.monitor.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.example.monitorlib.R;
import com.monitor.entity.DahuaMonitor;
import com.monitor.entity.HaikangMonitor;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.customView.ScaleSurfaceView;
import com.monitor.ui.customView.SlideListener;
import com.monitor.utils.MonitorOperationManager;
import com.tencent.smtt.utils.TbsLog;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public abstract class MonitorPreviewBaseActivity extends BaseActivitySimple {
    protected static final float FLING_MIN_DISTANCE = 50.0f;
    private static final long INTERVAL_GET_MONITOR_INFO = 600000;
    private CountDownTimer animaTimer;
    private ImageView back_new;
    private Drawable j_Drawable;
    private AudioManager mAudioManager;
    private Animation mHiddenAction;
    private Animation mShowAction;
    private ScaleSurfaceView mSurfaceView;
    private SurfaceHolder mSurfaceViewHolder;
    private ArrayList<MonitorItemJsonBean.MonitorItem> monitorItemList;
    private MonitorOperationManager monitorOperationManager;
    private TextView name;
    private Button nextChangeBtn;
    private int positions;
    private Button refreshBtn;
    private SeekBar soundBar;
    private LinearLayout sound_layout;
    private ImageView sound_photo;
    private int start_in;
    private Button upChangeBtn;
    private boolean video_bl;
    private Drawable y_Drawable;
    private Button zoomInBtn;
    private Button zoomOutBtn;
    public boolean soundswith = false;
    private int currentVolumn = 0;
    private String whichStr = "";
    private int start_out = 0;
    private int sleep_in = 50;
    private int sleep_out = 50;
    private int currentss = 0;
    private boolean sound_bl = false;
    private long play_limit_time = -1;
    LinearLayout control_all = null;
    private boolean visibility = true;
    private boolean isFirst = true;
    private Intent resuleIntent = new Intent();
    private boolean threadFlag = false;
    Timer limtimer = new Timer();
    TimerTask limtask = null;
    Timer timer = new Timer();
    TimerTask task = null;
    private Handler handler = new Handler() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.11
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 666) {
                MonitorPreviewBaseActivity.this.showOrHide(1);
            } else if (message.what == 888 && message.arg1 == 1) {
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null && "0".equals(((MonitorItemJsonBean.MonitorItem) MonitorPreviewBaseActivity.this.monitorItemList.get(MonitorPreviewBaseActivity.this.positions)).getVideoControl())) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.PTZControl(5, true, null);
                }
                MonitorPreviewBaseActivity.this.start_in = 0;
            } else if (message.what == 999 && message.arg1 == 1) {
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null && "0".equals(((MonitorItemJsonBean.MonitorItem) MonitorPreviewBaseActivity.this.monitorItemList.get(MonitorPreviewBaseActivity.this.positions)).getVideoControl())) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.PTZControl(6, true, null);
                }
                MonitorPreviewBaseActivity.this.start_out = 0;
            }
        }
    };
    private SlideListener slideListener = new SlideListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.12
        @Override // com.monitor.ui.customView.SlideListener
        public void move(int i, boolean z) {
            if ("0".equals(((MonitorItemJsonBean.MonitorItem) MonitorPreviewBaseActivity.this.monitorItemList.get(MonitorPreviewBaseActivity.this.positions)).getVideoControl()) && MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                MonitorPreviewBaseActivity.this.monitorOperationManager.PTZControl(i, z, null);
            }
        }

        @Override // com.monitor.ui.customView.SlideListener
        public void clickUp() {
            if (MonitorPreviewBaseActivity.this.visibility) {
                MonitorPreviewBaseActivity.this.showOrHide(1);
            } else {
                MonitorPreviewBaseActivity.this.showOrHide(0);
            }
        }
    };

    public abstract void OnTestPlayOver();

    public abstract void canKeepPlay();

    public abstract long canPlayMonitor();

    protected abstract void initData(Bundle bundle);

    protected abstract void initView();

    public abstract void onClickPlay();

    public abstract boolean setSoundswith(MonitorItemJsonBean.MonitorItem monitorItem);

    static /* synthetic */ int access$1112(MonitorPreviewBaseActivity monitorPreviewBaseActivity, int i) {
        int i2 = monitorPreviewBaseActivity.sleep_out + i;
        monitorPreviewBaseActivity.sleep_out = i2;
        return i2;
    }

    static /* synthetic */ int access$404(MonitorPreviewBaseActivity monitorPreviewBaseActivity) {
        int i = monitorPreviewBaseActivity.positions + 1;
        monitorPreviewBaseActivity.positions = i;
        return i;
    }

    static /* synthetic */ int access$406(MonitorPreviewBaseActivity monitorPreviewBaseActivity) {
        int i = monitorPreviewBaseActivity.positions - 1;
        monitorPreviewBaseActivity.positions = i;
        return i;
    }

    static /* synthetic */ int access$912(MonitorPreviewBaseActivity monitorPreviewBaseActivity, int i) {
        int i2 = monitorPreviewBaseActivity.sleep_in + i;
        monitorPreviewBaseActivity.sleep_in = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.full_monitor_preview_hide);
        getWindow().setFlags(1024, 1024);
        this.mAudioManager = (AudioManager) getSystemService(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO);
        this.monitorOperationManager = MonitorOperationManager.getInstance();
        if (bundle != null) {
            this.whichStr = bundle.getString("which");
            this.monitorItemList = (ArrayList) bundle.getSerializable("monitorList");
            this.positions = bundle.getInt("positions", 0);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.monitorItemList = (ArrayList) intent.getSerializableExtra("monitorList");
                this.whichStr = intent.getStringExtra("which");
                this.positions = intent.getIntExtra("positions", 0);
            } else {
                showToastMsg(R.string.data_error_and_reopen);
            }
        }
        findViews();
        initData(bundle);
        initView();
        showOrHide(1);
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("which", this.whichStr);
        bundle.putSerializable("monitorList", this.monitorItemList);
        bundle.putInt("positions", this.positions);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        if (canPlayMonitor() > 0) {
            this.play_limit_time = canPlayMonitor();
        }
        if (this.soundswith) {
            if (this.mAudioManager.getStreamVolume(3) == 0) {
                this.sound_photo.setBackgroundDrawable(this.j_Drawable);
            } else {
                this.sound_photo.setBackgroundDrawable(this.y_Drawable);
            }
        }
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions;
            if (size > i && !IsStringUtil.isEmpty(this.monitorItemList.get(i).getMonitorIp())) {
                startPreview();
                super.onResume();
            }
        }
        showToastMsg(R.string.no_channel_to_play_and_back);
        finish();
        super.onResume();
    }

    private void findViews() {
        this.control_all = (LinearLayout) findViewById(R.id.lib_control_all);
        ScaleSurfaceView scaleSurfaceView = (ScaleSurfaceView) findViewById(R.id.lib_Sur_Player);
        this.mSurfaceView = scaleSurfaceView;
        this.mSurfaceViewHolder = scaleSurfaceView.getHolder();
        this.sound_photo = (ImageView) findViewById(R.id.lib_sound_photo);
        this.sound_layout = (LinearLayout) findViewById(R.id.layout_sound);
        this.soundBar = (SeekBar) findViewById(R.id.lib_sound);
        this.name = (TextView) findViewById(R.id.lib_name);
        this.back_new = (ImageView) findViewById(R.id.back_full);
        this.refreshBtn = (Button) findViewById(R.id.btn_refresh_new);
        this.zoomOutBtn = (Button) findViewById(R.id.btn_zoom_out);
        this.zoomInBtn = (Button) findViewById(R.id.btn_zoom_in);
        this.upChangeBtn = (Button) findViewById(R.id.btn_up_change);
        this.nextChangeBtn = (Button) findViewById(R.id.btn_next_change);
        if (IMonitor.MONITOR_HIGH_DEFINITION.equals(this.whichStr)) {
            this.refreshBtn.setText(getString(R.string.monitor_ming_refresh_qingxi));
        } else if (IMonitor.MONITOR_STANDARD_DEFINITION.equals(this.whichStr)) {
            this.refreshBtn.setText(getString(R.string.monitor_ming_refresh_new));
        }
        setListener();
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList == null || arrayList.size() <= 1) {
            this.upChangeBtn.setVisibility(8);
            this.nextChangeBtn.setVisibility(8);
        }
        int streamVolume = this.mAudioManager.getStreamVolume(3);
        this.soundBar.setMax(this.mAudioManager.getStreamMaxVolume(3));
        this.soundBar.setProgress(streamVolume);
    }

    private void setListener() {
        this.back_new.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.stopPlay();
                    MonitorPreviewBaseActivity.this.monitorOperationManager.Cleanup();
                }
                MonitorPreviewBaseActivity.this.video_bl = true;
                MonitorPreviewBaseActivity.this.resuleIntent.putExtra("which", MonitorPreviewBaseActivity.this.whichStr);
                MonitorPreviewBaseActivity.this.resuleIntent.putExtra("positions", MonitorPreviewBaseActivity.this.positions);
                MonitorPreviewBaseActivity monitorPreviewBaseActivity = MonitorPreviewBaseActivity.this;
                monitorPreviewBaseActivity.setResult(-1, monitorPreviewBaseActivity.resuleIntent);
                MonitorPreviewBaseActivity.this.finish();
            }
        });
        this.refreshBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.getString(R.string.monitor_ming_refresh_new).equals(MonitorPreviewBaseActivity.this.refreshBtn.getText().toString())) {
                    MonitorPreviewBaseActivity.this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                    MonitorPreviewBaseActivity.this.refreshBtn.setText(MonitorPreviewBaseActivity.this.getString(R.string.monitor_ming_refresh_qingxi));
                } else if (MonitorPreviewBaseActivity.this.getString(R.string.monitor_ming_refresh_qingxi).equals(MonitorPreviewBaseActivity.this.refreshBtn.getText().toString())) {
                    MonitorPreviewBaseActivity.this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                    MonitorPreviewBaseActivity.this.refreshBtn.setText(MonitorPreviewBaseActivity.this.getString(R.string.monitor_ming_refresh_new));
                }
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.changeRefresh(MonitorPreviewBaseActivity.this.whichStr);
                }
            }
        });
        this.zoomOutBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.monitorItemList == null || MonitorPreviewBaseActivity.this.monitorItemList.size() <= MonitorPreviewBaseActivity.this.positions || !"0".equals(((MonitorItemJsonBean.MonitorItem) MonitorPreviewBaseActivity.this.monitorItemList.get(MonitorPreviewBaseActivity.this.positions)).getVideoControl()) || MonitorPreviewBaseActivity.this.start_in != 0) {
                    return;
                }
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.PTZControl(5, false, null);
                }
                MonitorPreviewBaseActivity.this.start_in = 1;
                Message obtainMessage = MonitorPreviewBaseActivity.this.handler.obtainMessage();
                obtainMessage.what = 888;
                obtainMessage.arg1 = MonitorPreviewBaseActivity.this.start_in;
                MonitorPreviewBaseActivity.this.handler.sendMessageDelayed(obtainMessage, MonitorPreviewBaseActivity.this.sleep_in);
                MonitorPreviewBaseActivity.access$912(MonitorPreviewBaseActivity.this, 400);
            }
        });
        this.zoomInBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.monitorItemList == null || MonitorPreviewBaseActivity.this.monitorItemList.size() <= MonitorPreviewBaseActivity.this.positions || !"0".equals(((MonitorItemJsonBean.MonitorItem) MonitorPreviewBaseActivity.this.monitorItemList.get(MonitorPreviewBaseActivity.this.positions)).getVideoControl()) || MonitorPreviewBaseActivity.this.start_out != 0) {
                    return;
                }
                if (MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                    MonitorPreviewBaseActivity.this.monitorOperationManager.PTZControl(6, false, null);
                }
                MonitorPreviewBaseActivity.this.start_out = 1;
                Message obtainMessage = MonitorPreviewBaseActivity.this.handler.obtainMessage();
                obtainMessage.what = TbsLog.TBSLOG_CODE_SDK_INIT;
                obtainMessage.arg1 = MonitorPreviewBaseActivity.this.start_out;
                MonitorPreviewBaseActivity.this.handler.sendMessageDelayed(obtainMessage, MonitorPreviewBaseActivity.this.sleep_out);
                MonitorPreviewBaseActivity.access$1112(MonitorPreviewBaseActivity.this, 400);
            }
        });
        this.upChangeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.positions <= 0) {
                    MonitorPreviewBaseActivity monitorPreviewBaseActivity = MonitorPreviewBaseActivity.this;
                    monitorPreviewBaseActivity.positions = monitorPreviewBaseActivity.monitorItemList.size() - 1;
                } else {
                    MonitorPreviewBaseActivity.access$406(MonitorPreviewBaseActivity.this);
                }
                MonitorPreviewBaseActivity.this.settingPlaySound();
                MonitorPreviewBaseActivity.this.change();
                MonitorPreviewBaseActivity.this.onClickPlay();
            }
        });
        this.nextChangeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.positions == MonitorPreviewBaseActivity.this.monitorItemList.size() - 1) {
                    MonitorPreviewBaseActivity.this.positions = 0;
                } else {
                    MonitorPreviewBaseActivity.access$404(MonitorPreviewBaseActivity.this);
                }
                MonitorPreviewBaseActivity.this.settingPlaySound();
                MonitorPreviewBaseActivity.this.change();
                MonitorPreviewBaseActivity.this.onClickPlay();
            }
        });
        this.sound_photo.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MonitorPreviewBaseActivity.this.currentVolumn != 0) {
                    MonitorPreviewBaseActivity monitorPreviewBaseActivity = MonitorPreviewBaseActivity.this;
                    monitorPreviewBaseActivity.currentss = monitorPreviewBaseActivity.currentVolumn;
                }
                if (MonitorPreviewBaseActivity.this.sound_bl) {
                    MonitorPreviewBaseActivity.this.sound_photo.setBackgroundDrawable(MonitorPreviewBaseActivity.this.y_Drawable);
                    MonitorPreviewBaseActivity.this.mAudioManager.setStreamVolume(3, MonitorPreviewBaseActivity.this.currentss, 0);
                    MonitorPreviewBaseActivity.this.soundBar.setProgress(MonitorPreviewBaseActivity.this.currentss);
                    MonitorPreviewBaseActivity.this.sound_bl = false;
                    return;
                }
                MonitorPreviewBaseActivity.this.sound_photo.setBackgroundDrawable(MonitorPreviewBaseActivity.this.j_Drawable);
                MonitorPreviewBaseActivity.this.mAudioManager.setStreamVolume(3, 0, 0);
                MonitorPreviewBaseActivity.this.soundBar.setProgress(0);
                MonitorPreviewBaseActivity.this.sound_bl = true;
            }
        });
        this.soundBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.8
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                MonitorPreviewBaseActivity.this.mAudioManager.setStreamVolume(3, i, 0);
                MonitorPreviewBaseActivity monitorPreviewBaseActivity = MonitorPreviewBaseActivity.this;
                monitorPreviewBaseActivity.currentVolumn = monitorPreviewBaseActivity.mAudioManager.getStreamVolume(3);
                if (MonitorPreviewBaseActivity.this.currentVolumn == 0) {
                    MonitorPreviewBaseActivity.this.sound_photo.setBackgroundDrawable(MonitorPreviewBaseActivity.this.j_Drawable);
                } else {
                    MonitorPreviewBaseActivity.this.sound_photo.setBackgroundDrawable(MonitorPreviewBaseActivity.this.y_Drawable);
                }
                MonitorPreviewBaseActivity.this.soundBar.setProgress(MonitorPreviewBaseActivity.this.currentVolumn);
            }
        });
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions;
            if (size >= i && this.monitorItemList.get(i) != null) {
                this.name.setText(this.monitorItemList.get(this.positions).getMonitorName());
            }
        }
        this.mSurfaceView.setSlideListener(this.slideListener);
        this.mSurfaceView.setIsCanTouch(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void settingPlaySound() {
        ArrayList<MonitorItemJsonBean.MonitorItem> arrayList = this.monitorItemList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = this.positions;
            if (size < i || this.monitorItemList.get(i) == null) {
                return;
            }
            boolean soundswith = setSoundswith(this.monitorItemList.get(this.positions));
            this.soundswith = soundswith;
            if (soundswith) {
                initSoundBar();
            }
        }
    }

    private void initSoundBar() {
        this.soundBar.setVisibility(0);
        this.sound_photo.setVisibility(0);
        this.sound_layout.setVisibility(0);
        Resources resources = getResources();
        this.j_Drawable = resources.getDrawable(R.drawable.silent);
        this.y_Drawable = resources.getDrawable(R.drawable.sonance);
        setSoundVolumn();
    }

    private void setSoundVolumn() {
        int streamVolume = this.mAudioManager.getStreamVolume(3);
        this.currentVolumn = streamVolume;
        if (streamVolume == 0) {
            this.sound_photo.setBackgroundDrawable(this.j_Drawable);
        } else {
            this.sound_photo.setBackgroundDrawable(this.y_Drawable);
        }
        this.soundBar.setProgress(this.currentVolumn);
    }

    private void limitPlay() {
        long j = this.play_limit_time;
        if (j > 0) {
            addLimtimerTask(j);
        } else {
            addTimerTask(INTERVAL_GET_MONITOR_INFO, INTERVAL_GET_MONITOR_INFO);
        }
    }

    private void addLimtimerTask(long j) {
        if (this.limtimer != null) {
            TimerTask timerTask = this.limtask;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.9
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (MonitorPreviewBaseActivity.this.video_bl) {
                        return;
                    }
                    if (MonitorPreviewBaseActivity.this.monitorOperationManager != null) {
                        MonitorPreviewBaseActivity.this.monitorOperationManager.stopPlay();
                    }
                    MonitorPreviewBaseActivity.this.video_bl = true;
                    MonitorPreviewBaseActivity.this.OnTestPlayOver();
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
            TimerTask timerTask2 = new TimerTask() { // from class: com.monitor.ui.MonitorPreviewBaseActivity.10
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (MonitorPreviewBaseActivity.this.video_bl) {
                        return;
                    }
                    MonitorPreviewBaseActivity.this.canKeepPlay();
                }
            };
            this.task = timerTask2;
            this.timer.schedule(timerTask2, j, j2);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
            if (monitorOperationManager != null) {
                monitorOperationManager.stopPlay();
                this.monitorOperationManager.Cleanup();
            }
            this.video_bl = true;
            this.resuleIntent.putExtra("positions", this.positions);
            this.resuleIntent.putExtra("which", this.whichStr);
            setResult(-1, this.resuleIntent);
            finish();
        } else if (i != 24) {
            if (i == 25 && this.soundswith) {
                this.mAudioManager.adjustStreamVolume(3, -1, 1);
                setSoundVolumn();
            }
        } else if (this.soundswith) {
            this.mAudioManager.adjustStreamVolume(3, 1, 1);
            setSoundVolumn();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startPreview() {
        String monitorType = this.monitorItemList.get(this.positions).getMonitorType();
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
                    this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.mSurfaceView));
                }
                this.mSurfaceView.setVisibility(0);
                break;
            case 2:
                if (!(this.monitorOperationManager.getMonitor() instanceof HaikangMonitor)) {
                    this.monitorOperationManager.setIMonitor(new HaikangMonitor(this, this.mSurfaceView));
                }
                this.mSurfaceView.setVisibility(0);
                break;
            default:
                showToastMsg(getString(R.string.monitor_toast_have_not_monitor_type));
                break;
        }
        if (!initeActivity()) {
            finish();
            return;
        }
        settingPlaySound();
        limitPlay();
        this.monitorOperationManager.loginAndPlayDevice(this.monitorItemList.get(this.positions), this.whichStr, this.soundswith);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void change() {
        if (IsStringUtil.isEmpty(this.monitorItemList.get(this.positions).getMonitorType()) || !this.monitorOperationManager.checkMonitorData(this.monitorItemList.get(this.positions))) {
            showToastMsg(R.string.monitor_toast_monitor_config_error);
            return;
        }
        String defaultBitStream = this.monitorItemList.get(this.positions).getDefaultBitStream();
        if (defaultBitStream != null) {
            if ("0".equals(defaultBitStream)) {
                this.whichStr = IMonitor.MONITOR_HIGH_DEFINITION;
                this.refreshBtn.setText(getString(R.string.monitor_ming_refresh_qingxi));
            } else if ("1".equals(defaultBitStream)) {
                this.whichStr = IMonitor.MONITOR_STANDARD_DEFINITION;
                this.refreshBtn.setText(getString(R.string.monitor_ming_refresh_new));
            }
        }
        this.sleep_in = 50;
        this.sleep_out = 50;
        this.name.setText(this.monitorItemList.get(this.positions).getMonitorName());
        if (!initeActivity()) {
            finish();
            return;
        }
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.stopPlay();
        }
        this.mSurfaceView.setVisibility(8);
        String monitorType = this.monitorItemList.get(this.positions).getMonitorType();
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
                    this.monitorOperationManager.setIMonitor(new DahuaMonitor(this, this.mSurfaceView));
                }
                this.mSurfaceView.setVisibility(0);
                this.mSurfaceView.setInitScale();
                break;
            case 2:
                if (!(this.monitorOperationManager.getMonitor() instanceof HaikangMonitor)) {
                    this.monitorOperationManager.setIMonitor(new HaikangMonitor(this, this.mSurfaceView));
                }
                this.mSurfaceView.setVisibility(0);
                this.mSurfaceView.setInitScale();
                break;
            default:
                this.mSurfaceView.setVisibility(0);
                showToastMsg(getString(R.string.monitor_toast_have_not_monitor_type));
                break;
        }
        this.monitorOperationManager.loginAndPlayDevice(this.monitorItemList.get(this.positions), this.whichStr, this.soundswith);
    }

    protected void stopPreview() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.stopPlay();
            this.monitorOperationManager.Cleanup();
        }
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        this.isFirst = bundle.getBoolean("isFirst");
        this.monitorItemList = (ArrayList) bundle.getSerializable("monitorList");
        this.whichStr = bundle.getString("which");
        this.positions = bundle.getInt("positions", 0);
        super.onRestoreInstanceState(bundle);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("isFirst", this.isFirst);
        super.onSaveInstanceState(bundle);
    }

    public void onPause() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            monitorOperationManager.stopPlay();
            this.monitorOperationManager.setIMonitor(null);
        }
        super.onPause();
    }

    private boolean initeActivity() {
        MonitorOperationManager monitorOperationManager = this.monitorOperationManager;
        if (monitorOperationManager != null) {
            this.mSurfaceViewHolder.addCallback(monitorOperationManager.getSurfaceCallback(this.mSurfaceView));
            return true;
        }
        return true;
    }

    public void showOrHide(int i) {
        initAnimations();
        if (i == 0) {
            this.control_all.setAnimation(this.mShowAction);
            this.control_all.setVisibility(0);
            this.visibility = true;
        } else if (i == 1) {
            this.control_all.setVisibility(8);
            this.control_all.setAnimation(this.mHiddenAction);
            this.visibility = false;
        } else {
            showToastMsg(R.string.unknown_command);
        }
    }

    public void hideLater(int i) {
        if (this.isFirst) {
            this.isFirst = false;
            setTimer(i);
            return;
        }
        if (this.threadFlag) {
            this.animaTimer.cancel();
        }
        setTimer(i);
    }

    private void setTimer(int i) {
        CountDownTimer countDownTimer = new CountDownTimer(i * 1000, 1000L) { // from class: com.monitor.ui.MonitorPreviewBaseActivity.13
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                MonitorPreviewBaseActivity.this.threadFlag = true;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                MonitorPreviewBaseActivity.this.threadFlag = false;
                MonitorPreviewBaseActivity.this.handler.sendMessage(MonitorPreviewBaseActivity.this.handler.obtainMessage(ISMsgConstant.CHANGE_IMAGE_SIZE));
            }
        };
        this.animaTimer = countDownTimer;
        countDownTimer.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initAnimations() {
        this.mShowAction = AnimationUtils.loadAnimation(this, R.anim.in_control);
        this.mHiddenAction = AnimationUtils.loadAnimation(this, R.anim.out_control);
    }

    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        CountDownTimer countDownTimer = this.animaTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        MonitorOperationManager.cleanInstance();
        super.onDestroy();
    }
}