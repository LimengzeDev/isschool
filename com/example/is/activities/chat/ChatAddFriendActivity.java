package com.example.is.activities.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ChatAddUserAdapter;
import com.example.is.bean.chat.ChatAddFriend;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ChatAddUsersPresenter;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.view.IChatAddUserView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class ChatAddFriendActivity extends BaseMVPActivity<IChatAddUserView, ChatAddUsersPresenter> implements IChatAddUserView {
    private ChatAddUserAdapter adapter;
    private ImageButton backImg;
    private LinearLayout layout;
    private ListView mListView;
    private TextView mSearchBtn;
    private EdittextWithClearBtn mSearchEditText;
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private TextView titleView;
    private String userID;
    private ArrayList<ChatAddFriend> userList = new ArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_chat_at_user);
        findViews();
        StatusBarUtil.initSystemBar(this, this.layout);
        initData(bundle);
        inintViews();
    }

    private void findViews() {
        this.layout = (LinearLayout) findViewById(2131362912);
        this.titleView = (TextView) findViewById(2131362902);
        this.backImg = (ImageButton) findViewById(2131362903);
        this.mSearchEditText = findViewById(R.id.input_filter_edit);
        this.mSearchBtn = (TextView) findViewById(2131361914);
        this.mListView = (ListView) findViewById(R.id.listview_user_list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        this.titleView.setText(R.string.chat_add_friend);
        this.backImg.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatAddFriendActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatAddFriendActivity.this.m35lambda$inintViews$0$comexampleisactivitieschatChatAddFriendActivity(view);
            }
        });
        ChatAddUserAdapter chatAddUserAdapter = new ChatAddUserAdapter(this, this.userList, this.schoolIP);
        this.adapter = chatAddUserAdapter;
        this.mListView.setAdapter((ListAdapter) chatAddUserAdapter);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.chat.ChatAddFriendActivity$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ChatAddFriendActivity.this.m36lambda$inintViews$1$comexampleisactivitieschatChatAddFriendActivity(adapterView, view, i, j);
            }
        });
        this.mSearchBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatAddFriendActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatAddFriendActivity.this.m37lambda$inintViews$2$comexampleisactivitieschatChatAddFriendActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$0$com-example-is-activities-chat-ChatAddFriendActivity  reason: not valid java name */
    public /* synthetic */ void m35lambda$inintViews$0$comexampleisactivitieschatChatAddFriendActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$inintViews$1$com-example-is-activities-chat-ChatAddFriendActivity  reason: not valid java name */
    public /* synthetic */ void m36lambda$inintViews$1$comexampleisactivitieschatChatAddFriendActivity(AdapterView adapterView, View view, int i, long j) {
        ChatAddFriend chatAddFriend = this.userList.get(i);
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", chatAddFriend.getSchoolId() + "_" + chatAddFriend.getUserid());
        hashMap.put("huanxinNick", chatAddFriend.getUserName());
        hashMap.put("huanxinImg", chatAddFriend.getUserImg());
        ChatOperationUtil.gotoUserInfo(this.schoolIP, hashMap, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$2$com-example-is-activities-chat-ChatAddFriendActivity  reason: not valid java name */
    public /* synthetic */ void m37lambda$inintViews$2$comexampleisactivitieschatChatAddFriendActivity(View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userID", this.userID);
        hashMap.put("userInfoStr", String.valueOf(this.mSearchEditText.getText()));
        ((ChatAddUsersPresenter) this.p).getAddFriendList(this.schoolIP + getString(R.string.method_add_users), hashMap);
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.userID = loginInfo.getUserID();
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
    }

    private void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        ArrayList<ChatAddFriend> arrayList = this.userList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList<ChatAddFriend> arrayList2 = new ArrayList<>();
        if (IsStringUtil.isEmpty(str)) {
            arrayList2 = this.userList;
        } else {
            arrayList2.clear();
            Iterator<ChatAddFriend> it = this.userList.iterator();
            while (it.hasNext()) {
                ChatAddFriend next = it.next();
                String userName = next.getUserName();
                if (userName.contains(str) || PinYinKit.getPingYin(userName).startsWith(str) || PinYinKit.getPingYin(userName).startsWith(str.toUpperCase()) || PinYinKit.getFirstPingYin(userName).startsWith(str) || PinYinKit.getFirstPingYin(userName).startsWith(str.toUpperCase())) {
                    arrayList2.add(next);
                }
            }
        }
        this.userList.clear();
        this.userList.addAll(arrayList2);
        this.adapter.notifyDataSetChanged();
    }

    /* renamed from: createPersenter */
    public ChatAddUsersPresenter m38createPersenter() {
        return new ChatAddUsersPresenter();
    }

    @Override // com.example.is.view.IChatAddUserView
    public void getUserListSuccess(ArrayList<ChatAddFriend> arrayList) {
        this.userList.clear();
        this.userList.addAll(arrayList);
        this.adapter.notifyDataSetChanged();
    }
}