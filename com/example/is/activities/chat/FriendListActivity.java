package com.example.is.activities.chat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.fragments.FriendListFragment;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;

public class FriendListActivity extends BaseActivitySimple {
    private RelativeLayout layout;
    private String navicolor;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_title_and_frame);
        inintViews();
        StatusBarUtil.initSystemBar(this, this.layout);
        initData();
    }

    private void inintViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        ((TextView) findViewById(2131362902)).setText(R.string.chat_my_friends);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.FriendListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FriendListActivity.this.finish();
            }
        });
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
        beginTransaction.add(R.id.frame_chat_friend, (Fragment) new FriendListFragment());
        beginTransaction.commit();
    }

    public static void startFriendListActivity(Context context) {
        context.startActivity(new Intent(context, FriendListActivity.class));
    }
}