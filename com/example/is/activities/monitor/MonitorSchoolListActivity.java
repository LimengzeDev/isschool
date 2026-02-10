package com.example.is.activities.monitor;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.webservice.SchoolJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.HashMap;

public class MonitorSchoolListActivity extends BaseActivitySimple {
    private static final String MONITOR_TYPE_ALL = "all";
    private static final String MONITOR_TYPE_ANFANG = "2";
    private static final String MONITOR_TYPE_CLASS = "0";
    private static final String MONITOR_TYPE_CONSTRUCTION = "3";
    private RelativeLayout linearLayout;
    private String[] monitoTypeString;
    private ListView monitorListView;
    private ArrayList<SchoolJsonBean.School> monitorSchoolList;
    private String[] monitorType;
    private boolean needFirstGroup;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String webMonitorType;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.monitor_list_layout);
        findViewById();
        initData();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        if (this.userID.length() == 4) {
            getEduSchoolList();
        }
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
    }

    private void findViewById() {
        this.linearLayout = (RelativeLayout) findViewById(2131362912);
        this.monitorListView = (ListView) findViewById(R.id.monitorList);
        ((TextView) findViewById(2131362902)).setText(R.string.myis_schoolist);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorSchoolListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MonitorSchoolListActivity.this.finish();
            }
        });
    }

    private void initData() {
        this.monitoTypeString = new String[]{getString(R.string.all), getString(R.string.monito_anfang), getString(R.string.monitor_class), getString(R.string.monitor_project), getString(2131820797)};
        this.monitorType = new String[]{"all", "2", "0", "3"};
        Intent intent = getIntent();
        if (intent != null) {
            this.webMonitorType = intent.getStringExtra("monitortype");
            this.needFirstGroup = intent.getBooleanExtra("needFirstGroup", false);
        }
    }

    private void getEduSchoolList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        hashMap.put("eduschoolid", this.schoolID);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_monitor_get_school_list), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.MonitorSchoolListActivity.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                SchoolJsonBean schoolJsonBean = (SchoolJsonBean) new Gson().fromJson(str, SchoolJsonBean.class);
                if (schoolJsonBean.getList() != null && schoolJsonBean.getList().size() > 0) {
                    MonitorSchoolListActivity.this.monitorSchoolList = schoolJsonBean.getList();
                    MonitorSchoolListActivity.this.setMonitorUI();
                    return;
                }
                MonitorSchoolListActivity.this.showToastMsg(R.string.login_school_no);
            }

            public void onFail(String str, String str2) {
                MonitorSchoolListActivity.this.showToastMsg(str);
            }

            public void onFail(int i, String str) {
                MonitorSchoolListActivity.this.showToastMsg(i);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setMonitorUI() {
        ArrayList arrayList = new ArrayList();
        int size = this.monitorSchoolList.size();
        for (int i = 0; i < size; i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("drawable", Integer.valueOf((int) R.drawable.folder));
            hashMap.put("schoolid", this.monitorSchoolList.get(i).getSchoolID());
            hashMap.put("schoolname", this.monitorSchoolList.get(i).getSchoolName());
            arrayList.add(hashMap);
        }
        final SimpleAdapter simpleAdapter = new SimpleAdapter(this, arrayList, R.layout.monitor_list_item_layout_dir, new String[]{"drawable", "schoolname"}, new int[]{2131362281, R.id.monitorname});
        this.monitorListView.setAdapter((ListAdapter) simpleAdapter);
        String str = this.webMonitorType;
        if (str != null && !str.equals("")) {
            this.monitorListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.monitor.MonitorSchoolListActivity.3
                /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.example.is.activities.monitor.MonitorSchoolListActivity] */
                /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.example.is.activities.monitor.MonitorSchoolListActivity] */
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    String schoolID = ((SchoolJsonBean.School) MonitorSchoolListActivity.this.monitorSchoolList.get(i2)).getSchoolID();
                    if (MonitorSchoolListActivity.this.needFirstGroup) {
                        ?? r2 = MonitorSchoolListActivity.this;
                        MultiChildMonitorListLibActivity.startActivity(r2, schoolID, ((MonitorSchoolListActivity) r2).webMonitorType);
                        return;
                    }
                    ?? r22 = MonitorSchoolListActivity.this;
                    NewMonitorListLibActivity.startActivity(r22, schoolID, ((MonitorSchoolListActivity) r22).webMonitorType);
                }
            });
        } else {
            this.monitorListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.monitor.MonitorSchoolListActivity.4
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                    final String schoolID = ((SchoolJsonBean.School) MonitorSchoolListActivity.this.monitorSchoolList.get(i2)).getSchoolID();
                    AlertDialog.Builder builder = new AlertDialog.Builder(MonitorSchoolListActivity.this);
                    builder.setTitle(R.string.toast_selectmonitor);
                    builder.setItems(MonitorSchoolListActivity.this.monitoTypeString, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.monitor.MonitorSchoolListActivity.4.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            if (i3 != MonitorSchoolListActivity.this.monitorType.length) {
                                String str2 = MonitorSchoolListActivity.this.monitorType[i3];
                                if (MonitorSchoolListActivity.this.needFirstGroup) {
                                    MultiChildMonitorListLibActivity.startActivity(MonitorSchoolListActivity.this, schoolID, MonitorSchoolListActivity.this.webMonitorType);
                                    return;
                                } else {
                                    NewMonitorListLibActivity.startActivity(MonitorSchoolListActivity.this, schoolID, MonitorSchoolListActivity.this.webMonitorType);
                                    return;
                                }
                            }
                            simpleAdapter.notifyDataSetChanged();
                        }
                    });
                    builder.show();
                }
            });
        }
    }
}