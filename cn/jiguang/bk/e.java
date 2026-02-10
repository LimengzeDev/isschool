package cn.jiguang.bk;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.android.IDataShare;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;
import java.util.HashMap;
import java.util.Map;

public class e {
    private static e a;
    private static Map<String, String> b = new HashMap();

    private e() {
    }

    private Bundle a(String str, String str2, Bundle bundle, String str3) {
        String str4 = str + "." + str2;
        try {
            IDataShare dataShare = DataShare.getInstance(str3);
            if (dataShare == null) {
                cn.jiguang.bq.d.c("JMessenger", str3 + "'s aidl not found, " + str4);
                return null;
            }
            cn.jiguang.bq.d.c("JMessenger", "sendByAidl, " + str4);
            if ("INTERNAL_API".equals(str)) {
                return dataShare.execute(str, str2, bundle);
            }
            dataShare.onAction(str, str2, bundle);
            return new Bundle();
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JMessenger", "sendByAidl, " + str4 + ", e=" + th);
            return null;
        }
    }

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    private static String a(Context context, String str) {
        StringBuilder sb;
        String str2 = b.get(str);
        if (TextUtils.isEmpty(str2)) {
            String str3 = context.getPackageName() + JConstants.DATA_PROVIDER_SUFFIX;
            ProviderInfo a2 = cn.jiguang.f.a.a(context, context.getPackageName(), str3);
            if (str.equals(a2 != null ? a2.processName : null)) {
                sb = new StringBuilder();
            } else {
                str3 = context.getPackageName() + ".DownloadProvider";
                ProviderInfo a3 = cn.jiguang.f.a.a(context, context.getPackageName(), str3);
                if (!str.equals(a3 != null ? a3.processName : null)) {
                    return "";
                }
                sb = new StringBuilder();
            }
            sb.append("content://");
            sb.append(str3);
            sb.append("/");
            String sb2 = sb.toString();
            b.put(str, sb2);
            return sb2;
        }
        return str2;
    }

    private boolean a(Context context, Class cls, String str, Bundle bundle) {
        Intent intent;
        if (cls == null) {
            return false;
        }
        String str2 = cls.getName() + "." + str;
        try {
            intent = new Intent();
            intent.setClass(context, cls);
            intent.setAction(str);
            intent.setPackage(context.getPackageName());
            if (bundle != null) {
                intent.putExtras(bundle);
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JMessenger", "sendByComponent, " + str2 + " e=" + th);
        }
        if (BroadcastReceiver.class.isAssignableFrom(cls)) {
            context.sendBroadcast(intent);
            cn.jiguang.bq.d.c("JMessenger", "sendByReceiver, " + str2);
            return true;
        }
        if (Service.class.isAssignableFrom(cls)) {
            if (context.startService(intent) != null) {
                cn.jiguang.bq.d.c("JMessenger", "sendByService, " + str2);
                return true;
            }
            cn.jiguang.bq.d.i("JMessenger", "startService, " + str2 + ", can't find component");
        }
        return false;
    }

    private Bundle b(Context context, String str, String str2, Bundle bundle, String str3) {
        String str4 = str + "." + str2;
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                String a2 = a(context, str3);
                if (TextUtils.isEmpty(a2)) {
                    cn.jiguang.bq.d.c("JMessenger", "uri is null, check provider config");
                    return null;
                }
                Uri parse = Uri.parse(a2);
                cn.jiguang.bq.d.c("JMessenger", "sendByProvider, uri=" + a2 + ", " + str4);
                return context.getContentResolver().call(parse, str, str2, bundle);
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("JMessenger", "provider call:" + th);
            return null;
        }
    }

    public Bundle a(Context context, String str, String str2, Bundle bundle, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String a2 = cn.jiguang.f.a.a(context);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        if (a2.equals(str3)) {
            return b(context, str, str2, bundle);
        }
        Bundle a3 = a(str, str2, bundle, str3);
        if (a3 != null) {
            return a3;
        }
        Bundle b2 = b(context, str, str2, bundle, str3);
        if (b2 != null) {
            return b2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #0 {all -> 0x0066, blocks: (B:17:0x0057, B:20:0x005f), top: B:27:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Context context, String str, String str2, Bundle bundle) {
        Class<?> cls;
        String str3 = str + "." + str2;
        String str4 = null;
        try {
            cls = Class.forName(str);
            try {
                if (Service.class.isAssignableFrom(cls)) {
                    str4 = cn.jiguang.f.a.a(context, str);
                } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                    str4 = cn.jiguang.f.a.b(context, str);
                }
            } catch (Throwable th) {
                th = th;
                cn.jiguang.bq.d.c("JMessenger", str3 + " meet e:" + th);
                Class<?> cls2 = cls;
                if (a(context, str, str2, bundle, str4) == null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cls = null;
        }
        Class<?> cls22 = cls;
        try {
        } catch (Throwable th3) {
            cn.jiguang.bq.d.i("JMessenger", "send, " + str3 + " meet e:" + th3);
        }
        if (a(context, str, str2, bundle, str4) == null) {
            return true;
        }
        if (a(context, cls22, str2, bundle)) {
            return true;
        }
        cn.jiguang.bq.d.l("JMessenger", "send all failed, " + str3);
        return false;
    }

    public Bundle b(Context context, String str, String str2, Bundle bundle) {
        try {
            cn.jiguang.bq.d.c("JMessenger", "directHandle, " + str + "." + str2);
            if ("INTERNAL_API".equals(str)) {
                if (str2.equals("isTcpLoggedIn")) {
                    boolean d = cn.jiguang.bx.h.a().d();
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("state", d);
                    return bundle2;
                } else if (!"cmd_event_bundle".equals(str2)) {
                    cn.jiguang.bq.d.l("JMessenger", "directHandle, not support " + str + "." + str2);
                    return null;
                } else {
                    int i = bundle.getInt("cmd_event_bundle_cmd");
                    String string = bundle.getString("cmd_event_bundle_action");
                    String string2 = bundle.getString("cmd_event_bundle_sdk_type");
                    Bundle bundle3 = bundle.getBundle("cmd_event_bundle_bundle");
                    cn.jiguang.bq.d.c("JMessenger", "cmd:" + i + ",act:" + string + ",sdkType:" + string2 + ",bundleBundle:" + bundle3);
                    Object onEvent = JCoreManager.onEvent(context, string2, i, string, bundle3, new Object[0]);
                    if (onEvent instanceof Bundle) {
                        return (Bundle) onEvent;
                    }
                    return null;
                }
            }
            Class<?> cls = Class.forName(str);
            if (!BroadcastReceiver.class.isAssignableFrom(cls) && !Service.class.isAssignableFrom(cls)) {
                cn.jiguang.bq.d.l("JMessenger", "directHandle, not support " + str + "." + str2);
                return null;
            } else if (JCommonService.class.isAssignableFrom(cls)) {
                cn.jiguang.bq.d.c("JMessenger", "JCommonService handle succeed," + str + "." + str2);
                JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 2, true, str2, bundle, new Object[0]);
                return new Bundle();
            } else {
                Intent intent = new Intent(str2);
                intent.setClass(context, cls);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                intent.setPackage(context.getPackageName());
                intent.addCategory(context.getPackageName());
                if (PushReceiver.class.isAssignableFrom(cls)) {
                    cn.jiguang.bq.d.c("JMessenger", "PushReceiver handle succeed," + str + "." + str2);
                    ActionManager.getInstance().handleMessage(context, bundle != null ? bundle.getString("sdktype") : null, intent);
                } else if (BroadcastReceiver.class.isAssignableFrom(cls)) {
                    cn.jiguang.bq.d.c("JMessenger", "Receiver onReceive," + str + "." + str2);
                    ((BroadcastReceiver) cls.newInstance()).onReceive(context, intent);
                } else {
                    cn.jiguang.bq.d.c("JMessenger", "Service onStartCommand," + str + "." + str2);
                    ((Service) cls.newInstance()).onStartCommand(intent, 0, 0);
                }
                return new Bundle();
            }
        } catch (Throwable th) {
            cn.jiguang.bq.d.l("JMessenger", "directHandle e:" + th);
            return null;
        }
    }
}