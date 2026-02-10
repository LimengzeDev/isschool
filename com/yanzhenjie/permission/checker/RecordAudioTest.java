package com.yanzhenjie.permission.checker;

import android.media.MediaRecorder;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
public class RecordAudioTest implements PermissionTest {
    private MediaRecorder mRecorder;
    private File mTempFile = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecordAudioTest() {
        this.mRecorder = null;
        this.mRecorder = new MediaRecorder();
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        try {
            this.mTempFile = File.createTempFile("permission", "test");
            this.mRecorder.setAudioSource(1);
            this.mRecorder.setOutputFormat(3);
            this.mRecorder.setAudioEncoder(1);
            this.mRecorder.setOutputFile(this.mTempFile.getAbsolutePath());
            this.mRecorder.prepare();
            this.mRecorder.start();
            return true;
        } finally {
            stop();
        }
    }

    private void stop() {
        MediaRecorder mediaRecorder = this.mRecorder;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (Exception unused) {
            }
            try {
                this.mRecorder.release();
            } catch (Exception unused2) {
            }
        }
        File file = this.mTempFile;
        if (file == null || !file.exists()) {
            return;
        }
        this.mTempFile.delete();
    }
}