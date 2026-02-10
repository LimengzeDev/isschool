package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISNormalWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;

public class ContactusActivity extends BaseActivitySimple {
    private LinearLayout linearLayout;
    private TextView title;
    private ImageButton titleback;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.contact_esq);
        init();
        final LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        String navicolor = loginInfo.getNavicolor();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.title.setText(R.string.setting_contact);
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ContactusActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContactusActivity.this.finish();
            }
        });
        ((TableRow) findViewById(R.id.setting_esq)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ContactusActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContactusPhoneListActivity.startActivity(ContactusActivity.this);
            }
        });
        ((TableRow) findViewById(R.id.setting_feedback)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.setting.ContactusActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent((Context) ContactusActivity.this, (Class<?>) ISNormalWebviewActivity.class);
                intent.putExtra("url", WebUrlParamUtil.generateUrlWithViewname(ContactusActivity.this, loginInfo.getSchoolIp(), "feedback.view"));
                ContactusActivity.this.startActivity(intent);
            }
        });
    }

    private void init() {
        this.linearLayout = (LinearLayout) findViewById(2131362912);
        this.title = (TextView) findViewById(2131362902);
        this.titleback = (ImageButton) findViewById(2131362903);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ContactusActivity.class));
    }
}