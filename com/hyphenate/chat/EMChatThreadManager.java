package com.hyphenate.chat;

import com.hyphenate.EMCallBack;
import com.hyphenate.EMChatThreadChangeListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMChatThreadEvent;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAThreadInfo;
import com.hyphenate.chat.adapter.EMAThreadManager;
import com.hyphenate.chat.adapter.EMAThreadManagerListener;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.HanziToPinyin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EMChatThreadManager {
    private static String TAG = "EMChatThreadManager";
    EMAThreadManager emaObject;
    EMClient mClient;
    private EMAThreadManagerListener listenerImpl = new EMAThreadManagerListener() { // from class: com.hyphenate.chat.EMChatThreadManager.12
        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i) {
            synchronized (EMChatThreadManager.this.threadChangeListeners) {
                for (EMChatThreadChangeListener eMChatThreadChangeListener : EMChatThreadManager.this.threadChangeListeners) {
                    try {
                        if (i == EMAThreadInfo.LeaveReason.BE_KICKED.ordinal()) {
                            eMChatThreadChangeListener.onChatThreadUserRemoved(new EMChatThreadEvent(eMAThreadInfo));
                        } else {
                            eMChatThreadChangeListener.onChatThreadDestroyed(new EMChatThreadEvent(eMAThreadInfo));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onMemberExited(EMAThreadInfo eMAThreadInfo) {
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onMemberJoined(EMAThreadInfo eMAThreadInfo) {
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo) {
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo) {
            synchronized (EMChatThreadManager.this.threadChangeListeners) {
                for (EMChatThreadChangeListener eMChatThreadChangeListener : EMChatThreadManager.this.threadChangeListeners) {
                    try {
                        int i = AnonymousClass13.$SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[eMAThreadInfo.getType().ordinal()];
                        if (i == 1) {
                            eMChatThreadChangeListener.onChatThreadCreated(new EMChatThreadEvent(eMAThreadInfo));
                        } else if (i == 2 || i == 3) {
                            eMChatThreadChangeListener.onChatThreadUpdated(new EMChatThreadEvent(eMAThreadInfo));
                        } else if (i == 4) {
                            eMChatThreadChangeListener.onChatThreadDestroyed(new EMChatThreadEvent(eMAThreadInfo));
                        }
                    } catch (Exception e) {
                        EMLog.e(EMChatThreadManager.TAG, e.getMessage());
                    }
                }
            }
        }
    };
    List<EMChatThreadChangeListener> threadChangeListeners = Collections.synchronizedList(new ArrayList());

    /* renamed from: com.hyphenate.chat.EMChatThreadManager$13  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE;

        static {
            int[] iArr = new int[EMChatThreadEvent.TYPE.values().length];
            $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE = iArr;
            try {
                iArr[EMChatThreadEvent.TYPE.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.UPDATE_MSG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EMChatThreadManager(EMClient eMClient, EMAThreadManager eMAThreadManager) {
        this.emaObject = eMAThreadManager;
        this.mClient = eMClient;
        this.emaObject.addListener(this.listenerImpl);
        EMClient.getInstance().chatManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread createChatThread(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo createThread = this.emaObject.createThread(str, str2, str3, eMAError);
        handleError(eMAError);
        return new EMChatThread(createThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.destroyThread(str, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread getChatThreadFromServer(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo threadFromServer = this.emaObject.getThreadFromServer(str, eMAError);
        handleError(eMAError);
        return new EMChatThread(threadFromServer);
    }

    private Map<String, EMMessage> getChatThreadLatestMessage(List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        Map<String, EMAMessage> threadsLatestMessage = this.emaObject.getThreadsLatestMessage(list, eMAError);
        handleError(eMAError);
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, EMAMessage> entry : threadsLatestMessage.entrySet()) {
            hashMap.put(entry.getKey(), new EMMessage(entry.getValue()));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<String> getChatThreadMembers(String str, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<String> fetchThreadMembers = this.emaObject.fetchThreadMembers(str, i, str2, eMAError);
        handleError(eMAError);
        return fetchThreadMembers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getChatThreadsFromServer(String str, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> threadsFromServer = this.emaObject.getThreadsFromServer(str, i, str2, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List data = threadsFromServer.getData();
        for (int i2 = 0; i2 < data.size(); i2++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) data.get(i2)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(threadsFromServer.getCursor());
        return eMCursorResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getJoinedChatThreadsFromServer(int i, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> joinedThreadsFromServer = this.emaObject.getJoinedThreadsFromServer(i, str, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List data = joinedThreadsFromServer.getData();
        for (int i2 = 0; i2 < data.size(); i2++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) data.get(i2)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(joinedThreadsFromServer.getCursor());
        return eMCursorResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getJoinedChatThreadsFromServer(String str, int i, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> joinedThreadsFromServer = this.emaObject.getJoinedThreadsFromServer(str, i, str2, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List data = joinedThreadsFromServer.getData();
        for (int i2 = 0; i2 < data.size(); i2++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) data.get(i2)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(joinedThreadsFromServer.getCursor());
        return eMCursorResult;
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() != 0) {
            throw new HyphenateException(eMAError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread joinChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo joinThread = this.emaObject.joinThread(str, eMAError);
        handleError(eMAError);
        return new EMChatThread(joinThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void leaveChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.leaveThread(str, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMemberFromChatThread(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.removeMemberFromThread(str, str2, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateChatThreadName(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.updateChatThreadName(str, str2, eMAError);
        handleError(eMAError);
    }

    public void addChatThreadChangeListener(EMChatThreadChangeListener eMChatThreadChangeListener) {
        if (eMChatThreadChangeListener == null || this.threadChangeListeners.contains(eMChatThreadChangeListener)) {
            return;
        }
        this.threadChangeListeners.add(eMChatThreadChangeListener);
    }

    public void createChatThread(final String str, final String str2, final String str3, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThread createChatThread = EMChatThreadManager.this.createChatThread(str, str2, str3);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(createChatThread);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str4 = EMChatThreadManager.TAG;
                    EMLog.e(str4, "createChatThread error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void destroyChatThread(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThreadManager.this.destroyChatThread(str);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str2 = EMChatThreadManager.TAG;
                    EMLog.e(str2, "destroyChatThread error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void getChatThreadFromServer(final String str, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThread chatThreadFromServer = EMChatThreadManager.this.getChatThreadFromServer(str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadFromServer);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str2 = EMChatThreadManager.TAG;
                    EMLog.e(str2, "getChatThreadFromServer error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void getChatThreadLatestMessage(final List<String> list, final EMValueCallBack<Map<String, EMMessage>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EMChatThreadManager.this.m144lambda$getChatThreadLatestMessage$0$comhyphenatechatEMChatThreadManager(list, eMValueCallBack);
            }
        });
    }

    public void getChatThreadMembers(final String str, final int i, final String str2, final EMValueCallBack<EMCursorResult<String>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMCursorResult chatThreadMembers = EMChatThreadManager.this.getChatThreadMembers(str, i, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadMembers);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str3 = EMChatThreadManager.TAG;
                    EMLog.e(str3, "getThreadMembers error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void getChatThreadsFromServer(final String str, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMCursorResult chatThreadsFromServer = EMChatThreadManager.this.getChatThreadsFromServer(str, i, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadsFromServer);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str3 = EMChatThreadManager.TAG;
                    EMLog.e(str3, "getThreadsFromServer error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void getJoinedChatThreadsFromServer(final int i, final String str, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMCursorResult joinedChatThreadsFromServer = EMChatThreadManager.this.getJoinedChatThreadsFromServer(i, str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(joinedChatThreadsFromServer);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str2 = EMChatThreadManager.TAG;
                    EMLog.e(str2, "getJoinedThreadsFromServer error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void getJoinedChatThreadsFromServer(final String str, final int i, final String str2, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMCursorResult joinedChatThreadsFromServer = EMChatThreadManager.this.getJoinedChatThreadsFromServer(str, i, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(joinedChatThreadsFromServer);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str3 = EMChatThreadManager.TAG;
                    EMLog.e(str3, "getJoinedThreadsFromServer error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void joinChatThread(final String str, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThread joinChatThread = EMChatThreadManager.this.joinChatThread(str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(joinChatThread);
                    }
                } catch (HyphenateException e) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str2 = EMChatThreadManager.TAG;
                    EMLog.e(str2, "joinChatThread error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getChatThreadLatestMessage$0$com-hyphenate-chat-EMChatThreadManager  reason: not valid java name */
    public /* synthetic */ void m144lambda$getChatThreadLatestMessage$0$comhyphenatechatEMChatThreadManager(List list, EMValueCallBack eMValueCallBack) {
        try {
            Map<String, EMMessage> chatThreadLatestMessage = getChatThreadLatestMessage(list);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(chatThreadLatestMessage);
            }
        } catch (HyphenateException e) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e.getErrorCode(), e.getDescription());
            }
        }
    }

    public void leaveChatThread(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThreadManager.this.leaveChatThread(str);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str2 = EMChatThreadManager.TAG;
                    EMLog.e(str2, "leaveChatThread error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void removeChatThreadChangeListener(EMChatThreadChangeListener eMChatThreadChangeListener) {
        if (eMChatThreadChangeListener == null || !this.threadChangeListeners.contains(eMChatThreadChangeListener)) {
            return;
        }
        this.threadChangeListeners.remove(eMChatThreadChangeListener);
    }

    public void removeMemberFromChatThread(final String str, final String str2, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThreadManager.this.removeMemberFromChatThread(str, str2);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str3 = EMChatThreadManager.TAG;
                    EMLog.e(str3, "removeMemberFromThread error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }

    public void updateChatThreadName(final String str, final String str2, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EMChatThreadManager.this.updateChatThreadName(str, str2);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e.getErrorCode(), e.getDescription());
                        return;
                    }
                    String str3 = EMChatThreadManager.TAG;
                    EMLog.e(str3, "changeChatThreadName error: " + e.getErrorCode() + HanziToPinyin.Token.SEPARATOR + e.getDescription());
                }
            }
        });
    }
}