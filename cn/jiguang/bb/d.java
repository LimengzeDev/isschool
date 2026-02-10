package cn.jiguang.bb;

import android.content.Context;
import java.util.ArrayList;

public class d {
    public static final byte[] a = {113, 116, 68, 115, 108, 106, 101, 114, 66, 73, 123, 109, 100, 88, 84};
    private static int b;

    public static ArrayList<cn.jiguang.ba.a> a(Context context) {
        if (cn.jiguang.ah.d.a(context, false, "do not get sim info")) {
            return null;
        }
        cn.jiguang.ah.d.a(context, "android.permission.READ_PHONE_STATE");
        return null;
    }
}