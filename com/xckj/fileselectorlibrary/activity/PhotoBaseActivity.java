package com.xckj.fileselectorlibrary.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import com.vivo.push.util.VivoPushException;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.MediaScanner;
import com.xckj.fileselectorlibrary.utils.photoSelect.PhotoUtils;
import java.util.ArrayList;

public abstract class PhotoBaseActivity extends BaseActivitySimple {
    protected static String mPhotoTargetFolder;
    private MediaScanner mMediaScanner;
    private Uri mTakePhotoUri;
    protected int mScreenWidth = 720;
    protected int mScreenHeight = 1280;
    protected Handler mFinishHanlder = new Handler() { // from class: com.xckj.fileselectorlibrary.activity.PhotoBaseActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            PhotoBaseActivity.this.finishPhotoSelectPage();
        }
    };

    protected abstract void takeResult(PhotoInfo photoInfo);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        this.mMediaScanner = new MediaScanner(this);
        this.mScreenWidth = getWindowManager().getDefaultDisplay().getWidth();
        this.mScreenHeight = getWindowManager().getDefaultDisplay().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        System.gc();
        super.onDestroy();
        this.mMediaScanner.unScanFile();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void toast(String str) {
        Toast.makeText((Context) this, (CharSequence) str, 0).show();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        if (i == 1001) {
            if (i2 != -1) {
                toast(getString(R.string.take_photo_fail));
                resultData(null);
                finish();
            } else if (i2 == -1 && (uri = this.mTakePhotoUri) != null) {
                String path = uri.getPath();
                PhotoInfo photoInfo = new PhotoInfo();
                photoInfo.setPhotoId(PhotoUtils.getRandom(VivoPushException.REASON_CODE_ACCESS, 99999));
                photoInfo.setPhotoPath(path);
                updateGallery(path);
                takeResult(photoInfo);
            } else {
                toast(getString(R.string.take_photo_fail));
                resultData(null);
                finish();
            }
        }
    }

    private void updateGallery(String str) {
        this.mMediaScanner.scanFile(str, "image/jpeg");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resultData(ArrayList<PhotoInfo> arrayList) {
        FileSelect.OnHanlderResultCallback callback = FileSelect.getCallback();
        int requestCode = FileSelect.getRequestCode();
        if (callback != null) {
            if (arrayList != null && arrayList.size() > 0) {
                callback.onHanlderSuccess(requestCode, arrayList);
            } else {
                callback.onHanlderFailure(requestCode, getString(R.string.photo_list_empty));
            }
        }
        finishPhotoSelectPage();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resultFailure(String str, boolean z) {
        FileSelect.OnHanlderResultCallback callback = FileSelect.getCallback();
        int requestCode = FileSelect.getRequestCode();
        if (callback != null) {
            callback.onHanlderFailure(requestCode, str);
        }
        if (z) {
            this.mFinishHanlder.sendEmptyMessageDelayed(0, 500L);
        } else {
            finishPhotoSelectPage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishPhotoSelectPage() {
        ActivityController.finishSingleActivityByClass(PhotoSelectActivity.class);
        ActivityController.finishSingleActivityByClass(PhotoPreviewActivity.class);
    }
}