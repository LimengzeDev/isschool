package com.example.is.activities.myis;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.content.ContextCompat;
import com.company.NetSDK.FinalVar;
import com.example.is.R;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.IOException;
import java.util.List;

public class CertificateCameraActivity extends BaseActivitySimple implements View.OnClickListener {
    private Camera camera;
    private ImageButton ib_back;
    private ImageButton ib_determine;
    private ImageButton ib_flash;
    private ImageButton ib_getpic;
    private PopupWindow imagepop;
    private ImageView kuang_tv;
    private Bitmap popBitmap;
    private SurfaceView surfaceView;
    private Camera.Parameters parameters = null;
    private Bundle bundle = null;
    private int IS_TOOK = 0;
    private Camera.AutoFocusCallback autoFocusCallback = new Camera.AutoFocusCallback() { // from class: com.example.is.activities.myis.CertificateCameraActivity.3
        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                CertificateCameraActivity.this.camera.cancelAutoFocus();
            }
        }
    };
    private int mOrientation = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821564), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    CertificateCameraActivity.this.finish();
                }
            });
        }
        requestWindowFeature(1);
        setContentView(R.layout.certificate_camera);
        initdata();
        this.surfaceView.getHolder().setKeepScreenOn(true);
        this.surfaceView.getHolder().addCallback(new SurfaceCallback(this, null));
        setSurfaceTouch(true);
    }

    /* renamed from: com.example.is.activities.myis.CertificateCameraActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(CertificateCameraActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.activities.myis.CertificateCameraActivity.1.2
                public void onAction(List<String> list) {
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.myis.CertificateCameraActivity.1.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(CertificateCameraActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(CertificateCameraActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(CertificateCameraActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131822020);
                        iSAlertDialog2.setMessage(CertificateCameraActivity.this.getString(2131821564));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity.1.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity.1.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                                CertificateCameraActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast(CertificateCameraActivity.this, 2131821564);
                    CertificateCameraActivity.this.finish();
                }
            }).start();
        }
    }

    private void setSurfaceTouch(boolean z) {
        if (z) {
            this.surfaceView.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CertificateCameraActivity.this.m80lambda$setSurfaceTouch$0$comexampleisactivitiesmyisCertificateCameraActivity(view, motionEvent);
                }
            });
        } else {
            this.surfaceView.setOnTouchListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setSurfaceTouch$0$com-example-is-activities-myis-CertificateCameraActivity  reason: not valid java name */
    public /* synthetic */ boolean m80lambda$setSurfaceTouch$0$comexampleisactivitiesmyisCertificateCameraActivity(View view, MotionEvent motionEvent) {
        Camera camera = this.camera;
        if (camera != null) {
            camera.autoFocus(this.autoFocusCallback);
            return false;
        }
        return false;
    }

    public void onConfigurationChanged(Configuration configuration) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.kuang_tv.getLayoutParams();
        layoutParams.width = (int) (displayMetrics.widthPixels * 0.8d);
        layoutParams.height = (int) (displayMetrics.heightPixels * 0.7d);
        super.onConfigurationChanged(configuration);
    }

    private void initdata() {
        this.ib_flash = (ImageButton) findViewById(R.id.ib_flash);
        this.ib_getpic = (ImageButton) findViewById(R.id.ib_getpic);
        this.ib_back = (ImageButton) findViewById(R.id.ib_back);
        this.ib_determine = (ImageButton) findViewById(R.id.ib_determine);
        this.surfaceView = (SurfaceView) findViewById(R.id.all_camera);
        this.ib_determine.setVisibility(4);
        this.ib_getpic.setVisibility(0);
        this.ib_flash.setVisibility(0);
        this.ib_flash.setOnClickListener(this);
        this.ib_getpic.setOnClickListener(this);
        this.ib_back.setOnClickListener(this);
        this.ib_determine.setOnClickListener(this);
        this.kuang_tv = (ImageView) findViewById(R.id.kuang_tv);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.kuang_tv.getLayoutParams();
        layoutParams.width = (int) (displayMetrics.widthPixels * 0.8d);
        layoutParams.height = (int) (displayMetrics.heightPixels * 0.7d);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Camera camera;
        switch (view.getId()) {
            case R.id.ib_back /* 2131362255 */:
                if (this.IS_TOOK == 0) {
                    Intent intent = new Intent();
                    intent.setData(null);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("uri", null);
                    intent.putExtras(bundle);
                    setResult(-1, intent);
                    finish();
                    return;
                }
                Camera camera2 = this.camera;
                if (camera2 != null) {
                    this.IS_TOOK = 0;
                    camera2.startPreview();
                    setSurfaceTouch(true);
                }
                this.ib_determine.setVisibility(4);
                this.ib_getpic.setVisibility(0);
                this.ib_flash.setVisibility(0);
                return;
            case R.id.ib_determine /* 2131362256 */:
                Bundle bundle2 = this.bundle;
                if (bundle2 == null) {
                    ToastUtil.showToast(getApplicationContext(), "bundle null");
                    return;
                }
                try {
                    byte[] byteArray = bundle2.getByteArray("bytes");
                    if (byteArray != null && byteArray.length > 0) {
                        if (isHaveSDCard()) {
                            saveToSDCard(byteArray);
                        } else {
                            saveToRoot(this.bundle.getByteArray("bytes"));
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                finish();
                return;
            case R.id.ib_flash /* 2131362257 */:
                List<String> supportedFlashModes = this.parameters.getSupportedFlashModes();
                if (supportedFlashModes == null || (camera = this.camera) == null) {
                    return;
                }
                Camera.Parameters parameters = camera.getParameters();
                this.parameters = parameters;
                String flashMode = parameters.getFlashMode();
                if (!"torch".equals(flashMode)) {
                    if (supportedFlashModes.contains("torch")) {
                        this.parameters.setFlashMode("torch");
                        this.camera.setParameters(this.parameters);
                        this.ib_flash.setBackgroundResource(R.drawable.openflash);
                        return;
                    }
                    return;
                } else if ("off".equals(flashMode)) {
                    return;
                } else {
                    this.parameters = this.camera.getParameters();
                    if (supportedFlashModes.contains("off")) {
                        this.parameters.setFlashMode("off");
                        this.camera.setParameters(this.parameters);
                        this.ib_flash.setBackgroundResource(R.drawable.flash);
                        return;
                    }
                    return;
                }
            case R.id.ib_getpic /* 2131362258 */:
                Camera camera3 = this.camera;
                if (camera3 != null) {
                    camera3.takePicture(null, null, new MyPictureCallback(this, null));
                    setSurfaceTouch(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public static boolean isHaveSDCard() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private final class MyPictureCallback implements Camera.PictureCallback {
        private MyPictureCallback() {
        }

        /* synthetic */ MyPictureCallback(CertificateCameraActivity certificateCameraActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            if (Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                CertificateCameraActivity.this.imagePop(bArr);
                CertificateCameraActivity.this.IS_TOOK = 1;
                return;
            }
            try {
                CertificateCameraActivity.this.bundle = new Bundle();
                CertificateCameraActivity.this.bundle.putByteArray("bytes", bArr);
                CertificateCameraActivity.this.ib_determine.setVisibility(0);
                CertificateCameraActivity.this.ib_getpic.setVisibility(4);
                CertificateCameraActivity.this.ib_flash.setVisibility(4);
                CertificateCameraActivity.this.IS_TOOK = 1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void saveToSDCard(byte[] bArr) throws IOException {
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = decodeByteArray.getWidth();
        int height = decodeByteArray.getHeight();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int width2 = ((int) ((this.kuang_tv.getWidth() / i) * width)) + 1;
        int height2 = ((int) ((this.kuang_tv.getHeight() / i2) * height)) + 1;
        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, (decodeByteArray.getWidth() - width2) / 2, (decodeByteArray.getHeight() - height2) / 2, width2, height2);
        Uri parse = Uri.parse(MediaStore.Images.Media.insertImage(getContentResolver(), createBitmap, (String) null, (String) null));
        if (parse != null) {
            Intent intent = new Intent();
            intent.setData(parse);
            Bundle bundle = new Bundle();
            bundle.putParcelable("uri", parse);
            intent.putExtras(bundle);
            setResult(-1, intent);
            finish();
            if (createBitmap == null || createBitmap.isRecycled()) {
                return;
            }
            createBitmap.recycle();
        }
    }

    public void saveToRoot(byte[] bArr) throws IOException {
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = decodeByteArray.getWidth();
        int height = decodeByteArray.getHeight();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int width2 = ((int) ((this.kuang_tv.getWidth() / i) * width)) + 1;
        int height2 = ((int) ((this.kuang_tv.getHeight() / i2) * height)) + 1;
        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, (decodeByteArray.getWidth() - width2) / 2, (decodeByteArray.getHeight() - height2) / 2, width2, height2);
        Uri parse = Uri.parse(MediaStore.Images.Media.insertImage(getContentResolver(), createBitmap, (String) null, (String) null));
        if (parse != null) {
            Intent intent = new Intent();
            intent.setData(parse);
            Bundle bundle = new Bundle();
            bundle.putParcelable("uri", parse);
            intent.putExtras(bundle);
            setResult(-1, intent);
            finish();
            if (createBitmap == null || createBitmap.isRecycled()) {
                return;
            }
            createBitmap.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startOrientationChangeListener() {
        new OrientationEventListener(this) { // from class: com.example.is.activities.myis.CertificateCameraActivity.4
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int i2 = 0;
                if ((i < 0 || i > 45) && i <= 315) {
                    if (i > 45 && i <= 135) {
                        i2 = 90;
                    } else if (i > 135 && i <= 225) {
                        i2 = 180;
                    } else if (i > 225 && i <= 315) {
                        i2 = FinalVar.EVENT_IVS_TRAFFIC_YELLOWPLATEINLANE;
                    }
                }
                if (i2 == CertificateCameraActivity.this.mOrientation) {
                    return;
                }
                CertificateCameraActivity.this.mOrientation = i2;
                CertificateCameraActivity.this.updateCameraOrientation();
            }
        }.enable();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCameraOrientation() {
        Camera camera = this.camera;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            int i = this.mOrientation;
            parameters.setRotation(i + 90 == 360 ? 0 : i + 90);
            this.camera.setDisplayOrientation(90);
            this.camera.setParameters(parameters);
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private final class SurfaceCallback implements SurfaceHolder.Callback {
        private SurfaceCallback() {
        }

        /* synthetic */ SurfaceCallback(CertificateCameraActivity certificateCameraActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (CertificateCameraActivity.this.camera != null) {
                CertificateCameraActivity.this.updateCameraOrientation();
            } else {
                CertificateCameraActivity.this.showToastMsg(2131821517);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            try {
                CertificateCameraActivity.this.camera = Camera.open();
                CertificateCameraActivity.this.camera.setDisplayOrientation(CertificateCameraActivity.getPreviewDegree(CertificateCameraActivity.this));
                CertificateCameraActivity certificateCameraActivity = CertificateCameraActivity.this;
                certificateCameraActivity.parameters = certificateCameraActivity.camera.getParameters();
                List<Camera.Size> supportedPictureSizes = CertificateCameraActivity.this.parameters.getSupportedPictureSizes();
                List<Camera.Size> supportedPreviewSizes = CertificateCameraActivity.this.parameters.getSupportedPreviewSizes();
                if (!CertificateCameraActivity.this.isEmpty(supportedPictureSizes) && !CertificateCameraActivity.this.isEmpty(supportedPreviewSizes)) {
                    int screenWidth = UIUtils.getScreenWidth(CertificateCameraActivity.this);
                    int screenHeight = UIUtils.getScreenHeight(CertificateCameraActivity.this);
                    Camera.Size optimalSize = CertificateCameraActivity.this.getOptimalSize(supportedPictureSizes, screenWidth, screenHeight);
                    Camera.Size optimalSize2 = CertificateCameraActivity.this.getOptimalSize(supportedPreviewSizes, screenWidth, screenHeight);
                    CertificateCameraActivity.this.parameters.setPictureSize(optimalSize.width, optimalSize.height);
                    CertificateCameraActivity.this.parameters.setPreviewSize(optimalSize2.width, optimalSize2.height);
                }
                CertificateCameraActivity.this.parameters.setPictureFormat(256);
                CertificateCameraActivity.this.parameters.setJpegQuality(100);
                CertificateCameraActivity.this.parameters.setJpegThumbnailQuality(100);
                List<String> supportedFocusModes = CertificateCameraActivity.this.parameters.getSupportedFocusModes();
                if (supportedFocusModes.contains("continuous-picture")) {
                    CertificateCameraActivity.this.parameters.setFocusMode("continuous-picture");
                } else if (supportedFocusModes.contains("auto")) {
                    CertificateCameraActivity.this.parameters.setFocusMode("auto");
                }
                CertificateCameraActivity.this.parameters.setZoom(0);
                CertificateCameraActivity.this.camera.setParameters(CertificateCameraActivity.this.parameters);
                CertificateCameraActivity.this.camera.setPreviewDisplay(surfaceHolder);
                CertificateCameraActivity.this.camera.startPreview();
                CertificateCameraActivity.this.camera.cancelAutoFocus();
                CertificateCameraActivity.this.startOrientationChangeListener();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (CertificateCameraActivity.this.camera != null) {
                CertificateCameraActivity.this.camera.stopPreview();
                CertificateCameraActivity.this.camera.release();
                CertificateCameraActivity.this.camera = null;
            }
        }
    }

    public static int getPreviewDegree(Activity activity) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i = 90;
            } else if (rotation == 2) {
                i = 180;
            } else if (rotation == 3) {
                i = FinalVar.EVENT_IVS_TRAFFIC_YELLOWPLATEINLANE;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i) + 360) % 360;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 27) {
                if (this.camera != null && keyEvent.getRepeatCount() == 0) {
                    this.camera.takePicture(null, null, new MyPictureCallback(this, null));
                }
            }
            return super.onKeyDown(i, keyEvent);
        }
        if (this.IS_TOOK == 0) {
            Intent intent = new Intent();
            intent.setData(null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("uri", null);
            intent.putExtras(bundle);
            setResult(-1, intent);
            finish();
            return super.onKeyDown(i, keyEvent);
        }
        this.ib_determine.setVisibility(4);
        this.ib_getpic.setVisibility(0);
        this.ib_flash.setVisibility(0);
        this.ib_back.performClick();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void imagePop(byte[] bArr) {
        View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.sanimageview_layout, (ViewGroup) null);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = decodeByteArray.getWidth();
        int height = decodeByteArray.getHeight();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int width2 = ((int) ((this.kuang_tv.getWidth() / i) * width)) + 1;
        int height2 = ((int) ((this.kuang_tv.getHeight() / i2) * height)) + 1;
        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, (decodeByteArray.getWidth() - width2) / 2, (decodeByteArray.getHeight() - height2) / 2, width2, height2);
        Matrix matrix = new Matrix();
        matrix.postRotate(90.0f);
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, true);
        this.popBitmap = createBitmap2;
        ((ImageView) inflate.findViewById(R.id.sanimageshow)).setImageBitmap(createBitmap2);
        PopupWindow popupWindow = new PopupWindow((Context) this);
        this.imagepop = popupWindow;
        popupWindow.setHeight(-1);
        this.imagepop.setWidth(-1);
        this.imagepop.setBackgroundDrawable(new BitmapDrawable());
        this.imagepop.setContentView(inflate);
        this.imagepop.showAtLocation((LinearLayout) LayoutInflater.from(this).inflate(R.layout.all_camera, (ViewGroup) null).findViewById(R.id.imagelin), 81, 0, 0);
        ((Button) inflate.findViewById(R.id.bt_no)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CertificateCameraActivity.this.imagepop == null || !CertificateCameraActivity.this.imagepop.isShowing()) {
                    return;
                }
                CertificateCameraActivity.this.imagepop.dismiss();
            }
        });
        ((Button) inflate.findViewById(R.id.bt_yes)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.myis.CertificateCameraActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CertificateCameraActivity.this.imagepop == null || !CertificateCameraActivity.this.imagepop.isShowing()) {
                    return;
                }
                CertificateCameraActivity.this.imagepop.dismiss();
                if (CertificateCameraActivity.this.popBitmap != null) {
                    Uri parse = Uri.parse(MediaStore.Images.Media.insertImage(CertificateCameraActivity.this.getContentResolver(), CertificateCameraActivity.this.popBitmap, (String) null, (String) null));
                    Intent intent = new Intent();
                    intent.setData(parse);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("uri", parse);
                    intent.putExtras(bundle);
                    CertificateCameraActivity.this.setResult(-1, intent);
                    CertificateCameraActivity.this.finish();
                    if (CertificateCameraActivity.this.popBitmap == null || CertificateCameraActivity.this.popBitmap.isRecycled()) {
                        return;
                    }
                    CertificateCameraActivity.this.popBitmap.recycle();
                }
            }
        });
    }

    public static void startActivity(Activity activity) {
        activity.startActivityForResult(new Intent(activity, CertificateCameraActivity.class), 5633);
    }

    public static void startActivity(Fragment fragment) {
        fragment.startActivityForResult(new Intent(fragment.getActivity(), CertificateCameraActivity.class), 5633);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Camera.Size getOptimalSize(List<Camera.Size> list, int i, int i2) {
        int abs;
        float f = i2 / i;
        Camera.Size size = null;
        float f2 = Float.MAX_VALUE;
        int i3 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        for (Camera.Size size2 : list) {
            float abs2 = Math.abs((size2.width / size2.height) - f);
            if (abs2 < f2) {
                i3 = Math.abs(i2 - size2.width);
                size = size2;
                f2 = abs2;
            } else if (abs2 == f2 && (abs = Math.abs(i2 - size2.width)) < i3) {
                size = size2;
                f2 = abs2;
                i3 = abs;
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <E> boolean isEmpty(List<E> list) {
        return list == null || list.isEmpty();
    }
}