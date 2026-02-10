package com.example.is.activities.quan;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.quan.QuanActivitiesAdapter;
import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.QuanGetActivityspresenter;
import com.example.is.view.IGetQuanActivitysView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;

public class QuanActivitiesListActivity extends BaseMVPActivity<IGetQuanActivitysView, QuanGetActivityspresenter> implements IGetQuanActivitysView, PullToRefreshBase.OnRefreshListener<ListView> {
    private ImageButton backView;
    private String findArea;
    private String findKeyword;
    private boolean isRefreshing;
    private QuanActivitiesAdapter listAdapter;
    private PullToRefreshListView mListView;
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private LinearLayout titleLayout;
    private TextView titleView;
    private String userID;
    private int pageNo = 0;
    private ArrayList<QuanActivitiesJsonBean.QuanActivityBean> items = new ArrayList<>();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_quan_activity_list);
        findViews();
        initData(bundle);
        initView();
    }

    private void findViews() {
        this.backView = (ImageButton) findViewById(2131362903);
        this.titleView = (TextView) findViewById(2131362902);
        this.titleLayout = (LinearLayout) findViewById(2131362912);
        PullToRefreshListView findViewById = findViewById(R.id.list_quan_activity);
        this.mListView = findViewById;
        findViewById.setMode(PullToRefreshBase.Mode.BOTH);
        this.mListView.getLoadingLayoutProxy(false, true).setPullLabel(getString(R.string.pull_to_load));
        this.mListView.getLoadingLayoutProxy(false, true).setRefreshingLabel(getString(2131821266));
        this.mListView.getLoadingLayoutProxy(false, true).setReleaseLabel(getString(R.string.release_to_load));
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        if (bundle == null) {
            Intent intent = getIntent();
            this.findKeyword = intent.getStringExtra("activity_title");
            this.findArea = intent.getStringExtra("range");
        } else {
            this.findKeyword = bundle.getString("activity_title");
            this.findArea = bundle.getString("range");
        }
        getList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView() {
        this.titleView.setText(R.string.title_find_result);
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.backView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivitiesListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivitiesListActivity.this.finish();
            }
        });
        QuanActivitiesAdapter quanActivitiesAdapter = new QuanActivitiesAdapter(this, this.items, this.schoolID);
        this.listAdapter = quanActivitiesAdapter;
        this.mListView.setAdapter(quanActivitiesAdapter);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanActivitiesListActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                QuanActivitiesJsonBean.QuanActivityBean quanActivityBean = (QuanActivitiesJsonBean.QuanActivityBean) QuanActivitiesListActivity.this.items.get(i - 1);
                PullToRefreshBase.OnRefreshListener onRefreshListener = QuanActivitiesListActivity.this;
                SPUtils.put(onRefreshListener, QuanActivitiesListActivity.this.schoolID + "_" + QuanActivitiesListActivity.this.userID + "_quan_area", quanActivityBean.getActivity_id());
                QuanActivity.startActivity((Context) QuanActivitiesListActivity.this, quanActivityBean);
            }
        });
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("activity_title", this.findKeyword);
        bundle.putString("range", this.findArea);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.example.is.view.IGetQuanActivitysView
    public void refreshList(ArrayList<QuanActivitiesJsonBean.QuanActivityBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            int i = this.pageNo;
            if (i > 0) {
                this.pageNo = i - 1;
            } else {
                this.items.clear();
            }
            this.listAdapter.notifyDataSetChanged();
            showToastMsg(R.string.no_more_data);
        } else {
            if (this.pageNo <= 0) {
                this.items.clear();
            }
            this.items.addAll(arrayList);
            this.mListView.setFocusableInTouchMode(true);
            this.listAdapter.notifyDataSetChanged();
            if (this.pageNo <= 0) {
                ((ListView) this.mListView.getRefreshableView()).setSelection(0);
            }
        }
        this.mListView.setFocusableInTouchMode(true);
    }

    @Override // com.example.is.view.IGetQuanActivitysView
    public void RefreshComplete() {
        if (this.isRefreshing) {
            this.mListView.onRefreshComplete();
            this.isRefreshing = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IGetQuanActivitysView
    public void showAlertNoData() {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(getString(R.string.alert_have_not_activity));
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivitiesListActivity.3
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                QuanActivitiesListActivity.this.finish();
            }
        });
        iSAlertDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public QuanGetActivityspresenter m150createPersenter() {
        return new QuanGetActivityspresenter(this);
    }

    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        if (this.mListView.isHeaderShown()) {
            this.pageNo = 0;
        } else if (this.mListView.isFooterShown()) {
            this.pageNo++;
        }
    }

    private void getList() {
        showLoading(2131821266, true);
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.schoolID + "_" + this.userID);
        hashMap.put("range", this.findArea);
        hashMap.put("activity_title", this.findKeyword);
        hashMap.put("pageNo", Integer.valueOf(this.pageNo));
        ((QuanGetActivityspresenter) this.p).getActivityList(this.schoolIP + getString(R.string.method_find_quan_Activity), hashMap);
    }

    public static void startActivity(Context context, String str, String str2) {
        Intent intent = new Intent(context, QuanActivitiesListActivity.class);
        intent.putExtra("activity_title", str);
        if (!IsStringUtil.isEmpty(str2)) {
            intent.putExtra("range", str2);
        } else {
            intent.putExtra("range", "1");
        }
        context.startActivity(intent);
    }
}