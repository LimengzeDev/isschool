package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.xckj.base.Constant.BlockConstant;
import com.xiaomi.push.bx;

public class bu extends bx.e {
    private String a;

    public bu(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.a = str2;
    }

    public static bu a(Context context, String str, gk gkVar) {
        byte[] a = hq.a(gkVar);
        if (a == null || a.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", gkVar.d());
        contentValues.put("messageItem", a);
        contentValues.put("appId", bo.a(context).b());
        contentValues.put(BlockConstant.KEY_BLOCK_PACKAGE_NAME, bo.a(context).m157a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new bu(str, contentValues, "a job build to insert message to db");
    }
}