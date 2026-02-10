package com.example.is.activities.monitor;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.MonitorPlayBackActivity;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import java.io.Serializable;

public class MonitorPlayBackLibActivity extends MonitorPlayBackActivity {
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String userRight;
    private String userType;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    protected void initOtherData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.userID = loginInfo.getUserID();
        this.userRight = loginInfo.getUserRight();
        this.navicolor = loginInfo.getNavicolor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initOtherView() {
        this.titleLayout.setBackgroundResource(R.drawable.bg_title);
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
    }

    public void onResume() {
        super.onResume();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public static Intent getJumpIntent(Context context, MonitorItemJsonBean.MonitorItem monitorItem) {
        Intent intent = new Intent(context, MonitorPlayBackLibActivity.class);
        intent.putExtra("item", (Serializable) monitorItem);
        return intent;
    }
}