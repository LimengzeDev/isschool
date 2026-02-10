package com.example.is.activities.myis;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.fragments.MySwitchFragment;
import com.example.is.fragments.StudentFragment;
import com.example.is.fragments.TeacherFragments;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseFragmentSimple;

public class SwitchActivity extends FragmentActivity {
    public static final int MY_TYPE = 3;
    public static final int STUDENT_TYPE = 2;
    public static final int TEACHER_TYPE = 1;
    public static TextView btn_myswitch;
    public static TextView btn_student;
    public static TextView btn_teacher;
    private MySwitchFragment mySwitchFragment;
    private RelativeLayout relativeLayout;
    private StudentFragment studentFragment;
    private TeacherFragments teacherFragment;
    public int currentFragmentType = -1;
    private View.OnClickListener onClicker = new View.OnClickListener() { // from class: com.example.is.activities.myis.SwitchActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btn_myswitch /* 2131361922 */:
                    SwitchActivity.btn_myswitch.setTextColor(Color.parseColor("#1077C4"));
                    SwitchActivity.btn_student.setTextColor(-1);
                    SwitchActivity.btn_teacher.setTextColor(-1);
                    SwitchActivity.btn_myswitch.setBackgroundResource(R.drawable.my_pink_switch);
                    SwitchActivity.btn_student.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.btn_teacher.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.this.switchFragment(3);
                    return;
                case R.id.btn_student /* 2131361943 */:
                    SwitchActivity.btn_student.setTextColor(Color.parseColor("#1077C4"));
                    SwitchActivity.btn_teacher.setTextColor(-1);
                    SwitchActivity.btn_myswitch.setTextColor(-1);
                    SwitchActivity.btn_student.setBackgroundResource(R.drawable.my_pink_switch);
                    SwitchActivity.btn_teacher.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.btn_myswitch.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.this.switchFragment(2);
                    return;
                case R.id.btn_teacher /* 2131361946 */:
                    SwitchActivity.btn_teacher.setTextColor(Color.parseColor("#1077C4"));
                    SwitchActivity.btn_student.setTextColor(-1);
                    SwitchActivity.btn_myswitch.setTextColor(-1);
                    SwitchActivity.btn_teacher.setBackgroundResource(R.drawable.my_pink_switch);
                    SwitchActivity.btn_student.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.btn_myswitch.setBackgroundResource(R.drawable.my_trans_switch);
                    SwitchActivity.this.switchFragment(1);
                    return;
                case 2131362903:
                    SwitchActivity.this.finish();
                    return;
                default:
                    return;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_switch);
        initdata();
        String navicolor = ((ISApplication) getApplication()).getLoginInfo().getNavicolor();
        StatusBarUtil.initSystemBar(this, this.relativeLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.relativeLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (bundle != null) {
            int i = bundle.getInt("currentFragmentType");
            this.teacherFragment = (TeacherFragments) supportFragmentManager.findFragmentByTag("teacher");
            this.studentFragment = (StudentFragment) supportFragmentManager.findFragmentByTag("student");
            this.mySwitchFragment = (MySwitchFragment) supportFragmentManager.findFragmentByTag("mydata");
            if (i > 0) {
                loadFragment(i);
                return;
            }
            return;
        }
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("mydata");
        if (findFragmentByTag != null) {
            beginTransaction.replace(R.id.fl_content, findFragmentByTag);
            beginTransaction.commit();
            return;
        }
        loadFragment(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("lastFragmentTag", this.currentFragmentType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchFragment(int i) {
        if (i == 1) {
            loadFragment(1);
        } else if (i == 2) {
            loadFragment(2);
        } else if (i != 3) {
        } else {
            loadFragment(3);
        }
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [com.example.is.fragments.StudentFragment, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.fragment.app.Fragment, com.example.is.fragments.MySwitchFragment] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.example.is.fragments.TeacherFragments, androidx.fragment.app.Fragment] */
    private void loadFragment(int i) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (i == 2) {
            BaseFragmentSimple baseFragmentSimple = this.studentFragment;
            if (baseFragmentSimple == null) {
                ?? studentFragment = new StudentFragment();
                this.studentFragment = studentFragment;
                beginTransaction.add(R.id.fl_content, studentFragment, "zhishi");
            } else {
                beginTransaction.show(baseFragmentSimple);
            }
            BaseFragmentSimple baseFragmentSimple2 = this.teacherFragment;
            if (baseFragmentSimple2 != null) {
                beginTransaction.hide(baseFragmentSimple2);
            }
            BaseFragmentSimple baseFragmentSimple3 = this.mySwitchFragment;
            if (baseFragmentSimple3 != null) {
                beginTransaction.hide(baseFragmentSimple3);
            }
            this.currentFragmentType = 1;
        } else if (i == 1) {
            BaseFragmentSimple baseFragmentSimple4 = this.teacherFragment;
            if (baseFragmentSimple4 == null) {
                ?? teacherFragments = new TeacherFragments();
                this.teacherFragment = teacherFragments;
                beginTransaction.add(R.id.fl_content, teacherFragments, "wenda");
            } else {
                beginTransaction.show(baseFragmentSimple4);
            }
            BaseFragmentSimple baseFragmentSimple5 = this.studentFragment;
            if (baseFragmentSimple5 != null) {
                beginTransaction.hide(baseFragmentSimple5);
            }
            BaseFragmentSimple baseFragmentSimple6 = this.mySwitchFragment;
            if (baseFragmentSimple6 != null) {
                beginTransaction.hide(baseFragmentSimple6);
            }
            this.currentFragmentType = 2;
        } else {
            BaseFragmentSimple baseFragmentSimple7 = this.mySwitchFragment;
            if (baseFragmentSimple7 == null) {
                ?? mySwitchFragment = new MySwitchFragment();
                this.mySwitchFragment = mySwitchFragment;
                beginTransaction.add(R.id.fl_content, mySwitchFragment, "mydatas");
            } else {
                beginTransaction.show(baseFragmentSimple7);
            }
            BaseFragmentSimple baseFragmentSimple8 = this.studentFragment;
            if (baseFragmentSimple8 != null) {
                beginTransaction.hide(baseFragmentSimple8);
            }
            BaseFragmentSimple baseFragmentSimple9 = this.teacherFragment;
            if (baseFragmentSimple9 != null) {
                beginTransaction.hide(baseFragmentSimple9);
            }
            this.currentFragmentType = 3;
        }
        beginTransaction.commitAllowingStateLoss();
    }

    private void initdata() {
        btn_teacher = (TextView) findViewById(R.id.btn_teacher);
        btn_student = (TextView) findViewById(R.id.btn_student);
        btn_myswitch = (TextView) findViewById(R.id.btn_myswitch);
        this.relativeLayout = (RelativeLayout) findViewById(R.id.rl_header);
        btn_teacher.setOnClickListener(this.onClicker);
        btn_student.setOnClickListener(this.onClicker);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(this.onClicker);
        btn_myswitch.setOnClickListener(this.onClicker);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SwitchActivity.class));
    }
}