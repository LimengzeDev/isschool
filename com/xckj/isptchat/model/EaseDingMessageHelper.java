package com.xckj.isptchat.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.LruCache;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.EMGroupReadAck;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class EaseDingMessageHelper {
    static final int CACHE_SIZE_CONVERSATION = 5;
    static final int CACHE_SIZE_MESSAGE = 10;
    static final String KEY_CONVERSATION_ID = "EMConversationID";
    static final String KEY_DING = "EMDingMessage";
    static final String KEY_DING_ACK = "EMDingMessageAck";
    private static String NAME_PREFS = "group-ack-data-prefs";
    private static final String TAG = "EaseDingMessageHelper";
    private static EaseDingMessageHelper instance;
    private SharedPreferences dataPrefs;
    private SharedPreferences.Editor prefsEditor;
    private LruCache<String, LruCache<String, List<String>>> dataCache = new LruCache<String, LruCache<String, List<String>>>(5) { // from class: com.xckj.isptchat.model.EaseDingMessageHelper.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(String str, LruCache<String, List<String>> lruCache) {
            return 1;
        }
    };
    private Map<String, WeakReference<IAckUserUpdateListener>> listenerMap = new HashMap();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IAckUserUpdateListener {
        void onUpdate(List<String> list);
    }

    public static EaseDingMessageHelper get() {
        if (instance == null) {
            synchronized (EaseDingMessageHelper.class) {
                if (instance == null) {
                    instance = new EaseDingMessageHelper(EMClient.getInstance().getContext());
                }
            }
        }
        return instance;
    }

    public void setUserUpdateListener(EMMessage eMMessage, IAckUserUpdateListener iAckUserUpdateListener) {
        if (validateMessage(eMMessage)) {
            String msgId = eMMessage.getMsgId();
            if (iAckUserUpdateListener == null) {
                this.listenerMap.remove(msgId);
            } else {
                this.listenerMap.put(msgId, new WeakReference<>(iAckUserUpdateListener));
            }
        }
    }

    public boolean isDingMessage(EMMessage eMMessage) {
        return eMMessage.isNeedGroupAck();
    }

    public EMMessage createDingMessage(String str, String str2) {
        EMMessage createTxtSendMessage = EMMessage.createTxtSendMessage(str2, str);
        createTxtSendMessage.setIsNeedGroupAck(true);
        return createTxtSendMessage;
    }

    public void sendAckMessage(EMMessage eMMessage) {
        if (!validateMessage(eMMessage) || eMMessage.isAcked() || EMClient.getInstance().getCurrentUser().toUpperCase().equalsIgnoreCase(eMMessage.getFrom().toUpperCase())) {
            return;
        }
        try {
            if (!eMMessage.isNeedGroupAck() || eMMessage.isUnread()) {
                return;
            }
            EMClient.getInstance().chatManager().ackGroupMessageRead(eMMessage.conversationId(), eMMessage.getMsgId(), eMMessage.getBody().getMessage());
            eMMessage.setUnread(false);
            EMLog.i(TAG, "Send the group ack cmd-type message.");
        } catch (Exception e) {
            EMLog.d(TAG, e.getMessage());
        }
    }

    public void fetchGroupReadAck(EMMessage eMMessage) {
        EMClient.getInstance().chatManager().asyncFetchGroupReadAcks(eMMessage.getMsgId(), 20, "", new EMValueCallBack<EMCursorResult<EMGroupReadAck>>() { // from class: com.xckj.isptchat.model.EaseDingMessageHelper.1
            public void onSuccess(EMCursorResult<EMGroupReadAck> eMCursorResult) {
                EMLog.d(EaseDingMessageHelper.TAG, "asyncFetchGroupReadAcks success");
                if (eMCursorResult.getData() != null && ((List) eMCursorResult.getData()).size() > 0) {
                    for (EMGroupReadAck eMGroupReadAck : (List) eMCursorResult.getData()) {
                        EaseDingMessageHelper.this.handleGroupReadAck(eMGroupReadAck);
                    }
                    return;
                }
                EMLog.d(EaseDingMessageHelper.TAG, "no data");
            }

            public void onError(int i, String str) {
                EMLog.d(EaseDingMessageHelper.TAG, "asyncFetchGroupReadAcks fail: " + i);
            }
        });
    }

    public void handleGroupReadAck(EMGroupReadAck eMGroupReadAck) {
        if (eMGroupReadAck == null) {
            return;
        }
        EMLog.d(TAG, "handle group read ack: " + eMGroupReadAck.getMsgId());
        String from = eMGroupReadAck.getFrom();
        String msgId = eMGroupReadAck.getMsgId();
        String conversationId = EMClient.getInstance().chatManager().getMessage(msgId).conversationId();
        LruCache<String, List<String>> lruCache = this.dataCache.get(conversationId);
        if (lruCache == null) {
            lruCache = createCache();
            this.dataCache.put(conversationId, lruCache);
        }
        List<String> list = lruCache.get(msgId);
        if (list == null) {
            list = new ArrayList<>();
            lruCache.put(msgId, list);
        }
        if (!list.contains(from)) {
            list.add(from);
        }
        WeakReference<IAckUserUpdateListener> weakReference = this.listenerMap.get(msgId);
        if (weakReference != null) {
            weakReference.get().onUpdate(list);
        }
        String generateKey = generateKey(conversationId, msgId);
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        this.prefsEditor.putStringSet(generateKey, hashSet).commit();
    }

    public void delete(EMMessage eMMessage) {
        if (validateMessage(eMMessage)) {
            String to = eMMessage.getTo();
            String msgId = eMMessage.getMsgId();
            LruCache<String, List<String>> lruCache = this.dataCache.get(to);
            if (lruCache != null) {
                lruCache.remove(msgId);
            }
            String generateKey = generateKey(to, msgId);
            if (this.dataPrefs.contains(generateKey)) {
                this.prefsEditor.remove(generateKey).commit();
            }
        }
    }

    public void delete(EMConversation eMConversation) {
        if (eMConversation.isGroup()) {
            String conversationId = eMConversation.conversationId();
            this.dataCache.remove(conversationId);
            String generateKey = generateKey(conversationId, "");
            for (String str : this.dataPrefs.getAll().keySet()) {
                if (str.startsWith(generateKey)) {
                    this.prefsEditor.remove(str);
                }
            }
            this.prefsEditor.commit();
        }
    }

    Map<String, WeakReference<IAckUserUpdateListener>> getListenerMap() {
        return this.listenerMap;
    }

    LruCache<String, LruCache<String, List<String>>> getDataCache() {
        return this.dataCache;
    }

    SharedPreferences getDataPrefs() {
        return this.dataPrefs;
    }

    EaseDingMessageHelper(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(NAME_PREFS, 0);
        this.dataPrefs = sharedPreferences;
        this.prefsEditor = sharedPreferences.edit();
    }

    String generateKey(String str, String str2) {
        return str + "|" + str2;
    }

    private boolean validateMessage(EMMessage eMMessage) {
        return eMMessage != null && eMMessage.getChatType() == EMMessage.ChatType.GroupChat && isDingMessage(eMMessage);
    }

    private LruCache<String, List<String>> createCache() {
        return new LruCache<String, List<String>>(10) { // from class: com.xckj.isptchat.model.EaseDingMessageHelper.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String str, List<String> list) {
                return 1;
            }
        };
    }
}