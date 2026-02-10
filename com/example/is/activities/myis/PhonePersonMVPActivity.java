package com.example.is.activities.myis;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.fragments.PhoneContactFragment;
import com.xckj.base.base.BaseActivitySimple;

public class PhonePersonMVPActivity extends BaseActivitySimple {
    private RelativeLayout layout;
    private PhoneContactFragment mFragment;
    private String schoolId;
    private String schoolIp;
    private String selectSchoolId;
    private String userId;
    private String userNmae;
    private String userType;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_title_and_frame);
        findViews();
        initData(bundle);
        inintViews();
    }

    private void findViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
    }

    private void inintViews() {
        this.mFragment = new PhoneContactFragment();
        this.layout.setVisibility(8);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.frame_chat_friend, (Fragment) this.mFragment);
        beginTransaction.commit();
        Bundle bundle = new Bundle();
        bundle.putBoolean("needTitle", true);
        bundle.putBoolean("needBack", true);
        bundle.putString("selectSchoolId", this.selectSchoolId);
        this.mFragment.setArguments(bundle);
    }

    private void initData(Bundle bundle) {
        if (bundle != null) {
            this.schoolIp = String.valueOf(bundle.get("schoolIP"));
            this.schoolId = String.valueOf(bundle.get("schoolID"));
            this.userId = String.valueOf(bundle.get("userID"));
            this.userNmae = String.valueOf(bundle.get("userName"));
            this.userType = String.valueOf(bundle.get("userType"));
            this.selectSchoolId = String.valueOf(bundle.get("selectSchoolId"));
            return;
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        if (loginInfo != null) {
            this.schoolIp = loginInfo.getSchoolIp();
            this.schoolId = loginInfo.getSchoolID();
            this.userId = loginInfo.getUserID();
            this.userNmae = loginInfo.getUserName();
            this.userType = loginInfo.getUserType();
        }
        if (getIntent() != null) {
            this.selectSchoolId = getIntent().getStringExtra("selectSchoolId");
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("schoolIP", this.schoolIp);
        bundle.putString("schoolID", this.schoolId);
        bundle.putString("userID", this.userId);
        bundle.putString("userName", this.userNmae);
        bundle.putString("userType", this.userType);
        bundle.putString("selectSchoolId", this.selectSchoolId);
        super.onSaveInstanceState(bundle);
    }

    public static void StartPhonePersonActivity(Context context) {
        context.startActivity(new Intent(context, PhonePersonMVPActivity.class));
    }

    public static void StartPhonePersonActivity(Context context, String str) {
        Intent intent = new Intent(context, PhonePersonMVPActivity.class);
        intent.putExtra("selectSchoolId", str);
        context.startActivity(intent);
    }
}