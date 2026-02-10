package com.xckj.base.activities;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.R;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.camera.CameraManager;
import com.xckj.base.Utils.camera.CameraProgressBar;
import com.xckj.base.Utils.camera.CameraView;
import com.xckj.base.Utils.camera.MediaPlayerManager;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.Observable;
import rx.Subscriber;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;

public class CameraActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final int MAX_RECORD_TIME = 10000;
    private static final int MIN_RECORD_TIME = 1000;
    private static final int PLUSH_PROGRESS = 100;
    public static final int TAKE_PHOTO = 0;
    public static final int TAKE_PHOTO_AND_VIDEO = 1;
    public static final int TAKE_VIDEO = 2;
    private CameraManager cameraManager;
    private int cameraType;
    private int fileType;
    private TextView hintText;
    private String imagePath;
    private boolean isFront;
    private boolean isPhotoTakingState;
    private boolean isRecording;
    private boolean isSupportRecord;
    private ImageView iv_choice;
    private ImageView iv_close;
    private ImageView iv_facing;
    private CameraView mCameraView;
    private Context mContext;
    private CameraProgressBar mProgressbar;
    private TextureView mTextureView;
    private MediaPlayerManager playerManager;
    private Subscription progressSubscription;
    private int recordSecond;
    private String recorderPath;
    private RelativeLayout rl_camera;
    private Subscription takePhotoSubscription;
    private TextView tv_flash;
    private TextureView.SurfaceTextureListener listener = new TextureView.SurfaceTextureListener() { // from class: com.xckj.base.activities.CameraActivity.5
        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.xckj.base.activities.CameraActivity] */
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            if (CameraActivity.this.recorderPath != null) {
                CameraActivity.this.iv_choice.setVisibility(0);
                CameraActivity.this.setTakeButtonShow(false);
                CameraActivity.this.playerManager.playMedia(new Surface(surfaceTexture), CameraActivity.this.recorderPath);
                return;
            }
            CameraActivity.this.setTakeButtonShow(true);
            CameraActivity.this.iv_choice.setVisibility(8);
            if (CameraActivity.this.cameraManager.openCamera(surfaceTexture, i, i2)) {
                return;
            }
            ?? r3 = CameraActivity.this;
            ToastUtil.showToast((Context) r3, r3.getString(R.string.permission_no_camera));
            CameraActivity.this.finish();
        }
    };
    private Camera.PictureCallback callback = new Camera.PictureCallback() { // from class: com.xckj.base.activities.CameraActivity.6
        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(final byte[] bArr, Camera camera) {
            CameraActivity.this.setTakeButtonShow(false);
            CameraActivity.this.takePhotoSubscription = Observable.create(new Observable.OnSubscribe<Boolean>() { // from class: com.xckj.base.activities.CameraActivity.6.2
                @Override // rx.functions.Action1
                public void call(Subscriber<? super Boolean> subscriber) {
                    if (subscriber.isUnsubscribed()) {
                        return;
                    }
                    String uploadPhotoFile = FileUtils.getUploadPhotoFile(CameraActivity.this.mContext);
                    CameraActivity.this.isPhotoTakingState = FileUtils.savePhoto(uploadPhotoFile, bArr, CameraActivity.this.cameraManager.isCameraFrontFacing());
                    CameraActivity.this.fileType = 1;
                    CameraActivity.this.imagePath = uploadPhotoFile;
                    subscriber.onNext(Boolean.valueOf(CameraActivity.this.isPhotoTakingState));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Subscriber) new Subscriber<Boolean>() { // from class: com.xckj.base.activities.CameraActivity.6.1
                @Override // rx.Observer
                public void onCompleted() {
                }

                @Override // rx.Observer
                public void onError(Throwable th) {
                }

                @Override // rx.Observer
                public void onNext(Boolean bool) {
                    if (bool == null || !bool.booleanValue()) {
                        CameraActivity.this.setTakeButtonShow(true);
                        return;
                    }
                    CameraActivity.this.iv_choice.setVisibility(0);
                    CameraActivity.this.cameraManager.closeCamera();
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mContext = this;
        requestWindowFeature(1);
        setContentView(R.layout.activity_camera);
        if (ContextCompat.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE) != 0 || ContextCompat.checkSelfPermission(this, Permission.CAMERA) != 0 || ContextCompat.checkSelfPermission(this, Permission.RECORD_AUDIO) != 0) {
            PermissionDialog.showPermissionDialog((Activity) this, getString(R.string.permission_open_camera), (ISAlertDialog.OnClickListener) new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.activities.CameraActivity.2
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    CameraActivity.this.finish();
                }
            });
        }
        if (bundle != null) {
            this.cameraType = bundle.getInt(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, 1);
            this.isFront = bundle.getBoolean(ISKeyConstant.CAMERA_IS_FRONT, false);
        } else {
            this.cameraType = getIntent().getIntExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, 1);
            this.isFront = getIntent().getBooleanExtra(ISKeyConstant.CAMERA_IS_FRONT, false);
        }
        initView();
        initDatas();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xckj.base.activities.CameraActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with((Activity) CameraActivity.this).permission(Permission.WRITE_EXTERNAL_STORAGE, Permission.CAMERA, Permission.RECORD_AUDIO).onGranted(new Action() { // from class: com.xckj.base.activities.CameraActivity.1.2
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                }
            }).onDenied(new Action() { // from class: com.xckj.base.activities.CameraActivity.1.1
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission((Activity) CameraActivity.this, Permission.WRITE_EXTERNAL_STORAGE, Permission.RECORD_AUDIO, Permission.CAMERA)) {
                        if (CameraActivity.this.isFinishing()) {
                            return;
                        }
                        final SettingService permissionSetting = AndPermission.permissionSetting((Activity) CameraActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(CameraActivity.this, R.style.ISDialogTheme);
                        iSAlertDialog2.setTitle(R.string.toast_tishi);
                        iSAlertDialog2.setMessage(CameraActivity.this.getString(R.string.permission_no_take_video));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.activities.CameraActivity.1.1.1
                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setPositiveButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.activities.CameraActivity.1.1.2
                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                permissionSetting.cancel();
                                CameraActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast((Context) CameraActivity.this, R.string.permission_no_take_video);
                    CameraActivity.this.finish();
                }
            }).start();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, this.cameraType);
        bundle.putBoolean(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, this.isFront);
        super.onSaveInstanceState(bundle);
    }

    private void initView() {
        this.mTextureView = (TextureView) findViewById(R.id.mTextureView);
        this.mCameraView = (CameraView) findViewById(R.id.mCameraView);
        this.mProgressbar = (CameraProgressBar) findViewById(R.id.mProgressbar);
        this.hintText = (TextView) findViewById(R.id.hint_text);
        this.rl_camera = (RelativeLayout) findViewById(R.id.rl_camera);
        ImageView imageView = (ImageView) findViewById(R.id.iv_close);
        this.iv_close = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_choice);
        this.iv_choice = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) findViewById(R.id.iv_facing);
        this.iv_facing = imageView3;
        imageView3.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tv_flash);
        this.tv_flash = textView;
        textView.setOnClickListener(this);
        int i = this.cameraType;
        if (i == 0) {
            this.hintText.setText(getString(R.string.talk_photo));
        } else if (i == 2) {
            this.hintText.setText(getString(R.string.talk_video));
        } else {
            this.hintText.setText(getString(R.string.talk_photo_and_video));
        }
    }

    protected void initDatas() {
        this.cameraManager = CameraManager.getInstance(getApplication(), this.isFront ? 1 : 0);
        this.playerManager = MediaPlayerManager.getInstance(getApplication());
        this.cameraManager.setCameraType(this.isSupportRecord ? 1 : 0);
        int i = 0;
        this.tv_flash.setVisibility(this.cameraManager.isSupportFlashCamera() ? 0 : 8);
        setCameraFlashState();
        this.iv_facing.setVisibility(this.cameraManager.isSupportFrontCamera() ? 0 : 8);
        RelativeLayout relativeLayout = this.rl_camera;
        if (!this.cameraManager.isSupportFlashCamera() && !this.cameraManager.isSupportFrontCamera()) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        this.mProgressbar.setMaxProgress(100);
        this.mProgressbar.setOnProgressTouchListener(new CameraProgressBar.OnProgressTouchListener() { // from class: com.xckj.base.activities.CameraActivity.3
            @Override // com.xckj.base.Utils.camera.CameraProgressBar.OnProgressTouchListener
            public void onZoom(boolean z) {
            }

            @Override // com.xckj.base.Utils.camera.CameraProgressBar.OnProgressTouchListener
            public void onClick(CameraProgressBar cameraProgressBar) {
                if (CameraActivity.this.cameraType == 1 || CameraActivity.this.cameraType == 0) {
                    CameraActivity.this.cameraManager.takePhoto(CameraActivity.this.callback);
                }
            }

            @Override // com.xckj.base.Utils.camera.CameraProgressBar.OnProgressTouchListener
            public void onLongClick(CameraProgressBar cameraProgressBar) {
                if (CameraActivity.this.cameraType == 1 || CameraActivity.this.cameraType == 2) {
                    CameraActivity.this.isSupportRecord = true;
                    CameraActivity.this.cameraManager.setCameraType(1);
                    CameraActivity.this.rl_camera.setVisibility(8);
                    CameraActivity cameraActivity = CameraActivity.this;
                    cameraActivity.recorderPath = FileUtils.getUploadVideoFile(cameraActivity.mContext);
                    CameraActivity.this.cameraManager.startMediaRecord(CameraActivity.this.recorderPath);
                    CameraActivity.this.isRecording = true;
                    CameraActivity.this.progressSubscription = Observable.interval(500L, 100L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).take(100).subscribe((Subscriber<? super Long>) new Subscriber<Long>() { // from class: com.xckj.base.activities.CameraActivity.3.1
                        @Override // rx.Observer
                        public void onError(Throwable th) {
                        }

                        @Override // rx.Observer
                        public void onCompleted() {
                            CameraActivity.this.stopRecorder(true);
                        }

                        @Override // rx.Observer
                        public void onNext(Long l) {
                            CameraActivity.this.mProgressbar.setProgress(CameraActivity.this.mProgressbar.getProgress() + 1);
                        }
                    });
                }
            }

            @Override // com.xckj.base.Utils.camera.CameraProgressBar.OnProgressTouchListener
            public void onLongClickUp(CameraProgressBar cameraProgressBar) {
                try {
                    CameraActivity.this.isSupportRecord = false;
                    CameraActivity.this.cameraManager.setCameraType(0);
                    CameraActivity.this.stopRecorder(true);
                    if (CameraActivity.this.progressSubscription != null) {
                        CameraActivity.this.progressSubscription.unsubscribe();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(CameraActivity.this, R.style.ISDialogTheme);
                    iSAlertDialog.setTitle(R.string.toast_tishi);
                    iSAlertDialog.setMessage(CameraActivity.this.getString(R.string.permission_no_take_video));
                    iSAlertDialog.setCancelable(false);
                    iSAlertDialog.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.activities.CameraActivity.3.2
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                            iSAlertDialog2.dismiss();
                            CameraActivity.this.finish();
                        }
                    });
                    iSAlertDialog.show();
                }
            }

            @Override // com.xckj.base.Utils.camera.CameraProgressBar.OnProgressTouchListener
            public void onPointerDown(float f, float f2) {
                if (CameraActivity.this.mTextureView != null) {
                    CameraActivity.this.mCameraView.setFoucsPoint(new PointF(f, f2));
                }
            }
        });
        this.mCameraView.setOnViewTouchListener(new CameraView.OnViewTouchListener() { // from class: com.xckj.base.activities.CameraActivity.4
            @Override // com.xckj.base.Utils.camera.CameraView.OnViewTouchListener
            public void handleZoom(boolean z) {
            }

            @Override // com.xckj.base.Utils.camera.CameraView.OnViewTouchListener
            public void handleFocus(float f, float f2) {
                CameraActivity.this.cameraManager.handleFocusMetering(f, f2);
            }
        });
    }

    private void setCameraFlashState() {
        int cameraFlash = this.cameraManager.getCameraFlash();
        if (cameraFlash == 0) {
            this.tv_flash.setSelected(true);
            this.tv_flash.setText(R.string.flash_auto);
        } else if (cameraFlash == 1) {
            this.tv_flash.setSelected(true);
            this.tv_flash.setText(R.string.flash_open);
        } else if (cameraFlash != 2) {
        } else {
            this.tv_flash.setSelected(false);
            this.tv_flash.setText(R.string.flash_close);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTakeButtonShow(boolean z) {
        int i = 8;
        if (z) {
            this.mProgressbar.setVisibility(0);
            this.hintText.setVisibility(0);
            this.iv_close.setImageResource(R.drawable.camera_back);
            this.rl_camera.setVisibility((this.cameraManager.isSupportFlashCamera() || this.cameraManager.isSupportFrontCamera()) ? 0 : 0);
            return;
        }
        this.mProgressbar.setVisibility(8);
        this.hintText.setVisibility(8);
        this.rl_camera.setVisibility(8);
        this.iv_close.setImageResource(R.drawable.camera_close);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecorder(boolean z) {
        TextureView textureView;
        this.isRecording = false;
        this.cameraManager.stopMediaRecord();
        this.recordSecond = this.mProgressbar.getProgress() * 100;
        this.mProgressbar.reset();
        if (this.recordSecond < 1000) {
            if (this.recorderPath != null) {
                FileUtils.delteFiles(new File(this.recorderPath));
                this.recorderPath = null;
                this.recordSecond = 0;
            }
            setTakeButtonShow(true);
        } else if (z && (textureView = this.mTextureView) != null && textureView.isAvailable()) {
            setTakeButtonShow(false);
            this.mProgressbar.setVisibility(8);
            this.hintText.setVisibility(8);
            this.iv_close.setImageResource(R.drawable.camera_close);
            this.iv_choice.setVisibility(0);
            this.cameraManager.closeCamera();
            this.playerManager.playMedia(new Surface(this.mTextureView.getSurfaceTexture()), this.recorderPath);
            this.fileType = 2;
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", this.recorderPath);
            contentValues.put("mime_type", "video/mp4");
            this.mContext.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        super.onResume();
        if (this.mTextureView.isAvailable()) {
            if (this.recorderPath != null) {
                this.iv_choice.setVisibility(0);
                setTakeButtonShow(false);
                this.playerManager.playMedia(new Surface(this.mTextureView.getSurfaceTexture()), this.recorderPath);
                return;
            }
            this.iv_choice.setVisibility(8);
            setTakeButtonShow(true);
            if (this.cameraManager.openCamera(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight())) {
                return;
            }
            ToastUtil.showToast((Context) this, getString(R.string.permission_no_camera));
            finish();
            return;
        }
        this.mTextureView.setSurfaceTextureListener(this.listener);
    }

    protected void onPause() {
        Subscription subscription = this.progressSubscription;
        if (subscription != null) {
            subscription.unsubscribe();
        }
        Subscription subscription2 = this.takePhotoSubscription;
        if (subscription2 != null) {
            subscription2.unsubscribe();
        }
        if (this.isRecording) {
            stopRecorder(false);
        }
        this.cameraManager.closeCamera();
        this.playerManager.stopMedia();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onDestroy() {
        this.mCameraView.removeOnZoomListener();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_close) {
            if (this.recorderPath != null) {
                FileUtils.delteFiles(new File(this.recorderPath));
                this.recorderPath = null;
                this.recordSecond = 0;
                this.playerManager.stopMedia();
                setTakeButtonShow(true);
                this.iv_choice.setVisibility(8);
                if (this.cameraManager.openCamera(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight())) {
                    return;
                }
                ToastUtil.showToast((Context) this, getString(R.string.permission_no_camera));
                finish();
            } else if (this.isPhotoTakingState) {
                if (this.imagePath != null) {
                    FileUtils.delteFiles(new File(this.imagePath));
                }
                this.isPhotoTakingState = false;
                this.iv_choice.setVisibility(8);
                setTakeButtonShow(true);
                if (!this.mTextureView.isAvailable() || this.cameraManager.openCamera(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight())) {
                    return;
                }
                ToastUtil.showToast((Context) this, getString(R.string.permission_no_camera));
                finish();
            } else {
                finish();
            }
        } else if (view.getId() == R.id.iv_choice) {
            Intent intent = new Intent();
            int i = this.fileType;
            if (i == 1) {
                intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_TYPE, i);
                intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_PATH, this.imagePath);
            } else if (i == 2) {
                intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_TYPE, i);
                intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_PATH, this.recorderPath);
                VideoInfo videoInfo = getVideoInfo(this.recorderPath);
                if (videoInfo != null) {
                    intent.putExtra(ISKeyConstant.CAMERA_FRAME_PIC_PATH, videoInfo.thumbPath);
                    intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_DURATION, videoInfo.duration);
                    intent.putExtra(ISKeyConstant.CAMERA_TAKE_FILE_SIZE, FileUtils.getFileSize(this.recorderPath));
                }
            }
            String stringExtra = getIntent().getStringExtra(ISKeyConstant.CAMERA_EXTRA);
            if (!IsStringUtil.isEmpty(stringExtra)) {
                intent.putExtra(ISKeyConstant.CAMERA_EXTRA, stringExtra);
            }
            setResult(-1, intent);
            finish();
        } else if (view.getId() == R.id.tv_flash) {
            this.cameraManager.changeCameraFlash(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight());
            setCameraFlashState();
        } else if (view.getId() == R.id.iv_facing) {
            this.cameraManager.changeCameraFacing(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight(), this.tv_flash);
        }
    }

    private VideoInfo getVideoInfo(String str) {
        ContentResolver contentResolver = getContentResolver();
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        Cursor query = contentResolver.query(uri, new String[]{"_id", "_data", "duration"}, "_data = '" + str + "'", null, null);
        if (query == null) {
            return null;
        }
        if (query.moveToFirst()) {
            VideoInfo videoInfo = new VideoInfo(this, null);
            videoInfo.duration = query.getInt(query.getColumnIndexOrThrow("duration"));
            videoInfo.thumbPath = getVideoThumb2(str);
            return videoInfo;
        }
        query.close();
        return null;
    }

    private String getVideoThumb2(String str) {
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 1);
        String str2 = System.currentTimeMillis() + ".jpg";
        try {
            File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + ISConstant.FILE_SAVE_PATH_IMAGE);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file.getAbsolutePath() + str2);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            createVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file.getAbsolutePath() + str2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void startActivity(Activity activity, int i) {
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        activity.startActivityForResult(intent, ISMsgConstant.INTENT_CAMERA_PHOTO_VIDEO);
    }

    public static void startActivity(Activity activity, int i, int i2) {
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        activity.startActivityForResult(intent, i2);
    }

    public static void startActivity(Fragment fragment, int i, int i2) {
        Intent intent = new Intent((Context) fragment.getActivity(), (Class<?>) CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        fragment.startActivityForResult(intent, i2);
    }

    public static void startActivity(Activity activity, int i, String str) {
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        intent.putExtra(ISKeyConstant.CAMERA_EXTRA, str);
        activity.startActivityForResult(intent, ISMsgConstant.INTENT_CAMERA_PHOTO_VIDEO);
    }

    public static void startActivity(Activity activity, int i, String str, int i2) {
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        intent.putExtra(ISKeyConstant.CAMERA_EXTRA, str);
        activity.startActivityForResult(intent, i2);
    }

    public static void startActivity(Activity activity, int i, String str, boolean z, int i2) {
        Intent intent = new Intent(activity, CameraActivity.class);
        intent.putExtra(ISKeyConstant.CAMERA_CAN_TAKE_VIDEO, i);
        intent.putExtra(ISKeyConstant.CAMERA_EXTRA, str);
        intent.putExtra(ISKeyConstant.CAMERA_IS_FRONT, z);
        activity.startActivityForResult(intent, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class VideoInfo {
        private int duration;
        private String thumbPath;

        private VideoInfo() {
        }

        /* synthetic */ VideoInfo(CameraActivity cameraActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}