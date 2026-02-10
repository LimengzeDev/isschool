package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ClassScheduleAdapter;
import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ClassSchedulePresenter;
import com.example.is.view.IClassScheduleView;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseMVPActivity;
import java.util.HashMap;
import java.util.List;

public class ClassScheduleLandscapeActivity extends BaseMVPActivity<IClassScheduleView, ClassSchedulePresenter> implements IClassScheduleView {
    private TextView fridayTv;
    private ListView listView;
    private TextView mondayTv;
    private TextView saturdayTv;
    private String schoolId;
    private String schoolIp;
    private TextView thursdayTv;
    private TextView tuesdayTv;
    private String userId;
    private String userName;
    private TextView wednesdayTv;
    private TextView weekdayTv;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_class_schedule_landscape);
        NaviBarUtil.initSystemBar(this);
        initViews();
        initData();
        getClassSchedule();
    }

    /* renamed from: createPersenter */
    public ClassSchedulePresenter m168createPersenter() {
        return new ClassSchedulePresenter();
    }

    private void initViews() {
        this.mondayTv = (TextView) findViewById(R.id.monday_tv);
        this.tuesdayTv = (TextView) findViewById(R.id.tuesday_tv);
        this.wednesdayTv = (TextView) findViewById(R.id.wednesday_tv);
        this.thursdayTv = (TextView) findViewById(R.id.thursday_tv);
        this.fridayTv = (TextView) findViewById(R.id.friday_tv);
        this.saturdayTv = (TextView) findViewById(R.id.saturday_tv);
        this.weekdayTv = (TextView) findViewById(R.id.weekday_tv);
        this.listView = (ListView) findViewById(R.id.data_list_view);
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolId = loginInfo.getSchoolID();
        this.schoolIp = loginInfo.getSchoolIp();
        this.userId = loginInfo.getUserID();
        this.userName = loginInfo.getUserName();
    }

    private void getClassSchedule() {
        HashMap hashMap = new HashMap();
        hashMap.put("imei", "110");
        ((ClassSchedulePresenter) this.p).getClassSchedule(this.schoolIp + getString(R.string.get_class_schedule), hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super.onDestroy();
        ActivityController.finishSingleActivity(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IClassScheduleView
    public void setClassScheduleInfo(ClassScheduleJsonBean classScheduleJsonBean) {
        if (classScheduleJsonBean.getResultDateList() != null) {
            setClassTime(classScheduleJsonBean.getResultDateList());
        } else {
            resetClassTime();
        }
        this.listView.setAdapter((ListAdapter) new ClassScheduleAdapter(this, classScheduleJsonBean));
    }

    private void setClassTime(List<ClassScheduleJsonBean.ResultDateListBean> list) {
        for (int i = 0; i < list.size(); i++) {
            String dateIndex = list.get(i).getDateIndex();
            dateIndex.hashCode();
            char c = 65535;
            switch (dateIndex.hashCode()) {
                case 49:
                    if (dateIndex.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (dateIndex.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (dateIndex.equals(PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START)) {
                        c = 2;
                        break;
                    }
                    break;
                case 52:
                    if (dateIndex.equals(PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION)) {
                        c = 3;
                        break;
                    }
                    break;
                case 53:
                    if (dateIndex.equals("5")) {
                        c = 4;
                        break;
                    }
                    break;
                case 54:
                    if (dateIndex.equals("6")) {
                        c = 5;
                        break;
                    }
                    break;
                case 55:
                    if (dateIndex.equals("7")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    TextView textView = this.mondayTv;
                    textView.setText("星期一(" + list.get(i).getDateStr() + ")");
                    break;
                case 1:
                    TextView textView2 = this.tuesdayTv;
                    textView2.setText("星期二(" + list.get(i).getDateStr() + ")");
                    break;
                case 2:
                    TextView textView3 = this.wednesdayTv;
                    textView3.setText("星期三(" + list.get(i).getDateStr() + ")");
                    break;
                case 3:
                    TextView textView4 = this.thursdayTv;
                    textView4.setText("星期四(" + list.get(i).getDateStr() + ")");
                    break;
                case 4:
                    TextView textView5 = this.fridayTv;
                    textView5.setText("星期五(" + list.get(i).getDateStr() + ")");
                    break;
                case 5:
                    TextView textView6 = this.saturdayTv;
                    textView6.setText("星期六(" + list.get(i).getDateStr() + ")");
                    break;
                case 6:
                    TextView textView7 = this.weekdayTv;
                    textView7.setText("星期日(" + list.get(i).getDateStr() + ")");
                    break;
            }
        }
    }

    private void resetClassTime() {
        this.mondayTv.setText("");
        this.tuesdayTv.setText("");
        this.wednesdayTv.setText("");
        this.thursdayTv.setText("");
        this.fridayTv.setText("");
        this.saturdayTv.setText("");
        this.weekdayTv.setText("");
    }

    public static void startClassScheduleActivity(Context context) {
        context.startActivity(new Intent(context, ClassScheduleLandscapeActivity.class));
    }
}