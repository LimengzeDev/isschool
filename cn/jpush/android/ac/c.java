package cn.jpush.android.ac;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.ad.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.data.JPushConfig;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.PushReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class c {
    private static String a = "exception_type";
    private static c f;
    private Bundle d;
    private boolean e;
    private static Map<String, Byte> c = new HashMap();
    private static final Object g = new Object();
    private String h = null;
    private List<JThirdPlatFormInterface> b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a {
        String a;
        int b;
        String c;
        byte d;

        a() {
        }

        public String toString() {
            return "ThirdMessage{msgid='" + this.a + "', notiId=" + this.b + ", content='" + this.c + "', platform=" + ((int) this.d) + '}';
        }
    }

    static {
        c.put("cn.jpush.android.thirdpush.meizu.MeizuPushManager", (byte) 3);
        c.put("cn.jpush.android.thirdpush.xiaomi.XMPushManager", (byte) 1);
        c.put("cn.jpush.android.thirdpush.huawei.HWPushManager", (byte) 2);
        c.put("cn.jpush.android.thirdpush.fcm.FCMPushManager", (byte) 8);
        c.put("cn.jpush.android.thridpush.oppo.OPushManager", (byte) 4);
        c.put("cn.jpush.android.thirdpush.vivo.VivoPushManager", (byte) 5);
        c.put("cn.jpush.android.thirdpush.honor.HonorPushManager", (byte) 7);
        c.put(cn.jpush.android.asus.b.class.getName(), (byte) 6);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a a(Bundle bundle) {
        a aVar;
        if (bundle != null) {
            aVar = new a();
            aVar.c = bundle.getString("data");
            aVar.a = bundle.getString(JThirdPlatFormInterface.KEY_MSG_ID);
            aVar.b = bundle.getInt(JThirdPlatFormInterface.KEY_NOTI_ID, 0);
            aVar.d = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) -1).byteValue();
        } else {
            aVar = null;
        }
        Logger.d("ThirdPushManager", "parse third messgae:" + aVar);
        return aVar;
    }

    public static c a() {
        if (f == null) {
            synchronized (g) {
                if (f == null) {
                    f = new c();
                }
            }
        }
        return f;
    }

    private void a(Context context, byte b, String str, boolean z) {
        Logger.d("ThirdPushManager", "sendUpdateRegIDRequest, WhichPlatform:" + ((int) b) + ",regID:" + str);
        Sp.set(context, Key.ThirdPush_RegUpload(b).set(false));
        Sp.set(context, Key.ThirdPush_RegID(b).set(str));
        cn.jpush.android.ac.a.a().a(context, b, str, z);
    }

    private void a(Context context, JThirdPlatFormInterface jThirdPlatFormInterface) {
        if (jThirdPlatFormInterface == null || !jThirdPlatFormInterface.isNeedClearToken(context)) {
            return;
        }
        byte romType = jThirdPlatFormInterface.getRomType(context);
        Sp.set(context, Key.ThirdPush_RegUpload(romType).set(false));
        Sp.set(context, Key.ThirdPush_RegID(romType).set(null));
    }

    private void a(Context context, JThirdPlatFormInterface jThirdPlatFormInterface, String str) {
        Logger.d("ThirdPushManager", "sendBroadCastToUploadToken:" + str);
        try {
            Intent intent = new Intent(context, PushReceiver.class);
            intent.setAction(str);
            Bundle bundle = new Bundle();
            bundle.putString("sdktype", JPushConstants.SDK_TYPE);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, jThirdPlatFormInterface.getRomType(context));
            intent.putExtras(bundle);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "send " + str + " failed:" + th);
        }
    }

    private byte b() {
        try {
            String lowerCase = cn.jpush.android.ad.a.c().toLowerCase();
            if (!lowerCase.contains("xiaomi") && !lowerCase.contains("blackshark")) {
                if (lowerCase.contains("huawei")) {
                    return (byte) 2;
                }
                if (lowerCase.contains("meizu")) {
                    return (byte) 3;
                }
                if (!lowerCase.contains("oppo") && !lowerCase.contains("realme") && !lowerCase.contains("oneplus")) {
                    if (lowerCase.contains("vivo")) {
                        return (byte) 5;
                    }
                    return lowerCase.contains("honor") ? (byte) 7 : (byte) 0;
                }
                return (byte) 4;
            }
            return (byte) 1;
        } catch (Throwable unused) {
            return (byte) 0;
        }
    }

    private void b(Context context, byte b, String str) {
        Logger.ki("ThirdPushManager", "[uploadInService] regid:" + str + ",romtype:" + ((int) b));
        a(context);
        if (!TextUtils.isEmpty(this.h)) {
            a(context, b, str, false);
            return;
        }
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
            if (jThirdPlatFormInterface.getRomType(context) == b) {
                a(context, jThirdPlatFormInterface);
                a(context, b, str, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Context context, Bundle bundle) {
        try {
            if (cn.jpush.android.m.a.a()) {
                if (context == null) {
                    context = JPushConstants.mApplicationContext;
                }
                if (context == null) {
                    Logger.e("ThirdPushManager", "context was null");
                    return;
                }
                a(context);
                bundle.putString(a, "1");
                JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "send_exception_stats", bundle);
            }
        } catch (Throwable unused) {
        }
    }

    private void j(Context context) {
        Object newInstance;
        Logger.d("ThirdPushManager", "[loadThirdPush]");
        if (!JCoreHelper.isAuth(context)) {
            Logger.w("ThirdPushManager", "user don't auth, so return init");
            return;
        }
        for (Map.Entry<String, Byte> entry : c.entrySet()) {
            try {
                Class classInPlugin = entry.getValue().byteValue() == 6 ? ActionHelper.getInstance().getClassInPlugin(entry.getKey()) : null;
                if (classInPlugin == null) {
                    classInPlugin = Class.forName(entry.getKey(), false, context.getClassLoader());
                }
                if (classInPlugin != null && (newInstance = classInPlugin.newInstance()) != null && (newInstance instanceof JThirdPlatFormInterface)) {
                    ((JThirdPlatFormInterface) newInstance).init(context);
                    if (((JThirdPlatFormInterface) newInstance).isSupport(context)) {
                        this.b.add((JThirdPlatFormInterface) newInstance);
                    } else {
                        Byte value = entry.getValue();
                        Sp.set(context, Key.ThirdPush_RegID(value.byteValue()).set(null));
                        Sp.set(context, Key.ThirdPush_RegUpload(value.byteValue()).set(false));
                    }
                }
            } catch (Throwable th) {
                Byte value2 = entry.getValue();
                Sp.set(context, Key.ThirdPush_RegID(value2.byteValue()).set(null));
                Sp.set(context, Key.ThirdPush_RegUpload(value2.byteValue()).set(false));
                if ((th instanceof RuntimeException) && th.getMessage().contains("Please check") && JCoreManager.getDebugMode()) {
                    if (cn.jpush.android.m.a.c >= 238) {
                        JCoreHelper.futureExecutor(context, new f("ThirdPushManager#loadThirdPush") { // from class: cn.jpush.android.ac.c.1
                            @Override // cn.jpush.android.ad.f
                            public void a() {
                                throw new RuntimeException(th);
                            }
                        });
                    } else {
                        new Thread(new Runnable() { // from class: cn.jpush.android.ac.c.2
                            @Override // java.lang.Runnable
                            public void run() {
                                throw new RuntimeException(th);
                            }
                        }).start();
                    }
                }
                Logger.w("ThirdPushManager", "loadThirdPush error:" + th.getMessage());
            }
        }
        if (Build.VERSION.SDK_INT < 26 || this.b.isEmpty()) {
            return;
        }
        cn.jpush.android.x.a.a(context);
    }

    private byte k(Context context) {
        try {
            byte b = b();
            if (b != 0) {
                if (b == 2) {
                    return (byte) 66;
                }
                return b;
            }
            return (byte) 0;
        } catch (Throwable unused) {
            return (byte) 0;
        }
    }

    public byte a(Context context, String str) {
        if (cn.jpush.android.m.a.a()) {
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                byte romType = jThirdPlatFormInterface.getRomType(context);
                if (romType == 1) {
                    int nofiticationID = JThirdPlatFormInterface.getNofiticationID(str, romType);
                    Logger.d("ThirdPushManager", "clearThirdNotificaiton msgid:" + str + ",  romType:" + ((int) romType) + " , notificationId:" + nofiticationID);
                    jThirdPlatFormInterface.clearNotification(context, nofiticationID);
                    return romType;
                }
            }
            return (byte) -1;
        }
        return (byte) -1;
    }

    public synchronized void a(Context context) {
        if (this.e) {
            return;
        }
        if (context == null) {
            return;
        }
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("loadByJPush", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
        j(context);
        this.e = true;
    }

    public void a(Context context, byte b, String str) {
        if (cn.jpush.android.m.a.a()) {
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            if (context == null) {
                Logger.e("ThirdPushManager", "context was null");
                return;
            }
            Logger.ii("ThirdPushManager", "uploadRegID regid:" + str);
            a(context);
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, b);
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "third_push_upload_regid", bundle);
        }
    }

    public void a(Context context, int i) {
        if (cn.jpush.android.m.a.a()) {
            a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                jThirdPlatFormInterface.clearNotification(context, i);
            }
        }
    }

    public void a(Context context, int i, String str) {
        try {
            Logger.dd("ThirdPushManager", "[callBackTokenToUser] platform:" + i + ",token:" + str);
            Bundle bundle = new Bundle();
            bundle.putInt(JThirdPlatFormInterface.KEY_PLATFORM, i);
            bundle.putString(JThirdPlatFormInterface.KEY_TOKEN, str);
            cn.jpush.android.x.b.a(context, 10000, 0, "", bundle);
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "callBackTokenToUser failed:" + th.getMessage());
        }
    }

    public void a(Context context, Bundle bundle) {
        if (cn.jpush.android.m.a.a()) {
            if (!JCoreHelper.isAuth(context)) {
                Logger.e("ThirdPushManager", "register user don't auth, so return init");
                return;
            }
            a(context);
            if (cn.jpush.android.cache.a.d(context.getApplicationContext())) {
                Logger.d("ThirdPushManager", "push has close");
                return;
            }
            if (bundle != null) {
                try {
                    JPushConfig jPushConfig = (JPushConfig) bundle.getSerializable("config");
                    bundle.putString("MEIZU_APPID", jPushConfig.getMzAppId());
                    bundle.putString("MEIZU_APPKEY", jPushConfig.getMzAppKey());
                    bundle.putString("OPPO_APPKEY", jPushConfig.getOppoAppKey());
                    bundle.putString("OPPO_APPID", jPushConfig.getOppoAppId());
                    bundle.putString("OPPO_APPSECRET", jPushConfig.getOppoAppSecret());
                    bundle.putString("XIAOMI_APPID", jPushConfig.getXmAppId());
                    bundle.putString("XIAOMI_APPKEY", jPushConfig.getXmAppKey());
                } catch (Throwable unused) {
                }
            }
            this.d = bundle;
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                try {
                    jThirdPlatFormInterface.register(context, bundle);
                } catch (Throwable th) {
                    Logger.ww("ThirdPushManager", "Third push register failed#", th);
                }
            }
        }
    }

    public void a(final Context context, final String str, final Bundle bundle) {
        try {
            Logger.dd("ThirdPushManager", "doAction,action:" + str + ",bundle:" + bundle + ",enable:" + cn.jpush.android.m.a.a());
            if (cn.jpush.android.m.a.a()) {
                JCoreHelper.majorExecutor(context, "ThirdPushManager", new f("ThirdPushManager#doAction") { // from class: cn.jpush.android.ac.c.3
                    @Override // cn.jpush.android.ad.f
                    public void a() {
                        Bundle bundle2;
                        try {
                            if (!TextUtils.isEmpty(str)) {
                                if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED)) {
                                    a a2 = c.this.a(bundle);
                                    if (a2 != null) {
                                        b.a(context, a2.c, a2.a, a2.b, a2.d, 1);
                                    }
                                } else if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED)) {
                                    a a3 = c.this.a(bundle);
                                    if (a3 != null) {
                                        b.a(context, a3.c, a3.a, a3.b, a3.d, 0);
                                    }
                                } else if (str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW)) {
                                    a a4 = c.this.a(bundle);
                                    if (a4 != null) {
                                        b.a(context, a4.c, a4.a, a4.b, a4.d, 2);
                                    }
                                } else if (!str.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_SHOW)) {
                                    if (str.equals(JThirdPlatFormInterface.ACTION_REGISTER_TOKEN)) {
                                        Bundle bundle3 = bundle;
                                        if (bundle3 != null) {
                                            c.this.a(context, bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) -1).byteValue(), bundle3.getString(JThirdPlatFormInterface.KEY_TOKEN));
                                        }
                                    } else if (str.equals(JThirdPlatFormInterface.ACTION_SEND_EXCEPTION) && (bundle2 = bundle) != null) {
                                        c.this.d(context, bundle2);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            Logger.ww("ThirdPushManager", "doAction failed internal:" + th.getMessage());
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "doAction failed:" + th.getMessage());
        }
    }

    public void b(Context context) {
        if (cn.jpush.android.m.a.a()) {
            a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                jThirdPlatFormInterface.resumePush(context);
            }
        }
    }

    public void b(Context context, Bundle bundle) {
        if (context == null) {
            context = JPushConstants.mApplicationContext;
        }
        if (context == null) {
            Logger.e("ThirdPushManager", "context was null");
        } else if (bundle == null) {
            Logger.ww("ThirdPushManager", "bundle is null");
        } else {
            b(context, bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 0).byteValue(), bundle.getString(JThirdPlatFormInterface.KEY_TOKEN));
        }
    }

    public void b(Context context, String str) {
        Logger.d("ThirdPushManager", "uploadThirdTokenFromUser：" + str);
        if (TextUtils.isEmpty(str)) {
            g(context);
            this.h = null;
            return;
        }
        byte b = b();
        Logger.d("ThirdPushManager", "uploadThirdTokenFromUser platform：" + ((int) b));
        if (b != 0) {
            a(context, b, str);
            this.h = str;
            Logger.d("ThirdPushManager", "uploadThirdTokenFromUser third_token_from_user：" + this.h);
        }
    }

    public void c(Context context) {
        if (cn.jpush.android.m.a.a()) {
            a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                jThirdPlatFormInterface.clearAllNotification(context);
            }
        }
    }

    public void c(Context context, Bundle bundle) {
        if (!cn.jpush.android.m.a.a()) {
            Logger.dd("ThirdPushManager", "[refreshToken] third disabled");
            return;
        }
        a(context);
        byte byteValue = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) -1).byteValue();
        if (byteValue <= 0) {
            Logger.w("ThirdPushManager", "refreshToken romtype is <= 0");
            return;
        }
        Logger.dd("ThirdPushManager", "[refreshToken] romType: " + ((int) byteValue));
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
            if (jThirdPlatFormInterface.getRomType(context) == byteValue) {
                String token = jThirdPlatFormInterface.getToken(context);
                if (!TextUtils.isEmpty(token)) {
                    a(context, byteValue, token);
                } else if (!JCoreHelper.isAuth(context)) {
                    Logger.w("ThirdPushManager", "user don't auth, so return init");
                    return;
                } else {
                    jThirdPlatFormInterface.register(context, this.d);
                }
            }
        }
    }

    public void d(Context context) {
        if (cn.jpush.android.m.a.a()) {
            a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                jThirdPlatFormInterface.stopPush(context);
            }
        }
    }

    public byte e(Context context) {
        int i;
        byte b = 0;
        if (cn.jpush.android.m.a.a()) {
            a(context);
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                byte romType = jThirdPlatFormInterface.getRomType(context);
                b = (byte) (b | romType);
                byte b2 = romType;
                String str = (String) Sp.get(context, Key.ThirdPush_RegID(b2));
                boolean booleanValue = ((Boolean) Sp.get(context, Key.ThirdPush_RegUpload(b2))).booleanValue();
                if (jThirdPlatFormInterface.getRomType(context) == 8) {
                    b = (byte) (b | 8);
                    if (booleanValue && !TextUtils.isEmpty(str)) {
                        i = b | 32;
                        b = (byte) i;
                    }
                } else {
                    if (jThirdPlatFormInterface.getRomType(context) == 2) {
                        b = (byte) (b | 64);
                    }
                    if (!booleanValue || TextUtils.isEmpty(str)) {
                        i = b | 128;
                        b = (byte) i;
                    }
                }
            }
            Logger.d("ThirdPushManager", "getRomType,romType:" + ((int) b));
            if (b == 0) {
                byte k = k(context);
                Logger.d("ThirdPushManager", "getRomTypeByMANUFACTURER,romType:" + ((int) k));
                return k;
            }
            return b;
        }
        return (byte) 0;
    }

    public String f(Context context) {
        if (cn.jpush.android.m.a.a()) {
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                if (jThirdPlatFormInterface.getRomType(context) != 8) {
                    return (String) Sp.get(context, Key.ThirdPush_RegID(jThirdPlatFormInterface.getRomType(context)));
                }
            }
            return this.h;
        }
        return null;
    }

    public void g(Context context) {
        try {
            List<JThirdPlatFormInterface> list = this.b;
            if (list != null && !list.isEmpty()) {
                for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                    a(context, jThirdPlatFormInterface.getRomType(context), null, true);
                }
                return;
            }
            Map<String, Byte> map = c;
            if (map != null) {
                for (Byte b : map.values()) {
                    Sp.set(context, Key.ThirdPush_RegUpload(b.byteValue()).set(false));
                    Sp.set(context, Key.ThirdPush_RegID(b.byteValue()).set(null));
                }
            }
            a(context, b(), null, true);
        } catch (Throwable unused) {
        }
    }

    public void h(Context context) {
        if (cn.jpush.android.m.a.a()) {
            if (context == null) {
                context = JPushConstants.mApplicationContext;
            }
            if (context == null) {
                Logger.e("ThirdPushManager", "context was null");
                return;
            }
            a(context);
            Logger.ii("ThirdPushManager", "uploadRegIdAfterLogin");
            List<JThirdPlatFormInterface> list = this.b;
            if (list == null || list.size() <= 0) {
                if (TextUtils.isEmpty(this.h)) {
                    return;
                }
                b(context, this.h);
                return;
            }
            for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
                a(context, jThirdPlatFormInterface, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID);
            }
        }
    }

    public void i(Context context) {
        Logger.dd("ThirdPushManager", "reRegisterInPushReceiver");
        a(context);
        for (JThirdPlatFormInterface jThirdPlatFormInterface : this.b) {
            a(context, jThirdPlatFormInterface, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID);
        }
    }
}