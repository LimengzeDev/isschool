package cn.jiguang.bx;

import android.content.Context;

public class e {
    public static Object a(Context context, String str, Object obj) {
        try {
            return cn.jiguang.bl.a.a(context, str, obj);
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("JCommonPresenter", "jcommon call failed:" + th.getMessage());
            return null;
        }
    }
}