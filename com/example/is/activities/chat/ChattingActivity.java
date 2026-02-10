package com.example.is.activities.chat;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.pay.PayRedPacketActivity;
import com.example.is.bean.jsonbean.ChatBlockHomeJsonBean;
import com.example.is.bean.jsonbean.ChatFavoriteFileJsonBean;
import com.example.is.bean.jsonbean.ChatFileJsonBean;
import com.example.is.bean.jsonbean.FindReplyBarJsonBean;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.chat.ISChatFragmentHelper;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.AndroidBug5497Workaround;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCustomMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.bean.dbbean.DBBlockRoom;
import com.xckj.base.db.DBHelper;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.RequestConfig;
import com.xckj.isptchat.ui.EaseChatFragment;
import com.xckj.isptchat.widget.EaseChatExtendMenu;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ChattingActivity extends BaseActivitySimple {
    private EaseChatFragment chatFragment;
    private ISChatFragmentHelper chatFragmentHelper;
    private LinearLayout contentLayout;
    private RelativeLayout layout;
    private String navicolor;
    private String schoolIP;
    private String thisChatID;
    private String thisChatName;
    private String thisSchoolID;
    private String thisUserID;
    private String thisUserImage;
    private String thisUserName;
    private String toChatUserImage;
    private String toConversationId;
    private String toConversationNick;
    private int chattingType = 1;
    private int isAdmin = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_title_and_frame);
        inintViews();
        initData(bundle, getIntent());
        initChattingActivity();
        AndroidBug5497Workaround.assistActivity(this);
        listenKeyboardVisible();
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.e("cjqlog", "onNewIntent ");
        initData(null, intent);
        initChattingActivity();
    }

    protected void onResume() {
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.this.m54lambda$onResume$0$comexampleisactivitieschatChattingActivity();
            }
        }, 500L);
        final String str = this.schoolIP + getString(R.string.method_get_group_block_users);
        new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.this.m55lambda$onResume$1$comexampleisactivitieschatChattingActivity(str);
            }
        }).start();
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$onResume$0$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m54lambda$onResume$0$comexampleisactivitieschatChattingActivity() {
        StatusBarUtil.initSystemBar(this, this.layout);
        StatusBarUtil.initNaviBar(this, this.contentLayout);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onResume$1$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m55lambda$onResume$1$comexampleisactivitieschatChattingActivity(String str) {
        try {
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.toConversationId);
            if (EMClient.getInstance().groupManager().getGroupFromServer(this.toConversationId) != null) {
                final String conversationId = conversation.conversationId();
                HashMap hashMap = new HashMap();
                hashMap.put("sl_id", this.thisSchoolID);
                hashMap.put("userid", this.thisUserID);
                hashMap.put("chatroomid", conversationId);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.chat.ChattingActivity.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str2) {
                        ChatBlockHomeJsonBean chatBlockHomeJsonBean = (ChatBlockHomeJsonBean) new Gson().fromJson(str2, ChatBlockHomeJsonBean.class);
                        if (chatBlockHomeJsonBean.getStatus() != 200) {
                            return;
                        }
                        ISConstant.IS_IN_BLOCK_HOME = chatBlockHomeJsonBean.isDarkRoom();
                        DBHelper.getInstance(ChattingActivity.this).deleteAllBlockRoom();
                        Iterator<ChatBlockHomeJsonBean.ChatBlockUserBean> it = chatBlockHomeJsonBean.getDarkRoomlist().iterator();
                        while (it.hasNext()) {
                            DBHelper.getInstance(ChattingActivity.this).addBlockRoom(new DBBlockRoom(conversationId, it.next().getUserid().toUpperCase(), 0L));
                        }
                        Iterator<ChatBlockHomeJsonBean.ChatBlockUserBean> it2 = chatBlockHomeJsonBean.getAdminlist().iterator();
                        while (it2.hasNext()) {
                            DBHelper.getInstance(ChattingActivity.this).addBlockRoom(new DBBlockRoom(conversationId, it2.next().getUserid().toUpperCase(), 1L));
                        }
                    }

                    public void onFail(String str2, String str3) {
                        Log.e("cjqlog", "onFail ");
                    }

                    public void onFail(int i, String str2) {
                        Log.e("cjqlog", "onFail ");
                    }
                }, new Object[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void inintViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.contentLayout = (LinearLayout) findViewById(R.id.layout_chatting);
        this.layout.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle, Intent intent) {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        if (loginInfo != null) {
            this.navicolor = loginInfo.getNavicolor();
            this.thisSchoolID = loginInfo.getSchoolID();
            this.thisUserID = loginInfo.getUserID();
            this.thisChatID = loginInfo.getChatID();
            this.thisUserName = loginInfo.getUserName();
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
        EaseChatFragment easeChatFragment = new EaseChatFragment();
        this.chatFragment = easeChatFragment;
        easeChatFragment.setArguments(intent.getExtras());
        getSupportFragmentManager().beginTransaction().add(R.id.frame_chat_friend, (Fragment) this.chatFragment).commit();
        ISChatFragmentHelper iSChatFragmentHelper = new ISChatFragmentHelper(this);
        this.chatFragmentHelper = iSChatFragmentHelper;
        this.chatFragment.setChatFragmentHelper(iSChatFragmentHelper);
        final EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.toConversationId);
        final String str2 = this.schoolIP + getString(R.string.method_get_reply_bar);
        new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.this.m51lambda$initData$2$comexampleisactivitieschatChattingActivity(conversation, str2);
            }
        }).start();
        ISConstant.IS_IN_BLOCK_HOME = false;
        if ((conversation == null || conversation.getType() != EMConversation.EMConversationType.GroupChat) && EMClient.getInstance().groupManager().getGroup(this.toConversationId) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.thisSchoolID);
        hashMap.put("userID", this.thisUserID);
        hashMap.put("chatroomid", this.toConversationId);
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_get_admin), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.chat.ChattingActivity.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                String result = ((FlagJsonBean) new Gson().fromJson(str3, FlagJsonBean.class)).getResult();
                if (result.contains("@")) {
                    result = result.split("@")[0];
                }
                if ("true".equals(result)) {
                    ChattingActivity.this.isAdmin = 1;
                } else {
                    ChattingActivity.this.isAdmin = 0;
                }
            }

            public void onFail(String str3, String str4) {
                ChattingActivity.this.isAdmin = 0;
            }

            public void onFail(int i, String str3) {
                ChattingActivity.this.isAdmin = 0;
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$2$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m51lambda$initData$2$comexampleisactivitieschatChattingActivity(EMConversation eMConversation, String str) {
        String conversationId;
        String conversationId2;
        try {
            Log.e("cjqlog", "run ");
            String str2 = "";
            if (eMConversation == null) {
                conversationId2 = EMClient.getInstance().groupManager().getGroupFromServer(this.toConversationId).getGroupId();
            } else if (eMConversation.getType() == EMConversation.EMConversationType.GroupChat) {
                conversationId2 = eMConversation.conversationId();
            } else {
                conversationId = eMConversation.conversationId();
                HashMap hashMap = new HashMap();
                hashMap.put("sl_id", this.thisSchoolID);
                hashMap.put("userid", this.thisUserID);
                hashMap.put("username", this.thisUserName);
                hashMap.put("chatroomid", str2);
                hashMap.put("chatuserid", conversationId);
                hashMap.put("conversetion", this.toConversationId);
                RequestConfig requestConfig = new RequestConfig();
                requestConfig.setReadTimeout(30000);
                requestConfig.setConnectTimeout(30000);
                requestConfig.setNeedCache(true);
                requestConfig.setCacheTime(60000);
                ISHttpUtils.post(str, null, hashMap, new AnonymousClass2(str2, conversationId), new Object[0]);
            }
            str2 = conversationId2;
            conversationId = "";
            HashMap hashMap2 = new HashMap();
            hashMap2.put("sl_id", this.thisSchoolID);
            hashMap2.put("userid", this.thisUserID);
            hashMap2.put("username", this.thisUserName);
            hashMap2.put("chatroomid", str2);
            hashMap2.put("chatuserid", conversationId);
            hashMap2.put("conversetion", this.toConversationId);
            RequestConfig requestConfig2 = new RequestConfig();
            requestConfig2.setReadTimeout(30000);
            requestConfig2.setConnectTimeout(30000);
            requestConfig2.setNeedCache(true);
            requestConfig2.setCacheTime(60000);
            ISHttpUtils.post(str, null, hashMap2, new AnonymousClass2(str2, conversationId), new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.chat.ChattingActivity$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 extends CommonHttpCallback<String> {
        final /* synthetic */ String val$finalChatUserID;
        final /* synthetic */ String val$finalGroupID;

        public void onCancelled() {
        }

        public void onFinish() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass2(String str, String str2) {
            this.val$finalGroupID = str;
            this.val$finalChatUserID = str2;
        }

        public void onSuccess(String str) {
            Log.e("cjqlog", "onSuccess ");
            FindReplyBarJsonBean findReplyBarJsonBean = (FindReplyBarJsonBean) new Gson().fromJson(str, FindReplyBarJsonBean.class);
            if (findReplyBarJsonBean == null || findReplyBarJsonBean.getList() == null || findReplyBarJsonBean.getList().size() <= 0) {
                return;
            }
            Iterator<FindReplyBarJsonBean.ReplyBarItemJsonbean> it = findReplyBarJsonBean.getList().iterator();
            while (it.hasNext()) {
                final FindReplyBarJsonBean.ReplyBarItemJsonbean next = it.next();
                if ("红包".equals(next.getName())) {
                    final EMGroup group = EMClient.getInstance().groupManager().getGroup(ChattingActivity.this.toConversationId);
                    if (group == null) {
                        try {
                            group = EMClient.getInstance().groupManager().getGroupFromServer(ChattingActivity.this.toConversationId);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (group != null) {
                        ChattingActivity.this.chatFragment.addExtendMenuItem(ChattingActivity.this.getString(R.string.attach_red_packet), (int) R.drawable.chat_chat_item_red_packet, "", 6, new EaseChatExtendMenu.EaseChatExtendMenuItemClickListener() { // from class: com.example.is.activities.chat.ChattingActivity$2$$ExternalSyntheticLambda0
                            public final void onClick(int i, View view) {
                                ChattingActivity.AnonymousClass2.this.m56lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$2(group, i, view);
                            }
                        });
                    }
                } else {
                    EaseChatFragment easeChatFragment = ChattingActivity.this.chatFragment;
                    String name = next.getName();
                    String photo = next.getPhoto();
                    final String str2 = this.val$finalGroupID;
                    final String str3 = this.val$finalChatUserID;
                    easeChatFragment.addExtendMenuItem(name, 0, photo, 4, new EaseChatExtendMenu.EaseChatExtendMenuItemClickListener() { // from class: com.example.is.activities.chat.ChattingActivity$2$$ExternalSyntheticLambda1
                        public final void onClick(int i, View view) {
                            ChattingActivity.AnonymousClass2.this.m57lambda$onSuccess$1$comexampleisactivitieschatChattingActivity$2(str2, str3, next, i, view);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$0$com-example-is-activities-chat-ChattingActivity$2  reason: not valid java name */
        public /* synthetic */ void m56lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$2(EMGroup eMGroup, int i, View view) {
            PayRedPacketActivity.startPayActivity(ChattingActivity.this, eMGroup.getGroupId());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$1$com-example-is-activities-chat-ChattingActivity$2  reason: not valid java name */
        public /* synthetic */ void m57lambda$onSuccess$1$comexampleisactivitieschatChattingActivity$2(String str, String str2, FindReplyBarJsonBean.ReplyBarItemJsonbean replyBarItemJsonbean, int i, View view) {
            ISFirstWebviewActivity.startActivityWithUrl(ChattingActivity.this, replyBarItemJsonbean.getButtonURL(), "conversation=" + ChattingActivity.this.toConversationId + "&chatroomid=" + str + "&username=" + ChattingActivity.this.thisUserName + "&chatuserid=" + str2, "");
        }

        public void onFail(String str, String str2) {
            Log.e("cjqlog", "onFail ");
        }

        public void onFail(int i, String str) {
            Log.e("cjqlog", "onFail ");
        }
    }

    private void listenKeyboardVisible() {
        final View decorView = getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.activities.chat.ChattingActivity.4
            private int oldDiff;
            private final Rect r = new Rect();

            /* JADX WARN: Type inference failed for: r1v4, types: [android.app.Activity, com.example.is.activities.chat.ChattingActivity] */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                decorView.getWindowVisibleDisplayFrame(this.r);
                int height = decorView.getRootView().getHeight() - this.r.height();
                boolean z = height > 250 || height < 75;
                if (height != this.oldDiff) {
                    if (z) {
                        ChattingActivity.this.contentLayout.setPadding(0, 0, 0, 0);
                    } else {
                        ?? r1 = ChattingActivity.this;
                        StatusBarUtil.initNaviBar((Activity) r1, ((ChattingActivity) r1).contentLayout);
                    }
                    this.oldDiff = height;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initChattingActivity() {
        if (ChatShareUtil.NEED_SEND_TO_CHAT) {
            try {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(getString(R.string.chat_message_send_auto));
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ChattingActivity.this.m50lambda$initChattingActivity$3$comexampleisactivitieschatChattingActivity(iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.show();
            } catch (Exception e) {
                showToastMsg(R.string.send_failure_please);
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initChattingActivity$3$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m50lambda$initChattingActivity$3$comexampleisactivitieschatChattingActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        String str = ChatShareUtil.MSG_TYPE_NEED_SEND;
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals(ChatShareUtil.MSG_TYPE.MSG_TYPE_IMAGE)) {
            try {
                String str2 = ChatShareUtil.MSG_DATA_NEED_SEND;
                if (IsStringUtil.isEmpty(str2)) {
                    return;
                }
                EMMessage createImageSendMessage = EMMessage.createImageSendMessage(str2, true, this.toConversationId);
                int i = this.chattingType;
                if (i == 3) {
                    createImageSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
                } else if (i == 2) {
                    createImageSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                }
                this.chatFragment.sendChatMessage(createImageSendMessage);
                ChatShareUtil.NEED_SEND_TO_CHAT = false;
                ChatShareUtil.MSG_TYPE_NEED_SEND = "";
                ChatShareUtil.MSG_DATA_NEED_SEND = "";
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (str.equals(ChatShareUtil.MSG_TYPE.MSG_TYPE_FILE)) {
            String str3 = ChatShareUtil.MSG_DATA_NEED_SEND;
            if (IsStringUtil.isEmpty(str3)) {
                return;
            }
            File file = new File(str3);
            if (!file.exists() || !file.isFile() || file.length() <= 0) {
                showToastMsg(R.string.chat_empty_file);
                return;
            }
            upLoadFile(this.schoolIP + ISUrlConstant.CHAT_UPLOAD_FILE_URL_WITH_SCHOOL_IP, file, this.thisSchoolID, this.thisUserID, this.toConversationId);
            ChatShareUtil.NEED_SEND_TO_CHAT = false;
            ChatShareUtil.MSG_TYPE_NEED_SEND = "";
            ChatShareUtil.MSG_DATA_NEED_SEND = "";
        }
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("userId", this.toConversationId);
        bundle.putString("userNick", this.toConversationNick);
        bundle.putString("userImage", this.toChatUserImage);
        bundle.putInt("chatType", this.chattingType);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i != 1191) {
                if (i != 1192) {
                    if (i == 12475) {
                        sendHongbaoCustomMessage(intent);
                    } else if (i != 15647) {
                    } else {
                        new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ChattingActivity.this.m53lambda$onActivityResult$5$comexampleisactivitieschatChattingActivity();
                            }
                        }).start();
                    }
                } else if (intent == null) {
                } else {
                    LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
                    upLoadFileByFavorite(loginInfo.getSchoolIp() + ISUrlConstant.CHAT_UPLOAD_FILE_BY_FAVORITE_URL_WITH_SCHOOL_IP, intent, loginInfo.getSchoolID(), loginInfo.getUserID(), this.toConversationId);
                }
            } else if (intent == null) {
            } else {
                try {
                    String stringExtra = intent.getStringExtra("path");
                    if (!IsStringUtil.isEmpty(stringExtra)) {
                        File file = new File(stringExtra);
                        if (file.exists() && file.isFile() && file.length() > 0) {
                            LoginResultInfoBean loginInfo2 = ((ISApplication) getApplication()).getLoginInfo();
                            upLoadFile(loginInfo2.getSchoolIp() + ISUrlConstant.CHAT_UPLOAD_FILE_URL_WITH_SCHOOL_IP, file, loginInfo2.getSchoolID(), loginInfo2.getUserID(), this.toConversationId);
                        }
                        showToastMsg(R.string.chat_empty_file);
                    }
                } catch (Exception e) {
                    showToastMsg(2131820810);
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onActivityResult$5$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m53lambda$onActivityResult$5$comexampleisactivitieschatChattingActivity() {
        try {
            if (EMClient.getInstance().chatManager().getConversation(this.toConversationId).getType() == EMConversation.EMConversationType.GroupChat) {
                final EMGroup groupFromServer = EMClient.getInstance().groupManager().getGroupFromServer(this.toConversationId);
                runOnUiThread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChattingActivity.this.m52lambda$onActivityResult$4$comexampleisactivitieschatChattingActivity(groupFromServer);
                    }
                });
                setResult(-1);
            }
        } catch (HyphenateException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onActivityResult$4$com-example-is-activities-chat-ChattingActivity  reason: not valid java name */
    public /* synthetic */ void m52lambda$onActivityResult$4$comexampleisactivitieschatChattingActivity(EMGroup eMGroup) {
        this.chatFragment.setTitle(String.valueOf(eMGroup.getGroupName()));
    }

    protected void onDestroy() {
        ChatShareUtil.NEED_SEND_TO_CHAT = false;
        ChatShareUtil.MSG_TYPE_NEED_SEND = "";
        ChatShareUtil.MSG_DATA_NEED_SEND = "";
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void upLoadFile(String str, File file, String str2, String str3, String str4) {
        if (IsStringUtil.isEmpty(str2) || file == null || IsStringUtil.isEmpty(str4)) {
            return;
        }
        if (file.length() > 104857600) {
            showToastMsg(R.string.chat_upload_file_too_big);
            return;
        }
        ProgressDialog progressDialog = new ProgressDialog(this, 3);
        progressDialog.setMessage("loading...");
        progressDialog.show();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KeyValue("uploadfile", file));
        arrayList.add(new KeyValue("sl_id", str2));
        arrayList.add(new KeyValue("userid", str3));
        arrayList.add(new KeyValue("conversationId", str4));
        arrayList.add(new KeyValue("version", AppInfoUtil.getVersionName(this)));
        ISHttpUtils.upload(str, null, arrayList, new AnonymousClass5(file, progressDialog), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.chat.ChattingActivity$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 extends CommonHttpCallback<String> {
        final /* synthetic */ ProgressDialog val$finalProgressDialog;
        final /* synthetic */ File val$mFile;

        public void onCancelled() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass5(File file, ProgressDialog progressDialog) {
            this.val$mFile = file;
            this.val$finalProgressDialog = progressDialog;
        }

        public void onSuccess(String str) {
            ChatFileJsonBean chatFileJsonBean = (ChatFileJsonBean) new Gson().fromJson(str, ChatFileJsonBean.class);
            if (chatFileJsonBean != null && chatFileJsonBean.getResult().equals("success")) {
                final EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
                EMCustomMessageBody eMCustomMessageBody = new EMCustomMessageBody("fileMessage");
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put("customizeMessageType", "fileMessage");
                    hashMap.put("summary", "[文件]");
                    hashMap.put("iconUrl", String.valueOf(chatFileJsonBean.getIconUrl()));
                    hashMap.put("fileUrl", String.valueOf(chatFileJsonBean.getFileUrl()));
                    hashMap.put("fileName", String.valueOf(chatFileJsonBean.getFileName()));
                    hashMap.put("fileType", String.valueOf(chatFileJsonBean.getFileType()));
                    hashMap.put("fileSize", String.valueOf(chatFileJsonBean.getFileSize()));
                    hashMap.put("localPath", String.valueOf(this.val$mFile.getAbsoluteFile()));
                    if (chatFileJsonBean.getNoXHWFileTmpId() != null && chatFileJsonBean.getNoXHWFileTmpId().size() > 0) {
                        hashMap.put("gcf_tmp_id", String.valueOf(chatFileJsonBean.getNoXHWFileTmpId().get(0)));
                    }
                    eMCustomMessageBody.setParams(hashMap);
                    createSendMessage.addBody(eMCustomMessageBody);
                    createSendMessage.setTo(ChattingActivity.this.toConversationId);
                    if (ChattingActivity.this.chattingType != 3) {
                        if (ChattingActivity.this.chattingType == 2) {
                            createSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                        }
                    } else {
                        createSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                final String valueOf = String.valueOf(createSendMessage.getMsgId());
                ChattingActivity.this.chatFragment.sendChatMessage(createSendMessage);
                new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$5$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChattingActivity.AnonymousClass5.this.m58lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$5(valueOf, createSendMessage);
                    }
                }).start();
            } else if (chatFileJsonBean != null && chatFileJsonBean.getResult().equals("error")) {
                ChattingActivity.this.showToastMsg(R.string.register_fail);
            } else {
                ChattingActivity.this.showToastMsg(R.string.chat_send_upload_file_fail);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$0$com-example-is-activities-chat-ChattingActivity$5  reason: not valid java name */
        public /* synthetic */ void m58lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$5(String str, EMMessage eMMessage) {
            for (int i = 0; str.equals(eMMessage.getMsgId()) && i <= 10; i++) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            }
            if (str.equals(eMMessage.getMsgId())) {
                return;
            }
            ChattingActivity.this.bindFileAndMessage(eMMessage);
        }

        public void onFail(String str, String str2) {
            ChattingActivity.this.showToastMsg(str);
        }

        public void onFail(int i, String str) {
            ChattingActivity.this.showToastMsg(i);
        }

        public void onFinish() {
            this.val$finalProgressDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void upLoadFileByFavorite(String str, Intent intent, String str2, String str3, String str4) {
        if (IsStringUtil.isEmpty(str2) || intent == null || IsStringUtil.isEmpty(str4)) {
            return;
        }
        String stringExtra = intent.getStringExtra("fileName");
        String stringExtra2 = intent.getStringExtra("filePath");
        long longExtra = intent.getLongExtra("fileSize", 0L);
        String stringExtra3 = intent.getStringExtra("iconUrl");
        String stringExtra4 = intent.getStringExtra("fileType");
        ProgressDialog progressDialog = new ProgressDialog(this, 3);
        progressDialog.setMessage("loading...");
        progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", str2);
        hashMap.put("userid", str3);
        hashMap.put("conversationId", str4);
        hashMap.put("fileName", stringExtra);
        hashMap.put("fileUrl", stringExtra2);
        hashMap.put("fileType", stringExtra4);
        hashMap.put("fileSize", Long.valueOf(longExtra));
        ISHttpUtils.post(str, null, hashMap, new AnonymousClass6(stringExtra3, stringExtra2, stringExtra, stringExtra4, longExtra, progressDialog), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.chat.ChattingActivity$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 extends CommonHttpCallback<String> {
        final /* synthetic */ String val$fileName;
        final /* synthetic */ long val$fileSize;
        final /* synthetic */ String val$fileType;
        final /* synthetic */ String val$fileUrl;
        final /* synthetic */ ProgressDialog val$finalProgressDialog;
        final /* synthetic */ String val$iconUrl;

        public void onCancelled() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass6(String str, String str2, String str3, String str4, long j, ProgressDialog progressDialog) {
            this.val$iconUrl = str;
            this.val$fileUrl = str2;
            this.val$fileName = str3;
            this.val$fileType = str4;
            this.val$fileSize = j;
            this.val$finalProgressDialog = progressDialog;
        }

        public void onSuccess(String str) {
            ChatFavoriteFileJsonBean chatFavoriteFileJsonBean = (ChatFavoriteFileJsonBean) new Gson().fromJson(str, ChatFavoriteFileJsonBean.class);
            if ("success".equals(chatFavoriteFileJsonBean.getResult())) {
                final EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
                EMCustomMessageBody eMCustomMessageBody = new EMCustomMessageBody("fileMessage");
                try {
                    HashMap hashMap = new HashMap();
                    hashMap.put("customizeMessageType", "fileMessage");
                    hashMap.put("summary", "[文件]");
                    hashMap.put("iconUrl", String.valueOf(this.val$iconUrl));
                    hashMap.put("fileUrl", String.valueOf(this.val$fileUrl));
                    hashMap.put("fileName", String.valueOf(this.val$fileName));
                    hashMap.put("fileType", String.valueOf(this.val$fileType));
                    hashMap.put("fileSize", String.valueOf(FileUtils.formetFileSize(this.val$fileSize)));
                    hashMap.put("gcf_tmp_id", String.valueOf(chatFavoriteFileJsonBean.getGcf_tmp_id()));
                    hashMap.put("localPath", "");
                    eMCustomMessageBody.setParams(hashMap);
                    createSendMessage.addBody(eMCustomMessageBody);
                    createSendMessage.setTo(ChattingActivity.this.toConversationId);
                    if (ChattingActivity.this.chattingType != 3) {
                        if (ChattingActivity.this.chattingType == 2) {
                            createSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                        }
                    } else {
                        createSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                final String valueOf = String.valueOf(createSendMessage.getMsgId());
                ChattingActivity.this.chatFragment.sendChatMessage(createSendMessage);
                new Thread(new Runnable() { // from class: com.example.is.activities.chat.ChattingActivity$6$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChattingActivity.AnonymousClass6.this.m59lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$6(valueOf, createSendMessage);
                    }
                }).start();
                return;
            }
            ChattingActivity.this.showToastMsg(R.string.chat_send_upload_file_fail);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$0$com-example-is-activities-chat-ChattingActivity$6  reason: not valid java name */
        public /* synthetic */ void m59lambda$onSuccess$0$comexampleisactivitieschatChattingActivity$6(String str, EMMessage eMMessage) {
            for (int i = 0; str.equals(eMMessage.getMsgId()) && i <= 10; i++) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            }
            if (str.equals(eMMessage.getMsgId())) {
                return;
            }
            ChattingActivity.this.bindFileAndMessage(eMMessage);
        }

        public void onFail(String str, String str2) {
            ChattingActivity.this.showToastMsg(str);
        }

        public void onFail(int i, String str) {
            ChattingActivity.this.showToastMsg(i);
        }

        public void onFinish() {
            this.val$finalProgressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindFileAndMessage(EMMessage eMMessage) {
        Map params = eMMessage.getBody().getParams();
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.thisSchoolID);
        hashMap.put("gcf_tmp_id", params.get("gcf_tmp_id"));
        hashMap.put(JThirdPlatFormInterface.KEY_MSG_ID, eMMessage.getMsgId());
        ISHttpUtils.post(this.schoolIP + ISUrlConstant.CHAT_SEND_FILE_AND_BIND_MESSAGE_WITH_SCHOOL_IP, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.chat.ChattingActivity.7
            public void onCancelled() {
            }

            public void onFail(int i, String str) {
            }

            public void onFail(String str, String str2) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
            }
        }, new Object[0]);
    }

    private void sendHongbaoCustomMessage(Intent intent) {
        EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
        EMCustomMessageBody eMCustomMessageBody = new EMCustomMessageBody("ISRedpacketMessage");
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("customizeMessageType", "ISRedpacketMessage");
            hashMap.put("redpacketID", String.valueOf(intent.getStringExtra("rp_id")));
            hashMap.put("senderPhoto", String.valueOf(intent.getStringExtra("userphoto")));
            hashMap.put("senderID", String.valueOf(intent.getStringExtra("chatID")));
            hashMap.put("senderName", String.valueOf(intent.getStringExtra("chatName")));
            hashMap.put("greeting", "");
            hashMap.put("summary", "[红包]");
            eMCustomMessageBody.setParams(hashMap);
            createSendMessage.addBody(eMCustomMessageBody);
            createSendMessage.setTo(this.toConversationId);
            int i = this.chattingType;
            if (i == 3) {
                createSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
            } else if (i == 2) {
                createSendMessage.setChatType(EMMessage.ChatType.GroupChat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.chatFragment.sendChatMessage(createSendMessage);
    }

    public void onMessageListInit() {
        EaseChatFragment easeChatFragment = this.chatFragment;
        if (easeChatFragment != null) {
            easeChatFragment.onMessageListInit();
        }
    }

    public int getIsAdmin() {
        return this.isAdmin;
    }

    public void sendChatMessage(EMMessage eMMessage) {
        this.chatFragment.sendChatMessage(eMMessage);
    }

    public static void startChatActivity(Context context) {
        if (context != null) {
            context.startActivity(new Intent(context, ChattingActivity.class));
        }
    }

    public static void startSignChat(Context context, String str, String str2, String str3) {
        if (context != null) {
            Intent intent = new Intent(context, ChattingActivity.class);
            intent.putExtra("userId", str);
            intent.putExtra("userNick", str2);
            intent.putExtra("userImage", str3);
            context.startActivity(intent);
        }
    }

    public static void startGroupChat(Fragment fragment, String str, String str2) {
        if (fragment != null) {
            Intent intent = new Intent(fragment.getContext(), ChattingActivity.class);
            intent.putExtra("userId", str);
            intent.putExtra("userNick", str2);
            intent.putExtra("chatType", 2);
            fragment.startActivityForResult(intent, 23519);
        }
    }
}