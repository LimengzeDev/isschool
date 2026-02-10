package com.example.is.activities.monitor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import cn.jiguang.internal.JConstants;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.jsonbean.MonitorGetAllGroupJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.monitor.MemInfo;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.monitor.callback.IGetMonitorLeftGroupCallBack;
import com.monitor.callback.IGetMonitorRightItemCallBack;
import com.monitor.callback.IPermissionCheckCallBack;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.ui.MultiChildMonitorListBaseActivity;
import com.monitor.utils.treeDirectory.MultiChildrenBean;
import com.monitor.utils.treeDirectory.MultiLevelTreeAdapter;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.httplibrary.CommonHttpCallback;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

public class MultiChildMonitorListLibActivity extends MultiChildMonitorListBaseActivity {
    private static final String TAG = "MonitorActivity";
    private static final String functionMonitorParent = "getFMVideoDevice";
    private String monitorParam;
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private String selectFirstGroup;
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
    private List<MultiChildrenBean> mChildren = new ArrayList();
    private String selectLeftId = "";
    private String selectRightId = "";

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
        this.mDrawerLayout.addDrawerListener(new DrawerLayout.DrawerListener() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.1
            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(View view) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerSlide(View view, float f) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerStateChanged(int i) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerOpened(View view) {
                MultiChildMonitorListLibActivity.this.selectLeftId = "";
                MultiChildMonitorListLibActivity.this.selectRightId = "";
            }
        });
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.monitor.MultiChildMonitorListLibActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 implements IGetMonitorLeftGroupCallBack {
        final /* synthetic */ IGetMonitorLeftGroupCallBack val$callBack;

        AnonymousClass2(IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack) {
            this.val$callBack = iGetMonitorLeftGroupCallBack;
        }

        public void getDataFail(String str) {
            MultiChildMonitorListLibActivity.this.showToastMsg(str);
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [com.example.is.activities.monitor.MultiChildMonitorListLibActivity, android.content.Context] */
        public void getDataSucc(ArrayList<MultiChildrenBean> arrayList, String str) {
            MultiChildMonitorListLibActivity.this.mChildren.clear();
            Iterator<MultiChildrenBean> it = arrayList.iterator();
            while (it.hasNext()) {
                MultiChildrenBean next = it.next();
                next.setPath(next.getId());
                next.setPathName(next.getName());
                MultiChildMonitorListLibActivity.this.mChildren.add(next);
            }
            ?? r3 = MultiChildMonitorListLibActivity.this;
            final RecyclerView.Adapter multiLevelTreeAdapter = new MultiLevelTreeAdapter((Context) r3, ((MultiChildMonitorListLibActivity) r3).mChildren);
            MultiChildMonitorListLibActivity.this.sideMenu.setAdapter(multiLevelTreeAdapter);
            multiLevelTreeAdapter.setOnItemClickListener(new MultiLevelTreeAdapter.OnItemClickListener() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.2.1
                public void onCheckClick(View view, int i, MultiChildrenBean multiChildrenBean) {
                    MultiChildMonitorListLibActivity.this.monitorPathView.setText(multiChildrenBean.getPathName());
                    MultiChildMonitorListLibActivity.this.selectLeftId = multiChildrenBean.getParentId();
                    MultiChildMonitorListLibActivity.this.selectRightId = multiChildrenBean.getVideoInfo().getMonitorID();
                    MultiChildMonitorListLibActivity.this.getMonitorGroups(multiChildrenBean.getParentId(), MultiChildMonitorListLibActivity.this.selectLeftId, AnonymousClass2.this.val$callBack);
                    MultiChildMonitorListLibActivity.this.mDrawerLayout.closeDrawer(GravityCompat.START);
                }

                public void onOpenChildClick(View view, final int i, int i2, final MultiChildrenBean multiChildrenBean) {
                    if (i2 == 0) {
                        if (multiChildrenBean.getHasSubset() != null && "1".equals(multiChildrenBean.getHasSubset())) {
                            if (multiChildrenBean.getSubset() != null && multiChildrenBean.getSubset().size() > 0) {
                                multiLevelTreeAdapter.setOpenOrClose(MultiChildMonitorListLibActivity.this.mChildren, i);
                                multiLevelTreeAdapter.notifyDataSetChanged();
                                return;
                            }
                            MultiChildMonitorListLibActivity.this.getAllGroupByServer(multiChildrenBean.getId(), new IGetMonitorLeftGroupCallBack() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.2.1.1
                                public void getDataFail(String str2) {
                                    MultiChildMonitorListLibActivity.this.showToastMsg(str2);
                                }

                                public void getDataSucc(ArrayList<MultiChildrenBean> arrayList2, String str2) {
                                    Iterator<MultiChildrenBean> it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        MultiChildrenBean next2 = it2.next();
                                        next2.setPath(multiChildrenBean.getPath() + "/" + next2.getId());
                                        next2.setPathName(multiChildrenBean.getPathName() + "/" + next2.getName());
                                    }
                                    multiChildrenBean.setSubset(arrayList2);
                                    multiLevelTreeAdapter.setOpenOrClose(MultiChildMonitorListLibActivity.this.mChildren, i);
                                    multiLevelTreeAdapter.notifyDataSetChanged();
                                }
                            });
                            return;
                        }
                        onCheckClick(view, i, multiChildrenBean);
                        return;
                    }
                    onCheckClick(view, i, multiChildrenBean);
                }
            });
            MultiChildMonitorListLibActivity.this.mDrawerLayout.openDrawer(GravityCompat.START);
        }
    }

    public void getMonitorAllGroups(IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack) {
        getAllGroupByServer("-1", new AnonymousClass2(iGetMonitorLeftGroupCallBack));
    }

    public void getAllGroupByServer(String str, final IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        hashMap.put("parentId", str);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_monitor_get_group_list), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (str2 != null && !str2.equals("")) {
                    MonitorGetAllGroupJsonBean monitorGetAllGroupJsonBean = (MonitorGetAllGroupJsonBean) new Gson().fromJson(str2, MonitorGetAllGroupJsonBean.class);
                    if (monitorGetAllGroupJsonBean.isSuccess()) {
                        iGetMonitorLeftGroupCallBack.getDataSucc(monitorGetAllGroupJsonBean.getData(), "");
                        return;
                    } else {
                        iGetMonitorLeftGroupCallBack.getDataFail(monitorGetAllGroupJsonBean.getMessage());
                        return;
                    }
                }
                iGetMonitorLeftGroupCallBack.getDataFail(MultiChildMonitorListLibActivity.this.getString(2131821470));
            }

            public void onFail(String str2, String str3) {
                try {
                    iGetMonitorLeftGroupCallBack.getDataFail(str2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            public void onFail(int i, String str2) {
                try {
                    iGetMonitorLeftGroupCallBack.getDataFail(MultiChildMonitorListLibActivity.this.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Object[0]);
    }

    public void get_isvipv() {
        HashMap hashMap = new HashMap();
        hashMap.put("schoolid", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + getString(R.string.monitor_is_vip_url), hashMap, new ISHttpCallback() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.4
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                Log.e("push", str);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                try {
                    onFailure(MultiChildMonitorListLibActivity.this.getString(i));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            /* JADX WARN: Type inference failed for: r4v5, types: [com.example.is.activities.monitor.MultiChildMonitorListLibActivity, android.content.Context] */
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str) {
                MemInfo memInfo;
                if (str != null && !str.equals("") && !str.contains("错误") && (memInfo = (MemInfo) new Gson().fromJson(str, MemInfo.class)) != null && memInfo.getRight() != null) {
                    if ("0".equals(memInfo.getRight())) {
                        MultiChildMonitorListLibActivity.this.isVip = true;
                    } else {
                        String times = memInfo.getTimes();
                        if (BaseStringUtil.isNumeric(times)) {
                            MultiChildMonitorListLibActivity.this.trytime = Integer.parseInt(times);
                        }
                    }
                }
                String str2 = (String) SPUtils.get(MultiChildMonitorListLibActivity.this, "playtime", "");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                String format = simpleDateFormat.format(new Date());
                if (str2 == null || !str2.equals(format)) {
                    SPUtils.put(MultiChildMonitorListLibActivity.this, "playtime", format);
                    ?? r4 = MultiChildMonitorListLibActivity.this;
                    SPUtils.put((Context) r4, "trytime", Integer.valueOf(((MultiChildMonitorListLibActivity) r4).trytime));
                    SPUtils.put(MultiChildMonitorListLibActivity.this, "playTimesNow", 0);
                    MultiChildMonitorListLibActivity.this.playTimesNow = 0;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showBecomeVIPAlert(String str) {
        ISAlertDialog.createDialog(this, 2131820695, str, 2131822033, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.5
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                ISFirstWebviewActivity.startActvityWithViewName(MultiChildMonitorListLibActivity.this, "vipinfonew.view", "", "");
            }
        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.6
            public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }).show();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void getMonitorGroups(String str, final String str2, final IGetMonitorLeftGroupCallBack iGetMonitorLeftGroupCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("parentId", str);
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_monitor_get_group_list_by_child), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.7
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                MonitorGetAllGroupJsonBean monitorGetAllGroupJsonBean = (MonitorGetAllGroupJsonBean) new Gson().fromJson(str3, MonitorGetAllGroupJsonBean.class);
                if (monitorGetAllGroupJsonBean == null || monitorGetAllGroupJsonBean.getData() == null || monitorGetAllGroupJsonBean.getData().size() <= 0) {
                    iGetMonitorLeftGroupCallBack.getDataFail(MultiChildMonitorListLibActivity.this.getString(2131821470));
                } else {
                    iGetMonitorLeftGroupCallBack.getDataSucc(monitorGetAllGroupJsonBean.getData(), str2);
                }
            }

            public void onFail(String str3, String str4) {
                iGetMonitorLeftGroupCallBack.getDataFail(MultiChildMonitorListLibActivity.this.getString(2131821470));
            }

            public void onFail(int i, String str3) {
                iGetMonitorLeftGroupCallBack.getDataFail(MultiChildMonitorListLibActivity.this.getString(2131821470));
            }
        }, new Object[0]);
    }

    public void getMonitorItems(MultiChildrenBean multiChildrenBean, final IGetMonitorRightItemCallBack iGetMonitorRightItemCallBack) {
        if (multiChildrenBean == null || IsStringUtil.isEmpty(multiChildrenBean.getId())) {
            hideLoading();
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("parentId", multiChildrenBean.getId());
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_monitor_get_group_list), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.monitor.MultiChildMonitorListLibActivity.8
            public void onCancelled() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                MonitorGetAllGroupJsonBean monitorGetAllGroupJsonBean = (MonitorGetAllGroupJsonBean) new Gson().fromJson(str, MonitorGetAllGroupJsonBean.class);
                if (monitorGetAllGroupJsonBean.getData() != null && monitorGetAllGroupJsonBean.getData().size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < monitorGetAllGroupJsonBean.getData().size(); i++) {
                        MonitorItemJsonBean.MonitorItem videoInfo = monitorGetAllGroupJsonBean.getData().get(i).getVideoInfo();
                        videoInfo.setStreamUrlStr(videoInfo.getUrl());
                        videoInfo.setAesPwd(false);
                        arrayList.add(videoInfo);
                    }
                    iGetMonitorRightItemCallBack.getDataSucc(arrayList, MultiChildMonitorListLibActivity.this.selectRightId);
                    return;
                }
                iGetMonitorRightItemCallBack.getDataFail();
            }

            public void onFail(String str, String str2) {
                MultiChildMonitorListLibActivity multiChildMonitorListLibActivity = MultiChildMonitorListLibActivity.this;
                multiChildMonitorListLibActivity.showToastMsg(multiChildMonitorListLibActivity.getString(2131821396));
                iGetMonitorRightItemCallBack.getDataFail();
            }

            public void onFail(int i, String str) {
                MultiChildMonitorListLibActivity multiChildMonitorListLibActivity = MultiChildMonitorListLibActivity.this;
                multiChildMonitorListLibActivity.showToastMsg(multiChildMonitorListLibActivity.getString(2131821396));
                iGetMonitorRightItemCallBack.getDataFail();
            }

            public void onFinish() {
                MultiChildMonitorListLibActivity.this.hideLoading();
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
        context.startActivity(new Intent(context, MultiChildMonitorListLibActivity.class));
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, MultiChildMonitorListLibActivity.class);
        intent.putExtra("schoolid", str);
        intent.putExtra("monitortype", str2);
        context.startActivity(intent);
    }

    public static void startActivity(Context context, String str) {
        Intent intent = new Intent(context, MultiChildMonitorListLibActivity.class);
        intent.putExtra("monitorParam", str);
        context.startActivity(intent);
    }
}