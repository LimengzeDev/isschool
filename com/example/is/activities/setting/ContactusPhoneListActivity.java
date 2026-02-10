package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.ContactusPhoneJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ContactusPhoneListActivity extends BaseActivitySimple {
    private SimpleAdapter adapter;
    private ListView call_esq_list;
    private LinearLayout linearLayout;
    private ArrayList<Map<String, Object>> oList;
    private int posion;
    private String schoolID;
    private String schoolIP;
    private TextView title;
    private ImageButton titleback;
    private ArrayList<String> phone_name = null;
    private ArrayList<String> phone_num = null;
    private ArrayList<ContactusPhoneJsonBean> phone_info = null;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.call_esq_phone_layout);
        init();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        String navicolor = loginInfo.getNavicolor();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.title.setText(R.string.esq_phone);
        this.phone_name = new ArrayList<>();
        this.phone_num = new ArrayList<>();
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContactusPhoneListActivity.this.finish();
            }
        });
        get_phone();
    }

    private void init() {
        this.call_esq_list = (ListView) findViewById(R.id.call_esq_list);
        this.title = (TextView) findViewById(2131362902);
        this.titleback = (ImageButton) findViewById(2131362903);
        this.linearLayout = (LinearLayout) findViewById(2131362912);
    }

    public void get_phone() {
        HashMap hashMap = new HashMap();
        hashMap.put("schoolid", this.schoolID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + getString(R.string.method_get_contactus_phone), hashMap, new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.setting.ContactusPhoneListActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 implements ISHttpCallback {
        AnonymousClass2() {
        }

        @Override // com.example.is.utils.net.http.ISHttpCallback
        public void onFailure(String str) {
            ContactusPhoneListActivity contactusPhoneListActivity = ContactusPhoneListActivity.this;
            contactusPhoneListActivity.alert(contactusPhoneListActivity.getString(R.string.setting_nokefu));
        }

        @Override // com.example.is.utils.net.http.ISHttpCallback
        public void onFailure(int i) {
            onFailure(ContactusPhoneListActivity.this.getString(i));
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.example.is.activities.setting.ContactusPhoneListActivity] */
        /* JADX WARN: Type inference failed for: r3v0, types: [com.example.is.activities.setting.ContactusPhoneListActivity$2$1] */
        @Override // com.example.is.utils.net.http.ISHttpCallback
        public void onSuccess(String str) {
            if (!IsStringUtil.isEmpty(str)) {
                Gson gson = new Gson();
                ContactusPhoneListActivity.this.phone_info = (ArrayList) gson.fromJson(str, new TypeToken<List<ContactusPhoneJsonBean>>() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.1
                }.getType());
                Iterator it = ContactusPhoneListActivity.this.phone_info.iterator();
                while (it.hasNext()) {
                    ContactusPhoneJsonBean contactusPhoneJsonBean = (ContactusPhoneJsonBean) it.next();
                    ContactusPhoneListActivity.this.phone_name.add(contactusPhoneJsonBean.getUsername());
                    ContactusPhoneListActivity.this.phone_num.add(contactusPhoneJsonBean.getPhone());
                }
                if (ContactusPhoneListActivity.this.phone_name != null && ContactusPhoneListActivity.this.phone_name.size() != 0 && ContactusPhoneListActivity.this.phone_num != null && ContactusPhoneListActivity.this.phone_name.size() != 0) {
                    ContactusPhoneListActivity.this.initdata_list();
                    ContactusPhoneListActivity contactusPhoneListActivity = ContactusPhoneListActivity.this;
                    ?? r1 = ContactusPhoneListActivity.this;
                    contactusPhoneListActivity.adapter = new SimpleAdapter(r1, ((ContactusPhoneListActivity) r1).oList, R.layout.call_esq_item, new String[]{"phone_name", "phone_num"}, new int[]{R.id.phone_name, R.id.phone_num});
                    ContactusPhoneListActivity.this.call_esq_list.setAdapter((ListAdapter) ContactusPhoneListActivity.this.adapter);
                    ContactusPhoneListActivity.this.call_esq_list.setOnItemClickListener(new C00862());
                    return;
                }
                ContactusPhoneListActivity contactusPhoneListActivity2 = ContactusPhoneListActivity.this;
                contactusPhoneListActivity2.alert(contactusPhoneListActivity2.getString(R.string.setting_nokefu));
                return;
            }
            ContactusPhoneListActivity contactusPhoneListActivity3 = ContactusPhoneListActivity.this;
            contactusPhoneListActivity3.alert(contactusPhoneListActivity3.getString(R.string.setting_nokefu));
        }

        /* renamed from: com.example.is.activities.setting.ContactusPhoneListActivity$2$2  reason: invalid class name and collision with other inner class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        class C00862 implements AdapterView.OnItemClickListener {
            C00862() {
            }

            /* renamed from: com.example.is.activities.setting.ContactusPhoneListActivity$2$2$1  reason: invalid class name */
            /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
            class AnonymousClass1 implements ISAlertDialog.OnClickListener {
                final /* synthetic */ int val$position;

                AnonymousClass1(int i) {
                    this.val$position = i;
                }

                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(ContactusPhoneListActivity.this).permission(new String[]{"android.permission.CALL_PHONE"}).onGranted(new Action() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.2
                        public void onAction(List<String> list) {
                            ContactusPhoneListActivity.this.posion = AnonymousClass1.this.val$position;
                            ISAlertDialog createDialog = ISAlertDialog.createDialog(ContactusPhoneListActivity.this, 2131820695, (String) ContactusPhoneListActivity.this.phone_num.get(ContactusPhoneListActivity.this.posion), (int) R.string.alert_dial, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.2.1
                                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                    iSAlertDialog2.dismiss();
                                    Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + ((String) ContactusPhoneListActivity.this.phone_num.get(ContactusPhoneListActivity.this.posion))));
                                    if (AppInfoUtil.isIntentAvaileble(ContactusPhoneListActivity.this, intent)) {
                                        ContactusPhoneListActivity.this.startActivity(intent);
                                    } else {
                                        ToastUtil.showToast(ContactusPhoneListActivity.this, 2131820715);
                                    }
                                }
                            }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.2.2
                                public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                    iSAlertDialog2.dismiss();
                                }
                            });
                            createDialog.setCancelable(false);
                            createDialog.show();
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(ContactusPhoneListActivity.this, new String[]{"android.permission.CALL_PHONE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(ContactusPhoneListActivity.this);
                                ISAlertDialog.createDialog(ContactusPhoneListActivity.this, 2131820695, ContactusPhoneListActivity.this.getString(2131821552), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.execute();
                                        iSAlertDialog2.dismiss();
                                    }
                                }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.1.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                        permissionSetting.cancel();
                                        iSAlertDialog2.dismiss();
                                    }
                                }).show();
                                return;
                            }
                            ToastUtil.showToast(ContactusPhoneListActivity.this, 2131821552);
                        }
                    }).start();
                }
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (ContextCompat.checkSelfPermission(ContactusPhoneListActivity.this, "android.permission.CALL_PHONE") == 0) {
                    ContactusPhoneListActivity.this.posion = i;
                    ISAlertDialog createDialog = ISAlertDialog.createDialog(ContactusPhoneListActivity.this, 2131820695, (String) ContactusPhoneListActivity.this.phone_num.get(ContactusPhoneListActivity.this.posion), (int) R.string.alert_dial, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.2
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                            Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + ((String) ContactusPhoneListActivity.this.phone_num.get(ContactusPhoneListActivity.this.posion))));
                            if (AppInfoUtil.isIntentAvaileble(ContactusPhoneListActivity.this, intent)) {
                                ContactusPhoneListActivity.this.startActivity(intent);
                            } else {
                                ToastUtil.showToast(ContactusPhoneListActivity.this, 2131820715);
                            }
                        }
                    }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.2.2.3
                        public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                            iSAlertDialog.dismiss();
                        }
                    });
                    createDialog.setCancelable(false);
                    createDialog.show();
                    return;
                }
                PermissionDialog.showPermissionDialog(ContactusPhoneListActivity.this, ContactusPhoneListActivity.this.getString(2131821552), new AnonymousClass1(i), (ISAlertDialog.OnClickListener) null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void alert(String str) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.setting.ContactusPhoneListActivity.3
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                ContactusPhoneListActivity.this.finish();
            }
        });
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.show();
    }

    public void initdata_list() {
        this.oList = new ArrayList<>();
        int size = this.phone_info.size();
        if (this.phone_info == null || size == 0) {
            alert(getString(R.string.phone_esq));
            return;
        }
        for (int i = 0; i < size; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone_name", this.phone_name.get(i));
            hashMap.put("phone_num", this.phone_num.get(i));
            this.oList.add(hashMap);
        }
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ContactusPhoneListActivity.class));
    }
}