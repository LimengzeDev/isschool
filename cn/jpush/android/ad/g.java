package cn.jpush.android.ad;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

public class g {
    private static String c;
    private static final byte[] d = {84, 85, 108, 72, 90, 107, 49, 66, 77, 69, 100, 68, 85, 51, 70, 72, 85, 48, 108, 105, 77, 48, 82, 82, 82, 85, 74, 66, 85, 86, 86, 66, 81, 84, 82, 72, 84, 107, 70, 69, 81, 48, 74, 112, 85, 85, 116, 67, 90, 49, 70, 68, 99, 108, 108, 108, 81, 122, 78, 81, 90, 69, 120, 122, 89, 88, 90, 77, 90, 106, 104, 69, 90, 84, 108, 71, 89, 122, 81, 51, 78, 50, 104, 78, 83, 119, 112, 110, 100, 108, 90, 68, 78, 72, 104, 85, 99, 50, 53, 89, 87, 71, 86, 78, 99, 85, 104, 111, 87, 85, 120, 68, 98, 88, 108, 77, 82, 72, 85, 51, 81, 122, 90, 82, 78, 70, 107, 120, 77, 71, 82, 49, 100, 106, 100, 76, 98, 108, 112, 105, 99, 105, 116, 110, 98, 51, 100, 90, 82, 87, 81, 53, 85, 122, 82, 78, 77, 48, 108, 72, 98, 122, 100, 110, 90, 106, 66, 118, 99, 85, 112, 117, 67, 107, 120, 77, 100, 107, 90, 54, 83, 69, 116, 54, 90, 70, 74, 106, 99, 87, 115, 49, 99, 88, 112, 117, 89, 87, 57, 118, 90, 50, 120, 68, 81, 122, 65, 48, 82, 109, 104, 74, 97, 108, 74, 80, 87, 72, 104, 50, 81, 108, 90, 54, 79, 71, 100, 66, 98, 51, 90, 104, 90, 107, 53, 90, 99, 109, 120, 76, 78, 109, 104, 105, 90, 85, 82, 79, 84, 107, 49, 78, 84, 50, 57, 73, 83, 108, 65, 75, 82, 50, 100, 112, 85, 71, 82, 87, 97, 50, 70, 109, 89, 108, 82, 107, 81, 108, 78, 89, 97, 110, 112, 51, 83, 85, 82, 66, 85, 85, 70, 67};
    private static final String e = d.b(new byte[]{68, 66, 113, 15, 87, 103, 120, 116, 31, 112, 82, 75, 69, 32, 96, 65, 125, 108, Byte.MAX_VALUE, Byte.MAX_VALUE, 87});
    private int A;
    private Context a;
    private final String b;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final String r;
    private final String s;
    private final String t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static final class a {
        private static final g a = new g();
    }

    private g() {
        this.b = "JPUSH_JUMP";
        this.f = JThirdPlatFormInterface.KEY_MSG_ID;
        this.g = JThirdPlatFormInterface.KEY_ROM_TYPE;
        this.h = "n_title";
        this.i = "n_content";
        this.j = "m_content";
        this.k = "n_extras";
        this.l = "n_intent";
        this.m = "n_url";
        this.n = "n_ssl";
        this.o = "n_fail_handle_type";
        this.p = "n_fail_handle_url";
        this.q = "n_package_name";
        this.r = "notification_id";
        this.s = "_j_data_";
        this.t = "n_type";
        this.u = 1;
        this.v = 2;
        this.w = 3;
        this.x = 1;
        this.y = 2;
        this.z = 3;
        this.A = 0;
    }

    private Intent a(String str) {
        return cn.jpush.android.ad.a.a(str, Build.VERSION.SDK_INT >= 22 ? 4 : 0);
    }

    public static g a() {
        return a.a;
    }

    private String a(byte b) {
        switch (b) {
            case 1:
                return "xiaomi";
            case 2:
                return "huawei";
            case 3:
                return "meizu";
            case 4:
                return "oppo";
            case 5:
                return "vivo";
            case 6:
                return "asus";
            case 7:
                return "HONOR";
            case 8:
                return "fcm";
            default:
                return "jpush";
        }
    }

    private String a(Intent intent) {
        String str;
        if (intent.getData() != null) {
            str = intent.getData().toString();
            Logger.d("JumpManager", "华为：" + str);
            this.A = 1;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str) && intent.getExtras() != null) {
            str = intent.getExtras().getString("JMessageExtra");
            Logger.d("JumpManager", "fcm、oppo、vivo、华硕、小米、HONOR：" + str);
            this.A = 2;
        }
        if (!TextUtils.isEmpty(str) || intent.getExtras() == null) {
            return str;
        }
        String string = intent.getExtras().getString("asus_data");
        Logger.d("JumpManager", "asus_data：" + string);
        this.A = 3;
        return string;
    }

    private void a(int i, String str, Intent intent) {
        String str2;
        if (i == 1) {
            intent.setData(Uri.parse(str));
            return;
        }
        if (i == 2) {
            str2 = "JMessageExtra";
        } else if (i != 3) {
            return;
        } else {
            str2 = "asus_data";
        }
        intent.putExtra(str2, str);
    }

    private void a(Context context, Intent intent, int i, String str) {
        intent.setFlags(268435456);
        if (i == 1) {
            i = 2;
        }
        if (i != -1 && !TextUtils.isEmpty(str)) {
            a(i, str, intent);
        }
        b(context, intent);
        context.startActivity(intent);
    }

    private void a(Context context, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            String optString2 = jSONObject.optString("n_title");
            String optString3 = jSONObject.optString("n_content");
            String optString4 = jSONObject.optString("n_extras");
            JSONArray optJSONArray = jSONObject.optJSONArray("n_target_event");
            cn.jpush.android.d.d dVar = new cn.jpush.android.d.d();
            dVar.u = optString2;
            dVar.d = optString;
            dVar.x = optString3;
            dVar.F = optString4;
            dVar.v = optJSONArray;
            cn.jpush.android.k.a.a(context, dVar);
        } catch (Throwable unused) {
        }
    }

    private void a(Context context, JSONObject jSONObject, byte b) {
        Log.d("JumpManager", "whichPushSDK=" + ((int) b) + " jsonObject=" + jSONObject);
        Bundle bundle = new Bundle();
        bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
        bundle.putString("data", jSONObject.toString());
        JThirdPlatFormInterface.doAction(context, JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED, bundle);
    }

    private boolean a(int i, int i2, String str, String str2, String str3) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return a(this.a, i2, str2);
            }
            return a(this.a, i2, str, str3, str2);
        }
        return a(this.a, i2, str, str2);
    }

    private boolean a(Context context, int i, String str) {
        Intent f = cn.jpush.android.ad.a.f(context);
        if (f != null) {
            try {
                a(i, str, f);
                context.startActivity(f);
                return true;
            } catch (Throwable th) {
                Logger.ww("JumpManager", "start main intent error:" + th.getMessage());
                return false;
            }
        }
        return false;
    }

    private boolean a(Context context, int i, String str, String str2) {
        try {
            Intent a2 = a(str);
            a2.setFlags(268435456);
            a2.setPackage(this.a.getPackageName());
            a(i, str2, a2);
            context.startActivity(a2);
            return true;
        } catch (Throwable th) {
            Logger.ww("JumpManager", "jumpIntent Throwable:" + th.getMessage());
            return false;
        }
    }

    private boolean a(Context context, String str, String str2, int i) {
        b(context);
        Logger.d("JumpManager", "checkConfig url=" + str + " ssl=" + str2);
        StringBuilder sb = new StringBuilder();
        sb.append("checkConfig user jump Config=");
        sb.append(c);
        Logger.d("JumpManager", sb.toString());
        try {
            String d2 = cn.jpush.android.ad.a.d(str);
            Logger.d("JumpManager", "checkConfig url hash=" + d2);
            String c2 = c(str2);
            Logger.d("JumpManager", "checkConfig decodeData=" + c2);
            if (TextUtils.isEmpty(c2) || TextUtils.isEmpty(d2) || !c2.equalsIgnoreCase(d2)) {
                Logger.dd("JumpManager", "checkConfig fail, so return");
                return false;
            }
            return a(new String(Base64.decode(str.getBytes(), 2)), i);
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkConfig Throwable=" + th);
            return false;
        }
    }

    private boolean a(cn.jpush.android.d.d dVar, Intent intent, boolean z) {
        int i;
        try {
            String str = dVar.i;
            Logger.d("JumpManager", "handleOriginalMessage msg content is= " + String.valueOf(str));
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("m_content");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("n_intent");
            Logger.d("JumpManager", "handleOriginalMessage n_intent=" + optJSONObject2);
            if (optJSONObject2 == null && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "handleOriginalMessage n_intent is null, sendToUserReceiver");
                return false;
            }
            int optInt = optJSONObject2.optInt("n_type");
            String optString = optJSONObject2.optString("n_url");
            Logger.d("JumpManager", "handleOriginalMessage url=" + optString);
            Logger.d("JumpManager", "handleOriginalMessage jumpType=" + optInt);
            if (!a(optString, optInt)) {
                Logger.e("JumpManager", "illegal jump,so return");
                cn.jpush.android.helper.c.a(dVar.d, 1107L, this.a);
                return false;
            }
            String optString2 = optJSONObject2.optString("n_package_name", "");
            if (optInt == 0 && !TextUtils.isEmpty(optString)) {
                optInt = optString.startsWith("intent") ? 1 : 2;
            }
            if (optInt != 3 && TextUtils.isEmpty(optString) && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "handleOriginalMessage url is null, sendToUserReceiver");
                return false;
            }
            if (cn.jpush.android.cache.a.o(this.a) && !z) {
                cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, intent);
                Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
            }
            Logger.d("JumpManager", "handleOriginalMessage targetPkgName=" + optString2);
            optJSONObject.put(JThirdPlatFormInterface.KEY_MSG_ID, dVar.d);
            optJSONObject.put(JThirdPlatFormInterface.KEY_ROM_TYPE, "0");
            optJSONObject.put("notification_id", cn.jpush.android.x.b.a(dVar));
            optJSONObject.put("_j_data_", jSONObject.optString("_j_data_"));
            optJSONObject.remove("n_intent");
            String jSONObject2 = optJSONObject.toString();
            Logger.d("JumpManager", "handleOriginalMessage extraData=" + jSONObject2);
            boolean a2 = a(optInt, 2, optString, jSONObject2, optString2);
            if (a2 || !z) {
                StringBuilder sb = new StringBuilder();
                sb.append("handleOriginalMessage jump ");
                sb.append(a2 ? "success" : "fail");
                Logger.d("JumpManager", sb.toString());
                return a2;
            }
            int optInt2 = optJSONObject2.optInt("n_fail_handle_type", 3);
            String optString3 = optJSONObject2.optString("n_fail_handle_url", "");
            if (optInt2 == 0) {
                i = 3;
            } else if (optInt2 != 1) {
                i = 2;
                if (optInt2 != 2) {
                    i = optInt2;
                }
            } else {
                i = 2;
            }
            Logger.d("JumpManager", "handleOriginalMessage inapp jump  failed use failedJumpUrl= " + optString3 + " failedJumpType=" + i);
            return a(i, 2, optString3, jSONObject2, optString2);
        } catch (Throwable th) {
            Logger.d("JumpManager", "handleOriginalMessage throwable " + th);
            return false;
        }
    }

    private boolean a(String str, int i) {
        if (i == 2) {
            return true;
        }
        if (c == null) {
            Logger.dd("JumpManager", "jumpConfig is null goto get config");
            c(this.a);
        }
        String str2 = c;
        if (str2 == null) {
            Logger.dd("JumpManager", "jumpConfig is null,return true");
            return true;
        }
        try {
            String[] split = str2.split("/");
            Logger.d("JumpManager", "jumpConfig =" + Arrays.toString(split));
            String b = b(str);
            Logger.d("JumpManager", " origin className=" + b);
            for (String str3 : split) {
                if (!TextUtils.isEmpty(b) && str3.equals(b)) {
                    Logger.d("JumpManager", " match user config className");
                    return true;
                }
            }
        } catch (Throwable th) {
            Logger.dd("JumpManager", "jumpConfig Throwable=" + th);
        }
        return false;
    }

    private String b() {
        return new String(Base64.decode(d, 2));
    }

    private String b(String str) {
        try {
            Intent a2 = a(str);
            a2.setPackage(this.a.getPackageName());
            return this.a.getPackageManager().resolveActivity(a2, 0).activityInfo.name;
        } catch (Throwable unused) {
            return "";
        }
    }

    private void b(Context context) {
        if (this.a == null) {
            this.a = context;
        }
    }

    private void b(Context context, Intent intent) {
        if ("com.mt.mtxx.mtxx".equals(context.getPackageName())) {
            intent.putExtra("infoProvider", "JPush");
        }
    }

    private boolean b(Context context, int i, String str, String str2) {
        String str3;
        Intent a2;
        if (TextUtils.isEmpty(str)) {
            Logger.d("JumpManager", "jumpWebUrl link uri is empty");
            return false;
        }
        Logger.d("JumpManager", "jumpWebUrl:" + str);
        try {
            if (cn.jpush.android.ad.a.c(context, "com.android.browser")) {
                Logger.d("JumpManager", "start android default browser ");
                a2 = new Intent();
                a2.setAction("android.intent.action.VIEW");
                a2.setData(Uri.parse(str));
                a2.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
            } else {
                Logger.d("JumpManager", "start browser by android ");
                a2 = cn.jpush.android.ad.a.a(str, 0);
            }
            a(context, a2, i, str2);
            return true;
        } catch (ActivityNotFoundException e2) {
            try {
                a(context, cn.jpush.android.ad.a.a(str, 0), i, str2);
                return true;
            } catch (Throwable unused) {
                str3 = "start ActivityNotFoundException  fail=" + e2;
                Logger.d("JumpManager", str3);
                return false;
            }
        } catch (Throwable th) {
            str3 = "start uri fail=" + th;
            Logger.d("JumpManager", str3);
            return false;
        }
    }

    private boolean b(Context context, int i, String str, String str2, String str3) {
        try {
            Intent a2 = a(str);
            a2.setFlags(268435456);
            if (!TextUtils.isEmpty(str2)) {
                a2.setPackage(str2);
            }
            if (context.getPackageManager().resolveActivity(a2, 0) == null) {
                Logger.d("JumpManager", "deeplink is wrong, " + str);
                return false;
            }
            if (i == 1) {
                i = 2;
            }
            if (i != -1 && !TextUtils.isEmpty(str3)) {
                a(i, str3, a2);
            }
            b(context, a2);
            context.startActivity(a2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return l.b(str, b(), e);
        } catch (Throwable th) {
            Logger.dd("JumpManager", "checkJumpConfig rsa=" + th);
            return "";
        }
    }

    private void c(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            if (bundle != null) {
                c = bundle.getString("JPUSH_JUMP");
                Logger.d("JumpManager", "getJumpConfig config =" + c);
            }
        } catch (Throwable th) {
            Logger.d("JumpManager", "getJumpConfig =" + th.getMessage());
        }
    }

    public void a(Context context) {
        Logger.d("JumpManager", " init config");
        this.a = context;
        c(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    public void a(Context context, Intent intent) {
        String str;
        b(context);
        Logger.d("JumpManager", "third user click notification");
        try {
            String a2 = a(intent);
            Logger.d("JumpManager", "handleThirdNotificationClick msg content is= " + String.valueOf(a2));
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(a2);
            if (jSONObject.has("o-l-l")) {
                Bundle bundle = new Bundle();
                bundle.putString("aes", jSONObject.optString("aes"));
                JCoreHelper.openLog(context, bundle);
                return;
            }
            String optString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            byte optInt = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
            Logger.d("JumpManager", "通道：" + a(optInt));
            boolean has = jSONObject.has(JThirdPlatFormInterface.KEY_MSG_ID);
            boolean has2 = jSONObject.has(JThirdPlatFormInterface.KEY_ROM_TYPE);
            str = jSONObject.has("n_title");
            boolean has3 = jSONObject.has("n_content");
            Logger.d("JumpManager", "hasMsgid:" + has);
            Logger.d("JumpManager", "hasWhich:" + has2);
            Logger.d("JumpManager", "hasTitle:" + ((boolean) str));
            Logger.d("JumpManager", "hasContent:" + has3);
            try {
                if (has && has2 && str != 0 && has3) {
                    a(context, jSONObject);
                    cn.jpush.android.helper.c.a(context, optString, optInt, a2);
                    JSONObject optJSONObject = jSONObject.optJSONObject("n_intent");
                    jSONObject.remove("n_intent");
                    if (optJSONObject == null) {
                        Logger.d("JumpManager", "handleThirdNotificationClick n_intent is null,sendToUserReceiver");
                        a(context, jSONObject, optInt);
                        return;
                    }
                    String optString2 = optJSONObject.optString("n_url", "");
                    String optString3 = optJSONObject.optString("n_ssl", "");
                    int optInt2 = optJSONObject.optInt("n_type", 1);
                    Logger.d("JumpManager", "n_url:" + optString2);
                    Logger.d("JumpManager", "n_ssl:" + optString3);
                    Logger.d("JumpManager", "n_type:" + optInt2);
                    if (optInt2 != 3 && TextUtils.isEmpty(optString2)) {
                        Logger.d("JumpManager", "handleThirdNotificationClick url is null,sendToUserReceiver");
                        a(context, jSONObject, optInt);
                        return;
                    }
                    if (cn.jpush.android.cache.a.o(this.a)) {
                        Logger.d("JumpManager", "notification callback enable, sendToUserReceiver");
                        a(context, jSONObject, optInt);
                    }
                    String str2 = new String(Base64.decode(optString2, 0));
                    if (!TextUtils.isEmpty(optString2) && !a(context, optString2, optString3, optInt2)) {
                        Logger.e("JumpManager", "illegal jump,so return url_intent=" + str2);
                        cn.jpush.android.helper.c.a(optString, "", optInt, 1107L, context, a2, null);
                        return;
                    }
                    Logger.d("JumpManager", "url_intent:" + str2);
                    String jSONObject2 = jSONObject.toString();
                    Logger.d("JumpManager", "extraData:" + jSONObject2);
                    a(optInt2, this.A, str2, jSONObject2, "");
                    return;
                }
                Logger.d("JumpManager", "参数缺失");
            } catch (Throwable th) {
                th = th;
                Logger.w(str, "handleThirdNotificationClick  error : " + th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            str = "JumpManager";
        }
    }

    public void a(Context context, cn.jpush.android.d.d dVar) {
        b(context);
        try {
            Logger.d("JumpManager", "Notification to InApp click notification");
            cn.jpush.android.helper.c.a(dVar.d, 1601L, context);
            cn.jpush.android.k.a.a(context, dVar);
            cn.jpush.android.x.b.a(this.a, JPushInterface.ACTION_IN_APP_MSG_CLICK, dVar, (Intent) null, (String) null);
            cn.jpush.android.helper.c.a(dVar.d, a(dVar, (Intent) null, true) ? 1605L : 1606L, context);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationToInAppClick  error : " + th.getMessage());
        }
    }

    public void a(Context context, cn.jpush.android.d.d dVar, Intent intent) {
        b(context);
        try {
            Logger.d("JumpManager", "JG user click notification");
            if (dVar.m != 1) {
                if (dVar.ah == 0) {
                    cn.jpush.android.helper.c.a(dVar.d, 1000L, context);
                } else {
                    cn.jpush.android.helper.c.a(context, dVar.d, dVar.ah, (String) null);
                }
            }
            cn.jpush.android.k.a.a(context, dVar);
            a(dVar, intent, false);
        } catch (Throwable th) {
            Logger.w("JumpManager", "handleNotificationClick  error : " + th.getMessage());
        }
    }

    public boolean a(Context context, int i, String str, String str2, String str3) {
        boolean b;
        if (TextUtils.isEmpty(str)) {
            Logger.d("JumpManager", "jumpDeepLink link uri is empty");
            return false;
        }
        try {
            Logger.d("JumpManager", "jumpDeepLink url:" + str);
            if (str.startsWith("http")) {
                b = b(context, i, str, str3);
            } else {
                Logger.d("JumpManager", "jumpDeepLink intent:" + str);
                b = b(context, i, str, str2, str3);
            }
            return b;
        } catch (Throwable th) {
            Logger.d("JumpManager", "jumpDeepLink start fail uri error:" + th.getMessage());
            return false;
        }
    }
}