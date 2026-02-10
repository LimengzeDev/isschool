package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMessageReaction;
import java.util.List;

public class EMMessageReaction extends EMBase<EMAMessageReaction> {
    /* JADX WARN: Multi-variable type inference failed */
    public EMMessageReaction(EMAMessageReaction eMAMessageReaction) {
        this.emaObject = eMAMessageReaction;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String getReaction() {
        return ((EMAMessageReaction) this.emaObject).reaction();
    }

    public int getUserCount() {
        return ((EMAMessageReaction) this.emaObject).count();
    }

    public List<String> getUserList() {
        return ((EMAMessageReaction) this.emaObject).userList();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isAddedBySelf() {
        return ((EMAMessageReaction) this.emaObject).state();
    }
}