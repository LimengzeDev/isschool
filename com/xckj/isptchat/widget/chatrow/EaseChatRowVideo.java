package com.xckj.isptchat.widget.chatrow;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Build;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVideoMessageBody;
import com.hyphenate.util.DateUtils;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.ImageUtils;
import com.hyphenate.util.TextFormater;
import com.hyphenate.util.UriUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.EaseImageCache;
import com.xckj.isptchat.utils.EaseCommonUtils;
import java.io.File;
import java.io.IOException;

public class EaseChatRowVideo extends EaseChatRowFile {
    private static final String TAG = "EaseChatRowVideo";
    private ImageView imageView;
    private TextView sizeView;
    private TextView timeLengthView;

    public EaseChatRowVideo(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onInflateView() {
        this.inflater.inflate(this.message.direct() == EMMessage.Direct.RECEIVE ? R.layout.ease_row_received_video : R.layout.ease_row_sent_video, this);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onFindViewById() {
        this.imageView = (ImageView) findViewById(R.id.chatting_content_iv);
        this.sizeView = (TextView) findViewById(R.id.chatting_size_iv);
        this.timeLengthView = (TextView) findViewById(R.id.chatting_length_iv);
        ImageView imageView = (ImageView) findViewById(R.id.chatting_status_btn);
        this.percentageView = (TextView) findViewById(R.id.percentage);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onSetUpView() {
        EMVideoMessageBody body = this.message.getBody();
        String localThumb = body.getLocalThumb();
        if (localThumb != null) {
            showVideoThumbView(localThumb, this.imageView, body.getThumbnailUrl(), this.message);
        }
        if (body.getDuration() > 0) {
            this.timeLengthView.setText(DateUtils.toTime(body.getDuration()));
        }
        if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            if (body.getVideoFileLength() > 0) {
                this.sizeView.setText(TextFormater.getDataSize(body.getVideoFileLength()));
            }
        } else {
            this.sizeView.setText(TextFormater.getDataSize(body.getVideoFileLength()));
        }
        EMLog.d(TAG, "video thumbnailStatus:" + body.thumbnailDownloadStatus());
        if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            if (body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.DOWNLOADING || body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.PENDING) {
                this.imageView.setImageResource(R.drawable.ease_default_image);
                return;
            }
            this.imageView.setImageResource(R.drawable.ease_default_image);
            if (localThumb != null) {
                showVideoThumbView(localThumb, this.imageView, body.getThumbnailUrl(), this.message);
            }
        } else if (body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.DOWNLOADING || body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.PENDING || body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.FAILED) {
            this.progressBar.setVisibility(4);
            this.percentageView.setVisibility(4);
            this.imageView.setImageResource(R.drawable.ease_default_image);
        } else {
            this.progressBar.setVisibility(8);
            this.percentageView.setVisibility(8);
            this.imageView.setImageResource(R.drawable.ease_default_image);
            showVideoThumbView(localThumb, this.imageView, body.getThumbnailUrl(), this.message);
        }
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.xckj.isptchat.widget.chatrow.EaseChatRowVideo$1] */
    private void showVideoThumbView(final String str, final ImageView imageView, String str2, final EMMessage eMMessage) {
        EMLog.d("EMClient", " localThumb = " + str);
        Bitmap bitmap = EaseImageCache.getInstance().get(str);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        this.imageView.setImageResource(R.drawable.ease_default_image);
        new AsyncTask<Void, Void, Bitmap>() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRowVideo.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Bitmap doInBackground(Void... voidArr) {
                if (UriUtils.isFileExistByUri(EaseChatRowVideo.this.context, UriUtils.getLocalUriFromString(str))) {
                    String filePath = UriUtils.getFilePath(EaseChatRowVideo.this.context, str);
                    if (!IsStringUtil.isEmpty(filePath)) {
                        if (new File(filePath).exists()) {
                            return ImageUtils.decodeScaleImage(filePath, 160, 160);
                        }
                        return null;
                    }
                    if (!IsStringUtil.isEmpty(str) && str.startsWith("content") && UriUtils.isFileExistByUri(EaseChatRowVideo.this.context, UriUtils.getLocalUriFromString(str)) && Build.VERSION.SDK_INT >= 24) {
                        try {
                            return ImageUtils.decodeScaleImage(EaseChatRowVideo.this.context, UriUtils.getLocalUriFromString(str), 160, 160);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    return null;
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Bitmap bitmap2) {
                super.onPostExecute((AnonymousClass1) bitmap2);
                if (bitmap2 != null) {
                    imageView.setImageBitmap(bitmap2);
                    EaseImageCache.getInstance().put(str, bitmap2);
                } else if (eMMessage.status() == EMMessage.Status.FAIL && EaseCommonUtils.isNetWorkConnected(EaseChatRowVideo.this.activity)) {
                    EMClient.getInstance().chatManager().downloadThumbnail(eMMessage);
                }
            }
        }.execute(new Void[0]);
    }
}