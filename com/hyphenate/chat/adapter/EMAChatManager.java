package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.message.EMAMessage;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EMAChatManager extends EMABase {
    private Set<EMAChatManagerListener> listeners = new HashSet();

    /* JADX INFO: Access modifiers changed from: protected */
    public EMAChatManager() {
    }

    protected EMAChatManager(EMAChatManager eMAChatManager) {
        nativeInit(eMAChatManager);
    }

    public void addListener(EMAChatManagerListener eMAChatManagerListener) {
        this.listeners.add(eMAChatManagerListener);
        nativeAddListener(eMAChatManagerListener);
    }

    public void clearListeners() {
        this.listeners.clear();
        nativeClearListeners();
    }

    public EMAConversation conversationWithType(String str, EMAConversation.EMAConversationType eMAConversationType, boolean z, boolean z2) {
        return nativeConversationWithType(str, eMAConversationType.ordinal(), z, z2);
    }

    public EMAError deleteConversationFromServer(String str, EMAConversation.EMAConversationType eMAConversationType, boolean z) {
        return nativeDeleteConversationFromServer(str, eMAConversationType.ordinal(), z);
    }

    public void downloadMessageAttachments(EMAMessage eMAMessage) {
        nativeDownloadMessageAttachments(eMAMessage);
    }

    public void downloadMessageThumbnail(EMAMessage eMAMessage) {
        nativeDownloadMessageThumbnail(eMAMessage);
    }

    public List<EMAConversation> fetchConversationsFromServer(EMAError eMAError) {
        return nativeFetchConversationsFromServer(eMAError);
    }

    public EMCursorResult<EMAGroupReadAck> fetchGroupReadAcks(String str, String str2, EMAError eMAError, int i, String str3) {
        return nativeFetchGroupReadAcks(str, str2, eMAError, i, str3);
    }

    public EMCursorResult<EMAMessage> fetchHistoryMessages(String str, int i, int i2, String str2, EMAConversation.EMASearchDirection eMASearchDirection, EMAError eMAError) {
        return nativeFetchHistoryMessages(str, i, i2, str2, eMASearchDirection.ordinal(), eMAError);
    }

    public List<List<String>> fetchSupportLanguages(EMAError eMAError) {
        return nativeFetchSupportLanguages(eMAError);
    }

    public List<EMAConversation> getConversations() {
        return nativeGetConversations();
    }

    public EMAEncryptProviderInterface getEncryptProvider(boolean z) {
        return nativeGetEncryptProvider(z);
    }

    public EMAMessage getMessage(String str) {
        return nativeGetMessage(str);
    }

    public List<EMAConversation> loadAllConversationsFromDB() {
        return nativeLoadAllConversationsFromDB();
    }

    native void nativeAddListener(EMAChatManagerListener eMAChatManagerListener);

    native void nativeClearListeners();

    native EMAConversation nativeConversationWithType(String str, int i, boolean z, boolean z2);

    native EMAError nativeDeleteConversationFromServer(String str, int i, boolean z);

    native void nativeDownloadMessageAttachments(EMAMessage eMAMessage);

    native void nativeDownloadMessageThumbnail(EMAMessage eMAMessage);

    native List<EMAConversation> nativeFetchConversationsFromServer(EMAError eMAError);

    native EMCursorResult<EMAGroupReadAck> nativeFetchGroupReadAcks(String str, String str2, EMAError eMAError, int i, String str3);

    native EMCursorResult<EMAMessage> nativeFetchHistoryMessages(String str, int i, int i2, String str2, int i3, EMAError eMAError);

    native List<List<String>> nativeFetchSupportLanguages(EMAError eMAError);

    native List<EMAConversation> nativeGetConversations();

    native EMAEncryptProviderInterface nativeGetEncryptProvider(boolean z);

    native EMAMessage nativeGetMessage(String str);

    native void nativeInit(EMAChatManager eMAChatManager);

    native List<EMAConversation> nativeLoadAllConversationsFromDB();

    native void nativeRecallMessage(EMAMessage eMAMessage, EMAError eMAError);

    native void nativeRemoveConversation(String str, boolean z, boolean z2);

    native void nativeRemoveListener(EMAChatManagerListener eMAChatManagerListener);

    native boolean nativeRemoveMessagesBeforeTimestamp(long j);

    native void nativeReportMessage(String str, String str2, String str3, EMAError eMAError);

    native void nativeResendMessage(EMAMessage eMAMessage);

    native List<EMAMessage> nativeSearchMessages(int i, long j, int i2, String str, int i3);

    native List<EMAMessage> nativeSearchMessages(String str, long j, int i, String str2, int i2);

    native void nativeSendMessage(EMAMessage eMAMessage);

    native void nativeSendReadAckForConversation(String str, EMAError eMAError);

    native void nativeSendReadAckForGroupMessage(EMAMessage eMAMessage, String str);

    native void nativeSendReadAckForMessage(EMAMessage eMAMessage);

    native void nativeSetEncryptProvider(EMAEncryptProviderInterface eMAEncryptProviderInterface);

    native EMAMessage nativeTranslateMessage(EMAMessage eMAMessage, List<String> list, EMAError eMAError);

    native boolean nativeUpdateParticipant(String str, String str2);

    native void nativeUploadLog();

    public void recallMessage(EMAMessage eMAMessage, EMAError eMAError) {
        nativeRecallMessage(eMAMessage, eMAError);
    }

    public void removeConversation(String str, boolean z, boolean z2) {
        nativeRemoveConversation(str, z, z2);
    }

    public void removeListener(EMAChatManagerListener eMAChatManagerListener) {
        this.listeners.remove(eMAChatManagerListener);
        nativeRemoveListener(eMAChatManagerListener);
    }

    public boolean removeMessagesBeforeTimestamp(long j) {
        return nativeRemoveMessagesBeforeTimestamp(j);
    }

    public void reportMessage(String str, String str2, String str3, EMAError eMAError) {
        nativeReportMessage(str, str2, str3, eMAError);
    }

    public void resendMessage(EMAMessage eMAMessage) {
        nativeResendMessage(eMAMessage);
    }

    public List<EMAMessage> searchMessages(int i, long j, int i2, String str, EMAConversation.EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(i, j, i2, str, eMASearchDirection.ordinal());
    }

    public List<EMAMessage> searchMessages(String str, long j, int i, String str2, EMAConversation.EMASearchDirection eMASearchDirection) {
        return nativeSearchMessages(str, j, i, str2, eMASearchDirection.ordinal());
    }

    public void sendMessage(EMAMessage eMAMessage) {
        nativeSendMessage(eMAMessage);
    }

    public void sendReadAckForConversation(String str, EMAError eMAError) {
        nativeSendReadAckForConversation(str, eMAError);
    }

    public void sendReadAckForGroupMessage(EMAMessage eMAMessage, String str) {
        nativeSendReadAckForGroupMessage(eMAMessage, str);
    }

    public void sendReadAckForMessage(EMAMessage eMAMessage) {
        nativeSendReadAckForMessage(eMAMessage);
    }

    public void setEncryptProvider(EMAEncryptProviderInterface eMAEncryptProviderInterface) {
        nativeSetEncryptProvider(eMAEncryptProviderInterface);
    }

    public EMAMessage translateMessage(EMAMessage eMAMessage, List<String> list, EMAError eMAError) {
        return nativeTranslateMessage(eMAMessage, list, eMAError);
    }

    public boolean updateParticipant(String str, String str2) {
        return nativeUpdateParticipant(str, str2);
    }

    public void uploadLog() {
        nativeUploadLog();
    }
}