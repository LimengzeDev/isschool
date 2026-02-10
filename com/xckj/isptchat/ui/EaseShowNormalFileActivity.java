package com.xckj.isptchat.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.UriUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.EaseCompat;
import java.io.File;

public class EaseShowNormalFileActivity extends EaseBaseActivity {
    private static final String TAG = "EaseShowNormalFileActivity";
    private ProgressBar progressBar;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.isptchat.ui.EaseBaseActivity, com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ease_activity_show_file);
        this.progressBar = (ProgressBar) findViewById(R.id.progressBar);
        final EMMessage parcelableExtra = getIntent().getParcelableExtra("msg");
        if (!(parcelableExtra.getBody() instanceof EMFileMessageBody)) {
            Toast.makeText((Context) this, (CharSequence) "Unsupported message body", 0).show();
            finish();
            return;
        }
        parcelableExtra.setMessageStatusCallback(new EMCallBack() { // from class: com.xckj.isptchat.ui.EaseShowNormalFileActivity.1
            public void onSuccess() {
                EaseShowNormalFileActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowNormalFileActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = EaseShowNormalFileActivity.this.getFilePath(parcelableExtra);
                        if (!IsStringUtil.isEmpty(filePath)) {
                            EMLog.d(EaseShowNormalFileActivity.TAG, "执行这里");
                            EaseCompat.openFile(new File(filePath), (Activity) EaseShowNormalFileActivity.this);
                        }
                        EaseShowNormalFileActivity.this.finish();
                    }
                });
            }

            public void onError(final int i, String str) {
                EaseShowNormalFileActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowNormalFileActivity.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        String filePath = EaseShowNormalFileActivity.this.getFilePath(parcelableExtra);
                        if (IsStringUtil.isEmpty(filePath)) {
                            File file = new File(filePath);
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                        }
                        String string = EaseShowNormalFileActivity.this.getResources().getString(R.string.Failed_to_download_file);
                        if (i == 400) {
                            string = EaseShowNormalFileActivity.this.getResources().getString(R.string.File_expired);
                        }
                        Context applicationContext = EaseShowNormalFileActivity.this.getApplicationContext();
                        Toast.makeText(applicationContext, string + parcelableExtra, 0).show();
                        EaseShowNormalFileActivity.this.finish();
                    }
                });
            }

            public void onProgress(final int i, String str) {
                EaseShowNormalFileActivity.this.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseShowNormalFileActivity.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        EaseShowNormalFileActivity.this.progressBar.setProgress(i);
                    }
                });
            }
        });
        EMClient.getInstance().chatManager().downloadAttachment(parcelableExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public String getFilePath(EMMessage eMMessage) {
        return UriUtils.getFilePath(this, eMMessage.getBody().getLocalUri());
    }
}