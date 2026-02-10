package com.heytap.mcssdk.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class McsEventConstant {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public @interface EventId {
        public static final String EVENT_ID_PUSH_DELETE_BY_FOLD = "push_delete_by_fold";
        public static final String EVENT_ID_PUSH_NO_SHOW_BY_FOLD = "push_no_show_by_fold";
        public static final String EVENT_ID_PUSH_REGISTER = "push_register";
        public static final String EVENT_ID_PUSH_TRANSMIT = "push_transmit";
    }
}