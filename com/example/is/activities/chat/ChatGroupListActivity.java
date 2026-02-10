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
import com.example.is.R;
import com.example.is.fragments.ChatGroupListFragment;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.base.BaseActivitySimple;

public class ChatGroupListActivity extends BaseActivitySimple {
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
        ((TextView) findViewById(2131362902)).setText(R.string.chat_all_group);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatGroupListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatGroupListActivity.this.finish();
            }
        });
    }

    private void initData() {
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.frame_chat_friend, (Fragment) new ChatGroupListFragment());
        beginTransaction.commit();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
    }

    public static void startChatGroupListActivity(Context context) {
        context.startActivity(new Intent(context, ChatGroupListActivity.class));
    }
}