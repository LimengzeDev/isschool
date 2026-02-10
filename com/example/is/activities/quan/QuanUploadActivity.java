package com.example.is.activities.quan;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.media.VideoPlayActivity;
import com.example.is.adapter.quan.AddGridAdapter;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.QuanUploadPresenter;
import com.example.is.utils.ui.QuanPhotoPopuwindowUtil;
import com.example.is.view.IQuanUploadView;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.GridViewInListUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.ImageTextViewUtil;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.activities.CameraActivity;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.fileselectorlibrary.activity.PhotoPreviewActivity;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.DataHolder;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.PhotoUtils;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class QuanUploadActivity extends BaseMVPActivity<IQuanUploadView, QuanUploadPresenter> implements IQuanUploadView {
    private String activityType;
    private AddGridAdapter adapter;
    private TextView backBtn;
    private GridViewInListUtil gridView;
    private EditText inpuText;
    private LinearLayout layout;
    private PopupWindow mSoftKeyboardTopPopupWindow;
    private TextView numLimitTv;
    private QuanPhotoPopuwindowUtil popuwindows;
    private String schoolID;
    private String schoolIP;
    private int size;
    private ImageTextViewUtil titleView;
    private TextView uploadQuan;
    private String uploadQuanziUrl;
    private String userID;
    private ArrayList<String> selectPaths = new ArrayList<>();
    private ArrayList<PhotoInfo> selectPhotoInfo = new ArrayList<>();
    private int uploadState = 0;
    private boolean mIsSoftKeyBoardShowing = false;
    private int totalHeight = 0;
    private int fileType = 1;
    private View.OnClickListener itemsOnClicks = new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == 2131361909) {
                QuanUploadActivity.this.popuwindows.dismiss();
            } else if (id == 2131361929) {
                QuanUploadActivity.this.popuwindows.dismiss();
                QuanUploadActivity.this.gotoSelectPhoto();
            } else if (id != 2131361945) {
            } else {
                QuanUploadActivity.this.popuwindows.dismiss();
                QuanUploadActivity.this.totoCamera();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void showKeyboardTopPopupWindow(int i, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_quan_upload);
        this.activityType = getIntent().getStringExtra("activity_type");
        this.selectPaths.add("add_camera_flag");
        this.selectPaths.add("add_select_flag");
        this.size = 0;
        findViews();
        setListener();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        this.uploadQuanziUrl = this.schoolIP + getString(R.string.method_upload_quanzi);
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void findViews() {
        this.titleView = findViewById(2131362902);
        TextView textView = (TextView) findViewById(2131362903);
        this.backBtn = textView;
        textView.setText(2131820797);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.titleView.setText((int) R.string.quanzi_upload_title);
        this.numLimitTv = (TextView) findViewById(R.id.num_limit);
        this.inpuText = (EditText) findViewById(R.id.et_quan_content);
        this.uploadQuan = (TextView) findViewById(R.id.optionText);
        this.gridView = findViewById(R.id.gd_quan_images);
        this.uploadQuan.setVisibility(0);
        this.uploadQuan.setText(getString(R.string.quanzi_add_upload));
        AddGridAdapter addGridAdapter = new AddGridAdapter(this.selectPaths, this);
        this.adapter = addGridAdapter;
        this.gridView.setAdapter(addGridAdapter);
    }

    private void setListener() {
        this.uploadQuan.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!FastDoubleClickUtil.fastDoubleClick() && QuanUploadActivity.this.uploadState == 0) {
                    QuanUploadActivity.this.upload();
                }
            }
        });
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanUploadActivity.this.showCloseAlert();
            }
        });
        this.inpuText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.quan.QuanUploadActivity.3
            private CharSequence newStr;
            private int oldCount;
            private int oldStart;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.newStr = charSequence;
                this.oldCount = i3;
                this.oldStart = i;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (this.newStr.length() > 300) {
                    QuanUploadActivity.this.showToastMsg(R.string.toast_long_out_quanzi);
                    int i = this.oldStart;
                    editable.delete(i, this.oldCount + i);
                    QuanUploadActivity.this.inpuText.setText(editable);
                }
                TextView textView = QuanUploadActivity.this.numLimitTv;
                textView.setText(editable.length() + "/300");
                if (editable.length() >= 300) {
                    QuanUploadActivity.this.numLimitTv.setTextColor(SupportMenu.CATEGORY_MASK);
                } else {
                    QuanUploadActivity.this.numLimitTv.setTextColor(Color.rgb(153, 153, 153));
                }
            }
        });
        this.gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.4
            /* JADX WARN: Type inference failed for: r0v0, types: [com.example.is.activities.quan.QuanUploadActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r7v1, types: [android.content.Context, com.example.is.activities.quan.QuanUploadActivity] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                ?? r7 = QuanUploadActivity.this;
                SoftInputUtil.hideSoftInput((Context) r7, ((QuanUploadActivity) r7).inpuText);
                if ("add_camera_flag".equals(QuanUploadActivity.this.adapter.getItem(i))) {
                    QuanUploadActivity.this.totoCamera();
                } else if ("add_select_flag".equals(QuanUploadActivity.this.adapter.getItem(i))) {
                    QuanUploadActivity.this.gotoSelectPhoto();
                } else if (QuanUploadActivity.this.fileType == 2) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("needDelete", true);
                    hashMap.put("needfull", false);
                    hashMap.put("controller", false);
                    hashMap.put("needBack", true);
                    hashMap.put("click_close", false);
                    ?? r0 = QuanUploadActivity.this;
                    VideoPlayActivity.startActivity(r0, (String) ((QuanUploadActivity) r0).selectPaths.get(i), null, 0, hashMap, 18544);
                } else {
                    Intent intent = new Intent((Context) QuanUploadActivity.this, (Class<?>) PhotoPreviewActivity.class);
                    intent.putExtra("isSelect", false);
                    intent.putExtra("page", i);
                    DataHolder.getInstance().setPhotoInfoList(QuanUploadActivity.this.selectPhotoInfo);
                    QuanUploadActivity.this.startActivityForResult(intent, 1529);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showCloseAlert() {
        if (IsStringUtil.isEmpty(this.inpuText.getText()) && this.size <= 0) {
            SoftInputUtil.hideSoftInput(this, (View) null);
            finish();
            return;
        }
        showDialogWithTwoBtn(getString(R.string.alert_confirm_cancel_write), getString(2131820797), new DialogInterface.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }, getString(2131820897), new DialogInterface.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SoftInputUtil.hideSoftInput(QuanUploadActivity.this, (View) null);
                QuanUploadActivity.this.finish();
            }
        });
    }

    protected void scrollVertical(final ScrollView scrollView, final int i) {
        scrollView.postDelayed(new Runnable() { // from class: com.example.is.activities.quan.QuanUploadActivity.7
            @Override // java.lang.Runnable
            public void run() {
                scrollView.scrollTo(0, i);
            }
        }, 100L);
    }

    protected void scrollToShowSubmitBtn(final ScrollView scrollView) {
        getWindow().setSoftInputMode(16);
        scrollView.postDelayed(new Runnable() { // from class: com.example.is.activities.quan.QuanUploadActivity.8
            @Override // java.lang.Runnable
            public void run() {
                QuanUploadActivity quanUploadActivity = QuanUploadActivity.this;
                ScrollView scrollView2 = scrollView;
                quanUploadActivity.scrollVertical(scrollView2, scrollView2.getHeight());
            }
        }, 100L);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            showCloseAlert();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showPop() {
        SoftInputUtil.hideSoftInput(this, (View) null);
        QuanPhotoPopuwindowUtil quanPhotoPopuwindowUtil = new QuanPhotoPopuwindowUtil(this, this.itemsOnClicks);
        this.popuwindows = quanPhotoPopuwindowUtil;
        quanPhotoPopuwindowUtil.showAtLocation(this.titleView, 81, 0, 0);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 1529) {
                this.selectPhotoInfo = DataHolder.getInstance().getPhotoInfoList();
                this.selectPaths.clear();
                for (int i3 = 0; i3 < this.selectPhotoInfo.size(); i3++) {
                    if (FileUtils.isBitmapFile(this.selectPhotoInfo.get(i3).getPhotoPath())) {
                        this.selectPaths.add(this.selectPhotoInfo.get(i3).getPhotoPath());
                    } else {
                        showToastMsg(R.string.toast_image_nonsupport);
                    }
                }
                if (this.selectPaths.size() < 9) {
                    if (this.fileType == 2) {
                        this.size = this.selectPaths.size();
                    } else {
                        if (this.selectPaths.size() >= 0) {
                            this.selectPaths.add("add_camera_flag");
                            this.selectPaths.add("add_select_flag");
                        }
                        this.size = this.selectPaths.size() - 2;
                    }
                } else {
                    this.size = 9;
                }
                this.adapter.notifyDataSetChanged();
            } else if (i == 7854) {
                this.fileType = intent.getIntExtra("file_type", 1);
                String stringExtra = intent.getStringExtra("file_path");
                if (this.fileType == 2) {
                    this.adapter.setIsVideo(true);
                    this.selectPaths.clear();
                    this.selectPaths.add(stringExtra);
                    this.size = this.selectPaths.size();
                    this.adapter.notifyDataSetChanged();
                } else {
                    PhotoInfo photoInfo = new PhotoInfo();
                    photoInfo.setTypeFlag("image");
                    photoInfo.setPhotoId(PhotoUtils.getRandom(10000, 99999));
                    photoInfo.setPhotoPath(stringExtra);
                    photoInfo.setThumbPath(stringExtra);
                    this.selectPhotoInfo.add(photoInfo);
                    this.selectPaths.clear();
                    for (int i4 = 0; i4 < this.selectPhotoInfo.size(); i4++) {
                        this.selectPaths.add(this.selectPhotoInfo.get(i4).getPhotoPath());
                    }
                    if (this.selectPaths.size() < 9) {
                        if (this.fileType == 2) {
                            this.size = this.selectPaths.size();
                        } else {
                            this.selectPaths.add("add_camera_flag");
                            this.selectPaths.add("add_select_flag");
                            this.size = this.selectPaths.size() - 2;
                        }
                    } else {
                        this.size = 9;
                    }
                    this.adapter.setIsVideo(false);
                    this.adapter.notifyDataSetChanged();
                }
            } else if (i == 18544) {
                this.fileType = 1;
                this.selectPaths.clear();
                this.selectPhotoInfo.clear();
                this.selectPaths.add("add_camera_flag");
                this.selectPaths.add("add_select_flag");
                this.size = 0;
                this.adapter.setIsVideo(false);
                this.adapter.notifyDataSetChanged();
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upload() {
        ArrayList<String> arrayList;
        int size = this.selectPaths.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if ((this.selectPaths.get(size) != null && "add_camera_flag".equals(this.selectPaths.get(size))) || (this.selectPaths.get(size) != null && "add_select_flag".equals(this.selectPaths.get(size)))) {
                this.selectPaths.remove(size);
            }
        }
        String obj = this.inpuText.getText().toString();
        if (IsStringUtil.isEmpty(obj.replaceAll(" ", "")) && ((arrayList = this.selectPaths) == null || arrayList.size() == 0)) {
            showToastMsg(R.string.toast_null_quanzi);
            this.selectPaths.add("add_camera_flag");
            this.selectPaths.add("add_select_flag");
        } else if (obj.length() > 300) {
            showToastMsg(R.string.toast_long_out_quanzi);
        } else {
            ((QuanUploadPresenter) this.p).uploadQuanzi(this.uploadQuanziUrl, this.schoolID + "_" + this.userID, obj, this.selectPaths, this.fileType, this.activityType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanUploadView
    public void showDialogWithTwoBtn(String str, String str2, final DialogInterface.OnClickListener onClickListener, String str3, final DialogInterface.OnClickListener onClickListener2) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setNegativeButton(str2, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.10
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                onClickListener.onClick(iSAlertDialog2, -2);
            }
        });
        iSAlertDialog.setPositiveButton(str3, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.11
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                onClickListener2.onClick(iSAlertDialog2, -1);
            }
        });
        iSAlertDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanUploadView
    public void onUploadSuccess() {
        showToastMsg(R.string.toast_upload_succ);
        SoftInputUtil.hideSoftInput(this, (View) null);
        hideLoading();
        finish();
        QuanActivity.startActivity((Context) this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanUploadView
    public void showUploadProgress() {
        this.progressDialog = new ProgressDialog(this);
        this.progressDialog.setProgressStyle(1);
        this.progressDialog.setMessage(getString(R.string.uploading));
        this.progressDialog.setCancelable(false);
        this.progressDialog.setCanceledOnTouchOutside(false);
        this.progressDialog.show();
    }

    @Override // com.example.is.view.IQuanUploadView
    public void OnUploadProgress(double d) {
        if (this.progressDialog == null || !this.progressDialog.isShowing()) {
            return;
        }
        this.progressDialog.setProgress((int) (d * 100.0d));
    }

    @Override // com.example.is.view.IQuanUploadView
    public void setUploadState(int i) {
        this.uploadState = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public QuanUploadPresenter m158createPersenter() {
        return new QuanUploadPresenter(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void totoCamera() {
        if (9 - this.size <= 0) {
            showToastMsg(R.string.select_max_tips);
        } else if (Build.VERSION.SDK_INT >= 30) {
            SoftInputUtil.hideSoftInput(this, (View) null);
            if (this.size <= 0) {
                CameraActivity.startActivity(this, 1);
            } else if (this.fileType == 2) {
                CameraActivity.startActivity(this, 2);
            } else {
                CameraActivity.startActivity(this, 0);
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821574), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.12
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(QuanUploadActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.2
                        public void onAction(List<String> list) {
                            SoftInputUtil.hideSoftInput(QuanUploadActivity.this, (View) null);
                            if (QuanUploadActivity.this.size > 0) {
                                if (QuanUploadActivity.this.fileType == 2) {
                                    CameraActivity.startActivity(QuanUploadActivity.this, 2);
                                    return;
                                } else {
                                    CameraActivity.startActivity(QuanUploadActivity.this, 0);
                                    return;
                                }
                            }
                            CameraActivity.startActivity(QuanUploadActivity.this, 1);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(QuanUploadActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(QuanUploadActivity.this);
                                ISAlertDialog.createDialog(QuanUploadActivity.this, 2131820695, QuanUploadActivity.this.getString(2131821555), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.execute();
                                        iSAlertDialog2.dismiss();
                                    }
                                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.cancel();
                                        iSAlertDialog2.dismiss();
                                    }
                                }).show();
                            } else {
                                ToastUtil.showToast(QuanUploadActivity.this, 2131821555);
                            }
                            if (AndPermission.hasAlwaysDeniedPermission(QuanUploadActivity.this, new String[]{"android.permission.RECORD_AUDIO"})) {
                                final SettingService permissionSetting2 = AndPermission.permissionSetting(QuanUploadActivity.this);
                                ISAlertDialog.createDialog(QuanUploadActivity.this, 2131820695, QuanUploadActivity.this.getString(2131821550), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.1.3
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting2.execute();
                                        iSAlertDialog2.dismiss();
                                    }
                                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.12.1.4
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting2.cancel();
                                        iSAlertDialog2.dismiss();
                                    }
                                }).show();
                                return;
                            }
                            QuanUploadActivity.this.showToastMsg(2131821550);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            SoftInputUtil.hideSoftInput(this, (View) null);
            if (this.size <= 0) {
                CameraActivity.startActivity(this, 1);
            } else if (this.fileType == 2) {
                CameraActivity.startActivity(this, 2);
            } else {
                CameraActivity.startActivity(this, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void gotoSelectPhoto() {
        int i = this.size;
        if (9 - i <= 0) {
            showToastMsg(R.string.select_max_tips);
            return;
        }
        final boolean z = true;
        if (i >= 1 && this.fileType == 2) {
            showToastMsg(R.string.can_not_video_and_photo);
            return;
        }
        if (i > 0 && this.fileType != 2) {
            z = false;
        }
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821569), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.13
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(QuanUploadActivity.this).permission(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.quan.QuanUploadActivity.13.2
                        public void onAction(List<String> list) {
                            QuanUploadActivity.this.openDCIM(z);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.quan.QuanUploadActivity.13.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(QuanUploadActivity.this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(QuanUploadActivity.this);
                                ISAlertDialog.createDialog(QuanUploadActivity.this, 2131820695, QuanUploadActivity.this.getString(2131821569), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.13.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.execute();
                                        iSAlertDialog2.dismiss();
                                    }
                                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanUploadActivity.13.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.cancel();
                                        iSAlertDialog2.dismiss();
                                    }
                                }).show();
                                return;
                            }
                            QuanUploadActivity.this.showToastMsg(2131821569);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            openDCIM(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openDCIM(boolean z) {
        FileSelect.openGalleryMuti(1527, new FunctionConfig.Builder().setMutiSelectMaxSize(9 - this.size).setEnableVideo(z).build(), new FileSelect.OnHanlderResultCallback() { // from class: com.example.is.activities.quan.QuanUploadActivity.14
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v26, types: [boolean] */
            /* JADX WARN: Type inference failed for: r7v27 */
            /* JADX WARN: Type inference failed for: r7v29 */
            /* JADX WARN: Type inference failed for: r7v3 */
            /* JADX WARN: Type inference failed for: r7v4 */
            public void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList) {
                QuanUploadActivity.this.selectPhotoInfo.addAll(arrayList);
                QuanUploadActivity.this.selectPaths.clear();
                for (int i2 = 0; i2 < QuanUploadActivity.this.selectPhotoInfo.size(); i2++) {
                    if (FileUtils.getFileSize(new File(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i2)).getPhotoPath())) > 20971520) {
                        QuanUploadActivity.this.showToastMsg(R.string.toast_long_out_file_quanzi);
                        QuanUploadActivity.this.selectPhotoInfo.remove(i2);
                    }
                }
                ?? r7 = -1;
                int i3 = 0;
                while (i3 < QuanUploadActivity.this.selectPhotoInfo.size()) {
                    if (FileUtils.isBitmapFile(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i3)).getPhotoPath()) || FileUtils.isMP4VideoFile(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i3)).getPhotoPath())) {
                        if (r7 >= 0 && "video".equals(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i3)).getTypeFlag())) {
                            break;
                        }
                        QuanUploadActivity.this.selectPaths.add(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i3)).getPhotoPath());
                        r7 = "video".equals(((PhotoInfo) QuanUploadActivity.this.selectPhotoInfo.get(i3)).getTypeFlag());
                    } else {
                        QuanUploadActivity.this.showToastMsg(R.string.toast_image_nonsupport);
                    }
                    i3++;
                    r7 = r7;
                }
                if (r7 == 1) {
                    QuanUploadActivity.this.adapter.setIsVideo(true);
                    QuanUploadActivity quanUploadActivity = QuanUploadActivity.this;
                    quanUploadActivity.size = quanUploadActivity.selectPaths.size();
                    QuanUploadActivity.this.adapter.notifyDataSetChanged();
                    QuanUploadActivity.this.fileType = 2;
                    return;
                }
                if (QuanUploadActivity.this.selectPaths.size() < 9) {
                    QuanUploadActivity.this.selectPaths.add("add_camera_flag");
                    QuanUploadActivity.this.selectPaths.add("add_select_flag");
                    QuanUploadActivity quanUploadActivity2 = QuanUploadActivity.this;
                    quanUploadActivity2.size = quanUploadActivity2.selectPaths.size() - 2;
                } else {
                    QuanUploadActivity.this.size = 9;
                }
                QuanUploadActivity.this.fileType = 1;
                QuanUploadActivity.this.adapter.setIsVideo(false);
                QuanUploadActivity.this.adapter.notifyDataSetChanged();
            }

            public void onHanlderFailure(int i, String str) {
                Log.e("QuanUploadActivity", "onHanlderFailure: " + str);
            }
        });
    }

    private void updateKeyboardTopPopupWindow(int i, int i2) {
        PopupWindow popupWindow = this.mSoftKeyboardTopPopupWindow;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.mSoftKeyboardTopPopupWindow.dismiss();
        this.mSoftKeyboardTopPopupWindow.showAtLocation(findViewById(R.id.upload_bg), 80, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closePopupWindow() {
        PopupWindow popupWindow = this.mSoftKeyboardTopPopupWindow;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.mSoftKeyboardTopPopupWindow.dismiss();
        this.mSoftKeyboardTopPopupWindow = null;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class KeyboardOnGlobalChangeListener implements ViewTreeObserver.OnGlobalLayoutListener {
        private KeyboardOnGlobalChangeListener() {
        }

        private int getScreenHeight() {
            return ((WindowManager) QuanUploadActivity.this.getSystemService("window")).getDefaultDisplay().getHeight();
        }

        private int getScreenWidth() {
            return ((WindowManager) QuanUploadActivity.this.getSystemService("window")).getDefaultDisplay().getWidth();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            QuanUploadActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            if (QuanUploadActivity.this.totalHeight == 0) {
                Rect rect2 = new Rect();
                QuanUploadActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
                QuanUploadActivity.this.totalHeight = rect2.bottom;
            }
            int i = QuanUploadActivity.this.totalHeight - rect.bottom;
            boolean z = QuanUploadActivity.this.mIsSoftKeyBoardShowing;
            if (Math.abs(i) > QuanUploadActivity.this.totalHeight / 5) {
                QuanUploadActivity.this.mIsSoftKeyBoardShowing = true;
                QuanUploadActivity.this.showKeyboardTopPopupWindow(getScreenWidth() / 2, i);
                return;
            }
            if (z) {
                QuanUploadActivity.this.closePopupWindow();
            }
            QuanUploadActivity.this.mIsSoftKeyBoardShowing = false;
        }
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, QuanUploadActivity.class);
        intent.putExtra("cl_id", str);
        intent.putExtra("activity_type", str2);
        context.startActivity(intent);
    }
}