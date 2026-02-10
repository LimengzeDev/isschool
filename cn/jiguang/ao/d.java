package cn.jiguang.ao;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ah.a;
import com.amap.api.services.core.AMapException;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import org.json.JSONObject;

public class d {
    private static long a;

    public static Object a(final Context context, String str, final Object obj) {
        char c;
        String str2;
        String str3;
        try {
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JCommonActionHelper", "onEvent throwable:" + th.getMessage());
        }
        if (context == null) {
            cn.jiguang.w.a.f("JCommonActionHelper", "context is null,give up continue");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            cn.jiguang.w.a.f("JCommonActionHelper", "action is null,give up continue");
            return null;
        } else {
            if (TextUtils.isEmpty(a.C0008a.b)) {
                a.C0008a.b = cn.jiguang.ag.a.u(context);
            }
            cn.jiguang.ar.a.a().a(context);
            char c2 = 5;
            char c3 = 0;
            switch (str.hashCode()) {
                case -1677912609:
                    if (str.equals("get_installed_pkg_list")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -835320015:
                    if (str.equals("get_all_ids")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -24181482:
                    if (str.equals("get_loc_info")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 385278662:
                    if (str.equals("periodtask")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 781805572:
                    if (str.equals("deviceinfo")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 805881853:
                    if (str.equals("getwakeenable")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1207373895:
                    if (str.equals("user_present")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1282759650:
                    if (str.equals("on_logged")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1563305729:
                    if (str.equals("getnewbox")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1567409176:
                    if (str.equals("filter_pkg_list")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1660517635:
                    if (str.equals("on_register")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1947980230:
                    if (str.equals("service_create")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 1976348689:
                    if (str.equals("get_imei")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1979938307:
                    if (str.equals("uid_switch")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    cn.jiguang.w.a.b("JCommonActionHelper", "action period task..");
                    cn.jiguang.ax.c.a().a(context, new cn.jiguang.ax.b() { // from class: cn.jiguang.ao.d.1
                        @Override // cn.jiguang.ax.b
                        public void a() {
                            cn.jiguang.w.a.b("JCommonActionHelper", "data config is prepare finished");
                            d.b(context, obj);
                        }
                    });
                    cn.jiguang.at.e.a(context);
                    cn.jiguang.ab.a.a().b(context);
                    break;
                case 1:
                    cn.jiguang.ar.a.a().b(context);
                    return (cn.jiguang.ar.a.a().a(1500) && cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL)) ? cn.jiguang.t.a.a().d(context) : "";
                case 2:
                    return cn.jiguang.ac.a.b(context);
                case 3:
                    if (cn.jiguang.ar.a.a().e(1029)) {
                        return cn.jiguang.bb.a.f(context);
                    }
                    return null;
                case 4:
                    return cn.jiguang.ac.a.a(context, obj);
                case 5:
                    cn.jiguang.ar.a.a().b(context);
                    if (cn.jiguang.ar.a.a().a(1000)) {
                        return cn.jiguang.ay.b.d().d(context);
                    }
                    return null;
                case 6:
                    if (cn.jiguang.ar.a.a().a(1000)) {
                        cn.jiguang.ay.b.d().a(context, cn.jiguang.ar.a.a().b(1000));
                    }
                    cn.jiguang.ac.a.a(context, "register");
                    cn.jiguang.v.g.a().a(context, cn.jiguang.t.a.a().b(true));
                    break;
                case 7:
                    cn.jiguang.w.a.b("JCommonActionHelper", "action on logged...");
                    new cn.jiguang.ay.g().b(context, 0);
                    break;
                case '\b':
                    if (cn.jiguang.ar.a.a().e(2010)) {
                        return cn.jiguang.bd.a.a(context);
                    }
                    return null;
                case '\t':
                    cn.jiguang.w.a.b("JCommonActionHelper", "action service  create..");
                    cn.jiguang.ax.c.a().a(context, 5);
                    cn.jiguang.ab.a.a().a(context);
                    str3 = "start";
                    cn.jiguang.ac.a.a(context, str3);
                    break;
                case '\n':
                    cn.jiguang.ax.c.a().a(context, 1);
                    return cn.jiguang.ar.a.a().e(PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR) ? cn.jiguang.bb.c.a(context, "") : "";
                case 11:
                    str3 = "screen";
                    cn.jiguang.ac.a.a(context, str3);
                    break;
                case '\f':
                    return cn.jiguang.common.n.d.a(context, false, obj);
                case '\r':
                    return Boolean.valueOf(cn.jiguang.ar.a.a().a(PushConstants.DOWN_LOAD_LARGE_ICON_ERROR));
            }
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle != null) {
                switch (str.hashCode()) {
                    case -1921540966:
                        if (str.equals("foreground_state_change")) {
                            c2 = '\n';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1485564867:
                        if (str.equals(PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_STATE)) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -955011762:
                        if (str.equals("init_local_ctrl")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -955005568:
                        if (str.equals("lbsenable")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -691876648:
                        if (str.equals("set_ctrl_url")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -504314929:
                        if (str.equals("open_log")) {
                            c2 = '\t';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -50423372:
                        if (str.equals("GET_ANDROID_ID")) {
                            c2 = '\f';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 98618:
                        if (str.equals("cmd")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 38214203:
                        if (str.equals("SYNC_COLLECT_CONFIG")) {
                            c2 = 11;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 112894784:
                        if (str.equals("waked")) {
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1196294537:
                        if (str.equals("action_net_changed")) {
                            c2 = '\r';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1391522972:
                        if (str.equals("lbsforenry")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1995819041:
                        if (str.equals("set_wake_enable")) {
                            c2 = '\b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 2063320150:
                        if (str.equals("set_sdktype_info")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 1:
                        if (cn.jiguang.ar.a.a().a(1500)) {
                            boolean z = bundle.getBoolean("enable");
                            cn.jiguang.w.a.b("JCommonActionHelper", "[setLBSEnable] " + z);
                            cn.jiguang.ah.c.b(context, "JLocation", z);
                            break;
                        }
                        break;
                    case 3:
                        cn.jiguang.af.b.a(a(bundle.getString("test_wake_controll_url")));
                        cn.jiguang.ax.c.a(a(bundle.getString("test_all_cfg_url")));
                        cn.jiguang.v.f.a(a(bundle.getString("test_lv2_url")));
                        cn.jiguang.at.e.a(a(bundle.getString("test_active_conf_url")));
                        cn.jiguang.ab.a.a = bundle.getString("test_uaid_url");
                        cn.jiguang.ay.e.a = bundle.getString("test_ipv6_url");
                        break;
                    case 4:
                        a(context, bundle);
                        break;
                    case 5:
                        int i = bundle.getInt(com.alipay.sdk.packet.e.p, -1);
                        if (!TextUtils.isEmpty(bundle.getString("from_package"))) {
                            if (i != -1) {
                                cn.jiguang.af.g.a(context, bundle, i);
                                break;
                            } else {
                                str2 = "[waked]wrong waked type";
                            }
                        } else {
                            str2 = "[waked]empty packageName waked from ";
                        }
                        cn.jiguang.w.a.f("JCommonActionHelper", str2);
                        break;
                    case 6:
                        new cn.jiguang.aa.a().a(context, bundle);
                        break;
                    case 7:
                        if (cn.jiguang.ar.a.a().a(1800)) {
                            cn.jiguang.x.a.a(context, bundle.getInt("scence"));
                            break;
                        }
                        break;
                    case '\b':
                        cn.jiguang.ah.c.a(context, bundle.getBoolean("enable"));
                        break;
                    case '\t':
                        if (bundle != null) {
                            cn.jiguang.s.b.a(context, new JSONObject(cn.jiguang.ap.b.b(bundle.getString("aes"), a.C0008a.l)));
                            break;
                        }
                        break;
                    case '\n':
                        cn.jiguang.af.f.a().a(context, bundle.getBoolean("foreground"));
                        break;
                    case 11:
                        cn.jiguang.ar.c.a().a(bundle);
                        break;
                    case '\f':
                        if (bundle != null && bundle.getInt("s_a_id") == 2000) {
                            cn.jiguang.ag.a.c(context, true);
                            break;
                        }
                        break;
                    case '\r':
                        if (bundle != null && bundle.getBoolean("connected")) {
                            cn.jiguang.ag.a.a(context, true);
                            cn.jiguang.ag.a.b(context, true);
                            break;
                        }
                        break;
                }
            }
            Intent intent = obj instanceof Intent ? (Intent) obj : null;
            if (intent != null) {
                if (str.hashCode() == 1563192504 && str.equals("get_receiver")) {
                    if (c3 == 0 && cn.jiguang.ar.a.a().e(1101)) {
                        cn.jiguang.as.c.d().a(context, intent);
                    }
                }
                c3 = 65535;
                if (c3 == 0) {
                    cn.jiguang.as.c.d().a(context, intent);
                }
            }
            return null;
        }
    }

    private static LinkedList<String> a(String str) {
        String[] split;
        try {
            LinkedList<String> linkedList = new LinkedList<>();
            if (str != null && str.length() > 0) {
                for (String str2 : str.split(",")) {
                    if (!TextUtils.isEmpty(str2)) {
                        linkedList.add(str2);
                    }
                }
            }
            return linkedList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static JSONObject a(Bundle bundle) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            a = wrap.getLong();
            byte[] bArr = new byte[wrap.getShort()];
            wrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            cn.jiguang.w.a.b("JCommonActionHelper", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            cn.jiguang.w.a.f("JCommonActionHelper", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    private static void a(Context context, int i) {
        long a2 = f.a();
        String a3 = cn.jiguang.bb.a.a(context, i);
        byte[] a4 = f.a(a, a3);
        Bundle bundle = new Bundle();
        bundle.putInt("cmd", 25);
        bundle.putInt("ver", 1);
        bundle.putLong("rid", a2);
        bundle.putLong(com.alipay.sdk.data.a.i, 0L);
        bundle.putByteArray("body", a4);
        if (!TextUtils.isEmpty(a3)) {
            cn.jiguang.w.a.b("JCommonActionHelper", "tcp report deviceInfo:" + a3);
        }
        cn.jiguang.ah.d.a(context, bundle);
    }

    private static void a(Context context, Bundle bundle) {
        JSONObject a2 = a(bundle);
        if (a2 == null) {
            return;
        }
        int optInt = a2.optInt("cmd");
        a(context, optInt);
        if (optInt == 4) {
            if (cn.jiguang.ar.a.a().h(1100)) {
                cn.jiguang.as.b.d().a(true);
                cn.jiguang.as.b.d().f(context);
                return;
            }
            return;
        }
        if (optInt != 5) {
            if (optInt == 9) {
                if (cn.jiguang.ar.a.a().e(NET_EM_CFG_OPERATE_TYPE.NET_CM_CFG_VIDEOIN_SWITCHMODE)) {
                    cn.jiguang.as.d.d().f(context);
                    return;
                }
                return;
            } else if (optInt == 50) {
                cn.jiguang.ac.b.a(context, a2);
                return;
            } else if (optInt == 52) {
                if (cn.jiguang.ar.a.a().a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
                    cn.jiguang.au.a.d().b(context, a2);
                    return;
                }
                return;
            } else if (optInt == 70) {
                cn.jiguang.ac.a.a(context);
                return;
            } else if (optInt == 74) {
                if (cn.jiguang.ar.a.a().e(1103)) {
                    cn.jiguang.as.g.d().f(context);
                    return;
                }
                return;
            } else if (optInt == 79) {
                cn.jiguang.v.g.a().a(context, 0);
                return;
            } else if (optInt == 82) {
                cn.jiguang.s.b.a(context, a2);
                return;
            } else if (optInt == 44) {
                if (cn.jiguang.ar.a.a().e(1102)) {
                    cn.jiguang.as.f.d().f(context);
                    return;
                }
                return;
            } else if (optInt != 45) {
                if (optInt == 54) {
                    if (cn.jiguang.ar.a.a().e(1102)) {
                        cn.jiguang.as.f.d().a(context, a2);
                        return;
                    }
                    return;
                } else if (optInt == 55 && cn.jiguang.ar.a.a().e(2200)) {
                    cn.jiguang.ah.d.a(context, a2);
                    return;
                } else {
                    return;
                }
            }
        }
        if (cn.jiguang.ar.a.a().h(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL)) {
            cn.jiguang.t.a.a().a(true);
            cn.jiguang.t.a.a().b(context, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Object obj) {
        return ((obj instanceof Bundle) && ((Bundle) obj).getBoolean("login")) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final Object obj) {
        cn.jiguang.ar.a a2 = cn.jiguang.ar.a.a();
        if (a2.e(1100)) {
            cn.jiguang.as.b.d().b(context, a2.b(1100));
        } else if (a2.e(1110)) {
            cn.jiguang.as.h.d().b(context, a2.b(1100));
        }
        if (a2.e(1103)) {
            cn.jiguang.as.g.d().b(context, a2.b(1103));
        }
        if (a2.e(1101)) {
            cn.jiguang.as.c.d().b(context, a2.b(1101));
        }
        if (a2.e(1102)) {
            cn.jiguang.as.f.d().b(context, a2.b(1102));
        }
        cn.jiguang.as.e.d().b(context, a2.b(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_SNAP_INFO));
        if (a2.e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_COMPRESSION)) {
            cn.jiguang.as.a.d().b(context, a2.b(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_COMPRESSION));
        } else {
            cn.jiguang.y.a.a(context, "app_active", -3);
        }
        if (a2.a(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT)) {
            cn.jiguang.au.a.d().b(context, a2.b(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ACCESS_POINT));
        }
        if (a2.a(2700)) {
            cn.jiguang.ay.f.d().b(context, a2.b(2700) + 3000);
        }
        if (!a2.a(1500)) {
            cn.jiguang.y.a.a(context, "loc_info", -3);
        } else if (cn.jiguang.h.a.i(context)) {
            cn.jiguang.t.a.a().b(context, cn.jiguang.t.a.a().b(false));
            cn.jiguang.v.g.a().b(context, cn.jiguang.t.a.a().b(true));
        } else {
            cn.jiguang.y.a.a(context, "loc_info", -4);
        }
        if (a2.a(1800)) {
            cn.jiguang.ah.d.a(new cn.jiguang.ah.e() { // from class: cn.jiguang.ao.d.2
                @Override // cn.jiguang.ah.e
                public void a() {
                    cn.jiguang.x.a.a(context, d.b(obj));
                }
            }, a2.b(1800));
        }
        if (a2.a(1000)) {
            cn.jiguang.ay.b.d().b(context, a2.b(1000));
        }
        if (a2.e(1200)) {
            cn.jiguang.ay.c.d().b(context, a2.b(1200));
        }
        if (a2.e(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR)) {
            cn.jiguang.ay.d.d().b(context, a2.b(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR));
        }
        cn.jiguang.ac.a.a(context, "heartbeat");
        cn.jiguang.ac.b.a(context, null);
        cn.jiguang.ac.d.d().e(context);
        if (a2.e(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE)) {
            new cn.jiguang.y.b().b(context, a2.b(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE));
        }
        if (a2.e(2800)) {
            cn.jiguang.ay.e.d().b(context, a2.b(2800));
        }
    }
}