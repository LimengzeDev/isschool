package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAThreadInfo;

public class EMChatThread extends EMBase<EMAThreadInfo> {
    /* JADX WARN: Multi-variable type inference failed */
    public EMChatThread(EMAThreadInfo eMAThreadInfo) {
        this.emaObject = eMAThreadInfo;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String getChatThreadId() {
        return ((EMAThreadInfo) this.emaObject).getThreadId();
    }

    public String getChatThreadName() {
        return ((EMAThreadInfo) this.emaObject).getThreadName();
    }

    public long getCreateAt() {
        return ((EMAThreadInfo) this.emaObject).getCreateAt();
    }

    public EMMessage getLastMessage() {
        if (((EMAThreadInfo) this.emaObject).getLastMessage() == null) {
            return null;
        }
        return new EMMessage(((EMAThreadInfo) this.emaObject).getLastMessage());
    }

    public int getMemberCount() {
        return ((EMAThreadInfo) this.emaObject).getMemberCount();
    }

    public int getMessageCount() {
        return ((EMAThreadInfo) this.emaObject).getMessageCount();
    }

    public String getMessageId() {
        return ((EMAThreadInfo) this.emaObject).getMessageId();
    }

    public String getOwner() {
        return ((EMAThreadInfo) this.emaObject).getOwner();
    }

    public String getParentId() {
        return ((EMAThreadInfo) this.emaObject).getParentId();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        String chatThreadName = getChatThreadName();
        return chatThreadName != null ? chatThreadName : getChatThreadId();
    }
}