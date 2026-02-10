package com.example.is.activities.tool.fence;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;
import java.util.ArrayList;
import java.util.List;

public class InputTipsActivity extends BaseActivitySimple implements SearchView.OnQueryTextListener, Inputtips.InputtipsListener, AdapterView.OnItemClickListener {
    public static String DEFAULT_CITY = "南昌";
    public static final int REQUEST_SUC = 1000;
    public static final int RESULT_CODE_INPUTTIPS = 101;
    private ISApplication app;
    private ImageButton cleanView;
    private RelativeLayout layout;
    private ListView mInputListView;
    private InputTipsAdapter mIntipAdapter;
    private String schoolID;
    private SearchView searchView;
    private ImageButton titleBack;
    private String userID;
    private List<Tip> mCurrentTipList = new ArrayList();
    private String cityInfo = DEFAULT_CITY;

    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextSubmit(String str) {
        return false;
    }

    protected void onCreate(Bundle bundle) {
        setContentView(R.layout.activity_input_tips);
        super.onCreate(bundle);
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.layout = (RelativeLayout) findViewById(2131362912);
        this.mInputListView = (ListView) findViewById(R.id.inputtip_list);
        this.cleanView = (ImageButton) findViewById(R.id.cleanBtn);
        this.searchView = (SearchView) findViewById(R.id.keyWord);
        initData(bundle);
        initSearchView();
        initViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        ISApplication iSApplication = (ISApplication) getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        if (bundle != null) {
            this.cityInfo = bundle.getString("defaultCity");
        } else if (getIntent() == null) {
            showToastMsg(R.string.toast_no_data);
            finish();
        } else {
            this.cityInfo = getIntent().getStringExtra("defaultCity");
        }
    }

    private void initSearchView() {
        View findViewById = findViewById(2131362708);
        View findViewById2 = findViewById(2131362782);
        findViewById.setBackground(null);
        findViewById2.setBackground(null);
        this.searchView.setOnQueryTextListener(this);
        this.searchView.setIconified(false);
        this.searchView.onActionViewExpanded();
        this.searchView.setIconifiedByDefault(true);
        this.searchView.setSubmitButtonEnabled(false);
    }

    private void initViews() {
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.InputTipsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputTipsActivity.this.m203lambda$initViews$0$comexampleisactivitiestoolfenceInputTipsActivity(view);
            }
        });
        this.mInputListView.setOnItemClickListener(this);
        this.cleanView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.InputTipsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputTipsActivity.this.m204lambda$initViews$1$comexampleisactivitiestoolfenceInputTipsActivity(view);
            }
        });
        InputTipsAdapter inputTipsAdapter = new InputTipsAdapter(getApplicationContext(), this.mCurrentTipList);
        this.mIntipAdapter = inputTipsAdapter;
        this.mInputListView.setAdapter((ListAdapter) inputTipsAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-fence-InputTipsActivity  reason: not valid java name */
    public /* synthetic */ void m203lambda$initViews$0$comexampleisactivitiestoolfenceInputTipsActivity(View view) {
        SoftInputUtil.hideSoftInput(this, this.searchView);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-activities-tool-fence-InputTipsActivity  reason: not valid java name */
    public /* synthetic */ void m204lambda$initViews$1$comexampleisactivitiestoolfenceInputTipsActivity(View view) {
        this.searchView.setQuery("", false);
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("defaultCity", this.cityInfo);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.services.help.Inputtips.InputtipsListener
    public void onGetInputtips(List<Tip> list, int i) {
        if (i == 1000) {
            this.mCurrentTipList.clear();
            for (Tip tip : list) {
                if (!IsStringUtil.isEmpty(tip.getName()) && !IsStringUtil.isEmpty(tip.getAddress())) {
                    this.mCurrentTipList.add(tip);
                }
            }
            this.mIntipAdapter.notifyDataSetChanged();
            return;
        }
        Toast.makeText((Context) this, (CharSequence) ("错误码 :" + i), 0).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.mCurrentTipList != null) {
            Intent intent = new Intent();
            intent.putExtra("tip", (Tip) adapterView.getItemAtPosition(i));
            setResult(-1, intent);
            SoftInputUtil.hideSoftInput(this, this.searchView);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
    public boolean onQueryTextChange(String str) {
        List<Tip> list;
        if (!IsStringUtil.isEmpty(str)) {
            Inputtips inputtips = new Inputtips((Context) this, new InputtipsQuery(str, this.cityInfo));
            inputtips.setInputtipsListener(this);
            inputtips.requestInputtipsAsyn();
            return true;
        } else if (this.mIntipAdapter == null || (list = this.mCurrentTipList) == null) {
            return true;
        } else {
            list.clear();
            this.mIntipAdapter.notifyDataSetChanged();
            return true;
        }
    }

    public static void startMyActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, InputTipsActivity.class);
        intent.putExtra("defaultCity", str);
        activity.startActivityForResult(intent, 32860);
    }
}