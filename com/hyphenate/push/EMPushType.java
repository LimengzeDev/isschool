package com.hyphenate.push;

import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessaging;

public enum EMPushType {
    FCM(FirebaseMessaging.INSTANCE_ID_SCOPE),
    MIPUSH("MI"),
    HMSPUSH("HUAWEI"),
    MEIZUPUSH("MEIZU"),
    OPPOPUSH("OPPO"),
    VIVOPUSH("VIVO"),
    NORMAL("NORMAL");
    
    private String a;

    EMPushType(String str) {
        this.a = str;
    }

    public static EMPushType getType(String str) {
        EMPushType[] values;
        if (TextUtils.isEmpty(str)) {
            return NORMAL;
        }
        for (EMPushType eMPushType : values()) {
            if (eMPushType.getName().equals(str)) {
                return eMPushType;
            }
        }
        return NORMAL;
    }

    public String getName() {
        return this.a;
    }
}