package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

public class q {
    private static p a;

    /* renamed from: a  reason: collision with other field name */
    private static a f1032a;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized p m708a(Context context) {
        synchronized (q.class) {
            p pVar = a;
            if (pVar != null) {
                return pVar;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
            String string = sharedPreferences.getString("uuid", null);
            String string2 = sharedPreferences.getString("token", null);
            String string3 = sharedPreferences.getString("security", null);
            String string4 = sharedPreferences.getString(Constants.APP_ID, null);
            String string5 = sharedPreferences.getString("app_token", null);
            String string6 = sharedPreferences.getString(Constants.PACKAGE_NAME, null);
            int i = sharedPreferences.getInt("env_type", 1);
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                return null;
            }
            p pVar2 = new p(string, string2, string3, string4, string5, string6, i);
            a = pVar2;
            return pVar2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:3|4|(2:8|(24:10|11|(1:13)(1:118)|14|(1:16)(1:117)|17|(1:19)(1:116)|20|21|22|23|(1:25)(1:112)|26|(6:28|(1:30)|31|(1:35)|36|(1:38))|39|(1:41)|42|(6:45|46|47|49|50|43)|54|55|(3:60|61|(2:63|64)(9:(1:67)|68|69|(2:73|(4:75|76|77|(7:79|(1:81)|82|83|84|85|86)(6:88|89|(1:93)|94|95|96)))|106|(2:91|93)|94|95|96))|111|61|(0)(0)))|119|11|(0)(0)|14|(0)(0)|17|(0)(0)|20|21|22|23|(0)(0)|26|(0)|39|(0)|42|(1:43)|54|55|(4:57|60|61|(0)(0))|111|61|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0085, code lost:
        com.xiaomi.channel.commonutils.logger.b.a(r0);
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0319 A[Catch: all -> 0x032e, TryCatch #7 {, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0038, B:12:0x0044, B:16:0x0057, B:20:0x0063, B:24:0x006f, B:25:0x0079, B:31:0x008d, B:33:0x0096, B:35:0x00c0, B:37:0x00cc, B:38:0x00df, B:40:0x00e9, B:42:0x00ef, B:43:0x0103, B:45:0x0109, B:46:0x010e, B:48:0x0133, B:49:0x013c, B:50:0x0173, B:52:0x0179, B:53:0x0180, B:56:0x018f, B:57:0x01c0, B:59:0x01e0, B:62:0x01e7, B:64:0x01fe, B:70:0x020d, B:74:0x0214, B:76:0x022b, B:78:0x0231, B:99:0x02e8, B:105:0x0319, B:107:0x031f, B:108:0x0327, B:102:0x0300, B:28:0x0085), top: B:120:0x0005, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[Catch: all -> 0x032e, TryCatch #7 {, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0038, B:12:0x0044, B:16:0x0057, B:20:0x0063, B:24:0x006f, B:25:0x0079, B:31:0x008d, B:33:0x0096, B:35:0x00c0, B:37:0x00cc, B:38:0x00df, B:40:0x00e9, B:42:0x00ef, B:43:0x0103, B:45:0x0109, B:46:0x010e, B:48:0x0133, B:49:0x013c, B:50:0x0173, B:52:0x0179, B:53:0x0180, B:56:0x018f, B:57:0x01c0, B:59:0x01e0, B:62:0x01e7, B:64:0x01fe, B:70:0x020d, B:74:0x0214, B:76:0x022b, B:78:0x0231, B:99:0x02e8, B:105:0x0319, B:107:0x031f, B:108:0x0327, B:102:0x0300, B:28:0x0085), top: B:120:0x0005, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0 A[Catch: all -> 0x032e, TryCatch #7 {, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0038, B:12:0x0044, B:16:0x0057, B:20:0x0063, B:24:0x006f, B:25:0x0079, B:31:0x008d, B:33:0x0096, B:35:0x00c0, B:37:0x00cc, B:38:0x00df, B:40:0x00e9, B:42:0x00ef, B:43:0x0103, B:45:0x0109, B:46:0x010e, B:48:0x0133, B:49:0x013c, B:50:0x0173, B:52:0x0179, B:53:0x0180, B:56:0x018f, B:57:0x01c0, B:59:0x01e0, B:62:0x01e7, B:64:0x01fe, B:70:0x020d, B:74:0x0214, B:76:0x022b, B:78:0x0231, B:99:0x02e8, B:105:0x0319, B:107:0x031f, B:108:0x0327, B:102:0x0300, B:28:0x0085), top: B:120:0x0005, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0133 A[Catch: all -> 0x032e, TryCatch #7 {, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0038, B:12:0x0044, B:16:0x0057, B:20:0x0063, B:24:0x006f, B:25:0x0079, B:31:0x008d, B:33:0x0096, B:35:0x00c0, B:37:0x00cc, B:38:0x00df, B:40:0x00e9, B:42:0x00ef, B:43:0x0103, B:45:0x0109, B:46:0x010e, B:48:0x0133, B:49:0x013c, B:50:0x0173, B:52:0x0179, B:53:0x0180, B:56:0x018f, B:57:0x01c0, B:59:0x01e0, B:62:0x01e7, B:64:0x01fe, B:70:0x020d, B:74:0x0214, B:76:0x022b, B:78:0x0231, B:99:0x02e8, B:105:0x0319, B:107:0x031f, B:108:0x0327, B:102:0x0300, B:28:0x0085), top: B:120:0x0005, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179 A[Catch: all -> 0x032e, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0005, B:6:0x001a, B:8:0x0022, B:10:0x0038, B:12:0x0044, B:16:0x0057, B:20:0x0063, B:24:0x006f, B:25:0x0079, B:31:0x008d, B:33:0x0096, B:35:0x00c0, B:37:0x00cc, B:38:0x00df, B:40:0x00e9, B:42:0x00ef, B:43:0x0103, B:45:0x0109, B:46:0x010e, B:48:0x0133, B:49:0x013c, B:50:0x0173, B:52:0x0179, B:53:0x0180, B:56:0x018f, B:57:0x01c0, B:59:0x01e0, B:62:0x01e7, B:64:0x01fe, B:70:0x020d, B:74:0x0214, B:76:0x022b, B:78:0x0231, B:99:0x02e8, B:105:0x0319, B:107:0x031f, B:108:0x0327, B:102:0x0300, B:28:0x0085), top: B:120:0x0005, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0208 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized p a(Context context, String str, String str2, String str3) {
        String str4;
        int a2;
        String a3;
        boolean z;
        String a4;
        com.xiaomi.push.at atVar;
        boolean z2;
        JSONObject jSONObject;
        String b;
        synchronized (q.class) {
            TreeMap treeMap = new TreeMap();
            treeMap.put("devid", com.xiaomi.push.i.a(context, false));
            p pVar = a;
            if (pVar != null && !TextUtils.isEmpty(pVar.f1031a)) {
                treeMap.put("uuid", a.f1031a);
                int lastIndexOf = a.f1031a.lastIndexOf("/");
                if (lastIndexOf != -1) {
                    str4 = a.f1031a.substring(lastIndexOf + 1);
                    com.xiaomi.push.ao.a(context).a(treeMap);
                    String str5 = !m711a(context) ? "1000271" : str2;
                    String str6 = !m711a(context) ? "420100086271" : str3;
                    String str7 = !m711a(context) ? "com.xiaomi.xmsf" : str;
                    treeMap.put("appid", str5);
                    treeMap.put("apptoken", str6);
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str7, 16384);
                    treeMap.put(ISKeyConstant.LOGIN_KEY_VERSION_NUM, packageInfo == null ? String.valueOf(packageInfo.versionCode) : "0");
                    treeMap.put("sdkversion", Integer.toString(BuildConfig.VERSION_CODE));
                    treeMap.put("packagename", str7);
                    treeMap.put("model", com.xiaomi.push.k.a());
                    treeMap.put("board", Build.BOARD);
                    if (!com.xiaomi.push.j.m597d()) {
                        String str8 = TextUtils.isEmpty(com.xiaomi.push.i.b(context)) ? "" : "" + com.xiaomi.push.bc.a(b);
                        String d = com.xiaomi.push.i.d(context);
                        if (!TextUtils.isEmpty(str8) && !TextUtils.isEmpty(d)) {
                            str8 = str8 + Constants.ACCEPT_TIME_SEPARATOR_SP + d;
                        }
                        if (!TextUtils.isEmpty(str8)) {
                            treeMap.put(Constants.EXTRA_KEY_IMEI_MD5, str8);
                        }
                    }
                    treeMap.put("os", Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + com.xiaomi.push.j.e());
                    a2 = com.xiaomi.push.i.a();
                    if (a2 >= 0) {
                        treeMap.put("space_id", Integer.toString(a2));
                    }
                    treeMap.put(Constants.PHONE_BRAND, Build.BRAND + "");
                    treeMap.put("ram", com.xiaomi.push.i.m579a());
                    treeMap.put("rom", com.xiaomi.push.i.m584b());
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : treeMap.entrySet()) {
                        try {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        } catch (JSONException e) {
                            com.xiaomi.channel.commonutils.logger.b.d("failed to add data in json format: k=" + ((String) entry.getKey()) + ",v=" + ((String) entry.getValue()) + ". " + e);
                        }
                    }
                    a3 = av.a(jSONObject2.toString());
                    TreeMap treeMap2 = new TreeMap();
                    treeMap2.put("requestData", a3);
                    treeMap2.put("keyPairVer", "1");
                    if (a(context) < 2 && !TextUtils.isEmpty(a3)) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("r.data = " + a3);
                        z = true;
                        a4 = a(context, z);
                        if (TextUtils.isEmpty(a4)) {
                            if (z) {
                                treeMap = treeMap2;
                            }
                            try {
                                atVar = com.xiaomi.push.av.a(context, a4, treeMap);
                            } catch (IOException e2) {
                                com.xiaomi.channel.commonutils.logger.b.d("device registration request failed. " + e2);
                                atVar = null;
                            }
                            if (atVar != null && atVar.a == 200) {
                                String a5 = atVar.a();
                                if (!TextUtils.isEmpty(a5)) {
                                    try {
                                        jSONObject = new JSONObject(a5);
                                        try {
                                        } catch (JSONException e3) {
                                            e = e3;
                                            com.xiaomi.channel.commonutils.logger.b.d("failed to parse respone json data. " + e);
                                            if (z2) {
                                            }
                                            com.xiaomi.channel.commonutils.logger.b.m14a("fail to register push account. meet error.");
                                            return null;
                                        } catch (Throwable th) {
                                            th = th;
                                            com.xiaomi.channel.commonutils.logger.b.d("unknow throwable. " + th);
                                            if (z2) {
                                            }
                                            com.xiaomi.channel.commonutils.logger.b.m14a("fail to register push account. meet error.");
                                            return null;
                                        }
                                    } catch (JSONException e4) {
                                        e = e4;
                                        z2 = z;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z2 = z;
                                    }
                                    if (jSONObject.getInt("code") == 0) {
                                        JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                                        String string = jSONObject3.getString("ssecurity");
                                        String string2 = jSONObject3.getString("token");
                                        String string3 = jSONObject3.getString("userId");
                                        if (TextUtils.isEmpty(str4)) {
                                            str4 = "an" + com.xiaomi.push.bc.a(6);
                                        }
                                        p pVar2 = new p(string3 + "@xiaomi.com/" + str4, string2, string, str5, str6, str7, com.xiaomi.push.y.a());
                                        a(context, pVar2);
                                        a = pVar2;
                                        a(context, 0);
                                        com.xiaomi.channel.commonutils.logger.b.m14a("device registration is successful. " + string3);
                                        return pVar2;
                                    }
                                    z2 = z;
                                    t.a(context, jSONObject.getInt("code"), jSONObject.optString("description"));
                                    com.xiaomi.channel.commonutils.logger.b.m14a("device registration resp: " + a5);
                                    if (z2 && com.xiaomi.push.av.b(context)) {
                                        a(context, a(context) + 1);
                                    }
                                    com.xiaomi.channel.commonutils.logger.b.m14a("fail to register push account. meet error.");
                                    return null;
                                }
                            }
                            z2 = z;
                            if (z2) {
                                a(context, a(context) + 1);
                            }
                            com.xiaomi.channel.commonutils.logger.b.m14a("fail to register push account. meet error.");
                            return null;
                        }
                        return null;
                    }
                    z = false;
                    a4 = a(context, z);
                    if (TextUtils.isEmpty(a4)) {
                    }
                }
            }
            str4 = null;
            com.xiaomi.push.ao.a(context).a(treeMap);
            if (!m711a(context)) {
            }
            if (!m711a(context)) {
            }
            if (!m711a(context)) {
            }
            treeMap.put("appid", str5);
            treeMap.put("apptoken", str6);
            PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(str7, 16384);
            treeMap.put(ISKeyConstant.LOGIN_KEY_VERSION_NUM, packageInfo2 == null ? String.valueOf(packageInfo2.versionCode) : "0");
            treeMap.put("sdkversion", Integer.toString(BuildConfig.VERSION_CODE));
            treeMap.put("packagename", str7);
            treeMap.put("model", com.xiaomi.push.k.a());
            treeMap.put("board", Build.BOARD);
            if (!com.xiaomi.push.j.m597d()) {
            }
            treeMap.put("os", Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + com.xiaomi.push.j.e());
            a2 = com.xiaomi.push.i.a();
            if (a2 >= 0) {
            }
            treeMap.put(Constants.PHONE_BRAND, Build.BRAND + "");
            treeMap.put("ram", com.xiaomi.push.i.m579a());
            treeMap.put("rom", com.xiaomi.push.i.m584b());
            JSONObject jSONObject22 = new JSONObject();
            while (r9.hasNext()) {
            }
            a3 = av.a(jSONObject22.toString());
            TreeMap treeMap22 = new TreeMap();
            treeMap22.put("requestData", a3);
            treeMap22.put("keyPairVer", "1");
            if (a(context) < 2) {
                com.xiaomi.channel.commonutils.logger.b.m14a("r.data = " + a3);
                z = true;
                a4 = a(context, z);
                if (TextUtils.isEmpty(a4)) {
                }
            }
            z = false;
            a4 = a(context, z);
            if (TextUtils.isEmpty(a4)) {
            }
        }
    }

    private static String a(Context context, boolean z) {
        String a2 = b.a(context).a();
        String str = z ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (com.xiaomi.push.y.b()) {
            return "http://10.38.162.35:9085" + str;
        } else if (com.xiaomi.push.n.China.name().equals(a2)) {
            return "https://cn.register.xmpush.xiaomi.com" + str;
        } else {
            return null;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m711a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    private static void a(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_account", 0).edit();
        edit.putInt("enc_req_fail_count", i);
        edit.commit();
    }

    private static int a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    public static void a(Context context, p pVar) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_account", 0).edit();
        edit.putString("uuid", pVar.f1031a);
        edit.putString("security", pVar.c);
        edit.putString("token", pVar.b);
        edit.putString(Constants.APP_ID, pVar.d);
        edit.putString(Constants.PACKAGE_NAME, pVar.f);
        edit.putString("app_token", pVar.e);
        edit.putInt("env_type", pVar.a);
        edit.commit();
        a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m710a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        a = null;
        a();
    }

    public static void a(a aVar) {
        f1032a = aVar;
    }

    public static void a() {
        a aVar = f1032a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m709a(Context context) {
        p m708a = m708a(context);
        if (m708a != null && !TextUtils.isEmpty(m708a.f1031a)) {
            String[] split = m708a.f1031a.split("@");
            if (split.length > 0) {
                return split[0];
            }
        }
        return null;
    }
}