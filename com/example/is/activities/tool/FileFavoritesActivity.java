package com.example.is.activities.tool;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.FileFavoritesAdapter;
import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.FileFavoritesPresenter;
import com.example.is.view.IFileFavoritesView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.fileselectorlibrary.fragments.BaseFileSelectorFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FileFavoritesActivity extends BaseMVPActivity<IFileFavoritesView, FileFavoritesPresenter> implements IFileFavoritesView, PullToRefreshBase.OnRefreshListener<ListView> {
    private static final String TAG = "ShowVideoActivity";
    private FileFavoritesAdapter adapter;
    private ArrayList<GeiFileFavoritesJsonBean.FileJsonBean> fileList;
    private boolean isRefreshing;
    private PullToRefreshListView mListView;
    private String navicolor;
    private String schoolId;
    private String schoolIp;
    private ImageButton titleBack;
    private LinearLayout titleLayout;
    private TextView titleView;
    private String userId;
    private int pageNo = 0;
    private BaseFileSelectorFragment.OnRecyclerItemClickListener itemClickListener = new BaseFileSelectorFragment.OnRecyclerItemClickListener() { // from class: com.example.is.activities.tool.FileFavoritesActivity$$ExternalSyntheticLambda2
        public final void onItemClick(int i, List list) {
            new Intent().putExtra("file", (Parcelable) list.get(i));
        }
    };

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_file_favorites);
        findViews();
        initData();
        initViews();
    }

    private void findViews() {
        this.titleLayout = (LinearLayout) findViewById(2131362912);
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.titleView = (TextView) findViewById(2131362902);
        this.mListView = findViewById(R.id.rv_file);
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolIp = loginInfo.getSchoolIp();
        this.schoolId = loginInfo.getSchoolID();
        this.userId = loginInfo.getUserID();
        this.navicolor = loginInfo.getNavicolor();
        this.fileList = new ArrayList<>();
        getData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        this.titleView.setText(R.string.favorite);
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.FileFavoritesActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FileFavoritesActivity.this.m170lambda$initViews$0$comexampleisactivitiestoolFileFavoritesActivity(view);
            }
        });
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.mListView.setOnRefreshListener(this);
        this.mListView.setMode(PullToRefreshBase.Mode.BOTH);
        this.mListView.getLoadingLayoutProxy(false, true).setPullLabel(getString(R.string.pull_to_load));
        this.mListView.getLoadingLayoutProxy(false, true).setRefreshingLabel(getString(2131821266));
        this.mListView.getLoadingLayoutProxy(false, true).setReleaseLabel(getString(R.string.release_to_load));
        FileFavoritesAdapter fileFavoritesAdapter = new FileFavoritesAdapter(this, this.fileList, this.itemClickListener);
        this.adapter = fileFavoritesAdapter;
        this.mListView.setAdapter(fileFavoritesAdapter);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.FileFavoritesActivity$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                FileFavoritesActivity.this.m171lambda$initViews$1$comexampleisactivitiestoolFileFavoritesActivity(adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-FileFavoritesActivity  reason: not valid java name */
    public /* synthetic */ void m170lambda$initViews$0$comexampleisactivitiestoolFileFavoritesActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-activities-tool-FileFavoritesActivity  reason: not valid java name */
    public /* synthetic */ void m171lambda$initViews$1$comexampleisactivitiestoolFileFavoritesActivity(AdapterView adapterView, View view, int i, long j) {
        GeiFileFavoritesJsonBean.FileJsonBean fileJsonBean = this.fileList.get(i - 1);
        Intent intent = new Intent();
        intent.putExtra("fileName", fileJsonBean.getFileName());
        intent.putExtra("filePath", fileJsonBean.getFilePath());
        intent.putExtra("fileSize", fileJsonBean.getFileSize());
        intent.putExtra("time", fileJsonBean.getTime());
        intent.putExtra("iconUrl", fileJsonBean.getIconUrl());
        intent.putExtra("fileType", fileJsonBean.getFileType());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: createPersenter */
    public FileFavoritesPresenter m172createPersenter() {
        return new FileFavoritesPresenter();
    }

    public void onBackPressed() {
        finish();
    }

    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        if (this.mListView.isHeaderShown()) {
            this.pageNo = 0;
            getData();
        } else if (this.mListView.isFooterShown()) {
            this.pageNo++;
            getData();
        }
    }

    @Override // com.example.is.view.IFileFavoritesView
    public void refreshList(List<GeiFileFavoritesJsonBean.FileJsonBean> list) {
        if (list == null || list.size() <= 0) {
            int i = this.pageNo;
            if (i > 0) {
                this.pageNo = i - 1;
            } else {
                this.fileList.clear();
            }
            this.adapter.notifyDataSetChanged();
            showToastMsg(R.string.no_more_data);
        } else {
            if (this.pageNo <= 0) {
                this.fileList.clear();
            }
            this.fileList.addAll(list);
            this.mListView.setFocusableInTouchMode(true);
            this.adapter.notifyDataSetChanged();
            if (this.pageNo <= 0) {
                ((ListView) this.mListView.getRefreshableView()).setSelection(0);
            }
        }
        this.mListView.setFocusableInTouchMode(true);
    }

    @Override // com.example.is.view.IFileFavoritesView
    public void RefreshComplete() {
        if (this.isRefreshing) {
            this.mListView.onRefreshComplete();
            this.isRefreshing = false;
        }
    }

    private void getData() {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolId);
        hashMap.put("userid", this.userId);
        hashMap.put("pageNum", Integer.valueOf(this.pageNo));
        ((FileFavoritesPresenter) this.p).payToCreateOrder(this.schoolIp + getString(R.string.method_get_file_favorites), hashMap);
    }
}