package com.example.is.activities.monitor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import cn.jiguang.internal.JConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.monitor.MemInfo;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.monitor.callback.IGetMonitorGroupCallBack;
import com.monitor.callback.IGetMonitorItemCallBack;
import com.monitor.callback.IPermissionCheckCallBack;
import com.monitor.entity.MonitorGroupJsonBean;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.MonitorListBaseActivity;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.httplibrary.CommonHttpCallback;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

public class NewMonitorListLibActivity extends MonitorListBaseActivity {
    private static final String TAG = "MonitorActivity";
    private static final String functionMonitorParent = "getFMVideoDevice";
    private String monitorParam;
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private String selectMonitorType;
    private String selectSchoolID;
    private String userID;
    private String userRight;
    private String userType;
    private String webServerUrl;
    public final long TIME_NO_VIP = JConstants.MIN;
    private int trytime = 1;
    private int playTimesNow = 0;
    private Boolean isVip = false;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userType = loginInfo.getUserType();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.webServerUrl = loginInfo.getWebServiceUrl();
        this.userID = loginInfo.getUserID();
        this.userRight = loginInfo.getUserRight();
        this.navicolor = loginInfo.getNavicolor();
        Intent intent = getIntent();
        if (intent != null) {
            this.selectMonitorType = IsStringUtil.isEmpty(intent.getStringExtra("monitortype")) ? "all" : intent.getStringExtra("monitortype");
            this.selectSchoolID = IsStringUtil.isEmpty(intent.getStringExtra("schoolid")) ? this.schoolID : intent.getStringExtra("schoolid");
            this.monitorParam = intent.getStringExtra("monitorParam");
        }
        this.playTimesNow = ((Integer) SPUtils.get(this, "playTimesNow", 0)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void initView() {
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
            this.titleLayout.setBackgroundResource(R.drawable.bg_title);
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.voiceTalkBtn.setVisibility(8);
        this.playbackBtn.setVisibility(8);
        this.streamPlaybackBtn.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent canGotoPlayBack(MonitorItemJsonBean.MonitorItem monitorItem) {
        if (this.userID.length() > 4) {
            return null;
        }
        return MonitorPlayBackLibActivity.getJumpIntent(this, monitorItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent canGotoStreamPlayBack(MonitorItemJsonBean.MonitorItem monitorItem) {
        if (this.userID.length() > 4) {
            return null;
        }
        return MonitorStreamPlayBackLibActivity.getJumpIntent(this, monitorItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super.onResume();
        Log.e(TAG, "onResume");
        this.playTimesNow = ((Integer) SPUtils.get(this, "playTimesNow", 0)).intValue();
        if (this.userID.length() > 4) {
            get_isvipv();
        } else {
            this.isVip = true;
        }
    }

    public void get_isvipv() {
        HashMap hashMap = new HashMap();
        hashMap.put("schoolid", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + getString(R.string.monitor_is_vip_url), hashMap, new ISHttpCallback() { // from class: com.example.is.activities.monitor.NewMonitorListLibActivity.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                Log.e("push", str);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                try {
                    onFailure(NewMonitorListLibActivity.this.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            /* JADX WARN: Type inference failed for: r4v5, types: [android.content.Context, com.example.is.activities.monitor.NewMonitorListLibActivity] */
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str) {
                MemInfo memInfo;
                if (str != null && !str.equals("") && !str.contains("错误") && (memInfo = (MemInfo) new Gson().fromJson(str, MemInfo.class)) != null && memInfo.getRight() != null) {
                    if ("0".equals(memInfo.getRight())) {
                        NewMonitorListLibActivity.this.isVip = true;
                    } else {
                        String times = memInfo.getTimes();
                        if (BaseStringUtil.isNumeric(times)) {
                            NewMonitorListLibActivity.this.trytime = Integer.parseInt(times);
                        }
                    }
                }
                String str2 = (String) SPUtils.get(NewMonitorListLibActivity.this, "playtime", "");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                String format = simpleDateFormat.format(new Date());
                if (str2 == null || !str2.equals(format)) {
                    SPUtils.put(NewMonitorListLibActivity.this, "playtime", format);
                    ?? r4 = NewMonitorListLibActivity.this;
                    SPUtils.put((Context) r4, "trytime", Integer.valueOf(((NewMonitorListLibActivity) r4).trytime));
                    SPUtils.put(NewMonitorListLibActivity.this, "playTimesNow", 0);
                    NewMonitorListLibActivity.this.playTimesNow = 0;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showBecomeVIPAlert(String str) {
        ISAlertDialog.createDialog(this, 2131820695, str, 2131822033, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.NewMonitorListLibActivity.2
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                ISFirstWebviewActivity.startActvityWithViewName(NewMonitorListLibActivity.this, "vipinfonew.view", "", "");
            }
        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.NewMonitorListLibActivity.3
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }).show();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void getMonitorGroups(final IGetMonitorGroupCallBack iGetMonitorGroupCallBack) {
        String str = this.schoolIP + getString(2131821314);
        HashMap hashMap = new HashMap();
        hashMap.put("selectSchoolID", this.selectSchoolID);
        hashMap.put("selectMonitorType", this.selectMonitorType);
        hashMap.put("schoolID", this.schoolID);
        hashMap.put("userID", this.userID);
        hashMap.put("userRight", this.userRight);
        if (!IsStringUtil.isEmpty(this.monitorParam)) {
            hashMap.put("paramJson", this.monitorParam);
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.NewMonitorListLibActivity.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                MonitorGroupJsonBean monitorGroupJsonBean = (MonitorGroupJsonBean) new Gson().fromJson(str2, MonitorGroupJsonBean.class);
                if (monitorGroupJsonBean == null || monitorGroupJsonBean.getList() == null || monitorGroupJsonBean.getList().size() <= 0) {
                    iGetMonitorGroupCallBack.getDataFail();
                } else {
                    iGetMonitorGroupCallBack.getDataSucc(monitorGroupJsonBean.getList());
                }
            }

            public void onFail(String str2, String str3) {
                iGetMonitorGroupCallBack.getDataFail();
            }

            public void onFail(int i, String str2) {
                iGetMonitorGroupCallBack.getDataFail();
            }
        }, new Object[0]);
    }

    public void getMonitorItems(MonitorGroupJsonBean.MonitorGroup monitorGroup, final IGetMonitorItemCallBack iGetMonitorItemCallBack) {
        if (monitorGroup == null || IsStringUtil.isEmpty(monitorGroup.getDirID())) {
            hideLoading();
            return;
        }
        String str = this.schoolIP + getString(2131821321);
        HashMap hashMap = new HashMap();
        hashMap.put("cpos", monitorGroup.getThisGroupID());
        hashMap.put("selectSchoolID", this.selectSchoolID);
        hashMap.put("selectMonitorType", this.selectMonitorType);
        hashMap.put("vmid", monitorGroup.getDirID());
        hashMap.put("userID", this.userID);
        hashMap.put("userRight", this.userRight);
        hashMap.put("sflag", String.valueOf(1));
        if (!IsStringUtil.isEmpty(this.monitorParam)) {
            hashMap.put("paramJson", this.monitorParam);
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.NewMonitorListLibActivity.5
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                iGetMonitorItemCallBack.getDataSucc(((MonitorItemJsonBean) new Gson().fromJson(str2, MonitorItemJsonBean.class)).getList());
            }

            public void onFail(String str2, String str3) {
                NewMonitorListLibActivity newMonitorListLibActivity = NewMonitorListLibActivity.this;
                newMonitorListLibActivity.showToastMsg(newMonitorListLibActivity.getString(2131821396));
                iGetMonitorItemCallBack.getDataFail();
            }

            public void onFail(int i, String str2) {
                NewMonitorListLibActivity newMonitorListLibActivity = NewMonitorListLibActivity.this;
                newMonitorListLibActivity.showToastMsg(newMonitorListLibActivity.getString(2131821396));
                iGetMonitorItemCallBack.getDataFail();
            }

            public void onFinish() {
                NewMonitorListLibActivity.this.hideLoading();
            }
        }, new Object[0]);
    }

    public boolean isShowPlayBackBtn(MonitorItemJsonBean.MonitorItem monitorItem) {
        String monitorType = monitorItem.getMonitorType();
        String isplayBack = monitorItem.getIsplayBack();
        if (IsStringUtil.isEmpty(monitorType) || IsStringUtil.isEmpty(isplayBack)) {
            return false;
        }
        monitorType.hashCode();
        if (monitorType.equals("dahua") || monitorType.equals("haikang")) {
            return "1".equals(isplayBack);
        }
        return false;
    }

    public boolean isShowStreamPlayBackBtn(MonitorItemJsonBean.MonitorItem monitorItem) {
        String isplayBack = monitorItem.getIsplayBack();
        return !IsStringUtil.isEmpty(isplayBack) && "1".equals(isplayBack) && this.userID.length() == 4;
    }

    public boolean isShowVoiceTalkBtn(MonitorItemJsonBean.MonitorItem monitorItem) {
        return "haikang".equals(monitorItem.getMonitorType()) && "1".equals(monitorItem.getIsTalk());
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
        if (str == null || !str.equals(format) || this.trytime < this.playTimesNow) {
            SPUtils.put(this, "playtime", format);
            return 0L;
        }
        return JConstants.MIN;
    }

    public String getDefultVideoStatus(MonitorItemJsonBean.MonitorItem monitorItem) {
        return monitorItem.getVideoStatus();
    }

    public void canKeepPlay() {
        "家长".equals(this.userType);
    }

    public void canGotoFullPreview(IPermissionCheckCallBack iPermissionCheckCallBack) {
        if (!this.isVip.booleanValue()) {
            showBecomeVIPAlert(getString(R.string.monitor_vip_full));
        } else {
            iPermissionCheckCallBack.onHavePermission();
        }
    }

    public void canPlayStream(IPermissionCheckCallBack iPermissionCheckCallBack) {
        if (!this.isVip.booleanValue()) {
            showBecomeVIPAlert(getString(R.string.monitor_vip_jisu));
        } else {
            iPermissionCheckCallBack.onHavePermission();
        }
    }

    public void OnTestPlayOver() {
        showToastMsg(2131821392);
        finish();
    }

    public Intent getFullPreViewIntent(Activity activity) {
        Intent intent = new Intent(activity, NewMonitorPreviewLibActivity.class);
        intent.putExtra("isVip", this.isVip);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onClickPlay() {
        int i = this.playTimesNow + 1;
        this.playTimesNow = i;
        SPUtils.put(this, "playTimesNow", Integer.valueOf(i));
    }

    public boolean setSoundswith(MonitorItemJsonBean.MonitorItem monitorItem) {
        return "教师".equals(this.userType) || getString(2131821701).equals(monitorItem.getMonitorName());
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, NewMonitorListLibActivity.class));
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, NewMonitorListLibActivity.class);
        intent.putExtra("schoolid", str);
        intent.putExtra("monitortype", str2);
        context.startActivity(intent);
    }

    public static void startActivity(Context context, String str) {
        Intent intent = new Intent(context, NewMonitorListLibActivity.class);
        intent.putExtra("monitorParam", str);
        context.startActivity(intent);
    }
}