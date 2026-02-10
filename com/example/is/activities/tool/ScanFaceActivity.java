package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cn.jpush.android.local.JPushConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.jsonbean.ScanFaceJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ScanFacePresenter;
import com.example.is.view.IScanFaceView;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.camera.CameraManager;
import com.xckj.base.Utils.camera.CameraView;
import com.xckj.base.Utils.camera.MediaPlayerManager;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

public class ScanFaceActivity extends BaseMVPActivity<IScanFaceView, ScanFacePresenter> implements View.OnClickListener, IScanFaceView {
    public static final String DOWNLOAD_PATH_IMAGE = Environment.getExternalStorageDirectory() + "/ispt/photo/";
    private static final String INTENT_KEY_TARGET_URL = "targetUrl";
    private String base64Str;
    private CameraManager cameraManager;
    private CameraView mCameraView;
    private TextureView mTextureView;
    private String navicolor;
    private MediaPlayerManager playerManager;
    private String schoolID;
    private String schoolIP;
    private TextView showResultText;
    private String targetUrl;
    private String userID;
    private boolean needDisposeImg = true;
    private TextureView.SurfaceTextureListener listener = new TextureView.SurfaceTextureListener() { // from class: com.example.is.activities.tool.ScanFaceActivity.3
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

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            if (!ScanFaceActivity.this.cameraManager.openCamera(surfaceTexture, i, i2)) {
                ToastUtil.showToast(ScanFaceActivity.this, 2131821555);
                ScanFaceActivity.this.finish();
            }
            ScanFaceActivity.this.addTimerTask(2000L, 2000L);
        }
    };
    private Camera.PreviewCallback previewCallback = new Camera.PreviewCallback() { // from class: com.example.is.activities.tool.ScanFaceActivity.4
        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] bArr, Camera camera) {
            if (ScanFaceActivity.this.needDisposeImg) {
                final Camera.Size previewSize = camera.getParameters().getPreviewSize();
                new Thread(new Runnable() { // from class: com.example.is.activities.tool.ScanFaceActivity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            YuvImage yuvImage = new YuvImage(bArr, 17, previewSize.width, previewSize.height, null);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            yuvImage.compressToJpeg(new Rect(0, 0, previewSize.width, previewSize.height), 80, byteArrayOutputStream);
                            Bitmap compressBitmap = CompressImageUtil.compressBitmap(BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size()), 307200, ScanFaceActivity.this.cameraManager.getCameraFacing());
                            ScanFaceActivity.this.base64Str = CompressImageUtil.bitmapToBase64(compressBitmap);
                            compressBitmap.recycle();
                            byteArrayOutputStream.close();
                            ScanFaceActivity.this.needDisposeImg = false;
                        } catch (Exception e) {
                            Log.e("Sys", "Error:" + e.getMessage());
                        }
                    }
                }).start();
            }
        }
    };
    Timer timer = new Timer();
    TimerTask task = null;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_scan_face);
        initDatas(bundle);
        initView();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView() {
        LinearLayout linearLayout = (LinearLayout) findViewById(2131362912);
        this.mTextureView = (TextureView) findViewById(R.id.capture_preview);
        this.mCameraView = findViewById(2131362483);
        this.showResultText = (TextView) findViewById(R.id.scan_face_show_text);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.ScanFaceActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ScanFaceActivity.this.finish();
            }
        });
        StatusBarUtil.initSystemBar(this, linearLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        ImageView imageView = (ImageView) findViewById(R.id.btn_change);
        imageView.setOnClickListener(this);
        imageView.setVisibility(this.cameraManager.isSupportFrontCamera() ? 0 : 8);
        this.mCameraView.setOnViewTouchListener(new CameraView.OnViewTouchListener() { // from class: com.example.is.activities.tool.ScanFaceActivity.2
            public void handleZoom(boolean z) {
            }

            public void handleFocus(float f, float f2) {
                ScanFaceActivity.this.cameraManager.handleFocusMetering(f, f2);
            }
        });
    }

    protected void initDatas(Bundle bundle) {
        if (bundle != null) {
            this.targetUrl = bundle.getString(INTENT_KEY_TARGET_URL);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.targetUrl = intent.getStringExtra(INTENT_KEY_TARGET_URL);
            } else {
                showToastMsg(R.string.toast_no_data);
                finish();
            }
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.cameraManager = CameraManager.getInstance(getApplication(), 1);
        this.playerManager = MediaPlayerManager.getInstance(getApplication());
        this.cameraManager.setCameraType(0);
        this.cameraManager.setPreviewCallback(this.previewCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super.onResume();
        if (this.mTextureView.isAvailable()) {
            if (this.cameraManager.openCamera(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight())) {
                return;
            }
            ToastUtil.showToast(this, 2131821555);
            finish();
            return;
        }
        this.mTextureView.setSurfaceTextureListener(this.listener);
    }

    protected void onPause() {
        this.cameraManager.closeCamera();
        this.playerManager.stopMedia();
        super.onPause();
    }

    protected void onDestroy() {
        this.mCameraView.removeOnZoomListener();
        this.timer.cancel();
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == 2131362949) {
            this.cameraManager.changeCameraFlash(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight());
        } else if (view.getId() == 2131361911) {
            this.cameraManager.changeCameraFacing(this.mTextureView.getSurfaceTexture(), this.mTextureView.getWidth(), this.mTextureView.getHeight(), (TextView) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTimerTask(long j, long j2) {
        if (this.timer != null) {
            TimerTask timerTask = this.task;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.example.is.activities.tool.ScanFaceActivity.5
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ScanFaceActivity.this.needDisposeImg = true;
                    ScanFaceActivity.this.sendRequest();
                }
            };
            this.task = timerTask2;
            this.timer.schedule(timerTask2, j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequest() {
        if (IsStringUtil.isEmpty(this.base64Str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        hashMap.put("appname", "isapp");
        hashMap.put("img_base64", this.base64Str);
        ((ScanFacePresenter) this.p).requestGetScanFace(this.schoolIP + getString(R.string.method_scan_face), hashMap);
    }

    /* renamed from: createPersenter */
    public ScanFacePresenter m173createPersenter() {
        return new ScanFacePresenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IScanFaceView
    public void getDataSucc(ScanFaceJsonBean scanFaceJsonBean) {
        if (scanFaceJsonBean == null || scanFaceJsonBean.getList() == null || scanFaceJsonBean.getList().size() <= 0) {
            this.showResultText.setText(R.string.scan_face_no_face);
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<ScanFaceJsonBean.FaceListBean> it = scanFaceJsonBean.getList().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getUser_name());
            sb.append(", ");
        }
        this.showResultText.setText(sb.toString().substring(0, sb.length() - 2));
        if (IsStringUtil.isEmpty(this.targetUrl)) {
            return;
        }
        if (!this.targetUrl.startsWith(JPushConstants.HTTP_PRE)) {
            this.targetUrl = this.schoolIP + this.targetUrl;
        }
        finish();
        ISFirstWebviewActivity.startActivityWithUrl(this, this.targetUrl, "", null);
    }

    @Override // com.example.is.view.IScanFaceView
    public void getDataFailed() {
        this.showResultText.setText(R.string.scan_face_no_face);
    }

    public static void startMyActivity(Context context, String str) {
        Intent intent = new Intent(context, ScanFaceActivity.class);
        intent.putExtra(INTENT_KEY_TARGET_URL, str);
        context.startActivity(intent);
    }
}