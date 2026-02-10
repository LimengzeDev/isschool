package cn.jpush.android.l;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ab.b;
import cn.jpush.android.ab.c;
import cn.jpush.android.ad.g;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.b.d;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushAction;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.local.JPushResponse;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.service.JPushMessageService;
import cn.jpush.android.service.SchedulerReceiver;
import cn.jpush.android.ups.UPSPushHelper;
import cn.jpush.android.x.f;
import cn.jpush.android.z.e;
import com.alipay.sdk.util.l;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class a extends JPushAction {
    private Boolean a;
    private Boolean b;
    private Context c;
    private cn.jpush.android.s.a d = new cn.jpush.android.s.a();

    private static JSONObject a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(byteBuffer.array());
            wrap.getLong();
            byte[] bArr = new byte[wrap.getShort()];
            wrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            Logger.d("JPushActionImpl", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            Logger.w("JPushActionImpl", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    private static void a(Context context, int i, long j) {
        if (i != 10) {
            if (i == 37) {
                d.a(context).a(j, JPushInterface.ErrorCode.TIMEOUT, null);
                return;
            } else if (i != 38) {
                switch (i) {
                    case 26:
                        cn.jpush.android.helper.d.a().a(context, j, JPushInterface.ErrorCode.TIMEOUT);
                        return;
                    case 27:
                        cn.jpush.android.ac.a.a().b(context, j);
                        return;
                    case 28:
                    case 29:
                        break;
                    default:
                        return;
                }
            }
        }
        b.a(context, c.a().a(j), JPushInterface.ErrorCode.TIMEOUT, j);
    }

    private static void a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setMaxNotificationNum] bundle is bull");
            return;
        }
        int i = bundle.getInt("num");
        Logger.dd("JPushActionImpl", "action:setMaxNotificationNum :" + i);
        int b = f.b();
        Logger.v("JPushActionImpl", "number in queue: " + b);
        if (i < b) {
            int i2 = b - i;
            Logger.v("JPushActionImpl", "decreaseNotification:" + i2);
            cn.jpush.android.x.b.c(context, i2);
        }
        cn.jpush.android.cache.a.c(context, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void a(Context context, JPushResponse jPushResponse) {
        Logger.dd("JPushActionImpl", "action:handleMsg:" + jPushResponse);
        if (jPushResponse == null) {
            return;
        }
        int cmd = jPushResponse.getCmd();
        if (cmd == 3) {
            cn.jpush.android.z.c cVar = new cn.jpush.android.z.c(jPushResponse);
            if (cn.jpush.android.cache.a.d(context)) {
                Logger.d("JPushActionImpl", "JPush was stoped");
                if (cVar.a() != 20) {
                    return;
                }
            }
            cn.jpush.android.d.b.a(context, cVar);
            return;
        }
        if (cmd != 10 && cmd != 40) {
            switch (cmd) {
                case 25:
                    JSONObject a = a(jPushResponse.getBody());
                    if (a != null) {
                        switch (a.optInt("cmd")) {
                            case 56:
                                d.a(context).a(a);
                                return;
                            case 57:
                                return;
                            case 58:
                            default:
                                Logger.d("JPushActionImpl", "Unknown command for ctrl");
                                return;
                            case 59:
                                a(context, a);
                                return;
                            case 60:
                                cn.jpush.android.x.b.a(context, 2, true);
                                return;
                        }
                    }
                    return;
                case 26:
                    cn.jpush.android.z.a aVar = new cn.jpush.android.z.a(jPushResponse);
                    cn.jpush.android.helper.d.a().a(context, aVar.getRquestId(), aVar.a());
                    return;
                case 27:
                    cn.jpush.android.z.a aVar2 = new cn.jpush.android.z.a(jPushResponse);
                    if (aVar2.a() == 0) {
                        cn.jpush.android.ac.a.a().a(context, jPushResponse.getRquestId());
                        return;
                    } else {
                        cn.jpush.android.ac.a.a().a(context, jPushResponse.getRquestId(), aVar2.a());
                        return;
                    }
                case 28:
                case 29:
                    break;
                default:
                    switch (cmd) {
                        case 36:
                            d.a(context).a(new cn.jpush.android.n.b(jPushResponse));
                            return;
                        case 37:
                            d.a(context).a(jPushResponse.getRquestId(), 0, new cn.jpush.android.n.d(jPushResponse));
                            return;
                        case 38:
                            break;
                        default:
                            Logger.w("JPushActionImpl", "Unknown command for parsing inbound. Union AD cmd: " + jPushResponse.getCmd());
                            return;
                    }
            }
        }
        e eVar = new e(jPushResponse);
        int cmd2 = jPushResponse.getCmd();
        b.a(context, eVar.a(), cmd2 != 28 ? cmd2 != 38 ? cmd2 != 40 ? 2 : 4 : 3 : 1, jPushResponse.getRquestId(), eVar.a);
    }

    private static void a(Context context, JSONObject jSONObject) {
        try {
            String optString = jSONObject.getJSONObject("content").optString("ids");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            Logger.d("JPushActionImpl", "dealCancelNotification ids=" + optString);
            String[] split = optString.split(",");
            LinkedList linkedList = new LinkedList();
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    if (cn.jpush.android.x.d.a(context, str)) {
                        int a = cn.jpush.android.x.b.a(str, 0);
                        Logger.d("JPushActionImpl", "message id:" + str + " is in local history ,try cancel notificationID : " + a);
                        if (cn.jpush.android.x.b.a(context, a)) {
                            cn.jpush.android.x.b.d(context, a);
                            cn.jpush.android.helper.c.a(split.length == 2 ? split[1] : str, 1068L, context);
                        }
                    } else if (cn.jpush.android.x.d.a(context, str, null)) {
                        Logger.d("JPushActionImpl", "dealCancelNotification , do nothing ");
                    } else {
                        byte a2 = cn.jpush.android.ac.c.a().a(context, str);
                        Logger.d("JPushActionImpl", "message id:" + str + " may be ospush channel,try cancel by sdkType: " + ((int) a2));
                        if (a2 != -1) {
                            cn.jpush.android.helper.c.a(str, "", a2, 1069L, context);
                        }
                    }
                    linkedList.add(str);
                }
            }
            cn.jpush.android.q.a.a().a(context, optString);
            cn.jpush.android.x.d.a(context, linkedList);
        } catch (Throwable th) {
            Logger.w("JPushActionImpl", "dealCancelNotification e:" + th);
        }
    }

    private boolean a(Context context) {
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            Logger.ww("JPushActionImpl", "context is null");
            return false;
        }
        this.c = context.getApplicationContext();
        Boolean valueOf = Boolean.valueOf(cn.jpush.android.ad.a.g(context));
        this.a = valueOf;
        return valueOf.booleanValue();
    }

    private void b(Context context) {
        Logger.d("JPushActionImpl", "serviceInit...");
        try {
            if (this.b != null) {
                return;
            }
            int i = 1;
            this.b = true;
            int i2 = 2;
            if (JPushConstants.SUPPORT_DY && JConstants.SDK_VERSION_INT >= 220) {
                JCoreHelper.updateDy(context, 2);
            }
            cn.jpush.android.x.b.a(context, 0, true);
            g.a().a(context);
            c(context);
            Logger.d("JPushActionImpl", "google:false");
            int i3 = !TextUtils.isEmpty(JPushConstants.SDK_NAME) ? 2 : 0;
            if (JConstants.SDK_VERSION_INT < 220) {
                i = 0;
            }
            if (cn.jpush.android.m.a.a == JPushConstants.SDK_VERSION_CODE) {
                i2 = i;
            }
            Logger.d("JPushActionImpl", "custom:" + i3 + ",dynamic:" + i2);
            cn.jpush.android.x.e.a().a(context, null);
            JCoreHelper.reportSdkType(context, "push", i3, i2, cn.jpush.android.m.a.a);
            if (JPushConstants.canGetLbsInBackGround(context)) {
                d.a(context).a();
            }
            cn.jpush.android.p.b.a().a(context);
            cn.jpush.android.ab.a.a(context);
        } catch (Throwable unused) {
        }
    }

    private static void b(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setSilenceTime] bundle is bull");
            return;
        }
        String string = bundle.getString("time");
        Logger.dd("JPushActionImpl", "action:setSilenceTime pushTime:" + string);
        cn.jpush.android.cache.a.c(context, string);
    }

    private void c(Context context) {
        try {
            Class.forName("cn.jpush.android.dy.JPushThirdDyManager").getDeclaredMethod("update", Context.class).invoke(null, context);
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.w("JPushActionImpl", "[setPushTime] bundle is bull");
            return;
        }
        cn.jpush.android.cache.a.b(context, true);
        String string = bundle.getString("time");
        if (!Pattern.compile("([0-6]{0,7})_((([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3]))|(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])-)+(([0-9]|1[0-9]|2[0-3])\\^([0-9]|1[0-9]|2[0-3])))").matcher(string).matches()) {
            Logger.ee("JPushActionImpl", "Invalid time format - " + string);
            return;
        }
        String g = cn.jpush.android.cache.a.g(context);
        if (string.equals(g)) {
            Logger.dd("JPushActionImpl", "Already SetPushTime, give up - " + g);
            return;
        }
        Logger.dd("JPushActionImpl", "action:setPushTime pushTime:" + string);
        cn.jpush.android.cache.a.b(context, string);
    }

    @Override // cn.jpush.android.local.JPushAction
    public Object beforLogin(Context context, String str, int i, String str2) {
        String str3;
        a(context);
        if (context == null) {
            str3 = "context was null";
        } else if (!TextUtils.isEmpty(str2)) {
            if ("platformtype".equals(str2)) {
                if (i >= 16) {
                    return Byte.valueOf(cn.jpush.android.ac.c.a().e(context));
                }
            } else if ("platformregid".equals(str2)) {
                return cn.jpush.android.ac.c.a().f(context);
            }
            return null;
        } else {
            str3 = " filed name was empty";
        }
        Logger.e("JPushActionImpl", str3);
        return null;
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPopWinActivity(Context context) {
        return new cn.jpush.android.ui.b();
    }

    @Override // cn.jpush.android.local.JPushAction
    public ProxyActivityAction getPushActivity(Context context) {
        return new cn.jpush.android.ui.c();
    }

    @Override // cn.jpush.android.local.JPushAction
    public String getSdkVersion(String str) {
        return cn.jpush.android.m.a.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:225:0x054d, code lost:
        if (r0 == 2001) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x054f, code lost:
        if (r0 == 0) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0551, code lost:
        if (r0 != 2002) goto L290;
     */
    @Override // cn.jpush.android.local.JPushAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handleAction(Context context, String str, Object obj) {
        cn.jpush.android.d.d b;
        String str2;
        int i;
        Logger.d("JPushActionImpl", "handleAction:" + str);
        try {
            if (!a(context)) {
                Logger.ke("JPushActionImpl", "check config failed, will drop current action:" + str);
                return null;
            }
            Context context2 = context == null ? this.c : context;
            if (TextUtils.isEmpty(str)) {
                Logger.w("JPushActionImpl", "action is empty");
                return null;
            }
            cn.jpush.android.aa.a.a().a(context2, str);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (str.equals("init")) {
                b(context2);
                return null;
            } else if (str.equals("resume")) {
                if (cn.jpush.android.cache.a.b(context2, 0)) {
                    cn.jpush.android.x.b.a(context2, 2006, 1, "set failed");
                    return null;
                }
                cn.jpush.android.cache.a.a(context2, 0);
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
                return null;
            } else if (str.equals("stop")) {
                if (cn.jpush.android.cache.a.b(context2, 0)) {
                    cn.jpush.android.x.b.a(context2, 2007, 1, "set failed");
                    return null;
                }
                Logger.dd("JPushActionImpl", "The service is stopped, it will give up all the actions until you call resumePush method to resume the service");
                cn.jpush.android.x.b.a(context2, 2007, 0, "set success");
                cn.jpush.android.cache.a.a(context2, 1);
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                return null;
            } else if (str.equals("send_exception_stats")) {
                JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 106, null, bundle, new Object[0]);
                return null;
            } else if (str.equals("clear_all_notify")) {
                cn.jpush.android.x.b.a(context2);
                return null;
            } else if (str.equals("disable_push")) {
                cn.jpush.android.cache.a.b(context2, false);
                return null;
            } else if (str.equals("geo_interval")) {
                if (bundle != null) {
                    long j = bundle.getLong("interval", -1L);
                    if (j != -1) {
                        d.a(context2).a(j);
                        return null;
                    }
                    return null;
                }
                return null;
            } else if (str.equals("max_num")) {
                a(context2, bundle);
                return null;
            } else if (str.equals("set_mobile")) {
                cn.jpush.android.helper.d.a().a(context2, bundle);
                return null;
            } else if (str.equals("pushtime")) {
                c(context2, bundle);
                return null;
            } else if (str.equals("silenceTime")) {
                b(context2, bundle);
                return null;
            } else if (str.equals("geo_fence_max_num")) {
                if (bundle == null || (i = bundle.getInt("num", -1)) <= 0) {
                    return null;
                }
                d.a(context2).a(i);
                return null;
            } else if (str.equals("enable_lbs")) {
                if (bundle != null) {
                    boolean z = bundle.getBoolean("enable", true);
                    cn.jpush.android.cache.a.d(context2, z);
                    if (z) {
                        Logger.dd("JPushActionImpl", "lbs is enabled");
                        d.a(context2).a();
                        return null;
                    }
                    Logger.dd("JPushActionImpl", "lbs is disabled,stop geo");
                    d.a(context2).b();
                    return null;
                }
                return null;
            } else if (str.equals("enable_notification_callback")) {
                if (bundle != null) {
                    cn.jpush.android.cache.a.e(context2, bundle.getBoolean("enable", false));
                    return null;
                }
                return null;
            } else if (str.equals("enable_smart_push")) {
                if (bundle != null) {
                    boolean z2 = bundle.getBoolean("enable", true);
                    Logger.dd("JPushActionImpl", "smart push Enable 1" + z2);
                    if (cn.jpush.android.cache.a.p(context2) ^ z2) {
                        Logger.dd("JPushActionImpl", "smart push Enable" + z2);
                        cn.jpush.android.cache.a.f(context2, z2);
                        cn.jpush.android.helper.c.a(context2, z2);
                        return null;
                    }
                    return null;
                }
                return null;
            } else if (str.equals("third_enable")) {
                if (bundle != null) {
                    boolean z3 = bundle.getBoolean("enable", true);
                    boolean a = cn.jpush.android.m.a.a();
                    if (context2.getPackageName().equals(cn.jpush.android.ad.a.c(context2))) {
                        str2 = "third enable:" + z3;
                    } else {
                        str2 = "third enable:" + z3 + ",last :" + a;
                    }
                    Logger.dd("JPushActionImpl", str2);
                    try {
                        JPushConstants.THIRD_ENABLE = z3;
                    } catch (Throwable unused) {
                    }
                    if (z3) {
                        cn.jpush.android.ac.c.a().i(context2);
                        return null;
                    }
                    cn.jpush.android.ac.c.a().g(context2);
                    return null;
                }
                return null;
            } else if (str.equals("delete_geo_fence")) {
                if (bundle != null) {
                    String string = bundle.getString("id");
                    if (TextUtils.isEmpty(string)) {
                        return null;
                    }
                    d.a(context2).a(string);
                    return null;
                }
                return null;
            } else if (str.equals("set_badge")) {
                if (bundle != null) {
                    int i2 = bundle.getInt("num");
                    Sp.set(context2, Key.BadgeCurNum().set(Integer.valueOf(i2)));
                    cn.jpush.android.x.b.a(context2, (Notification) null, i2, i2);
                    return null;
                }
                return null;
            } else if (str.equals("msg")) {
                if (obj instanceof JPushResponse) {
                    a(context2, (JPushResponse) obj);
                    return null;
                }
                return null;
            } else if (str.equals("msg_time_out")) {
                if (bundle != null) {
                    a(context2, bundle.getInt("cmd", -1), bundle.getLong("rid", -1L));
                    return null;
                }
                return null;
            } else if (str.equals("tagalis")) {
                b.a(context2, bundle);
                return null;
            } else if (str.equals("add_local_notify")) {
                if (bundle != null) {
                    cn.jpush.android.v.a.a(context2).a(context2, (JPushLocalNotification) bundle.getSerializable("local_notify"));
                    return null;
                }
                return null;
            } else if (str.equals("rm_local_notify")) {
                if (bundle != null) {
                    cn.jpush.android.v.a.a(context2).a(context2, bundle.getLong("local_notify_ID"));
                    return null;
                }
                return null;
            } else if (str.equals("clear_local_notify")) {
                cn.jpush.android.v.a.a(context2).b(context2);
                return null;
            } else if (str.equals("show_local_notify")) {
                if (cn.jpush.android.cache.a.d(context2)) {
                    Logger.dd("JPushActionImpl", "push has stoped");
                    return null;
                } else if (bundle != null) {
                    String string2 = bundle.getString("local_notify_msg");
                    if (TextUtils.isEmpty(string2)) {
                        Logger.d("JPushActionImpl", "local message is empty");
                        return null;
                    }
                    cn.jpush.android.d.d a2 = cn.jpush.android.d.d.a(string2, context2.getPackageName(), JCoreHelper.getAppKey(context2), 0L);
                    if (a2 != null) {
                        a2.a(context2);
                        cn.jpush.android.x.b.a(context2, a2);
                        return null;
                    }
                    return null;
                } else {
                    return null;
                }
            } else {
                if (str.equals("set_custom_notify")) {
                    if (bundle != null) {
                        int i3 = bundle.getInt("buidler_id", -1);
                        String string3 = bundle.getString("buidler_string");
                        Logger.d("JPushActionImpl", "builderId:" + i3 + ",buildString:" + string3);
                        if (i3 < 0 || TextUtils.isEmpty(string3)) {
                            return null;
                        }
                        cn.jpush.android.cache.a.a(context2, i3 + "", string3);
                        return null;
                    }
                    return null;
                } else if ("third_push_upload_regid".equals(str)) {
                    if (bundle != null) {
                        cn.jpush.android.ac.c.a().b(context2, bundle);
                        return null;
                    }
                    return null;
                } else if (JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING.equals(str)) {
                    String string4 = bundle.getString("appId");
                    String string5 = bundle.getString("senderId");
                    String string6 = bundle.getString("JMessageExtra");
                    byte b2 = bundle.getByte(JThirdPlatFormInterface.KEY_PLATFORM);
                    Logger.d("JPushActionImpl", "appId:" + string4 + ",senderId:" + string5 + ",JMessageExtra:" + string6 + ", romType: " + ((int) b2));
                    if (TextUtils.isEmpty(string6)) {
                        return null;
                    }
                    if (TextUtils.isEmpty(string4)) {
                        string4 = context2.getPackageName();
                    }
                    cn.jpush.android.d.b.a(context2, 2, string6, string4, TextUtils.isEmpty(string5) ? JCoreHelper.getAppKey(context2) : string5, 0L, b2);
                    return null;
                } else if ("change_foreground".equals(str)) {
                    if (bundle != null) {
                        boolean z4 = bundle.getBoolean("foreground");
                        if (JPushConstants.isForeGround == -1 && z4) {
                            Logger.d("JPushActionImpl", "first in foreground");
                            d.a(context2).a();
                        }
                        JPushConstants.isForeGround = z4 ? 0 : 1;
                        Logger.d("JPushActionImpl", "change foregroud:" + JPushConstants.isForeGround);
                        if (z4) {
                            cn.jpush.android.x.b.a(context2, 1, false);
                            return null;
                        }
                        return null;
                    }
                    return null;
                } else if (str.equals("check_stop")) {
                    boolean d = cn.jpush.android.cache.a.d(context2);
                    cn.jpush.android.x.b.a(context2, 2003, d ? 1 : 0, d ? "stopped" : "not stop");
                    return null;
                } else if (str.equals("get_connection")) {
                    boolean isTcpConnected = JPushConstants.isTcpConnected();
                    cn.jpush.android.x.b.a(context2, (int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR, !isTcpConnected ? 1 : 0, isTcpConnected ? "connected" : "not connect");
                    return null;
                } else if (str.equals("get_rid")) {
                    cn.jpush.android.x.b.a(context2, (int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST, 0, JCoreHelper.getRegistrationID(context2));
                    return null;
                } else if ("jcore_on_event".equals(str)) {
                    if (bundle != null) {
                        int i4 = bundle.getInt(com.alipay.sdk.packet.e.p);
                        int i5 = bundle.getInt(JThirdPlatFormInterface.KEY_CODE);
                        String string7 = bundle.getString("msg");
                        Logger.d("JPushActionImpl", "eventType:" + i4 + ",code:" + i5 + ",msg:" + string7);
                        if (i4 != -1 && i4 != 0 && i4 != 1 && i4 != 2000 && i4 != 2001 && i4 != 2002) {
                            if (i4 == 19) {
                                cn.jpush.android.v.a.a(context2).d(context2);
                                return null;
                            } else if (i4 == 35) {
                                cn.jpush.android.x.b.a(context2, 2009, 0, "");
                                return null;
                            } else {
                                return null;
                            }
                        }
                        if (i4 == 2000) {
                            Sp.set(context2, Key.UPSRegister().set(false));
                            UPSPushHelper.upsCallBack(context2, 0, "ups.unregister", i5, string7);
                            return null;
                        }
                        Sp.set(context2, Key.UPSRegister().set(true));
                        if ((i5 != 1 && i4 == 2001) || i4 == 2002) {
                            UPSPushHelper.upsCallBack(context2, 0, "ups.register", i5, string7);
                            return null;
                        }
                        if (i4 == 0) {
                            UPSPushHelper.upsCallBack(context2, 0, "ups.register", i5, string7);
                        }
                        cn.jpush.android.x.b.a(context2, i4, i5, string7);
                        if (i4 != 1) {
                            if (i4 == -1) {
                                JPushConstants.setTcpConnected(false);
                                d.a(context2).d();
                                return null;
                            }
                            return null;
                        }
                        JPushConstants.setTcpConnected(true);
                        cn.jpush.android.ac.c.a().h(context2);
                        d.a(context2).c();
                        cn.jpush.android.aa.a.a().b();
                        c.a().a(context2);
                        return null;
                    }
                    return null;
                } else if ("handle_msg".equals(str)) {
                    if (obj instanceof Intent) {
                        Intent intent = (Intent) obj;
                        String action = intent.getAction();
                        Logger.dd("JPushActionImpl", "handle third message:" + action);
                        if (JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_REFRESSH_REGID.equals(action)) {
                            cn.jpush.android.ac.c.a().c(context2, intent != null ? intent.getExtras() : new Bundle());
                            return null;
                        }
                        return null;
                    }
                    return null;
                } else if ("third_init".equals(str)) {
                    cn.jpush.android.ac.c.a().a(context2, bundle);
                    return null;
                } else if ("third_resume".equals(str)) {
                    cn.jpush.android.ac.c.a().b(context2);
                    return null;
                } else if ("third_stop".equals(str)) {
                    cn.jpush.android.ac.c.a().d(context2);
                    return null;
                } else if ("third_all_notify".equals(str)) {
                    cn.jpush.android.ac.c.a().c(context2);
                    return null;
                } else if ("clear_by_id".equals(str)) {
                    if (bundle != null) {
                        cn.jpush.android.ac.c.a().a(context2, bundle.getInt("id"));
                        return null;
                    }
                    return null;
                } else if ("third_action".equals(str)) {
                    if (bundle != null) {
                        cn.jpush.android.ac.c.a().a(context2, bundle.getString("third_key_action"), bundle);
                        return null;
                    }
                    return null;
                } else if ("sync_fragment_life".equals(str)) {
                    if (bundle != null) {
                        String string8 = bundle.getString("activity_name");
                        boolean z5 = bundle.getBoolean("state");
                        try {
                            Activity a3 = cn.jpush.android.s.a.a(context2);
                            if (a3 == null) {
                                a3 = cn.jpush.android.ad.a.j(context2);
                            }
                            String canonicalName = a3 != null ? a3.getClass().getCanonicalName() : "";
                            if (!z5) {
                                cn.jpush.android.o.a.a().a(context2, canonicalName);
                                return null;
                            }
                            cn.jpush.android.o.a.a().a(context2, true, canonicalName + com.alipay.sdk.sys.a.b + string8);
                            return null;
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                    return null;
                } else if (SchedulerReceiver.DELAY_NOTIFY.equals(str)) {
                    cn.jpush.android.x.e.a().a(context2, null);
                    return null;
                } else if ("ups.turnOn".equals(str)) {
                    if (bundle != null) {
                        int i6 = bundle.getInt(UPSPushHelper.KEY_RID);
                        if (cn.jpush.android.cache.a.b(context2, 1)) {
                            UPSPushHelper.upsCallBack(context2, i6, "ups.turnOn", 1, JCoreHelper.getRegistrationID(context2));
                            return null;
                        }
                        UPSPushHelper.upsCallBack(context2, i6, "ups.turnOn", 0, JCoreHelper.getRegistrationID(context2));
                    }
                    cn.jpush.android.cache.a.a(context2, true);
                    JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 1, null, null, new Object[0]);
                    return null;
                } else if ("ups.unregister".equals(str)) {
                    return null;
                } else {
                    if ("ups.turnOff".equals(str)) {
                        if (bundle != null) {
                            int i7 = bundle.getInt(UPSPushHelper.KEY_RID);
                            if (cn.jpush.android.cache.a.b(context2, 1)) {
                                UPSPushHelper.upsCallBack(context2, i7, "ups.turnOff", 1, JCoreHelper.getRegistrationID(context2));
                                return null;
                            }
                            UPSPushHelper.upsCallBack(context2, i7, "ups.turnOff", 0, JCoreHelper.getRegistrationID(context2));
                        }
                        cn.jpush.android.cache.a.a(context2, false);
                        JCoreManager.onEvent(context2, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                        return null;
                    } else if ("handle_cache_message".equals(str)) {
                        cn.jpush.android.q.a.a().a(context2);
                        return null;
                    } else if ("sync_target".equals(str)) {
                        if (bundle != null) {
                            cn.jpush.android.q.a.a().b(context2, bundle.getString("targert"));
                            return null;
                        }
                        return null;
                    } else if ("sync_view_show_success".equals(str)) {
                        if (bundle != null) {
                            cn.jpush.android.q.a.a().a(context2, bundle.getBoolean(l.c));
                            return null;
                        }
                        return null;
                    } else if (!"handle_notify_inapp_message".equals(str)) {
                        if (!"set_third_token".equals(str) || bundle == null) {
                            return null;
                        }
                        cn.jpush.android.ac.c.a().b(context2, bundle.getString("third_token"));
                        return null;
                    } else if (bundle != null) {
                        String string9 = bundle.getString("content");
                        if (TextUtils.isEmpty(string9) || (b = cn.jpush.android.d.d.b(string9)) == null) {
                            return null;
                        }
                        cn.jpush.android.q.a.a().a(context2, b);
                        return null;
                    } else {
                        return null;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("JPushActionImpl", "handleAction failed:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void handleNotificationIntent(Context context, Intent intent) {
        if (cn.jpush.android.x.b.a(context, intent)) {
            cn.jpush.android.d.d b = cn.jpush.android.x.b.b(context, intent);
            Logger.i("JPushActionImpl", "handleNotificationIntent:" + b);
            if (b == null) {
                g.a().a(context, intent);
                Logger.i("JPushActionImpl", "handleNotificationIntent handleOpenClick");
            } else if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                g.a().a(context, b, intent);
            } else {
                cn.jpush.android.x.b.a(context, intent.getAction(), b, intent);
            }
        }
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onActivityLifeCallback(final Activity activity, final String str) {
        JCoreHelper.futureExecutor(null, new Runnable() { // from class: cn.jpush.android.l.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str2 = str;
                    char c = 65535;
                    switch (str2.hashCode()) {
                        case -1897185151:
                            if (str2.equals("started")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1884319283:
                            if (str2.equals("stopped")) {
                                c = 3;
                                break;
                            }
                            break;
                        case -995321554:
                            if (str2.equals("paused")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1097547223:
                            if (str2.equals("resumed")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1986762265:
                            if (str2.equals("destroyed")) {
                                c = 4;
                                break;
                            }
                            break;
                    }
                    if (c == 0) {
                        a.this.d.b(activity);
                    } else if (c == 1) {
                        a.this.d.c(activity);
                    } else if (c == 2) {
                        a.this.d.d(activity);
                    } else if (c == 3) {
                        a.this.d.e(activity);
                    } else if (c != 4) {
                    } else {
                        a.this.d.f(activity);
                    }
                } catch (Throwable th) {
                    Logger.w("JPushActionImpl", "onActivityLifeCallback failed. " + th.getMessage());
                }
            }
        });
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_CLICK);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onInAppMessageShow(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_IN_APP_MSG_SHOW);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onJPushMessageReceive(Context context, JPushMessageService jPushMessageService, Intent intent) {
        cn.jpush.android.helper.a.a().a(context, jPushMessageService, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMessage(Context context, CustomMessage customMessage) {
        cn.jpush.android.helper.a.a(context, customMessage);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onMultiAction(Context context, Intent intent) {
        cn.jpush.android.helper.a.a(context, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_RECEIVED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        cn.jpush.android.helper.a.a(context, notificationMessage, JPushInterface.ACTION_NOTIFICATION_OPENED);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void onTagAliasResponse(Context context, long j, int i, Intent intent) {
        cn.jpush.android.ab.d.a().a(context.getApplicationContext(), j, i, intent);
    }

    @Override // cn.jpush.android.local.JPushAction
    public void setAliasAndTags(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        b.a(context, str, set, callBackParams);
    }
}