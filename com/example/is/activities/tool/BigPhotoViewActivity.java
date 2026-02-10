package com.example.is.activities.tool;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import cn.jpush.android.local.JPushConstants;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.bumptech.glide.request.target.SimpleTarget;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.zbar.lib.RecognizeQrcodeUtil;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.tool.SaveUtils;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.Utils.ui.customView.ViewPagerFixed;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.base.IBaseModel;
import com.xckj.fileselectorlibrary.utils.ui.zoonview.PhotoView;
import com.xckj.fileselectorlibrary.utils.ui.zoonview.PhotoViewAttacher;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class BigPhotoViewActivity extends BaseActivitySimple {
    private static final String INTENT_KEY_POSITION = "position";
    private static final String INTENT_KEY_URL_LIST = "urllist";
    private String chatImg;
    private String chatName;
    private int firstPosition;
    private ProgressDialog pd;
    private PopupWindow pop;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private ViewPagerFixed viewPager;
    private final int MSG_WHAT_FAILED = 2;
    private final int MSG_WHAT_NO_PERMISSION = 3;
    private ArrayList<String> photoUrlList = new ArrayList<>();
    private int fromLoc = 0;
    private Handler scanHandler = new Handler() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.11
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            super.handleMessage(message);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_big_photo_view);
        setVies();
        if (bundle != null) {
            this.photoUrlList = bundle.getStringArrayList(INTENT_KEY_URL_LIST);
            int i = bundle.getInt(INTENT_KEY_POSITION);
            this.fromLoc = i;
            if (i > this.photoUrlList.size() - 1) {
                this.fromLoc = 0;
            }
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.photoUrlList = intent.getStringArrayListExtra(INTENT_KEY_URL_LIST);
                int intExtra = intent.getIntExtra(INTENT_KEY_POSITION, 0);
                this.fromLoc = intExtra;
                if (intExtra > this.photoUrlList.size() - 1) {
                    this.fromLoc = 0;
                }
            }
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userID = loginInfo.getUserID();
        this.chatName = loginInfo.getChatName();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.chatImg = loginInfo.getChatPhoto();
        String string = getResources().getString(R.string.download_pic);
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.pd = progressDialog;
        progressDialog.setProgressStyle(0);
        this.pd.setCanceledOnTouchOutside(false);
        this.pd.setMessage(string);
        if (this.photoUrlList.size() > 0) {
            this.viewPager.setAdapter(new MyAdapter());
            this.viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i2, float f, int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i2) {
                    BigPhotoViewActivity.this.firstPosition = i2;
                    int childCount = BigPhotoViewActivity.this.viewPager.getChildCount();
                    for (final int i3 = 0; i3 < childCount; i3++) {
                        PhotoView childAt = BigPhotoViewActivity.this.viewPager.getChildAt(i3);
                        if (childAt != null) {
                            try {
                                if (childAt instanceof PhotoView) {
                                    PhotoViewAttacher photoViewAttacher = new PhotoViewAttacher(childAt);
                                    photoViewAttacher.setOnPhotoTapListener(new PhotoViewAttacher.OnPhotoTapListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.1.1
                                        public void onPhotoTap(View view, float f, float f2) {
                                            ActivityController.finishSingleActivity(BigPhotoViewActivity.this);
                                        }
                                    });
                                    photoViewAttacher.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.1.2
                                        @Override // android.view.View.OnLongClickListener
                                        public boolean onLongClick(View view) {
                                            BigPhotoViewActivity.this.saveImageToLoacl((String) BigPhotoViewActivity.this.photoUrlList.get(i3));
                                            return false;
                                        }
                                    });
                                    photoViewAttacher.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            });
            this.viewPager.setCurrentItem(this.fromLoc, false);
            return;
        }
        ToastUtil.showToast(this, getString(R.string.toast_image_url_error));
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        if (intent != null) {
            this.photoUrlList = intent.getStringArrayListExtra(INTENT_KEY_URL_LIST);
            int intExtra = intent.getIntExtra(INTENT_KEY_POSITION, 0);
            this.fromLoc = intExtra;
            if (intExtra > this.photoUrlList.size() - 1) {
                this.fromLoc = 0;
            }
        }
        if (this.photoUrlList.size() > 0) {
            this.viewPager.setAdapter(new MyAdapter());
            this.viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.2
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    BigPhotoViewActivity.this.firstPosition = i;
                    int childCount = BigPhotoViewActivity.this.viewPager.getChildCount();
                    for (final int i2 = 0; i2 < childCount; i2++) {
                        PhotoView childAt = BigPhotoViewActivity.this.viewPager.getChildAt(i2);
                        if (childAt != null) {
                            try {
                                if (childAt instanceof PhotoView) {
                                    PhotoViewAttacher photoViewAttacher = new PhotoViewAttacher(childAt);
                                    photoViewAttacher.setOnPhotoTapListener(new PhotoViewAttacher.OnPhotoTapListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.2.1
                                        public void onPhotoTap(View view, float f, float f2) {
                                            ActivityController.finishSingleActivity(BigPhotoViewActivity.this);
                                        }
                                    });
                                    photoViewAttacher.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.2.2
                                        @Override // android.view.View.OnLongClickListener
                                        public boolean onLongClick(View view) {
                                            BigPhotoViewActivity.this.saveImageToLoacl((String) BigPhotoViewActivity.this.photoUrlList.get(i2));
                                            return false;
                                        }
                                    });
                                    photoViewAttacher.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            });
            this.viewPager.setCurrentItem(this.fromLoc, false);
        } else {
            ToastUtil.showToast(this, getString(R.string.toast_image_url_error));
            finish();
        }
        super.onNewIntent(intent);
    }

    private void setVies() {
        this.viewPager = findViewById(R.id.viewPager);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(INTENT_KEY_POSITION, this.fromLoc);
        bundle.putStringArrayList(INTENT_KEY_URL_LIST, this.photoUrlList);
        super.onSaveInstanceState(bundle);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class MyAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private MyAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return BigPhotoViewActivity.this.photoUrlList.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public View instantiateItem(ViewGroup viewGroup, final int i) {
            PhotoView photoView = new PhotoView(viewGroup.getContext());
            photoView.setOnPhotoTapListener(new PhotoViewAttacher.OnPhotoTapListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.MyAdapter.1
                public void onPhotoTap(View view, float f, float f2) {
                    ActivityController.finishSingleActivity(BigPhotoViewActivity.this);
                }
            });
            photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.MyAdapter.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    BigPhotoViewActivity.this.saveImageToLoacl((String) BigPhotoViewActivity.this.photoUrlList.get(i));
                    return false;
                }
            });
            BigPhotoViewActivity bigPhotoViewActivity = BigPhotoViewActivity.this;
            bigPhotoViewActivity.loadImage((String) bigPhotoViewActivity.photoUrlList.get(i), photoView);
            photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            viewGroup.addView((View) photoView, -1, -1);
            if (i == BigPhotoViewActivity.this.firstPosition) {
                BigPhotoViewActivity.this.pd.show();
            }
            return photoView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void loadImage(String str, PhotoView photoView) {
        Glide.with((FragmentActivity) this).load(str).placeholder((Drawable) new ColorDrawable(ViewCompat.MEASURED_STATE_MASK)).crossFade().into((DrawableRequestBuilder<String>) new GlideDrawableImageViewTarget(photoView) { // from class: com.example.is.activities.tool.BigPhotoViewActivity.3
            @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                onResourceReady((GlideDrawable) obj, (GlideAnimation<? super GlideDrawable>) glideAnimation);
            }

            @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget
            public void onResourceReady(GlideDrawable glideDrawable, GlideAnimation<? super GlideDrawable> glideAnimation) {
                super.onResourceReady(glideDrawable, glideAnimation);
                if (BigPhotoViewActivity.this.pd == null || !BigPhotoViewActivity.this.pd.isShowing()) {
                    return;
                }
                BigPhotoViewActivity.this.pd.dismiss();
            }

            @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadStarted(Drawable drawable) {
                super.onLoadStarted(drawable);
            }

            @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Exception exc, Drawable drawable) {
                super.onLoadFailed(exc, drawable);
                if (BigPhotoViewActivity.this.pd != null && BigPhotoViewActivity.this.pd.isShowing()) {
                    BigPhotoViewActivity.this.pd.dismiss();
                }
                ((ImageView) this.view).setImageResource(R.drawable.quan_loading_img);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveImageToLoacl(final String str) {
        if (this.pop == null) {
            this.pop = new PopupWindow();
        }
        View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.savephoto, (ViewGroup) null);
        Button button = (Button) inflate.findViewById(R.id.btn_share_chat);
        button.setVisibility(8);
        this.pop.setContentView(inflate);
        this.pop.setWidth(-1);
        this.pop.setHeight(-1);
        this.pop.setOutsideTouchable(true);
        this.pop.setBackgroundDrawable(new BitmapDrawable());
        ((Button) inflate.findViewById(2131361909)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BigPhotoViewActivity.this.pop.dismiss();
            }
        });
        ((Button) inflate.findViewById(R.id.btn_save_photo)).setOnClickListener(new AnonymousClass5(str));
        ((Button) inflate.findViewById(R.id.btn_recognize_qrcode)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Glide.with((FragmentActivity) BigPhotoViewActivity.this).load(str).asBitmap().dontAnimate().into((BitmapRequestBuilder<String, Bitmap>) new SimpleTarget<Bitmap>(Integer.MIN_VALUE, Integer.MIN_VALUE) { // from class: com.example.is.activities.tool.BigPhotoViewActivity.6.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onResourceReady(Bitmap bitmap, GlideAnimation glideAnimation) {
                        BigPhotoViewActivity.this.pop.dismiss();
                        RecognizeQrcodeUtil recognizeQrcodeUtil = new RecognizeQrcodeUtil(BigPhotoViewActivity.this);
                        recognizeQrcodeUtil.showAtLocation(BigPhotoViewActivity.this.findViewById(R.id.viewPager), 81, 0, 0);
                        recognizeQrcodeUtil.recognizeQrcode(bitmap);
                    }
                });
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BigPhotoViewActivity.this.pop.dismiss();
                ChatShareUtil.NEED_SEND_TO_CHAT = true;
                ChatShareUtil.MSG_TYPE_NEED_SEND = ChatShareUtil.MSG_TYPE.MSG_TYPE_IMAGE;
                ChatShareUtil.MSG_DATA_NEED_SEND = str;
                BigPhotoViewActivity.this.opChatActivity();
            }
        });
        ((Button) inflate.findViewById(R.id.btn_share_other)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BigPhotoViewActivity.this.pop.dismiss();
                BigPhotoViewActivity.this.showShareFileToOther(str);
            }
        });
        this.pop.showAtLocation(findViewById(R.id.viewPager), 81, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.BigPhotoViewActivity$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 implements View.OnClickListener {
        final /* synthetic */ String val$url;

        AnonymousClass5(String str) {
            this.val$url = str;
        }

        /* JADX WARN: Type inference failed for: r4v10, types: [com.example.is.activities.tool.BigPhotoViewActivity, android.app.Activity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                BigPhotoViewActivity.this.showLoading(R.string.saveing, true);
                Glide.with((FragmentActivity) BigPhotoViewActivity.this).load(this.val$url).asBitmap().toBytes().into((BitmapRequestBuilder<String, byte[]>) new SimpleTarget<byte[]>() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.1
                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                        onResourceReady((byte[]) obj, (GlideAnimation<? super byte[]>) glideAnimation);
                    }

                    public void onResourceReady(byte[] bArr, GlideAnimation<? super byte[]> glideAnimation) {
                        try {
                            BigPhotoViewActivity.this.pop.dismiss();
                            BigPhotoViewActivity.this.savaBitmap(bArr);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            } else if (ContextCompat.checkSelfPermission(BigPhotoViewActivity.this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                ?? r4 = BigPhotoViewActivity.this;
                PermissionDialog.showPermissionDialog((Activity) r4, r4.getString(2131821568), new AnonymousClass2(), (ISAlertDialog.OnClickListener) null);
            } else {
                BigPhotoViewActivity.this.showLoading(R.string.saveing, true);
                Glide.with((FragmentActivity) BigPhotoViewActivity.this).load(this.val$url).asBitmap().toBytes().into((BitmapRequestBuilder<String, byte[]>) new SimpleTarget<byte[]>() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.3
                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                        onResourceReady((byte[]) obj, (GlideAnimation<? super byte[]>) glideAnimation);
                    }

                    public void onResourceReady(byte[] bArr, GlideAnimation<? super byte[]> glideAnimation) {
                        try {
                            BigPhotoViewActivity.this.pop.dismiss();
                            BigPhotoViewActivity.this.savaBitmap(bArr);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.example.is.activities.tool.BigPhotoViewActivity$5$2  reason: invalid class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        public class AnonymousClass2 implements ISAlertDialog.OnClickListener {
            AnonymousClass2() {
            }

            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
                AndPermission.with(BigPhotoViewActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.2.2
                    public void onAction(List<String> list) {
                        BigPhotoViewActivity.this.showLoading(R.string.saveing, true);
                        Glide.with((FragmentActivity) BigPhotoViewActivity.this).load(AnonymousClass5.this.val$url).asBitmap().toBytes().into((BitmapRequestBuilder<String, byte[]>) new SimpleTarget<byte[]>() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.2.2.1
                            @Override // com.bumptech.glide.request.target.Target
                            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                                onResourceReady((byte[]) obj, (GlideAnimation<? super byte[]>) glideAnimation);
                            }

                            public void onResourceReady(byte[] bArr, GlideAnimation<? super byte[]> glideAnimation) {
                                try {
                                    BigPhotoViewActivity.this.pop.dismiss();
                                    BigPhotoViewActivity.this.savaBitmap(bArr);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                }).onDenied(new Action() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.2.1
                    public void onAction(List<String> list) {
                        if (AndPermission.hasAlwaysDeniedPermission(BigPhotoViewActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                            final SettingService permissionSetting = AndPermission.permissionSetting(BigPhotoViewActivity.this);
                            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(BigPhotoViewActivity.this, 2131886361);
                            iSAlertDialog2.setTitle(2131820695);
                            iSAlertDialog2.setMessage(BigPhotoViewActivity.this.getString(2131821568));
                            iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.2.1.1
                                public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                    iSAlertDialog3.dismiss();
                                    permissionSetting.execute();
                                }
                            });
                            iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.5.2.1.2
                                public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                    permissionSetting.cancel();
                                }
                            });
                            iSAlertDialog2.setCancelable(false);
                            iSAlertDialog2.setCloseViewVisible(false);
                            iSAlertDialog2.show();
                            return;
                        }
                        ToastUtil.showToast(BigPhotoViewActivity.this, 2131821568);
                        BigPhotoViewActivity.this.finish();
                    }
                }).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showShareFileToOther(String str) {
        if (!str.startsWith(JPushConstants.HTTP_PRE) && !str.startsWith(JPushConstants.HTTPS_PRE) && new File(str).exists()) {
            Intent intent = new Intent("android.intent.action.SEND");
            File file = new File(str);
            intent.putExtra("android.intent.extra.STREAM", FileUtils.getFileUri(this, file));
            intent.setType(FileUtils.geiFileMineType(file.getName()));
            if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                startActivity(intent);
                return;
            } else {
                showToastMsg(2131820715);
                return;
            }
        }
        File file2 = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String[] split = str.split("\\/");
        String str2 = split[split.length - 1];
        if (new File(file2.getAbsolutePath() + str2).exists()) {
            Intent intent2 = new Intent("android.intent.action.SEND");
            File file3 = new File(str);
            intent2.putExtra("android.intent.extra.STREAM", FileUtils.getFileUri(this, file3));
            intent2.setType(FileUtils.geiFileMineType(file3.getName()));
            if (AppInfoUtil.isIntentAvaileble(this, intent2)) {
                startActivity(intent2);
                return;
            } else {
                showToastMsg(2131820715);
                return;
            }
        }
        final ProgressDialog progressDialog = new ProgressDialog(this, 3);
        progressDialog.setMessage("loading...");
        progressDialog.show();
        CommonHttpCallback<File> commonHttpCallback = new CommonHttpCallback<File>() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.9
            public void onCancelled() {
            }

            public void onFail(int i, String str3) {
            }

            public void onFail(String str3, String str4) {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(File file4) {
                Intent intent3 = new Intent("android.intent.action.SEND");
                intent3.putExtra("android.intent.extra.STREAM", FileUtils.getFileUri(BigPhotoViewActivity.this, file4));
                String geiFileMineType = FileUtils.geiFileMineType(file4.getName());
                if ("*/*".equals(geiFileMineType)) {
                    geiFileMineType = "image/*";
                }
                intent3.setType(geiFileMineType);
                if (AppInfoUtil.isIntentAvaileble(BigPhotoViewActivity.this, intent3)) {
                    BigPhotoViewActivity.this.startActivity(intent3);
                } else {
                    BigPhotoViewActivity.this.showToastMsg(2131820715);
                }
            }

            public void onFinish() {
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
            }
        };
        ISHttpUtils.download(str, null, null, commonHttpCallback, file2.getAbsolutePath() + str2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void savaBitmap(byte[] bArr) {
        String str;
        FileOutputStream fileOutputStream;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            FileOutputStream fileOutputStream2 = null;
            String str2 = "";
            try {
                try {
                    try {
                        str = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";
                        File file = new File(str);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS");
                        str2 = str + "/" + simpleDateFormat.format(new Date()) + ".jpg";
                        fileOutputStream = new FileOutputStream(str2);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileOutputStream.write(bArr);
                ToastUtil.showToast(this, getString(R.string.photo_save_to) + str);
                hideLoading();
                fileOutputStream.close();
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                ToastUtil.showToast(this, (int) R.string.photo_save_failed);
                e.printStackTrace();
                hideLoading();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (Build.VERSION.SDK_INT < 29) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    hideLoading();
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
            if (Build.VERSION.SDK_INT < 29) {
                SaveUtils.saveImgFileToAlbum(this, str2);
                return;
            } else {
                new MediaScanUtil(this, new File(str2));
                return;
            }
        }
        hideLoading();
        ToastUtil.showToast(this, (int) R.string.check_sd_card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void opChatActivity() {
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog(this);
        }
        this.progressDialog.setMessage(getString(R.string.chat_init_loading));
        this.progressDialog.setCancelable(false);
        this.progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.chatName);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(this, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.activities.tool.BigPhotoViewActivity.10
            public void onProgress() {
            }

            public void onSuccess() {
                if (BigPhotoViewActivity.this.progressDialog != null) {
                    BigPhotoViewActivity.this.progressDialog.dismiss();
                }
                ChatActivity.startChatActivity(BigPhotoViewActivity.this);
                BigPhotoViewActivity.this.finish();
            }

            public void onFail() {
                if (BigPhotoViewActivity.this.progressDialog != null) {
                    BigPhotoViewActivity.this.progressDialog.dismiss();
                }
                BigPhotoViewActivity.this.showToastMsg(2131821470);
            }
        });
    }

    public static void startActivity(Context context, ArrayList<String> arrayList, int i) {
        Intent intent = new Intent(context, BigPhotoViewActivity.class);
        intent.putExtra(INTENT_KEY_URL_LIST, arrayList);
        intent.putExtra(INTENT_KEY_POSITION, i);
        context.startActivity(intent);
    }
}