package com.example.is.utils.media;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import com.czt.mp3recorder.util.LameUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidParameterException;

/* JADX INFO: Access modifiers changed from: package-private */
public class RecMicToMp3 {
    private static final int MSG_ERROR_AUDIO_ENCODE = 6;
    private static final int MSG_ERROR_AUDIO_RECORD = 5;
    private static final int MSG_ERROR_CLOSE_FILE = 8;
    private static final int MSG_ERROR_CREATE_FILE = 3;
    private static final int MSG_ERROR_GET_MIN_BUFFERSIZE = 2;
    private static final int MSG_ERROR_REC_START = 4;
    private static final int MSG_ERROR_WRITE_FILE = 7;
    private static final int MSG_REC_STARTED = 0;
    private static final int MSG_REC_STOPPED = 1;
    private String mFilePath;
    private Handler mHandler;
    private int mSampleRate;
    private boolean mIsRecording = false;
    int volumn = 0;

    static {
        System.loadLibrary("mp3lame");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecMicToMp3(String str, int i) {
        if (i <= 0) {
            throw new InvalidParameterException("Invalid sample rate specified.");
        }
        this.mFilePath = str;
        this.mSampleRate = i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.example.is.utils.media.RecMicToMp3$1] */
    public void start() {
        if (this.mIsRecording) {
            return;
        }
        new Thread() { // from class: com.example.is.utils.media.RecMicToMp3.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                short[] sArr;
                Process.setThreadPriority(-19);
                int minBufferSize = AudioRecord.getMinBufferSize(RecMicToMp3.this.mSampleRate, 16, 2);
                if (minBufferSize < 0) {
                    if (RecMicToMp3.this.mHandler != null) {
                        RecMicToMp3.this.mHandler.sendEmptyMessage(2);
                        return;
                    }
                    return;
                }
                AudioRecord audioRecord = new AudioRecord(1, RecMicToMp3.this.mSampleRate, 16, 2, minBufferSize * 2);
                int i = 5;
                int i2 = RecMicToMp3.this.mSampleRate * 2 * 1 * 5;
                short[] sArr2 = new short[i2];
                int i3 = (int) ((i2 * 2 * 1.25d) + 7200.0d);
                byte[] bArr = new byte[i3];
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(RecMicToMp3.this.mFilePath));
                    LameUtil.init(RecMicToMp3.this.mSampleRate, 2, RecMicToMp3.this.mSampleRate, 16, 7);
                    RecMicToMp3.this.mIsRecording = true;
                    try {
                        try {
                            audioRecord.startRecording();
                            if (RecMicToMp3.this.mHandler != null) {
                                RecMicToMp3.this.mHandler.sendEmptyMessage(0);
                            }
                            while (true) {
                                if (!RecMicToMp3.this.mIsRecording) {
                                    break;
                                }
                                int read = audioRecord.read(sArr2, 0, minBufferSize);
                                if (read < 0) {
                                    if (RecMicToMp3.this.mHandler != null) {
                                        RecMicToMp3.this.mHandler.sendEmptyMessage(i);
                                    }
                                } else if (read == 0) {
                                    Log.i("cjqlog", "run 0");
                                } else {
                                    int encode = LameUtil.encode(sArr2, sArr2, read, bArr);
                                    if (encode >= 0) {
                                        if (encode != 0) {
                                            try {
                                                fileOutputStream.write(bArr, 0, encode);
                                                int i4 = 0;
                                                for (int i5 = 0; i5 < i3; i5++) {
                                                    byte b = bArr[i5];
                                                    i4 += b * b;
                                                }
                                                sArr = sArr2;
                                                RecMicToMp3.this.volumn = (int) ((Math.log10(i4 / encode) - 3.0d) * 13.0d);
                                                if (RecMicToMp3.this.volumn < 0) {
                                                    RecMicToMp3.this.volumn = 0;
                                                } else if (RecMicToMp3.this.volumn > 13) {
                                                    RecMicToMp3.this.volumn = 13;
                                                }
                                            } catch (IOException unused) {
                                                if (RecMicToMp3.this.mHandler != null) {
                                                    RecMicToMp3.this.mHandler.sendEmptyMessage(7);
                                                }
                                            }
                                        } else {
                                            sArr = sArr2;
                                        }
                                        sArr2 = sArr;
                                        i = 5;
                                    } else if (RecMicToMp3.this.mHandler != null) {
                                        RecMicToMp3.this.mHandler.sendEmptyMessage(6);
                                    }
                                }
                            }
                            int flush = LameUtil.flush(bArr);
                            if (flush < 0) {
                                if (RecMicToMp3.this.mHandler != null) {
                                    RecMicToMp3.this.mHandler.sendEmptyMessage(6);
                                }
                            } else if (flush != 0) {
                                try {
                                    fileOutputStream.write(bArr, 0, flush);
                                } catch (IOException unused2) {
                                    if (RecMicToMp3.this.mHandler != null) {
                                        RecMicToMp3.this.mHandler.sendEmptyMessage(7);
                                    }
                                }
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                                if (RecMicToMp3.this.mHandler != null) {
                                    RecMicToMp3.this.mHandler.sendEmptyMessage(8);
                                }
                            }
                            audioRecord.stop();
                            audioRecord.release();
                            LameUtil.close();
                            RecMicToMp3.this.mIsRecording = false;
                            if (RecMicToMp3.this.mHandler != null) {
                                RecMicToMp3.this.mHandler.sendEmptyMessage(1);
                            }
                        } catch (IllegalStateException unused4) {
                            if (RecMicToMp3.this.mHandler != null) {
                                RecMicToMp3.this.mHandler.sendEmptyMessage(4);
                            }
                            LameUtil.close();
                            RecMicToMp3.this.mIsRecording = false;
                        }
                    } catch (Throwable th) {
                        LameUtil.close();
                        RecMicToMp3.this.mIsRecording = false;
                        throw th;
                    }
                } catch (FileNotFoundException unused5) {
                    if (RecMicToMp3.this.mHandler != null) {
                        RecMicToMp3.this.mHandler.sendEmptyMessage(3);
                    }
                }
            }
        }.start();
    }

    public void stop() {
        this.mIsRecording = false;
    }

    public boolean isRecording() {
        return this.mIsRecording;
    }

    public void setHandle(Handler handler) {
        this.mHandler = handler;
    }
}