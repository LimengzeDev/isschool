package com.example.is.utils.ui.chat;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.example.is.R;
import com.example.is.utils.chat.WatchesChatVoiceRecorder;

public class WatchesVoiceRecorderView extends RelativeLayout {
    protected Context context;
    protected LayoutInflater inflater;
    protected ImageView micImage;
    protected Handler micImageHandler;
    protected Drawable[] micImages;
    protected TextView recordingHint;
    protected WatchesChatVoiceRecorder voiceRecorder;
    protected PowerManager.WakeLock wakeLock;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface WatchesVoiceRecorderCallback {
        void onVoiceRecordComplete(String str, int i);
    }

    public WatchesVoiceRecorderView(Context context) {
        super(context);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.chat.WatchesVoiceRecorderView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i < 0 || i > WatchesVoiceRecorderView.this.micImages.length - 1) {
                    return;
                }
                WatchesVoiceRecorderView.this.micImage.setImageDrawable(WatchesVoiceRecorderView.this.micImages[i]);
            }
        };
        init(context);
    }

    public WatchesVoiceRecorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.chat.WatchesVoiceRecorderView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i < 0 || i > WatchesVoiceRecorderView.this.micImages.length - 1) {
                    return;
                }
                WatchesVoiceRecorderView.this.micImage.setImageDrawable(WatchesVoiceRecorderView.this.micImages[i]);
            }
        };
        init(context);
    }

    public WatchesVoiceRecorderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.micImageHandler = new Handler() { // from class: com.example.is.utils.ui.chat.WatchesVoiceRecorderView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 < 0 || i2 > WatchesVoiceRecorderView.this.micImages.length - 1) {
                    return;
                }
                WatchesVoiceRecorderView.this.micImage.setImageDrawable(WatchesVoiceRecorderView.this.micImages[i2]);
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.ease_widget_voice_recorder, this);
        this.micImage = (ImageView) findViewById(R.id.mic_image);
        this.recordingHint = (TextView) findViewById(R.id.recording_hint);
        this.voiceRecorder = new WatchesChatVoiceRecorder(this.micImageHandler);
        this.micImages = new Drawable[]{getResources().getDrawable(R.drawable.ease_record_animate_01), getResources().getDrawable(R.drawable.ease_record_animate_02), getResources().getDrawable(R.drawable.ease_record_animate_03), getResources().getDrawable(R.drawable.ease_record_animate_04), getResources().getDrawable(R.drawable.ease_record_animate_05), getResources().getDrawable(R.drawable.ease_record_animate_06), getResources().getDrawable(R.drawable.ease_record_animate_07), getResources().getDrawable(R.drawable.ease_record_animate_08), getResources().getDrawable(R.drawable.ease_record_animate_09), getResources().getDrawable(R.drawable.ease_record_animate_10), getResources().getDrawable(R.drawable.ease_record_animate_11), getResources().getDrawable(R.drawable.ease_record_animate_12), getResources().getDrawable(R.drawable.ease_record_animate_13), getResources().getDrawable(R.drawable.ease_record_animate_14)};
        this.wakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(6, "demo");
    }

    public boolean onPressToSpeakBtnTouch(View view, MotionEvent motionEvent, WatchesVoiceRecorderCallback watchesVoiceRecorderCallback) {
        int action = motionEvent.getAction();
        if (action == 0) {
            try {
                WatchesChatRowVoicePlayer watchesChatRowVoicePlayer = WatchesChatRowVoicePlayer.getInstance(this.context);
                if (watchesChatRowVoicePlayer.isPlaying()) {
                    watchesChatRowVoicePlayer.stop();
                }
                view.setPressed(true);
                startRecording();
            } catch (Exception unused) {
                view.setPressed(false);
            }
            return true;
        } else if (action != 1) {
            if (action == 2) {
                if (motionEvent.getY() < 0.0f) {
                    showReleaseToCancelHint();
                } else {
                    showMoveUpToCancelHint();
                }
                return true;
            }
            discardRecording();
            return false;
        } else {
            view.setPressed(false);
            if (motionEvent.getY() < 0.0f) {
                discardRecording();
            } else {
                try {
                    int stopRecoding = stopRecoding();
                    if (stopRecoding > 0) {
                        if (watchesVoiceRecorderCallback != null) {
                            watchesVoiceRecorderCallback.onVoiceRecordComplete(getVoiceFilePath(), stopRecoding);
                        }
                    } else if (stopRecoding == 401) {
                        Toast.makeText(this.context, (int) R.string.Recording_without_permission, 0).show();
                    } else {
                        Toast.makeText(this.context, (int) R.string.The_recording_time_is_too_short, 0).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(this.context, (int) R.string.send_failure_please, 0).show();
                }
            }
            return true;
        }
    }

    public void startRecording() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            Toast.makeText(this.context, (int) R.string.Send_voice_need_sdcard_support, 0).show();
            return;
        }
        try {
            this.wakeLock.acquire();
            setVisibility(0);
            this.recordingHint.setText(this.context.getString(R.string.move_up_to_cancel));
            this.recordingHint.setBackgroundColor(0);
            this.voiceRecorder.startRecording(this.context);
        } catch (Exception e) {
            e.printStackTrace();
            if (this.wakeLock.isHeld()) {
                this.wakeLock.release();
            }
            WatchesChatVoiceRecorder watchesChatVoiceRecorder = this.voiceRecorder;
            if (watchesChatVoiceRecorder != null) {
                watchesChatVoiceRecorder.discardRecording();
            }
            setVisibility(4);
            Toast.makeText(this.context, (int) R.string.recoding_fail, 0).show();
        }
    }

    public void showReleaseToCancelHint() {
        this.recordingHint.setText(this.context.getString(R.string.release_to_cancel));
        this.recordingHint.setBackgroundResource(R.drawable.ease_recording_text_hint_bg);
    }

    public void showMoveUpToCancelHint() {
        this.recordingHint.setText(this.context.getString(R.string.move_up_to_cancel));
        this.recordingHint.setBackgroundColor(0);
    }

    public void discardRecording() {
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        try {
            if (this.voiceRecorder.isRecording()) {
                this.voiceRecorder.discardRecording();
                setVisibility(4);
            }
        } catch (Exception unused) {
        }
    }

    public int stopRecoding() {
        setVisibility(4);
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        return this.voiceRecorder.stopRecoding();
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