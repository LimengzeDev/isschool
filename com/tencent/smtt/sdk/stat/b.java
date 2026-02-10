package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsCoreLoadStat;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.sdk.TbsShareManager;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.h;
import com.tencent.smtt.utils.l;
import com.tencent.smtt.utils.o;
import com.tencent.smtt.utils.s;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

public class b {
    public static byte[] a;
    private static ThirdAppInfoNew b;
    private static Map<String, String> c;

    static {
        try {
            a = "65dRa93L".getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(Context context) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("cpuabi", com.tencent.smtt.utils.b.c() ? "64" : "32");
                s.b();
            } catch (Throwable unused) {
                jSONObject2 = jSONObject;
                jSONObject = jSONObject2;
                if (jSONObject != null) {
                }
            }
        } catch (Throwable unused2) {
        }
        return jSONObject != null ? "" : jSONObject.toString();
    }

    public static void a(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        a(thirdAppInfoNew, context, null, null);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.tencent.smtt.sdk.stat.b$1] */
    public static void a(final ThirdAppInfoNew thirdAppInfoNew, final Context context, final String str, final String str2) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str3;
                String str4;
                String str5;
                String str6;
                com.tencent.smtt.utils.b.b(context, thirdAppInfoNew.sGuid);
                thirdAppInfoNew.sCpu = com.tencent.smtt.utils.b.a();
                if (Build.VERSION.SDK_INT < 8) {
                    return;
                }
                JSONObject jSONObject = null;
                if (b.a == null) {
                    try {
                        b.a = "65dRa93L".getBytes("utf-8");
                    } catch (UnsupportedEncodingException unused) {
                        b.a = null;
                        TbsLog.e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                    }
                }
                if (b.a == null) {
                    TbsLog.e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
                    return;
                }
                String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                if (TextUtils.isEmpty(string)) {
                    str3 = "";
                    str4 = str3;
                } else {
                    str4 = string.substring(0, string.indexOf("&"));
                    str3 = string.substring(string.indexOf("&") + 1, string.length());
                }
                boolean z = TextUtils.isEmpty(str4) || str4.length() != 96 || TextUtils.isEmpty(str3) || str3.length() != 24;
                try {
                    o a2 = o.a();
                    if (z) {
                        str5 = a2.b() + h.a().b();
                    } else {
                        str5 = a2.i() + str4;
                    }
                    TbsLog.i("sdkreport", "Post post_url is " + str5);
                    TbsLog.i("sdkreport", "Post getDESString is " + h.c());
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str5).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(20000);
                    if (Build.VERSION.SDK_INT > 13) {
                        httpURLConnection.setRequestProperty("Connection", "close");
                    }
                    try {
                        jSONObject = b.c(thirdAppInfoNew, context);
                    } catch (Exception e) {
                        TbsLog.i(e);
                    }
                    if (jSONObject == null) {
                        TbsLog.e("sdkreport", "post -- jsonData is null!");
                        return;
                    }
                    try {
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(str, str2);
                                str6 = jSONObject2.toString();
                            } catch (Throwable unused2) {
                                str6 = "";
                            }
                            jSONObject.put("EXT_INFO", str6);
                            jSONObject.put("PV", 0);
                        }
                    } catch (Exception e2) {
                        TbsLog.i(e2);
                    }
                    try {
                        TbsLog.i("sdkreport", "Post jsonData.toString() is " + jSONObject.toString());
                        byte[] bytes = jSONObject.toString().getBytes("utf-8");
                        byte[] a3 = z ? h.a().a(bytes) : h.a(bytes, str3);
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a3.length));
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(a3);
                            outputStream.flush();
                            if (httpURLConnection.getResponseCode() == 200) {
                                TbsLog.i("SDKPVReport", "Post successful!");
                                TbsLog.i("SDKPVReport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                b.b(context, b.b(httpURLConnection, str3, z));
                                return;
                            }
                            TbsLog.e("SDKPVReport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                            tbsLogInfo.setErrorCode(126);
                            tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_PV_UPLOAD_STAT, tbsLogInfo);
                        } catch (Throwable th) {
                            TbsLog.e("SDKPVReport", "Post failed -- exceptions:" + th.getMessage());
                            TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                            tbsLogInfo2.setErrorCode(126);
                            tbsLogInfo2.setFailDetail(th);
                            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_PV_UPLOAD_STAT, tbsLogInfo2);
                        }
                    } catch (Throwable unused3) {
                    }
                } catch (IOException e3) {
                    TbsLog.e("sdkreport", "Post failed -- IOException:" + e3);
                } catch (AssertionError e4) {
                    TbsLog.e("sdkreport", "Post failed -- AssertionError:" + e4);
                } catch (Exception e5) {
                    TbsLog.e("sdkreport", "Post failed -- Exception:" + e5);
                } catch (NoClassDefFoundError e6) {
                    TbsLog.e("sdkreport", "Post failed -- NoClassDefFoundError:" + e6);
                }
            }
        }.start();
    }

    private static void a(Context context, int i) {
        TbsLog.i("HttpUtils", "updatePVConfig command is " + i);
        if (i == 1) {
            TbsPVConfig.getInstance(context).clear();
        }
        if (i == 2) {
            TbsPVConfig.getInstance(context).update(c);
        }
    }

    public static void a(Context context, String str, String str2) {
        if (b == null) {
            ThirdAppInfoNew thirdAppInfoNew = new ThirdAppInfoNew();
            thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
            o.a(context);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
            thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.e(context);
            String a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
            if (!TextUtils.isEmpty(a2)) {
                thirdAppInfoNew.sMetaData = a2;
            }
            thirdAppInfoNew.sGuid = "";
            thirdAppInfoNew.sQua2 = l.a(context, "" + QbSdk.getTbsVersion(context));
            thirdAppInfoNew.sLc = "";
            String j = com.tencent.smtt.utils.b.j(context);
            String h = com.tencent.smtt.utils.b.h(context);
            String i = com.tencent.smtt.utils.b.i(context);
            String k = com.tencent.smtt.utils.b.k(context);
            if (h != null && !"".equals(h)) {
                thirdAppInfoNew.sImei = h;
            }
            if (i != null && !"".equals(i)) {
                thirdAppInfoNew.sImsi = i;
            }
            if (!TextUtils.isEmpty(k)) {
                thirdAppInfoNew.sAndroidID = k;
            }
            if (j != null && !"".equals(j)) {
                thirdAppInfoNew.sMac = j;
            }
            thirdAppInfoNew.iPv = 0L;
            if (QbSdk.getTbsVersion(context) > 0) {
                thirdAppInfoNew.iCoreType = 1;
            } else {
                thirdAppInfoNew.iCoreType = 0;
                thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
            }
            thirdAppInfoNew.sAppVersionName = context.getApplicationInfo().packageName;
            thirdAppInfoNew.sAppSignature = b(context);
            b = thirdAppInfoNew;
        }
        a(b, context, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0139, code lost:
        if (r15 != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7 A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c8, B:33:0x00fc, B:35:0x0102, B:37:0x0106, B:39:0x010c, B:40:0x010e, B:42:0x0114, B:44:0x0118, B:46:0x011e, B:47:0x0120, B:50:0x012d, B:52:0x0133, B:55:0x013b, B:63:0x014b, B:65:0x0155, B:66:0x015d, B:53:0x0137, B:56:0x013e, B:59:0x0144, B:30:0x00c2), top: B:75:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c8, B:33:0x00fc, B:35:0x0102, B:37:0x0106, B:39:0x010c, B:40:0x010e, B:42:0x0114, B:44:0x0118, B:46:0x011e, B:47:0x0120, B:50:0x012d, B:52:0x0133, B:55:0x013b, B:63:0x014b, B:65:0x0155, B:66:0x015d, B:53:0x0137, B:56:0x013e, B:59:0x0144, B:30:0x00c2), top: B:75:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2 A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c8, B:33:0x00fc, B:35:0x0102, B:37:0x0106, B:39:0x010c, B:40:0x010e, B:42:0x0114, B:44:0x0118, B:46:0x011e, B:47:0x0120, B:50:0x012d, B:52:0x0133, B:55:0x013b, B:63:0x014b, B:65:0x0155, B:66:0x015d, B:53:0x0137, B:56:0x013e, B:59:0x0144, B:30:0x00c2), top: B:75:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0114 A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c8, B:33:0x00fc, B:35:0x0102, B:37:0x0106, B:39:0x010c, B:40:0x010e, B:42:0x0114, B:44:0x0118, B:46:0x011e, B:47:0x0120, B:50:0x012d, B:52:0x0133, B:55:0x013b, B:63:0x014b, B:65:0x0155, B:66:0x015d, B:53:0x0137, B:56:0x013e, B:59:0x0144, B:30:0x00c2), top: B:75:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0155 A[Catch: all -> 0x016f, TryCatch #2 {all -> 0x016f, blocks: (B:24:0x0073, B:26:0x00b7, B:27:0x00b9, B:29:0x00bd, B:31:0x00c8, B:33:0x00fc, B:35:0x0102, B:37:0x0106, B:39:0x010c, B:40:0x010e, B:42:0x0114, B:44:0x0118, B:46:0x011e, B:47:0x0120, B:50:0x012d, B:52:0x0133, B:55:0x013b, B:63:0x014b, B:65:0x0155, B:66:0x015d, B:53:0x0137, B:56:0x013e, B:59:0x0144, B:30:0x00c2), top: B:75:0x0073 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, String str, String str2, String str3, int i, boolean z, long j, boolean z2) {
        String str4;
        ThirdAppInfoNew thirdAppInfoNew;
        String a2;
        String j2;
        String h;
        String i2;
        String k;
        if (QbSdk.getSettings() != null && QbSdk.getSettings().containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.getSettings().get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.i("sdkreport", "[HttpUtils.doReport] -- SET_SENDREQUEST_AND_UPLOAD is false");
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (TbsConfig.APP_QQ.equals(applicationInfo.packageName)) {
                str4 = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0).versionName;
                try {
                    if (!TextUtils.isEmpty(QbSdk.getQQBuildNumber())) {
                        str4 = str4 + "." + QbSdk.getQQBuildNumber();
                    }
                } catch (Exception e) {
                    e = e;
                    TbsLog.i(e);
                    thirdAppInfoNew = new ThirdAppInfoNew();
                    thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                    o.a(context);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                    thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
                    thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.e(context);
                    a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
                    if (!TextUtils.isEmpty(a2)) {
                    }
                    thirdAppInfoNew.sGuid = str;
                    if (z) {
                    }
                    thirdAppInfoNew.sLc = str3;
                    j2 = com.tencent.smtt.utils.b.j(context);
                    h = com.tencent.smtt.utils.b.h(context);
                    TbsLog.i("sdkreport", "HttpUtils.doReport(): getImeiEnable = " + com.tencent.smtt.utils.b.g(context) + " imei is " + h);
                    i2 = com.tencent.smtt.utils.b.i(context);
                    k = com.tencent.smtt.utils.b.k(context);
                    if (h != null) {
                        thirdAppInfoNew.sImei = h;
                    }
                    if (i2 != null) {
                        thirdAppInfoNew.sImsi = i2;
                    }
                    if (!TextUtils.isEmpty(k)) {
                    }
                    if (j2 != null) {
                        thirdAppInfoNew.sMac = j2;
                    }
                    thirdAppInfoNew.iPv = i;
                    if (TbsShareManager.isThirdPartyApp(context)) {
                    }
                    TbsLog.i(th);
                }
            } else {
                str4 = "";
            }
        } catch (Exception e2) {
            e = e2;
            str4 = "";
        }
        try {
            thirdAppInfoNew = new ThirdAppInfoNew();
            thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
            o.a(context);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            thirdAppInfoNew.sTime = simpleDateFormat2.format(Calendar.getInstance().getTime());
            thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.e(context);
            a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
            if (!TextUtils.isEmpty(a2)) {
                thirdAppInfoNew.sMetaData = a2;
            }
            thirdAppInfoNew.sGuid = str;
            if (z) {
                thirdAppInfoNew.sQua2 = l.a(context);
            } else {
                thirdAppInfoNew.sQua2 = str2;
                thirdAppInfoNew.bIsSandboxMode = z2;
            }
            thirdAppInfoNew.sLc = str3;
            j2 = com.tencent.smtt.utils.b.j(context);
            h = com.tencent.smtt.utils.b.h(context);
            TbsLog.i("sdkreport", "HttpUtils.doReport(): getImeiEnable = " + com.tencent.smtt.utils.b.g(context) + " imei is " + h);
            i2 = com.tencent.smtt.utils.b.i(context);
            k = com.tencent.smtt.utils.b.k(context);
            if (h != null && !"".equals(h)) {
                thirdAppInfoNew.sImei = h;
            }
            if (i2 != null && !"".equals(i2)) {
                thirdAppInfoNew.sImsi = i2;
            }
            if (!TextUtils.isEmpty(k)) {
                thirdAppInfoNew.sAndroidID = k;
            }
            if (j2 != null && !"".equals(j2)) {
                thirdAppInfoNew.sMac = j2;
            }
            thirdAppInfoNew.iPv = i;
            if (TbsShareManager.isThirdPartyApp(context)) {
                thirdAppInfoNew.iCoreType = z ? 1 : 0;
                if (z && z2) {
                    thirdAppInfoNew.iCoreType = 3;
                }
                thirdAppInfoNew.sAppVersionName = str4;
                thirdAppInfoNew.sAppSignature = b(context);
                if (!z) {
                }
                b = thirdAppInfoNew;
                s.a(context, "pv_report", "");
                s.h(context);
                a(thirdAppInfoNew, context.getApplicationContext());
                return;
            }
            if (!z) {
                thirdAppInfoNew.iCoreType = 0;
            } else if (TbsShareManager.getCoreFormOwn()) {
                thirdAppInfoNew.iCoreType = 2;
            } else {
                thirdAppInfoNew.iCoreType = 1;
            }
            thirdAppInfoNew.sAppVersionName = str4;
            thirdAppInfoNew.sAppSignature = b(context);
            if (!z) {
                thirdAppInfoNew.sWifiConnectedTime = j;
                thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
            }
            b = thirdAppInfoNew;
            s.a(context, "pv_report", "");
            s.h(context);
            a(thirdAppInfoNew, context.getApplicationContext());
            return;
        } catch (Throwable th) {
            TbsLog.i(th);
        }
        TbsLog.i(th);
    }

    private static boolean a(Map<String, String> map, Map<String, String> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!(entry.getValue() == null ? "" : entry.getValue()).equals(map2.get(entry.getKey()) != null ? map2.get(entry.getKey()) : "")) {
                return false;
            }
        }
        return true;
    }

    private static String b(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                byte[] digest = messageDigest.digest();
                if (digest != null) {
                    StringBuilder sb = new StringBuilder("");
                    if (digest != null && digest.length > 0) {
                        for (int i = 0; i < digest.length; i++) {
                            String upperCase = Integer.toHexString(digest[i] & 255).toUpperCase();
                            if (i > 0) {
                                sb.append(Constants.COLON_SEPARATOR);
                            }
                            if (upperCase.length() < 2) {
                                sb.append(0);
                            }
                            sb.append(upperCase);
                        }
                        return sb.toString();
                    }
                    return null;
                }
            }
        } catch (Exception e) {
            TbsLog.i(e);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(17:1|(2:2|3)|(13:(1:73)|9|10|11|12|13|(2:14|(1:16)(1:17))|(1:19)(2:35|36)|20|21|(2:27|28)|23|24)(1:7)|8|9|10|11|12|13|(3:14|(0)(0)|16)|(0)(0)|20|21|(0)|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        com.tencent.smtt.utils.TbsLog.i(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
        r1 = r6;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
        r1 = r6;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
        com.tencent.smtt.utils.TbsLog.i(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a9, code lost:
        com.tencent.smtt.utils.TbsLog.i(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ac, code lost:
        if (r2 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ae, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b3, code lost:
        com.tencent.smtt.utils.TbsLog.i(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b6, code lost:
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d6, code lost:
        if (r1 != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d8, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00dd, code lost:
        com.tencent.smtt.utils.TbsLog.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e0, code lost:
        if (r2 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e2, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e6, code lost:
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e7, code lost:
        com.tencent.smtt.utils.TbsLog.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ea, code lost:
        throw r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: all -> 0x0090, Exception -> 0x0094, LOOP:0: B:17:0x003b->B:19:0x0042, LOOP_END, TryCatch #12 {Exception -> 0x0094, all -> 0x0090, blocks: (B:16:0x0039, B:17:0x003b, B:19:0x0042, B:21:0x005d, B:22:0x006f), top: B:85:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d A[Catch: all -> 0x0090, Exception -> 0x0094, TryCatch #12 {Exception -> 0x0094, all -> 0x0090, blocks: (B:16:0x0039, B:17:0x003b, B:19:0x0042, B:21:0x005d, B:22:0x006f), top: B:85:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f A[Catch: all -> 0x0090, Exception -> 0x0094, TRY_LEAVE, TryCatch #12 {Exception -> 0x0094, all -> 0x0090, blocks: (B:16:0x0039, B:17:0x003b, B:19:0x0042, B:21:0x005d, B:22:0x006f), top: B:85:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005b A[EDGE_INSN: B:86:0x005b->B:20:0x005b ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(HttpURLConnection httpURLConnection, String str, boolean z) {
        InputStream inputStream;
        String contentEncoding;
        InputStream inflaterInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int read;
        ByteArrayOutputStream byteArrayOutputStream2 = 0;
        r1 = null;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        byteArrayOutputStream2 = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                contentEncoding = httpURLConnection.getContentEncoding();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
        if (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) {
            if (contentEncoding != null && contentEncoding.equalsIgnoreCase("deflate")) {
                inflaterInputStream = new InflaterInputStream(inputStream, new Inflater(true));
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            bArr = new byte[128];
            while (true) {
                read = inputStream.read(bArr);
                if (read != -1) {
                    break;
                }
                TbsLog.i("HttpUtils", "getResponseFromConnection len is " + read);
                byteArrayOutputStream.write(bArr, 0, read);
            }
            String str2 = !z ? new String(h.a().c(byteArrayOutputStream.toByteArray())) : new String(h.b(byteArrayOutputStream.toByteArray(), str));
            byteArrayOutputStream.close();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    TbsLog.i(e2);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("getResponseFromConnection,response=");
            sb.append(str2);
            byteArrayOutputStream2 = ";isUseRSA=";
            sb.append(";isUseRSA=");
            sb.append(z);
            TbsLog.i("HttpUtils", sb.toString());
            return str2;
        }
        inflaterInputStream = new GZIPInputStream(inputStream);
        inputStream = inflaterInputStream;
        byteArrayOutputStream = new ByteArrayOutputStream();
        bArr = new byte[128];
        while (true) {
            read = inputStream.read(bArr);
            if (read != -1) {
            }
            TbsLog.i("HttpUtils", "getResponseFromConnection len is " + read);
            byteArrayOutputStream.write(bArr, 0, read);
        }
        if (!z) {
        }
        byteArrayOutputStream.close();
        if (inputStream != null) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getResponseFromConnection,response=");
        sb2.append(str2);
        byteArrayOutputStream2 = ";isUseRSA=";
        sb2.append(";isUseRSA=");
        sb2.append(z);
        TbsLog.i("HttpUtils", sb2.toString());
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                a(context, 1);
                return;
            }
            c = new HashMap();
            for (String str2 : str.split("\\|")) {
                try {
                    String[] split = str2.split("=");
                    if (split.length == 2) {
                        b(context, split[0], split[1]);
                    }
                } catch (Exception e) {
                    TbsLog.i(e);
                }
            }
            int c2 = c(context);
            TbsLog.i("HttpUtils", "readResponse, after processSwitchKeyValue mMapFromResponse is " + c.toString() + " commandForUpdatePVC is " + c2);
            a(context, c2);
        } catch (Exception e2) {
            TbsLog.i(e2);
        }
    }

    private static void b(Context context, String str, String str2) {
        TbsLog.i("HttpUtils", "PV Config Receive. Key: " + str + ", value: " + str2);
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if ("resetCfg24".equals(str) && "true".equals(str2)) {
            d(context);
        } else {
            c.put(str, str2);
        }
    }

    private static int c(Context context) {
        Map<String, String> map = c;
        if (map == null || map.size() == 0) {
            return 1;
        }
        Map<String, String> pVCLocal = TbsPVConfig.getInstance(context).getPVCLocal();
        TbsLog.i("HttpUtils", "getCommandForUpdatePVC, mMapPVCLocal is " + pVCLocal.toString());
        return (pVCLocal == null || pVCLocal.size() == 0 || !a(c, pVCLocal)) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject c(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        String tid;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("APPNAME", thirdAppInfoNew.sAppName);
            jSONObject.put("TIME", thirdAppInfoNew.sTime);
            jSONObject.put("QUA2", thirdAppInfoNew.sQua2);
            jSONObject.put("LC", thirdAppInfoNew.sLc);
            jSONObject.put("GUID", thirdAppInfoNew.sGuid);
            jSONObject.put("IMEI", thirdAppInfoNew.sImei);
            jSONObject.put("IMSI", thirdAppInfoNew.sImsi);
            jSONObject.put("MAC", thirdAppInfoNew.sMac);
            jSONObject.put("PV", thirdAppInfoNew.iPv);
            jSONObject.put("CORETYPE", thirdAppInfoNew.iCoreType);
            jSONObject.put("APPVN", thirdAppInfoNew.sAppVersionName);
            jSONObject.put("APPMETADATA", thirdAppInfoNew.sMetaData);
            jSONObject.put("VERSION_CODE", thirdAppInfoNew.sVersionCode);
            jSONObject.put("CPU", thirdAppInfoNew.sCpu);
            jSONObject.put("SIGNATURE", thirdAppInfoNew.sAppSignature == null ? "0" : thirdAppInfoNew.sAppSignature);
            String a2 = a(context);
            TbsLog.i("sdkreport", "addInfo is " + a2);
            if (!TextUtils.isEmpty(a2)) {
                jSONObject.put("EXT_INFO", a2);
            }
            jSONObject.put("PROTOCOL_VERSION", 3);
            jSONObject.put("ANDROID_ID", thirdAppInfoNew.sAndroidID);
            jSONObject.put("HOST_COREVERSION", 0);
            jSONObject.put("DECOUPLE_COREVERSION", 0);
            jSONObject.put("WIFICONNECTEDTIME", thirdAppInfoNew.sWifiConnectedTime);
            jSONObject.put("CORE_EXIST", thirdAppInfoNew.localCoreVersion);
            int loadErrorCode = TbsCoreLoadStat.getLoadErrorCode();
            if (thirdAppInfoNew.localCoreVersion <= 0) {
                jSONObject.put("TBS_ERROR_CODE", TbsDownloadConfig.getInstance(context).getDownloadInterruptCode());
            } else {
                jSONObject.put("TBS_ERROR_CODE", loadErrorCode);
            }
            if (loadErrorCode == -1) {
                TbsLog.e("sdkreport", "ATTENTION: Load errorCode missed!");
            }
            try {
                if (QbSdk.getTID() != null) {
                    if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_QQ)) {
                        tid = QbSdk.getTID();
                    } else if (thirdAppInfoNew.sAppName.equals("com.tencent.mm")) {
                        tid = QbSdk.getTID();
                    }
                    jSONObject.put("TID", tid);
                    jSONObject.put("TIDTYPE", 0);
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            TbsLog.e("sdkreport", "getPostData exception!");
            return null;
        }
    }

    private static void d(Context context) {
        SharedPreferences.Editor edit = TbsDownloadConfig.getInstance(context).mPreferences.edit();
        edit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
        edit.apply();
    }
}