package com.example.is.activities.tool.fence;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.services.core.ServiceSettings;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.fence.HomeSchoolRouteListActivity;
import com.example.is.adapter.HomeSchoolRouteListAdapter;
import com.example.is.adapter.PopNoImageAdapter;
import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteGroupsBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.HomeSchoolRouteDataPresenter;
import com.example.is.view.IHomeSchoolRouteDataView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.ImageTextViewUtil;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HomeSchoolRouteListActivity extends BaseMVPActivity<IHomeSchoolRouteDataView, HomeSchoolRouteDataPresenter> implements IHomeSchoolRouteDataView, PullToRefreshBase.OnRefreshListener<ListView> {
    private static final String IS_EDIT_TRUE = "1";
    private HomeSchoolRouteListAdapter adapter;
    private boolean isRefreshing;
    private RelativeLayout linearLayout;
    private PullToRefreshListView mListView;
    private PopupWindow mRouteShaPePop;
    private HomeSchoolRouteDataItem needDeleteFence;
    private TextView optionText;
    private PopupWindow popupWindow;
    private String schoolID;
    private String schoolIP;
    private ImageTextViewUtil title;
    private String userID;
    private ArrayList<HomeSchoolRouteDataItem> FenceList = new ArrayList<>();
    private int selectPosition = 0;
    private HomeSchoolRouteGroupsBean selectItem = null;
    private ArrayList<Map<String, Object>> oList = new ArrayList<>();
    private int pageNo = 1;
    private AdapterView.OnItemClickListener clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity.3
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            HomeSchoolRouteListActivity.this.title.setText((String) ((Map) HomeSchoolRouteListActivity.this.oList.get(i)).get("strList"));
            HomeSchoolRouteListActivity.this.selectPosition = i;
            HomeSchoolRouteListActivity homeSchoolRouteListActivity = HomeSchoolRouteListActivity.this;
            homeSchoolRouteListActivity.selectItem = (HomeSchoolRouteGroupsBean) ((Map) homeSchoolRouteListActivity.oList.get(i)).get("item");
            HomeSchoolRouteListActivity.this.pageNo = 1;
            HomeSchoolRouteListActivity.this.FenceList.clear();
            HomeSchoolRouteListActivity.this.adapter.notifyDataSetChanged();
            HomeSchoolRouteListActivity.this.optionText.setVisibility("1".equals(HomeSchoolRouteListActivity.this.selectItem.getIsEdit()) ? 0 : 4);
            HomeSchoolRouteListActivity.this.requestFenceList();
            if (HomeSchoolRouteListActivity.this.popupWindow.isShowing()) {
                HomeSchoolRouteListActivity.this.popupWindow.dismiss();
            }
        }
    };
    private View.OnClickListener RouteShaPeItemsOnClick = new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity.4
        /* JADX WARN: Type inference failed for: r6v4, types: [com.example.is.activities.tool.fence.HomeSchoolRouteListActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r6v7, types: [com.example.is.activities.tool.fence.HomeSchoolRouteListActivity, android.app.Activity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == 2131361909) {
                HomeSchoolRouteListActivity.this.mRouteShaPePop.dismiss();
            } else if (id == 2131361929) {
                ?? r6 = HomeSchoolRouteListActivity.this;
                HomeSchoolRoutePolygonMapActivity.startMyActivity(r6, null, ((HomeSchoolRouteListActivity) r6).selectItem.getType(), HomeSchoolRouteListActivity.this.selectItem.getTypeName(), "1".equals(HomeSchoolRouteListActivity.this.selectItem.getIsEdit()));
                HomeSchoolRouteListActivity.this.mRouteShaPePop.dismiss();
            } else if (id != 2131361945) {
            } else {
                ?? r62 = HomeSchoolRouteListActivity.this;
                HomeSchoolRouteMapActivity.startMyActivity(r62, null, ((HomeSchoolRouteListActivity) r62).selectItem.getType(), HomeSchoolRouteListActivity.this.selectItem.getTypeName(), "1".equals(HomeSchoolRouteListActivity.this.selectItem.getIsEdit()));
                HomeSchoolRouteListActivity.this.mRouteShaPePop.dismiss();
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_list_refresh);
        ServiceSettings.updatePrivacyShow(this, true, true);
        ServiceSettings.updatePrivacyAgree(this, true);
        findViewById();
        initData();
        initViews();
    }

    private void findViewById() {
        this.linearLayout = (RelativeLayout) findViewById(2131362912);
        this.title = findViewById(2131362902);
        this.optionText = (TextView) findViewById(R.id.optionText);
        this.mListView = findViewById(R.id.fence_List);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRouteListActivity.this.m175lambda$findViewById$0$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(view);
            }
        });
        this.optionText.setText(getString(R.string.button_add));
        this.optionText.setVisibility(4);
        this.optionText.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRouteListActivity.this.m176lambda$findViewById$1$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViewById$0$com-example-is-activities-tool-fence-HomeSchoolRouteListActivity  reason: not valid java name */
    public /* synthetic */ void m175lambda$findViewById$0$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViewById$1$com-example-is-activities-tool-fence-HomeSchoolRouteListActivity  reason: not valid java name */
    public /* synthetic */ void m176lambda$findViewById$1$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(View view) {
        showRouteShaPePopupWindows(this.RouteShaPeItemsOnClick);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData() {
        if (getIntent() == null) {
            showToastMsg(R.string.toast_no_data);
            finish();
            return;
        }
        this.title.setText((int) R.string.home_school_guardian);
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
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.userID);
        hashMap.put("slId", this.schoolID);
        ((HomeSchoolRouteDataPresenter) this.p).requestGroups(this.schoolIP + getString(R.string.method_home_school_guardian_groups), hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        this.title.setImageInView(2, (int) R.drawable.quan_select);
        this.title.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeSchoolRouteListActivity homeSchoolRouteListActivity = HomeSchoolRouteListActivity.this;
                homeSchoolRouteListActivity.showPopupWindow(homeSchoolRouteListActivity.title.getWidth() / 4, 10, 2.5f);
                HomeSchoolRouteListActivity.this.title.setImageInView(2, (int) R.drawable.quan_close);
            }
        });
        this.mListView.setOnRefreshListener(this);
        this.mListView.setMode(PullToRefreshBase.Mode.BOTH);
        this.mListView.getLoadingLayoutProxy(false, true).setPullLabel(getString(R.string.pull_to_load));
        this.mListView.getLoadingLayoutProxy(false, true).setRefreshingLabel(getString(2131821266));
        this.mListView.getLoadingLayoutProxy(false, true).setReleaseLabel(getString(R.string.release_to_load));
        ((ListView) this.mListView.getRefreshableView()).setHeaderDividersEnabled(false);
        this.mListView.setFocusableInTouchMode(true);
        ((ListView) this.mListView.getRefreshableView()).setOnItemLongClickListener(new AnonymousClass2());
        this.adapter = new HomeSchoolRouteListAdapter(this.FenceList, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 implements AdapterView.OnItemLongClickListener {
        AnonymousClass2() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, final int i, long j) {
            if ("1".equals(HomeSchoolRouteListActivity.this.selectItem.getIsEdit()) && !FastDoubleClickUtil.fastDoubleClick()) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(HomeSchoolRouteListActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(HomeSchoolRouteListActivity.this.getString(R.string.delete_fence_confirm));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$2$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        HomeSchoolRouteListActivity.AnonymousClass2.this.m180lambda$onItemLongClick$0$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity$2(i, iSAlertDialog2, view2);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.show();
                return true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onItemLongClick$0$com-example-is-activities-tool-fence-HomeSchoolRouteListActivity$2  reason: not valid java name */
        public /* synthetic */ void m180lambda$onItemLongClick$0$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity$2(int i, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            HomeSchoolRouteListActivity.this.deleteItem(i - 1);
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 37542) {
            this.pageNo = 1;
            this.FenceList.clear();
            requestFenceList();
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public HomeSchoolRouteDataPresenter m179createPersenter() {
        return new HomeSchoolRouteDataPresenter(this);
    }

    @Override // com.example.is.view.IHomeSchoolRouteDataView
    public void getGroupsSucc(ArrayList<HomeSchoolRouteGroupsBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        HomeSchoolRouteGroupsBean homeSchoolRouteGroupsBean = arrayList.get(0);
        if ("1".equals(homeSchoolRouteGroupsBean.getIsEdit())) {
            this.optionText.setVisibility(0);
        } else {
            this.optionText.setVisibility(4);
        }
        this.pageNo = 1;
        this.selectItem = homeSchoolRouteGroupsBean;
        this.FenceList.clear();
        this.title.setText(homeSchoolRouteGroupsBean.getTypeName());
        requestFenceList();
        this.oList.clear();
        Iterator<HomeSchoolRouteGroupsBean> it = arrayList.iterator();
        while (it.hasNext()) {
            HomeSchoolRouteGroupsBean next = it.next();
            HashMap hashMap = new HashMap();
            hashMap.put("strList", next.getTypeName());
            hashMap.put("typeId", next.getType());
            hashMap.put("isEdit", next.getIsEdit());
            hashMap.put("item", next);
            this.oList.add(hashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IHomeSchoolRouteDataView
    public void getDataSucc(ArrayList<HomeSchoolRouteDataItem> arrayList) {
        this.FenceList.addAll(arrayList);
        ArrayList<HomeSchoolRouteDataItem> arrayList2 = this.FenceList;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            this.mListView.setVisibility(4);
            AlertUtil.showConfirmAlertWithClickListener(this, 2131820695, (int) R.string.have_not_guardian_group, 2131820897, (DialogInterface.OnClickListener) null);
            return;
        }
        this.mListView.setVisibility(0);
        this.mListView.setAdapter(this.adapter);
        ((ListView) this.mListView.getRefreshableView()).setSelection(this.FenceList.indexOf(arrayList.get(0)));
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                HomeSchoolRouteListActivity.this.m177lambda$getDataSucc$2$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$getDataSucc$2$com-example-is-activities-tool-fence-HomeSchoolRouteListActivity  reason: not valid java name */
    public /* synthetic */ void m177lambda$getDataSucc$2$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity(AdapterView adapterView, View view, int i, long j) {
        int i2 = i - 1;
        String valueOf = String.valueOf(this.FenceList.get(i2).getId());
        if ("1".equals(this.FenceList.get(i2).getAreaStatus())) {
            HomeSchoolRoutePolygonMapActivity.startMyActivity(this, valueOf, this.selectItem.getType(), this.selectItem.getTypeName(), "1".equals(this.selectItem.getIsEdit()));
        } else {
            HomeSchoolRouteMapActivity.startMyActivity(this, valueOf, this.selectItem.getType(), this.selectItem.getTypeName(), "1".equals(this.selectItem.getIsEdit()));
        }
    }

    @Override // com.example.is.view.IHomeSchoolRouteDataView
    public void deleteFenceSucc() {
        if (this.needDeleteFence == null) {
            return;
        }
        Iterator<HomeSchoolRouteDataItem> it = this.FenceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HomeSchoolRouteDataItem next = it.next();
            if (this.needDeleteFence.getId().equals(next.getId())) {
                this.FenceList.remove(next);
                break;
            }
        }
        this.adapter.notifyDataSetChanged();
        this.needDeleteFence = null;
    }

    @Override // com.example.is.view.IHomeSchoolRouteDataView
    public void deleteFenceFail() {
        this.needDeleteFence = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestFenceList() {
        String str = this.schoolIP + getString(R.string.method_home_school_guardian_data);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.userID);
        hashMap.put("slId", this.schoolID);
        HomeSchoolRouteGroupsBean homeSchoolRouteGroupsBean = this.selectItem;
        if (homeSchoolRouteGroupsBean != null) {
            hashMap.put("areaType", homeSchoolRouteGroupsBean.getType());
        }
        hashMap.put("pageNo", Integer.valueOf(this.pageNo));
        ((HomeSchoolRouteDataPresenter) this.p).requestFenceData(str, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteItem(int i) {
        HomeSchoolRouteDataItem homeSchoolRouteDataItem = this.FenceList.get(i);
        this.needDeleteFence = homeSchoolRouteDataItem;
        HashMap hashMap = new HashMap();
        hashMap.put("slId", this.schoolID);
        hashMap.put("userId", this.userID);
        hashMap.put("id", homeSchoolRouteDataItem.getId());
        ((HomeSchoolRouteDataPresenter) this.p).deleteFenceItem(this.schoolIP + getString(R.string.method_home_school_guardian_delete), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPopupWindow(int i, int i2, float f) {
        ListView listView = new ListView(this);
        PopNoImageAdapter popNoImageAdapter = new PopNoImageAdapter(this.oList, this);
        listView.setAdapter((ListAdapter) popNoImageAdapter);
        popNoImageAdapter.setSelect(this.selectPosition);
        listView.setOnItemClickListener(this.clickListener);
        listView.setOverScrollMode(2);
        listView.setBackgroundResource(R.drawable.shape_title_popup_bg);
        listView.setDividerHeight(0);
        this.popupWindow = new PopupWindow((Context) this);
        listView.measure(0, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = (int) (windowManager.getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.popupWindow.setWidth((int) (width / f));
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteListActivity$$ExternalSyntheticLambda3
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                HomeSchoolRouteListActivity.this.m178lambda$showPopupWindow$3$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity();
            }
        });
        this.popupWindow.showAsDropDown(this.title, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showPopupWindow$3$com-example-is-activities-tool-fence-HomeSchoolRouteListActivity  reason: not valid java name */
    public /* synthetic */ void m178lambda$showPopupWindow$3$comexampleisactivitiestoolfenceHomeSchoolRouteListActivity() {
        this.title.setImageInView(2, (int) R.drawable.quan_select);
    }

    private int getListHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            View view = adapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            i += view.getMeasuredHeight();
        }
        return i;
    }

    private void showRouteShaPePopupWindows(View.OnClickListener onClickListener) {
        this.mRouteShaPePop = new PopupWindow();
        View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.getphoto, (ViewGroup) null);
        Button button = (Button) inflate.findViewById(R.id.btn_take_photo);
        Button button2 = (Button) inflate.findViewById(R.id.btn_pick_photo);
        Button button3 = (Button) inflate.findViewById(R.id.btn_pick_photo_more);
        Button button4 = (Button) inflate.findViewById(R.id.btn_pick_file);
        button3.setVisibility(8);
        button4.setVisibility(8);
        button.setText(R.string.circle_fence);
        button2.setText(R.string.polygon_fence);
        button2.setOnClickListener(onClickListener);
        button3.setOnClickListener(onClickListener);
        button.setOnClickListener(onClickListener);
        button4.setOnClickListener(onClickListener);
        ((Button) inflate.findViewById(2131361909)).setOnClickListener(onClickListener);
        this.mRouteShaPePop.setContentView(inflate);
        this.mRouteShaPePop.setWidth(-1);
        this.mRouteShaPePop.setHeight(-1);
        this.mRouteShaPePop.setFocusable(true);
        this.mRouteShaPePop.setOutsideTouchable(true);
        this.mRouteShaPePop.setBackgroundDrawable(new BitmapDrawable());
        this.mRouteShaPePop.showAtLocation(findViewById(2131362902), 81, 0, 0);
    }

    public static void startMyActivity(Context context) {
        context.startActivity(new Intent(context, HomeSchoolRouteListActivity.class));
    }

    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        if (this.mListView.isHeaderShown()) {
            this.pageNo = 1;
            this.FenceList.clear();
            requestFenceList();
        } else if (this.mListView.isFooterShown()) {
            this.pageNo++;
            requestFenceList();
        }
    }

    @Override // com.example.is.view.IHomeSchoolRouteDataView
    public void RefreshComplete() {
        if (this.isRefreshing) {
            this.mListView.onRefreshComplete();
            this.isRefreshing = false;
        }
    }
}