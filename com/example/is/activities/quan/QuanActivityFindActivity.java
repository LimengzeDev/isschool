package com.example.is.activities.quan;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.view.IQuanActivityView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.EdittextWithFindBtn;
import com.xckj.base.base.BaseActivitySimple;

public class QuanActivityFindActivity extends BaseActivitySimple implements IQuanActivityView {
    private RelativeLayout allActivityLayout;
    private ImageButton backView;
    private EdittextWithFindBtn findEditText;
    private String navicolor;
    private RelativeLayout schoolActivityLayout;
    private LinearLayout titleLayout;
    private TextView titleView;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.layout_quan_activity);
        findViews();
        initData();
        initView();
    }

    private void findViews() {
        this.backView = (ImageButton) findViewById(2131362903);
        this.titleView = (TextView) findViewById(2131362902);
        this.titleLayout = (LinearLayout) findViewById(2131362912);
        this.findEditText = findViewById(R.id.input_filter_edit);
        this.schoolActivityLayout = (RelativeLayout) findViewById(R.id.layout_school_activity);
        this.allActivityLayout = (RelativeLayout) findViewById(R.id.layout_all_activity);
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        loginInfo.getSchoolID();
        loginInfo.getUserName();
        this.navicolor = loginInfo.getNavicolor();
        loginInfo.getUserType();
        loginInfo.getUserImage();
        loginInfo.getSchoolIp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initView() {
        this.titleView.setText(R.string.bt_find);
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.backView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivityFindActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivityFindActivity.this.finish();
            }
        });
        this.findEditText.setClickListener(new EdittextWithFindBtn.IClickListener() { // from class: com.example.is.activities.quan.QuanActivityFindActivity.2
            /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.example.is.activities.quan.QuanActivityFindActivity] */
            public void findBean() {
                if (IsStringUtil.isEmpty(QuanActivityFindActivity.this.findEditText.getText().toString())) {
                    QuanActivityFindActivity.this.showToastMsg(R.string.enter_keywords_to_find);
                    return;
                }
                ?? r0 = QuanActivityFindActivity.this;
                QuanActivitiesListActivity.startActivity(r0, ((QuanActivityFindActivity) r0).findEditText.getText().toString(), "1");
            }
        });
        this.schoolActivityLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivityFindActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivitiesListActivity.startActivity(QuanActivityFindActivity.this, "", "0");
            }
        });
        this.allActivityLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivityFindActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivitiesListActivity.startActivity(QuanActivityFindActivity.this, "", "1");
            }
        });
    }

    protected void onPause() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (getCurrentFocus() != null) {
                inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onPause();
    }

    public static void startFindActivity(Context context) {
        context.startActivity(new Intent(context, QuanActivityFindActivity.class));
    }
}