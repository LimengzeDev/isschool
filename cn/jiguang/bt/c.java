package cn.jiguang.bt;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.bq.d;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class c {
    private static String a = "JDataControlManager";
    private static String e = "DISABLE_DATA";
    private static String f = "ENABLE_DATA";
    private HashMap<String, HashMap<String, Set<Integer>>> b;
    private ArrayList<Integer> c;
    private ArrayList<Integer> d;
    private Context g;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static final class a {
        private static final c a = new c();
    }

    private c() {
        this.b = new HashMap<>();
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
    }

    public static c a() {
        return a.a;
    }

    public void a(final Context context) {
        try {
            b.c(new Runnable() { // from class: cn.jiguang.bt.c.1
                @Override // java.lang.Runnable
                public void run() {
                    Bundle b = c.this.b();
                    if (b == null || b.size() == 0) {
                        return;
                    }
                    d.c(c.a, "start send");
                    JCoreManager.onEvent(context, null, 108, null, b, new Object[0]);
                }
            }, new int[0]);
        } catch (Throwable unused) {
        }
    }

    public synchronized void a(Context context, String str, Bundle bundle) {
        String str2 = a;
        d.c(str2, "setDataControl control=" + bundle + " sdkType=" + str);
        this.g = context;
        HashMap<String, Set<Integer>> hashMap = this.b.get(str);
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        Set<Integer> set = hashMap.get("enable_c_c");
        if (set == null) {
            set = new HashSet<>();
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("enable_c_c");
        Set<Integer> set2 = hashMap.get("disable_c_c");
        if (set2 == null) {
            set2 = new HashSet<>();
        }
        ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("disable_c_c");
        set2.addAll(new HashSet(integerArrayList2));
        Iterator<Integer> it = integerArrayList.iterator();
        while (it.hasNext()) {
            set2.remove(Integer.valueOf(it.next().intValue()));
        }
        Iterator<Integer> it2 = integerArrayList2.iterator();
        while (it2.hasNext()) {
            set.remove(Integer.valueOf(it2.next().intValue()));
        }
        set.addAll(new HashSet(integerArrayList));
        hashMap.put("enable_c_c", set);
        hashMap.put("disable_c_c", set2);
        this.b.put(str, hashMap);
        if (JConstants.isCallInit.get()) {
            a(this.g);
        }
    }

    public Bundle b() {
        try {
            this.c.clear();
            this.d.clear();
            Bundle bundle = new Bundle();
            HashMap<String, HashMap<String, Set<Integer>>> hashMap = this.b;
            if (hashMap != null && hashMap.size() > 0) {
                for (Map.Entry<String, HashMap<String, Set<Integer>>> entry : this.b.entrySet()) {
                    HashMap<String, Set<Integer>> value = entry.getValue();
                    this.c.addAll(new ArrayList(value.get("enable_c_c")));
                    this.d.addAll(new ArrayList(value.get("disable_c_c")));
                }
                bundle.putSerializable(e, this.d);
                bundle.putSerializable(f, this.c);
            }
            if (this.d.size() > 0) {
                Iterator<Integer> it = this.d.iterator();
                while (it.hasNext()) {
                    cn.jiguang.ck.a.a().b(it.next().intValue());
                }
            }
            String str = a;
            d.c(str, "sendDataToRemoteProcess bundle=" + bundle);
            return bundle;
        } catch (Throwable th) {
            String str2 = a;
            d.c(str2, "sendDataToRemoteProcess throwable=" + th);
            return null;
        }
    }
}