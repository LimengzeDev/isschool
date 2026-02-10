package com.example.is.utils.net;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.media.ThumbnailUtils;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.coremedia.iso.boxes.UserBox;
import com.example.is.R;
import com.example.is.utils.net.http.ISHttpUtils;
import com.xckj.base.Constant.ISConstant;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.RequestConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class RecordHttpMultipartPostUtil extends AsyncTask<String, Integer, String> {
    private static final String TAG = "HttpMultipartPost";
    private Context context;
    private List<String> filePathList;
    private Handler handler;
    private ProgressDialog pd;
    private int type;
    private String url;
    private String uuid;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... numArr) {
    }

    public RecordHttpMultipartPostUtil(Context context, List<String> list, String str, String str2, int i, Handler handler) {
        this.context = context;
        this.filePathList = list;
        this.url = str;
        this.uuid = str2;
        this.handler = handler;
        this.type = i;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        ProgressDialog progressDialog = new ProgressDialog(this.context);
        this.pd = progressDialog;
        progressDialog.setProgressStyle(1);
        this.pd.setMessage(this.context.getString(R.string.uploading));
        this.pd.setCancelable(false);
        this.pd.setCanceledOnTouchOutside(false);
        this.pd.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(String... strArr) {
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setConnectTimeout(60000);
        requestConfig.setReadTimeout(60000);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.filePathList.size(); i++) {
            File file = new File(this.filePathList.get(i));
            arrayList.add(new KeyValue("file", file));
            if (this.type == 0) {
                arrayList.add(new KeyValue("img", bitmap2File(getVideoThumb2(this.filePathList.get(i)), "abc_img")));
            }
            arrayList.add(new KeyValue("localurl", file.getAbsolutePath()));
            arrayList.add(new KeyValue(UserBox.TYPE, this.uuid));
        }
        final long fileLenght = getFileLenght();
        final String fileSize = getFileSize();
        ISHttpUtils.upload(this.url, null, arrayList, new CommonHttpCallback<String>() { // from class: com.example.is.utils.net.RecordHttpMultipartPostUtil.1
            public void onSuccess(String str) {
                Message message = new Message();
                message.what = 1011;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                arrayList2.add(Long.valueOf(fileLenght));
                arrayList2.add(fileSize);
                message.obj = arrayList2;
                message.arg1 = RecordHttpMultipartPostUtil.this.type;
                RecordHttpMultipartPostUtil.this.handler.sendMessage(message);
            }

            public void onFail(String str, String str2) {
                RecordHttpMultipartPostUtil.this.handler.sendEmptyMessage(1012);
            }

            public void onFail(int i2, String str) {
                RecordHttpMultipartPostUtil.this.handler.sendEmptyMessage(1012);
            }

            public void onFinish() {
                if (RecordHttpMultipartPostUtil.this.context == null || !RecordHttpMultipartPostUtil.this.pd.isShowing()) {
                    return;
                }
                RecordHttpMultipartPostUtil.this.pd.dismiss();
            }

            public void onProgress(double d) {
                if (RecordHttpMultipartPostUtil.this.pd == null || !RecordHttpMultipartPostUtil.this.pd.isShowing()) {
                    return;
                }
                RecordHttpMultipartPostUtil.this.pd.setProgress((int) (d * 100.0d));
            }

            public void onCancelled() {
                if (RecordHttpMultipartPostUtil.this.context == null || !RecordHttpMultipartPostUtil.this.pd.isShowing()) {
                    return;
                }
                RecordHttpMultipartPostUtil.this.pd.dismiss();
            }
        }, requestConfig);
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        Log.i(TAG, "onCancelled...");
    }

    private Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }

    private File bitmap2File(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image//" + str + ".jpg");
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                try {
                    fileOutputStream.flush();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return file;
            } catch (IOException unused) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.flush();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getFileSize() {
        long j;
        FileInputStream fileInputStream;
        File file = new File(this.filePathList.get(0));
        if (file.exists() && file.isFile()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                j = fileInputStream.available();
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream2 = fileInputStream;
                e.printStackTrace();
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                j = 0;
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                if (j == 0) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
            DecimalFormat decimalFormat2 = new DecimalFormat("#.00");
            if (j == 0) {
                return "0B";
            }
            if (j < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
                return decimalFormat2.format(j) + "B";
            } else if (j < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                return decimalFormat2.format(j / 1024.0d) + "KB";
            } else if (j < 1073741824) {
                return decimalFormat2.format(j / 1048576.0d) + "MB";
            } else {
                return decimalFormat2.format(j / 1.073741824E9d) + "GB";
            }
        }
        j = 0;
        DecimalFormat decimalFormat22 = new DecimalFormat("#.00");
        if (j == 0) {
        }
    }

    private long getFileLenght() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(this.filePathList.get(0));
            mediaPlayer.prepare();
            return mediaPlayer.getDuration() / 1000;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }
}