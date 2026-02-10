package com.example.is.utils.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.company.NetSDK.CtrlType;
import com.example.is.R;
import com.example.is.utils.media.StudyVoiceRecorder;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;

public class StudyVoiceRecorderViewUtil extends RelativeLayout {
    protected Context context;
    protected LayoutInflater inflater;
    protected ImageView micImage;
    protected Handler micImageHandler;
    protected Drawable[] micImages;
    protected ImageView recMIcSign;
    protected ImageView recSign;
    protected TextView recTime;
    protected StudyVoiceRecorder voiceRecorder;
    protected PowerManager.WakeLock wakeLock;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface EaseVoiceRecorderCallback {
        void onVoiceRecordComplete(String str, int i);
    }

    public StudyVoiceRecorderViewUtil(Context context) {
        super(context);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.StudyVoiceRecorderViewUtil.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 999) {
                    StudyVoiceRecorderViewUtil.this.recTime.setText(StudyVoiceRecorderViewUtil.this.getRecDuration(((Long) message.obj).longValue()));
                } else if (message.what <= 4) {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[0]);
                } else {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[message.what - 4]);
                }
            }
        };
        init(context);
    }

    public StudyVoiceRecorderViewUtil(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.StudyVoiceRecorderViewUtil.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 999) {
                    StudyVoiceRecorderViewUtil.this.recTime.setText(StudyVoiceRecorderViewUtil.this.getRecDuration(((Long) message.obj).longValue()));
                } else if (message.what <= 4) {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[0]);
                } else {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[message.what - 4]);
                }
            }
        };
        init(context);
    }

    public StudyVoiceRecorderViewUtil(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.StudyVoiceRecorderViewUtil.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 999) {
                    StudyVoiceRecorderViewUtil.this.recTime.setText(StudyVoiceRecorderViewUtil.this.getRecDuration(((Long) message.obj).longValue()));
                } else if (message.what <= 4) {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[0]);
                } else {
                    StudyVoiceRecorderViewUtil.this.micImage.setImageDrawable(StudyVoiceRecorderViewUtil.this.micImages[message.what - 4]);
                }
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.study_widget_voice_recorder, this);
        this.micImage = (ImageView) findViewById(R.id.img_rec_volume);
        this.recTime = (TextView) findViewById(R.id.tv_rec_time);
        this.recSign = (ImageView) findViewById(R.id.img_rec_sign);
        this.recMIcSign = (ImageView) findViewById(R.id.img_rec_volume_sign);
        this.voiceRecorder = new StudyVoiceRecorder(this.micImageHandler);
        this.micImages = new Drawable[]{getResources().getDrawable(R.drawable.volume10), getResources().getDrawable(R.drawable.volume1), getResources().getDrawable(R.drawable.volume2), getResources().getDrawable(R.drawable.volume3), getResources().getDrawable(R.drawable.volume4), getResources().getDrawable(R.drawable.volume5), getResources().getDrawable(R.drawable.volume6), getResources().getDrawable(R.drawable.volume7), getResources().getDrawable(R.drawable.volume8), getResources().getDrawable(R.drawable.volume9)};
        this.wakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(6, "demo");
    }

    public void startRecording(String str) {
        if (!PhoneInfoUtil.isSdcardExist()) {
            ToastUtil.showToast(this.context, (int) R.string.Send_voice_need_sdcard_support);
            return;
        }
        try {
            this.wakeLock.acquire(600000L);
            this.recTime.setTextColor(Color.rgb((int) CtrlType.SDK_CTRL_IP_MODIFY, 77, 66));
            this.recSign.setImageDrawable(getResources().getDrawable(R.drawable.prec_2));
            this.recMIcSign.setImageDrawable(getResources().getDrawable(R.drawable.mic_2));
            this.voiceRecorder.startRecording(this.context, str);
        } catch (Exception e) {
            e.printStackTrace();
            if (this.wakeLock.isHeld()) {
                this.wakeLock.release();
            }
            StudyVoiceRecorder studyVoiceRecorder = this.voiceRecorder;
            if (studyVoiceRecorder != null) {
                studyVoiceRecorder.discardRecording();
            }
            ToastUtil.showToast(this.context, (int) R.string.recoding_fail);
        }
    }

    public void discardRecording() {
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        try {
            if (this.voiceRecorder.isRecording()) {
                this.voiceRecorder.discardRecording();
            }
            this.recTime.setTextColor(Color.rgb((int) CtrlType.SDK_BUZZER_STOP, (int) CtrlType.SDK_BUZZER_STOP, (int) CtrlType.SDK_BUZZER_STOP));
            this.recTime.setText("00:00:00");
            this.recSign.setImageDrawable(getResources().getDrawable(R.drawable.prec2));
            this.recMIcSign.setImageDrawable(getResources().getDrawable(R.drawable.mic2));
            this.micImage.setImageDrawable(getResources().getDrawable(R.drawable.volume10));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int stopRecoding() {
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        return this.voiceRecorder.stopRecoding();
    }

    public void finishRecod(EaseVoiceRecorderCallback easeVoiceRecorderCallback) {
        try {
            int stopRecoding = stopRecoding();
            if (stopRecoding > 0) {
                if (easeVoiceRecorderCallback != null) {
                    easeVoiceRecorderCallback.onVoiceRecordComplete(getVoiceFilePath(), stopRecoding);
                }
            } else if (stopRecoding == 401) {
                ToastUtil.showToast(this.context, (int) R.string.Recording_without_permission);
            } else {
                ToastUtil.showToast(this.context, (int) R.string.The_recording_time_is_too_short);
            }
        } catch (Exception e) {
            e.printStackTrace();
            ToastUtil.showToast(this.context, (int) R.string.register_fail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getRecDuration(long j) {
        String valueOf;
        String valueOf2;
        String valueOf3;
        String valueOf4;
        String valueOf5;
        String valueOf6;
        long j2 = j / 1000;
        if (j2 < 60) {
            if (j2 < 10) {
                valueOf6 = String.valueOf("0" + j2);
            } else {
                valueOf6 = String.valueOf(j2);
            }
            return "00:00:" + valueOf6;
        }
        int i = (int) (j2 / 60);
        long j3 = j2 % 60;
        if (i < 60) {
            if (j3 < 10) {
                valueOf4 = String.valueOf("0" + j3);
            } else {
                valueOf4 = String.valueOf(j3);
            }
            if (i < 10) {
                valueOf5 = String.valueOf("0" + i);
            } else {
                valueOf5 = String.valueOf(i);
            }
            return "00:" + valueOf5 + ":" + valueOf4;
        }
        int i2 = i / 60;
        int i3 = i % 60;
        if (j3 < 10) {
            valueOf = String.valueOf("0" + j3);
        } else {
            valueOf = String.valueOf(j3);
        }
        if (i3 < 10) {
            valueOf2 = String.valueOf("0" + i3);
        } else {
            valueOf2 = String.valueOf(i3);
        }
        if (i2 < 10) {
            valueOf3 = String.valueOf("0" + i2);
        } else {
            valueOf3 = String.valueOf(i2);
        }
        return valueOf3 + ":" + valueOf2 + ":" + valueOf;
    }

    public String getVoiceFilePath() {
        return this.voiceRecorder.getVoiceFilePath();
    }

    public String getVoiceFileName() {
        return this.voiceRecorder.getVoiceFileName();
    }

    public boolean isRecording() {
        return this.voiceRecorder.isRecording();
    }
}