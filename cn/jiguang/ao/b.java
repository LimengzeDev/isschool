package cn.jiguang.ao;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

public class b {
    private static final ArrayList<String> a;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        a = arrayList;
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_LOCATION_EXTRA_COMMANDS");
        arrayList.add("android.permission.ACCESS_WIFI_STATE");
    }

    public static void a(Context context) {
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!cn.jiguang.ag.a.h(context, next)) {
                cn.jiguang.w.a.f("CheckManifestHelper", "We recommend you add the permission - " + next + ", otherwise you can not locate the devices.");
            }
        }
    }
}