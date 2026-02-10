package com.hyphenate;

import com.hyphenate.chat.EMGroupReadAck;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageReactionChange;
import java.util.List;

public interface EMMessageListener {

    /* compiled from: D8$$SyntheticClass */
    /* renamed from: com.hyphenate.EMMessageListener$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onCmdMessageReceived(EMMessageListener _this, List list) {
        }

        public static void $default$onGroupMessageRead(EMMessageListener _this, List list) {
        }

        @Deprecated
        public static void $default$onMessageChanged(EMMessageListener _this, EMMessage eMMessage, Object obj) {
        }

        public static void $default$onMessageDelivered(EMMessageListener _this, List list) {
        }

        public static void $default$onMessageRead(EMMessageListener _this, List list) {
        }

        public static void $default$onMessageRecalled(EMMessageListener _this, List list) {
        }

        public static void $default$onReactionChanged(EMMessageListener _this, List list) {
        }

        public static void $default$onReadAckForGroupMessageUpdated(EMMessageListener _this) {
        }
    }

    void onCmdMessageReceived(List<EMMessage> list);

    void onGroupMessageRead(List<EMGroupReadAck> list);

    @Deprecated
    void onMessageChanged(EMMessage eMMessage, Object obj);

    void onMessageDelivered(List<EMMessage> list);

    void onMessageRead(List<EMMessage> list);

    void onMessageRecalled(List<EMMessage> list);

    void onMessageReceived(List<EMMessage> list);

    void onReactionChanged(List<EMMessageReactionChange> list);

    void onReadAckForGroupMessageUpdated();
}