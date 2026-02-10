package com.hyphenate.chat;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.api.push.PushException;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.a.a;
import com.hyphenate.chat.adapter.EMAChatManager;
import com.hyphenate.chat.adapter.EMAChatManagerListener;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAGroupReadAck;
import com.hyphenate.chat.adapter.EMAMessageReaction;
import com.hyphenate.chat.adapter.EMAMessageReactionChange;
import com.hyphenate.chat.adapter.EMAReactionManager;
import com.hyphenate.chat.adapter.EMAReactionManagerListener;
import com.hyphenate.chat.adapter.message.EMAFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.notification.core.b;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.ImageUtils;
import com.hyphenate.util.PathUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class EMChatManager {
    private static final String INTERNAL_ACTION_PREFIX = "em_";
    private static final int LIST_SIZE = 512;
    private static final String TAG = "EMChatManager";
    EMAChatManager emaObject;
    EMAReactionManager emaReactionObject;
    EMClient mClient;
    Map<String, EMConversation.MessageCache> caches = new Hashtable();
    private List<EMMessageListener> messageListeners = new CopyOnWriteArrayList();
    private List<EMConversationListener> conversationListeners = Collections.synchronizedList(new ArrayList());
    EMAChatManagerListener chatManagerListenerImpl = new EMAChatManagerListener() { // from class: com.hyphenate.chat.EMChatManager.1
        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
            try {
                EMMessage eMMessage = new EMMessage(eMAMessage);
                for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                    eMMessageListener.onMessageChanged(eMMessage, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageStatusChanged(final EMAMessage eMAMessage, EMAError eMAError) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        EMMessage eMMessage = new EMMessage(eMAMessage);
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onMessageChanged(eMMessage, null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveCmdMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.2
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        EMMessage eMMessage = new EMMessage(eMAMessage);
                        String action = ((EMCmdMessageBody) eMMessage.getBody()).action();
                        if (EMChatManager.this.isAdvanceDebugMessage(action)) {
                            a.a().a(eMMessage, a.EnumC0030a.valueOf(action));
                        } else {
                            arrayList.add(eMMessage);
                        }
                    }
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onCmdMessageReceived(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveHasDeliveredAcks(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.6
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        arrayList.add(new EMMessage(eMAMessage));
                    }
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onMessageDelivered(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveHasReadAcks(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.5
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        arrayList.add(new EMMessage(eMAMessage));
                    }
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onMessageRead(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.1
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList<EMMessage> arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        arrayList.add(new EMMessage(eMAMessage));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (EMMessage eMMessage : arrayList) {
                        EMConversation conversation = EMChatManager.this.getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getFrom(), eMMessage.getChatType()), false);
                        if (conversation == null) {
                            EMLog.d(EMChatManager.TAG, "no conversation");
                        } else {
                            if (eMMessage.getType() != EMMessage.Type.CMD) {
                                conversation.getCache().addMessage(eMMessage);
                            }
                            arrayList2.add(eMMessage);
                        }
                    }
                    if (arrayList2.size() <= 0) {
                        EMLog.d(EMChatManager.TAG, "no remainingMsgs");
                        return;
                    }
                    for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                        try {
                            EMLog.d(EMChatManager.TAG, "onMessageReceived： " + eMMessageListener);
                            eMMessageListener.onMessageReceived(arrayList2);
                        } catch (Exception e) {
                            EMLog.d(EMChatManager.TAG, "onMessageReceived has problem: " + e.getMessage());
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceivePrivateMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.9
                @Override // java.lang.Runnable
                public void run() {
                    EMLog.d(EMChatManager.TAG, "onPrivateMessages");
                    for (EMAMessage eMAMessage : list) {
                        b.a().a(new EMMessage(eMAMessage));
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveReadAckForConversation(final String str, final String str2) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.7
                @Override // java.lang.Runnable
                public void run() {
                    EMConversation conversation;
                    EMLog.d(EMChatManager.TAG, "onReceiveConversationHasReadAcks");
                    synchronized (EMChatManager.this.conversationListeners) {
                        if (!TextUtils.equals(str, EMClient.getInstance().getCurrentUser()) && (conversation = EMClient.getInstance().chatManager().getConversation(str)) != null) {
                            conversation.loadMoreMsgFromDB(null, conversation.getAllMessages().size());
                        }
                        try {
                            for (EMConversationListener eMConversationListener : EMChatManager.this.conversationListeners) {
                                eMConversationListener.onConversationRead(str, str2);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveReadAcksForGroupMessage(final List<EMAGroupReadAck> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.10
                @Override // java.lang.Runnable
                public void run() {
                    EMLog.d(EMChatManager.TAG, "onReceiveReadAcksForGroupMessage");
                    ArrayList arrayList = new ArrayList();
                    for (EMAGroupReadAck eMAGroupReadAck : list) {
                        arrayList.add(new EMGroupReadAck(eMAGroupReadAck));
                    }
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onGroupMessageRead(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveRecallMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.4
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        arrayList.add(new EMMessage(eMAMessage));
                        EMChatManager.this.getConversation(eMAMessage.conversationId()).getCache().removeMessage(eMAMessage.msgId());
                    }
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onMessageRecalled(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onUpdateConversationList(List<EMAConversation> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.8
                @Override // java.lang.Runnable
                public void run() {
                    EMLog.d(EMChatManager.TAG, "onUpdateConversationList");
                    synchronized (EMChatManager.this.conversationListeners) {
                        try {
                            for (EMConversationListener eMConversationListener : EMChatManager.this.conversationListeners) {
                                eMConversationListener.onCoversationUpdate();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onUpdateGroupAcks() {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.11
                @Override // java.lang.Runnable
                public void run() {
                    EMLog.d(EMChatManager.TAG, "onUpdateGroupAcks");
                    try {
                        for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                            eMMessageListener.onReadAckForGroupMessageUpdated();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    };
    EMAReactionManagerListener mReactionManagerListenerImpl = new EMAReactionManagerListener() { // from class: com.hyphenate.chat.EMChatManager.2
        @Override // com.hyphenate.chat.adapter.EMAReactionManagerListener, com.hyphenate.chat.adapter.EMAReactionManagerListenerInterface
        public void onMessageReactionDidChange(final List<EMAMessageReactionChange> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.2.1
                @Override // java.lang.Runnable
                public void run() {
                    EMLog.d(EMChatManager.TAG, "onMessageReactionDidChange");
                    ArrayList arrayList = new ArrayList(list.size());
                    for (EMAMessageReactionChange eMAMessageReactionChange : list) {
                        arrayList.add(new EMMessageReactionChange(eMAMessageReactionChange));
                    }
                    for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                        try {
                            eMMessageListener.onReactionChanged(arrayList);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.hyphenate.chat.EMChatManager$15  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType;
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$ChatType;

        static {
            int[] iArr = new int[EMMessage.ChatType.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$ChatType = iArr;
            try {
                iArr[EMMessage.ChatType.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.GroupChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.ChatRoom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EMConversation.EMConversationType.values().length];
            $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType = iArr2;
            try {
                iArr2[EMConversation.EMConversationType.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.GroupChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.ChatRoom.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.DiscussionGroup.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.HelpDesk.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    protected EMChatManager() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EMChatManager(EMClient eMClient, EMAChatManager eMAChatManager, EMAReactionManager eMAReactionManager) {
        this.mClient = eMClient;
        this.emaObject = eMAChatManager;
        eMAChatManager.addListener(this.chatManagerListenerImpl);
        this.emaReactionObject = eMAReactionManager;
        eMAReactionManager.addListener(this.mReactionManagerListenerImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void checkContentAttachmentExist(EMMessage eMMessage) {
        StringBuilder sb;
        File imagePath;
        List<EMAMessageBody> bodies = ((EMAMessage) eMMessage.emaObject).bodies();
        if (bodies == null || bodies.isEmpty()) {
            return;
        }
        for (EMAMessageBody eMAMessageBody : bodies) {
            int type = eMAMessageBody.type();
            if (type == 1 || type == 2 || type == 4 || type == 5) {
                EMAFileMessageBody eMAFileMessageBody = (EMAFileMessageBody) eMAMessageBody;
                String localUrl = eMAFileMessageBody.getLocalUrl();
                EMLog.d(TAG, "download before check path = " + localUrl);
                if (!EMFileHelper.getInstance().isFileExist(localUrl)) {
                    String displayName = eMAFileMessageBody.displayName();
                    String str = null;
                    int type2 = eMAMessageBody.type();
                    if (type2 == 1) {
                        sb = new StringBuilder();
                        imagePath = PathUtil.getInstance().getImagePath();
                    } else if (type2 == 2) {
                        sb = new StringBuilder();
                        imagePath = PathUtil.getInstance().getVideoPath();
                    } else if (type2 != 4) {
                        if (type2 == 5) {
                            sb = new StringBuilder();
                            imagePath = PathUtil.getInstance().getFilePath();
                        }
                        if (TextUtils.isEmpty(str)) {
                            eMAFileMessageBody.setLocalPath(str);
                            updateMessage(eMMessage);
                            EMLog.d(TAG, "download:create new path , path is " + str);
                        }
                    } else {
                        sb = new StringBuilder();
                        imagePath = PathUtil.getInstance().getVoicePath();
                    }
                    sb.append(imagePath);
                    sb.append(File.separator);
                    sb.append(displayName);
                    str = sb.toString();
                    if (TextUtils.isEmpty(str)) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() != 0) {
            throw new HyphenateException(eMAError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAdvanceDebugMessage(String str) {
        if (str.startsWith(INTERNAL_ACTION_PREFIX)) {
            try {
                a.EnumC0030a.valueOf(str);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageSendCallback(final EMMessage eMMessage, final EMConversation eMConversation, final String str, final String str2) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.setInnerCallback(new EMCallBack() { // from class: com.hyphenate.chat.EMChatManager.4
            @Override // com.hyphenate.EMCallBack
            public void onError(int i, String str3) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i, String str3) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                EMConversation eMConversation2 = eMConversation;
                if (eMConversation2 != null) {
                    eMConversation2.getCache().removeMessage(str);
                    eMConversation.getCache().addMessage(eMMessage);
                }
                if (str2 != null && EMFileHelper.getInstance().isFileExist(str2) && (eMMessage.getBody() instanceof EMImageMessageBody)) {
                    String localUrl = ((EMImageMessageBody) eMMessage.getBody()).getLocalUrl();
                    EMLog.d(EMChatManager.TAG, "origin: + " + str2 + ", scale:" + localUrl);
                    if (localUrl != null && !localUrl.equals(str2)) {
                        boolean deletePrivateFile = EMFileHelper.getInstance().deletePrivateFile(localUrl);
                        EMLog.d(EMChatManager.TAG, "Deleted the scale image file: " + deletePrivateFile + " the scale image file path: " + localUrl);
                    }
                    ((EMImageMessageBody) eMMessage.getBody()).setLocalUrl(str2);
                    EMChatManager.this.updateMessage(eMMessage);
                }
            }
        });
    }

    public void ackConversationRead(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.sendReadAckForConversation(str, eMAError);
        handleError(eMAError);
    }

    public void ackGroupMessageRead(String str, String str2, String str3) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().b().getRequireAck()) {
            EMLog.d(TAG, "chat option reqire ack set to false. skip send out ask msg read");
            return;
        }
        EMAMessage message = this.emaObject.getMessage(str2);
        if (message != null) {
            if (message.isNeedGroupAck()) {
                this.emaObject.sendReadAckForGroupMessage(message, str3);
            } else {
                EMLog.d(TAG, "normal group message, do not ack it");
            }
        }
    }

    public void ackMessageRead(String str, String str2) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().b().getRequireAck()) {
            EMLog.d(TAG, "As the chat option SetRequireAck is set to false, the read receipt is not sent.");
        } else if (TextUtils.isEmpty(str)) {
            EMLog.e(TAG, "The to parameter cannot be null.");
        } else {
            EMAMessage message = this.emaObject.getMessage(str2);
            if (message == null) {
                message = EMAMessage.createReceiveMessage("", EMMessage.self(), null, EMMessage.ChatType.Chat.ordinal());
                message.setMsgId(str2);
                message.setFrom(str);
                message.setConversationId(str);
            }
            this.emaObject.sendReadAckForMessage(message);
        }
    }

    public void addConversationListener(EMConversationListener eMConversationListener) {
        if (this.conversationListeners.contains(eMConversationListener)) {
            return;
        }
        this.conversationListeners.add(eMConversationListener);
    }

    public void addMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            EMLog.d(TAG, "addMessageListener: listener is null");
        } else if (this.messageListeners.contains(eMMessageListener)) {
        } else {
            EMLog.d(TAG, "add message listener: " + eMMessageListener);
            this.messageListeners.add(eMMessageListener);
        }
    }

    public void addReaction(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaReactionObject.addReaction(str, str2, eMAError);
        handleError(eMAError);
    }

    public void asyncAddReaction(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.this.m140lambda$asyncAddReaction$0$comhyphenatechatEMChatManager(str, str2, eMCallBack);
            }
        });
    }

    public void asyncFetchConversationsFromServer(final EMValueCallBack<Map<String, EMConversation>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchConversationsFromServer());
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncFetchGroupReadAcks(final String str, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMGroupReadAck>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchGroupReadAcks(str, i, str2));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncFetchHistoryMessage(final String str, final EMConversation.EMConversationType eMConversationType, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i, str2));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncFetchHistoryMessage(final String str, final EMConversation.EMConversationType eMConversationType, final int i, final String str2, final EMConversation.EMSearchDirection eMSearchDirection, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    eMValueCallBack.onSuccess(EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i, str2, eMSearchDirection));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void asyncGetReactionDetail(final String str, final String str2, final String str3, final int i, final EMValueCallBack<EMCursorResult<EMMessageReaction>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.this.m141lambda$asyncGetReactionDetail$3$comhyphenatechatEMChatManager(eMValueCallBack, str, str2, str3, i);
            }
        });
    }

    public void asyncGetReactionList(final List<String> list, final EMMessage.ChatType chatType, final String str, final EMValueCallBack<Map<String, List<EMMessageReaction>>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.this.m142lambda$asyncGetReactionList$2$comhyphenatechatEMChatManager(eMValueCallBack, list, chatType, str);
            }
        });
    }

    public void asyncRemoveReaction(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.this.m143lambda$asyncRemoveReaction$1$comhyphenatechatEMChatManager(str, str2, eMCallBack);
            }
        });
    }

    public void asyncReportMessage(final String str, final String str2, final String str3, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatManager.this.reportMessage(str, str2, str3);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e) {
                    eMCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public void aysncRecallMessage(final EMMessage eMMessage, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatManager.this.recallMessage(eMMessage);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e) {
                    eMCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public boolean deleteConversation(String str, boolean z) {
        EMConversation conversation = getConversation(str);
        if (conversation == null) {
            return false;
        }
        if (z) {
            conversation.clearAllMessages();
        } else {
            conversation.clear();
        }
        this.emaObject.removeConversation(str, z, conversation.isChatThread());
        return true;
    }

    public void deleteConversationFromServer(final String str, final EMConversation.EMConversationType eMConversationType, final boolean z, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.7
            @Override // java.lang.Runnable
            public void run() {
                EMAConversation.EMAConversationType eMAConversationType = EMAConversation.EMAConversationType.CHAT;
                int i = AnonymousClass15.$SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[eMConversationType.ordinal()];
                if (i == 1) {
                    eMAConversationType = EMAConversation.EMAConversationType.CHAT;
                } else if (i == 2) {
                    eMAConversationType = EMAConversation.EMAConversationType.GROUPCHAT;
                } else if (i == 3) {
                    eMAConversationType = EMAConversation.EMAConversationType.CHATROOM;
                } else if (i == 4) {
                    eMAConversationType = EMAConversation.EMAConversationType.DISCUSSIONGROUP;
                } else if (i == 5) {
                    eMAConversationType = EMAConversation.EMAConversationType.HELPDESK;
                }
                EMAError deleteConversationFromServer = EMChatManager.this.emaObject.deleteConversationFromServer(str, eMAConversationType, z);
                if (deleteConversationFromServer.errCode() == 0) {
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(deleteConversationFromServer.errCode(), deleteConversationFromServer.errMsg());
                }
            }
        });
    }

    public void deleteMessagesBeforeTimestamp(final long j, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.11
            @Override // java.lang.Runnable
            public void run() {
                if (!EMChatManager.this.emaObject.removeMessagesBeforeTimestamp(j)) {
                    eMCallBack.onError(3, "Database operation failed");
                    return;
                }
                for (EMConversation.MessageCache messageCache : EMChatManager.this.caches.values()) {
                    for (EMMessage eMMessage : messageCache.getAllMessages()) {
                        if (eMMessage.getMsgTime() < j) {
                            messageCache.removeMessage(eMMessage.getMsgId());
                        }
                    }
                }
                eMCallBack.onSuccess();
            }
        });
    }

    public void downloadAttachment(EMMessage eMMessage) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.makeCallbackStrong();
        checkContentAttachmentExist(eMMessage);
        this.emaObject.downloadMessageAttachments((EMAMessage) eMMessage.emaObject);
    }

    public void downloadThumbnail(EMMessage eMMessage) {
        eMMessage.makeCallbackStrong();
        this.emaObject.downloadMessageThumbnail((EMAMessage) eMMessage.emaObject);
    }

    public Map<String, EMConversation> fetchConversationsFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMAConversation> fetchConversationsFromServer = this.emaObject.fetchConversationsFromServer(eMAError);
        handleError(eMAError);
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : fetchConversationsFromServer) {
            hashtable.put(eMAConversation.conversationId(), new EMConversation(eMAConversation));
        }
        return hashtable;
    }

    public EMCursorResult<EMGroupReadAck> fetchGroupReadAcks(String str, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMGroupReadAck> eMCursorResult = new EMCursorResult<>();
        EMMessage message = getMessage(str);
        if (message.getChatType() != EMMessage.ChatType.GroupChat || !message.isNeedGroupAck()) {
            EMLog.e(TAG, "not group msg or don't need ack");
            return eMCursorResult;
        }
        EMCursorResult<EMAGroupReadAck> fetchGroupReadAcks = this.emaObject.fetchGroupReadAcks(str, message.conversationId(), eMAError, i, str2);
        handleError(eMAError);
        eMCursorResult.setCursor(fetchGroupReadAcks.getCursor());
        ArrayList arrayList = new ArrayList();
        for (EMAGroupReadAck eMAGroupReadAck : fetchGroupReadAcks.getData()) {
            arrayList.add(new EMGroupReadAck(eMAGroupReadAck));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i, String str2) throws HyphenateException {
        return fetchHistoryMessages(str, eMConversationType, i, str2, EMConversation.EMSearchDirection.UP);
    }

    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i, String str2, EMConversation.EMSearchDirection eMSearchDirection) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessage> fetchHistoryMessages = this.emaObject.fetchHistoryMessages(str, eMConversationType.ordinal(), i, str2, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessage> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(fetchHistoryMessages.getCursor());
        ArrayList arrayList = new ArrayList();
        for (EMAMessage eMAMessage : fetchHistoryMessages.getData()) {
            arrayList.add(new EMMessage(eMAMessage));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public void fetchSupportLanguages(final EMValueCallBack<List<EMLanguage>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ArrayList arrayList = new ArrayList();
                    EMAError eMAError = new EMAError();
                    List<List<String>> fetchSupportLanguages = EMChatManager.this.emaObject.fetchSupportLanguages(eMAError);
                    EMChatManager.this.handleError(eMAError);
                    for (List<String> list : fetchSupportLanguages) {
                        arrayList.add(new EMLanguage(list.get(0), list.get(1), list.get(2)));
                    }
                    eMValueCallBack.onSuccess(arrayList);
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public Map<String, EMConversation> getAllConversations() {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : conversations) {
            hashtable.put(eMAConversation.conversationId(), new EMConversation(eMAConversation));
        }
        return hashtable;
    }

    public EMConversation getConversation(String str) {
        EMAConversation conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHAT, false, false);
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.GROUPCHAT, false, false);
        }
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.GROUPCHAT, false, true);
        }
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHATROOM, false, false);
        }
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHATROOM, false, true);
        }
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.DISCUSSIONGROUP, false, false);
        }
        if (conversationWithType == null) {
            conversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.HELPDESK, false, false);
        }
        if (conversationWithType == null) {
            return null;
        }
        return new EMConversation(conversationWithType);
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType) {
        EMConversation conversation = getConversation(str, eMConversationType, false);
        return conversation == null ? getConversation(str, eMConversationType, false, true) : conversation;
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType, boolean z) {
        EMConversation conversation = getConversation(str, eMConversationType, z, false);
        return conversation == null ? getConversation(str, eMConversationType, z, true) : conversation;
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType, boolean z, boolean z2) {
        EMAConversation.EMAConversationType eMAConversationType = EMAConversation.EMAConversationType.CHAT;
        int i = AnonymousClass15.$SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[eMConversationType.ordinal()];
        if (i == 1) {
            eMAConversationType = EMAConversation.EMAConversationType.CHAT;
        } else if (i == 2) {
            eMAConversationType = EMAConversation.EMAConversationType.GROUPCHAT;
        } else if (i == 3) {
            eMAConversationType = EMAConversation.EMAConversationType.CHATROOM;
        } else if (i == 4) {
            eMAConversationType = EMAConversation.EMAConversationType.DISCUSSIONGROUP;
        } else if (i == 5) {
            eMAConversationType = EMAConversation.EMAConversationType.HELPDESK;
        }
        EMAConversation conversationWithType = this.emaObject.conversationWithType(str, eMAConversationType, z, z2);
        if (conversationWithType == null) {
            return null;
        }
        Log.d(TAG, "convID:" + conversationWithType.conversationId());
        return new EMConversation(conversationWithType);
    }

    public List<EMConversation> getConversationsByType(EMConversation.EMConversationType eMConversationType) {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        ArrayList arrayList = new ArrayList();
        for (EMAConversation eMAConversation : conversations) {
            if (eMConversationType.ordinal() == eMAConversation._getType().ordinal()) {
                arrayList.add(new EMConversation(eMAConversation));
            }
        }
        return arrayList;
    }

    public EMMessage getMessage(String str) {
        synchronized (this.caches) {
            for (EMConversation.MessageCache messageCache : this.caches.values()) {
                EMMessage message = messageCache.getMessage(str);
                if (message != null) {
                    return message;
                }
            }
            EMAMessage message2 = this.emaObject.getMessage(str);
            if (message2 == null) {
                return null;
            }
            return new EMMessage(message2);
        }
    }

    public EMCursorResult<EMMessageReaction> getReactionDetail(String str, String str2, String str3, int i) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessageReaction> reactionDetail = this.emaReactionObject.getReactionDetail(str, str2, str3, i, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessageReaction> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(reactionDetail.getCursor());
        if (reactionDetail.getData() != null) {
            ArrayList arrayList = new ArrayList(reactionDetail.getData().size());
            for (EMAMessageReaction eMAMessageReaction : reactionDetail.getData()) {
                if (eMAMessageReaction != null) {
                    arrayList.add(new EMMessageReaction(eMAMessageReaction));
                }
            }
            eMCursorResult.setData(arrayList);
        }
        return eMCursorResult;
    }

    public Map<String, List<EMMessageReaction>> getReactionList(List<String> list, EMMessage.ChatType chatType, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        String str2 = "chat";
        if (EMMessage.ChatType.Chat != chatType && EMMessage.ChatType.GroupChat == chatType) {
            str2 = "groupchat";
        }
        Map<String, List<EMAMessageReaction>> reactionList = this.emaReactionObject.getReactionList(list, str2, str, eMAError);
        handleError(eMAError);
        HashMap hashMap = new HashMap(reactionList.size());
        if (reactionList.size() > 0) {
            for (Map.Entry<String, List<EMAMessageReaction>> entry : reactionList.entrySet()) {
                ArrayList arrayList = new ArrayList(entry.getValue().size());
                for (EMAMessageReaction eMAMessageReaction : entry.getValue()) {
                    if (eMAMessageReaction != null) {
                        arrayList.add(new EMMessageReaction(eMAMessageReaction));
                    }
                }
                hashMap.put(entry.getKey(), arrayList);
            }
        }
        return hashMap;
    }

    public int getUnreadMessageCount() {
        int i = 0;
        for (EMAConversation eMAConversation : this.emaObject.getConversations()) {
            if (eMAConversation._getType() != EMAConversation.EMAConversationType.CHATROOM) {
                i += eMAConversation.unreadMessagesCount();
            }
        }
        return i;
    }

    public synchronized void importMessages(List<EMMessage> list) {
        ArrayList arrayList = new ArrayList();
        for (EMMessage eMMessage : list) {
            arrayList.add(eMMessage.emaObject);
        }
        EMClient.getInstance().getChatConfigPrivate().c(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$asyncAddReaction$0$com-hyphenate-chat-EMChatManager  reason: not valid java name */
    public /* synthetic */ void m140lambda$asyncAddReaction$0$comhyphenatechatEMChatManager(String str, String str2, EMCallBack eMCallBack) {
        try {
            addReaction(str, str2);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e) {
            EMLog.e(TAG, "asyncAddReaction error code:" + e.getErrorCode() + ",error message:" + e.getDescription());
            if (eMCallBack != null) {
                eMCallBack.onError(e.getErrorCode(), e.getDescription());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$asyncGetReactionDetail$3$com-hyphenate-chat-EMChatManager  reason: not valid java name */
    public /* synthetic */ void m141lambda$asyncGetReactionDetail$3$comhyphenatechatEMChatManager(EMValueCallBack eMValueCallBack, String str, String str2, String str3, int i) {
        if (eMValueCallBack != null) {
            try {
                eMValueCallBack.onSuccess(getReactionDetail(str, str2, str3, i));
            } catch (HyphenateException e) {
                EMLog.e(TAG, "asyncGetReactionDetail error code:" + e.getErrorCode() + ",error message:" + e.getDescription());
                eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$asyncGetReactionList$2$com-hyphenate-chat-EMChatManager  reason: not valid java name */
    public /* synthetic */ void m142lambda$asyncGetReactionList$2$comhyphenatechatEMChatManager(EMValueCallBack eMValueCallBack, List list, EMMessage.ChatType chatType, String str) {
        if (eMValueCallBack != null) {
            try {
                eMValueCallBack.onSuccess(getReactionList(list, chatType, str));
            } catch (HyphenateException e) {
                EMLog.e(TAG, "asyncGetReactionList error code:" + e.getErrorCode() + ",error message:" + e.getDescription());
                eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$asyncRemoveReaction$1$com-hyphenate-chat-EMChatManager  reason: not valid java name */
    public /* synthetic */ void m143lambda$asyncRemoveReaction$1$comhyphenatechatEMChatManager(String str, String str2, EMCallBack eMCallBack) {
        try {
            removeReaction(str, str2);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e) {
            EMLog.e(TAG, "asyncRemoveReaction error code:" + e.getErrorCode() + ",error message:" + e.getDescription());
            if (eMCallBack != null) {
                eMCallBack.onError(e.getErrorCode(), e.getDescription());
            }
        }
    }

    public void loadAllConversations() {
        this.emaObject.loadAllConversationsFromDB();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void loadAllConversationsFromDB() {
        this.emaObject.loadAllConversationsFromDB();
    }

    public void markAllConversationsAsRead() {
        for (EMAConversation eMAConversation : this.emaObject.loadAllConversationsFromDB()) {
            eMAConversation.markAllMessagesAsRead(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onLogout() {
        this.caches.clear();
    }

    public void recallMessage(EMMessage eMMessage) throws HyphenateException {
        EMAError eMAError = new EMAError();
        if (eMMessage == null) {
            throw new HyphenateException(500, "The message was not found");
        }
        this.emaObject.recallMessage((EMAMessage) eMMessage.emaObject, eMAError);
        handleError(eMAError);
        EMConversation conversation = getConversation(eMMessage.getTo(), EMConversation.msgType2ConversationType(eMMessage.getMsgId(), eMMessage.getChatType()), true, eMMessage.isChatThreadMessage());
        if (conversation != null) {
            conversation.getCache().removeMessage(eMMessage.getMsgId());
        }
    }

    public void removeConversationListener(EMConversationListener eMConversationListener) {
        if (eMConversationListener == null) {
            return;
        }
        this.conversationListeners.remove(eMConversationListener);
    }

    public void removeMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            return;
        }
        this.messageListeners.remove(eMMessageListener);
    }

    public void removeReaction(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaReactionObject.removeReaction(str, str2, eMAError);
        handleError(eMAError);
    }

    public void reportMessage(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.reportMessage(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public void saveMessage(EMMessage eMMessage) {
        EMMessage.ChatType chatType = eMMessage.getChatType();
        EMConversation.EMConversationType eMConversationType = EMConversation.EMConversationType.Chat;
        int i = AnonymousClass15.$SwitchMap$com$hyphenate$chat$EMMessage$ChatType[chatType.ordinal()];
        if (i == 1) {
            eMConversationType = EMConversation.EMConversationType.Chat;
        } else if (i == 2) {
            eMConversationType = EMConversation.EMConversationType.GroupChat;
        } else if (i == 3) {
            eMConversationType = EMConversation.EMConversationType.ChatRoom;
        }
        String to = eMMessage.getTo();
        if (eMConversationType == EMConversation.EMConversationType.Chat && eMMessage.direct() == EMMessage.Direct.RECEIVE) {
            to = eMMessage.getFrom();
        }
        if (eMMessage.getType() == EMMessage.Type.CMD) {
            return;
        }
        EMConversation conversation = getConversation(to, eMConversationType, true, eMMessage.isChatThreadMessage());
        if (conversation != null) {
            conversation.insertMessage(eMMessage);
            return;
        }
        EMLog.e(TAG, "Failed to save message because conversation is null, convId: " + to);
    }

    public List<EMMessage> searchMsgFromDB(EMMessage.Type type, long j, int i, String str, EMConversation.EMSearchDirection eMSearchDirection) {
        List<EMAMessage> searchMessages = this.emaObject.searchMessages(type.ordinal(), j, i, str, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = searchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : searchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    public List<EMMessage> searchMsgFromDB(String str, long j, int i, String str2, EMConversation.EMSearchDirection eMSearchDirection) {
        List<EMAMessage> searchMessages = this.emaObject.searchMessages(str, j, i, str2, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = searchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : searchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    public void sendMessage(final EMMessage eMMessage) {
        eMMessage.makeCallbackStrong();
        final EMConversation conversation = getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getTo(), eMMessage.getChatType()), eMMessage.getType() != EMMessage.Type.CMD, eMMessage.isChatThreadMessage());
        if (conversation != null) {
            if (!(conversation.getCache().getMessage(eMMessage.getMsgId()) != null)) {
                long currentTimeMillis = System.currentTimeMillis();
                EMMessage lastMessage = conversation.getLastMessage();
                if (lastMessage != null && currentTimeMillis < lastMessage.getMsgTime()) {
                    currentTimeMillis = lastMessage.getMsgTime();
                }
                eMMessage.setMsgTime(currentTimeMillis + 1);
                conversation.getCache().addMessage(eMMessage);
            }
        }
        this.mClient.executeOnSendQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.3
            @Override // java.lang.Runnable
            public void run() {
                String str = null;
                try {
                    if (EMChatManager.this.mClient.getOptions().getAutoTransferMessageAttachments()) {
                        if (eMMessage.getType() == EMMessage.Type.IMAGE) {
                            eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) eMMessage.getBody();
                            if (eMImageMessageBody == null) {
                                new Object(1, "Message body can not be null", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = r4;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(r2, r3);
                                        }
                                    }
                                };
                                return;
                            }
                            String localUrl = eMImageMessageBody.getLocalUrl();
                            if (TextUtils.isEmpty(eMImageMessageBody.getRemoteUrl()) && !EMFileHelper.getInstance().isFileExist(localUrl)) {
                                new Object(401, "File not exists or can not be read", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = r4;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(r2, r3);
                                        }
                                    }
                                };
                                return;
                            }
                            if (!eMImageMessageBody.isSendOriginalImage() && EMFileHelper.getInstance().isFileExist(localUrl)) {
                                String scaledImageByUri = ImageUtils.getScaledImageByUri(EMChatManager.this.mClient.getContext(), localUrl);
                                if (!TextUtils.equals(scaledImageByUri, localUrl)) {
                                    long fileLength = EMFileHelper.getInstance().getFileLength(localUrl);
                                    long fileLength2 = EMFileHelper.getInstance().getFileLength(scaledImageByUri);
                                    if (fileLength == 0) {
                                        EMLog.d(EMChatManager.TAG, "original image size:" + fileLength);
                                        new Object(401, "original image size is 0", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                            final /* synthetic */ EMMessage val$msg;

                                            {
                                                this.val$msg = r4;
                                                EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                                                if (eMCallbackHolder != null) {
                                                    eMCallbackHolder.onError(r2, r3);
                                                }
                                            }
                                        };
                                        return;
                                    }
                                    EMLog.d(EMChatManager.TAG, "original image size:" + fileLength + " scaled image size:" + fileLength2 + " ratio:" + ((int) (fileLength2 / fileLength)) + "%");
                                    eMImageMessageBody.setLocalUrl(EMFileHelper.getInstance().formatInUri(scaledImageByUri));
                                    eMImageMessageBody.setFileLength(fileLength2);
                                    str = localUrl;
                                    localUrl = scaledImageByUri;
                                }
                                eMImageMessageBody.setFileName(EMFileHelper.getInstance().getFilename(localUrl));
                            }
                            BitmapFactory.Options bitmapOptions = ImageUtils.getBitmapOptions(EMChatManager.this.mClient.getContext(), localUrl);
                            if (bitmapOptions != null) {
                                eMImageMessageBody.setSize(bitmapOptions.outWidth, bitmapOptions.outHeight);
                            }
                        } else if (eMMessage.getType() == EMMessage.Type.VIDEO) {
                            eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                            EMVideoMessageBody eMVideoMessageBody = (EMVideoMessageBody) eMMessage.getBody();
                            if (eMVideoMessageBody == null) {
                                new Object(1, "Message body can not be null", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = r4;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(r2, r3);
                                        }
                                    }
                                };
                                return;
                            }
                            Uri localUri = eMVideoMessageBody.getLocalUri();
                            if (TextUtils.isEmpty(eMVideoMessageBody.getRemoteUrl()) && !EMFileHelper.getInstance().isFileExist(localUri)) {
                                new Object(401, "File not exists or can not be read", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = r4;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(r2, r3);
                                        }
                                    }
                                };
                                return;
                            }
                            String filePath = EMFileHelper.getInstance().getFilePath(eMVideoMessageBody.getLocalThumbUri());
                            if (!TextUtils.isEmpty(filePath)) {
                                BitmapFactory.Options bitmapOptions2 = ImageUtils.getBitmapOptions(filePath);
                                eMVideoMessageBody.setThumbnailSize(bitmapOptions2.outWidth, bitmapOptions2.outHeight);
                            }
                        }
                    }
                    EMChatManager.this.setMessageSendCallback(eMMessage, conversation, eMMessage.getMsgId(), str);
                    EMChatManager.this.emaObject.sendMessage((EMAMessage) eMMessage.emaObject);
                } catch (Exception e) {
                    e.printStackTrace();
                    new Object(1, PushException.EXCEPTION_SEND_FAILED, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                        final /* synthetic */ EMMessage val$msg;

                        {
                            this.val$msg = r4;
                            EMMessage.EMCallbackHolder eMCallbackHolder = r4.messageStatusCallBack;
                            if (eMCallbackHolder != null) {
                                eMCallbackHolder.onError(r2, r3);
                            }
                        }
                    };
                }
            }
        });
    }

    public void setVoiceMessageListened(EMMessage eMMessage) {
        eMMessage.setListened(true);
        updateMessage(eMMessage);
    }

    public void translateMessage(final EMMessage eMMessage, final List<String> list, final EMValueCallBack<EMMessage> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMAError eMAError = new EMAError();
                    EMAMessage translateMessage = EMChatManager.this.emaObject.translateMessage((EMAMessage) eMMessage.emaObject, list, eMAError);
                    EMChatManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMMessage(translateMessage));
                } catch (HyphenateException e) {
                    eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
                }
            }
        });
    }

    public boolean updateMessage(EMMessage eMMessage) {
        String from = eMMessage.direct() == EMMessage.Direct.RECEIVE ? eMMessage.getFrom() : eMMessage.getTo();
        if (eMMessage.getType() == EMMessage.Type.CMD) {
            return false;
        }
        return getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(from, eMMessage.getChatType()), true, eMMessage.isChatThreadMessage()).updateMessage(eMMessage);
    }

    public boolean updateParticipant(String str, String str2) {
        return this.emaObject.updateParticipant(str, str2);
    }
}