package com.xckj.isptchat.widget.chatrow;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.ImageUtils;
import com.hyphenate.util.UriUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.EaseImageCache;
import com.xckj.isptchat.utils.EaseImageUtils;
import java.io.File;
import java.io.IOException;

public class EaseChatRowImage extends EaseChatRowFile {
    private int imageHeight;
    protected ImageView imageView;
    private int imageWidth;
    private EMImageMessageBody imgBody;

    public EaseChatRowImage(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context, eMMessage, i, baseAdapter);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        this.imageWidth = (int) (i2 * 0.5d);
        this.imageHeight = (int) (i3 * 0.3d);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onInflateView() {
        this.inflater.inflate(this.message.direct() == EMMessage.Direct.RECEIVE ? R.layout.ease_row_received_picture : R.layout.ease_row_sent_picture, this);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onFindViewById() {
        this.percentageView = (TextView) findViewById(R.id.percentage);
        this.imageView = (ImageView) findViewById(R.id.image);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onSetUpView() {
        this.imgBody = this.message.getBody();
        if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            return;
        }
        showImageView(this.imgBody.thumbnailLocalUri(), this.imgBody.getLocalUri(), this.message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRowFile, com.xckj.isptchat.widget.chatrow.EaseChatRow
    public void onViewUpdate(EMMessage eMMessage) {
        if (eMMessage.direct() == EMMessage.Direct.SEND) {
            if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
                super.onViewUpdate(eMMessage);
            } else if (this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.DOWNLOADING || this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.PENDING || this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.FAILED) {
                this.progressBar.setVisibility(4);
                this.percentageView.setVisibility(4);
                this.imageView.setImageResource(R.drawable.ease_default_image);
            } else {
                this.progressBar.setVisibility(8);
                this.percentageView.setVisibility(8);
                this.imageView.setImageResource(R.drawable.ease_default_image);
                showImageView(this.imgBody.thumbnailLocalUri(), this.imgBody.getLocalUri(), this.message);
            }
        } else if (this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.DOWNLOADING || this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.PENDING) {
            if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
                this.imageView.setImageResource(R.drawable.ease_default_image);
                return;
            }
            this.progressBar.setVisibility(4);
            this.percentageView.setVisibility(4);
            this.imageView.setImageResource(R.drawable.ease_default_image);
        } else if (this.imgBody.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.FAILED) {
            if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
                this.progressBar.setVisibility(0);
                this.percentageView.setVisibility(0);
                return;
            }
            this.progressBar.setVisibility(4);
            this.percentageView.setVisibility(4);
        } else {
            this.progressBar.setVisibility(8);
            this.percentageView.setVisibility(8);
            this.imageView.setImageResource(R.drawable.ease_default_image);
            showImageView(this.imgBody.thumbnailLocalUri(), this.imgBody.getLocalUri(), this.message);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.xckj.isptchat.widget.chatrow.EaseChatRowImage$1] */
    private void showImageView(final Uri uri, final Uri uri2, final EMMessage eMMessage) {
        Bitmap bitmap = EaseImageCache.getInstance().get(uri.toString());
        if (bitmap != null) {
            this.imageView.setImageBitmap(checkBitmap(bitmap));
            return;
        }
        this.imageView.setImageResource(R.drawable.ease_default_image);
        new AsyncTask<Object, Void, Bitmap>() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRowImage.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public Bitmap doInBackground(Object... objArr) {
                if (UriUtils.isFileExistByUri(EaseChatRowImage.this.context, uri)) {
                    return getCacheBitmap(uri);
                }
                if (UriUtils.isFileExistByUri(EaseChatRowImage.this.context, uri2)) {
                    return getCacheBitmap(uri2);
                }
                if (eMMessage.direct() == EMMessage.Direct.SEND && UriUtils.isFileExistByUri(EaseChatRowImage.this.context, uri2)) {
                    String filePath = UriUtils.getFilePath(EaseChatRowImage.this.context, uri2);
                    if (!IsStringUtil.isEmpty(filePath)) {
                        BitmapFactory.Options bitmapOptions = ImageUtils.getBitmapOptions(filePath);
                        int i = bitmapOptions.outWidth;
                        int i2 = bitmapOptions.outHeight;
                        double d = i / i2;
                        return i > i2 ? EaseImageUtils.decodeScaleImage(filePath, EaseChatRowImage.this.imageWidth, (int) (EaseChatRowImage.this.imageWidth / d)) : EaseImageUtils.decodeScaleImage(filePath, (int) (EaseChatRowImage.this.imageHeight * d), EaseChatRowImage.this.imageHeight);
                    } else if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            BitmapFactory.Options bitmapOptions2 = ImageUtils.getBitmapOptions(EaseChatRowImage.this.context, uri2);
                            int i3 = bitmapOptions2.outWidth;
                            int i4 = bitmapOptions2.outHeight;
                            double d2 = i3 / i4;
                            return i3 > i4 ? EaseImageUtils.decodeScaleImage(EaseChatRowImage.this.context, uri2, EaseChatRowImage.this.imageWidth, (int) (EaseChatRowImage.this.imageWidth / d2)) : EaseImageUtils.decodeScaleImage(EaseChatRowImage.this.context, uri2, (int) (EaseChatRowImage.this.imageHeight * d2), EaseChatRowImage.this.imageHeight);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Bitmap bitmap2) {
                if (bitmap2 != null) {
                    Bitmap checkBitmap = EaseChatRowImage.this.checkBitmap(bitmap2);
                    EMLog.d("img", "bitmap width = " + checkBitmap.getWidth() + " height = " + checkBitmap.getHeight());
                    EaseChatRowImage.this.imageView.setImageBitmap(checkBitmap);
                    EaseImageCache.getInstance().put(uri.toString(), checkBitmap);
                    if (EaseChatRowImage.this.itemClickListener != null) {
                        EaseChatRowImage.this.itemClickListener.onRefreshSelectLast(EaseChatRowImage.this.position);
                    }
                }
            }

            private Bitmap getCacheBitmap(Uri uri3) {
                String filePath = UriUtils.getFilePath(EaseChatRowImage.this.context, uri3);
                String str = EaseChatRow.TAG;
                EMLog.d(str, "fileUri = " + uri3);
                if (!IsStringUtil.isEmpty(filePath) && new File(filePath).exists()) {
                    BitmapFactory.Options bitmapOptions = ImageUtils.getBitmapOptions(filePath);
                    int i = bitmapOptions.outWidth;
                    int i2 = bitmapOptions.outHeight;
                    double d = i / i2;
                    return i > i2 ? EaseImageUtils.decodeScaleImage(filePath, EaseChatRowImage.this.imageWidth, (int) (EaseChatRowImage.this.imageWidth / d)) : EaseImageUtils.decodeScaleImage(filePath, (int) (EaseChatRowImage.this.imageHeight * d), EaseChatRowImage.this.imageHeight);
                } else if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        BitmapFactory.Options bitmapOptions2 = ImageUtils.getBitmapOptions(EaseChatRowImage.this.context, uri3);
                        int i3 = bitmapOptions2.outWidth;
                        int i4 = bitmapOptions2.outHeight;
                        double d2 = i3 / i4;
                        return i3 > i4 ? EaseImageUtils.decodeScaleImage(EaseChatRowImage.this.context, uri3, EaseChatRowImage.this.imageWidth, (int) (EaseChatRowImage.this.imageWidth / d2)) : EaseImageUtils.decodeScaleImage(EaseChatRowImage.this.context, uri3, (int) (EaseChatRowImage.this.imageHeight * d2), EaseChatRowImage.this.imageHeight);
                    } catch (IOException e) {
                        e.printStackTrace();
                        return null;
                    }
                } else {
                    return null;
                }
            }
        }.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap checkBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            double d = width / height;
            Log.e("TAG", "width = " + width + " height = " + height);
            int i = this.imageHeight;
            if (width > i || height > i) {
                if (width > height) {
                    int i2 = this.imageWidth;
                    return Bitmap.createScaledBitmap(bitmap, i2, (int) (i2 / d), true);
                }
                return Bitmap.createScaledBitmap(bitmap, (int) (i * d), i, true);
            } else if (width < 200 || height < 200) {
                if (width > height) {
                    int i3 = this.imageWidth;
                    return Bitmap.createScaledBitmap(bitmap, i3, (int) (i3 / d), true);
                }
                return Bitmap.createScaledBitmap(bitmap, (int) (i * d), i, true);
            } else {
                return bitmap;
            }
        }
        return bitmap;
    }
}