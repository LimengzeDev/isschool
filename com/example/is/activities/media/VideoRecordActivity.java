package com.example.is.activities.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Chronometer;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.util.l;
import com.company.NetSDK.FinalVar;
import com.example.is.R;
import com.example.is.utils.media.VideoUtils;
import com.example.is.utils.net.RecordHttpMultipartPostUtil;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class VideoRecordActivity extends BaseActivitySimple implements View.OnClickListener {
    public static final int CONTROL_CODE = 1;
    private static final String INTENT_KEY_CALLBACK = "callback";
    private static final String INTENT_KEY_UUID = "uuid";
    private static final String TAG = "CustomRecordActivity";
    private String currentVideoFilePath;
    private boolean isPause;
    private boolean isRecording;
    private Camera mCamera;
    private ImageView mPauseRecord;
    private ImageView mRecordControl;
    private Chronometer mRecordTime;
    private SurfaceHolder mSurfaceHolder;
    private MediaRecorder mediaRecorder;
    private String uploadInterface;
    private String uuid;
    private long mPauseTime = 0;
    private String saveVideoPath = "";
    private Handler mHandler = new MyHandler(this);
    private MediaRecorder.OnErrorListener OnErrorListener = new MediaRecorder.OnErrorListener() { // from class: com.example.is.activities.media.VideoRecordActivity.1
        @Override // android.media.MediaRecorder.OnErrorListener
        public void onError(MediaRecorder mediaRecorder, int i, int i2) {
            if (mediaRecorder != null) {
                try {
                    mediaRecorder.reset();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };
    private SurfaceHolder.Callback mCallBack = new SurfaceHolder.Callback() { // from class: com.example.is.activities.media.VideoRecordActivity.4
        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            VideoRecordActivity.this.initCamera();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            VideoRecordActivity.this.stopCamera();
        }
    };

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class MyHandler extends Handler {
        private final WeakReference<VideoRecordActivity> mActivity;

        MyHandler(VideoRecordActivity videoRecordActivity) {
            this.mActivity = new WeakReference<>(videoRecordActivity);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, com.example.is.activities.media.VideoRecordActivity] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RecordHttpMultipartPostUtil recordHttpMultipartPostUtil;
            System.out.println(message);
            if (this.mActivity.get() == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                this.mActivity.get().mRecordControl.setEnabled(true);
                return;
            }
            switch (i) {
                case 1010:
                    File file = new File(VideoRecordActivity.this.currentVideoFilePath);
                    if (VideoRecordActivity.this.currentVideoFilePath != null && file.exists() && file.isFile()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(VideoRecordActivity.this.currentVideoFilePath);
                        if (VideoRecordActivity.this.uploadInterface == null || VideoRecordActivity.this.uploadInterface.equals("")) {
                            BaseActivitySimple baseActivitySimple = VideoRecordActivity.this;
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(baseActivitySimple, arrayList, ISConstant.HTML5_ISLEARN_PREFIX + VideoRecordActivity.this.getString(R.string.islearn_upload), VideoRecordActivity.this.uuid, 0, VideoRecordActivity.this.mHandler);
                        } else {
                            ?? r3 = VideoRecordActivity.this;
                            recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(r3, arrayList, ((VideoRecordActivity) r3).uploadInterface, VideoRecordActivity.this.uuid, 0, VideoRecordActivity.this.mHandler);
                        }
                        recordHttpMultipartPostUtil.execute(new String[0]);
                        return;
                    }
                    return;
                case 1011:
                    Intent intent = new Intent();
                    intent.putExtra(l.c, (ArrayList) message.obj);
                    intent.putExtra(e.p, 0);
                    VideoRecordActivity.this.setResult(-1, intent);
                    VideoRecordActivity.this.finish();
                    return;
                case 1012:
                    VideoRecordActivity.this.finish();
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0 || (Build.VERSION.SDK_INT <= 30 && ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") != 0)) {
            PermissionDialog.showPermissionDialog(this, getString(2131821564), new AnonymousClass2(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoRecordActivity.3
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    VideoRecordActivity.this.finish();
                }
            });
        }
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_video_record);
        NaviBarUtil.initSystemBar(this);
        if (bundle != null) {
            this.uuid = bundle.getString("uuid");
            this.uploadInterface = bundle.getString(INTENT_KEY_CALLBACK);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.uuid = intent.getStringExtra("uuid");
                this.uploadInterface = intent.getStringExtra(INTENT_KEY_CALLBACK);
            } else {
                ToastUtil.showToast(this, (int) R.string.record_no_uuid);
                finish();
            }
        }
        String str = this.uuid;
        if (str == null || str.equals("")) {
            showToastMsg(R.string.please_login_first);
            finish();
        }
        initView();
    }

    /* renamed from: com.example.is.activities.media.VideoRecordActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass2 implements ISAlertDialog.OnClickListener {
        AnonymousClass2() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request with = AndPermission.with(VideoRecordActivity.this);
            if (Build.VERSION.SDK_INT >= 30) {
                with.permission(new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"});
            } else {
                with.permission(new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"});
            }
            with.onGranted(new Action() { // from class: com.example.is.activities.media.VideoRecordActivity.2.2
                public void onAction(List<String> list) {
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.media.VideoRecordActivity.2.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(VideoRecordActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(VideoRecordActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(VideoRecordActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131820695);
                        iSAlertDialog2.setMessage(VideoRecordActivity.this.getString(2131821564));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoRecordActivity.2.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoRecordActivity.2.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                permissionSetting.cancel();
                                VideoRecordActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ISAlertDialog iSAlertDialog3 = new ISAlertDialog(VideoRecordActivity.this, 2131886361);
                    iSAlertDialog3.setTitle(2131820695);
                    iSAlertDialog3.setMessage(VideoRecordActivity.this.getString(2131821564));
                    iSAlertDialog3.setCancelable(false);
                    iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoRecordActivity.2.1.3
                        public void OnClick(ISAlertDialog iSAlertDialog4, View view2) {
                            iSAlertDialog4.dismiss();
                            VideoRecordActivity.this.finish();
                        }
                    });
                    iSAlertDialog3.show();
                }
            }).start();
        }
    }

    private void initView() {
        this.mRecordControl = (ImageView) findViewById(R.id.record_control);
        this.mRecordTime = (Chronometer) findViewById(R.id.record_time);
        this.mPauseRecord = (ImageView) findViewById(R.id.record_pause);
        this.mRecordControl.setOnClickListener(this);
        this.mPauseRecord.setOnClickListener(this);
        this.mPauseRecord.setEnabled(false);
        SurfaceHolder holder = ((SurfaceView) findViewById(R.id.record_surfaceView)).getHolder();
        this.mSurfaceHolder = holder;
        holder.setType(3);
        this.mSurfaceHolder.setFixedSize(320, FinalVar.EVENT_IVS_TRAFFIC_MANUALSNAP);
        this.mSurfaceHolder.setKeepScreenOn(true);
        this.mSurfaceHolder.addCallback(this.mCallBack);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("uuid", BaseStringUtil.getUnNullString(this.uuid));
        bundle.putString(INTENT_KEY_CALLBACK, BaseStringUtil.getUnNullString(this.uploadInterface));
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCamera() {
        if (this.mCamera != null) {
            stopCamera();
        }
        Camera open = Camera.open(0);
        this.mCamera = open;
        if (open == null) {
            showToastMsg(2131821517);
            return;
        }
        try {
            open.setPreviewDisplay(this.mSurfaceHolder);
            setCameraParams();
            this.mCamera.startPreview();
        } catch (IOException e) {
            Log.d(TAG, "Error starting camera preview: " + e.getMessage());
        }
    }

    private void setCameraParams() {
        Camera camera = this.mCamera;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (getResources().getConfiguration().orientation != 2) {
                parameters.set("orientation", "portrait");
                this.mCamera.setDisplayOrientation(90);
            } else {
                parameters.set("orientation", "landscape");
                this.mCamera.setDisplayOrientation(0);
            }
            parameters.setFocusMode("continuous-video");
            parameters.setRecordingHint(true);
            if (parameters.isVideoStabilizationSupported()) {
                parameters.setVideoStabilization(true);
            }
            this.mCamera.setParameters(parameters);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopCamera() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.setPreviewCallback(null);
            this.mCamera.stopPreview();
            this.mCamera.release();
            this.mCamera = null;
        }
    }

    public void startRecord() {
        initCamera();
        this.mCamera.unlock();
        setConfigRecord();
        try {
            this.mediaRecorder.prepare();
            this.mediaRecorder.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.isRecording = true;
        if (this.mPauseTime != 0) {
            this.mRecordTime.setBase(SystemClock.elapsedRealtime() - (this.mPauseTime - this.mRecordTime.getBase()));
        } else {
            this.mRecordTime.setBase(SystemClock.elapsedRealtime());
        }
        this.mRecordTime.start();
    }

    public void stopRecord() {
        MediaRecorder mediaRecorder;
        if (!this.isRecording || (mediaRecorder = this.mediaRecorder) == null) {
            return;
        }
        mediaRecorder.setOnErrorListener(null);
        this.mediaRecorder.setPreviewDisplay(null);
        this.mediaRecorder.stop();
        this.mediaRecorder.reset();
        this.mediaRecorder.release();
        this.mediaRecorder = null;
        this.mRecordTime.stop();
        this.isRecording = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.record_control /* 2131362629 */:
                if (this.isPause) {
                    this.mHandler.sendEmptyMessage(1010);
                    return;
                } else if (!this.isRecording) {
                    startRecord();
                    this.mRecordControl.setImageResource(R.drawable.recordvideo_stop);
                    this.mRecordControl.setEnabled(false);
                    this.mHandler.sendEmptyMessageDelayed(1, 1000L);
                    this.mPauseRecord.setEnabled(true);
                    return;
                } else {
                    this.mRecordControl.setImageResource(R.drawable.recordvideo_start);
                    this.mPauseRecord.setEnabled(false);
                    stopRecord();
                    this.mCamera.lock();
                    stopCamera();
                    this.mRecordTime.stop();
                    this.mPauseTime = 0L;
                    new Thread(new Runnable() { // from class: com.example.is.activities.media.VideoRecordActivity.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (!VideoRecordActivity.this.saveVideoPath.equals("")) {
                                    String[] strArr = {VideoRecordActivity.this.saveVideoPath, VideoRecordActivity.this.currentVideoFilePath};
                                    BaseActivitySimple baseActivitySimple = VideoRecordActivity.this;
                                    VideoUtils.appendVideo(baseActivitySimple, VideoRecordActivity.getSDPath(VideoRecordActivity.this) + "append.mp4", strArr);
                                    File file = new File(VideoRecordActivity.this.saveVideoPath);
                                    File file2 = new File(VideoRecordActivity.getSDPath(VideoRecordActivity.this) + "append.mp4");
                                    file2.renameTo(file);
                                    if (file.exists()) {
                                        file2.delete();
                                        new File(VideoRecordActivity.this.currentVideoFilePath).delete();
                                    }
                                }
                                VideoRecordActivity.this.mHandler.sendEmptyMessage(1010);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }).start();
                    return;
                }
            case R.id.record_pause /* 2131362630 */:
                if (this.isRecording) {
                    this.mPauseRecord.setImageResource(R.drawable.control_play);
                    this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.example.is.activities.media.VideoRecordActivity.6
                        @Override // android.hardware.Camera.AutoFocusCallback
                        public void onAutoFocus(boolean z, Camera camera) {
                            if (z) {
                                VideoRecordActivity.this.mCamera.cancelAutoFocus();
                            }
                        }
                    });
                    stopRecord();
                    this.mRecordTime.stop();
                    this.isPause = true;
                    if (this.saveVideoPath.equals("")) {
                        this.saveVideoPath = this.currentVideoFilePath;
                        return;
                    } else {
                        new Thread(new Runnable() { // from class: com.example.is.activities.media.VideoRecordActivity.7
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String[] strArr = {VideoRecordActivity.this.saveVideoPath, VideoRecordActivity.this.currentVideoFilePath};
                                    BaseActivitySimple baseActivitySimple = VideoRecordActivity.this;
                                    VideoUtils.appendVideo(baseActivitySimple, VideoRecordActivity.getSDPath(VideoRecordActivity.this.getApplicationContext()) + "append.mp4", strArr);
                                    File file = new File(VideoRecordActivity.this.saveVideoPath);
                                    File file2 = new File(VideoRecordActivity.getSDPath(VideoRecordActivity.this.getApplicationContext()) + "append.mp4");
                                    file2.renameTo(file);
                                    if (file.exists()) {
                                        file2.delete();
                                        new File(VideoRecordActivity.this.currentVideoFilePath).delete();
                                    }
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }).start();
                        return;
                    }
                }
                this.mPauseRecord.setImageResource(R.drawable.control_pause);
                if (this.mPauseTime != 0) {
                    this.mRecordTime.setBase(SystemClock.elapsedRealtime() - (this.mPauseTime - this.mRecordTime.getBase()));
                } else {
                    this.mRecordTime.setBase(SystemClock.elapsedRealtime());
                }
                this.mRecordTime.start();
                startRecord();
                this.isPause = false;
                return;
            case 2131362903:
                finish();
                return;
            default:
                return;
        }
    }

    public static String getSDPath(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            ToastUtil.showToast(context, (int) R.string.empty_sdcard);
        }
        String str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/video/";
        File file = new File(str);
        try {
            if (!file.exists()) {
                file.mkdir();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    private void setConfigRecord() {
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.mediaRecorder = mediaRecorder;
        mediaRecorder.reset();
        this.mediaRecorder.setCamera(this.mCamera);
        this.mediaRecorder.setOnErrorListener(this.OnErrorListener);
        this.mediaRecorder.setPreviewDisplay(this.mSurfaceHolder.getSurface());
        this.mediaRecorder.setAudioSource(1);
        this.mediaRecorder.setVideoSource(1);
        this.mediaRecorder.setOutputFormat(0);
        this.mediaRecorder.setAudioEncoder(3);
        this.mediaRecorder.setVideoEncoder(2);
        CamcorderProfile camcorderProfile = CamcorderProfile.get(4);
        this.mediaRecorder.setAudioEncodingBitRate(44100);
        if (camcorderProfile.videoBitRate > 2097152) {
            this.mediaRecorder.setVideoEncodingBitRate(2097152);
        } else {
            this.mediaRecorder.setVideoEncodingBitRate(1048576);
        }
        this.mediaRecorder.setVideoFrameRate(camcorderProfile.videoFrameRate);
        this.mediaRecorder.setOrientationHint(90);
        this.mediaRecorder.setVideoSize(352, FinalVar.EVENT_IVS_TRAFFIC_TOLLGATE);
        String str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/video/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = str + getVideoName();
        this.currentVideoFilePath = str2;
        this.mediaRecorder.setOutputFile(str2);
    }

    private String getVideoName() {
        int nextInt = new Random().nextInt(100000);
        String format = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
        return format + String.valueOf(nextInt) + ".mp4";
    }

    public static void startActivity(Activity activity, String str, String str2, int i) {
        Intent intent = new Intent(activity, VideoRecordActivity.class);
        intent.putExtra(INTENT_KEY_CALLBACK, str2);
        intent.putExtra("uuid", str);
        activity.startActivityForResult(intent, i);
    }
}