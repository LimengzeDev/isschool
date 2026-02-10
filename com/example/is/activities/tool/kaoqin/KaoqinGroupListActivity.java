package com.example.is.activities.tool.kaoqin;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.amap.api.services.core.ServiceSettings;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.GetKaoqinAllGroupsJsonBean;
import com.example.is.bean.jsonbean.GetKaoqinGroupsJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.GetKaoqinGroupsPresenter;
import com.example.is.view.IGetKaoqinGroupsView;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.base.bean.utils.PhoneInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class KaoqinGroupListActivity extends BaseMVPActivity<IGetKaoqinGroupsView, GetKaoqinGroupsPresenter> implements IGetKaoqinGroupsView {
    private ArrayList<GetKaoqinGroupsJsonBean.KaoqinGroupBean> groupList;
    private String isAdmin;
    private RelativeLayout linearLayout;
    private ListView mListView;
    private TextView optionText;
    private String schoolID;
    private String schoolIP;
    private int target;
    private TextView title;
    private String userID;

    private void gotoNextWay(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.monitor_list_layout);
        ServiceSettings.updatePrivacyShow(this, true, true);
        ServiceSettings.updatePrivacyAgree(this, true);
        findViewById();
        initData();
    }

    private void findViewById() {
        this.linearLayout = (RelativeLayout) findViewById(2131362912);
        this.title = (TextView) findViewById(2131362902);
        this.optionText = (TextView) findViewById(R.id.optionText);
        this.mListView = (ListView) findViewById(R.id.monitorList);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KaoqinGroupListActivity.this.m205lambda$findViewById$0$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(view);
            }
        });
        this.optionText.setText(getString(R.string.alert_set));
        this.optionText.setVisibility(4);
        this.optionText.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KaoqinGroupListActivity.this.m206lambda$findViewById$1$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViewById$0$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m205lambda$findViewById$0$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$findViewById$1$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m206lambda$findViewById$1$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(View view) {
        startMyActivity(this, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData() {
        Intent intent = getIntent();
        if (intent == null) {
            showToastMsg(R.string.toast_no_data);
            finish();
            return;
        }
        int intExtra = intent.getIntExtra("target", 0);
        this.target = intExtra;
        if (intExtra == 1) {
            this.title.setText(R.string.kaoqin_title_group_set);
            this.optionText.setVisibility(4);
        } else {
            this.title.setText(R.string.kaoqin_title_group_list);
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        if (1 == this.target) {
            HashMap hashMap = new HashMap();
            hashMap.put("userid", this.userID);
            hashMap.put("sl_id", this.schoolID);
            ((GetKaoqinGroupsPresenter) this.p).getAllKaoqinPlace(this.schoolIP + getString(R.string.method_get_kaoqin_all_groups), hashMap);
            return;
        }
        checkPhoneId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public GetKaoqinGroupsPresenter m221createPersenter() {
        return new GetKaoqinGroupsPresenter(this);
    }

    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void getKaoqinGroupData() {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        ((GetKaoqinGroupsPresenter) this.p).getKaoqinPlace(this.schoolIP + getString(R.string.method_get_kaoqin_groups), hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void getDataSucc(Map<String, Object> map) {
        this.groupList = (ArrayList) map.get("group_list");
        this.isAdmin = String.valueOf(map.get("isadmin"));
        setOptionText();
        ArrayList<GetKaoqinGroupsJsonBean.KaoqinGroupBean> arrayList = this.groupList;
        if (arrayList == null || arrayList.size() <= 0) {
            showNoDataAlert();
        } else if (this.groupList.size() == 1) {
            if ("1".equals(this.isAdmin)) {
                showListView();
                return;
            }
            KaoqinHistoryActivity.startHistoryActivity(this, this.groupList.get(0).getId());
            finish();
        } else {
            showListView();
        }
    }

    private void setOptionText() {
        if ("1".equals(this.isAdmin)) {
            this.optionText.setVisibility(0);
        } else {
            this.optionText.setVisibility(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showNoDataAlert() {
        if ("1".equals(this.isAdmin)) {
            ISAlertDialog.createDialog(this, 2131820695, getString(R.string.kaoqin_have_not_kaoqin_group), (int) R.string.alert_set, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda13
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    KaoqinGroupListActivity.this.m210lambda$showNoDataAlert$2$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda14
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    KaoqinGroupListActivity.this.m211lambda$showNoDataAlert$3$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog, view);
                }
            }).show();
        } else {
            AlertUtil.showConfirmAlertWithClickListener(this, 2131820695, (int) R.string.kaoqin_have_not_kaoqin_group, 2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    KaoqinGroupListActivity.this.m212lambda$showNoDataAlert$4$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(dialogInterface, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showNoDataAlert$2$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m210lambda$showNoDataAlert$2$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        startMyActivity(this, 1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showNoDataAlert$3$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m211lambda$showNoDataAlert$3$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showNoDataAlert$4$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m212lambda$showNoDataAlert$4$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void getAllGroupSucc(final ArrayList<GetKaoqinAllGroupsJsonBean> arrayList) {
        if (this.target != 1) {
            return;
        }
        this.isAdmin = "1";
        if (arrayList == null || arrayList.size() <= 0) {
            AlertUtil.showConfirmAlertWithClickListener(this, 2131820695, (int) R.string.kaoqin_have_not_set_group, 2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    KaoqinGroupListActivity.this.m207lambda$getAllGroupSucc$5$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(dialogInterface, i);
                }
            });
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("drawable", Integer.valueOf((int) R.drawable.location_icon));
            hashMap.put("groupid", arrayList.get(i).getGroupid());
            hashMap.put("groupname", arrayList.get(i).getGroupname());
            arrayList2.add(hashMap);
        }
        this.mListView.setAdapter((ListAdapter) new SimpleAdapter(this, arrayList2, R.layout.kaoqin_group_list_item_layout_dir, new String[]{"drawable", "groupname"}, new int[]{2131362281, R.id.groupname}));
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda12
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                KaoqinGroupListActivity.this.m208lambda$getAllGroupSucc$6$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(arrayList, adapterView, view, i2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getAllGroupSucc$5$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m207lambda$getAllGroupSucc$5$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$getAllGroupSucc$6$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m208lambda$getAllGroupSucc$6$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ArrayList arrayList, AdapterView adapterView, View view, int i, long j) {
        SetKaoqinPlaceActivity.startMyActivity(this, ((GetKaoqinAllGroupsJsonBean) arrayList.get(i)).getGroupid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void showUpdatePhoneId(final UpdatePhoneIdJsonBean updatePhoneIdJsonBean) {
        if (1 == updatePhoneIdJsonBean.getFlag() || 3 == updatePhoneIdJsonBean.getFlag()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(updatePhoneIdJsonBean.getMsg());
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda6
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    KaoqinGroupListActivity.this.m219lambda$showUpdatePhoneId$9$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(updatePhoneIdJsonBean, iSAlertDialog2, view);
                }
            });
            iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda5
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    KaoqinGroupListActivity.this.m215lambda$showUpdatePhoneId$10$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(updatePhoneIdJsonBean, iSAlertDialog2, view);
                }
            });
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setCloseViewVisible(false);
            iSAlertDialog.show();
        } else if (2 == updatePhoneIdJsonBean.getFlag()) {
            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this, 2131886361);
            iSAlertDialog2.setTitle(2131820695);
            iSAlertDialog2.setMessage(updatePhoneIdJsonBean.getMsg());
            iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda1
                public final void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                    KaoqinGroupListActivity.this.m216lambda$showUpdatePhoneId$11$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog3, view);
                }
            });
            iSAlertDialog2.setCancelable(false);
            iSAlertDialog2.setCloseViewVisible(false);
            iSAlertDialog2.show();
        } else {
            getKaoqinGroupData();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showUpdatePhoneId$9$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m219lambda$showUpdatePhoneId$9$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this);
        if (1 == updatePhoneIdJsonBean.getFlag()) {
            showSendInfoAlert(2, getString(R.string.alert_phone_only) + phoneInfo.getPhoneID(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda2
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                    KaoqinGroupListActivity.this.m217lambda$showUpdatePhoneId$7$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog2, view2);
                }
            }, false);
        } else if (3 == updatePhoneIdJsonBean.getFlag()) {
            showSendInfoAlert(0, getString(R.string.alert_phone_only) + phoneInfo.getPhoneID(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                    KaoqinGroupListActivity.this.m218lambda$showUpdatePhoneId$8$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog2, view2);
                }
            }, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showUpdatePhoneId$7$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m217lambda$showUpdatePhoneId$7$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showUpdatePhoneId$8$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m218lambda$showUpdatePhoneId$8$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        getKaoqinGroupData();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showUpdatePhoneId$10$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m215lambda$showUpdatePhoneId$10$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(UpdatePhoneIdJsonBean updatePhoneIdJsonBean, ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        if (1 == updatePhoneIdJsonBean.getFlag()) {
            finish();
        } else {
            getKaoqinGroupData();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showUpdatePhoneId$11$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m216lambda$showUpdatePhoneId$11$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        getKaoqinGroupData();
    }

    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void checkPhoneIdFailed(String str) {
        if (!IsStringUtil.isEmpty(str)) {
            showToastMsg(str);
        }
        getKaoqinGroupData();
    }

    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void updatePhoneIdFailed(String str) {
        showSendInfoAlert(2, getString(R.string.alert_phone_id_update_failed), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda4
            public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                KaoqinGroupListActivity.this.m220lambda$updatePhoneIdFailed$12$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog, view);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$updatePhoneIdFailed$12$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m220lambda$updatePhoneIdFailed$12$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        finish();
    }

    @Override // com.example.is.view.IGetKaoqinGroupsView
    public void requestPhoneIdFailed(String str) {
        showSendInfoAlert(0, getString(R.string.alert_phone_id_update_failed), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda7
            public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showListView() {
        ArrayList arrayList = new ArrayList();
        int size = this.groupList.size();
        for (int i = 0; i < size; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("drawable", Integer.valueOf((int) R.drawable.location_icon));
            hashMap.put("groupid", this.groupList.get(i).getId());
            hashMap.put("groupname", this.groupList.get(i).getGroupname());
            arrayList.add(hashMap);
        }
        this.mListView.setAdapter((ListAdapter) new SimpleAdapter(this, arrayList, R.layout.kaoqin_group_list_item_layout_dir, new String[]{"drawable", "groupname"}, new int[]{2131362281, R.id.groupname}));
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda11
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                KaoqinGroupListActivity.this.m209lambda$showListView$14$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(adapterView, view, i2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showListView$14$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m209lambda$showListView$14$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(AdapterView adapterView, View view, int i, long j) {
        KaoqinHistoryActivity.startHistoryActivity(this, this.groupList.get(i).getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkPhoneId() {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("mac", PhoneInfoUtil.getPhoneSerialNo(this));
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ((GetKaoqinGroupsPresenter) this.p).checkPhoneId(this.schoolIP + getString(R.string.myis_kaoqin_check_phone_id), hashMap);
    }

    public static void startMyActivity(Context context, int i) {
        Intent intent = new Intent(context, KaoqinGroupListActivity.class);
        intent.putExtra("target", i);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$15$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m213lambda$showSendInfoAlert$15$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        HashMap hashMap = new HashMap();
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this));
        hashMap.put("imsiNo", PhoneInfoUtil.getImsi(this));
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userID", this.userID);
        hashMap.put("mac", PhoneInfoUtil.getPhoneSerialNo(this));
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ((GetKaoqinGroupsPresenter) this.p).requestPhoneId(this.schoolIP + getString(R.string.method_send_phone_only), hashMap);
        getKaoqinGroupData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showSendInfoAlert(int i, String str, ISAlertDialog.OnClickListener onClickListener, boolean z) {
        if (i == 0) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, str, (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda15
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    KaoqinGroupListActivity.this.m213lambda$showSendInfoAlert$15$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog, view);
                }
            }, 2131820797, onClickListener);
            createDialog.setCloseViewVisible(z);
            createDialog.show();
        } else if (i != 2) {
        } else {
            ISAlertDialog createDialog2 = ISAlertDialog.createDialog(this, 2131820695, str, (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.KaoqinGroupListActivity$$ExternalSyntheticLambda16
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    KaoqinGroupListActivity.this.m214lambda$showSendInfoAlert$16$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(iSAlertDialog, view);
                }
            }, 2131820797, onClickListener);
            createDialog2.setCloseViewVisible(z);
            createDialog2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$16$com-example-is-activities-tool-kaoqin-KaoqinGroupListActivity  reason: not valid java name */
    public /* synthetic */ void m214lambda$showSendInfoAlert$16$comexampleisactivitiestoolkaoqinKaoqinGroupListActivity(ISAlertDialog iSAlertDialog, View view) {
        String str;
        iSAlertDialog.dismiss();
        String str2 = this.schoolIP + getString(R.string.myis_kaoqin_update_phone_id);
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("mac", PhoneInfoUtil.getPhoneSerialNo(this));
        hashMap.put("sign", MDCodingUtil.md5Coding(PhoneInfoUtil.getPhoneSerialNo(this) + "isphone"));
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this));
        hashMap.put("imsiNo", PhoneInfoUtil.getImsi(this));
        if (Build.MODEL == null) {
            str = getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str = Build.MODEL;
        } else {
            str = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str);
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ((GetKaoqinGroupsPresenter) this.p).updatePhoneId(str2, hashMap);
        getKaoqinGroupData();
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class JumpTarget {
        public static final int TARGET_DAKA = 0;
        static final int TARGET_SET = 1;

        public JumpTarget() {
        }
    }
}