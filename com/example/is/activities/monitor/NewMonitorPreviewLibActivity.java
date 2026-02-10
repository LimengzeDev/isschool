package com.example.is.activities.monitor;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import cn.jiguang.internal.JConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.MonitorPreviewBaseActivity;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class NewMonitorPreviewLibActivity extends MonitorPreviewBaseActivity {
    private static final String functionMonitorParent = "getFMVideoDevice";
    private SharedPreferences.Editor editor;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String userType;
    private String webServerUrl;
    public final long TIME_NO_VIP = JConstants.MIN;
    private int trytime = 1;
    private int playTimesNow = 0;
    private Boolean isVip = false;
    private boolean isPause = false;

    protected void initView() {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isVip = Boolean.valueOf(getIntent().getBooleanExtra("isVip", false));
        this.editor = getSharedPreferences("config", 0).edit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        this.playTimesNow = ((Integer) SPUtils.get(this, "playTimesNow", 0)).intValue();
        if (this.isPause) {
            stopPreview();
            finish();
        }
        super.onResume();
    }

    public void onPause() {
        this.isPause = true;
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long canPlayMonitor() {
        String str = (String) SPUtils.get(this, "playtime", "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        String format = simpleDateFormat.format(new Date());
        String str2 = this.userID;
        if (str2 == null || str2.length() <= 7 || this.isVip.booleanValue()) {
            return -1L;
        }
        if (str == null || !str.equals(format) || this.trytime > this.playTimesNow) {
            SPUtils.put(this, "playtime", format);
            if (this.isVip.booleanValue()) {
                return 0L;
            }
            showBecomeVIPAlert(getString(R.string.monitor_vip_jisu));
            return 0L;
        }
        return JConstants.MIN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showBecomeVIPAlert(String str) {
        ISAlertDialog.createDialog(this, 2131820695, str, 2131822033, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.NewMonitorPreviewLibActivity.1
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                ISFirstWebviewActivity.startActvityWithViewName(NewMonitorPreviewLibActivity.this, "vipinfonew.view", "", "");
            }
        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.NewMonitorPreviewLibActivity.2
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }).show();
    }

    public void canKeepPlay() {
        "家长".equals(this.userType);
    }

    public void OnTestPlayOver() {
        showToastMsg(2131821392);
        setResult(0);
        finish();
    }

    public void onClickPlay() {
        int i = this.playTimesNow + 1;
        this.playTimesNow = i;
        this.editor.putInt("playTimesNow", i);
        this.editor.commit();
    }

    public boolean setSoundswith(MonitorItemJsonBean.MonitorItem monitorItem) {
        return "教师".equals(this.userType) || getString(2131821701).equals(monitorItem.getMonitorName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        this.webServerUrl = loginInfo.getWebServiceUrl();
        this.userID = loginInfo.getUserID();
        this.playTimesNow = ((Integer) SPUtils.get(this, "playTimesNow", 0)).intValue();
    }
}