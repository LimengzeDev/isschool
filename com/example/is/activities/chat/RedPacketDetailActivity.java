package com.example.is.activities.chat;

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
import com.example.is.adapter.GrabRPDetailsAdapter;
import com.example.is.bean.jsonbean.RedPacketDetailJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.presenter.RedPacketDetailPresenter;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.example.is.view.IRedPacketDetailView;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;

public class RedPacketDetailActivity extends BaseMVPActivity<IRedPacketDetailView, RedPacketDetailPresenter> implements IRedPacketDetailView {
    private static final String INTENT_RP_ID = "rp_id";
    ListView grabListView;
    TextView grabNumText;
    TextView hbCountMoneyText;
    LinearLayout layout;
    TextView saveMoneyText;
    TextView textviewYuan;
    TextView title;
    ImageButton titleBack;
    ISAvatarImageView userHeadImage;
    private String userID;
    TextView userNameText;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_chat_hongbao_details);
        NaviBarUtil.initSystemBarWithColor(this, (int) R.color.hongbao_bg_red, true);
        findViews();
        initViews();
        String stringExtra = getIntent().getStringExtra(INTENT_RP_ID);
        if (IsStringUtil.isEmpty(stringExtra)) {
            return;
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        String schoolIp = loginInfo.getSchoolIp();
        String schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String str = schoolIp + getString(R.string.method_hongbao_details);
        HashMap hashMap = new HashMap();
        hashMap.put(INTENT_RP_ID, stringExtra);
        hashMap.put("sl_id", schoolID);
        hashMap.put("userid", this.userID);
        ((RedPacketDetailPresenter) this.p).getDetails(str, hashMap);
    }

    private void findViews() {
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.title = (TextView) findViewById(2131362902);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.userHeadImage = (ISAvatarImageView) findViewById(R.id.user_head_image);
        this.userNameText = (TextView) findViewById(R.id.user_name_text);
        this.grabNumText = (TextView) findViewById(R.id.grab_num_text);
        this.textviewYuan = (TextView) findViewById(R.id.textview_yuan);
        this.hbCountMoneyText = (TextView) findViewById(R.id.hb_count_money_text);
        this.grabListView = (ListView) findViewById(R.id.grab_list_view);
        this.saveMoneyText = (TextView) findViewById(R.id.save_money_text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        TextView textView = this.title;
        textView.setText("ischool" + getString(R.string.attach_red_packet));
        this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.hongbao_bg_red));
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.RedPacketDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RedPacketDetailActivity.this.finish();
            }
        });
    }

    /* renamed from: createPersenter */
    public RedPacketDetailPresenter m65createPersenter() {
        return new RedPacketDetailPresenter();
    }

    public static void startRedPacketDetailActivity(Context context, String str) {
        Intent intent = new Intent(context, RedPacketDetailActivity.class);
        intent.putExtra(INTENT_RP_ID, str);
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IRedPacketDetailView
    public void setRpDetails(RedPacketDetailJsonBean.AllRedpacketBean allRedpacketBean, ArrayList<RedPacketDetailJsonBean.GrabRedpacketBean> arrayList, RedPacketDetailJsonBean.RedPacketDetail redPacketDetail) {
        String userType = IsStringUtil.getUserType(this.userID);
        ImageViewSetUtil.setISUserAvaterWithoutLogo(this, this.userHeadImage, new UserHeadBean(allRedpacketBean.getUserid(), allRedpacketBean.getUsername(), allRedpacketBean.getUserphoto(), userType, IsStringUtil.getBadgeColorByUserType(this, userType)));
        this.userNameText.setText(allRedpacketBean.getUsername());
        if (redPacketDetail != null && BaseStringUtil.strIsPositiveFloat(redPacketDetail.getRpd_money())) {
            double parseDouble = Double.parseDouble(redPacketDetail.getRpd_money());
            this.textviewYuan.setVisibility(0);
            this.grabNumText.setVisibility(0);
            this.grabNumText.setText(new DecimalFormat("0.00").format(parseDouble));
            this.saveMoneyText.setText(R.string.chat_redpacket_is_got);
        } else {
            this.textviewYuan.setVisibility(4);
            this.grabNumText.setVisibility(4);
            this.saveMoneyText.setText(R.string.chat_redpacket_isnot_got);
        }
        TextView textView = this.hbCountMoneyText;
        textView.setText(arrayList.size() + getString(R.string.chat_redpacket_received_people) + allRedpacketBean.getRp_money() + getString(R.string.chat_redpacket_received_money));
        this.grabListView.setAdapter((ListAdapter) new GrabRPDetailsAdapter(this, arrayList));
    }
}