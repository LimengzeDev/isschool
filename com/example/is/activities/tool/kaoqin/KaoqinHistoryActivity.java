package com.example.is.activities.tool.kaoqin;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity;
import com.example.is.adapter.KaoqinHistoryAdapter;
import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.presenter.KaoqinHistoryPresenter;
import com.example.is.view.IKaoqinHistoryView;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseMVPActivity;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class KaoqinHistoryActivity extends BaseMVPActivity<IKaoqinHistoryView, KaoqinHistoryPresenter> implements IKaoqinHistoryView {
    private String getdataUrl;
    private String kaoqinGroupID;
    private LinearLayout linearLayout;
    private KaoqinHistoryAdapter mAdapter;
    private ListView mListView;
    private String schoolID;
    private String schoolIP;
    private TextView title;
    private String userID;
    private String userType;
    private final String UUID_SAVE_FILE_NAME = "StoreAttendance.log";
    private Timer timer = new Timer();
    private TimerTask task = null;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.kaoqin_history_layout);
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821573), new AnonymousClass1(), (ISAlertDialog.OnClickListener) null);
        }
        findViewById();
        initData(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$2(List list) {
        }

        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(KaoqinHistoryActivity.this).permission(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}).rationale(new Rationale() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda5
                public final void showRationale(Context context, List list, RequestExecutor requestExecutor) {
                    KaoqinHistoryActivity.AnonymousClass1.this.m225lambda$OnClick$1$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(context, list, requestExecutor);
                }
            }).onGranted(new Action() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda4
                public final void onAction(List list) {
                    KaoqinHistoryActivity.AnonymousClass1.lambda$OnClick$2(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    KaoqinHistoryActivity.AnonymousClass1.this.m227lambda$OnClick$5$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity] */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$1  reason: not valid java name */
        public /* synthetic */ void m225lambda$OnClick$1$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(Context context, List list, RequestExecutor requestExecutor) {
            ?? r2 = KaoqinHistoryActivity.this;
            PermissionDialog.showPermissionDialog((Context) r2, r2.getString(2131821573), requestExecutor, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda0
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    KaoqinHistoryActivity.AnonymousClass1.this.m224lambda$OnClick$0$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(iSAlertDialog, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$1  reason: not valid java name */
        public /* synthetic */ void m224lambda$OnClick$0$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            KaoqinHistoryActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$5$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$1  reason: not valid java name */
        public /* synthetic */ void m227lambda$OnClick$5$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(KaoqinHistoryActivity.this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(KaoqinHistoryActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(KaoqinHistoryActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(KaoqinHistoryActivity.this.getString(2131821573));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setCloseViewVisible(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda2
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        permissionSetting.execute();
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$1$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        KaoqinHistoryActivity.AnonymousClass1.this.m226lambda$OnClick$4$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(KaoqinHistoryActivity.this, 2131821573);
            KaoqinHistoryActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$4$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$1  reason: not valid java name */
        public /* synthetic */ void m226lambda$OnClick$4$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.cancel();
            KaoqinHistoryActivity.this.finish();
        }
    }

    private void findViewById() {
        this.linearLayout = (LinearLayout) findViewById(2131362912);
        this.title = (TextView) findViewById(2131362902);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KaoqinHistoryActivity.this.m222lambda$findViewById$0$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity(view);
            }
        });
        this.mListView = (ListView) findViewById(R.id.history_list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViewById$0$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity  reason: not valid java name */
    public /* synthetic */ void m222lambda$findViewById$0$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        if (bundle != null) {
            this.kaoqinGroupID = bundle.getString("groupid");
        } else {
            Intent intent = getIntent();
            if (intent == null) {
                showToastMsg(R.string.toast_no_data);
                finish();
                return;
            }
            this.kaoqinGroupID = intent.getStringExtra("groupid");
        }
        this.title.setText(R.string.kaoqin_kaoqindaka);
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.userType = loginInfo.getUserType();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.getdataUrl = this.schoolIP + getString(R.string.method_get_kaoqin_history);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        hashMap.put("ap_group", this.kaoqinGroupID);
        ((KaoqinHistoryPresenter) this.p).getKaoqinHistory(this.getdataUrl, hashMap);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("groupid", this.kaoqinGroupID);
        super.onSaveInstanceState(bundle);
    }

    protected void onRestoreInstanceState(Bundle bundle) {
        this.kaoqinGroupID = bundle.getString("groupid");
        super.onRestoreInstanceState(bundle);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 8916) {
            this.getdataUrl = this.schoolIP + getString(R.string.method_get_kaoqin_history);
            HashMap hashMap = new HashMap();
            hashMap.put("sl_id", this.schoolID);
            hashMap.put("userid", this.userID);
            hashMap.put("ap_group", this.kaoqinGroupID);
            ((KaoqinHistoryPresenter) this.p).getKaoqinHistory(this.getdataUrl, hashMap);
        }
        super.onActivityResult(i, i2, intent);
    }

    protected void onDestroy() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IKaoqinHistoryView
    public void getDataSucc(KaoqinHistoryBean kaoqinHistoryBean) {
        if (kaoqinHistoryBean == null) {
            return;
        }
        KaoqinHistoryAdapter kaoqinHistoryAdapter = new KaoqinHistoryAdapter(kaoqinHistoryBean, this.kaoqinGroupID, new UserHeadBean(this.userID, kaoqinHistoryBean.getUsername(), kaoqinHistoryBean.getPhoto(), this.userType, IsStringUtil.getBadgeColorByUserType(this, this.userType)), this);
        this.mAdapter = kaoqinHistoryAdapter;
        this.mListView.setAdapter((ListAdapter) kaoqinHistoryAdapter);
        ListView listView = this.mListView;
        listView.setSelection(listView.getBottom());
        showBtnTimeView();
    }

    @Override // com.example.is.view.IKaoqinHistoryView
    public void getDataFailed() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IKaoqinHistoryView
    public void saveKaoqinUUID(String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            StringBuilder sb = new StringBuilder();
            sb.append(MDCodingUtil.md5Coding("isphone" + this.schoolID));
            sb.append("/");
            String sb2 = sb.toString();
            if (!FileUtils.saveFileText(ISConstant.ISPT_PATH + sb2, "StoreAttendance.log", str)) {
                showToastMsg(R.string.kaoqin_save_uuid_file);
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821573), new AnonymousClass2(str), (ISAlertDialog.OnClickListener) null);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(MDCodingUtil.md5Coding("isphone" + this.schoolID));
            sb3.append("/");
            String sb4 = sb3.toString();
            if (!FileUtils.saveFileText(ISConstant.ISPT_PATH + sb4, "StoreAttendance.log", str)) {
                showToastMsg(R.string.kaoqin_save_uuid_file);
            }
        }
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$kaoqinUUID;

        AnonymousClass2(String str) {
            this.val$kaoqinUUID = str;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request rationale = AndPermission.with(KaoqinHistoryActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).rationale(new Rationale() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2$$ExternalSyntheticLambda4
                public final void showRationale(Context context, List list, RequestExecutor requestExecutor) {
                    PermissionDialog.showPermissionDialog(context, context.getString(2131821573), requestExecutor, (ISAlertDialog.OnClickListener) null);
                }
            });
            final String str = this.val$kaoqinUUID;
            rationale.onGranted(new Action() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    KaoqinHistoryActivity.AnonymousClass2.this.m228lambda$OnClick$1$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$2(str, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    KaoqinHistoryActivity.AnonymousClass2.this.m229lambda$OnClick$4$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$2(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$2  reason: not valid java name */
        public /* synthetic */ void m228lambda$OnClick$1$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$2(String str, List list) {
            StringBuilder sb = new StringBuilder();
            sb.append(MDCodingUtil.md5Coding("isphone" + KaoqinHistoryActivity.this.schoolID));
            sb.append("/");
            String sb2 = sb.toString();
            if (FileUtils.saveFileText(ISConstant.ISPT_PATH + sb2, "StoreAttendance.log", str)) {
                return;
            }
            KaoqinHistoryActivity.this.showToastMsg(R.string.kaoqin_save_uuid_file);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$4$com-example-is-activities-tool-kaoqin-KaoqinHistoryActivity$2  reason: not valid java name */
        public /* synthetic */ void m229lambda$OnClick$4$comexampleisactivitiestoolkaoqinKaoqinHistoryActivity$2(List list) {
            if (list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                final SettingService permissionSetting = AndPermission.permissionSetting(KaoqinHistoryActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(KaoqinHistoryActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(KaoqinHistoryActivity.this.getString(2131821573));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        KaoqinHistoryActivity.AnonymousClass2.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity$2$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        KaoqinHistoryActivity.AnonymousClass2.lambda$OnClick$3(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$2(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.execute();
            iSAlertDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$3(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.cancel();
            iSAlertDialog.dismiss();
        }
    }

    private void showBtnTimeView() {
        if (this.timer != null) {
            TimerTask timerTask = this.task;
            if (timerTask != null) {
                timerTask.cancel();
            }
            TimerTask timerTask2 = new TimerTask() { // from class: com.example.is.activities.tool.kaoqin.KaoqinHistoryActivity.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (KaoqinHistoryActivity.this.mAdapter != null) {
                        KaoqinHistoryActivity.this.mAdapter.setTimeViewShow(new SimpleDateFormat("HH:mm:ss").format(Long.valueOf(System.currentTimeMillis())));
                    }
                }
            };
            this.task = timerTask2;
            this.timer.schedule(timerTask2, 0L, 1000L);
        }
    }

    /* renamed from: createPersenter */
    public KaoqinHistoryPresenter m223createPersenter() {
        return new KaoqinHistoryPresenter();
    }

    public static void startHistoryActivity(Context context, String str) {
        Intent intent = new Intent(context, KaoqinHistoryActivity.class);
        intent.putExtra("groupid", str);
        context.startActivity(intent);
    }
}