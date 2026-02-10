package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.DebugUrlAdapter;
import com.example.is.bean.utils.DebugUrlBean;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.tool.DataHolder;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;
import java.util.List;

public class DebugUrlActivity extends BaseActivitySimple {
    private DebugUrlAdapter adapter;
    private ImageButton backBtn;
    private LinearLayout layout;
    private ListView listView;
    private String navicolor;
    private TextView title;
    private List<DebugUrlBean> urlList;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_debug_url);
        findViews();
        initData();
        inintViews();
        DebugUrlAdapter debugUrlAdapter = new DebugUrlAdapter(this.urlList, this);
        this.adapter = debugUrlAdapter;
        this.listView.setAdapter((ListAdapter) debugUrlAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        this.urlList = DataHolder.getInstance().getDebugUrlList();
        DebugUrlAdapter debugUrlAdapter = new DebugUrlAdapter(this.urlList, this);
        this.adapter = debugUrlAdapter;
        this.listView.setAdapter((ListAdapter) debugUrlAdapter);
        super.onNewIntent(intent);
    }

    private void findViews() {
        this.layout = (LinearLayout) findViewById(2131362912);
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.listView = (ListView) findViewById(R.id.list_debug);
        this.title = (TextView) findViewById(2131362902);
    }

    private void initData() {
        this.navicolor = ((ISApplication) getApplication()).getLoginInfo().getNavicolor();
        this.urlList = DataHolder.getInstance().getDebugUrlList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        this.title.setText("调试url");
        StatusBarUtil.initSystemBar(this, this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.DebugUrlActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DebugUrlActivity.this.finish();
            }
        });
    }

    protected void onDestroy() {
        ChatShareUtil.NEED_SEND_TO_CHAT = false;
        ChatShareUtil.MSG_TYPE_NEED_SEND = "";
        ChatShareUtil.MSG_DATA_NEED_SEND = "";
        super.onDestroy();
    }

    public static void startDebugActivity(Context context) {
        if (context != null) {
            Intent intent = new Intent(context, DebugUrlActivity.class);
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }
}