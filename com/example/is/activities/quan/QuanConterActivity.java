package com.example.is.activities.quan;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.quan.QuanUserConterAdapter;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.QuanUser;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.presenter.QuanConterPresenter;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.example.is.view.IQuanConterView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;

public class QuanConterActivity extends BaseMVPActivity<IQuanConterView, QuanConterPresenter> implements PullToRefreshBase.OnRefreshListener<ListView>, IQuanConterView {
    private static final String INTENT_KEY_USER = "user";
    private QuanUserConterAdapter adapter;
    private TextView commentContent;
    private QuanUser conterUser;
    private String getContentInfoUrl;
    private boolean isRefreshing;
    private RelativeLayout layout;
    private PullToRefreshListView mListView;
    private TextView quanContent;
    private String schoolIP;
    private TextView title;
    private ISAvatarImageView userHead;
    private TextView userNameText;
    private ArrayList<QuanItem> items = new ArrayList<>();
    private int pageNo = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.quan_user_conter);
        if (bundle != null) {
            this.conterUser = (QuanUser) bundle.getSerializable(INTENT_KEY_USER);
        } else if (getIntent() != null) {
            this.conterUser = (QuanUser) getIntent().getSerializableExtra(INTENT_KEY_USER);
        } else {
            showToastMsg(R.string.toast_no_data);
            finish();
        }
        if (this.conterUser == null) {
            ToastUtil.showToast(this, (int) R.string.have_not_user_info);
            finish();
            return;
        }
        findViews();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        QuanUserConterAdapter quanUserConterAdapter = new QuanUserConterAdapter(this.items, this);
        this.adapter = quanUserConterAdapter;
        this.mListView.setAdapter(quanUserConterAdapter);
        showLoading(2131821266, true);
        this.getContentInfoUrl = this.schoolIP + getString(R.string.method_find_quanzi_byuser);
        ((QuanConterPresenter) this.p).getConterInfo(this.getContentInfoUrl, this.pageNo, this.conterUser.getUserId());
    }

    private void findViews() {
        this.title = (TextView) findViewById(2131362902);
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.userHead = (ISAvatarImageView) findViewById(R.id.user_head);
        this.userNameText = (TextView) findViewById(R.id.user_name);
        this.quanContent = (TextView) findViewById(R.id.quan_content);
        this.commentContent = (TextView) findViewById(R.id.comment_content);
        PullToRefreshListView findViewById = findViewById(R.id.user_quan_list);
        this.mListView = findViewById;
        findViewById.setMode(PullToRefreshBase.Mode.BOTH);
        this.mListView.getLoadingLayoutProxy(false, true).setPullLabel(getString(R.string.pull_to_load));
        this.mListView.getLoadingLayoutProxy(false, true).setRefreshingLabel(getString(2131821266));
        this.mListView.getLoadingLayoutProxy(false, true).setReleaseLabel(getString(R.string.release_to_load));
        this.mListView.setOnRefreshListener(this);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanConterActivity.1
            /* JADX WARN: Type inference failed for: r1v1, types: [com.example.is.activities.quan.QuanConterActivity, android.app.Activity] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                ?? r1 = QuanConterActivity.this;
                QuanItemDeatilsActivity.startActivity(r1, ((QuanItem) ((QuanConterActivity) r1).items.get(i - 1)).getId());
            }
        });
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanConterActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanConterActivity.this.finish();
            }
        });
    }

    protected void onSaveInstanceState(Bundle bundle) {
        QuanUser quanUser = this.conterUser;
        if (quanUser != null) {
            bundle.putSerializable(INTENT_KEY_USER, quanUser);
        }
        super.onSaveInstanceState(bundle);
    }

    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        if (this.mListView.isHeaderShown()) {
            this.pageNo = 0;
            ((QuanConterPresenter) this.p).getConterInfo(this.getContentInfoUrl, this.pageNo, this.conterUser.getUserId());
        } else if (this.mListView.isFooterShown()) {
            this.pageNo++;
            ((QuanConterPresenter) this.p).getConterInfo(this.getContentInfoUrl, this.pageNo, this.conterUser.getUserId());
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 1040) {
            this.pageNo = 0;
            ((QuanConterPresenter) this.p).getConterInfo(this.getContentInfoUrl, this.pageNo, this.conterUser.getUserId());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanConterView
    public void refreshList(ArrayList<QuanItem> arrayList) {
        if (this.pageNo == 0) {
            this.items.clear();
        }
        if (arrayList == null || arrayList.size() <= 0) {
            this.pageNo--;
            ToastUtil.showToast(this, (int) R.string.no_more_data);
            if (this.pageNo <= 0) {
                this.mListView.setFocusableInTouchMode(true);
                this.adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        this.items.addAll(arrayList);
        this.mListView.setFocusableInTouchMode(true);
        this.adapter.notifyDataSetChanged();
        if (this.pageNo <= 0) {
            ((ListView) this.mListView.getRefreshableView()).setSelection(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanConterView
    public void setHeadView(HashMap<String, Object> hashMap) {
        int intValue = ((Integer) hashMap.get("quanziCount")).intValue();
        int intValue2 = ((Integer) hashMap.get("zanCount")).intValue();
        this.quanContent.setText(String.valueOf(intValue));
        this.commentContent.setText(String.valueOf(intValue2));
        this.conterUser.setUserName((String) hashMap.get("UserName"));
        this.conterUser.setHeadPath((String) hashMap.get("UserPath"));
        if (this.conterUser.getUserName() != null && !this.conterUser.getUserName().equals("")) {
            this.title.setText(getString(R.string.someone_quan, new Object[]{this.conterUser.getUserName()}));
            this.userNameText.setText(this.conterUser.getUserName());
        }
        String userType = IsStringUtil.getUserType(this.conterUser.getUserId());
        ImageViewSetUtil.setISUserAvater(this, this.userHead, new UserHeadBean(this.conterUser.getUserId(), this.conterUser.getUserName(), this.conterUser.getHeadPath(), userType, IsStringUtil.getBadgeColorByUserType(this, userType)));
    }

    @Override // com.example.is.view.IQuanConterView
    public void RefreshComplete() {
        if (this.isRefreshing) {
            this.isRefreshing = false;
            this.mListView.onRefreshComplete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public QuanConterPresenter m153createPersenter() {
        return new QuanConterPresenter(this);
    }

    public static void startActivity(Context context, QuanUser quanUser) {
        Intent intent = new Intent(context, QuanConterActivity.class);
        intent.putExtra(INTENT_KEY_USER, quanUser);
        context.startActivity(intent);
    }
}