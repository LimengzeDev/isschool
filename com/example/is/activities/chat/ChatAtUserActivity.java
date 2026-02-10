package com.example.is.activities.chat;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ChatAtUserAdapter;
import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ChatAtUserPresenter;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.view.IChatAtUserView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class ChatAtUserActivity extends BaseMVPActivity<IChatAtUserView, ChatAtUserPresenter> implements IChatAtUserView {
    private ChatAtUserAdapter adapter;
    private ImageButton backImg;
    private String chatID;
    private String groupId;
    private LinearLayout layout;
    private ListView mListView;
    private EdittextWithClearBtn mSearchEditText;
    private int msgAtPosition;
    private String navicolor;
    private String schoolID;
    private String schoolIP;
    private TextView titleView;
    private String userID;
    private ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> userList = new ArrayList<>();
    private ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> userListBase = new ArrayList<>();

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
        this.mListView = (ListView) findViewById(R.id.listview_user_list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        this.titleView.setText(R.string.chat_select_user);
        this.backImg.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatAtUserActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatAtUserActivity.this.m39lambda$inintViews$0$comexampleisactivitieschatChatAtUserActivity(view);
            }
        });
        findViewById(2131361914).setVisibility(8);
        ChatAtUserAdapter chatAtUserAdapter = new ChatAtUserAdapter(this, this.userList, this.schoolIP);
        this.adapter = chatAtUserAdapter;
        this.mListView.setAdapter((ListAdapter) chatAtUserAdapter);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.chat.ChatAtUserActivity$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ChatAtUserActivity.this.m40lambda$inintViews$1$comexampleisactivitieschatChatAtUserActivity(adapterView, view, i, j);
            }
        });
        this.mSearchEditText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.chat.ChatAtUserActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    ChatAtUserActivity.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$0$com-example-is-activities-chat-ChatAtUserActivity  reason: not valid java name */
    public /* synthetic */ void m39lambda$inintViews$0$comexampleisactivitieschatChatAtUserActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$1$com-example-is-activities-chat-ChatAtUserActivity  reason: not valid java name */
    public /* synthetic */ void m40lambda$inintViews$1$comexampleisactivitieschatChatAtUserActivity(AdapterView adapterView, View view, int i, long j) {
        Intent intent = new Intent();
        intent.putExtra("userId", this.userList.get(i).getReguserid());
        intent.putExtra("userNick", this.userList.get(i).getNickname());
        intent.putExtra("msgAtCharPosition", this.msgAtPosition);
        setResult(-1, intent);
        finish();
    }

    private void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.userID = loginInfo.getSchoolID();
        this.chatID = loginInfo.getChatID();
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                this.groupId = intent.getStringExtra("chatGroupId");
                this.msgAtPosition = intent.getIntExtra("msgAtCharPosition", -1);
            } else {
                showToastMsg(2131820918);
                finish();
                return;
            }
        } else {
            this.groupId = bundle.getString("chatGroupId");
            this.msgAtPosition = bundle.getInt("msgAtCharPosition", -1);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("slid", this.schoolID);
        hashMap.put("chatroomid", String.valueOf(this.groupId));
        hashMap.put("pageNo", "1");
        hashMap.put("thisUserChatId", this.chatID);
        ((ChatAtUserPresenter) this.p).getGroupUsers(this.schoolIP + getString(R.string.method_get_group_users), hashMap);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("chatGroupId", this.groupId);
        bundle.putInt("msgAtCharPosition", this.msgAtPosition);
        super.onSaveInstanceState(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        if (this.userList == null) {
            return;
        }
        String lowerCase = str.toLowerCase();
        ArrayList arrayList = new ArrayList();
        if (IsStringUtil.isEmpty(lowerCase)) {
            this.userList.clear();
            this.userList.addAll(this.userListBase);
        } else {
            arrayList.clear();
            Iterator<ChatGroupDetailsJsonBean.GroupUserJsonBean> it = this.userListBase.iterator();
            while (it.hasNext()) {
                ChatGroupDetailsJsonBean.GroupUserJsonBean next = it.next();
                String lowerCase2 = next.getNickname().toLowerCase();
                if (lowerCase2.contains(lowerCase) || PinYinKit.getPingYin(lowerCase2).startsWith(lowerCase) || PinYinKit.getPingYin(lowerCase2).startsWith(lowerCase.toUpperCase()) || PinYinKit.getFirstPingYin(lowerCase2).startsWith(lowerCase) || PinYinKit.getFirstPingYin(lowerCase2).startsWith(lowerCase.toUpperCase())) {
                    arrayList.add(next);
                }
            }
            this.userList.clear();
            this.userList.addAll(arrayList);
        }
        this.adapter.notifyDataSetChanged();
    }

    /* renamed from: createPersenter */
    public ChatAtUserPresenter m41createPersenter() {
        return new ChatAtUserPresenter();
    }

    @Override // com.example.is.view.IChatAtUserView
    public void getUserListSuccess(ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> arrayList) {
        Log.e("cjqlog", "getUserListSuccess ");
        this.userList.clear();
        this.userList.addAll(arrayList);
        this.userListBase.clear();
        this.userListBase.addAll(arrayList);
        this.adapter.notifyDataSetChanged();
    }
}