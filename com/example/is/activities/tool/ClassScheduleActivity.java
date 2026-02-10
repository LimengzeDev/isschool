package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ContentAdapter;
import com.example.is.adapter.TopTabAdpater;
import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ClassSchedulePresenter;
import com.example.is.utils.ui.CustomHorizontalScrollView;
import com.example.is.view.IClassScheduleView;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ClassScheduleActivity extends BaseMVPActivity<IClassScheduleView, ClassSchedulePresenter> implements ContentAdapter.OnContentScrollListener, IClassScheduleView {
    private ImageButton backBtn;
    private ContentAdapter contentAdapter;
    private CustomHorizontalScrollView horScrollview;
    private RelativeLayout layout;
    private LinearLayout llTopRoot;
    private ClassScheduleJsonBean mClassScheduleJsonBean;
    private String navicolor;
    private RecyclerView recyclerContent;
    private RecyclerView rvTabRight;
    private String schoolId;
    private String schoolIp;
    private SwipeRefreshLayout swipeRefresh;
    private TextView titleText;
    private TopTabAdpater topTabAdpater;
    private TextView tvLeftTitle;
    private String userId;
    private String userNameName;
    private List<ClassScheduleJsonBean.ResultDateListBean> mEntities = new ArrayList();
    private List<String> rightMoveDatas = new ArrayList();
    private String[] topTabs = new String[7];

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_class_schedule);
        findViews();
        initData();
        initViews();
    }

    private void findViews() {
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.titleText = (TextView) findViewById(2131362902);
        this.tvLeftTitle = (TextView) findViewById(R.id.tv_left_title);
        this.rvTabRight = (RecyclerView) findViewById(R.id.rv_tab_right);
        this.horScrollview = (CustomHorizontalScrollView) findViewById(R.id.hor_scrollview);
        this.llTopRoot = (LinearLayout) findViewById(R.id.ll_top_root);
        this.recyclerContent = (RecyclerView) findViewById(R.id.recycler_content);
        this.swipeRefresh = (SwipeRefreshLayout) findViewById(R.id.swipe_refresh);
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolIp = loginInfo.getSchoolIp();
        this.schoolId = loginInfo.getSchoolID();
        this.userId = loginInfo.getUserID();
        this.userNameName = loginInfo.getUserName();
        this.navicolor = loginInfo.getNavicolor();
        getClassSchedule();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        this.titleText.setVisibility(0);
        this.titleText.setText(R.string.class_schedule);
        StatusBarUtil.initSystemBar(this, this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.ClassScheduleActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClassScheduleActivity.this.m166lambda$initViews$0$comexampleisactivitiestoolClassScheduleActivity(view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.rvTabRight.setLayoutManager(linearLayoutManager);
        TopTabAdpater topTabAdpater = new TopTabAdpater(this);
        this.topTabAdpater = topTabAdpater;
        this.rvTabRight.setAdapter(topTabAdpater);
        this.recyclerContent.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerContent.setHasFixedSize(true);
        ContentAdapter contentAdapter = new ContentAdapter(this);
        this.contentAdapter = contentAdapter;
        this.recyclerContent.setAdapter(contentAdapter);
        this.contentAdapter.setOnContentScrollListener(this);
        this.recyclerContent.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.example.is.activities.tool.ClassScheduleActivity.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                List<ContentAdapter.ItemViewHolder> viewHolderCacheList = ClassScheduleActivity.this.contentAdapter.getViewHolderCacheList();
                if (viewHolderCacheList != null) {
                    int size = viewHolderCacheList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        viewHolderCacheList.get(i3).getHorItemScrollview().scrollTo(ClassScheduleActivity.this.contentAdapter.getOffestX(), 0);
                    }
                }
            }
        });
        this.horScrollview.setOnCustomScrollChangeListener(new CustomHorizontalScrollView.OnCustomScrollChangeListener() { // from class: com.example.is.activities.tool.ClassScheduleActivity.2
            @Override // com.example.is.utils.ui.CustomHorizontalScrollView.OnCustomScrollChangeListener
            public void onCustomScrollChange(CustomHorizontalScrollView customHorizontalScrollView, int i, int i2, int i3, int i4) {
                ClassScheduleActivity.this.contentAdapter.offestX = i;
                List<ContentAdapter.ItemViewHolder> viewHolderCacheList = ClassScheduleActivity.this.contentAdapter.getViewHolderCacheList();
                if (viewHolderCacheList != null) {
                    int size = viewHolderCacheList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        viewHolderCacheList.get(i5).getHorItemScrollview().scrollTo(i, 0);
                    }
                }
            }
        });
        this.swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.activities.tool.ClassScheduleActivity$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                ClassScheduleActivity.this.getClassSchedule();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-ClassScheduleActivity  reason: not valid java name */
    public /* synthetic */ void m166lambda$initViews$0$comexampleisactivitiestoolClassScheduleActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getClassSchedule() {
        HashMap hashMap = new HashMap();
        hashMap.put("imei", "110");
        ((ClassSchedulePresenter) this.p).getClassSchedule(this.schoolIp + getString(R.string.get_class_schedule), hashMap);
    }

    @Override // com.example.is.view.IClassScheduleView
    public void setClassScheduleInfo(ClassScheduleJsonBean classScheduleJsonBean) {
        if (classScheduleJsonBean.getResultDateList() != null) {
            setClassTime(classScheduleJsonBean.getResultDateList());
        } else {
            resetClassTime();
        }
        this.contentAdapter.setDatas(classScheduleJsonBean);
        this.swipeRefresh.setRefreshing(false);
        this.llTopRoot.setVisibility(0);
    }

    private void setClassTime(List<ClassScheduleJsonBean.ResultDateListBean> list) {
        this.topTabs = new String[7];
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
                    String[] strArr = this.topTabs;
                    strArr[0] = "星期一(" + list.get(i).getDateStr() + ")";
                    break;
                case 1:
                    String[] strArr2 = this.topTabs;
                    strArr2[1] = "星期二(" + list.get(i).getDateStr() + ")";
                    break;
                case 2:
                    String[] strArr3 = this.topTabs;
                    strArr3[2] = "星期三(" + list.get(i).getDateStr() + ")";
                    break;
                case 3:
                    String[] strArr4 = this.topTabs;
                    strArr4[3] = "星期四(" + list.get(i).getDateStr() + ")";
                    break;
                case 4:
                    String[] strArr5 = this.topTabs;
                    strArr5[4] = "星期五(" + list.get(i).getDateStr() + ")";
                    break;
                case 5:
                    String[] strArr6 = this.topTabs;
                    strArr6[5] = "星期六(" + list.get(i).getDateStr() + ")";
                    break;
                case 6:
                    String[] strArr7 = this.topTabs;
                    strArr7[6] = "星期日(" + list.get(i).getDateStr() + ")";
                    break;
            }
        }
        this.topTabAdpater.setDatas(this.topTabs);
    }

    private void resetClassTime() {
        this.topTabs = new String[7];
        for (int i = 0; i < 7; i++) {
            this.topTabs[i] = "";
        }
        this.topTabAdpater.setDatas(this.topTabs);
    }

    @Override // com.example.is.adapter.ContentAdapter.OnContentScrollListener
    public void onScroll(MotionEvent motionEvent) {
        CustomHorizontalScrollView customHorizontalScrollView = this.horScrollview;
        if (customHorizontalScrollView != null) {
            customHorizontalScrollView.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: createPersenter */
    public ClassSchedulePresenter m167createPersenter() {
        return new ClassSchedulePresenter();
    }

    public static void startClassScheduleActivity(Context context) {
        context.startActivity(new Intent(context, ClassScheduleActivity.class));
    }
}