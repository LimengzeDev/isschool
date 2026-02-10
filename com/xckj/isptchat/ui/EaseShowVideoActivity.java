package com.xckj.isptchat.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVideoMessageBody;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.UriUtils;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.EaseCompat;
import java.io.File;

public class EaseShowVideoActivity extends EaseBaseActivity {
    private static final String TAG = "ShowVideoActivity";
    private RelativeLayout loadingLayout;
    private Uri localFilePath;
    private ProgressBar progressBar;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.isptchat.ui.EaseBaseActivity, com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.ease_showvideo_activity);
        this.loadingLayout = (RelativeLayout) findViewById(R.id.loading_layout);
        this.progressBar = (ProgressBar) findViewById(R.id.progressBar);
        EMMessage parcelableExtra = getIntent().getParcelableExtra("msg");
        if (!(parcelableExtra.getBody() instanceof EMVideoMessageBody)) {
            Toast.makeText((Context) this, (CharSequence) "Unsupported message body", 0).show();
            finish();
            return;
        }
        EMVideoMessageBody body = parcelableExtra.getBody();
        this.localFilePath = body.getLocalUri();
        EMLog.d(TAG, "localFilePath = " + this.localFilePath);
        EMLog.d(TAG, "local filename = " + body.getFileName());
        if (UriUtils.isFileExistByUri(this, this.localFilePath)) {
            showLocalVideo(this.localFilePath);
            return;
        }
        EMLog.d(TAG, "download remote video file");
        downloadVideo(parcelableExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showLocalVideo(Uri uri) {
        String filePath = UriUtils.getFilePath(this, uri);
        if (!IsStringUtil.isEmpty(filePath) && new File(filePath).exists()) {
            uri = FileUtils.getFileUri(this, new File(filePath));
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String mimeType = EaseCompat.getMimeType((Context) this, filePath);
            EMLog.d(TAG, "video uri = " + uri);
            EMLog.d(TAG, "video mimeType = " + mimeType);
            intent.setDataAndType(uri, mimeType);
            intent.addFlags(1);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.e(TAG, e.getMessage());
        }
        finish();
    }

    private void downloadVideo(final EMMessage eMMessage) {
        this.loadingLayout.setVisibility(0);
        eMMessage.setMessageStatusCallback(new EMCallBack() { // from class: com.xckj.isptchat.ui.EaseShowVideoActivity.1
            public void onSuccess() {
                EaseShowVideoActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowVideoActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EaseShowVideoActivity.this.loadingLayout.setVisibility(8);
                        EaseShowVideoActivity.this.progressBar.setProgress(0);
                        EaseShowVideoActivity.this.showLocalVideo(eMMessage.getBody().getLocalUri());
                    }
                });
            }

            public void onProgress(final int i, String str) {
                Log.d("ease", "video progress:" + i);
                EaseShowVideoActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowVideoActivity.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        EaseShowVideoActivity.this.progressBar.setProgress(i);
                    }
                });
            }

            public void onError(final int i, String str) {
                Log.e("###", "offline file transfer error:" + str);
                Uri localUri = eMMessage.getBody().getLocalUri();
                String filePath = UriUtils.getFilePath(EaseShowVideoActivity.this, localUri);
                if (IsStringUtil.isEmpty(filePath)) {
                    EaseShowVideoActivity.this.getContentResolver().delete(localUri, null, null);
                } else {
                    File file = new File(filePath);
                    if (file.exists()) {
                        file.delete();
                    }
                }
                EaseShowVideoActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowVideoActivity.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (i == 400) {
                            Toast.makeText(EaseShowVideoActivity.this.getApplicationContext(), R.string.Video_expired, 0).show();
                        }
                    }
                });
            }
        });
        EMClient.getInstance().chatManager().downloadAttachment(eMMessage);
    }

    public void onBackPressed() {
        finish();
    }
}