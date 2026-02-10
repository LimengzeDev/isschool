package com.example.is.activities.chat;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.ChatSilenceWhiteAdapter;
import com.example.is.bean.jsonbean.GroupSilenceWhiteUserJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.ChatSilenceWhitePresenter;
import com.example.is.utils.pinyin.ChatGroupSilenceComparator;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.utils.ui.SideBar;
import com.example.is.view.IChatSilenceWhiteView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class ChatSilenceWhiteActivity extends BaseMVPActivity<IChatSilenceWhiteView, ChatSilenceWhitePresenter> implements IChatSilenceWhiteView, ChatSilenceWhiteAdapter.SetSelectListener {
    private ChatSilenceWhiteAdapter adapter;
    private ImageButton backImg;
    private String chatID;
    private TextView finishButton;
    private String groupId;
    private LinearLayout layout;
    private Animation mHiddenAction;
    private ListView mListView;
    private EdittextWithClearBtn mSearchEditText;
    private Animation mShowAction;
    private int msgAtPosition;
    private String navicolor;
    private Button optionBtn;
    private String schoolID;
    private String schoolIP;
    private TextView selectedUserNumText;
    private SideBar sideBar;
    private TextView textDialog;
    private TextView titleView;
    private String userID;
    private ArrayList<GroupSilenceWhiteUserJsonBean> userList = new ArrayList<>();
    private ArrayList<GroupSilenceWhiteUserJsonBean> userListBase = new ArrayList<>();
    public ChatGroupSilenceComparator comparator = new ChatGroupSilenceComparator();
    private ArrayList<GroupSilenceWhiteUserJsonBean> selectList = new ArrayList<>();
    private int selectNum = 0;
    private Runnable hideTextDialogRunnable = new Runnable() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity.3
        @Override // java.lang.Runnable
        public void run() {
            ChatSilenceWhiteActivity.this.textDialog.setAnimation(ChatSilenceWhiteActivity.this.mHiddenAction);
            ChatSilenceWhiteActivity.this.textDialog.startAnimation(ChatSilenceWhiteActivity.this.mHiddenAction);
            ChatSilenceWhiteActivity.this.textDialog.setVisibility(8);
        }
    };
    private Handler hideTextDialogHandler = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$inintViews$2(TextView textView, int i, KeyEvent keyEvent) {
        return (i == 0 || i == 3) && keyEvent != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_chat_silence_white);
        findViews();
        StatusBarUtil.initSystemBar(this, this.layout);
        initData(bundle);
        inintViews();
    }

    private void findViews() {
        this.layout = (LinearLayout) findViewById(2131362912);
        this.titleView = (TextView) findViewById(2131362902);
        this.backImg = (ImageButton) findViewById(2131362903);
        this.optionBtn = (Button) findViewById(2131362559);
        this.mSearchEditText = findViewById(R.id.input_filter_edit);
        this.mListView = (ListView) findViewById(R.id.listview_user_list);
        this.selectedUserNumText = (TextView) findViewById(R.id.text_select_user_num);
        this.finishButton = (TextView) findViewById(R.id.finish_button);
        this.sideBar = (SideBar) findViewById(R.id.sild_bar);
        this.textDialog = (TextView) findViewById(R.id.txt_dialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        this.titleView.setText(R.string.chat_select_user);
        this.backImg.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSilenceWhiteActivity.this.m46lambda$inintViews$0$comexampleisactivitieschatChatSilenceWhiteActivity(view);
            }
        });
        this.optionBtn.setVisibility(0);
        this.optionBtn.setText(R.string.chat_clean);
        this.optionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSilenceWhiteActivity.this.m47lambda$inintViews$1$comexampleisactivitieschatChatSilenceWhiteActivity(view);
            }
        });
        ChatSilenceWhiteAdapter chatSilenceWhiteAdapter = new ChatSilenceWhiteAdapter(this, this.userList, this.schoolIP, this);
        this.adapter = chatSilenceWhiteAdapter;
        this.mListView.setAdapter((ListAdapter) chatSilenceWhiteAdapter);
        this.mSearchEditText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    ChatSilenceWhiteActivity.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
        this.mSearchEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ChatSilenceWhiteActivity.lambda$inintViews$2(textView, i, keyEvent);
            }
        });
        this.finishButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                StringBuilder sb = new StringBuilder();
                Iterator it = ChatSilenceWhiteActivity.this.selectList.iterator();
                while (it.hasNext()) {
                    sb.append(((GroupSilenceWhiteUserJsonBean) it.next()).getReguserid());
                    sb.append(",");
                }
                String substring = sb.length() > 0 ? sb.substring(0, sb.length() - 1) : "";
                HashMap hashMap = new HashMap();
                hashMap.put("slid", ChatSilenceWhiteActivity.this.schoolID);
                hashMap.put("groupChatId", String.valueOf(ChatSilenceWhiteActivity.this.groupId));
                hashMap.put("userId", substring);
                ((ChatSilenceWhitePresenter) ChatSilenceWhiteActivity.this.p).updateUserWhiteList(ChatSilenceWhiteActivity.this.schoolIP + ChatSilenceWhiteActivity.this.getString(R.string.method_update_group_users_white), hashMap);
            }
        });
        this.mShowAction = AnimationUtils.loadAnimation(this, R.anim.letters_text_show);
        this.mHiddenAction = AnimationUtils.loadAnimation(this, R.anim.letters_text_hide);
        this.sideBar.setOnTouchingLetterChangedListener(new SideBar.OnTouchingLetterChangedListener() { // from class: com.example.is.activities.chat.ChatSilenceWhiteActivity$$ExternalSyntheticLambda3
            @Override // com.example.is.utils.ui.SideBar.OnTouchingLetterChangedListener
            public final void onTouchingLetterChanged(String str) {
                ChatSilenceWhiteActivity.this.m48lambda$inintViews$3$comexampleisactivitieschatChatSilenceWhiteActivity(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$0$com-example-is-activities-chat-ChatSilenceWhiteActivity  reason: not valid java name */
    public /* synthetic */ void m46lambda$inintViews$0$comexampleisactivitieschatChatSilenceWhiteActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$1$com-example-is-activities-chat-ChatSilenceWhiteActivity  reason: not valid java name */
    public /* synthetic */ void m47lambda$inintViews$1$comexampleisactivitieschatChatSilenceWhiteActivity(View view) {
        ArrayList<GroupSilenceWhiteUserJsonBean> arrayList;
        if (this.selectNum == 0 && ((arrayList = this.selectList) == null || arrayList.size() == 0)) {
            return;
        }
        this.selectNum = 0;
        this.selectList.clear();
        Iterator<GroupSilenceWhiteUserJsonBean> it = this.userList.iterator();
        while (it.hasNext()) {
            it.next().setIsSelect(false);
        }
        Iterator<GroupSilenceWhiteUserJsonBean> it2 = this.userListBase.iterator();
        while (it2.hasNext()) {
            it2.next().setIsSelect(false);
        }
        this.adapter.notifyDataSetChanged();
        this.selectedUserNumText.setText(getString(R.string.selected_user_number, new Object[]{Integer.valueOf(this.selectNum)}));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$inintViews$3$com-example-is-activities-chat-ChatSilenceWhiteActivity  reason: not valid java name */
    public /* synthetic */ void m48lambda$inintViews$3$comexampleisactivitieschatChatSilenceWhiteActivity(String str) {
        int positionForSection = this.adapter.getPositionForSection(str.charAt(0));
        if (positionForSection != -1) {
            this.mListView.setSelection(positionForSection);
        }
        showTextDialog(str);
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
        ((ChatSilenceWhitePresenter) this.p).getGroupUsers(this.schoolIP + getString(R.string.method_get_group_users_white), hashMap);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("chatGroupId", this.groupId);
        bundle.putInt("msgAtCharPosition", this.msgAtPosition);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        SoftInputUtil.hideSoftInput(this, this.mSearchEditText);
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
            this.sideBar.setVisibility(0);
        } else {
            arrayList.clear();
            Iterator<GroupSilenceWhiteUserJsonBean> it = this.userListBase.iterator();
            while (it.hasNext()) {
                GroupSilenceWhiteUserJsonBean next = it.next();
                String lowerCase2 = next.getNickname().toLowerCase();
                if (lowerCase2.contains(lowerCase) || PinYinKit.getPingYin(lowerCase2).startsWith(lowerCase) || PinYinKit.getPingYin(lowerCase2).startsWith(lowerCase.toUpperCase()) || PinYinKit.getFirstPingYin(lowerCase2).startsWith(lowerCase) || PinYinKit.getFirstPingYin(lowerCase2).startsWith(lowerCase.toUpperCase())) {
                    arrayList.add(next);
                }
            }
            this.sideBar.setVisibility(4);
            this.userList.clear();
            this.userList.addAll(arrayList);
        }
        Collections.sort(arrayList, this.comparator);
        this.adapter.notifyDataSetChanged();
    }

    /* renamed from: createPersenter */
    public ChatSilenceWhitePresenter m49createPersenter() {
        return new ChatSilenceWhitePresenter();
    }

    @Override // com.example.is.view.IChatSilenceWhiteView
    public void getUserListSuccess(ArrayList<GroupSilenceWhiteUserJsonBean> arrayList) {
        Log.e("cjqlog", "getUserListSuccess ");
        Collections.sort(arrayList, this.comparator);
        this.userList.clear();
        this.userList.addAll(arrayList);
        this.userListBase.clear();
        this.userListBase.addAll(arrayList);
        this.selectNum = 0;
        this.selectList.clear();
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator<GroupSilenceWhiteUserJsonBean> it = this.userList.iterator();
        Character ch = null;
        while (it.hasNext()) {
            GroupSilenceWhiteUserJsonBean next = it.next();
            if (next.isSelect()) {
                this.selectNum++;
                this.selectList.add(next);
            }
            Character valueOf = Character.valueOf(next.getInitialLetter().charAt(0));
            if (ch == null || !valueOf.equals(ch)) {
                arrayList2.add(String.valueOf(valueOf));
                ch = valueOf;
            }
        }
        this.sideBar.setListData(arrayList2);
        this.sideBar.invalidate();
        this.adapter.notifyDataSetChanged();
        this.selectedUserNumText.setText(getString(R.string.selected_user_number, new Object[]{Integer.valueOf(this.selectNum)}));
    }

    @Override // com.example.is.adapter.ChatSilenceWhiteAdapter.SetSelectListener
    public void setSelect(int i) {
        if (this.userList.get(i).getIsSelect()) {
            this.selectNum++;
            this.selectList.add(this.userList.get(i));
        } else {
            this.selectNum--;
            this.selectList.remove(this.userList.get(i));
        }
        this.selectedUserNumText.setText(getString(R.string.selected_user_number, new Object[]{Integer.valueOf(this.selectNum)}));
    }

    private void showTextDialog(String str) {
        this.textDialog.setVisibility(0);
        this.textDialog.setAnimation(this.mShowAction);
        this.textDialog.startAnimation(this.mShowAction);
        this.textDialog.setText(str);
        this.hideTextDialogHandler.removeCallbacks(this.hideTextDialogRunnable);
        this.hideTextDialogHandler.postDelayed(this.hideTextDialogRunnable, 2000L);
    }

    @Override // com.example.is.view.IChatSilenceWhiteView
    public void updateUserListSuccess(String str) {
        showToastMsg(str);
        hideLoading();
        finish();
    }

    public static void startMyActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, ChatSilenceWhiteActivity.class);
        intent.putExtra("chatGroupId", str);
        activity.startActivityForResult(intent, 6988);
    }
}