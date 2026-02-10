package com.example.is.activities.media;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.company.NetSDK.CtrlType;
import com.example.is.R;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseActivitySimple;
import java.io.File;
import org.xutils.common.Callback;

public class AudioPlayActivity extends BaseActivitySimple implements View.OnClickListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String INTENT_KEY_LOACL_URL = "loaclurl";
    private static final String INTENT_KEY_URL = "url";
    private static final String TAG = "AudioPlayActivity";
    private TextView actualTime;
    private TextView allTime;
    private int audioTime;
    private ImageButton backBtn;
    private TextView hintText;
    private Callback.Cancelable httpCancelable;
    private String internetUrl;
    private LinearLayout layout;
    private ProgressDialog loading;
    private String localUrl;
    private String navicolor;
    private ImageView playBtn;
    private MediaPlayer player;
    private SeekBar seekbar;
    private Thread timeThread;
    private int isFirstPlay = 1;
    private boolean isPause = false;
    private boolean urlType = true;
    private boolean ready = false;
    Handler handler = new Handler() { // from class: com.example.is.activities.media.AudioPlayActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 111) {
                AudioPlayActivity.this.seekbar.setProgress(message.arg1);
                AudioPlayActivity.this.actualTime.setTextColor(Color.rgb((int) CtrlType.SDK_CTRL_IP_MODIFY, 77, 66));
                AudioPlayActivity.this.actualTime.setText(AudioPlayActivity.this.getTime(message.arg1));
            } else if (i == 222) {
                AudioPlayActivity.this.handler.removeMessages(111);
                AudioPlayActivity.this.playBtn.setImageDrawable(AudioPlayActivity.this.getResources().getDrawable(R.drawable.play_3));
                AudioPlayActivity.this.actualTime.setTextColor(Color.rgb((int) CtrlType.SDK_BUZZER_STOP, (int) CtrlType.SDK_BUZZER_STOP, (int) CtrlType.SDK_BUZZER_STOP));
                AudioPlayActivity.this.actualTime.setText("00:00:00");
                AudioPlayActivity.this.seekbar.setProgress(0);
                AudioPlayActivity.this.hintText.setText(AudioPlayActivity.this.getString(R.string.play_audio_unstart));
            }
            super.handleMessage(message);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_audio_play);
        if (bundle != null) {
            this.localUrl = bundle.getString(INTENT_KEY_LOACL_URL);
            this.internetUrl = bundle.getString("url");
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.localUrl = intent.getStringExtra(INTENT_KEY_LOACL_URL);
                this.internetUrl = intent.getStringExtra("url");
            } else {
                ToastUtil.showToast(this, (int) R.string.toast_play_no_url);
                finish();
            }
        }
        String str = this.localUrl;
        if (str == null || str.equals("") || !new File(this.localUrl).exists()) {
            String str2 = this.internetUrl;
            if (str2 == null || str2.equals("")) {
                finish();
                return;
            }
            this.urlType = false;
        }
        findViews();
        setListener();
        StatusBarUtil.initSystemBar(this, this.layout);
        String str3 = this.navicolor;
        if (str3 != null && str3.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        initPlayer();
    }

    private void findViews() {
        TextView textView = (TextView) findViewById(2131362902);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.actualTime = (TextView) findViewById(R.id.tv_audio_play);
        this.allTime = (TextView) findViewById(R.id.tv_end);
        this.seekbar = (SeekBar) findViewById(R.id.seek_audio_play);
        this.playBtn = (ImageView) findViewById(2131362580);
        this.hintText = (TextView) findViewById(R.id.tv_hint);
        textView.setVisibility(0);
        textView.setText(R.string.audio_play);
        this.hintText.setText(R.string.resources_loading);
    }

    private void setListener() {
        this.backBtn.setOnClickListener(this);
        this.playBtn.setOnClickListener(this);
        this.seekbar.setOnSeekBarChangeListener(new MySeekBarChangeListener());
    }

    protected void onSaveInstanceState(Bundle bundle) {
        String str = this.localUrl;
        if (str != null) {
            bundle.putString(INTENT_KEY_LOACL_URL, BaseStringUtil.getUnNullString(str));
        }
        String str2 = this.internetUrl;
        if (str2 != null) {
            bundle.putString("url", BaseStringUtil.getUnNullString(str2));
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean initPlayer() {
        this.player = new MediaPlayer();
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.loading = progressDialog;
        progressDialog.setMessage(getString(R.string.resources_loading));
        this.loading.setProgressStyle(0);
        this.loading.setCanceledOnTouchOutside(false);
        this.loading.show();
        this.player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.is.activities.media.AudioPlayActivity.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                AudioPlayActivity.this.isFirstPlay = 1;
                AudioPlayActivity.this.stopThread();
                AudioPlayActivity.this.handler.sendEmptyMessage(222);
            }
        });
        this.player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.example.is.activities.media.AudioPlayActivity.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                Log.e(AudioPlayActivity.TAG, "error");
                ISAlertDialog iSAlertDialog = new ISAlertDialog(AudioPlayActivity.this, 2131886361);
                iSAlertDialog.setTitle((int) R.string.alert_title_error);
                iSAlertDialog.setMessage(AudioPlayActivity.this.getString(R.string.alert_message_error));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.AudioPlayActivity.2.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        AudioPlayActivity.this.finish();
                    }
                });
                iSAlertDialog.show();
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.show();
                return false;
            }
        });
        try {
            if (this.urlType) {
                this.player.setDataSource(this.localUrl);
            } else {
                this.player.setDataSource(this.internetUrl);
            }
            this.player.setAudioStreamType(3);
            this.player.prepareAsync();
            this.player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.example.is.activities.media.AudioPlayActivity.3
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    AudioPlayActivity.this.ready = true;
                    if (AudioPlayActivity.this.loading != null && AudioPlayActivity.this.loading.isShowing()) {
                        AudioPlayActivity.this.loading.dismiss();
                    }
                    AudioPlayActivity audioPlayActivity = AudioPlayActivity.this;
                    audioPlayActivity.audioTime = audioPlayActivity.player.getDuration();
                    AudioPlayActivity.this.seekbar.setMax(AudioPlayActivity.this.audioTime);
                    AudioPlayActivity.this.seekbar.setProgress(0);
                    TextView textView = AudioPlayActivity.this.allTime;
                    AudioPlayActivity audioPlayActivity2 = AudioPlayActivity.this;
                    textView.setText(audioPlayActivity2.getTime(audioPlayActivity2.audioTime));
                    AudioPlayActivity.this.hintText.setText(AudioPlayActivity.this.getString(R.string.play_audio_unstart));
                }
            });
            this.seekbar.setProgress(0);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            ProgressDialog progressDialog2 = this.loading;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                this.loading.dismiss();
            }
            this.hintText.setText(R.string.resources_error_can_not_play);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startPlay(int i) {
        if (this.ready) {
            this.player.seekTo(i);
            this.player.start();
            addThread();
            this.isFirstPlay = 0;
            this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.pause_3));
            this.hintText.setText(getString(R.string.play_audio_playing));
            return;
        }
        ToastUtil.showToast(this, (int) R.string.sorry_audio_resources_not_ready);
    }

    private void puseAndRestart() {
        if (this.localUrl != null) {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null && mediaPlayer.isPlaying() && !this.isPause) {
                this.player.pause();
                stopThread();
                this.isPause = true;
                this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.play_3));
                this.hintText.setText(getString(R.string.play_audio_pauseing));
            } else if (this.isPause) {
                this.player.start();
                addThread();
                this.isPause = false;
                this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.pause_3));
                this.hintText.setText(getString(R.string.play_audio_playing));
            }
        }
    }

    private void stopPlay() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.player.stop();
        stopThread();
        this.isFirstPlay = 1;
        this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.play_3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTime(int i) {
        String valueOf;
        String valueOf2;
        String valueOf3;
        String valueOf4;
        String valueOf5;
        int i2 = i / 1000;
        if (i2 < 60) {
            if (i2 < 10) {
                return "00:00:0" + String.valueOf(i2);
            }
            return "00:00:" + String.valueOf(i2);
        }
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        if (i3 < 60) {
            if (i3 < 10) {
                valueOf4 = "0" + String.valueOf(i3);
            } else {
                valueOf4 = String.valueOf(i3);
            }
            if (i4 < 10) {
                valueOf5 = "0" + String.valueOf(i4);
            } else {
                valueOf5 = String.valueOf(i4);
            }
            return "00:" + valueOf4 + ":" + valueOf5;
        }
        int i5 = i3 / 60;
        int i6 = i3 % 60;
        if (i6 < 10) {
            valueOf = "0" + String.valueOf(i6);
        } else {
            valueOf = String.valueOf(i6);
        }
        if (i4 < 10) {
            valueOf2 = "0" + String.valueOf(i4);
        } else {
            valueOf2 = String.valueOf(i4);
        }
        if (i5 < 10) {
            valueOf3 = "0" + String.valueOf(i5);
        } else {
            valueOf3 = String.valueOf(i5);
        }
        return valueOf3 + ":" + valueOf + ":" + valueOf2;
    }

    private void addThread() {
        Thread thread = new Thread(new Runnable() { // from class: com.example.is.activities.media.AudioPlayActivity.4
            @Override // java.lang.Runnable
            public void run() {
                while (!AudioPlayActivity.this.timeThread.isInterrupted()) {
                    try {
                        int currentPosition = AudioPlayActivity.this.player.getCurrentPosition();
                        Message message = new Message();
                        message.what = 111;
                        message.arg1 = currentPosition;
                        AudioPlayActivity.this.handler.sendMessage(message);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        this.timeThread = thread;
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopThread() {
        Thread thread = this.timeThread;
        if (thread == null || thread.isInterrupted()) {
            return;
        }
        this.timeThread.interrupt();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362580) {
            if (id != 2131362903) {
                return;
            }
            stopPlay();
            finish();
            return;
        }
        int i = this.isFirstPlay;
        if (i == 1) {
            startPlay(this.seekbar.getProgress());
        } else if (i == 0) {
            puseAndRestart();
        }
    }

    protected void onStop() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            puseAndRestart();
        }
        super.onStop();
    }

    protected void onDestroy() {
        stopPlay();
        this.player.release();
        this.player = null;
        super.onDestroy();
    }

    public void onBackPressed() {
        stopPlay();
        finish();
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class MySeekBarChangeListener implements SeekBar.OnSeekBarChangeListener {
        private MySeekBarChangeListener() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                AudioPlayActivity.this.actualTime.setTextColor(Color.rgb((int) CtrlType.SDK_CTRL_IP_MODIFY, 77, 66));
                AudioPlayActivity.this.actualTime.setText(AudioPlayActivity.this.getTime(i));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            AudioPlayActivity.this.stopThread();
            AudioPlayActivity.this.handler.removeMessages(111);
            AudioPlayActivity.this.handler.removeMessages(222);
            Log.i(AudioPlayActivity.TAG, "onStartTrackingTouch");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            AudioPlayActivity.this.isFirstPlay = 1;
            AudioPlayActivity.this.player.pause();
            AudioPlayActivity.this.isPause = true;
            AudioPlayActivity.this.playBtn.setImageDrawable(AudioPlayActivity.this.getResources().getDrawable(R.drawable.play_3));
            AudioPlayActivity.this.hintText.setText(AudioPlayActivity.this.getString(R.string.play_audio_unstart));
        }
    }

    public static void startActivity(Activity activity, String str, String str2, int i) {
        Intent intent = new Intent(activity, AudioPlayActivity.class);
        intent.putExtra("url", BaseStringUtil.getUnNullString(str));
        intent.putExtra(INTENT_KEY_LOACL_URL, BaseStringUtil.getUnNullString(str2));
        activity.startActivityForResult(intent, i);
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, AudioPlayActivity.class);
        intent.putExtra("url", BaseStringUtil.getUnNullString(str));
        intent.putExtra(INTENT_KEY_LOACL_URL, BaseStringUtil.getUnNullString(str2));
        context.startActivity(intent);
    }
}