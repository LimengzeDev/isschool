package com.example.is.activities.chat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.fragments.ChatFragment;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;

public class ChatActivity extends BaseActivitySimple {
    private RelativeLayout layout;
    private String navicolor;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_title_and_frame);
        initActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initActivity() {
        inintViews();
        initData();
        StatusBarUtil.initSystemBar(this, this.layout);
    }

    private void inintViews() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.layout = relativeLayout;
        relativeLayout.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        if (loginInfo != null) {
            this.navicolor = loginInfo.getNavicolor();
        }
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.frame_chat_friend, (Fragment) new ChatFragment());
        beginTransaction.commit();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public static void startChatActivity(Context context) {
        if (context != null) {
            context.startActivity(new Intent(context, ChatActivity.class));
        }
    }
}