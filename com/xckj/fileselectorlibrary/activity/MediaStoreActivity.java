package com.xckj.fileselectorlibrary.activity;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseAppCompatActivitySimple;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.adapter.PublicTabViewPagerAdapter;
import com.xckj.fileselectorlibrary.fragments.AudioDataFragment;
import com.xckj.fileselectorlibrary.fragments.DocumentDataFragment;
import com.xckj.fileselectorlibrary.fragments.FolderDataFragment;
import com.xckj.fileselectorlibrary.fragments.ImageDataFragment;
import com.xckj.fileselectorlibrary.fragments.VideoDataFragment;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.selector.FileExtendFilter;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MediaStoreActivity extends BaseAppCompatActivitySimple {
    private int colorAccent;
    private String fileSelectType;
    private String fileSuffixType;
    private TextView finishView;
    private UpdateUIReceiver mReceiver;
    private RelativeLayout multipleLayout;
    private TextView selectNumView;
    private TabLayout tlFile;
    private ViewPager vpFile;
    private List<String> mTabTitle = new ArrayList();
    private List<Fragment> mFragment = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xckj.base.base.BaseAppCompatActivitySimple
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_folder);
        this.colorAccent = getIntent().getIntExtra("colorAccent", UIUtils.getColor(this, R.color.default_color_accent));
        String stringExtra = getIntent().getStringExtra("fileType");
        FileSelectorUtil.maxSelectCount = getIntent().getIntExtra("maxCount", 1);
        if (!IsStringUtil.isEmpty(stringExtra) && stringExtra.contains("/")) {
            String[] split = stringExtra.split("/");
            if (split.length >= 2) {
                this.fileSelectType = split[0];
                this.fileSuffixType = split[1];
            } else {
                this.fileSelectType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
                this.fileSuffixType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
            }
        }
        if (IsStringUtil.isEmpty(this.fileSelectType)) {
            this.fileSelectType = FileSelectorUtil.FILE_SELECT_TYPE_ALL;
        }
        this.tlFile = findViewById(R.id.tl_file);
        this.vpFile = findViewById(R.id.vp_file);
        this.finishView = (TextView) findViewById(R.id.text_finish_select);
        this.selectNumView = (TextView) findViewById(R.id.text_select_number);
        this.multipleLayout = (RelativeLayout) findViewById(R.id.layout_multiple);
        FileSelectorUtil.cleanFileInfo();
        CheckPermissions();
        this.mReceiver = new UpdateUIReceiver(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(FileSelectorUtil.RECEIVER_CHANGE_SELECT_NUM);
        registerReceiver(this.mReceiver, intentFilter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void CheckPermissions() {
        if (Build.VERSION.SDK_INT >= 30) {
            if (Environment.isExternalStorageManager()) {
                File[] listFiles = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
                Log.i("MediaStoreActivity", "onAction" + listFiles[0].getAbsolutePath());
                initData();
                initViews();
                return;
            }
            try {
                Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setData(Uri.parse(String.format("package:%s", getApplicationContext().getPackageName())));
                startActivityForResult(intent, FileSelectorUtil.REQUEST_CODE_REQUEST_PERMISSION);
            } catch (Exception unused) {
                Intent intent2 = new Intent();
                intent2.setAction("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
                startActivityForResult(intent2, FileSelectorUtil.REQUEST_CODE_REQUEST_PERMISSION);
            }
        } else if (ContextCompat.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) != 0) {
            PermissionDialog.showPermissionDialog((Activity) this, getString(R.string.permission_no_write_sdcard_file_select), (ISAlertDialog.OnClickListener) new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.2
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    MediaStoreActivity.this.finish();
                }
            });
        } else {
            File[] listFiles2 = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
            Log.i("MediaStoreActivity", "onAction" + listFiles2[0].getAbsolutePath());
            initData();
            initViews();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xckj.fileselectorlibrary.activity.MediaStoreActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with((Activity) MediaStoreActivity.this).permission(Permission.READ_EXTERNAL_STORAGE).onGranted(new Action() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.1.2
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    File[] listFiles = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
                    Log.i("MediaStoreActivity", "onAction" + listFiles[0].getAbsolutePath());
                    MediaStoreActivity.this.initData();
                    MediaStoreActivity.this.initViews();
                }
            }).onDenied(new Action() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.1.1
                @Override // com.yanzhenjie.permission.Action
                public void onAction(List<String> list) {
                    final SettingService permissionSetting = AndPermission.permissionSetting((Activity) MediaStoreActivity.this);
                    ISAlertDialog createDialog = ISAlertDialog.createDialog(MediaStoreActivity.this, R.string.toast_tishi, MediaStoreActivity.this.getString(R.string.permission_no_write_sdcard_file_select), R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.1.1.1
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            permissionSetting.execute();
                            iSAlertDialog2.dismiss();
                        }
                    }, R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.1.1.2
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            iSAlertDialog2.dismiss();
                        }
                    });
                    createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.1.1.3
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface) {
                            MediaStoreActivity.this.finish();
                        }
                    });
                    createDialog.setCancelable(false);
                    createDialog.show();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initViews() {
        this.tlFile.setSelectedTabIndicatorColor(this.colorAccent);
        if (FileSelectorUtil.maxSelectCount > 1) {
            this.multipleLayout.setVisibility(0);
        } else {
            this.multipleLayout.setVisibility(8);
        }
        this.finishView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                ArrayList<FileInfo> fileInfoData = FileSelectorUtil.getFileInfoData();
                for (int i = 0; i < fileInfoData.size(); i++) {
                    arrayList.add(fileInfoData.get(i).getFilePath());
                }
                Intent intent = new Intent();
                intent.putExtra("pathList", arrayList);
                MediaStoreActivity.this.setResult(-1, intent);
                FileSelectorUtil.cleanFileInfo();
                MediaStoreActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void initData() {
        char c;
        this.mTabTitle = new ArrayList();
        this.mFragment = new ArrayList();
        String str = this.fileSelectType;
        switch (str.hashCode()) {
            case 42:
                if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_ALL)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 93166550:
                if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_AUDIO)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 100313435:
                if (str.equals("image")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 112202875:
                if (str.equals("video")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 861720859:
                if (str.equals(FileSelectorUtil.FILE_SELECT_TYPE_DOCUMENT)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            addImageFragment(this.fileSuffixType);
            addAllFileFragment(this.fileSelectType + "/" + this.fileSuffixType);
        } else if (c == 1) {
            addPocumentFragment(this.fileSuffixType);
            addAllFileFragment(this.fileSelectType + "/" + this.fileSuffixType);
        } else if (c == 2) {
            addAudioFragment(this.fileSuffixType);
            addAllFileFragment(this.fileSelectType + "/" + this.fileSuffixType);
        } else if (c == 3) {
            addVideoFragment(this.fileSuffixType);
            addAllFileFragment(this.fileSelectType + "/" + this.fileSuffixType);
        } else {
            addImageFragment(null);
            addPocumentFragment(null);
            addAudioFragment(null);
            addVideoFragment(null);
            addAllFileFragment("*/*");
        }
        this.vpFile.setAdapter(new PublicTabViewPagerAdapter(getSupportFragmentManager(), this.mFragment, this.mTabTitle));
        this.tlFile.setupWithViewPager(this.vpFile);
        this.tlFile.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.xckj.fileselectorlibrary.activity.MediaStoreActivity.4
            public void onTabReselected(TabLayout.Tab tab) {
            }

            public void onTabSelected(TabLayout.Tab tab) {
                tab.setCustomView((View) null);
                MediaStoreActivity.this.vpFile.setCurrentItem(tab.getPosition());
                View inflate = LayoutInflater.from(MediaStoreActivity.this).inflate(R.layout.layout_tab_item_cheked, (ViewGroup) null);
                ((TextView) inflate.findViewById(R.id.tab_text)).setText(tab.getText());
                tab.setCustomView(inflate);
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                tab.setCustomView((View) null);
                View inflate = LayoutInflater.from(MediaStoreActivity.this).inflate(R.layout.layout_tab_item_uncheked, (ViewGroup) null);
                ((TextView) inflate.findViewById(R.id.tab_text)).setText(tab.getText());
                tab.setCustomView(inflate);
            }
        });
        TabLayout tabLayout = this.tlFile;
        if (tabLayout == null || tabLayout.getTabCount() <= 0) {
            return;
        }
        TabLayout tabLayout2 = this.tlFile;
        tabLayout2.getTabAt(tabLayout2.getTabCount() - 1).select();
        this.tlFile.getTabAt(0).select();
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != FileSelectorUtil.REQUEST_CODE_REQUEST_PERMISSION || Build.VERSION.SDK_INT < 30) {
            return;
        }
        if (Environment.isExternalStorageManager()) {
            File[] listFiles = Environment.getExternalStorageDirectory().listFiles(new FileExtendFilter(new ArrayList()));
            Log.i("MediaStoreActivity", "onAction" + listFiles[0].getAbsolutePath());
            initData();
            initViews();
            return;
        }
        showToastMsg(R.string.permission_can_not_get_all_file);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.base.BaseAppCompatActivitySimple
    public void onDestroy() {
        super.onDestroy();
        UpdateUIReceiver updateUIReceiver = this.mReceiver;
        if (updateUIReceiver != null) {
            unregisterReceiver(updateUIReceiver);
        }
    }

    private void addImageFragment(String str) {
        this.mTabTitle.add(getString(R.string.file_type_image));
        ImageDataFragment imageDataFragment = new ImageDataFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_image", true);
        if (!IsStringUtil.isEmpty(str)) {
            bundle.putString("fileFilter", str);
        }
        imageDataFragment.setArguments(bundle);
        this.mFragment.add(imageDataFragment);
    }

    private void addPocumentFragment(String str) {
        this.mTabTitle.add(getString(R.string.file_type_document));
        DocumentDataFragment documentDataFragment = new DocumentDataFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_image", false);
        if (!IsStringUtil.isEmpty(str)) {
            bundle.putString("fileFilter", str);
        }
        documentDataFragment.setArguments(bundle);
        this.mFragment.add(documentDataFragment);
    }

    private void addAudioFragment(String str) {
        this.mTabTitle.add(getString(R.string.file_type_audio));
        AudioDataFragment audioDataFragment = new AudioDataFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_image", false);
        if (!IsStringUtil.isEmpty(str)) {
            bundle.putString("fileFilter", str);
        }
        audioDataFragment.setArguments(bundle);
        this.mFragment.add(audioDataFragment);
    }

    private void addVideoFragment(String str) {
        this.mTabTitle.add(getString(R.string.file_type_video));
        VideoDataFragment videoDataFragment = new VideoDataFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_image", true);
        if (!IsStringUtil.isEmpty(str)) {
            bundle.putString("fileFilter", str);
        }
        videoDataFragment.setArguments(bundle);
        this.mFragment.add(videoDataFragment);
    }

    private void addAllFileFragment(String str) {
        this.mTabTitle.add(getString(R.string.file_type_all));
        FolderDataFragment folderDataFragment = new FolderDataFragment();
        Bundle bundle = new Bundle();
        bundle.putString("fileType", str);
        folderDataFragment.setArguments(bundle);
        this.mFragment.add(folderDataFragment);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class UpdateUIReceiver extends BroadcastReceiver {
        private UpdateUIReceiver() {
        }

        /* synthetic */ UpdateUIReceiver(MediaStoreActivity mediaStoreActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (FileSelectorUtil.RECEIVER_CHANGE_SELECT_NUM.equals(intent.getAction())) {
                MediaStoreActivity.this.setSelectNum();
                for (Fragment fragment : MediaStoreActivity.this.mFragment) {
                    if (fragment instanceof ImageDataFragment) {
                        ((ImageDataFragment) fragment).changeFileSelect();
                    }
                    if (fragment instanceof DocumentDataFragment) {
                        ((DocumentDataFragment) fragment).changeFileSelect();
                    }
                    if (fragment instanceof AudioDataFragment) {
                        ((AudioDataFragment) fragment).changeFileSelect();
                    }
                    if (fragment instanceof VideoDataFragment) {
                        ((VideoDataFragment) fragment).changeFileSelect();
                    }
                }
            }
        }
    }

    public void setSelectNum() {
        TextView textView = this.selectNumView;
        textView.setText(FileSelectorUtil.getFileInfoCount() + "/" + FileSelectorUtil.maxSelectCount);
    }
}