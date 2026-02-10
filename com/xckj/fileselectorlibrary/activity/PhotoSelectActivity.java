package com.xckj.fileselectorlibrary.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.adapter.photoSelect.FolderListAdapter;
import com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoListAdapter;
import com.xckj.fileselectorlibrary.model.PhotoFolderInfo;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.selector.FileExtendFilter;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.DataHolder;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.PhotoTools;
import com.xckj.fileselectorlibrary.utils.photoSelect.ThemeConfig;
import com.xckj.fileselectorlibrary.utils.ui.FloatingButton;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PhotoSelectActivity extends PhotoBaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, PhotoListAdapter.CheckLisiner {
    private List<PhotoFolderInfo> mAllPhotoFolderList;
    private List<PhotoInfo> mCurPhotoList;
    private FloatingButton mFabOk;
    private FolderListAdapter mFolderListAdapter;
    private FunctionConfig mFunctionConfig;
    private GridView mGvPhotoList;
    private ImageView mIvBack;
    private ImageView mIvClear;
    private ImageView mIvFolderArrow;
    private LinearLayout mLlFolderPanel;
    private LinearLayout mLlTitle;
    private ListView mLvFolderList;
    private PhotoListAdapter mPhotoListAdapter;
    private ThemeConfig mThemeConfig;
    private RelativeLayout mTitlebar;
    private TextView mTvChooseCount;
    private ImageView mTvEmptyView;
    private TextView mTvSubTitle;
    private TextView mTvTitle;
    private final int HANLDER_TAKE_PHOTO_EVENT = 1000;
    private final int HANDLER_REFRESH_LIST_EVENT = 1002;
    private final int INTENT_TO_PREVIEW = 1003;
    private ArrayList<HashMap<String, PhotoInfo>> mSelectPhotoList = new ArrayList<>();
    private Handler mHanlder = new Handler() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1000) {
                PhotoSelectActivity.this.takeRefreshGallery((PhotoInfo) message.obj);
                PhotoSelectActivity.this.refreshSelectCount();
            } else if (message.what == 1002) {
                PhotoSelectActivity.this.refreshSelectCount();
                PhotoSelectActivity.this.mPhotoListAdapter.notifyDataSetChanged();
                PhotoSelectActivity.this.mFolderListAdapter.notifyDataSetChanged();
                if (((PhotoFolderInfo) PhotoSelectActivity.this.mAllPhotoFolderList.get(0)).getPhotoList() == null || ((PhotoFolderInfo) PhotoSelectActivity.this.mAllPhotoFolderList.get(0)).getPhotoList().size() == 0) {
                    PhotoSelectActivity.this.mTvEmptyView.setVisibility(0);
                }
                PhotoSelectActivity.this.mGvPhotoList.setEnabled(true);
                PhotoSelectActivity.this.mLlTitle.setEnabled(true);
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity, com.xckj.base.base.BaseActivitySimple
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFunctionConfig = FileSelect.getFunctionConfig();
        ThemeConfig galleryTheme = FileSelect.getGalleryTheme();
        this.mThemeConfig = galleryTheme;
        if (this.mFunctionConfig == null || galleryTheme == null) {
            resultFailure(getString(R.string.please_reopen_gf), true);
            return;
        }
        setContentView(R.layout.activity_photo_select);
        mPhotoTargetFolder = null;
        findViews();
        setListener();
        this.mAllPhotoFolderList = new ArrayList();
        FolderListAdapter folderListAdapter = new FolderListAdapter(this, this.mAllPhotoFolderList, this.mFunctionConfig);
        this.mFolderListAdapter = folderListAdapter;
        this.mLvFolderList.setAdapter((ListAdapter) folderListAdapter);
        this.mCurPhotoList = new ArrayList();
        HashMap hashMap = new HashMap();
        Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
        while (it.hasNext()) {
            hashMap.putAll(it.next());
        }
        PhotoListAdapter photoListAdapter = new PhotoListAdapter(this, this.mCurPhotoList, hashMap, this.mScreenWidth, this);
        this.mPhotoListAdapter = photoListAdapter;
        this.mGvPhotoList.setAdapter((ListAdapter) photoListAdapter);
        if (this.mFunctionConfig.isMutiSelect()) {
            this.mTvChooseCount.setVisibility(0);
            this.mFabOk.setVisibility(0);
        }
        setTheme();
        this.mGvPhotoList.setEmptyView(this.mTvEmptyView);
        refreshSelectCount();
        requestGalleryPermission();
    }

    private void setTheme() {
        this.mIvBack.setImageResource(this.mThemeConfig.getIconBack());
        if (this.mThemeConfig.getIconBack() == R.drawable.back_black) {
            this.mIvBack.setColorFilter(this.mThemeConfig.getTitleBarIconColor());
        }
        this.mIvFolderArrow.setImageResource(this.mThemeConfig.getIconFolderArrow());
        if (this.mThemeConfig.getIconFolderArrow() == R.drawable.ic_file_triangle_arrow) {
            this.mIvFolderArrow.setColorFilter(this.mThemeConfig.getTitleBarIconColor());
        }
        this.mIvClear.setImageResource(this.mThemeConfig.getIconClear());
        if (this.mThemeConfig.getIconClear() == R.drawable.ic_file_clear) {
            this.mIvClear.setColorFilter(this.mThemeConfig.getTitleBarIconColor());
        }
        this.mFabOk.setIcon(this.mThemeConfig.getIconFab());
        this.mTitlebar.setBackgroundColor(this.mThemeConfig.getTitleBarBgColor());
        this.mTvSubTitle.setTextColor(this.mThemeConfig.getTitleBarTextColor());
        this.mTvTitle.setTextColor(this.mThemeConfig.getTitleBarTextColor());
        this.mTvChooseCount.setTextColor(this.mThemeConfig.getTitleBarTextColor());
        this.mFabOk.setColorPressed(this.mThemeConfig.getFabPressedColor());
        this.mFabOk.setColorNormal(this.mThemeConfig.getFabNornalColor());
    }

    private void findViews() {
        this.mGvPhotoList = (GridView) findViewById(R.id.gv_photo_list);
        this.mLvFolderList = (ListView) findViewById(R.id.lv_folder_list);
        this.mTvSubTitle = (TextView) findViewById(R.id.tv_sub_title);
        this.mLlFolderPanel = (LinearLayout) findViewById(R.id.ll_folder_panel);
        this.mTvChooseCount = (TextView) findViewById(R.id.tv_choose_count);
        this.mIvBack = (ImageView) findViewById(R.id.iv_back);
        this.mFabOk = (FloatingButton) findViewById(R.id.fab_ok);
        this.mTvEmptyView = (ImageView) findViewById(R.id.tv_empty_view);
        this.mLlTitle = (LinearLayout) findViewById(R.id.ll_title);
        this.mIvClear = (ImageView) findViewById(R.id.iv_clear);
        this.mTitlebar = (RelativeLayout) findViewById(R.id.titlebar);
        this.mTvTitle = (TextView) findViewById(R.id.tv_title);
        this.mIvFolderArrow = (ImageView) findViewById(R.id.iv_folder_arrow);
    }

    private void setListener() {
        this.mLlTitle.setOnClickListener(this);
        this.mIvBack.setOnClickListener(this);
        this.mIvFolderArrow.setOnClickListener(this);
        this.mLvFolderList.setOnItemClickListener(this);
        this.mGvPhotoList.setOnItemClickListener(this);
        this.mFabOk.setOnClickListener(this);
        this.mIvClear.setOnClickListener(this);
    }

    protected void deleteSelect(int i) {
        Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
        while (it.hasNext()) {
            HashMap<String, PhotoInfo> next = it.next();
            try {
                Iterator<Map.Entry<String, PhotoInfo>> it2 = next.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry<String, PhotoInfo> next2 = it2.next();
                        if (next2.getValue() != null && next2.getValue().getPhotoId() == i) {
                            this.mSelectPhotoList.remove(next);
                            this.mPhotoListAdapter.removeSelect(next);
                            break;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        refreshAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        this.mHanlder.sendEmptyMessageDelayed(1002, 100L);
    }

    protected void takeRefreshGallery(PhotoInfo photoInfo, boolean z) {
        if (isFinishing() || photoInfo == null) {
            return;
        }
        Message obtainMessage = this.mHanlder.obtainMessage();
        obtainMessage.obj = photoInfo;
        obtainMessage.what = 1000;
        HashMap<String, PhotoInfo> hashMap = new HashMap<>();
        hashMap.put(photoInfo.getPhotoPath(), photoInfo);
        this.mSelectPhotoList.add(hashMap);
        this.mPhotoListAdapter.addSelect(hashMap);
        this.mHanlder.sendMessageDelayed(obtainMessage, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takeRefreshGallery(PhotoInfo photoInfo) {
        this.mCurPhotoList.add(0, photoInfo);
        this.mPhotoListAdapter.notifyDataSetChanged();
        List<PhotoInfo> photoList = this.mAllPhotoFolderList.get(0).getPhotoList();
        if (photoList == null) {
            photoList = new ArrayList<>();
        }
        photoList.add(0, photoInfo);
        this.mAllPhotoFolderList.get(0).setPhotoList(photoList);
        if (this.mFolderListAdapter.getSelectFolder() != null) {
            PhotoFolderInfo selectFolder = this.mFolderListAdapter.getSelectFolder();
            List<PhotoInfo> photoList2 = selectFolder.getPhotoList();
            if (photoList2 == null) {
                photoList2 = new ArrayList<>();
            }
            photoList2.add(0, photoInfo);
            if (photoList2.size() == 1) {
                selectFolder.setCoverPhoto(photoInfo);
            }
            this.mFolderListAdapter.getSelectFolder().setPhotoList(photoList2);
        } else {
            String parent = new File(photoInfo.getPhotoPath()).getParent();
            for (int i = 1; i < this.mAllPhotoFolderList.size(); i++) {
                PhotoFolderInfo photoFolderInfo = this.mAllPhotoFolderList.get(i);
                if (TextUtils.equals(parent, IsStringUtil.isEmpty(photoInfo.getPhotoPath()) ? null : new File(photoInfo.getPhotoPath()).getParent())) {
                    List<PhotoInfo> photoList3 = photoFolderInfo.getPhotoList();
                    if (photoList3 == null) {
                        photoList3 = new ArrayList<>();
                    }
                    photoList3.add(0, photoInfo);
                    photoFolderInfo.setPhotoList(photoList3);
                    if (photoList3.size() == 1) {
                        photoFolderInfo.setCoverPhoto(photoInfo);
                    }
                }
            }
        }
        this.mFolderListAdapter.notifyDataSetChanged();
    }

    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity
    protected void takeResult(PhotoInfo photoInfo) {
        Message obtainMessage = this.mHanlder.obtainMessage();
        obtainMessage.obj = photoInfo;
        obtainMessage.what = 1000;
        if (!this.mFunctionConfig.isMutiSelect()) {
            this.mSelectPhotoList.clear();
            HashMap<String, PhotoInfo> hashMap = new HashMap<>();
            hashMap.put(photoInfo.getPhotoPath(), photoInfo);
            this.mSelectPhotoList.add(hashMap);
            ArrayList<PhotoInfo> arrayList = new ArrayList<>();
            arrayList.add(photoInfo);
            resultData(arrayList);
            this.mHanlder.sendMessageDelayed(obtainMessage, 100L);
            return;
        }
        HashMap<String, PhotoInfo> hashMap2 = new HashMap<>();
        hashMap2.put(photoInfo.getPhotoPath(), photoInfo);
        this.mSelectPhotoList.add(hashMap2);
        this.mPhotoListAdapter.addSelect(hashMap2);
        this.mHanlder.sendMessageDelayed(obtainMessage, 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.ll_title || id == R.id.iv_folder_arrow) {
            if (this.mLlFolderPanel.getVisibility() == 0) {
                this.mLlFolderPanel.setVisibility(8);
                this.mLlFolderPanel.setAnimation(AnimationUtils.loadAnimation(this, R.anim.gf_flip_horizontal_out));
                return;
            }
            this.mLlFolderPanel.setAnimation(AnimationUtils.loadAnimation(this, R.anim.gf_flip_horizontal_in));
            this.mLlFolderPanel.setVisibility(0);
        } else if (id == R.id.iv_back) {
            if (this.mLlFolderPanel.getVisibility() == 0) {
                this.mLlTitle.performClick();
                return;
            }
            resultData(null);
            finish();
        } else if (id == R.id.fab_ok) {
            if (this.mSelectPhotoList.size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
                while (it.hasNext()) {
                    try {
                        for (Map.Entry<String, PhotoInfo> entry : it.next().entrySet()) {
                            arrayList.add(entry.getValue());
                        }
                    } catch (Exception unused) {
                    }
                }
                resultData(arrayList);
            }
        } else if (id == R.id.iv_clear) {
            Iterator<HashMap<String, PhotoInfo>> it2 = this.mSelectPhotoList.iterator();
            while (it2.hasNext()) {
                HashMap<String, PhotoInfo> next = it2.next();
                try {
                    Iterator<Map.Entry<String, PhotoInfo>> it3 = next.entrySet().iterator();
                    if (it3.hasNext()) {
                        it3.next();
                        this.mPhotoListAdapter.removeSelect(next);
                    }
                } catch (Exception unused2) {
                }
            }
            this.mSelectPhotoList.clear();
            this.mPhotoListAdapter.notifyDataSetChanged();
            refreshSelectCount();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView.getId() == R.id.lv_folder_list) {
            folderItemClick(i);
            return;
        }
        ArrayList<PhotoInfo> arrayList = new ArrayList<>();
        arrayList.addAll(this.mCurPhotoList);
        Intent intent = new Intent((Context) this, (Class<?>) PhotoPreviewActivity.class);
        DataHolder.getInstance().setPhotoInfoList(arrayList);
        DataHolder.getInstance().setmSelectPhotoList(this.mSelectPhotoList);
        intent.putExtra("page", i);
        intent.putExtra("isSelect", true);
        startActivityForResult(intent, 1003);
    }

    private void folderItemClick(int i) {
        this.mLlFolderPanel.setVisibility(8);
        this.mCurPhotoList.clear();
        PhotoFolderInfo photoFolderInfo = this.mAllPhotoFolderList.get(i);
        if (photoFolderInfo.getPhotoList() != null) {
            this.mCurPhotoList.addAll(photoFolderInfo.getPhotoList());
        }
        this.mPhotoListAdapter.notifyDataSetChanged();
        if (i == 0) {
            mPhotoTargetFolder = null;
        } else {
            PhotoInfo coverPhoto = photoFolderInfo.getCoverPhoto();
            if (coverPhoto != null && !IsStringUtil.isEmpty(coverPhoto.getPhotoPath())) {
                mPhotoTargetFolder = new File(coverPhoto.getPhotoPath()).getParent();
            } else {
                mPhotoTargetFolder = null;
            }
        }
        this.mTvSubTitle.setText(photoFolderInfo.getFolderName());
        this.mFolderListAdapter.setSelectFolder(photoFolderInfo);
        this.mFolderListAdapter.notifyDataSetChanged();
        if (this.mCurPhotoList.size() == 0) {
            this.mTvEmptyView.setVisibility(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0091, code lost:
        r11.mSelectPhotoList.remove(r5);
        r11.mPhotoListAdapter.removeSelect(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009b, code lost:
        r2 = true;
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void photoItemClick(View view, PhotoListAdapter.PhotoViewHolder photoViewHolder, int i) {
        ArrayList<HashMap<String, PhotoInfo>> arrayList;
        Exception e;
        boolean z;
        PhotoInfo photoInfo = this.mCurPhotoList.get(i);
        if (!this.mFunctionConfig.isMutiSelect()) {
            this.mSelectPhotoList.clear();
            HashMap<String, PhotoInfo> hashMap = new HashMap<>();
            hashMap.put(photoInfo.getPhotoPath(), photoInfo);
            this.mSelectPhotoList.add(hashMap);
            this.mPhotoListAdapter.addSelect(hashMap);
            ArrayList<PhotoInfo> arrayList2 = new ArrayList<>();
            arrayList2.add(photoInfo);
            resultData(arrayList2);
            return;
        }
        Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i2 = 0;
        while (true) {
            boolean z5 = true;
            if (!it.hasNext()) {
                break;
            }
            HashMap<String, PhotoInfo> next = it.next();
            try {
                Iterator<Map.Entry<String, PhotoInfo>> it2 = next.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Map.Entry<String, PhotoInfo> next2 = it2.next();
                    if ("video".equals(next2.getValue().getTypeFlag())) {
                        i2++;
                        z4 = true;
                    }
                    if (next2.getValue() != null && next2.getValue().getPhotoPath().equals(photoInfo.getPhotoPath())) {
                        try {
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            z3 = z5;
                        }
                    }
                }
            } catch (Exception e3) {
                z5 = z3;
                e = e3;
            }
            if (z) {
                break;
            }
        }
        if (!z3) {
            if (!this.mFunctionConfig.isEnableVideo() && "video".equals(photoInfo.getTypeFlag())) {
                toast(getString(R.string.cannot_select_video));
                return;
            } else if (("video".equals(photoInfo.getTypeFlag()) && !z4 && (arrayList = this.mSelectPhotoList) != null && arrayList.size() > 0) || ("image".equals(photoInfo.getTypeFlag()) && z4)) {
                toast(getString(R.string.image_and_video_is_conflict));
                return;
            } else if (this.mFunctionConfig.isMutiSelect() && this.mSelectPhotoList.size() == this.mFunctionConfig.getMaxSize()) {
                toast(getString(R.string.select_max_tips));
                return;
            } else if (i2 > 0 && "video".equals(photoInfo.getTypeFlag())) {
                toast(getString(R.string.video_is_one_and_only));
                return;
            } else {
                HashMap<String, PhotoInfo> hashMap2 = new HashMap<>();
                hashMap2.put(photoInfo.getPhotoPath(), photoInfo);
                this.mSelectPhotoList.add(hashMap2);
                this.mPhotoListAdapter.addSelect(hashMap2);
                z2 = true;
            }
        }
        refreshSelectCount();
        if (photoViewHolder == null) {
            photoViewHolder = (PhotoListAdapter.PhotoViewHolder) view.getTag();
        }
        if (photoViewHolder == null) {
            this.mPhotoListAdapter.notifyDataSetChanged();
        } else if (z2) {
            photoViewHolder.getmIvCheck().setBackgroundColor(this.mThemeConfig.getCheckSelectedColor());
        } else {
            photoViewHolder.getmIvCheck().setBackgroundColor(this.mThemeConfig.getCheckNornalColor());
        }
    }

    public void refreshSelectCount() {
        this.mTvChooseCount.setText(getString(R.string.selected, new Object[]{Integer.valueOf(this.mSelectPhotoList.size()), Integer.valueOf(this.mFunctionConfig.getMaxSize())}));
        if (this.mSelectPhotoList.size() > 0 && this.mFunctionConfig.isMutiSelect()) {
            this.mIvClear.setVisibility(0);
        } else {
            this.mIvClear.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class AnonymousClass2 implements ISAlertDialog.OnClickListener {
        AnonymousClass2() {
        }

        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with((Activity) PhotoSelectActivity.this).permission(Permission.READ_EXTERNAL_STORAGE).onGranted(new Action() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.2.2
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    File[] listFiles = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
                    Log.i("MediaStoreActivity", "onAction" + listFiles[0].getAbsolutePath());
                    PhotoSelectActivity.this.getPhotos();
                }
            }).onDenied(new Action() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.2.1
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    final SettingService permissionSetting = AndPermission.permissionSetting((Activity) PhotoSelectActivity.this);
                    ISAlertDialog createDialog = ISAlertDialog.createDialog(PhotoSelectActivity.this, R.string.toast_tishi, PhotoSelectActivity.this.getString(R.string.permission_no_write_sdcard_file_select), R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.2.1.1
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            permissionSetting.execute();
                            iSAlertDialog2.dismiss();
                        }
                    }, R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.2.1.2
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            iSAlertDialog2.dismiss();
                        }
                    });
                    createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.2.1.3
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            PhotoSelectActivity.this.resultData(null);
                            PhotoSelectActivity.this.finish();
                        }
                    });
                    createDialog.setCancelable(false);
                    createDialog.show();
                }
            }).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void requestGalleryPermission() {
        if (ContextCompat.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) != 0) {
            PermissionDialog.showPermissionDialog((Activity) this, getString(R.string.permission_no_write_sdcard_file_select), (ISAlertDialog.OnClickListener) new AnonymousClass2(), new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.3
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    PhotoSelectActivity.this.resultData(null);
                    PhotoSelectActivity.this.finish();
                }
            });
            return;
        }
        File[] listFiles = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
        Log.i("MediaStoreActivity", "onAction" + listFiles[0].getAbsolutePath());
        getPhotos();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.xckj.fileselectorlibrary.activity.PhotoSelectActivity$4] */
    public void getPhotos() {
        this.mGvPhotoList.setEnabled(false);
        this.mLlTitle.setEnabled(false);
        new Thread() { // from class: com.xckj.fileselectorlibrary.activity.PhotoSelectActivity.4
            /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.xckj.fileselectorlibrary.activity.PhotoSelectActivity] */
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                PhotoSelectActivity.this.mAllPhotoFolderList.clear();
                ?? r0 = PhotoSelectActivity.this;
                List<PhotoFolderInfo> allPhotoFolder = PhotoTools.getAllPhotoFolder(r0, ((PhotoSelectActivity) r0).mSelectPhotoList);
                PhotoSelectActivity.this.mAllPhotoFolderList.addAll(allPhotoFolder);
                PhotoSelectActivity.this.mCurPhotoList.clear();
                if (allPhotoFolder.size() > 0 && allPhotoFolder.get(0).getPhotoList() != null) {
                    PhotoSelectActivity.this.mCurPhotoList.addAll(allPhotoFolder.get(0).getPhotoList());
                }
                PhotoSelectActivity.this.refreshAdapter();
            }
        }.start();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            resultData(null);
            if (this.mLlFolderPanel.getVisibility() == 0) {
                this.mLlTitle.performClick();
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseActivitySimple
    public void onResume() {
        super.onResume();
    }

    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (FileSelect.getCoreConfig().getImageLoader() != null) {
            FileSelect.getCoreConfig().getImageLoader().clearMemoryCache();
        }
    }

    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity, com.xckj.base.base.BaseActivitySimple
    protected void onDestroy() {
        super.onDestroy();
        mPhotoTargetFolder = null;
        this.mSelectPhotoList.clear();
        System.gc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.fileselectorlibrary.activity.PhotoBaseActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 1003) {
            this.mSelectPhotoList = DataHolder.getInstance().getmSelectPhotoList();
            HashMap hashMap = new HashMap();
            Iterator<HashMap<String, PhotoInfo>> it = this.mSelectPhotoList.iterator();
            while (it.hasNext()) {
                hashMap.putAll(it.next());
            }
            PhotoListAdapter photoListAdapter = new PhotoListAdapter(this, this.mCurPhotoList, hashMap, this.mScreenWidth, this);
            this.mPhotoListAdapter = photoListAdapter;
            this.mGvPhotoList.setAdapter((ListAdapter) photoListAdapter);
            refreshSelectCount();
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoListAdapter.CheckLisiner
    public void photoCheck(PhotoListAdapter.PhotoViewHolder photoViewHolder, int i) {
        photoItemClick(null, photoViewHolder, i);
    }
}