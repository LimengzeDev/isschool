package com.example.is.activities.chat;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ChatGroupSelectAdapter;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ChatGroupSelectPresenter;
import com.example.is.utils.pinyin.ChatGroupComparator;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.view.IChatGroupSelectView;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.httplibrary.KeyValue;
import com.xckj.isptchat.ui.EaseGroupListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class ChatGroupSelectActivity extends BaseMVPActivity<IChatGroupSelectView, ChatGroupSelectPresenter> implements IChatGroupSelectView {
    private static final String KEY_FILE_PATH = "filePath";
    private ChatGroupSelectAdapter adapter;
    private ImageButton backView;
    private String filePath;
    private ListView groupListView;
    private EdittextWithClearBtn mSearchEditText;
    private String naviColor;
    private Button optionBtn;
    private String schoolId;
    private String schoolIp;
    private LinearLayout titleLayout;
    private TextView titleView;
    private String userId;
    private String userName;
    private ArrayList<EMGroup> groupList = new ArrayList<>();
    public ChatGroupComparator comparator = new ChatGroupComparator();
    protected EaseGroupListener easeGroupListener = new EaseGroupListener() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity.3
        public void onUserRemoved(String str, String str2) {
        }

        public void onGroupDestroyed(String str, String str2) {
            ChatGroupSelectActivity.this.initData(null);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_chat_group_select);
        findViews();
        StatusBarUtil.initSystemBar(this, this.titleLayout);
        initData(bundle);
        inintViews();
        EMClient.getInstance().groupManager().addGroupChangeListener(this.easeGroupListener);
    }

    public void onDestroy() {
        super.onDestroy();
        EMClient.getInstance().groupManager().removeGroupChangeListener(this.easeGroupListener);
    }

    private void findViews() {
        this.mSearchEditText = findViewById(R.id.input_filter_edit);
        this.optionBtn = (Button) findViewById(2131362559);
        this.titleView = (TextView) findViewById(2131362902);
        this.backView = (ImageButton) findViewById(2131362903);
        this.titleLayout = (LinearLayout) findViewById(2131362912);
        this.groupListView = (ListView) findViewById(R.id.listview_group_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData(Bundle bundle) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolIp = loginInfo.getSchoolIp();
        this.schoolId = loginInfo.getSchoolID();
        this.userId = loginInfo.getUserID();
        this.userName = loginInfo.getUserName();
        this.naviColor = loginInfo.getNavicolor();
        if (bundle != null) {
            this.filePath = bundle.getString(KEY_FILE_PATH);
        } else {
            this.filePath = getIntent().getStringExtra(KEY_FILE_PATH);
        }
        showLoading(R.string.chat_init_chat_group, false);
        new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ChatGroupSelectActivity.this.m44lambda$initData$1$comexampleisactivitieschatChatGroupSelectActivity();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$1$com-example-is-activities-chat-ChatGroupSelectActivity  reason: not valid java name */
    public /* synthetic */ void m44lambda$initData$1$comexampleisactivitieschatChatGroupSelectActivity() {
        Log.e("cjqlog", "run ");
        try {
            List<EMGroup> joinedGroupsFromServer = EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
            this.groupList.clear();
            for (EMGroup eMGroup : joinedGroupsFromServer) {
                this.groupList.add(EMClient.getInstance().groupManager().getGroupFromServer(eMGroup.getGroupId()));
            }
            runOnUiThread(new Runnable() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ChatGroupSelectActivity.this.m43lambda$initData$0$comexampleisactivitieschatChatGroupSelectActivity();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$0$com-example-is-activities-chat-ChatGroupSelectActivity  reason: not valid java name */
    public /* synthetic */ void m43lambda$initData$0$comexampleisactivitieschatChatGroupSelectActivity() {
        hideLoading();
        Collections.sort(this.groupList, this.comparator);
        this.adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        String str = this.naviColor;
        if (str != null && str.contains("0x")) {
            this.naviColor = this.naviColor.replace("0x", "#");
        } else {
            this.titleLayout.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        this.titleView.setText(R.string.chat_select_conversion);
        this.backView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatGroupSelectActivity.this.m42lambda$inintViews$2$comexampleisactivitieschatChatGroupSelectActivity(view);
            }
        });
        this.optionBtn.setText(2131820897);
        this.optionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatGroupSelectActivity.this.onConfirmAndUpload();
            }
        });
        this.groupListView.setSelector(new ColorDrawable(0));
        ChatGroupSelectAdapter chatGroupSelectAdapter = new ChatGroupSelectAdapter(this, this.groupList);
        this.adapter = chatGroupSelectAdapter;
        this.groupListView.setAdapter((ListAdapter) chatGroupSelectAdapter);
        this.mSearchEditText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.chat.ChatGroupSelectActivity.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    ChatGroupSelectActivity.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
        this.mSearchEditText.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$2$com-example-is-activities-chat-ChatGroupSelectActivity  reason: not valid java name */
    public /* synthetic */ void m42lambda$inintViews$2$comexampleisactivitieschatChatGroupSelectActivity(View view) {
        setResult(0);
        finish();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(KEY_FILE_PATH, this.filePath);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConfirmAndUpload() {
        ArrayList<EMGroup> selectList = this.adapter.getSelectList();
        File file = new File(this.filePath);
        if (selectList == null || selectList.size() <= 0 || !file.exists() || !file.isFile()) {
            showToastMsg(R.string.toast_no_data);
            return;
        }
        showLoading(R.string.uploading, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KeyValue("file", file));
        arrayList.add(new KeyValue("sl_id", this.schoolId));
        arrayList.add(new KeyValue("userid", this.userId));
        arrayList.add(new KeyValue("groupList", ArrayList2String(selectList)));
        ((ChatGroupSelectPresenter) this.p).UploadFileToSelectGroup(this.schoolIp + getString(R.string.method_upload_to_chat_group), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        ArrayList<EMGroup> arrayList = new ArrayList<>();
        if (IsStringUtil.isEmpty(str)) {
            arrayList = this.groupList;
        } else {
            arrayList.clear();
            Iterator<EMGroup> it = this.groupList.iterator();
            while (it.hasNext()) {
                EMGroup next = it.next();
                String groupName = next.getGroupName();
                if (groupName.contains(str) || PinYinKit.getPingYin(groupName).startsWith(str) || PinYinKit.getPingYin(groupName).startsWith(str.toUpperCase()) || PinYinKit.getFirstPingYin(groupName).startsWith(str) || PinYinKit.getFirstPingYin(groupName).startsWith(str.toUpperCase())) {
                    arrayList.add(next);
                }
            }
        }
        Collections.sort(arrayList, this.comparator);
        this.adapter.updateListView(arrayList);
    }

    @Override // com.example.is.view.IChatGroupSelectView
    public void uploadSuccess(String str) {
        new Gson();
    }

    private String ArrayList2String(ArrayList<EMGroup> arrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator<EMGroup> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getGroupId());
            sb.append(",");
        }
        return sb.toString();
    }

    private ArrayList<String> String2ArrayList(String str) {
        return new ArrayList<>(Arrays.asList(str.split(",")));
    }

    /* renamed from: createPersenter */
    public ChatGroupSelectPresenter m45createPersenter() {
        return new ChatGroupSelectPresenter();
    }

    public static void startActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, ChatGroupSelectActivity.class);
        intent.putExtra(KEY_FILE_PATH, str);
        activity.startActivityForResult(intent, 13547);
    }
}