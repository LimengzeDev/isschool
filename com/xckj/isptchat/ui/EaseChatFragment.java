package com.xckj.isptchat.ui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMGroupReadAck;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.PathUtil;
import com.hyphenate.util.VersionUtils;
import com.xckj.base.BaseApplication;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.activities.CameraActivity;
import com.xckj.base.bean.dbbean.DBBlockRoom;
import com.xckj.base.db.ChatBlockRoomDao;
import com.xckj.base.db.DBHelper;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.R;
import com.xckj.isptchat.bean.EaseAtUserBean;
import com.xckj.isptchat.domain.EaseEmojicon;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.model.EaseCompat;
import com.xckj.isptchat.model.EaseDingMessageHelper;
import com.xckj.isptchat.utils.EaseCommonUtils;
import com.xckj.isptchat.utils.EaseSmileUtils;
import com.xckj.isptchat.widget.EaseAlertDialog;
import com.xckj.isptchat.widget.EaseChatExtendMenu;
import com.xckj.isptchat.widget.EaseChatInputMenu;
import com.xckj.isptchat.widget.EaseChatMessageList;
import com.xckj.isptchat.widget.EaseVoiceRecorderView;
import com.xckj.isptchat.widget.chatrow.EaseCustomChatRowProvider;
import com.xiaomi.mipush.sdk.Constants;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EaseChatFragment extends EaseBaseFragment implements EMMessageListener {
    protected static final String ACTION_TYPING_BEGIN = "TypingBegin";
    protected static final String ACTION_TYPING_END = "TypingEnd";
    public static final int ITEM_CUSTOM = 4;
    public static final int ITEM_FILE = 5;
    static final int ITEM_LOCATION = 3;
    static final int ITEM_PICTURE = 2;
    public static final int ITEM_RED_PACKET = 6;
    static final int ITEM_TAKE_PICTURE = 1;
    protected static final int MSG_TYPING_BEGIN = 0;
    protected static final int MSG_TYPING_END = 1;
    protected static final int REQUEST_CODE_CAMERA = 2;
    protected static final int REQUEST_CODE_DING_MSG = 4;
    protected static final int REQUEST_CODE_LOCAL = 3;
    protected static final int REQUEST_CODE_MAP = 1;
    protected static final String TAG = "EaseChatFragment";
    protected static final int TYPING_SHOW_TIME = 5000;
    protected File cameraFile;
    protected EaseChatFragmentHelper chatFragmentHelper;
    protected ChatRoomListener chatRoomListener;
    protected int chatType;
    protected ClipboardManager clipboard;
    protected EMMessage contextMenuMessage;
    protected EMConversation conversation;
    protected MyItemClickListener extendMenuItemClickListener;
    private ExecutorService fetchQueue;
    protected Bundle fragmentArgs;
    protected GroupListener groupListener;
    protected TextView haveNewMessageView;
    protected InputMethodManager inputManager;
    protected EaseChatInputMenu inputMenu;
    protected View inputMenuCover;
    private boolean isMessageListInited;
    protected boolean isloading;
    private View kickedForOfflineLayout;
    protected ListView listView;
    private ChatFileSelectPop menuWindow;
    protected EaseChatMessageList messageList;
    protected SwipeRefreshLayout swipeRefreshLayout;
    protected int titleResId;
    protected String toChatImage;
    protected String toChatNick;
    protected String toChatUsername;
    private boolean turnOnTyping;
    protected String userHeadImg;
    protected String userID;
    protected String userName;
    protected EaseVoiceRecorderView voiceRecorderView;
    protected Handler handler = new Handler();
    protected boolean haveMoreData = true;
    protected int pagesize = 20;
    protected int[] itemStrings = {R.string.attach_picture, R.string.attach_take_pic, R.string.attach_file};
    protected int[] itemdrawables = {R.drawable.ease_chat_image, R.drawable.ease_chat_takepic, R.drawable.ease_chat_item_file};
    protected int[] itemIds = {2, 1, 5};
    protected boolean isRoaming = false;
    private Handler typingHandler = null;
    private ArrayList<EaseAtUserBean> AtUserList = new ArrayList<>();
    protected EMCallBack messageStatusCallback = new EMCallBack() { // from class: com.xckj.isptchat.ui.EaseChatFragment.17
        public void onSuccess() {
            if (EaseChatFragment.this.isMessageListInited) {
                EaseChatFragment.this.messageList.refresh();
            }
        }

        public void onError(final int i, final String str) {
            Log.i("EaseChatRowPresenter", "onError: " + i + ", error: " + str);
            if (EaseChatFragment.this.isMessageListInited) {
                EaseChatFragment.this.messageList.refresh();
            }
            if (EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getActivity().isFinishing()) {
                return;
            }
            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.17.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentActivity activity = EaseChatFragment.this.getActivity();
                    Toast.makeText((Context) activity, (CharSequence) ("onError: " + i + ", error: " + str), 0).show();
                }
            });
        }

        public void onProgress(int i, String str) {
            Log.i(EaseChatFragment.TAG, "onProgress: " + i);
            if (EaseChatFragment.this.isMessageListInited) {
                EaseChatFragment.this.messageList.refresh();
            }
        }
    };
    private View.OnClickListener itemsOnClicks = new View.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.20
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_local_file) {
                if (EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getContext() == null) {
                    return;
                }
                EaseChatFragment.this.menuWindow.dismiss();
                Intent intent = new Intent();
                intent.setAction("com.xckj.fileSelector");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setPackage(EaseChatFragment.this.getContext().getPackageName());
                intent.putExtra("colorAccent", UIUtils.getColor(EaseChatFragment.this.getContext(), R.color.title_bar_color));
                EaseChatFragment.this.getActivity().startActivityForResult(intent, 1191);
            } else if (id == R.id.btn_favorite) {
                if (EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getContext() == null) {
                    return;
                }
                EaseChatFragment.this.menuWindow.dismiss();
                Intent intent2 = new Intent();
                intent2.setAction("com.xckj.fileFavorites");
                intent2.addCategory("android.intent.category.DEFAULT");
                intent2.setPackage(EaseChatFragment.this.getContext().getPackageName());
                EaseChatFragment.this.getActivity().startActivityForResult(intent2, (int) ISMsgConstant.INTENT_PICK_FAVORITES);
            } else if (id == R.id.btn_cancel) {
                EaseChatFragment.this.menuWindow.dismiss();
            }
        }
    };

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseChatFragmentHelper {
        void onAfterSendAtMessage(EMMessage eMMessage, ArrayList<EaseAtUserBean> arrayList);

        void onAvatarClick(EMMessage eMMessage, String str, String str2, String str3);

        void onAvatarLongClick(String str);

        void onDismissLongClickWindow(String str);

        void onEnterToChatDetails(String str);

        void onEnterToUserDetails(String str);

        boolean onExtendMenuItemClick(int i, View view);

        boolean onImageLinkClick(EMMessage eMMessage);

        boolean onMessageBubbleClick(EMMessage eMMessage);

        boolean onMessageBubbleDoubleClick(EMMessage eMMessage);

        void onMessageBubbleLongClick(View view, EMMessage eMMessage);

        EaseCustomChatRowProvider onSetCustomChatRowProvider();

        void onSetMessageAttributes(EMMessage eMMessage);

        void sendDarkRoomMsg(EMMessage eMMessage);

        void sendMsgToIS(EMMessage eMMessage);
    }

    public void onGroupMessageRead(List<EMGroupReadAck> list) {
    }

    public /* synthetic */ void onReactionChanged(List list) {
        EMMessageListener.-CC.$default$onReactionChanged(this, list);
    }

    public void onReadAckForGroupMessageUpdated() {
    }

    protected boolean turnOnTyping() {
        return false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.ease_fragment_chat, viewGroup, false);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, boolean z) {
        this.isRoaming = z;
        return layoutInflater.inflate(R.layout.ease_fragment_chat, viewGroup, false);
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    public void onActivityCreated(Bundle bundle) {
        Bundle arguments = getArguments();
        this.fragmentArgs = arguments;
        this.chatType = arguments.getInt("chatType", 1);
        this.toChatUsername = this.fragmentArgs.getString("userId");
        this.toChatNick = this.fragmentArgs.getString(EaseConstant.EXTRA_CHAT_TO_NICK);
        this.toChatImage = this.fragmentArgs.getString(EaseConstant.EXTRA_CHAT_TO_IMAGE);
        this.titleResId = this.fragmentArgs.getInt(EaseConstant.EXTRA_TITLE_DRAWABLE, 0);
        if (bundle == null) {
            this.userID = this.fragmentArgs.getString(EaseConstant.IS_USER_ID);
            this.userName = this.fragmentArgs.getString(EaseConstant.IS_USER_NAME);
            this.userHeadImg = this.fragmentArgs.getString(EaseConstant.IS_USER_PIC);
        } else {
            this.userID = bundle.getString(EaseConstant.IS_USER_ID);
            this.userName = bundle.getString(EaseConstant.IS_USER_NAME);
            this.userHeadImg = bundle.getString(EaseConstant.IS_USER_PIC);
        }
        this.turnOnTyping = turnOnTyping();
        super.onActivityCreated(bundle);
        setTitleDrawable(this.titleResId);
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    protected void initView() {
        this.voiceRecorderView = (EaseVoiceRecorderView) getView().findViewById(R.id.voice_recorder);
        TextView textView = (TextView) getView().findViewById(R.id.have_new_message);
        this.haveNewMessageView = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EaseChatFragment.this.messageList != null) {
                    EaseChatFragment.this.messageList.refreshSelectLast(EaseChatFragment.this.messageList.getListView().getAdapter().getCount());
                    EaseChatFragment.this.haveNewMessageView.setVisibility(8);
                }
            }
        });
        EaseChatMessageList easeChatMessageList = (EaseChatMessageList) getView().findViewById(R.id.message_list);
        this.messageList = easeChatMessageList;
        if (this.chatType != 1) {
            easeChatMessageList.setShowUserNick(true);
        }
        this.listView = this.messageList.getListView();
        View findViewById = getView().findViewById(R.id.layout_alert_kicked_off);
        this.kickedForOfflineLayout = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EaseChatFragment.this.onChatRoomViewCreation();
            }
        });
        this.extendMenuItemClickListener = new MyItemClickListener();
        this.inputMenu = (EaseChatInputMenu) getView().findViewById(R.id.input_menu);
        registerExtendMenuItem();
        View findViewById2 = getView().findViewById(R.id.cover_input_view);
        this.inputMenuCover = findViewById2;
        findViewById2.setOnTouchListener(new View.OnTouchListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Log.e("cjqlog", "onTouch ");
                return true;
            }
        });
        this.inputMenu.init(null);
        this.inputMenu.setChatInputMenuListener(new EaseChatInputMenu.ChatInputMenuListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.4
            @Override // com.xckj.isptchat.widget.EaseChatInputMenu.ChatInputMenuListener
            public void onTyping(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3) {
                int indexOf;
                if (i3 > 0) {
                    String substring = charSequence2.toString().substring(i, i3 + i);
                    if (EaseChatFragment.this.chatType == 2 && "@".equals(substring)) {
                        Intent intent = new Intent("com.xckj.ChatAtUserActivity");
                        intent.putExtra(ISKeyConstant.MAP_KEY_CHAT_GROUP_ID, EaseChatFragment.this.toChatUsername);
                        intent.putExtra(ISKeyConstant.CHAT_KEY_MSG_AT_POSITION, i);
                        intent.setPackage(EaseChatFragment.this.getContext().getPackageName());
                        EaseChatFragment.this.startActivityForResult(intent, ISKeyConstant.CHAT_INTENT_AT_GROUP_USER);
                    }
                } else if (i2 > 0) {
                    if (EaseConstant.getUTFSpace().equals(charSequence.toString().substring(i, i2 + i)) && (indexOf = charSequence.toString().indexOf("@", i - 15)) >= 0) {
                        EaseChatFragment.this.inputMenu.getEditText().setText(EaseSmileUtils.getSmiledText(EaseChatFragment.this.getContext(), charSequence.toString().substring(0, indexOf) + charSequence.toString().substring(i, charSequence.length())), TextView.BufferType.SPANNABLE);
                        EaseChatFragment.this.inputMenu.getEditText().setSelection(indexOf + 1);
                    }
                }
                EaseChatFragment.this.typingHandler.sendEmptyMessage(0);
            }

            @Override // com.xckj.isptchat.widget.EaseChatInputMenu.ChatInputMenuListener
            public void onSendMessage(String str) {
                EaseChatFragment.this.sendTextMessage(str);
            }

            @Override // com.xckj.isptchat.widget.EaseChatInputMenu.ChatInputMenuListener
            public boolean onPressToSpeakBtnTouch(View view, MotionEvent motionEvent) {
                return EaseChatFragment.this.voiceRecorderView.onPressToSpeakBtnTouch(view, motionEvent, new EaseVoiceRecorderView.EaseVoiceRecorderCallback() { // from class: com.xckj.isptchat.ui.EaseChatFragment.4.1
                    @Override // com.xckj.isptchat.widget.EaseVoiceRecorderView.EaseVoiceRecorderCallback
                    public void onVoiceRecordComplete(String str, int i) {
                        EaseChatFragment.this.sendVoiceMessage(str, i);
                    }
                });
            }

            @Override // com.xckj.isptchat.widget.EaseChatInputMenu.ChatInputMenuListener
            public void onBigExpressionClicked(EaseEmojicon easeEmojicon) {
                EaseChatFragment.this.sendBigExpressionMessage(easeEmojicon.getName(), easeEmojicon.getIdentityCode());
            }
        });
        SwipeRefreshLayout swipeRefreshLayout = this.messageList.getSwipeRefreshLayout();
        this.swipeRefreshLayout = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeResources(new int[]{R.color.holo_blue_bright, R.color.holo_green_light, R.color.holo_orange_light, R.color.holo_red_light});
        this.inputManager = (InputMethodManager) getActivity().getSystemService("input_method");
        this.clipboard = (ClipboardManager) getActivity().getSystemService("clipboard");
        getActivity().getWindow().setSoftInputMode(3);
        if (this.isRoaming) {
            this.fetchQueue = Executors.newSingleThreadExecutor();
        }
        this.typingHandler = new Handler() { // from class: com.xckj.isptchat.ui.EaseChatFragment.5
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (EaseChatFragment.this.turnOnTyping && EaseChatFragment.this.chatType == 1) {
                        if (hasMessages(1)) {
                            removeMessages(1);
                        } else {
                            EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                            EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(EaseChatFragment.ACTION_TYPING_BEGIN);
                            eMCmdMessageBody.deliverOnlineOnly(true);
                            createSendMessage.addBody(eMCmdMessageBody);
                            createSendMessage.setTo(EaseChatFragment.this.toChatUsername);
                            EaseChatFragment.this.sendChatMessage(createSendMessage);
                        }
                        sendEmptyMessageDelayed(1, 5000L);
                    }
                } else if (i == 1) {
                    if (EaseChatFragment.this.turnOnTyping && EaseChatFragment.this.chatType == 1) {
                        removeCallbacksAndMessages(null);
                        EMMessage createSendMessage2 = EMMessage.createSendMessage(EMMessage.Type.CMD);
                        EMCmdMessageBody eMCmdMessageBody2 = new EMCmdMessageBody(EaseChatFragment.ACTION_TYPING_END);
                        eMCmdMessageBody2.deliverOnlineOnly(true);
                        createSendMessage2.addBody(eMCmdMessageBody2);
                        createSendMessage2.setTo(EaseChatFragment.this.toChatUsername);
                        EaseChatFragment.this.sendChatMessage(createSendMessage2);
                    }
                } else {
                    super.handleMessage(message);
                }
            }
        };
    }

    public void sendChatMessage(final EMMessage eMMessage) {
        if (eMMessage == null) {
            return;
        }
        EaseChatFragmentHelper easeChatFragmentHelper = this.chatFragmentHelper;
        if (easeChatFragmentHelper != null) {
            easeChatFragmentHelper.onSetMessageAttributes(eMMessage);
        }
        int i = this.chatType;
        boolean z = true;
        if (i == 2) {
            eMMessage.setChatType(EMMessage.ChatType.GroupChat);
            List list = BaseApplication.getDaoSession(getContext().getApplicationContext()).queryBuilder(DBBlockRoom.class).where(ChatBlockRoomDao.Properties.chatroomid.eq(String.valueOf(this.conversation.conversationId())), ChatBlockRoomDao.Properties.state.eq(0), ChatBlockRoomDao.Properties.userchatid.eq(EMClient.getInstance().getCurrentUser().toUpperCase())).orderAsc(ChatBlockRoomDao.Properties.id).list();
            if (list != null && list.size() > 0) {
                z = false;
            }
        } else if (i == 3) {
            eMMessage.setChatType(EMMessage.ChatType.ChatRoom);
        }
        eMMessage.setAttribute(EaseConstant.IS_USER_ID, this.userID);
        eMMessage.setAttribute(EaseConstant.IS_USER_NAME, this.userName);
        eMMessage.setAttribute(EaseConstant.IS_USER_PIC, this.userHeadImg);
        String messageDigest = EaseCommonUtils.getMessageDigest(eMMessage, getContext());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("em_push_name", "新消息");
            jSONObject.put("em_push_content", this.userName + Constants.COLON_SEPARATOR + messageDigest);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        eMMessage.setAttribute("em_apns_ext", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        try {
            jSONObject2.put("name", "hxMsg");
            jSONArray.put("新消息");
            jSONObject2.put("title_args", jSONArray);
            jSONArray2.put(this.userName + Constants.COLON_SEPARATOR + messageDigest);
            jSONObject2.put("content_args", jSONArray2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        eMMessage.setAttribute("em_push_template", jSONObject2);
        if (EMMessage.ChatType.GroupChat.equals(eMMessage.getChatType()) && this.AtUserList.size() > 0 && EMMessage.Type.TXT.equals(eMMessage.getType())) {
            String message = eMMessage.getBody().getMessage();
            ArrayList<EaseAtUserBean> arrayList = new ArrayList<>();
            Iterator<EaseAtUserBean> it = this.AtUserList.iterator();
            while (it.hasNext()) {
                EaseAtUserBean next = it.next();
                if (message.contains("@" + next.getUserName() + EaseConstant.getUTFSpace())) {
                    arrayList.add(next);
                }
            }
            if (arrayList.size() > 0) {
                StringBuilder sb = new StringBuilder();
                Iterator<EaseAtUserBean> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    sb.append(it2.next().getUserId());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                eMMessage.setAttribute(EaseConstant.IS_AT_USER_LIST, sb.toString());
                EaseChatFragmentHelper easeChatFragmentHelper2 = this.chatFragmentHelper;
                if (easeChatFragmentHelper2 != null) {
                    easeChatFragmentHelper2.onAfterSendAtMessage(eMMessage, arrayList);
                }
            }
        }
        final String valueOf = String.valueOf(eMMessage.getMsgId());
        if (z) {
            EMClient.getInstance().chatManager().sendMessage(eMMessage);
        } else {
            eMMessage.setStatus(EMMessage.Status.SUCCESS);
            EMClient.getInstance().chatManager().saveMessage(eMMessage);
            EaseChatFragmentHelper easeChatFragmentHelper3 = this.chatFragmentHelper;
            if (easeChatFragmentHelper3 != null) {
                easeChatFragmentHelper3.sendDarkRoomMsg(eMMessage);
            }
        }
        if (this.isMessageListInited) {
            EaseChatMessageList easeChatMessageList = this.messageList;
            easeChatMessageList.refreshSelectLast(easeChatMessageList.getListView().getAdapter().getCount());
        }
        new Thread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.6
            @Override // java.lang.Runnable
            public void run() {
                for (int i2 = 0; valueOf.equals(eMMessage.getMsgId()) && i2 <= 10; i2++) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException unused) {
                    }
                }
                if (valueOf.equals(eMMessage.getMsgId())) {
                    return;
                }
                if ((EMMessage.Type.TXT.equals(eMMessage.getType()) || EMMessage.Type.IMAGE.equals(eMMessage.getType())) && EaseChatFragment.this.chatFragmentHelper != null) {
                    EaseChatFragment.this.chatFragmentHelper.sendMsgToIS(eMMessage);
                }
            }
        }).start();
        if (EMMessage.Type.TXT.equals(eMMessage.getType())) {
            this.AtUserList.clear();
        }
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    protected void setUpView() {
        this.titleView.setText(this.toChatUsername);
        if (this.chatType == 1) {
            if (!IsStringUtil.isEmpty(this.toChatNick)) {
                this.titleView.setText(this.toChatNick);
            }
            if (!this.toChatUsername.equals("9999")) {
                this.operationView.setImageResource(R.drawable.ease_to_user_details_normal);
            }
        } else {
            this.operationView.setImageResource(R.drawable.ease_to_group_details_normal);
            if (this.chatType == 2) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(this.toChatUsername);
                if (group != null) {
                    this.titleView.setText(group.getGroupName());
                }
                this.groupListener = new GroupListener();
                EMClient.getInstance().groupManager().addGroupChangeListener(this.groupListener);
            } else {
                this.chatRoomListener = new ChatRoomListener();
                EMClient.getInstance().chatroomManager().addChatRoomChangeListener(this.chatRoomListener);
                onChatRoomViewCreation();
            }
        }
        if (this.chatType != 3) {
            onConversationInit();
            onMessageListInit();
        }
        this.backLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EaseChatFragment.this.onBackPressed();
            }
        });
        this.operationLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EaseChatFragment.this.chatType == 1) {
                    EaseChatFragment.this.toUserDetails();
                } else {
                    EaseChatFragment.this.toGroupDetails();
                }
            }
        });
        setRefreshLayoutListener();
        String string = getArguments().getString("forward_msg_id");
        if (string != null) {
            forwardMessage(string);
        }
        EMClient.getInstance().chatManager().addMessageListener(this);
    }

    public void registerExtendMenuItem() {
        int i = 0;
        while (true) {
            int[] iArr = this.itemStrings;
            if (i >= iArr.length) {
                return;
            }
            this.inputMenu.registerExtendMenuItem(getString(iArr[i]), this.itemdrawables[i], "", this.itemIds[i], this.extendMenuItemClickListener);
            i++;
        }
    }

    public void addExtendMenuItem(String str, int i, String str2, int i2, EaseChatExtendMenu.EaseChatExtendMenuItemClickListener easeChatExtendMenuItemClickListener) {
        this.inputMenu.registerExtendMenuItem(str, i, str2, i2, easeChatExtendMenuItemClickListener);
    }

    protected void onConversationInit() {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.toChatUsername, EaseCommonUtils.getConversationType(this.chatType), true);
        this.conversation = conversation;
        if (this.chatType == 1 && IsStringUtil.isEmpty(conversation.getExtField())) {
            this.conversation.setExtField("{\"to\":\"" + this.toChatUsername + "\",\"toNick\":\"" + this.toChatNick + "\",\"toImg\":\"" + this.toChatImage + "\"}");
        }
        this.conversation.markAllMessagesAsRead();
        if (!this.isRoaming) {
            List allMessages = this.conversation.getAllMessages();
            int size = allMessages != null ? allMessages.size() : 0;
            if (size >= this.conversation.getAllMsgCount() || size >= this.pagesize) {
                return;
            }
            String str = null;
            if (allMessages != null && allMessages.size() > 0) {
                str = ((EMMessage) allMessages.get(0)).getMsgId();
            }
            this.conversation.loadMoreMsgFromDB(str, this.pagesize - size);
            return;
        }
        this.fetchQueue.execute(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMClient.getInstance().chatManager().fetchHistoryMessages(EaseChatFragment.this.toChatUsername, EaseCommonUtils.getConversationType(EaseChatFragment.this.chatType), EaseChatFragment.this.pagesize, "");
                    List allMessages2 = EaseChatFragment.this.conversation.getAllMessages();
                    int size2 = allMessages2 != null ? allMessages2.size() : 0;
                    if (size2 < EaseChatFragment.this.conversation.getAllMsgCount() && size2 < EaseChatFragment.this.pagesize) {
                        String str2 = null;
                        if (allMessages2 != null && allMessages2.size() > 0) {
                            str2 = ((EMMessage) allMessages2.get(0)).getMsgId();
                        }
                        EaseChatFragment.this.conversation.loadMoreMsgFromDB(str2, EaseChatFragment.this.pagesize - size2);
                    }
                    EaseChatFragment.this.messageList.refreshSelectLast(EaseChatFragment.this.messageList.getListView().getAdapter().getCount());
                } catch (HyphenateException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void onMessageListInit() {
        EaseChatMessageList easeChatMessageList = this.messageList;
        String str = this.toChatUsername;
        int i = this.chatType;
        EaseChatFragmentHelper easeChatFragmentHelper = this.chatFragmentHelper;
        easeChatMessageList.init(str, i, easeChatFragmentHelper != null ? easeChatFragmentHelper.onSetCustomChatRowProvider() : null);
        setListItemClickListener();
        setNewMessageToastListener();
        this.messageList.getListView().setOnTouchListener(new View.OnTouchListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.10
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                EaseChatFragment.this.hideKeyboard();
                EaseChatFragment.this.inputMenu.hideExtendMenuContainer();
                return false;
            }
        });
        int unreadMsgCount = this.conversation.getUnreadMsgCount();
        for (int i2 = 0; i2 < unreadMsgCount; i2++) {
            EMMessage item = this.messageList.getItem(i2);
            try {
                EMClient.getInstance().chatManager().ackMessageRead(item.getFrom(), item.getMsgId());
            } catch (HyphenateException e) {
                e.printStackTrace();
            }
        }
        this.isMessageListInited = true;
    }

    protected void setListItemClickListener() {
        this.messageList.setItemClickListener(new EaseChatMessageList.MessageListItemClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.11
            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public void onUserAvatarClick(EMMessage eMMessage, String str, String str2, String str3) {
                if (EaseChatFragment.this.chatFragmentHelper != null) {
                    EaseChatFragment.this.chatFragmentHelper.onAvatarClick(eMMessage, str, str2, str3);
                }
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public boolean onResendClick(final EMMessage eMMessage) {
                EMLog.i(EaseChatFragment.TAG, "onResendClick");
                new EaseAlertDialog(EaseChatFragment.this.getContext(), R.string.resend, R.string.confirm_resend, (Bundle) null, new EaseAlertDialog.AlertDialogUser() { // from class: com.xckj.isptchat.ui.EaseChatFragment.11.1
                    @Override // com.xckj.isptchat.widget.EaseAlertDialog.AlertDialogUser
                    public void onResult(boolean z, Bundle bundle) {
                        if (z) {
                            eMMessage.setStatus(EMMessage.Status.CREATE);
                            EaseChatFragment.this.sendMessage(eMMessage);
                        }
                    }
                }, true).show();
                return true;
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public void onUserAvatarLongClick(String str) {
                if (EaseChatFragment.this.chatFragmentHelper != null) {
                    EaseChatFragment.this.chatFragmentHelper.onAvatarLongClick(str);
                }
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public void onBubbleLongClick(View view, EMMessage eMMessage) {
                EaseChatFragment.this.contextMenuMessage = eMMessage;
                if (EaseChatFragment.this.chatFragmentHelper != null) {
                    EaseChatFragment.this.chatFragmentHelper.onMessageBubbleLongClick(view, eMMessage);
                }
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public boolean onBubbleClick(EMMessage eMMessage) {
                if (EaseChatFragment.this.chatFragmentHelper == null) {
                    return false;
                }
                return EaseChatFragment.this.chatFragmentHelper.onMessageBubbleClick(eMMessage);
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public boolean onBubbleDoubleClick(EMMessage eMMessage) {
                if (EaseChatFragment.this.chatFragmentHelper == null) {
                    return false;
                }
                return EaseChatFragment.this.chatFragmentHelper.onMessageBubbleDoubleClick(eMMessage);
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public void onMessageInProgress(EMMessage eMMessage) {
                eMMessage.setMessageStatusCallback(EaseChatFragment.this.messageStatusCallback);
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public boolean onImageLinkClick(EMMessage eMMessage) {
                if (EaseChatFragment.this.chatFragmentHelper == null) {
                    return false;
                }
                return EaseChatFragment.this.chatFragmentHelper.onImageLinkClick(eMMessage);
            }

            @Override // com.xckj.isptchat.widget.EaseChatMessageList.MessageListItemClickListener
            public void onRefreshSelectLast(int i) {
                if (EaseChatFragment.this.isMessageListInited) {
                    EaseChatFragment.this.messageList.refreshSelectLast(i);
                }
            }
        });
    }

    protected void setNewMessageToastListener() {
        this.messageList.setNewMessageToastListener(new EaseChatMessageList.NewMessageToastListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.12
            @Override // com.xckj.isptchat.widget.EaseChatMessageList.NewMessageToastListener
            public void setVisibility(boolean z) {
                EaseChatFragment.this.haveNewMessageView.setVisibility(z ? 0 : 8);
            }
        });
    }

    public void setRefreshLayoutListener() {
        this.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.13
            public void onRefresh() {
                EaseChatFragment.this.handler.postDelayed(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EaseChatFragment.this.isRoaming) {
                            EaseChatFragment.this.loadMoreRoamingMessages();
                        } else {
                            EaseChatFragment.this.loadMoreLocalMessage();
                        }
                    }
                }, 600L);
            }
        });
    }

    public void loadMoreLocalMessage() {
        if (this.listView.getFirstVisiblePosition() == 0 && !this.isloading && this.haveMoreData) {
            try {
                EMConversation eMConversation = this.conversation;
                List loadMoreMsgFromDB = eMConversation.loadMoreMsgFromDB(eMConversation.getAllMessages().size() == 0 ? "" : ((EMMessage) this.conversation.getAllMessages().get(0)).getMsgId(), this.pagesize);
                if (loadMoreMsgFromDB.size() > 0) {
                    this.messageList.refreshSeekTo(loadMoreMsgFromDB.size() - 1);
                    if (loadMoreMsgFromDB.size() != this.pagesize) {
                        this.haveMoreData = false;
                    }
                } else {
                    this.haveMoreData = false;
                }
                this.isloading = false;
            } catch (Exception unused) {
                this.swipeRefreshLayout.setRefreshing(false);
                return;
            }
        } else {
            Toast.makeText((Context) getActivity(), (CharSequence) getResources().getString(R.string.no_more_messages), 0).show();
        }
        this.swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadMoreRoamingMessages() {
        if (!this.haveMoreData) {
            Toast.makeText((Context) getActivity(), (CharSequence) getResources().getString(R.string.no_more_messages), 0).show();
            this.swipeRefreshLayout.setRefreshing(false);
            return;
        }
        ExecutorService executorService = this.fetchQueue;
        if (executorService != null) {
            executorService.execute(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.14
                @Override // java.lang.Runnable
                public void run() {
                    FragmentActivity activity;
                    Runnable runnable;
                    try {
                        try {
                            List allMessages = EaseChatFragment.this.conversation.getAllMessages();
                            EMClient.getInstance().chatManager().fetchHistoryMessages(EaseChatFragment.this.toChatUsername, EaseCommonUtils.getConversationType(EaseChatFragment.this.chatType), EaseChatFragment.this.pagesize, (allMessages == null || allMessages.size() <= 0) ? "" : ((EMMessage) allMessages.get(0)).getMsgId());
                            activity = EaseChatFragment.this.getActivity();
                        } catch (HyphenateException e) {
                            e.printStackTrace();
                            activity = EaseChatFragment.this.getActivity();
                            if (activity == null) {
                                return;
                            }
                            runnable = new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.14.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    EaseChatFragment.this.loadMoreLocalMessage();
                                }
                            };
                        }
                        if (activity != null) {
                            runnable = new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.14.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    EaseChatFragment.this.loadMoreLocalMessage();
                                }
                            };
                            activity.runOnUiThread(runnable);
                        }
                    } catch (Throwable th) {
                        FragmentActivity activity2 = EaseChatFragment.this.getActivity();
                        if (activity2 != null) {
                            activity2.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.14.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    EaseChatFragment.this.loadMoreLocalMessage();
                                }
                            });
                        }
                        throw th;
                    }
                }
            });
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 2) {
                int intExtra = intent.getIntExtra(ISKeyConstant.CAMERA_TAKE_FILE_TYPE, 0);
                String stringExtra = intent.getStringExtra(ISKeyConstant.CAMERA_TAKE_FILE_PATH);
                String stringExtra2 = intent.getStringExtra(ISKeyConstant.CAMERA_FRAME_PIC_PATH);
                int intExtra2 = intent.getIntExtra(ISKeyConstant.CAMERA_TAKE_FILE_DURATION, 0);
                intent.getLongExtra(ISKeyConstant.CAMERA_TAKE_FILE_SIZE, 0L);
                if (intExtra == 2) {
                    sendVideoMessage(stringExtra, stringExtra2, intExtra2);
                } else {
                    sendImageMessage(stringExtra);
                }
            } else if (i == 3) {
                if (intent == null || (data = intent.getData()) == null) {
                    return;
                }
                if (VersionUtils.isTargetQ(getContext())) {
                    sendImageMessage(data);
                } else {
                    sendPicByUri(data);
                }
            } else if (i == 1) {
                double doubleExtra = intent.getDoubleExtra(ISKeyConstant.KAOQIN_KEY_HTTP_LATITUDE, 0.0d);
                double doubleExtra2 = intent.getDoubleExtra(ISKeyConstant.KAOQIN_KEY_HTTP_LONGITUDE, 0.0d);
                String stringExtra3 = intent.getStringExtra("address");
                if (stringExtra3 != null && !stringExtra3.equals("")) {
                    sendLocationMessage(doubleExtra, doubleExtra2, stringExtra3);
                } else {
                    Toast.makeText((Context) getActivity(), R.string.unable_to_get_loaction, 0).show();
                }
            } else if (i == 4) {
                String stringExtra4 = intent.getStringExtra("msg");
                EMLog.i(TAG, "To send the ding-type msg, content: " + stringExtra4);
                sendMessage(EaseDingMessageHelper.get().createDingMessage(this.toChatUsername, stringExtra4));
            } else if (i == 3517) {
                String stringExtra5 = intent.getStringExtra("userId");
                String stringExtra6 = intent.getStringExtra(EaseConstant.EXTRA_CHAT_TO_NICK);
                int intExtra3 = intent.getIntExtra(ISKeyConstant.CHAT_KEY_MSG_AT_POSITION, -1);
                String obj = this.inputMenu.getEditText().getText().toString();
                if (intExtra3 < 0) {
                    intExtra3 = obj.length() - 1;
                }
                String str = obj.substring(0, intExtra3) + "@" + stringExtra6 + EaseConstant.getUTFSpace() + obj.substring(intExtra3 + 1);
                this.inputMenu.getEditText().setText(EaseSmileUtils.getSmiledText(getContext(), str), TextView.BufferType.SPANNABLE);
                this.inputMenu.getEditText().setSelection(str.lastIndexOf(stringExtra6 + EaseConstant.getUTFSpace()) + stringExtra6.length() + 1);
                this.AtUserList.add(new EaseAtUserBean(stringExtra5, stringExtra6));
            }
        }
    }

    public void onResume() {
        super.onResume();
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
        EaseUI.getInstance().pushActivity(getActivity());
        if (this.chatType == 2) {
            EaseAtMessageHelper.get(getContext()).removeAtMeGroup(this.toChatUsername);
        }
        hideKeyboard();
        EaseChatInputMenu easeChatInputMenu = this.inputMenu;
        if (easeChatInputMenu != null) {
            easeChatInputMenu.hideExtendMenuContainer();
        }
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
        if (this.chatType == 2 && EMClient.getInstance().groupManager().getGroup(this.toChatUsername).isAllMemberMuted()) {
            this.inputMenu.getEditText().setHint(R.string.all_members_mute_now);
            this.inputMenu.getEditText().setCursorVisible(false);
            this.inputMenuCover.setVisibility(0);
            EMClient.getInstance().groupManager().checkIfInGroupWhiteList(this.toChatUsername, new EMValueCallBack<Boolean>() { // from class: com.xckj.isptchat.ui.EaseChatFragment.15
                public void onError(int i, String str) {
                }

                public void onSuccess(final Boolean bool) {
                    if (EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getActivity().isFinishing()) {
                        return;
                    }
                    EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.15.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bool.booleanValue()) {
                                EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.edit_send_message_hint);
                                EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(true);
                                EaseChatFragment.this.inputMenuCover.setVisibility(8);
                                return;
                            }
                            EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.all_members_mute_now);
                            EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(false);
                            EaseChatFragment.this.inputMenuCover.setVisibility(0);
                        }
                    });
                }
            });
            return;
        }
        this.inputMenu.getEditText().setHint(R.string.edit_send_message_hint);
        this.inputMenu.getEditText().setCursorVisible(true);
        this.inputMenuCover.setVisibility(8);
    }

    public void onPause() {
        super.onPause();
        EaseUI.getInstance().popActivity(getActivity());
        this.handler.removeCallbacksAndMessages(null);
        this.typingHandler.sendEmptyMessage(1);
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.groupListener != null) {
            EMClient.getInstance().groupManager().removeGroupChangeListener(this.groupListener);
        }
        if (this.chatRoomListener != null) {
            EMClient.getInstance().chatroomManager().removeChatRoomListener(this.chatRoomListener);
        }
        if (this.chatType == 3) {
            EMClient.getInstance().chatroomManager().leaveChatRoom(this.toChatUsername);
        }
        EMClient.getInstance().chatManager().removeMessageListener(this);
    }

    public void onBackPressed() {
        if (this.inputMenu.onBackPressed()) {
            getActivity().finish();
            if (this.chatType == 2) {
                EaseAtMessageHelper.get(getContext()).removeAtMeGroup(this.toChatUsername);
                EaseAtMessageHelper.get(getContext()).cleanToAtUserList();
            }
            if (this.chatType == 3) {
                EMClient.getInstance().chatroomManager().leaveChatRoom(this.toChatUsername);
            }
        }
    }

    protected void onChatRoomViewCreation() {
        final ProgressDialog show = ProgressDialog.show(getActivity(), "", "Joining......");
        EMClient.getInstance().chatroomManager().joinChatRoom(this.toChatUsername, new EMValueCallBack<EMChatRoom>() { // from class: com.xckj.isptchat.ui.EaseChatFragment.16
            public void onSuccess(final EMChatRoom eMChatRoom) {
                EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EaseChatFragment.this.getActivity().isFinishing() || !EaseChatFragment.this.toChatUsername.equals(eMChatRoom.getId())) {
                            return;
                        }
                        show.dismiss();
                        EMChatRoom chatRoom = EMClient.getInstance().chatroomManager().getChatRoom(EaseChatFragment.this.toChatUsername);
                        if (chatRoom != null) {
                            EaseChatFragment.this.titleView.setText(chatRoom.getName());
                            EMLog.d(EaseChatFragment.TAG, "join room success : " + chatRoom.getName());
                        } else {
                            EaseChatFragment.this.titleView.setText(EaseChatFragment.this.toChatUsername);
                        }
                        EaseChatFragment.this.onConversationInit();
                        EaseChatFragment.this.onMessageListInit();
                        EaseChatFragment.this.kickedForOfflineLayout.setVisibility(8);
                    }
                });
            }

            public void onError(int i, String str) {
                EMLog.d(EaseChatFragment.TAG, "join room failure : " + i);
                EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.16.2
                    @Override // java.lang.Runnable
                    public void run() {
                        show.dismiss();
                    }
                });
                EaseChatFragment.this.getActivity().finish();
            }
        });
    }

    public void onMessageReceived(List<EMMessage> list) {
        String to;
        for (EMMessage eMMessage : list) {
            if (eMMessage.getChatType() == EMMessage.ChatType.GroupChat || eMMessage.getChatType() == EMMessage.ChatType.ChatRoom) {
                to = eMMessage.getTo();
            } else {
                to = eMMessage.getFrom();
            }
            if (to.equals(this.toChatUsername) || eMMessage.getTo().equals(this.toChatUsername) || eMMessage.conversationId().equals(this.toChatUsername)) {
                if (this.messageList.getLastVisiblePosition() >= this.messageList.getListCount()) {
                    EaseChatMessageList easeChatMessageList = this.messageList;
                    easeChatMessageList.refreshSelectLast(easeChatMessageList.getListView().getAdapter().getCount());
                } else {
                    this.messageList.refresh();
                    this.haveNewMessageView.setVisibility(0);
                }
                this.conversation.markMessageAsRead(eMMessage.getMsgId());
            }
        }
    }

    public void onCmdMessageReceived(List<EMMessage> list) {
        for (EMMessage eMMessage : list) {
            EMCmdMessageBody body = eMMessage.getBody();
            boolean z = body instanceof EMCmdMessageBody;
            if (z && "revockMessage".equals(body.action())) {
                String stringAttribute = eMMessage.getStringAttribute("revockMessageId", "");
                eMMessage.getStringAttribute(EaseConstant.IS_USER_NAME, "");
                EMConversation conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId());
                EMMessage message = EMClient.getInstance().chatManager().getMessage(stringAttribute);
                message.setAttribute(EaseConstant.IS_USER_REVOKE, "1");
                conversation.updateMessage(message);
                conversation.markMessageAsRead(stringAttribute);
                if (this.isMessageListInited) {
                    this.messageList.refresh();
                }
                this.chatFragmentHelper.onDismissLongClickWindow(stringAttribute);
            } else if (z && EaseConstant.CmdMessageType.BLOCK_USER.equals(body.action())) {
                try {
                    String stringAttribute2 = eMMessage.getStringAttribute("chatRoomId", "");
                    String stringAttribute3 = eMMessage.getStringAttribute(EaseConstant.IS_BLOCK_ADMIN_ID, "");
                    if (this.conversation.conversationId().equals(stringAttribute2) && getActivity() != null) {
                        DBHelper.getInstance(getActivity()).addBlockRoom(new DBBlockRoom(stringAttribute2, this.userID.toUpperCase(), 0L));
                        DBHelper.getInstance(getActivity()).addBlockRoom(new DBBlockRoom(stringAttribute2, stringAttribute3.toUpperCase(), 1L));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (z && EaseConstant.CmdMessageType.BLOCE_CANCEL.equals(body.action())) {
                try {
                    String stringAttribute4 = eMMessage.getStringAttribute("chatRoomId", "");
                    String stringAttribute5 = eMMessage.getStringAttribute(EaseConstant.IS_BLOCK_ADMIN_ID, "");
                    if (this.conversation.conversationId().equals(stringAttribute4) && getActivity() != null) {
                        for (DBBlockRoom dBBlockRoom : BaseApplication.getDaoSession(getContext()).queryBuilder(DBBlockRoom.class).where(ChatBlockRoomDao.Properties.chatroomid.eq(String.valueOf(this.conversation.conversationId())), ChatBlockRoomDao.Properties.userchatid.eq(this.userID.toUpperCase())).list()) {
                            BaseApplication.getDaoSession(getContext()).delete(dBBlockRoom);
                        }
                        for (DBBlockRoom dBBlockRoom2 : BaseApplication.getDaoSession(getContext()).queryBuilder(DBBlockRoom.class).where(ChatBlockRoomDao.Properties.chatroomid.eq(String.valueOf(this.conversation.conversationId())), ChatBlockRoomDao.Properties.userchatid.eq(stringAttribute5.toUpperCase())).list()) {
                            BaseApplication.getDaoSession(getContext()).delete(dBBlockRoom2);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void onMessageRead(List<EMMessage> list) {
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
    }

    public void onMessageDelivered(List<EMMessage> list) {
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
    }

    public void onMessageRecalled(List<EMMessage> list) {
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
    }

    public void onMessageChanged(EMMessage eMMessage, Object obj) {
        if (this.isMessageListInited) {
            this.messageList.refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class MyItemClickListener implements EaseChatExtendMenu.EaseChatExtendMenuItemClickListener {
        MyItemClickListener() {
        }

        @Override // com.xckj.isptchat.widget.EaseChatExtendMenu.EaseChatExtendMenuItemClickListener
        public void onClick(int i, View view) {
            if (EaseChatFragment.this.chatFragmentHelper == null || !EaseChatFragment.this.chatFragmentHelper.onExtendMenuItemClick(i, view)) {
                if (i == 1) {
                    EaseChatFragment.this.selectPicFromCamera();
                } else if (i == 2) {
                    EaseChatFragment.this.selectPicFromLocal();
                } else if (i != 5 || EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getContext() == null) {
                } else {
                    EaseChatFragment.this.menuWindow = new ChatFileSelectPop(EaseChatFragment.this.getActivity(), EaseChatFragment.this.itemsOnClicks, null, true);
                    EaseChatFragment.this.menuWindow.showAtLocation(EaseChatFragment.this.getActivity().findViewById(R.id.root), 81, 0, 0);
                }
            }
        }
    }

    protected void inputAtUsername(String str, boolean z) {
        if (EMClient.getInstance().getCurrentUser().toUpperCase().equals(str.toUpperCase()) || this.chatType != 2) {
            return;
        }
        EaseAtMessageHelper.get(getContext()).addAtUser(str);
        if (z) {
            EaseChatInputMenu easeChatInputMenu = this.inputMenu;
            easeChatInputMenu.insertText("@" + str + " ");
            return;
        }
        EaseChatInputMenu easeChatInputMenu2 = this.inputMenu;
        easeChatInputMenu2.insertText(str + " ");
    }

    protected void inputAtUsername(String str) {
        inputAtUsername(str, true);
    }

    protected void sendTextMessage(String str) {
        if (EaseAtMessageHelper.get(getContext()).containsAtUsername(str)) {
            sendAtMessage(str);
        } else {
            sendMessage(EMMessage.createTxtSendMessage(str, this.toChatUsername));
        }
    }

    private void sendAtMessage(String str) {
        if (this.chatType != 2) {
            EMLog.e(TAG, "only support group chat message");
            return;
        }
        EMMessage createTxtSendMessage = EMMessage.createTxtSendMessage(str, this.toChatUsername);
        if (EMClient.getInstance().getCurrentUser().toUpperCase().equals(EMClient.getInstance().groupManager().getGroup(this.toChatUsername).getOwner().toUpperCase()) && EaseAtMessageHelper.get(getContext()).containsAtAll(str)) {
            createTxtSendMessage.setAttribute(EaseConstant.MESSAGE_ATTR_AT_MSG, "ALL");
        } else {
            createTxtSendMessage.setAttribute(EaseConstant.MESSAGE_ATTR_AT_MSG, EaseAtMessageHelper.get(getContext()).atListToJsonArray(EaseAtMessageHelper.get(getContext()).getAtMessageUsernames(str)));
        }
        sendMessage(createTxtSendMessage);
    }

    protected void sendBigExpressionMessage(String str, String str2) {
        sendMessage(EaseCommonUtils.createExpressionMessage(this.toChatUsername, str, str2));
    }

    protected void sendVoiceMessage(String str, int i) {
        sendMessage(EMMessage.createVoiceSendMessage(str, i, this.toChatUsername));
    }

    protected void sendImageMessage(String str) {
        sendMessage(EMMessage.createImageSendMessage(str, true, this.toChatUsername));
    }

    protected void sendImageMessage(Uri uri) {
        sendMessage(EMMessage.createImageSendMessage(uri, true, this.toChatUsername));
    }

    protected void sendLocationMessage(double d, double d2, String str) {
        sendMessage(EMMessage.createLocationSendMessage(d, d2, str, this.toChatUsername));
    }

    protected void sendVideoMessage(String str, String str2, int i) {
        EMLog.d("EMClient", "sendVideoMessage 1 thumbPath = " + str2);
        sendMessage(EMMessage.createVideoSendMessage(str, str2, i, this.toChatUsername));
    }

    protected void sendVideoMessage(Uri uri, String str, int i) {
        sendMessage(EMMessage.createVideoSendMessage(uri, str, i, this.toChatUsername));
    }

    protected void sendFileMessage(String str) {
        sendMessage(EMMessage.createFileSendMessage(str, this.toChatUsername));
    }

    protected void sendFileMessage(Uri uri) {
        sendMessage(EMMessage.createFileSendMessage(uri, this.toChatUsername));
    }

    protected void sendMessage(EMMessage eMMessage) {
        if (eMMessage == null) {
            return;
        }
        EaseChatFragmentHelper easeChatFragmentHelper = this.chatFragmentHelper;
        if (easeChatFragmentHelper != null) {
            easeChatFragmentHelper.onSetMessageAttributes(eMMessage);
        }
        int i = this.chatType;
        if (i == 2) {
            eMMessage.setChatType(EMMessage.ChatType.GroupChat);
        } else if (i == 3) {
            eMMessage.setChatType(EMMessage.ChatType.ChatRoom);
        }
        eMMessage.setMessageStatusCallback(this.messageStatusCallback);
        sendChatMessage(eMMessage);
        if (this.isMessageListInited) {
            EaseChatMessageList easeChatMessageList = this.messageList;
            easeChatMessageList.refreshSelectLast(easeChatMessageList.getListView().getAdapter().getCount());
        }
    }

    protected void sendPicByUri(Uri uri) {
        String path = EaseCompat.getPath(getActivity(), uri);
        if (!IsStringUtil.isEmpty(path) && new File(path).exists()) {
            sendImageMessage(path);
        } else {
            sendImageMessage(uri);
        }
    }

    protected void sendFileByUri(Uri uri) {
        if (VersionUtils.isTargetQ(getContext())) {
            sendFileMessage(uri);
            return;
        }
        String path = EaseCompat.getPath(getActivity(), uri);
        EMLog.i(TAG, "sendFileByUri: " + path);
        if (path == null) {
            return;
        }
        if (!new File(path).exists()) {
            Toast.makeText((Context) getActivity(), R.string.File_does_not_exist, 0).show();
        } else {
            sendFileMessage(path);
        }
    }

    protected void selectPicFromCamera() {
        if (getActivity() == null || getActivity().isFinishing() || !isAdded()) {
            return;
        }
        if (ContextCompat.checkSelfPermission(getActivity(), Permission.CAMERA) != 0 || ContextCompat.checkSelfPermission(getActivity(), Permission.WRITE_EXTERNAL_STORAGE) != 0) {
            PermissionDialog.showPermissionDialog((Activity) getActivity(), getString(R.string.permission_no_camera_take_photo), new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.18
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with((Activity) EaseChatFragment.this.getActivity()).permission(Permission.WRITE_EXTERNAL_STORAGE, Permission.CAMERA).onGranted(new Action() { // from class: com.xckj.isptchat.ui.EaseChatFragment.18.2
                        @Override // com.yanzhenjie.permission.Action
                        public void onAction(List<String> list) {
                            if (!EaseCommonUtils.isSdcardExist()) {
                                Toast.makeText((Context) EaseChatFragment.this.getActivity(), R.string.sd_card_does_not_exist, 0).show();
                                return;
                            }
                            EaseChatFragment easeChatFragment = EaseChatFragment.this;
                            File imagePath = PathUtil.getInstance().getImagePath();
                            easeChatFragment.cameraFile = new File(imagePath, EMClient.getInstance().getCurrentUser() + System.currentTimeMillis() + ".mp4");
                            EaseChatFragment.this.cameraFile.getParentFile().mkdirs();
                            CameraActivity.startActivity(EaseChatFragment.this, 1, 2);
                        }
                    }).onDenied(new Action() { // from class: com.xckj.isptchat.ui.EaseChatFragment.18.1
                        @Override // com.yanzhenjie.permission.Action
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission((Activity) EaseChatFragment.this.getActivity(), Permission.WRITE_EXTERNAL_STORAGE, Permission.CAMERA)) {
                                final SettingService permissionSetting = AndPermission.permissionSetting((Activity) EaseChatFragment.this.getActivity());
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(EaseChatFragment.this.getActivity(), R.style.ISDialogTheme);
                                iSAlertDialog2.setTitle(R.string.toast_tishi);
                                iSAlertDialog2.setMessage(EaseChatFragment.this.getString(R.string.permission_no_camera_take_photo));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.18.1.1
                                    @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.ui.EaseChatFragment.18.1.2
                                    @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast((Context) EaseChatFragment.this.getActivity(), R.string.permission_no_camera_take_photo);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else if (!EaseCommonUtils.isSdcardExist()) {
            Toast.makeText((Context) getActivity(), R.string.sd_card_does_not_exist, 0).show();
        } else {
            File imagePath = PathUtil.getInstance().getImagePath();
            File file = new File(imagePath, EMClient.getInstance().getCurrentUser() + System.currentTimeMillis() + ".mp4");
            this.cameraFile = file;
            file.getParentFile().mkdirs();
            CameraActivity.startActivity(this, 1, 2);
        }
    }

    protected void selectPicFromLocal() {
        EaseCompat.openImage(this, 3);
    }

    protected void emptyHistory() {
        new EaseAlertDialog((Context) getActivity(), (String) null, getResources().getString(R.string.Whether_to_empty_all_chats), (Bundle) null, new EaseAlertDialog.AlertDialogUser() { // from class: com.xckj.isptchat.ui.EaseChatFragment.19
            @Override // com.xckj.isptchat.widget.EaseAlertDialog.AlertDialogUser
            public void onResult(boolean z, Bundle bundle) {
                if (z) {
                    if (EaseChatFragment.this.conversation != null) {
                        EaseChatFragment.this.conversation.clearAllMessages();
                    }
                    EaseChatFragment.this.messageList.refresh();
                    EaseChatFragment.this.haveMoreData = true;
                }
            }
        }, true).show();
    }

    protected void toUserDetails() {
        EaseChatFragmentHelper easeChatFragmentHelper;
        if (this.chatType == 1 && (easeChatFragmentHelper = this.chatFragmentHelper) != null) {
            easeChatFragmentHelper.onEnterToUserDetails(this.toChatUsername);
        }
    }

    protected void toGroupDetails() {
        EaseChatFragmentHelper easeChatFragmentHelper;
        int i = this.chatType;
        if (i != 2) {
            if (i != 3 || (easeChatFragmentHelper = this.chatFragmentHelper) == null) {
                return;
            }
            easeChatFragmentHelper.onEnterToChatDetails(this.toChatUsername);
            return;
        }
        EMGroup group = EMClient.getInstance().groupManager().getGroup(this.toChatUsername);
        if (group == null) {
            Toast.makeText((Context) getActivity(), R.string.gorup_not_found, 0).show();
            return;
        }
        EaseChatFragmentHelper easeChatFragmentHelper2 = this.chatFragmentHelper;
        if (easeChatFragmentHelper2 != null) {
            easeChatFragmentHelper2.onEnterToChatDetails(group.getGroupId());
        }
    }

    protected void hideKeyboard() {
        if (getActivity().getWindow().getAttributes().softInputMode == 2 || getActivity().getCurrentFocus() == null) {
            return;
        }
        this.inputManager.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 2);
    }

    protected void forwardMessage(String str) {
        String localUrl;
        EMMessage message = EMClient.getInstance().chatManager().getMessage(str);
        int i = AnonymousClass21.$SwitchMap$com$hyphenate$chat$EMMessage$Type[message.getType().ordinal()];
        if (i != 1) {
            if (i == 2 && (localUrl = message.getBody().getLocalUrl()) != null) {
                if (!new File(localUrl).exists()) {
                    localUrl = message.getBody().thumbnailLocalPath();
                }
                sendImageMessage(localUrl);
            }
        } else if (message.getBooleanAttribute(EaseConstant.MESSAGE_ATTR_IS_BIG_EXPRESSION, false)) {
            sendBigExpressionMessage(message.getBody().getMessage(), message.getStringAttribute(EaseConstant.MESSAGE_ATTR_EXPRESSION_ID, (String) null));
        } else {
            sendTextMessage(message.getBody().getMessage());
        }
        if (message.getChatType() == EMMessage.ChatType.ChatRoom) {
            EMClient.getInstance().chatroomManager().leaveChatRoom(message.getTo());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xckj.isptchat.ui.EaseChatFragment$21  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass21 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$Type;

        static {
            int[] iArr = new int[EMMessage.Type.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$Type = iArr;
            try {
                iArr[EMMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Type[EMMessage.Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class GroupListener extends EaseGroupListener {
        GroupListener() {
        }

        public void onUserRemoved(final String str, String str2) {
            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.GroupListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (EaseChatFragment.this.toChatUsername.equals(str)) {
                        Toast.makeText((Context) EaseChatFragment.this.getActivity(), R.string.you_are_group, 1).show();
                        FragmentActivity activity = EaseChatFragment.this.getActivity();
                        if (activity == null || activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                    }
                }
            });
        }

        public void onGroupDestroyed(final String str, String str2) {
            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.GroupListener.2
                @Override // java.lang.Runnable
                public void run() {
                    if (EaseChatFragment.this.toChatUsername.equals(str)) {
                        Toast.makeText((Context) EaseChatFragment.this.getActivity(), R.string.the_current_group_destroyed, 1).show();
                        FragmentActivity activity = EaseChatFragment.this.getActivity();
                        if (activity == null || activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                    }
                }
            });
        }

        @Override // com.xckj.isptchat.ui.EaseGroupListener
        public void onWhiteListAdded(String str, List<String> list) {
            if (str.equals(EaseChatFragment.this.toChatUsername) && list.contains(EaseChatFragment.this.userID)) {
                EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.edit_send_message_hint);
                EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(true);
                EaseChatFragment.this.inputMenuCover.setVisibility(8);
            }
        }

        @Override // com.xckj.isptchat.ui.EaseGroupListener
        public void onWhiteListRemoved(String str, List<String> list) {
            if (str.equals(EaseChatFragment.this.toChatUsername) && list.contains(EaseChatFragment.this.userID) && EMClient.getInstance().groupManager().getGroup(EaseChatFragment.this.toChatUsername).isAllMemberMuted()) {
                EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.all_members_mute_now);
                EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(false);
                EaseChatFragment.this.inputMenuCover.setVisibility(0);
            }
        }

        @Override // com.xckj.isptchat.ui.EaseGroupListener
        public void onAllMemberMuteStateChanged(String str, boolean z) {
            if (str.equals(EaseChatFragment.this.toChatUsername)) {
                if (z) {
                    EMClient.getInstance().groupManager().checkIfInGroupWhiteList(EaseChatFragment.this.toChatUsername, new EMValueCallBack<Boolean>() { // from class: com.xckj.isptchat.ui.EaseChatFragment.GroupListener.3
                        public void onError(int i, String str2) {
                        }

                        public void onSuccess(final Boolean bool) {
                            if (EaseChatFragment.this.getActivity() == null || EaseChatFragment.this.getActivity().isFinishing()) {
                                return;
                            }
                            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.GroupListener.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (bool.booleanValue()) {
                                        EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.edit_send_message_hint);
                                        EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(true);
                                        EaseChatFragment.this.inputMenuCover.setVisibility(8);
                                        return;
                                    }
                                    EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.all_members_mute_now);
                                    EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(false);
                                    EaseChatFragment.this.inputMenuCover.setVisibility(0);
                                }
                            });
                        }
                    });
                    return;
                }
                EaseChatFragment.this.inputMenu.getEditText().setHint(R.string.edit_send_message_hint);
                EaseChatFragment.this.inputMenu.getEditText().setCursorVisible(true);
                EaseChatFragment.this.inputMenuCover.setVisibility(8);
            }
        }
    }

    public void setTitle(String str) {
        if (this.titleView == null || IsStringUtil.isEmpty(str)) {
            return;
        }
        this.titleView.setText(str);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class ChatRoomListener extends EaseChatRoomListener {
        ChatRoomListener() {
        }

        @Override // com.xckj.isptchat.ui.EaseChatRoomListener
        public void onChatRoomDestroyed(final String str, String str2) {
            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.ChatRoomListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (str.equals(EaseChatFragment.this.toChatUsername)) {
                        Toast.makeText((Context) EaseChatFragment.this.getActivity(), R.string.the_current_chat_room_destroyed, 1).show();
                        FragmentActivity activity = EaseChatFragment.this.getActivity();
                        if (activity == null || activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                    }
                }
            });
        }

        @Override // com.xckj.isptchat.ui.EaseChatRoomListener
        public void onRemovedFromChatRoom(final int i, final String str, String str2, String str3) {
            EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.ChatRoomListener.2
                @Override // java.lang.Runnable
                public void run() {
                    if (str.equals(EaseChatFragment.this.toChatUsername)) {
                        if (i == 0) {
                            Toast.makeText((Context) EaseChatFragment.this.getActivity(), R.string.quiting_the_chat_room, 1).show();
                            FragmentActivity activity = EaseChatFragment.this.getActivity();
                            if (activity == null || activity.isFinishing()) {
                                return;
                            }
                            activity.finish();
                            return;
                        }
                        Toast.makeText((Context) EaseChatFragment.this.getActivity(), (CharSequence) "User be kicked for offline", 0).show();
                        EaseChatFragment.this.kickedForOfflineLayout.setVisibility(0);
                    }
                }
            });
        }

        @Override // com.xckj.isptchat.ui.EaseChatRoomListener
        public void onMemberJoined(String str, final String str2) {
            if (str.equals(EaseChatFragment.this.toChatUsername)) {
                EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.ChatRoomListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        FragmentActivity activity = EaseChatFragment.this.getActivity();
                        Toast.makeText((Context) activity, (CharSequence) ("member join:" + str2), 1).show();
                    }
                });
            }
        }

        @Override // com.xckj.isptchat.ui.EaseChatRoomListener
        public void onMemberExited(String str, String str2, final String str3) {
            if (str.equals(EaseChatFragment.this.toChatUsername)) {
                EaseChatFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.ui.EaseChatFragment.ChatRoomListener.4
                    @Override // java.lang.Runnable
                    public void run() {
                        FragmentActivity activity = EaseChatFragment.this.getActivity();
                        Toast.makeText((Context) activity, (CharSequence) ("member exit:" + str3), 1).show();
                    }
                });
            }
        }
    }

    public void setChatFragmentHelper(EaseChatFragmentHelper easeChatFragmentHelper) {
        this.chatFragmentHelper = easeChatFragmentHelper;
    }
}