package com.example.is.activities.chat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.WatchesChatAdapter;
import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.bean.chat.WatchesChatMessageBodyText;
import com.example.is.bean.chat.WatchesChatMessageBodyVoice;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.WatchesChatPresenter;
import com.example.is.utils.ui.AndroidBug5497Workaround;
import com.example.is.utils.ui.chat.WatchesChatInputMenu;
import com.example.is.utils.ui.chat.WatchesVoiceRecorderView;
import com.example.is.view.IWatchesChatView;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class WatchesChatActivity extends BaseMVPActivity<IWatchesChatView, WatchesChatPresenter> implements IWatchesChatView {
    private WatchesChatAdapter adapter;
    private RelativeLayout contentLayout;
    protected WatchesChatInputMenu inputMenu;
    private RelativeLayout layout;
    private ListView messageListView;
    private String navicolor;
    private String schoolIP;
    private String thisChatID;
    private String thisChatName;
    private String thisSchoolID;
    private String thisUserID;
    private String thisUserImage;
    private String toChatUserImage;
    private String toConversationId;
    private String toConversationNick;
    protected WatchesVoiceRecorderView voiceRecorderView;
    private int chattingType = 1;
    protected ArrayList<WatchesChatMessage> messageList = new ArrayList<>();
    private int pageNo = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_watches_chat);
        inintViews();
        initData(bundle, getIntent());
        AndroidBug5497Workaround.assistActivity(this);
        listenKeyboardVisible();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.e("cjqlog", "onNewIntent ");
        initData(null, intent);
    }

    protected void onResume() {
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.chat.WatchesChatActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WatchesChatActivity.this.m67lambda$onResume$0$comexampleisactivitieschatWatchesChatActivity();
            }
        }, 500L);
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$onResume$0$com-example-is-activities-chat-WatchesChatActivity  reason: not valid java name */
    public /* synthetic */ void m67lambda$onResume$0$comexampleisactivitieschatWatchesChatActivity() {
        StatusBarUtil.initNaviBar(this, this.contentLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inintViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.contentLayout = (RelativeLayout) findViewById(R.id.layout_chatting);
        this.voiceRecorderView = (WatchesVoiceRecorderView) findViewById(R.id.voice_recorder);
        this.messageListView = (ListView) findViewById(R.id.message_list);
        WatchesChatAdapter watchesChatAdapter = new WatchesChatAdapter(this.messageList, this);
        this.adapter = watchesChatAdapter;
        this.messageListView.setAdapter((ListAdapter) watchesChatAdapter);
        StatusBarUtil.initSystemBar(this, this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        WatchesChatInputMenu watchesChatInputMenu = (WatchesChatInputMenu) findViewById(R.id.input_menu);
        this.inputMenu = watchesChatInputMenu;
        watchesChatInputMenu.init();
        this.inputMenu.setChatInputMenuListener(new WatchesChatInputMenu.ChatInputMenuListener() { // from class: com.example.is.activities.chat.WatchesChatActivity.1
            @Override // com.example.is.utils.ui.chat.WatchesChatInputMenu.ChatInputMenuListener
            public void onTyping(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3) {
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatInputMenu.ChatInputMenuListener
            public void onSendMessage(String str2) {
                WatchesChatActivity.this.sendTextMessage(str2);
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatInputMenu.ChatInputMenuListener
            public boolean onPressToSpeakBtnTouch(View view, MotionEvent motionEvent) {
                return WatchesChatActivity.this.voiceRecorderView.onPressToSpeakBtnTouch(view, motionEvent, new WatchesVoiceRecorderView.WatchesVoiceRecorderCallback() { // from class: com.example.is.activities.chat.WatchesChatActivity.1.1
                    @Override // com.example.is.utils.ui.chat.WatchesVoiceRecorderView.WatchesVoiceRecorderCallback
                    public void onVoiceRecordComplete(String str2, int i) {
                        WatchesChatActivity.this.sendVoiceMessage(str2, i);
                    }
                });
            }
        });
        this.messageListView.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.activities.chat.WatchesChatActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return WatchesChatActivity.this.m66lambda$inintViews$1$comexampleisactivitieschatWatchesChatActivity(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$inintViews$1$com-example-is-activities-chat-WatchesChatActivity  reason: not valid java name */
    public /* synthetic */ boolean m66lambda$inintViews$1$comexampleisactivitieschatWatchesChatActivity(View view, MotionEvent motionEvent) {
        SoftInputUtil.hideSoftInput(this, this.messageListView);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle, Intent intent) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        if (loginInfo != null) {
            this.navicolor = loginInfo.getNavicolor();
            this.thisSchoolID = loginInfo.getSchoolID();
            this.thisUserID = loginInfo.getUserID();
            this.thisChatID = loginInfo.getChatID();
            this.thisChatName = loginInfo.getChatName();
            this.thisUserImage = loginInfo.getUserImage();
            this.schoolIP = loginInfo.getSchoolIp();
        }
        if (intent != null) {
            intent.putExtra("ChatUserId", this.thisChatID);
            intent.putExtra("ChatUserNick", this.thisChatName);
            intent.putExtra("ChatUserPic", this.thisUserImage);
            intent.putExtra("titleDrawable", R.drawable.bg_title);
        }
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        if (bundle == null) {
            this.toConversationId = intent.getStringExtra("userId");
            this.toConversationNick = intent.getStringExtra("userNick");
            this.toChatUserImage = intent.getStringExtra("userImage");
            this.chattingType = intent.getIntExtra("chatType", 1);
        } else {
            this.toConversationId = bundle.getString("userId");
            this.toConversationNick = bundle.getString("userNick");
            this.toChatUserImage = bundle.getString("userImage");
            this.chattingType = bundle.getInt("chatType", 1);
        }
        ((WatchesChatPresenter) this.p).requestWatchesChatData(this.schoolIP + "/data/phone/chat/huanxinUserInit.json", new HashMap());
    }

    private void listenKeyboardVisible() {
        final View decorView = getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.activities.chat.WatchesChatActivity.2
            private int oldDiff;
            private final Rect r = new Rect();

            /* JADX WARN: Type inference failed for: r1v4, types: [com.example.is.activities.chat.WatchesChatActivity, android.app.Activity] */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                decorView.getWindowVisibleDisplayFrame(this.r);
                int height = decorView.getRootView().getHeight() - this.r.height();
                boolean z = height > 250 || height < 75;
                if (height != this.oldDiff) {
                    if (z) {
                        WatchesChatActivity.this.contentLayout.setPadding(0, 0, 0, 0);
                    } else {
                        ?? r1 = WatchesChatActivity.this;
                        StatusBarUtil.initNaviBar((Activity) r1, ((WatchesChatActivity) r1).contentLayout);
                    }
                    this.oldDiff = height;
                }
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("userId", this.toConversationId);
        bundle.putString("userNick", this.toConversationNick);
        bundle.putString("userImage", this.toChatUserImage);
        bundle.putInt("chatType", this.chattingType);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    public void sendTextMessage(String str) {
        WatchesChatMessage watchesChatMessage = new WatchesChatMessage();
        watchesChatMessage.setId(String.valueOf(new Random().nextInt(500) + 20));
        watchesChatMessage.setReceiverId("68_0057");
        watchesChatMessage.setReceiverNick("曹健强教师");
        watchesChatMessage.setReceiverPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/1231.jpg?rand=1641898818");
        watchesChatMessage.setAuthorId("1_1118");
        watchesChatMessage.setAuthorNick("张阳教师");
        watchesChatMessage.setAuthorPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/6086.jpg?rand=1641898818");
        watchesChatMessage.setDirect(WatchesChatMessage.Direct.SEND);
        watchesChatMessage.setType(WatchesChatMessage.Type.TXT);
        WatchesChatMessageBodyText watchesChatMessageBodyText = new WatchesChatMessageBodyText();
        watchesChatMessageBodyText.setTextContent(str);
        watchesChatMessage.setMsgBody(watchesChatMessageBodyText);
        this.messageList.add(watchesChatMessage);
        this.adapter.notifyDataSetChanged();
        this.messageListView.setSelection(this.messageList.size() - 1);
    }

    public void sendVoiceMessage(String str, int i) {
        WatchesChatMessage watchesChatMessage = new WatchesChatMessage();
        watchesChatMessage.setId(String.valueOf(new Random().nextInt(500) + 20));
        watchesChatMessage.setReceiverId("68_0057");
        watchesChatMessage.setReceiverNick("曹健强教师");
        watchesChatMessage.setReceiverPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/1231.jpg?rand=1641898818");
        watchesChatMessage.setAuthorId("1_1118");
        watchesChatMessage.setAuthorNick("张阳教师");
        watchesChatMessage.setAuthorPhoto("http://ceshiyun.ispt.com.cn/isschool/data/isschooldb000002/photo/teacher/6086.jpg?rand=1641898818");
        watchesChatMessage.setDirect(WatchesChatMessage.Direct.SEND);
        watchesChatMessage.setType(WatchesChatMessage.Type.VOICE);
        WatchesChatMessageBodyVoice watchesChatMessageBodyVoice = new WatchesChatMessageBodyVoice();
        watchesChatMessageBodyVoice.setVoiceLength(i * 1000);
        watchesChatMessageBodyVoice.setVoiceLocalPath(str);
        watchesChatMessageBodyVoice.setVoiceUrl("");
        watchesChatMessage.setMsgBody(watchesChatMessageBodyVoice);
        this.messageList.add(watchesChatMessage);
        this.adapter.notifyDataSetChanged();
        this.messageListView.setSelection(this.messageList.size() - 1);
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public static void startSignChat(Context context, String str, String str2, String str3) {
        if (context != null) {
            Intent intent = new Intent(context, WatchesChatActivity.class);
            intent.putExtra("userId", str);
            intent.putExtra("userNick", str2);
            intent.putExtra("userImage", str3);
            context.startActivity(intent);
        }
    }

    @Override // com.example.is.view.IWatchesChatView
    public void getDataSuccess(ArrayList<WatchesChatMessage> arrayList) {
        this.messageList.addAll(0, arrayList);
        this.adapter.notifyDataSetChanged();
        this.messageListView.setSelection(this.messageList.indexOf(arrayList.get(arrayList.size() - 1)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public WatchesChatPresenter m68createPersenter() {
        return new WatchesChatPresenter(this);
    }
}