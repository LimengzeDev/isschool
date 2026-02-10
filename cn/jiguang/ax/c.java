package cn.jiguang.ax;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.ag.h;
import cn.jiguang.ah.a;
import cn.jiguang.as.e;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static final String i;
    private static final String j;
    private static LinkedList<String> k;
    private Context c;
    private int e = 0;
    private String f = "";
    private String g = "";
    private static final String b = cn.jiguang.ao.c.b(new byte[]{107, 125, 122, 116, 111, 70, 112, 100, 115, 78, 93, 68, 44});
    public static String a = "";
    private static volatile c d = null;
    private static final Object h = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a implements Callable<Integer> {
        private Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Integer call() {
            c.this.a(this.b);
            return 0;
        }
    }

    static {
        String b2 = cn.jiguang.ao.c.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 126, 64, 24, 115, 108, 99});
        i = b2;
        String b3 = cn.jiguang.ao.c.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54, 103, 102, 41, 90, 68, 108});
        j = b3;
        LinkedList<String> linkedList = new LinkedList<>();
        k = linkedList;
        linkedList.clear();
        k.add(b2);
        k.add(b3);
    }

    private int a(Context context, String str) {
        synchronized (h) {
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.w.a.b("JDataConfigManager", "[refreshConfig] data config is null");
                return 0;
            }
            String str2 = new String(cn.jiguang.ap.b.a(str, a.C0008a.j, a.C0008a.k), "UTF-8");
            a("JDataConfigManager", "serverConfig:" + str2);
            JSONObject jSONObject = new JSONObject(str2);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            String optString = jSONObject.optString("message");
            if (optInt == 2000) {
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject != null) {
                    cn.jiguang.ar.a.a().b();
                    int optInt2 = optJSONObject.optInt("status");
                    this.f = optJSONObject.optString("sign");
                    if (optInt2 == 0) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray("rt");
                        if (optJSONArray != null) {
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                String optString2 = optJSONArray.optString(i2);
                                if (!TextUtils.isEmpty(optString2)) {
                                    String[] split = optString2.split("-");
                                    cn.jiguang.ar.a.a().b.add(new String[]{split[0], split[1]});
                                }
                            }
                        }
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("pl");
                        if (optJSONArray2 != null) {
                            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                                if (optJSONObject2 != null) {
                                    cn.jiguang.ax.a aVar = new cn.jiguang.ax.a();
                                    aVar.a(true);
                                    aVar.a(optJSONObject2.optInt("ci"));
                                    aVar.b(optJSONObject2.optInt("sc"));
                                    aVar.c(optJSONObject2.optInt("rp"));
                                    aVar.e(optJSONObject2.optInt("bc"));
                                    aVar.d(optJSONObject2.optInt("sr"));
                                    aVar.f(optJSONObject2.optInt("br"));
                                    aVar.g(optJSONObject2.optInt("bg"));
                                    aVar.h(optJSONObject2.optInt("md"));
                                    cn.jiguang.ar.a.a().a(aVar);
                                }
                            }
                        }
                    } else {
                        cn.jiguang.w.a.b("JDataConfigManager", "parse data config , config status is no");
                    }
                    JSONObject optJSONObject3 = optJSONObject.optJSONObject("in_app");
                    if (optJSONObject3 != null) {
                        String optString3 = optJSONObject3.optString(b);
                        cn.jiguang.w.a.b("JDataConfigManager", "recv inapp file hash: " + optString3);
                        if (!TextUtils.isEmpty(optString3) && !"null".equals(optString3)) {
                            cn.jiguang.ah.d.h(context, optString3);
                        }
                    }
                    a(context, optJSONObject.optJSONObject("extra"));
                }
            } else {
                cn.jiguang.w.a.b("JDataConfigManager", "[refreshConfig] data config code:" + optInt + " msg:" + optString);
            }
            return optInt;
        }
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    private String a(String str) {
        String b2;
        try {
            b2 = cn.jiguang.ah.d.b(this.c);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataConfigManager", "request data config exception:" + th.getMessage());
        }
        if (TextUtils.isEmpty(b2)) {
            cn.jiguang.w.a.f("JDataConfigManager", "request data config failed because can't get appKey");
            return null;
        }
        h.a(this.c, k);
        Iterator<String> it = k.iterator();
        while (it.hasNext()) {
            String next = it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ak", b2);
            jSONObject.put("p", "a");
            jSONObject.put(com.alipay.sdk.sys.a.k, PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START);
            jSONObject.put("sign", str);
            String r = cn.jiguang.ah.d.r(this.c);
            if (TextUtils.isEmpty(r)) {
                r = "";
            }
            jSONObject.put("file_version", r);
            jSONObject.put("manufacturer", cn.jiguang.ag.a.u(this.c));
            jSONObject.put("rom", cn.jiguang.bb.e.a(this.c));
            jSONObject.put("model", cn.jiguang.ag.a.q(this.c));
            String num = Integer.toString(Build.VERSION.SDK_INT);
            jSONObject.put("osversion", num);
            if (!TextUtils.isEmpty(num) && !num.equalsIgnoreCase((String) cn.jiguang.ai.b.a(this.c, cn.jiguang.ai.a.e()))) {
                cn.jiguang.ao.h.a().a(this.c, num);
            }
            String w = cn.jiguang.ag.a.w(this.c);
            if (!TextUtils.isEmpty(w)) {
                jSONObject.put("android_ver", w);
            }
            String a2 = cn.jiguang.ah.d.a();
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("jcore_ver", a2);
            }
            String b3 = cn.jiguang.ah.d.b(0);
            if (!TextUtils.isEmpty(b3)) {
                jSONObject.put("jpush_ver", b3);
            }
            jSONObject.put("pb_sign", this.g);
            cn.jiguang.w.a.b("JDataConfigManager", "url:" + next + ", param json:" + jSONObject.toString());
            cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(next);
            aVar.a("Content-Type", "text/plain");
            aVar.a("Accept", "application/json");
            aVar.a("Charset", "UTF-8");
            String a3 = cn.jiguang.ap.b.a(jSONObject.toString().getBytes(), a.C0008a.j, a.C0008a.k);
            cn.jiguang.w.a.b("JDataConfigManager", "encryptStr:" + a3 + ", paramJson: " + jSONObject);
            aVar.a(a3);
            cn.jiguang.ak.b a4 = cn.jiguang.ak.c.a(this.c, aVar);
            int b4 = a4.b();
            cn.jiguang.w.a.b("JDataConfigManager", "responseCode:" + b4);
            String a5 = a4.a();
            cn.jiguang.w.a.b("JDataConfigManager", "request data config code:" + b4 + ", body:" + a5);
            if (200 == b4 && !TextUtils.isEmpty(a5)) {
                cn.jiguang.w.a.b("JDataConfigManager", "request data config success");
                return a5;
            }
        }
        return null;
    }

    private void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            cn.jiguang.w.a.b("JDataConfigManager", "it can't process probe list, because no extra data");
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("pb");
        if (optJSONObject == null || TextUtils.isEmpty(optJSONObject.optString("pb_sign"))) {
            cn.jiguang.w.a.b("JDataConfigManager", "it can't process probe list, because no pb data");
            return;
        }
        this.g = optJSONObject.optString("pb_sign");
        String optString = optJSONObject.optString("list");
        optString = (TextUtils.isEmpty(optString) || TextUtils.equals("null", optString)) ? "" : "";
        if (!TextUtils.isEmpty(optString)) {
            cn.jiguang.as.e.d().f(context, optString);
        }
        e.a e = cn.jiguang.as.e.d().e();
        if (e != null && TextUtils.equals(this.g, e.c())) {
            optString = cn.jiguang.as.e.d().c(context);
            cn.jiguang.w.a.b("JDataConfigManager", "probe list not change, use cache list data");
        }
        cn.jiguang.w.a.b("JDataConfigManager", "probe list : " + optString);
        cn.jiguang.as.e.d().a(new e.a().b(this.g).a(optString).a(optJSONObject.optInt("ap", 1) != 0));
    }

    public static void a(String str, String str2) {
        int length = 4000 - str.length();
        while (str2.length() > length) {
            cn.jiguang.w.a.b(str, str2.substring(0, length));
            str2 = str2.substring(length);
        }
        cn.jiguang.w.a.b(str, str2);
    }

    public static void a(LinkedList<String> linkedList) {
        if (!a.C0008a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.w.a.b("JDataConfigManager", "setTestUrls use data url :" + linkedList);
        k.clear();
        k.addAll(linkedList);
    }

    public synchronized void a(Context context) {
        if (this.e >= 3) {
            cn.jiguang.w.a.b("JDataConfigManager", "try more than 3 times,won't try again");
            cn.jiguang.ah.c.e(context, "JDataConfigManager");
            this.e = 0;
            return;
        }
        if (cn.jiguang.ah.c.a(context, "JDataConfigManager")) {
            b(context);
            String a2 = a(this.f);
            if (TextUtils.isEmpty(a2)) {
                this.e++;
            } else {
                if (a(context, a2) == 2000) {
                    cn.jiguang.ao.e.a(context, "bac.catch", a2);
                }
                cn.jiguang.ah.c.e(context, "JDataConfigManager");
                this.e = 0;
            }
        } else {
            b(context);
        }
    }

    public void a(Context context, int i2) {
        try {
            this.c = context;
            FutureTask futureTask = new FutureTask(new a(context));
            cn.jiguang.ah.d.a(futureTask);
            futureTask.get(i2, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            cn.jiguang.w.a.b("JDataConfigManager", "requestConfigSync timeout");
        }
    }

    public void a(final Context context, final b bVar) {
        this.c = context;
        cn.jiguang.ah.d.a(new cn.jiguang.ah.e() { // from class: cn.jiguang.ax.c.1
            @Override // cn.jiguang.ah.e
            public void a() {
                try {
                    c.this.a(context);
                } catch (Throwable th) {
                    cn.jiguang.w.a.b("JDataConfigManager", "request config error:" + th);
                }
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a();
                }
            }
        });
    }

    public void b(Context context) {
        synchronized (h) {
            if (TextUtils.isEmpty(this.f)) {
                String c = cn.jiguang.ao.e.c(context, "bac.catch");
                if (!TextUtils.isEmpty(c)) {
                    a(context, c);
                }
            }
        }
    }
}