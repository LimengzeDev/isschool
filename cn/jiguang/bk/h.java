package cn.jiguang.bk;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

public class h {
    private static final String a;
    private static final String b;
    private static String c;
    private static Integer d;
    private static final LinkedList<String> e;

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 123, 101, 125, 83, 69, 107, 124, 56, 123, 64, 85, 106, 96, 56, 114, 94});
        a = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 106, 123, 122, 114, 85, 82, 109, 37, Byte.MAX_VALUE, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        b = b3;
        LinkedList<String> linkedList = new LinkedList<>();
        e = linkedList;
        linkedList.add(b2);
        linkedList.add(b3);
    }

    public static String a() {
        c();
        return !TextUtils.isEmpty(c) ? c : "";
    }

    public static void a(final Context context, int i) {
        if (b(context, i)) {
            cn.jiguang.cm.d.a("FUTURE_TASK", new cn.jiguang.cm.b("JSslCertUpdateManager") { // from class: cn.jiguang.bk.h.1
                @Override // cn.jiguang.cm.b
                public void a() {
                    try {
                        String b2 = h.b(context);
                        if (TextUtils.isEmpty(b2)) {
                            cn.jiguang.ck.a.a().a(15);
                            return;
                        }
                        synchronized (h.class) {
                            JSONObject jSONObject = new JSONObject(b2);
                            int optInt = jSONObject.optInt("ver", 0);
                            String optString = jSONObject.optString("cert", "");
                            if (TextUtils.isEmpty(optString)) {
                                cn.jiguang.ck.a.a().a(19);
                                return;
                            }
                            String b3 = cn.jiguang.cn.g.b(optString, cn.jiguang.a.a.i);
                            if (TextUtils.isEmpty(b3) || optInt <= 0) {
                                cn.jiguang.ck.a.a().a(17);
                            } else {
                                String unused = h.c = b3;
                                Integer unused2 = h.d = Integer.valueOf(optInt);
                                boolean b4 = h.b(context, jSONObject);
                                cn.jiguang.ck.a.a().a(b4 ? 18 : 17);
                                StringBuilder sb = new StringBuilder();
                                sb.append("update cert status: ");
                                sb.append(b4 ? "succeed" : com.alipay.sdk.util.e.a);
                                cn.jiguang.bq.d.c("JSslCertUpdateManager", sb.toString());
                            }
                        }
                    } catch (Throwable th) {
                        cn.jiguang.ck.a.a().a(16);
                        cn.jiguang.bq.d.i("JSslCertUpdateManager", "checkCrtUpdate failed, " + th.getMessage());
                    }
                }
            });
        }
    }

    public static int b() {
        c();
        Integer num = d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context) {
        String a2;
        try {
            a2 = a.a(context);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSslCertUpdateManager", "request crt failed, " + th.getMessage());
        }
        if (TextUtils.isEmpty(a2)) {
            cn.jiguang.bq.d.i("JSslCertUpdateManager", "appKey is empty, return");
            return null;
        }
        Iterator<String> it = e.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (TextUtils.isEmpty(next)) {
                cn.jiguang.bq.d.i("JSslCertUpdateManager", "url is empty, return it");
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.alipay.sdk.sys.a.f, a2);
                jSONObject.put("sdkver", cn.jiguang.a.a.b);
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
                cn.jiguang.bs.g a3 = cn.jiguang.bs.b.a(next, jSONObject.toString(), context, true, 3, 2);
                cn.jiguang.bq.d.c("JSslCertUpdateManager", "update cert code[" + a3.a() + "] from url=" + next + "\n body=" + a3.b());
                if (a3.a() == 0) {
                    String b2 = a3.b();
                    if (!TextUtils.isEmpty(b2)) {
                        if (new JSONObject(b2).optInt(JThirdPlatFormInterface.KEY_CODE) != 200) {
                            return null;
                        }
                        return b2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private static boolean b(Context context, int i) {
        String str;
        String str2;
        if (((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.h())).booleanValue()) {
            int b2 = b();
            if (b2 < i) {
                cn.jiguang.bv.c.a(false);
                synchronized (h.class) {
                    c = null;
                    if (!b(context, new JSONObject())) {
                        context.deleteFile("ccp.catch.");
                    }
                    cn.jiguang.bq.d.c("JSslCertUpdateManager", "should update, clear cert");
                }
                return true;
            }
            str = "JSslCertUpdateManager";
            str2 = "it need not update cert, l_cert_ver: " + b2 + ", new_cert_ver: " + i;
        } else {
            str = "JSslCertUpdateManager";
            str2 = "not use tcp ssl, so need not update cert.";
        }
        cn.jiguang.bq.d.c(str, str2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, JSONObject jSONObject) {
        try {
            Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 41, null, null, "ccp.catch.", jSONObject);
            if (onEvent instanceof Boolean) {
                return ((Boolean) onEvent).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSslCertUpdateManager", "writeJson throwable:" + th.getMessage());
            return false;
        }
    }

    private static JSONObject c(Context context) {
        try {
            Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 42, null, null, "ccp.catch.");
            if (onEvent instanceof JSONObject) {
                return (JSONObject) onEvent;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JSslCertUpdateManager", "readJson throwable:" + th.getMessage());
            return null;
        }
    }

    private static void c() {
        if (d == null && TextUtils.isEmpty(c)) {
            synchronized (h.class) {
                JSONObject c2 = c(JConstants.getAppContext(null));
                if (c2 != null && !"{}".equals(c2.toString())) {
                    String optString = c2.optString("cert", "");
                    if (TextUtils.isEmpty(optString)) {
                        return;
                    }
                    c = cn.jiguang.cn.g.b(optString, cn.jiguang.a.a.i);
                    d = Integer.valueOf(c2.optInt("ver", 0));
                }
            }
        }
    }
}