package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAThreadInfo;

public class EMChatThreadEvent extends EMBase<EMAThreadInfo> {
    private EMChatThread chatThread;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum TYPE {
        UNKNOWN,
        CREATE,
        UPDATE,
        DELETE,
        UPDATE_MSG
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMChatThreadEvent(EMAThreadInfo eMAThreadInfo) {
        this.emaObject = eMAThreadInfo;
        this.chatThread = new EMChatThread(eMAThreadInfo);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public EMChatThread getChatThread() {
        return this.chatThread;
    }

    public String getFrom() {
        return ((EMAThreadInfo) this.emaObject).getFrom();
    }

    public TYPE getType() {
        return ((EMAThreadInfo) this.emaObject).getType();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}