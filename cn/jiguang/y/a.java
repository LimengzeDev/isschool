package cn.jiguang.y;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ao.e;
import cn.jiguang.internal.JConstants;
import com.alipay.sdk.util.l;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    public static JSONArray a(Context context) {
        JSONObject a;
        if (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE)) {
            return new JSONArray();
        }
        synchronized ("crs.catch") {
            a = e.a(context, "crs.catch");
        }
        if (a == null) {
            a = new JSONObject();
        }
        JSONArray optJSONArray = a.optJSONArray("data");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            cn.jiguang.w.a.b("JDataCollectHelper", "no save data");
            return new JSONArray();
        }
        return a(context, optJSONArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x03a5 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:75:0x027a, B:77:0x0284, B:79:0x0294, B:127:0x0401, B:97:0x02e2, B:99:0x02ec, B:101:0x0300, B:103:0x030b, B:105:0x031b, B:107:0x0328, B:109:0x0338, B:111:0x0345, B:113:0x0355, B:115:0x0362, B:117:0x0372, B:118:0x03a5, B:120:0x03ba, B:122:0x03ca, B:124:0x03d5, B:126:0x03e5, B:84:0x02b5, B:87:0x02bf, B:128:0x0465), top: B:146:0x027a }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONArray a(Context context, JSONArray jSONArray) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        char c;
        JSONArray jSONArray2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i2;
        int i3;
        Map hashMap;
        Map hashMap2;
        String str11 = "JDataCollectHelper";
        try {
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        cn.jiguang.w.a.b("JDataCollectHelper", "transfer report data, mergeData: " + jSONArray.toString());
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        HashMap hashMap5 = new HashMap();
                        int i4 = 0;
                        while (true) {
                            int length = jSONArray.length();
                            str2 = com.alipay.sdk.sys.a.b;
                            str3 = l.c;
                            str4 = "s_type";
                            str5 = "c_type";
                            i = 1;
                            if (i4 >= length) {
                                break;
                            }
                            JSONObject jSONObject = jSONArray.getJSONObject(i4);
                            String optString = jSONObject.optString("c_type");
                            String optString2 = jSONObject.optString("s_type");
                            if (TextUtils.equals(optString, optString2)) {
                                optString = com.alipay.sdk.sys.a.b + optString;
                            }
                            int optInt = jSONObject.optInt(l.c);
                            long optLong = jSONObject.optLong("c_time");
                            if (hashMap3.containsKey(optString)) {
                                long longValue = hashMap4.get(optString) == null ? optLong : ((Long) hashMap4.get(optString)).longValue();
                                long longValue2 = hashMap5.get(optString) == null ? optLong : ((Long) hashMap5.get(optString)).longValue();
                                if (optLong <= longValue) {
                                    hashMap4.put(optString, Long.valueOf(optLong));
                                }
                                if (optLong >= longValue2) {
                                    hashMap5.put(optString, Long.valueOf(optLong));
                                }
                                hashMap = (Map) hashMap3.get(optString);
                                if (hashMap.containsKey(optString2)) {
                                    hashMap2 = (Map) hashMap.get(optString2);
                                    if (hashMap2.containsKey(Integer.valueOf(optInt))) {
                                        hashMap2.put(Integer.valueOf(optInt), Integer.valueOf(((Integer) hashMap2.get(Integer.valueOf(optInt))).intValue() + 1));
                                    } else {
                                        hashMap2.put(Integer.valueOf(optInt), 1);
                                    }
                                } else {
                                    hashMap2 = new HashMap();
                                    hashMap2.put(Integer.valueOf(optInt), 1);
                                }
                                hashMap.put(optString2, hashMap2);
                            } else {
                                hashMap = new HashMap();
                                HashMap hashMap6 = new HashMap();
                                hashMap6.put(Integer.valueOf(optInt), 1);
                                hashMap.put(optString2, hashMap6);
                                hashMap4.put(optString, Long.valueOf(optLong));
                                hashMap5.put(optString, Long.valueOf(optLong));
                            }
                            hashMap3.put(optString, hashMap);
                            i4++;
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        Iterator it = hashMap3.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            JSONObject jSONObject2 = new JSONObject();
                            String str12 = (String) entry.getKey();
                            long longValue3 = ((Long) hashMap4.get(str12)).longValue();
                            long longValue4 = ((Long) hashMap5.get(str12)).longValue();
                            JSONArray jSONArray4 = new JSONArray();
                            jSONArray4.put(longValue3 / 1000);
                            jSONArray4.put(longValue4 / 1000);
                            jSONObject2.put("duration", jSONArray4);
                            if (str12.startsWith(str2)) {
                                str12 = str12.substring(i);
                            }
                            JSONArray jSONArray5 = new JSONArray();
                            Iterator it2 = ((Map) entry.getValue()).entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                JSONObject jSONObject3 = new JSONObject();
                                String str13 = (String) entry2.getKey();
                                Map map = (Map) entry2.getValue();
                                Iterator it3 = it;
                                int intValue = map.containsKey(0) ? ((Integer) map.get(0)).intValue() : 0;
                                HashMap hashMap7 = hashMap4;
                                int intValue2 = map.containsKey(-1) ? ((Integer) map.get(-1)).intValue() : 0;
                                HashMap hashMap8 = hashMap5;
                                int intValue3 = map.containsKey(-2) ? ((Integer) map.get(-2)).intValue() : 0;
                                Iterator it4 = it2;
                                int intValue4 = map.containsKey(-3) ? ((Integer) map.get(-3)).intValue() : 0;
                                String str14 = str2;
                                int intValue5 = map.containsKey(-4) ? ((Integer) map.get(-4)).intValue() : 0;
                                JSONArray jSONArray6 = jSONArray3;
                                int intValue6 = map.containsKey(-5) ? ((Integer) map.get(-5)).intValue() : 0;
                                String str15 = str11;
                                try {
                                    int intValue7 = map.containsKey(-6) ? ((Integer) map.get(-6)).intValue() : 0;
                                    int i5 = intValue + intValue2 + intValue3 + intValue4 + intValue5 + intValue6 + intValue7;
                                    JSONObject jSONObject4 = jSONObject2;
                                    int hashCode = str12.hashCode();
                                    String str16 = str5;
                                    if (hashCode != 323924398) {
                                        if (hashCode == 753371876 && str12.equals("app_active")) {
                                            c = 1;
                                            if (c == 0) {
                                                str9 = str12;
                                                if (c != 1) {
                                                    str6 = str3;
                                                    str7 = str4;
                                                    str8 = str13;
                                                    i2 = i5;
                                                    str10 = "";
                                                    jSONArray2 = jSONArray5;
                                                } else {
                                                    if (map.containsKey(1)) {
                                                        i3 = ((Integer) map.get(1)).intValue();
                                                        jSONArray2 = jSONArray5;
                                                    } else {
                                                        jSONArray2 = jSONArray5;
                                                        i3 = 0;
                                                    }
                                                    int intValue8 = map.containsKey(2) ? ((Integer) map.get(2)).intValue() : 0;
                                                    str7 = str4;
                                                    int intValue9 = map.containsKey(3) ? ((Integer) map.get(3)).intValue() : 0;
                                                    str8 = str13;
                                                    int intValue10 = map.containsKey(4) ? ((Integer) map.get(4)).intValue() : 0;
                                                    str6 = str3;
                                                    int intValue11 = map.containsKey(5) ? ((Integer) map.get(5)).intValue() : 0;
                                                    int i6 = i5 + i3 + intValue8 + intValue9 + intValue10 + intValue11;
                                                    str10 = "_" + i3 + "_" + intValue8 + "_" + intValue9 + "_" + intValue10 + "_" + intValue11;
                                                    i2 = i6;
                                                }
                                            } else {
                                                jSONArray2 = jSONArray5;
                                                str6 = str3;
                                                str7 = str4;
                                                str8 = str13;
                                                str9 = str12;
                                                int intValue12 = map.containsKey(1) ? ((Integer) map.get(1)).intValue() : 0;
                                                int intValue13 = map.containsKey(2) ? ((Integer) map.get(2)).intValue() : 0;
                                                int i7 = i5 + intValue12 + intValue13;
                                                str10 = "_" + intValue12 + "_" + intValue13;
                                                i2 = i7;
                                            }
                                            String str17 = str6;
                                            jSONObject3.put(str17, i2 + "_" + intValue + "_" + intValue2 + "_" + intValue3 + "_" + intValue4 + "_" + intValue5 + "_" + intValue6 + "_" + intValue7 + str10);
                                            String str18 = str7;
                                            jSONObject3.put(str18, str8);
                                            JSONArray jSONArray7 = jSONArray2;
                                            jSONArray7.put(jSONObject3);
                                            it2 = it4;
                                            jSONArray5 = jSONArray7;
                                            str3 = str17;
                                            str4 = str18;
                                            hashMap4 = hashMap7;
                                            hashMap5 = hashMap8;
                                            str2 = str14;
                                            jSONArray3 = jSONArray6;
                                            str11 = str15;
                                            jSONObject2 = jSONObject4;
                                            str5 = str16;
                                            str12 = str9;
                                            it = it3;
                                        }
                                        c = 65535;
                                        if (c == 0) {
                                        }
                                        String str172 = str6;
                                        jSONObject3.put(str172, i2 + "_" + intValue + "_" + intValue2 + "_" + intValue3 + "_" + intValue4 + "_" + intValue5 + "_" + intValue6 + "_" + intValue7 + str10);
                                        String str182 = str7;
                                        jSONObject3.put(str182, str8);
                                        JSONArray jSONArray72 = jSONArray2;
                                        jSONArray72.put(jSONObject3);
                                        it2 = it4;
                                        jSONArray5 = jSONArray72;
                                        str3 = str172;
                                        str4 = str182;
                                        hashMap4 = hashMap7;
                                        hashMap5 = hashMap8;
                                        str2 = str14;
                                        jSONArray3 = jSONArray6;
                                        str11 = str15;
                                        jSONObject2 = jSONObject4;
                                        str5 = str16;
                                        str12 = str9;
                                        it = it3;
                                    } else {
                                        if (str12.equals("loc_info_v2")) {
                                            c = 0;
                                            if (c == 0) {
                                            }
                                            String str1722 = str6;
                                            jSONObject3.put(str1722, i2 + "_" + intValue + "_" + intValue2 + "_" + intValue3 + "_" + intValue4 + "_" + intValue5 + "_" + intValue6 + "_" + intValue7 + str10);
                                            String str1822 = str7;
                                            jSONObject3.put(str1822, str8);
                                            JSONArray jSONArray722 = jSONArray2;
                                            jSONArray722.put(jSONObject3);
                                            it2 = it4;
                                            jSONArray5 = jSONArray722;
                                            str3 = str1722;
                                            str4 = str1822;
                                            hashMap4 = hashMap7;
                                            hashMap5 = hashMap8;
                                            str2 = str14;
                                            jSONArray3 = jSONArray6;
                                            str11 = str15;
                                            jSONObject2 = jSONObject4;
                                            str5 = str16;
                                            str12 = str9;
                                            it = it3;
                                        }
                                        c = 65535;
                                        if (c == 0) {
                                        }
                                        String str17222 = str6;
                                        jSONObject3.put(str17222, i2 + "_" + intValue + "_" + intValue2 + "_" + intValue3 + "_" + intValue4 + "_" + intValue5 + "_" + intValue6 + "_" + intValue7 + str10);
                                        String str18222 = str7;
                                        jSONObject3.put(str18222, str8);
                                        JSONArray jSONArray7222 = jSONArray2;
                                        jSONArray7222.put(jSONObject3);
                                        it2 = it4;
                                        jSONArray5 = jSONArray7222;
                                        str3 = str17222;
                                        str4 = str18222;
                                        hashMap4 = hashMap7;
                                        hashMap5 = hashMap8;
                                        str2 = str14;
                                        jSONArray3 = jSONArray6;
                                        str11 = str15;
                                        jSONObject2 = jSONObject4;
                                        str5 = str16;
                                        str12 = str9;
                                        it = it3;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    str = str15;
                                    cn.jiguang.w.a.g(str, "merge report json failed:" + th.getMessage());
                                    return null;
                                }
                            }
                            JSONArray jSONArray8 = jSONArray3;
                            String str19 = str11;
                            Iterator it5 = it;
                            HashMap hashMap9 = hashMap4;
                            HashMap hashMap10 = hashMap5;
                            String str20 = str2;
                            String str21 = str3;
                            String str22 = str4;
                            JSONObject jSONObject5 = jSONObject2;
                            String str23 = str5;
                            jSONObject5.put(str23, str12);
                            jSONObject5.put("statistics", jSONArray5);
                            cn.jiguang.w.a.e(str19, "merge report statistic data: " + jSONObject5.toString());
                            jSONArray3 = jSONArray8;
                            jSONArray3.put(jSONObject5);
                            str3 = str21;
                            str4 = str22;
                            str5 = str23;
                            str11 = str19;
                            hashMap4 = hashMap9;
                            hashMap5 = hashMap10;
                            str2 = str20;
                            i = 1;
                            it = it5;
                        }
                        return jSONArray3.length() > 0 ? jSONArray3 : new JSONArray();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str = str11;
                }
            }
            return new JSONArray();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static JSONObject a(cn.jiguang.z.a aVar) {
        if (aVar == null) {
            cn.jiguang.w.a.b("JDataCollectHelper", "collect is empty, no need cache");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c_type", aVar.a());
            jSONObject.put("s_type", aVar.b());
            jSONObject.put(l.c, aVar.c());
            jSONObject.put("c_time", aVar.d());
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.w.a.h("JDataCollectHelper", "formatReportData:" + th);
            return null;
        }
    }

    private static void a(Context context, cn.jiguang.z.a aVar) {
        JSONObject a = a(aVar);
        cn.jiguang.w.a.b("JDataCollectHelper", "collect json:" + a);
        if (a != null) {
            a(context, a);
        }
    }

    public static void a(Context context, String str, int i) {
        a(context, str, str, i);
    }

    public static void a(Context context, String str, String str2, int i) {
        if (cn.jiguang.ar.a.a().f(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE)) {
            if (context == null) {
                context = JConstants.getAppContext(context);
            }
            a(context, new cn.jiguang.z.a().a(str).b(str2).a(i).a(System.currentTimeMillis()));
        }
    }

    private static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            cn.jiguang.w.a.b("JDataCollectHelper", "collect data is null for no data to save");
            return;
        }
        cn.jiguang.w.a.b("JDataCollectHelper", "save collect data: " + jSONObject.toString());
        try {
            synchronized ("crs.catch") {
                JSONObject a = e.a(context, "crs.catch");
                if (a == null) {
                    a = new JSONObject();
                }
                JSONArray optJSONArray = a.optJSONArray("data");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                optJSONArray.put(jSONObject);
                a.put("data", optJSONArray);
                e.a(context, "crs.catch", a);
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataCollectHelper", "saveData failed: " + th.getMessage());
        }
    }

    public static void b(Context context) {
        synchronized ("crs.catch") {
            e.e(context, "crs.catch");
        }
    }
}