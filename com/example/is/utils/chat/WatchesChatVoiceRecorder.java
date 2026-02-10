package com.example.is.utils.chat;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.format.Time;
import android.util.Log;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.xckj.base.Constant.ISConstant;
import java.io.File;
import java.io.IOException;
import java.util.Date;

public class WatchesChatVoiceRecorder {
    static final String EXTENSION = ".amr";
    static final String PREFIX = "voice";
    private File file;
    private Handler handler;
    MediaRecorder recorder;
    private long startTime;
    private boolean isRecording = false;
    private String voiceFilePath = null;
    private String voiceFileName = null;

    public WatchesChatVoiceRecorder(Handler handler) {
        this.handler = handler;
    }

    public String startRecording(Context context) {
        this.file = null;
        try {
            MediaRecorder mediaRecorder = this.recorder;
            if (mediaRecorder != null) {
                mediaRecorder.release();
                this.recorder = null;
            }
            MediaRecorder mediaRecorder2 = new MediaRecorder();
            this.recorder = mediaRecorder2;
            mediaRecorder2.setAudioSource(1);
            this.recorder.setOutputFormat(3);
            this.recorder.setAudioEncoder(1);
            this.recorder.setAudioChannels(1);
            this.recorder.setAudioSamplingRate(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_CASCADE_LIGHT);
            this.recorder.setAudioEncodingBitRate(64);
            this.voiceFileName = getVoiceFileName(ISConstant.FILE_SAVE_DIR_USER.substring(6, 12));
            String str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/audio/";
            if (!new File(str).exists()) {
                new File(str).mkdirs();
            }
            this.voiceFilePath = str + this.voiceFileName;
            File file = new File(this.voiceFilePath);
            this.file = file;
            this.recorder.setOutputFile(file.getAbsolutePath());
            this.recorder.prepare();
            this.isRecording = true;
            this.recorder.start();
        } catch (IOException e) {
            e.printStackTrace();
            Log.e(PREFIX, "prepare() failed");
        }
        new Thread(new Runnable() { // from class: com.example.is.utils.chat.WatchesChatVoiceRecorder.1
            @Override // java.lang.Runnable
            public void run() {
                while (WatchesChatVoiceRecorder.this.isRecording) {
                    try {
                        Message message = new Message();
                        message.what = (WatchesChatVoiceRecorder.this.recorder.getMaxAmplitude() * 13) / 32767;
                        WatchesChatVoiceRecorder.this.handler.sendMessage(message);
                        SystemClock.sleep(100L);
                    } catch (Exception e2) {
                        Log.e(WatchesChatVoiceRecorder.PREFIX, e2.toString());
                        return;
                    }
                }
            }
        }).start();
        this.startTime = new Date().getTime();
        Log.d(PREFIX, "start voice recording to file:" + this.file.getAbsolutePath());
        File file2 = this.file;
        if (file2 == null) {
            return null;
        }
        return file2.getAbsolutePath();
    }

    public void discardRecording() {
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                this.recorder.release();
                this.recorder = null;
                File file = this.file;
                if (file != null && file.exists() && !this.file.isDirectory()) {
                    this.file.delete();
                }
            } catch (IllegalStateException | RuntimeException unused) {
            }
            this.isRecording = false;
        }
    }

    public int stopRecoding() {
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            this.isRecording = false;
            mediaRecorder.stop();
            this.recorder.release();
            this.recorder = null;
            File file = this.file;
            if (file != null && file.exists() && this.file.isFile()) {
                if (this.file.length() == 0) {
                    this.file.delete();
                    return 401;
                }
                int time = ((int) (new Date().getTime() - this.startTime)) / 1000;
                Log.d(PREFIX, "voice recording finished. seconds:" + time + " file length:" + this.file.length());
                return time;
            }
            return 401;
        }
        return 0;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
    }

    private String getVoiceFileName(String str) {
        Time time = new Time();
        time.setToNow();
        return str + time.toString().substring(0, 15) + EXTENSION;
    }

    public boolean isRecording() {
        return this.isRecording;
    }

    public String getVoiceFilePath() {
        return this.voiceFilePath;
    }

    public String getVoiceFileName() {
        return this.voiceFileName;
    }
}