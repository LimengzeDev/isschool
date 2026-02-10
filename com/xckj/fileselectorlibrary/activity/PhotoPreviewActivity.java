package com.xckj.fileselectorlibrary.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoPreviewAdapter;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.DataHolder;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.ThemeConfig;
import com.xckj.fileselectorlibrary.utils.ui.FloatingButton;
import com.xckj.fileselectorlibrary.utils.ui.GFViewPager;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PhotoPreviewActivity extends PhotoBaseActivity implements ViewPager.OnPageChangeListener {
    private boolean isSelect;
    private ImageView mCheckView;
    private ImageView mDeleteView;
    private FloatingButton mFabOk;
    private FunctionConfig mFunctionConfig;
    private ImageView mIvBack;
    private ArrayList<PhotoInfo> mPhotoList;
    private PhotoPreviewAdapter mPhotoPreviewAdapter;
    private ArrayList<HashMap<String, PhotoInfo>> mSelectPhotoList;
    private ThemeConfig mThemeConfig;
    private RelativeLayout mTitleBar;
    private TextView mTvIndicator;
    private TextView mTvTitle;
    private GFViewPager mVpPager;
    private int page;
    private View.OnClickListener mBackListener = new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent();
            DataHolder.getInstance().setmSelectPhotoList(PhotoPreviewActivity.this.mSelectPhotoList);
            PhotoPreviewActivity.this.setResult(-1, intent);
            PhotoPreviewActivity.this.finish();
        }
    };
    private View.OnClickListener mCheckListener = new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotoPreviewActivity.this.isSelect) {
                PhotoPreviewActivity photoPreviewActivity = PhotoPreviewActivity.this;
                photoPreviewActivity.setSelect((PhotoInfo) photoPreviewActivity.mPhotoList.get(PhotoPreviewActivity.this.page), true);
            }
        }
    };
    private View.OnClickListener mDeleteListener = new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(PhotoPreviewActivity.this, R.style.ISDialogTheme);
            iSAlertDialog.setTitle(R.string.delete_photo);
            iSAlertDialog.setMessage(PhotoPreviewActivity.this.getString(R.string.delete_photo_inquiry));
            iSAlertDialog.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.5.1
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                    iSAlertDialog2.dismiss();
                    PhotoPreviewActivity.this.mPhotoList.remove(PhotoPreviewActivity.this.page);
                    if (PhotoPreviewActivity.this.mPhotoList.size() <= 0) {
                        Intent intent = new Intent();
                        DataHolder.getInstance().setmSelectPhotoList(PhotoPreviewActivity.this.mSelectPhotoList);
                        DataHolder.getInstance().setPhotoInfoList(PhotoPreviewActivity.this.mPhotoList);
                        PhotoPreviewActivity.this.setResult(-1, intent);
                        PhotoPreviewActivity.this.finish();
                    }
                    PhotoPreviewActivity.this.mPhotoPreviewAdapter.notifyDataSetChanged();
                }
            });
            iSAlertDialog.setNegativeButton(R.string.cancel, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.show();
        }
    };
    private View.OnClickListener mOverListener = new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.6
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FileSelect.getFunctionConfig().isMutiSelect()) {
                if (PhotoPreviewActivity.this.mSelectPhotoList == null || PhotoPreviewActivity.this.mSelectPhotoList.size() <= 0) {
                    return;
                }
                ArrayList<PhotoInfo> arrayList = new ArrayList<>();
                Iterator it = PhotoPreviewActivity.this.mSelectPhotoList.iterator();
                while (it.hasNext()) {
                    try {
                        for (Map.Entry entry : ((HashMap) it.next()).entrySet()) {
                            arrayList.add((PhotoInfo) entry.getValue());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                PhotoPreviewActivity.this.resultData(arrayList);
                return;
            }
            PhotoPreviewActivity.this.mSelectPhotoList.clear();
            HashMap hashMap = new HashMap();
            hashMap.put(((PhotoInfo) PhotoPreviewActivity.this.mPhotoList.get(PhotoPreviewActivity.this.page)).getPhotoPath(), (PhotoInfo) PhotoPreviewActivity.this.mPhotoList.get(PhotoPreviewActivity.this.page));
            PhotoPreviewActivity.this.mSelectPhotoList.add(hashMap);
            ArrayList<PhotoInfo> arrayList2 = new ArrayList<>();
            Iterator it2 = PhotoPreviewActivity.this.mSelectPhotoList.iterator();
            while (it2.hasNext()) {
                try {
                    for (Map.Entry entry2 : ((HashMap) it2.next()).entrySet()) {
                        arrayList2.add((PhotoInfo) entry2.getValue());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            PhotoPreviewActivity.this.resultData(arrayList2);
        }
    };

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity
    protected void takeResult(PhotoInfo photoInfo) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity, com.xckj.base.base.BaseActivitySimple
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ContextCompat.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) != 0) {
            PermissionDialog.showPermissionDialog((Activity) this, getString(R.string.permission_no_write_sdcard_file_select), (ISAlertDialog.OnClickListener) new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.2
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    PhotoPreviewActivity.this.resultData(null);
                    PhotoPreviewActivity.this.finish();
                }
            });
        } else {
            initActivity();
        }
    }

    /* renamed from: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with((Activity) PhotoPreviewActivity.this).permission(Permission.READ_EXTERNAL_STORAGE).onGranted(new Action() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.1.2
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    PhotoPreviewActivity.this.initActivity();
                }
            }).onDenied(new Action() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.1.1
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission((Activity) PhotoPreviewActivity.this, Permission.WRITE_EXTERNAL_STORAGE)) {
                        final SettingService permissionSetting = AndPermission.permissionSetting((Activity) PhotoPreviewActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(PhotoPreviewActivity.this, R.style.ISDialogTheme);
                        iSAlertDialog2.setTitle(R.string.toast_tishi);
                        iSAlertDialog2.setMessage(PhotoPreviewActivity.this.getString(R.string.permission_no_write_sdcard_file_select));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.1.1.1
                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                                PhotoPreviewActivity.this.resultData(null);
                                PhotoPreviewActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity.1.1.2
                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                                PhotoPreviewActivity.this.resultData(null);
                                PhotoPreviewActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast((Context) PhotoPreviewActivity.this, R.string.permission_no_write_sdcard_file_select);
                    PhotoPreviewActivity.this.resultData(null);
                    PhotoPreviewActivity.this.finish();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initActivity() {
        this.mFunctionConfig = FileSelect.getFunctionConfig();
        ThemeConfig galleryTheme = FileSelect.getGalleryTheme();
        this.mThemeConfig = galleryTheme;
        if (galleryTheme == null) {
            resultFailure(getString(R.string.please_reopen_gf), true);
            return;
        }
        setContentView(R.layout.activity_photo_preview);
        findViews();
        setListener();
        setTheme();
        this.mFabOk.setVisibility(0);
        this.mPhotoList = DataHolder.getInstance().getPhotoInfoList();
        PhotoPreviewAdapter photoPreviewAdapter = new PhotoPreviewAdapter(this, this.mPhotoList);
        this.mPhotoPreviewAdapter = photoPreviewAdapter;
        this.mVpPager.setAdapter(photoPreviewAdapter);
        int intExtra = getIntent().getIntExtra("page", 0);
        this.page = intExtra;
        this.mVpPager.setCurrentItem(intExtra);
        this.isSelect = getIntent().getBooleanExtra("isSelect", false);
        this.mSelectPhotoList = DataHolder.getInstance().getmSelectPhotoList();
        if (this.isSelect) {
            if (FileSelect.getFunctionConfig().isMutiSelect()) {
                this.mCheckView.setVisibility(0);
                this.mCheckView.setImageResource(FileSelect.getGalleryTheme().getIconCheck());
            } else {
                this.mCheckView.setVisibility(8);
            }
            setSelect(this.mPhotoList.get(this.page), false);
            return;
        }
        this.mDeleteView.setVisibility(0);
        this.mFabOk.setVisibility(8);
    }

    private void findViews() {
        this.mTitleBar = (RelativeLayout) findViewById(R.id.titlebar);
        this.mIvBack = (ImageView) findViewById(R.id.iv_back);
        this.mTvTitle = (TextView) findViewById(R.id.tv_title);
        this.mTvIndicator = (TextView) findViewById(R.id.tv_indicator);
        this.mDeleteView = (ImageView) findViewById(R.id.img_delete);
        this.mCheckView = (ImageView) findViewById(R.id.img_check);
        this.mVpPager = (GFViewPager) findViewById(R.id.vp_pager);
        this.mFabOk = (FloatingButton) findViewById(R.id.fab_ok);
    }

    private void setListener() {
        this.mVpPager.addOnPageChangeListener(this);
        this.mIvBack.setOnClickListener(this.mBackListener);
        this.mCheckView.setOnClickListener(this.mCheckListener);
        this.mDeleteView.setOnClickListener(this.mDeleteListener);
        this.mFabOk.setOnClickListener(this.mOverListener);
    }

    private void setTheme() {
        this.mIvBack.setImageResource(this.mThemeConfig.getIconBack());
        if (this.mThemeConfig.getIconBack() == R.drawable.back_black) {
            this.mIvBack.setColorFilter(this.mThemeConfig.getTitleBarIconColor());
        }
        this.mTitleBar.setBackgroundColor(this.mThemeConfig.getTitleBarBgColor());
        this.mTvTitle.setTextColor(this.mThemeConfig.getTitleBarTextColor());
        if (this.mThemeConfig.getPreviewBg() != null) {
            this.mVpPager.setBackgroundDrawable(this.mThemeConfig.getPreviewBg());
        }
        this.mFabOk.setIcon(this.mThemeConfig.getIconFab());
        this.mFabOk.setColorPressed(this.mThemeConfig.getFabPressedColor());
        this.mFabOk.setColorNormal(this.mThemeConfig.getFabNornalColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelect(PhotoInfo photoInfo, boolean z) {
        boolean z2;
        ArrayList<HashMap<String, PhotoInfo>> arrayList;
        boolean z3;
        ArrayList arrayList2 = new ArrayList();
        Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
        boolean z4 = false;
        boolean z5 = false;
        int i = 0;
        while (it.hasNext()) {
            try {
                for (Map.Entry<String, PhotoInfo> entry : it.next().entrySet()) {
                    arrayList2.add(entry.getValue());
                    if ("video".equals(entry.getValue().getTypeFlag())) {
                        i++;
                        z5 = true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (photoInfo.getPhotoPath().equals(((PhotoInfo) it2.next()).getPhotoPath())) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        if (z) {
            if (z2) {
                Iterator<HashMap<String, PhotoInfo>> it3 = this.mSelectPhotoList.iterator();
                while (it3.hasNext()) {
                    HashMap<String, PhotoInfo> next = it3.next();
                    Iterator<Map.Entry<String, PhotoInfo>> it4 = next.entrySet().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z3 = false;
                            continue;
                            break;
                        }
                        Map.Entry<String, PhotoInfo> next2 = it4.next();
                        if (next2.getValue() != null && next2.getValue().getPhotoPath().equals(photoInfo.getPhotoPath())) {
                            this.mSelectPhotoList.remove(next);
                            z3 = true;
                            continue;
                            break;
                        }
                    }
                    if (z3) {
                        break;
                    }
                }
            } else if (!this.mFunctionConfig.isEnableVideo() && "video".equals(photoInfo.getTypeFlag())) {
                toast(getString(R.string.cannot_select_video));
                return;
            } else if (("video".equals(photoInfo.getTypeFlag()) && !z5 && (arrayList = this.mSelectPhotoList) != null && arrayList.size() > 0) || ("image".equals(photoInfo.getTypeFlag()) && z5)) {
                toast(getString(R.string.image_and_video_is_conflict));
                return;
            } else if (this.mSelectPhotoList.size() >= this.mFunctionConfig.getMaxSize()) {
                toast(getString(R.string.select_max_tips));
            } else if (i > 0 && "video".equals(photoInfo.getTypeFlag())) {
                toast(getString(R.string.video_is_one_and_only));
                return;
            } else {
                HashMap<String, PhotoInfo> hashMap = new HashMap<>();
                hashMap.put(photoInfo.getPhotoPath(), photoInfo);
                this.mSelectPhotoList.add(hashMap);
                z4 = true;
            }
            if (!z4) {
                this.mCheckView.setBackgroundColor(FileSelect.getGalleryTheme().getCheckSelectedColor());
                return;
            } else {
                this.mCheckView.setBackgroundColor(FileSelect.getGalleryTheme().getCheckNornalColor());
                return;
            }
        }
        z4 = z2;
        if (!z4) {
        }
    }

    public void onPageScrolled(int i, float f, int i2) {
        TextView textView = this.mTvIndicator;
        textView.setText((i + 1) + "/" + this.mPhotoList.size());
        this.page = i;
        if (this.isSelect) {
            setSelect(this.mPhotoList.get(i), false);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            Intent intent = new Intent();
            DataHolder.getInstance().setmSelectPhotoList(this.mSelectPhotoList);
            setResult(-1, intent);
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }
}