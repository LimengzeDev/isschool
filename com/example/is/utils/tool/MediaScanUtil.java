package com.example.is.utils.tool;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import java.io.File;

public class MediaScanUtil implements MediaScannerConnection.MediaScannerConnectionClient {
    private File file;
    private Context mContext;
    private MediaScannerConnection msc;

    public MediaScanUtil(Context context, File file) {
        this.mContext = context;
        this.file = file;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(this.mContext, this);
        this.msc = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        if (this.file.getAbsolutePath().contains("Android/data/")) {
            return;
        }
        ContentResolver contentResolver = this.mContext.getContentResolver();
        ContentValues contentValues = new ContentValues(5);
        contentValues.put("_display_name", this.file.getName());
        contentValues.put("_data", this.file.getAbsolutePath());
        contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
        contentValues.put("_size", Long.valueOf(this.file.length()));
        contentValues.put("mime_type", "image/*");
        contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        MediaScannerConnection.scanFile(this.mContext, new String[]{this.file.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.example.is.utils.tool.MediaScanUtil.1
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str, Uri uri) {
                Log.e("cjqlog", "onScanCompleted ");
            }
        });
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.msc.disconnect();
    }
}