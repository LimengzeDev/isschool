package com.xckj.isptchat;

import java.io.UnsupportedEncodingException;

public class EaseConstant {
    public static final String ACTION_UPDATE_UNREAD = "action.update.unread";
    public static final int CHATTYPE_CHATROOM = 3;
    public static final int CHATTYPE_GROUP = 2;
    public static final int CHATTYPE_SINGLE = 1;
    public static final String EXTRA_CHAT_TO_IMAGE = "userImage";
    public static final String EXTRA_CHAT_TO_NICK = "userNick";
    public static final String EXTRA_CHAT_TYPE = "chatType";
    public static final String EXTRA_TITLE_DRAWABLE = "titleDrawable";
    public static final String EXTRA_USER_ID = "userId";
    public static final String IS_AT_USER_LIST = "ChatATUserList";
    public static final String IS_BLOCK_ADMIN_ID = "adminId";
    public static final String IS_BLOCK_CHAT_ROOM_ID = "chatRoomId";
    public static final String IS_USER_ID = "ChatUserId";
    public static final String IS_USER_NAME = "ChatUserNick";
    public static final String IS_USER_PIC = "ChatUserPic";
    public static final String IS_USER_REVOKE = "isUserRevoke";
    public static final String MESSAGE_ATTR_AT_MSG = "em_at_list";
    public static final String MESSAGE_ATTR_EXPRESSION_ID = "em_expression_id";
    public static final String MESSAGE_ATTR_IS_BIG_EXPRESSION = "em_is_big_expression";
    public static final String MESSAGE_ATTR_IS_VIDEO_CALL = "is_video_call";
    public static final String MESSAGE_ATTR_IS_VOICE_CALL = "is_voice_call";
    public static final String MESSAGE_ATTR_VALUE_AT_MSG_ALL = "ALL";
    public static final String MESSAGE_TYPE_RECALL = "message_recall";
    public static final String REVOCK_MESSAGE_ID = "revockMessageId";
    public static final String REVOCK_TEMP_ID = "revockTmpId";
    public static final String REVOCK_TIMESTAMP = "revockTimestamp";
    public static final String REVOCK_USER_NAME = "revockUserName";
    private static String UTFSpace;
    public static boolean isAdmin;

    static {
        try {
            UTFSpace = new String(new byte[]{-62, -96}, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        isAdmin = false;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class CustomMessageType {
        public static final String CARD = "CallingCard";
        public static final String FILE = "fileMessage";
        public static final String HONGBAO = "ISRedpacketMessage";
        public static final String IMAGE = "PrivateImage";
        public static final String LINK_CARD = "ISLinkCardMessage";
        public static final String NOTICE = "ISLinkMessage";
        public static final String READ_STATUS = "PrivateImageRecvRead";
        public static final String REVOCK = "revockMessage";

        public CustomMessageType() {
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class CmdMessageType {
        public static final String BLOCE_CANCEL = "cancelBlock";
        public static final String BLOCK_USER = "blockUser";

        public CmdMessageType() {
        }
    }

    public static String getUTFSpace() {
        return UTFSpace;
    }
}