package com.hyphenate.chat;

import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.adapter.EMASilentModeItem;

public class EMSilentModeResult extends EMBase<EMASilentModeItem> {
    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeResult(EMASilentModeItem eMASilentModeItem) {
        this.emaObject = eMASilentModeItem;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String getConversationId() {
        return ((EMASilentModeItem) this.emaObject).getConversationId();
    }

    public EMConversation.EMConversationType getConversationType() {
        return EMConversation.EMConversationType.values()[((EMASilentModeItem) this.emaObject).getConversationType()];
    }

    public long getExpireTimestamp() {
        return ((EMASilentModeItem) this.emaObject).getExpireTimestamp();
    }

    public EMPushManager.EMPushRemindType getRemindType() {
        return ((EMASilentModeItem) this.emaObject).getRemindType() != 0 ? EMPushManager.EMPushRemindType.values()[((EMASilentModeItem) this.emaObject).getRemindType() - 1] : EMPushManager.EMPushRemindType.ALL;
    }

    public EMSilentModeTime getSilentModeEndTime() {
        return new EMSilentModeTime(((EMASilentModeItem) this.emaObject).getSilentModeEndTime());
    }

    public EMSilentModeTime getSilentModeStartTime() {
        return new EMSilentModeTime(((EMASilentModeItem) this.emaObject).getSilentModeStartTime());
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isConversationRemindTypeEnabled() {
        return ((EMASilentModeItem) this.emaObject).getRemindType() != 0;
    }
}