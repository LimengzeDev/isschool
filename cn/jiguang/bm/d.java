package cn.jiguang.bm;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class d {
    private static boolean a = false;

    public static Bundle a(Context context, int i, JSONObject jSONObject) {
        String c = cn.jiguang.bp.g.c(context);
        Bundle d = d(context, c);
        if (d != null) {
            return d;
        }
        Bundle bundle = new Bundle();
        String a2 = cn.jiguang.bp.e.a(context, i, c);
        try {
            JSONObject jSONObject2 = new JSONObject(a2);
            int i2 = jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i2);
            if (i2 == 0) {
                bundle.putString("msg", a2);
            } else {
                cn.jiguang.bp.h.e("JOperateImp", "testDemo:" + jSONObject2);
                bundle.putString("msg", jSONObject2.optString("msg", "unknown error"));
            }
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateImp", "testDemo:" + a2 + ":", th);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
            bundle.putString("msg", th.getMessage());
        }
        return bundle;
    }

    private static synchronized Bundle a(Context context, String str, String str2, JSONObject jSONObject) {
        Bundle bundle;
        synchronized (d.class) {
            bundle = new Bundle();
            String a2 = cn.jiguang.bp.e.a(context, str, str2, jSONObject);
            JSONObject jSONObject2 = new JSONObject(a2);
            int i = jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            if (i == 0) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                String string = jSONObject3.getString("cuid");
                String string2 = jSONObject3.getString("orgId");
                int optInt = jSONObject3.optInt("isNew", 0);
                if (!TextUtils.isEmpty(string) && !"null".equals(string)) {
                    cn.jiguang.bp.h.a("JOperateImp", "sendLoginTag cuidNew:" + string);
                    cn.jiguang.bp.g.a(context, string);
                    cn.jiguang.bp.g.b(context, string2);
                    if (!string.equals(str)) {
                        cn.jiguang.bp.g.b(context, 0L);
                        cn.jiguang.bp.g.a(context, 0L);
                        c(context, new JSONArray().toString());
                        a(context, new JSONArray().toString());
                        a(context);
                    }
                }
                if (1 == optInt) {
                    i.a(context);
                }
            } else {
                cn.jiguang.bp.h.e("JOperateImp", "setLoginTag f:" + a2);
                bundle.putString("msg", jSONObject2.optString("msg", "unknown error"));
            }
        }
        return bundle;
    }

    public static Bundle a(Context context, String str, JSONObject jSONObject) {
        String optString;
        String c = cn.jiguang.bp.g.c(context);
        Bundle d = d(context, c);
        if (d != null) {
            return d;
        }
        Bundle bundle = new Bundle();
        String b = cn.jiguang.bp.e.b(context, c, str, jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject(b);
            int i = jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            if (i == 0) {
                jSONObject2.getJSONObject("data");
                optString = "successful";
            } else {
                cn.jiguang.bp.h.e("JOperateImp", "userProfile:" + jSONObject2);
                optString = jSONObject2.optString("msg", "unknown error");
            }
            bundle.putString("msg", optString);
            a(context);
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateImp", "userProfile:" + b + ":", th);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
            bundle.putString("msg", th.getMessage());
        }
        return bundle;
    }

    public static synchronized Bundle a(Context context, JSONObject jSONObject) {
        synchronized (d.class) {
            String c = cn.jiguang.bp.g.c(context);
            String e = f.e(context);
            if (TextUtils.isEmpty(e)) {
                cn.jiguang.bp.h.e("JOperateImp", "setLoginTag rid null");
                Bundle bundle = new Bundle();
                bundle.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
                bundle.putString("msg", "No RID, please try again later");
                return bundle;
            }
            Bundle d = d(context, c);
            if (d != null) {
                return d;
            }
            if (jSONObject.length() != 0) {
                return a(context, c, e, jSONObject);
            }
            cn.jiguang.bp.h.e("JOperateImp", "setLoginTag value is null");
            Bundle bundle2 = new Bundle();
            bundle2.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
            bundle2.putString("msg", "value is not null ");
            return bundle2;
        }
    }

    public static void a(Context context) {
        a = false;
        a(context, 0L, (String) null, true);
    }

    public static void a(Context context, long j, final String str, final boolean z) {
        final Context applicationContext = context.getApplicationContext();
        if (a) {
            cn.jiguang.bp.h.a("JOperateImp", "isDownloadSucc is true");
            return;
        }
        if (!z) {
            long o = cn.jiguang.bp.g.o(applicationContext);
            if (System.currentTimeMillis() - o < cn.jiguang.bp.g.n(applicationContext)) {
                cn.jiguang.bp.h.a("JOperateImp", "getEventIntervals is false");
                return;
            }
        }
        if (str == null) {
            str = f.e(applicationContext);
            if (TextUtils.isEmpty(str)) {
                cn.jiguang.bp.h.a("JOperateImp", "no has registrationId");
                return;
            }
        }
        f.a(new Runnable() { // from class: cn.jiguang.bm.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.b(applicationContext, str, z);
            }
        }, new int[0]);
    }

    public static void a(Context context, String str) {
        cn.jiguang.bp.f.f(context, str);
    }

    private static void a(Context context, Map<String, cn.jiguang.bn.a> map, long j) {
        a.a(context).a(map);
        a(context, a.a(context).c().toString());
        cn.jiguang.bp.g.a(context, j);
    }

    private static void a(Context context, Set<String> set, long j) {
        a.a(context).a(set);
        cn.jiguang.bp.g.b(context, j);
        c(context, a.a(context).a().toString());
    }

    private static synchronized Bundle b(Context context, String str, JSONObject jSONObject) {
        Bundle bundle;
        synchronized (d.class) {
            bundle = new Bundle();
            JSONObject jSONObject2 = new JSONObject(cn.jiguang.bp.e.a(context, str, jSONObject));
            int i = jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            if (i != 0) {
                cn.jiguang.bp.h.e("JOperateImp", "setChannel:" + jSONObject2);
                bundle.putString("msg", jSONObject2.optString("msg", "unknown error"));
            }
        }
        return bundle;
    }

    public static synchronized Bundle b(Context context, JSONObject jSONObject) {
        synchronized (d.class) {
            String c = cn.jiguang.bp.g.c(context);
            Bundle d = d(context, c);
            if (d != null) {
                return d;
            }
            return b(context, c, jSONObject);
        }
    }

    public static Object b(Context context, String str) {
        String optString;
        String c = cn.jiguang.bp.g.c(context);
        Bundle d = d(context, c);
        if (d != null) {
            return d;
        }
        Bundle bundle = new Bundle();
        String a2 = cn.jiguang.bp.e.a(context, c, str);
        try {
            JSONObject jSONObject = new JSONObject(a2);
            int i = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            if (i == 0) {
                jSONObject.getJSONObject("data");
                optString = "successful";
            } else {
                cn.jiguang.bp.h.e("JOperateImp", "unUserProfile:" + jSONObject);
                optString = jSONObject.optString("msg", "unknown error");
            }
            bundle.putString("msg", optString);
            a(context);
        } catch (Throwable th) {
            cn.jiguang.bp.h.b("JOperateImp", "unUserProfile:" + a2 + ":", th);
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
            bundle.putString("msg", th.getMessage());
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void b(Context context, String str, boolean z) {
        String str2;
        String str3;
        synchronized (d.class) {
            try {
                cn.jiguang.bp.h.a("JOperateImp", "download isDownloadSucc:" + a);
                cn.jiguang.bp.h.c("JOperateImp", "try to get operate config");
            } catch (Throwable th) {
                cn.jiguang.bp.h.g("JOperateImp", "download e:" + th.getMessage());
            }
            if (a) {
                return;
            }
            if (!z) {
                long o = cn.jiguang.bp.g.o(context);
                if (System.currentTimeMillis() - o < cn.jiguang.bp.g.n(context)) {
                    cn.jiguang.bp.h.a("JOperateImp", "download getEventIntervals is false");
                    return;
                }
            }
            String a2 = cn.jiguang.bp.e.a(context, cn.jiguang.bp.g.c(context), str, cn.jiguang.bp.g.a(context), cn.jiguang.bp.g.b(context));
            cn.jiguang.bp.h.a("JOperateImp", "download:" + a2);
            JSONObject jSONObject = new JSONObject(a2);
            int i = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
            cn.jiguang.bp.g.c(context, jSONObject.optLong("intervals", 0L));
            cn.jiguang.bp.g.d(context, System.currentTimeMillis());
            if (i == 0) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String optString = jSONObject2.optString("cuid");
                String optString2 = jSONObject2.optString("orgId");
                String optString3 = jSONObject2.optString("dataSourceId");
                int optInt = jSONObject2.optInt("isNew", 0);
                cn.jiguang.bp.h.c("JOperateImp", "operate cuid is :" + optString);
                c(context, jSONObject2);
                d(context, jSONObject2);
                if (!TextUtils.isEmpty(optString) && !"null".equals(optString)) {
                    cn.jiguang.bp.h.a("JOperateImp", "cuidNew:" + optString);
                    cn.jiguang.bp.g.a(context, optString);
                    cn.jiguang.bp.g.b(context, optString2);
                    cn.jiguang.bp.g.c(context, optString3);
                }
                if (1 == optInt) {
                    i.a(context);
                }
                a = true;
                cn.jiguang.bp.g.b(context, false);
                str2 = "JOperateImp";
                str3 = "download success";
            } else if (4001 != i) {
                cn.jiguang.bp.h.e("JOperateImp", "download failed:" + a2);
            } else {
                a = true;
                cn.jiguang.bp.g.b(context, true);
                a(context, new HashSet(), 0L);
                a(context, new HashMap(), 0L);
                cn.jiguang.bp.f.a(context, null);
                cn.jiguang.bp.f.c(context, null);
                str2 = "JOperateImp";
                str3 = "download success JOpetate Off";
            }
            cn.jiguang.bp.h.b(str2, str3);
        }
    }

    private static void c(Context context, String str) {
        cn.jiguang.bp.f.e(context, str);
    }

    private static void c(Context context, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("userProperties");
        if (optJSONObject == null) {
            cn.jiguang.bp.h.a("JOperateImp", "userProperties no change");
            return;
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("data");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        a(context, a.b(optJSONArray), jSONObject.optLong("userVersion", 0L));
    }

    private static Bundle d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.bp.h.e("JOperateImp", "checkCUid cUid null");
            Bundle bundle = new Bundle();
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, -1);
            bundle.putString("msg", "No cUID, please try again later ");
            a(context, 0L, (String) null, true);
            return bundle;
        }
        return null;
    }

    private static void d(Context context, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("reservedEvents");
        if (optJSONObject == null) {
            cn.jiguang.bp.h.a("JOperateImp", "reservedEvents no change");
            return;
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("data");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        a(context, a.a(optJSONArray), jSONObject.optLong("eventVersion", 0L));
    }
}