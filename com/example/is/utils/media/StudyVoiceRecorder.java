package com.example.is.utils.media;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class StudyVoiceRecorder {
    private File file;
    private Handler handler;
    private RecMicToMp3 mRecMicToMp3;
    private long startTime;
    private boolean isRecording = false;
    private String voiceFilePath = null;
    private String voiceFileName = null;

    public StudyVoiceRecorder(Handler handler) {
        this.handler = handler;
    }

    public String startRecording(Context context, String str) {
        this.voiceFileName = getVoiceFileNameByTime();
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.voiceFilePath = str + "/" + this.voiceFileName;
        this.file = new File(this.voiceFilePath);
        RecMicToMp3 recMicToMp3 = new RecMicToMp3(this.voiceFilePath, 44100);
        this.mRecMicToMp3 = recMicToMp3;
        recMicToMp3.start();
        this.isRecording = true;
        this.startTime = new Date().getTime();
        new Thread(new Runnable() { // from class: com.example.is.utils.media.StudyVoiceRecorder.1
            @Override // java.lang.Runnable
            public void run() {
                while (StudyVoiceRecorder.this.isRecording) {
                    try {
                        Message message = new Message();
                        message.what = StudyVoiceRecorder.this.mRecMicToMp3.volumn;
                        StudyVoiceRecorder.this.handler.sendMessage(message);
                        Message message2 = new Message();
                        message2.what = 999;
                        message2.obj = Long.valueOf(new Date().getTime() - StudyVoiceRecorder.this.startTime);
                        StudyVoiceRecorder.this.handler.sendMessage(message2);
                        SystemClock.sleep(100L);
                    } catch (Exception e) {
                        Log.e("voice", e.toString());
                        return;
                    }
                }
            }
        }).start();
        File file2 = this.file;
        if (file2 == null) {
            return null;
        }
        return file2.getAbsolutePath();
    }

    public void discardRecording() {
        RecMicToMp3 recMicToMp3 = this.mRecMicToMp3;
        if (recMicToMp3 != null) {
            try {
                recMicToMp3.stop();
                this.mRecMicToMp3 = null;
                File file = this.file;
                if (file != null && file.exists() && !this.file.isDirectory()) {
                    this.file.delete();
                }
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
            this.isRecording = false;
        }
    }

    public int stopRecoding() {
        RecMicToMp3 recMicToMp3 = this.mRecMicToMp3;
        if (recMicToMp3 != null) {
            this.isRecording = false;
            recMicToMp3.stop();
            this.mRecMicToMp3 = null;
            File file = this.file;
            if (file != null && file.exists() && this.file.isFile()) {
                if (this.file.length() == 0) {
                    this.file.delete();
                    return 401;
                }
                int time = ((int) (new Date().getTime() - this.startTime)) / 1000;
                Log.d("voice", "voice recording finished. seconds:" + time + " file length:" + this.file.length());
                return time;
            }
            return 401;
        }
        return 0;
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    private String getVoiceFileNameByTime() {
        int nextInt = new Random().nextInt(100000);
        String format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
        return format + String.valueOf(nextInt) + ".mp3";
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