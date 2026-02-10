package cn.jiguang.af;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.ag.h;
import cn.jiguang.ah.a;
import cn.jiguang.ao.i;
import com.example.is.BuildConfig;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    public static String a = "";
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String b2 = cn.jiguang.ao.c.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 106, 124, 100, 67, 69, 107, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 86, 43, 39, 119, 97, 64, 65, 110, 105, 125, 116, 31, 83, 109, 105, 98, 100, 67});
        b = b2;
        String b3 = cn.jiguang.ao.c.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 123, 98, 99, 98, 85, 82, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 2, 15, 120, 120, 102, 112, 71, 65, 114, 109, 57, 98, 68, 65, 109, 125, 101});
        c = b3;
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(b2);
        d.add(b3);
    }

    private static long a(long j) {
        Date date = new Date();
        Date date2 = new Date(j);
        date.setHours(date2.getHours());
        date.setMinutes(date2.getMinutes());
        date.setSeconds(date2.getSeconds());
        return (date.getTime() / 1000) * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125 A[Catch: JSONException -> 0x03ba, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x03ba, blocks: (B:5:0x0019, B:8:0x0023, B:10:0x0031, B:12:0x003d, B:13:0x0044, B:15:0x004e, B:16:0x0051, B:18:0x005b, B:19:0x005e, B:21:0x0068, B:22:0x0070, B:24:0x007a, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:30:0x0094, B:31:0x0097, B:33:0x00a1, B:34:0x00a4, B:36:0x00ae, B:37:0x00b1, B:39:0x00bb, B:42:0x00c3, B:48:0x00e9, B:50:0x00f1, B:55:0x00fc, B:59:0x0107, B:62:0x0125, B:64:0x0130, B:66:0x0136, B:76:0x0165, B:80:0x018d, B:82:0x0194, B:84:0x01a1, B:86:0x01a9, B:88:0x020c, B:81:0x0191, B:89:0x0219, B:91:0x0223, B:93:0x022d, B:95:0x025c, B:96:0x026c, B:98:0x0272, B:100:0x02a7, B:102:0x02c4, B:103:0x02c6, B:105:0x02d3, B:106:0x02d5, B:108:0x02e2, B:109:0x02e4, B:111:0x02f0, B:112:0x02f2, B:114:0x0300, B:116:0x0315, B:115:0x0312, B:117:0x0319, B:118:0x0321, B:120:0x0327, B:121:0x033a, B:123:0x0340, B:124:0x034c, B:125:0x034e, B:129:0x0361, B:133:0x0372, B:137:0x0383, B:141:0x03a2, B:145:0x03af, B:52:0x00f6, B:46:0x00cb, B:47:0x00ce), top: B:150:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a1 A[Catch: JSONException -> 0x03ba, TryCatch #0 {JSONException -> 0x03ba, blocks: (B:5:0x0019, B:8:0x0023, B:10:0x0031, B:12:0x003d, B:13:0x0044, B:15:0x004e, B:16:0x0051, B:18:0x005b, B:19:0x005e, B:21:0x0068, B:22:0x0070, B:24:0x007a, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:30:0x0094, B:31:0x0097, B:33:0x00a1, B:34:0x00a4, B:36:0x00ae, B:37:0x00b1, B:39:0x00bb, B:42:0x00c3, B:48:0x00e9, B:50:0x00f1, B:55:0x00fc, B:59:0x0107, B:62:0x0125, B:64:0x0130, B:66:0x0136, B:76:0x0165, B:80:0x018d, B:82:0x0194, B:84:0x01a1, B:86:0x01a9, B:88:0x020c, B:81:0x0191, B:89:0x0219, B:91:0x0223, B:93:0x022d, B:95:0x025c, B:96:0x026c, B:98:0x0272, B:100:0x02a7, B:102:0x02c4, B:103:0x02c6, B:105:0x02d3, B:106:0x02d5, B:108:0x02e2, B:109:0x02e4, B:111:0x02f0, B:112:0x02f2, B:114:0x0300, B:116:0x0315, B:115:0x0312, B:117:0x0319, B:118:0x0321, B:120:0x0327, B:121:0x033a, B:123:0x0340, B:124:0x034c, B:125:0x034e, B:129:0x0361, B:133:0x0372, B:137:0x0383, B:141:0x03a2, B:145:0x03af, B:52:0x00f6, B:46:0x00cb, B:47:0x00ce), top: B:150:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025c A[Catch: JSONException -> 0x03ba, TryCatch #0 {JSONException -> 0x03ba, blocks: (B:5:0x0019, B:8:0x0023, B:10:0x0031, B:12:0x003d, B:13:0x0044, B:15:0x004e, B:16:0x0051, B:18:0x005b, B:19:0x005e, B:21:0x0068, B:22:0x0070, B:24:0x007a, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:30:0x0094, B:31:0x0097, B:33:0x00a1, B:34:0x00a4, B:36:0x00ae, B:37:0x00b1, B:39:0x00bb, B:42:0x00c3, B:48:0x00e9, B:50:0x00f1, B:55:0x00fc, B:59:0x0107, B:62:0x0125, B:64:0x0130, B:66:0x0136, B:76:0x0165, B:80:0x018d, B:82:0x0194, B:84:0x01a1, B:86:0x01a9, B:88:0x020c, B:81:0x0191, B:89:0x0219, B:91:0x0223, B:93:0x022d, B:95:0x025c, B:96:0x026c, B:98:0x0272, B:100:0x02a7, B:102:0x02c4, B:103:0x02c6, B:105:0x02d3, B:106:0x02d5, B:108:0x02e2, B:109:0x02e4, B:111:0x02f0, B:112:0x02f2, B:114:0x0300, B:116:0x0315, B:115:0x0312, B:117:0x0319, B:118:0x0321, B:120:0x0327, B:121:0x033a, B:123:0x0340, B:124:0x034c, B:125:0x034e, B:129:0x0361, B:133:0x0372, B:137:0x0383, B:141:0x03a2, B:145:0x03af, B:52:0x00f6, B:46:0x00cb, B:47:0x00ce), top: B:150:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cn.jiguang.ad.a a(Context context, JSONObject jSONObject) {
        int optInt;
        int optInt2;
        JSONArray optJSONArray;
        String str;
        String str2;
        JSONArray optJSONArray2;
        String str3;
        String str4;
        int optInt3;
        String str5;
        String str6 = "enable";
        String str7 = "end";
        String str8 = "disable";
        cn.jiguang.ad.a aVar = new cn.jiguang.ad.a();
        if (jSONObject == null) {
            return aVar;
        }
        try {
            optInt = jSONObject.optInt("app_wakeup_stat", -1);
        } catch (JSONException e) {
            cn.jiguang.w.a.f("JWakeConfigHelper", "parseWakeConfig exception:" + e.toString());
        }
        if (optInt < 0) {
            return aVar;
        }
        if (cn.jiguang.ar.a.a().e(1100)) {
            long d2 = cn.jiguang.ar.a.a().d("JAppAll");
            if (d2 > 0) {
                cn.jiguang.ah.c.b(context, "JAppAll", d2 * 1000);
            }
        }
        int optInt4 = jSONObject.optInt("app_wakeup_threshold", -1) * 1000;
        if (optInt4 > 0) {
            aVar.g = optInt4;
        }
        int optInt5 = jSONObject.optInt("app_get_threshold", -1) * 1000;
        if (optInt5 > 0) {
            aVar.l = optInt5;
        }
        int optInt6 = jSONObject.optInt("app_report_threshold", -1) * 1000;
        if (optInt6 > 0) {
            long j = optInt6;
            aVar.m = j;
            cn.jiguang.ah.c.b(context, "JWakeReport", j);
        }
        int optInt7 = jSONObject.optInt("app_account_wakeup_threshold", -1) * 1000;
        if (optInt7 > 0) {
            aVar.q = optInt7;
        }
        int optInt8 = jSONObject.optInt("app_activity_wakeup_threshold", -1) * 1000;
        if (optInt8 > 0) {
            aVar.s = optInt8;
        }
        int optInt9 = jSONObject.optInt("app_dactivity_wakeup_threshold", -1) * 1000;
        if (optInt9 > 0) {
            aVar.r = optInt9;
        }
        int optInt10 = jSONObject.optInt("app_service_wakeup_threshold", -1) * 1000;
        if (optInt10 > 0) {
            aVar.t = optInt10;
        }
        int optInt11 = jSONObject.optInt("app_provider_wakeup_threshold", -1) * 1000;
        if (optInt11 > 0) {
            aVar.u = optInt11;
        }
        int optInt12 = jSONObject.optInt("app_instrument_wakeup_threshold", -1) * 1000;
        if (optInt12 > 0) {
            aVar.v = optInt12;
        }
        if (optInt != 0 && optInt != 1) {
            if (optInt == 2) {
                aVar.c = false;
            } else {
                cn.jiguang.w.a.f("JWakeConfigHelper", "parseWakeConfigJson error: " + jSONObject.optString("errmsg"));
            }
            optInt2 = jSONObject.optInt("app_wakeup_disable", -1);
            if (optInt2 != 0) {
                if (optInt2 == 1) {
                    aVar.d = false;
                } else if (optInt2 == 2) {
                }
                aVar.e = jSONObject.optInt("app_ignore_local", 0) == 1;
                aVar.j = jSONObject.optInt("app_wakeup_api_type", 0);
                aVar.f = jSONObject.optInt("app_wakeup_count", 5);
                optJSONArray = jSONObject.optJSONArray("app_wakeup_time");
                if (optJSONArray != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    String str9 = "";
                    int i = 0;
                    long j2 = 0;
                    while (i < optJSONArray.length()) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        long j3 = currentTimeMillis;
                        long a2 = a(optJSONObject.optLong("start"));
                        JSONArray jSONArray = optJSONArray;
                        String str10 = str8;
                        long a3 = a(optJSONObject.optLong(str7));
                        if (a2 == 0 || a3 == 0 || a2 < j2 || j3 < a2 || j3 >= a3) {
                            str3 = str6;
                            str4 = str10;
                        } else {
                            str4 = str10;
                            aVar.i = false;
                            int optInt13 = optJSONObject.optInt("max_count");
                            str3 = str6;
                            String str11 = a2 + "" + a3;
                            int n = cn.jiguang.ah.c.n(context, str11);
                            if (optInt13 != 0 && n >= optInt13) {
                                aVar.h = false;
                                str9 = str11;
                                optInt3 = optJSONObject.optInt("interval", -1) * 1000;
                                if (optInt3 <= 0) {
                                    str5 = str7;
                                    aVar.g = optInt3;
                                } else {
                                    str5 = str7;
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("wakeTimeEnable:");
                                sb.append(aVar.h);
                                sb.append(",at starttime:");
                                sb.append(optJSONObject.optLong("start"));
                                sb.append("and endtime:");
                                str7 = str5;
                                sb.append(optJSONObject.optLong(str7));
                                sb.append(",wakeInterval=");
                                sb.append(optInt3);
                                cn.jiguang.w.a.b("JWakeConfigHelper", sb.toString());
                                cn.jiguang.w.a.b("JWakeConfigHelper", "wakeTimeEnable:" + aVar.h + ",current wakeCount:" + n + "and Max wake count:" + optInt13);
                                j2 = a2;
                            }
                            aVar.h = true;
                            str9 = str11;
                            optInt3 = optJSONObject.optInt("interval", -1) * 1000;
                            if (optInt3 <= 0) {
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("wakeTimeEnable:");
                            sb2.append(aVar.h);
                            sb2.append(",at starttime:");
                            sb2.append(optJSONObject.optLong("start"));
                            sb2.append("and endtime:");
                            str7 = str5;
                            sb2.append(optJSONObject.optLong(str7));
                            sb2.append(",wakeInterval=");
                            sb2.append(optInt3);
                            cn.jiguang.w.a.b("JWakeConfigHelper", sb2.toString());
                            cn.jiguang.w.a.b("JWakeConfigHelper", "wakeTimeEnable:" + aVar.h + ",current wakeCount:" + n + "and Max wake count:" + optInt13);
                            j2 = a2;
                        }
                        i++;
                        str8 = str4;
                        str6 = str3;
                        currentTimeMillis = j3;
                        optJSONArray = jSONArray;
                    }
                    str = str6;
                    str2 = str8;
                    if (!h.a(str9)) {
                        cn.jiguang.ah.c.m(context, str9);
                    }
                } else {
                    str = "enable";
                    str2 = "disable";
                }
                aVar.y = jSONObject.optInt("app_unsupported_wakeup_type", 0);
                cn.jiguang.w.a.b("JWakeConfigHelper", "wakeTimeEnable:" + aVar.h + ", app unsupported_wakeup_type: " + aVar.y);
                optJSONArray2 = jSONObject.optJSONArray("app_wakeup_list");
                if (optJSONArray2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    TreeMap treeMap = new TreeMap(new Comparator<Integer>() { // from class: cn.jiguang.af.b.1
                        @Override // java.util.Comparator
                        /* renamed from: a */
                        public int compare(Integer num, Integer num2) {
                            return num.intValue() - num2.intValue();
                        }
                    });
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                        cn.jiguang.ad.d dVar = new cn.jiguang.ad.d();
                        dVar.b = optJSONObject2.optString("pkg_name");
                        dVar.a = optJSONObject2.optInt("be_waked_type");
                        dVar.c = optJSONObject2.optInt("priority", 10);
                        dVar.g = optJSONObject2.optInt("delay_time");
                        JSONObject optJSONObject3 = optJSONObject2.optJSONObject("extra_cfg");
                        if (optJSONObject3 != null) {
                            dVar.e = optJSONObject3.optString("authen_type");
                            String optString = optJSONObject3.optString("activity_uri");
                            dVar.d = optJSONObject3.optBoolean("force_wake", false);
                            if (!h.a(optString)) {
                                dVar.f = optString;
                            }
                            String optString2 = optJSONObject3.optString("service_name");
                            if (!h.a(optString2)) {
                                dVar.h = optString2;
                            }
                            String optString3 = optJSONObject3.optString("provider_auth");
                            if (!h.a(optString3)) {
                                dVar.i = optString3;
                            }
                            String optString4 = optJSONObject3.optString("instrument_name");
                            if (!h.a(optString4)) {
                                dVar.j = optString4;
                            }
                        }
                        ArrayList arrayList = (ArrayList) treeMap.get(Integer.valueOf(dVar.c));
                        if (arrayList == null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(dVar);
                            treeMap.put(Integer.valueOf(dVar.c), arrayList2);
                        } else {
                            arrayList.add(dVar);
                        }
                    }
                    for (Integer num : treeMap.keySet()) {
                        ArrayList arrayList3 = (ArrayList) treeMap.get(num);
                        Collections.shuffle(arrayList3);
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            cn.jiguang.ad.d dVar2 = (cn.jiguang.ad.d) it.next();
                            linkedHashMap.put(dVar2.b, dVar2);
                        }
                    }
                    aVar.k = linkedHashMap;
                }
                String str12 = str;
                String str13 = str2;
                aVar.a = !str13.equals(jSONObject.optString("app_wakeup_config", str12));
                aVar.b = !str13.equals(jSONObject.optString("app_wakeuped_config", str12));
                String optString5 = jSONObject.optString("app_package_config", str13);
                aVar.n = optString5.isEmpty() ? str13 : optString5;
                aVar.o = a(jSONObject, "app_package_list");
                aVar.p = a(jSONObject, "app_blacklist");
                aVar.w = jSONObject.optInt("app_wakeup_report_enable", 0) == 1;
                aVar.x = jSONObject.optInt("app_bewakeup_report_enable", 0) == 1;
                aVar.z = a(jSONObject, "app_blacklist_third_package");
                return aVar;
            }
            aVar.d = true;
            aVar.e = jSONObject.optInt("app_ignore_local", 0) == 1;
            aVar.j = jSONObject.optInt("app_wakeup_api_type", 0);
            aVar.f = jSONObject.optInt("app_wakeup_count", 5);
            optJSONArray = jSONObject.optJSONArray("app_wakeup_time");
            if (optJSONArray != null) {
            }
            aVar.y = jSONObject.optInt("app_unsupported_wakeup_type", 0);
            cn.jiguang.w.a.b("JWakeConfigHelper", "wakeTimeEnable:" + aVar.h + ", app unsupported_wakeup_type: " + aVar.y);
            optJSONArray2 = jSONObject.optJSONArray("app_wakeup_list");
            if (optJSONArray2 != null) {
            }
            String str122 = str;
            String str132 = str2;
            aVar.a = !str132.equals(jSONObject.optString("app_wakeup_config", str122));
            aVar.b = !str132.equals(jSONObject.optString("app_wakeuped_config", str122));
            String optString52 = jSONObject.optString("app_package_config", str132);
            aVar.n = optString52.isEmpty() ? str132 : optString52;
            aVar.o = a(jSONObject, "app_package_list");
            aVar.p = a(jSONObject, "app_blacklist");
            aVar.w = jSONObject.optInt("app_wakeup_report_enable", 0) == 1;
            aVar.x = jSONObject.optInt("app_bewakeup_report_enable", 0) == 1;
            aVar.z = a(jSONObject, "app_blacklist_third_package");
            return aVar;
        }
        aVar.c = true;
        optInt2 = jSONObject.optInt("app_wakeup_disable", -1);
        if (optInt2 != 0) {
        }
        aVar.d = true;
        aVar.e = jSONObject.optInt("app_ignore_local", 0) == 1;
        aVar.j = jSONObject.optInt("app_wakeup_api_type", 0);
        aVar.f = jSONObject.optInt("app_wakeup_count", 5);
        optJSONArray = jSONObject.optJSONArray("app_wakeup_time");
        if (optJSONArray != null) {
        }
        aVar.y = jSONObject.optInt("app_unsupported_wakeup_type", 0);
        cn.jiguang.w.a.b("JWakeConfigHelper", "wakeTimeEnable:" + aVar.h + ", app unsupported_wakeup_type: " + aVar.y);
        optJSONArray2 = jSONObject.optJSONArray("app_wakeup_list");
        if (optJSONArray2 != null) {
        }
        String str1222 = str;
        String str1322 = str2;
        aVar.a = !str1322.equals(jSONObject.optString("app_wakeup_config", str1222));
        aVar.b = !str1322.equals(jSONObject.optString("app_wakeuped_config", str1222));
        String optString522 = jSONObject.optString("app_package_config", str1322);
        aVar.n = optString522.isEmpty() ? str1322 : optString522;
        aVar.o = a(jSONObject, "app_package_list");
        aVar.p = a(jSONObject, "app_blacklist");
        aVar.w = jSONObject.optInt("app_wakeup_report_enable", 0) == 1;
        aVar.x = jSONObject.optInt("app_bewakeup_report_enable", 0) == 1;
        aVar.z = a(jSONObject, "app_blacklist_third_package");
        return aVar;
    }

    private static String a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance(cn.jiguang.ap.b.a).digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWakeConfigHelper", "get md5 throwable:" + th.getMessage());
            return "";
        }
    }

    private static List<String> a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.get(i).toString());
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137 A[Catch: all -> 0x02fb, TRY_ENTER, TryCatch #2 {all -> 0x02fb, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x0031, B:15:0x0038, B:17:0x0042, B:19:0x0049, B:20:0x0057, B:22:0x005d, B:24:0x009e, B:26:0x00a8, B:28:0x00b6, B:29:0x00bb, B:31:0x00c9, B:32:0x00cf, B:34:0x00d5, B:35:0x00da, B:37:0x00e0, B:38:0x00e5, B:40:0x00eb, B:41:0x00f0, B:43:0x00f6, B:44:0x00fb, B:56:0x0137, B:57:0x013c, B:59:0x0148, B:60:0x0151, B:62:0x0157, B:63:0x0161, B:64:0x0167, B:66:0x0172, B:68:0x0183, B:71:0x018c, B:73:0x0196, B:74:0x01a3, B:75:0x01a8, B:78:0x01b0, B:79:0x01bc, B:80:0x01c2, B:84:0x0213, B:88:0x0237, B:92:0x025b, B:94:0x02c7, B:96:0x02cd, B:98:0x02d7), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0148 A[Catch: all -> 0x02fb, TryCatch #2 {all -> 0x02fb, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x0031, B:15:0x0038, B:17:0x0042, B:19:0x0049, B:20:0x0057, B:22:0x005d, B:24:0x009e, B:26:0x00a8, B:28:0x00b6, B:29:0x00bb, B:31:0x00c9, B:32:0x00cf, B:34:0x00d5, B:35:0x00da, B:37:0x00e0, B:38:0x00e5, B:40:0x00eb, B:41:0x00f0, B:43:0x00f6, B:44:0x00fb, B:56:0x0137, B:57:0x013c, B:59:0x0148, B:60:0x0151, B:62:0x0157, B:63:0x0161, B:64:0x0167, B:66:0x0172, B:68:0x0183, B:71:0x018c, B:73:0x0196, B:74:0x01a3, B:75:0x01a8, B:78:0x01b0, B:79:0x01bc, B:80:0x01c2, B:84:0x0213, B:88:0x0237, B:92:0x025b, B:94:0x02c7, B:96:0x02cd, B:98:0x02d7), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0172 A[Catch: all -> 0x02fb, TryCatch #2 {all -> 0x02fb, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x0031, B:15:0x0038, B:17:0x0042, B:19:0x0049, B:20:0x0057, B:22:0x005d, B:24:0x009e, B:26:0x00a8, B:28:0x00b6, B:29:0x00bb, B:31:0x00c9, B:32:0x00cf, B:34:0x00d5, B:35:0x00da, B:37:0x00e0, B:38:0x00e5, B:40:0x00eb, B:41:0x00f0, B:43:0x00f6, B:44:0x00fb, B:56:0x0137, B:57:0x013c, B:59:0x0148, B:60:0x0151, B:62:0x0157, B:63:0x0161, B:64:0x0167, B:66:0x0172, B:68:0x0183, B:71:0x018c, B:73:0x0196, B:74:0x01a3, B:75:0x01a8, B:78:0x01b0, B:79:0x01bc, B:80:0x01c2, B:84:0x0213, B:88:0x0237, B:92:0x025b, B:94:0x02c7, B:96:0x02cd, B:98:0x02d7), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0213 A[Catch: all -> 0x02fb, TryCatch #2 {all -> 0x02fb, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0016, B:9:0x0020, B:11:0x0027, B:13:0x0031, B:15:0x0038, B:17:0x0042, B:19:0x0049, B:20:0x0057, B:22:0x005d, B:24:0x009e, B:26:0x00a8, B:28:0x00b6, B:29:0x00bb, B:31:0x00c9, B:32:0x00cf, B:34:0x00d5, B:35:0x00da, B:37:0x00e0, B:38:0x00e5, B:40:0x00eb, B:41:0x00f0, B:43:0x00f6, B:44:0x00fb, B:56:0x0137, B:57:0x013c, B:59:0x0148, B:60:0x0151, B:62:0x0157, B:63:0x0161, B:64:0x0167, B:66:0x0172, B:68:0x0183, B:71:0x018c, B:73:0x0196, B:74:0x01a3, B:75:0x01a8, B:78:0x01b0, B:79:0x01bc, B:80:0x01c2, B:84:0x0213, B:88:0x0237, B:92:0x025b, B:94:0x02c7, B:96:0x02cd, B:98:0x02d7), top: B:110:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject a(Context context) {
        String str;
        long j;
        JSONObject jSONObject;
        ArrayList<String> a2;
        String e;
        JSONObject jSONObject2 = null;
        try {
            if (!cn.jiguang.ah.d.e(context)) {
                cn.jiguang.w.a.f("JWakeConfigHelper", "request wakeConfig failed because is not validRegistered");
                return null;
            }
            String b2 = cn.jiguang.ah.d.b(context);
            if (TextUtils.isEmpty(b2)) {
                cn.jiguang.w.a.f("JWakeConfigHelper", "request wakeConfig failed because can't get appKey");
                return null;
            }
            long c2 = cn.jiguang.ah.d.c(context);
            if (c2 == 0) {
                cn.jiguang.w.a.f("JWakeConfigHelper", "request wakeConfig failed because can't get uid");
                return null;
            }
            String g = cn.jiguang.ah.d.g(context);
            if (TextUtils.isEmpty(g)) {
                cn.jiguang.w.a.f("JWakeConfigHelper", "request wakeConfig failed because need register first");
                return null;
            }
            cn.jiguang.ah.c.e(context, "JWakeConfigHelper");
            h.a(context, d);
            Iterator<String> it = d.iterator();
            while (it.hasNext()) {
                String next = it.next();
                cn.jiguang.ad.a b3 = b(context);
                String format = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
                String s = cn.jiguang.ah.d.s(context);
                String a3 = cn.jiguang.ah.d.a();
                String b4 = cn.jiguang.ah.d.b(0);
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> it2 = it;
                jSONObject3.put(com.alipay.sdk.sys.a.f, b2);
                jSONObject3.put("uid", c2);
                String b5 = cn.jiguang.ao.h.a().b(context);
                if (TextUtils.isEmpty(b5)) {
                    str = b2;
                } else {
                    str = b2;
                    jSONObject3.put("manufacturer", b5);
                }
                String a4 = cn.jiguang.ao.h.a().a(context);
                if (!TextUtils.isEmpty(a4)) {
                    jSONObject3.put("model", a4);
                }
                String d2 = cn.jiguang.ao.h.a().d(context);
                if (!TextUtils.isEmpty(d2)) {
                    jSONObject3.put("rom", d2);
                }
                if (!TextUtils.isEmpty(format)) {
                    jSONObject3.put("android_ver", format);
                }
                if (!TextUtils.isEmpty(s)) {
                    jSONObject3.put("app_ver", s);
                }
                if (!TextUtils.isEmpty(a3)) {
                    jSONObject3.put("jcore_ver", a3);
                }
                if (!TextUtils.isEmpty(b4)) {
                    jSONObject3.put("jpush_ver", b4);
                }
                jSONObject3.put("version", 1);
                Bundle d3 = cn.jiguang.t.a.a().d(context);
                if (d3 != null) {
                    if (d3.getDouble("lat", 200.0d) != 200.0d) {
                        jSONObject = new JSONObject();
                        j = c2;
                        try {
                            jSONObject.put("lat", d3.getDouble("lat", 200.0d));
                            jSONObject.put("lng", d3.getDouble("lot", 200.0d));
                        } catch (Throwable unused) {
                        }
                        if (jSONObject != null) {
                            jSONObject3.put("loc_info", jSONObject);
                        }
                        a2 = cn.jiguang.t.a.a().a(context, 10);
                        if (a2 != null) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> it3 = a2.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put(it3.next());
                            }
                            jSONObject3.put("wifi_info", jSONArray);
                        }
                        jSONObject3.put("apitype", b3.j);
                        if (b3.j == 0) {
                            JSONArray jSONArray2 = new JSONArray();
                            HashMap<String, cn.jiguang.ad.c> a5 = cn.jiguang.ar.a.a().e(2100) ? c.a(context, (HashMap<String, cn.jiguang.ad.c>) null) : null;
                            if (a5 != null) {
                                Set<String> keySet = a5.keySet();
                                if (a5.size() > 10) {
                                    ArrayList arrayList = new ArrayList(keySet);
                                    Collections.shuffle(arrayList);
                                    keySet = new HashSet<>(arrayList);
                                }
                                Iterator<String> it4 = keySet.iterator();
                                for (int i = 0; it4.hasNext() && i < 10; i++) {
                                    jSONArray2.put(it4.next());
                                }
                            }
                            jSONObject3.put("pkglist", jSONArray2);
                        }
                        cn.jiguang.w.a.b("JWakeConfigHelper", "url:" + next + ", param json:" + jSONObject3.toString());
                        String a6 = a(jSONObject3.toString().getBytes("UTF-8"));
                        e = cn.jiguang.ah.d.e(jSONObject3.toString());
                        cn.jiguang.w.a.b("JWakeConfigHelper", " request data after encrypt:" + e);
                        if (!TextUtils.isEmpty(e)) {
                            return null;
                        }
                        String a7 = cn.jiguang.ah.d.a(g);
                        StringBuilder sb = new StringBuilder();
                        long j2 = j;
                        sb.append(j2);
                        sb.append(a7);
                        sb.append(a6);
                        String a8 = cn.jiguang.ah.d.a(sb.toString());
                        if (TextUtils.isEmpty(a8)) {
                            return null;
                        }
                        String encodeToString = Base64.encodeToString((j2 + ":" + a8).getBytes(), 10);
                        if (TextUtils.isEmpty(encodeToString)) {
                            return null;
                        }
                        cn.jiguang.ak.a aVar = new cn.jiguang.ak.a(next);
                        aVar.a("Content-Type", "text/plain");
                        aVar.a("Accept", "application/json");
                        aVar.a("X-Http-Platform", BuildConfig.DEVICE_TYPE);
                        String str2 = str;
                        aVar.a("X-Http-Appkey", str2);
                        aVar.a("X-Http-Type", "B");
                        aVar.a("Authorization", "Basic " + encodeToString);
                        aVar.a("Charset", "UTF-8");
                        aVar.a(e);
                        cn.jiguang.ak.b a9 = cn.jiguang.ak.c.a(context, aVar);
                        int b6 = a9.b();
                        String a10 = a9.a();
                        cn.jiguang.w.a.b("JWakeConfigHelper", "responseBody:" + a10);
                        if (200 == b6 && !TextUtils.isEmpty(a10)) {
                            String f = cn.jiguang.ah.d.f(a10);
                            if (!TextUtils.isEmpty(f)) {
                                cn.jiguang.w.a.b("JWakeConfigHelper", "responseBody after decrypt:" + f);
                                return new JSONObject(f);
                            }
                        }
                        b2 = str2;
                        c2 = j2;
                        it = it2;
                        jSONObject2 = null;
                    }
                }
                j = c2;
                jSONObject = null;
                if (jSONObject != null) {
                }
                a2 = cn.jiguang.t.a.a().a(context, 10);
                if (a2 != null) {
                }
                jSONObject3.put("apitype", b3.j);
                if (b3.j == 0) {
                }
                cn.jiguang.w.a.b("JWakeConfigHelper", "url:" + next + ", param json:" + jSONObject3.toString());
                String a62 = a(jSONObject3.toString().getBytes("UTF-8"));
                e = cn.jiguang.ah.d.e(jSONObject3.toString());
                cn.jiguang.w.a.b("JWakeConfigHelper", " request data after encrypt:" + e);
                if (!TextUtils.isEmpty(e)) {
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWakeConfigHelper", "request wakeConfig exception:" + th.getMessage());
            return null;
        }
    }

    public static void a(Context context, String str) {
        if (str != null) {
            cn.jiguang.w.a.b("JWakeConfigHelper", "write wakeConfigJson:" + str);
            cn.jiguang.ao.e.a(context, "bwc.catch", str);
        }
    }

    public static void a(LinkedList<String> linkedList) {
        if (!a.C0008a.a || linkedList == null || linkedList.size() <= 0) {
            return;
        }
        cn.jiguang.w.a.b("JWakeConfigHelper", "setTestUrls use wake url :" + linkedList);
        d.clear();
        d.addAll(linkedList);
    }

    public static cn.jiguang.ad.a b(Context context) {
        cn.jiguang.ad.a aVar = null;
        try {
            String c2 = cn.jiguang.ao.e.c(context, "bwc.catch");
            if (c2 != null) {
                aVar = a(context, new JSONObject(i.a(c2)));
            }
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWakeConfigHelper", "read config json from cache failed !! error:" + th);
        }
        return aVar == null ? new cn.jiguang.ad.a() : aVar;
    }
}