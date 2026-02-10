package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.c;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.g;
import com.vivo.push.util.VivoPushException;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
    static boolean a = false;
    private static String b = null;
    private static Context c = null;
    private static Handler d = null;
    private static String e = null;
    private static final Object f = new byte[0];
    private static l g = null;
    private static HandlerThread h = null;
    private static int i = 0;
    private static boolean j = false;
    private static String k = "";
    private static String l = "";
    private static boolean m = false;
    private static boolean n = false;
    private static JSONObject o = null;
    private static JSONObject p = null;
    private static boolean q = false;
    private static int r = 0;
    private static int s = 0;
    private static JSONObject t = null;
    private static long u = -1;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:1|(1:3)(1:142)|(3:4|5|(2:7|8))|(1:10)|11|(3:127|128|(33:130|(3:132|(2:134|135)|19)(3:136|(2:138|135)|19)|20|(1:22)(1:124)|23|(1:25)(4:(1:109)(1:123)|(2:113|(2:115|(1:117)))|118|(1:122))|26|(2:28|29)(3:(1:102)(1:107)|103|(1:105)(1:106))|30|(2:32|(1:34))|35|36|37|38|(1:40)|41|(1:43)(1:97)|44|(1:46)(1:96)|47|48|(1:50)|51|(6:53|(3:55|(1:57)(1:71)|58)(1:72)|59|(2:61|(1:66))(1:70)|67|(1:69))|73|(1:95)(1:79)|(1:81)(1:94)|(1:83)|84|(1:86)(1:93)|(1:88)|90|91))|13|(2:15|(1:17)(1:125))(1:126)|18|19|20|(0)(0)|23|(0)(0)|26|(0)(0)|30|(0)|35|36|37|38|(0)|41|(0)(0)|44|(0)(0)|47|48|(0)|51|(0)|73|(1:75)|95|(0)(0)|(0)|84|(0)(0)|(0)|90|91) */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035f A[Catch: Exception -> 0x0386, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0367 A[Catch: Exception -> 0x0386, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0374 A[Catch: Exception -> 0x0386, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x037e A[Catch: Exception -> 0x0386, TRY_LEAVE, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0 A[Catch: Exception -> 0x0384, TryCatch #2 {Exception -> 0x0384, blocks: (B:17:0x0078, B:19:0x0080, B:21:0x0089, B:23:0x009a, B:24:0x00a0, B:37:0x00e0, B:39:0x00f0, B:41:0x00f8, B:43:0x0105, B:64:0x0192, B:72:0x01a7, B:74:0x01c3, B:76:0x01fc, B:77:0x0202, B:68:0x019d, B:45:0x0113, B:48:0x012a, B:50:0x0136, B:52:0x0147, B:54:0x0157, B:55:0x0161, B:57:0x017f, B:46:0x011e, B:25:0x00a5, B:27:0x00b6, B:28:0x00bd, B:30:0x00ce, B:33:0x00d7), top: B:144:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105 A[Catch: Exception -> 0x0384, TryCatch #2 {Exception -> 0x0384, blocks: (B:17:0x0078, B:19:0x0080, B:21:0x0089, B:23:0x009a, B:24:0x00a0, B:37:0x00e0, B:39:0x00f0, B:41:0x00f8, B:43:0x0105, B:64:0x0192, B:72:0x01a7, B:74:0x01c3, B:76:0x01fc, B:77:0x0202, B:68:0x019d, B:45:0x0113, B:48:0x012a, B:50:0x0136, B:52:0x0147, B:54:0x0157, B:55:0x0161, B:57:0x017f, B:46:0x011e, B:25:0x00a5, B:27:0x00b6, B:28:0x00bd, B:30:0x00ce, B:33:0x00d7), top: B:144:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c3 A[Catch: Exception -> 0x0384, TryCatch #2 {Exception -> 0x0384, blocks: (B:17:0x0078, B:19:0x0080, B:21:0x0089, B:23:0x009a, B:24:0x00a0, B:37:0x00e0, B:39:0x00f0, B:41:0x00f8, B:43:0x0105, B:64:0x0192, B:72:0x01a7, B:74:0x01c3, B:76:0x01fc, B:77:0x0202, B:68:0x019d, B:45:0x0113, B:48:0x012a, B:50:0x0136, B:52:0x0147, B:54:0x0157, B:55:0x0161, B:57:0x017f, B:46:0x011e, B:25:0x00a5, B:27:0x00b6, B:28:0x00bd, B:30:0x00ce, B:33:0x00d7), top: B:144:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0250 A[Catch: Exception -> 0x0386, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029c A[Catch: Exception -> 0x0386, TRY_ENTER, TryCatch #0 {Exception -> 0x0386, blocks: (B:79:0x0216, B:81:0x0250, B:82:0x0256, B:86:0x0282, B:90:0x028e, B:93:0x029c, B:94:0x02a5, B:98:0x02e3, B:102:0x02ee, B:104:0x02f7, B:106:0x02ff, B:109:0x0309, B:111:0x030f, B:113:0x031e, B:115:0x032a, B:112:0x0314, B:103:0x02f3, B:116:0x0331, B:118:0x0346, B:120:0x0351, B:122:0x0355, B:125:0x035f, B:128:0x0367, B:129:0x036c, B:131:0x0374, B:134:0x037e), top: B:140:0x0216 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONObject a(boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        boolean z4;
        String str3;
        int i2;
        int h2;
        String str4;
        int i3;
        boolean z5;
        int i4;
        Object a2;
        int i5;
        int g2;
        TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        String b2 = b(c);
        String i6 = com.tencent.smtt.utils.b.i(c);
        String h3 = com.tencent.smtt.utils.b.h(c);
        String k2 = com.tencent.smtt.utils.b.k(c);
        String id = TimeZone.getDefault().getID();
        String str5 = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) c.getSystemService("phone");
            TelephonyManager telephonyManager2 = telephonyManager;
            if (telephonyManager != null) {
                id = AdvanceSetting.CLEAR_NOTIFICATION;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (id == null) {
            id = "";
        }
        JSONObject jSONObject = new JSONObject();
        if (z3) {
            try {
            } catch (Exception unused) {
                str3 = LOGTAG;
            }
            if (com.tencent.smtt.utils.s.b(c)) {
                jSONObject.put("REQUEST_TPATCH", 1);
                if (com.tencent.smtt.utils.b.c()) {
                    str = "TBSDV";
                    if (m.a(c).c("stable_64_tpatch_fail") == 1) {
                        jSONObject.put("REQUEST_TPATCH", 0);
                        str2 = "[TbsDownloader.postJsonData] stable_64_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                        TbsLog.i(LOGTAG, str2);
                        z4 = true;
                    }
                    z4 = false;
                } else {
                    str = "TBSDV";
                    if (m.a(c).c("stable_32_tpatch_fail") == 1) {
                        jSONObject.put("REQUEST_TPATCH", 0);
                        str2 = "[TbsDownloader.postJsonData] stable_32_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                        TbsLog.i(LOGTAG, str2);
                        z4 = true;
                    }
                    z4 = false;
                }
                jSONObject.put("TIMEZONEID", str5);
                jSONObject.put("COUNTRYISO", id);
                if (com.tencent.smtt.utils.b.c()) {
                    i2 = 1;
                } else {
                    i2 = 1;
                    jSONObject.put("REQUEST_64", 1);
                }
                jSONObject.put("PROTOCOLVERSION", i2);
                if (TbsShareManager.isThirdPartyApp(c)) {
                    h2 = z3 ? o.a().h(c) : o.a().l(c);
                    if (h2 == 0 && o.a().k(c)) {
                        h2 = -1;
                        if (TbsConfig.APP_QQ.equals(c.getApplicationInfo().packageName)) {
                            TbsPVConfig.releaseInstance();
                            if (TbsPVConfig.getInstance(c).getLocalCoreVersionMoreTimes() == 1) {
                                h2 = o.a().h(c);
                            }
                        }
                    }
                    TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + h2 + " isDownloadForeground=" + z2);
                    if (z2 && !o.a().k(c)) {
                        h2 = 0;
                    }
                } else {
                    h2 = o.a().l(c);
                }
                if (z) {
                    jSONObject.put("FUNCTION", h2 == 0 ? 0 : 1);
                    str4 = h2 == 0 ? "C" : "B";
                } else {
                    jSONObject.put("FUNCTION", 2);
                    str4 = "A";
                }
                com.tencent.smtt.utils.s.a(ISMsgConstant.CHAT_TYPE_CHARGE_NO + str4);
                if (TbsShareManager.isThirdPartyApp(c)) {
                    JSONArray f2 = f();
                    jSONObject.put("TBSVLARR", f2);
                    k = f2.toString();
                    com.tencent.smtt.utils.s.a("3is" + f2.toString());
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, f2.toString());
                    tbsDownloadConfig.commit();
                    if (QbSdk.c) {
                        jSONObject.put("THIRDREQ", 1);
                    }
                }
                jSONObject.put("APPN", c.getPackageName());
                SharedPreferences sharedPreferences = tbsDownloadConfig.mPreferences;
                str3 = LOGTAG;
                jSONObject.put("APPVN", a(sharedPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
                jSONObject.put("APPVC", tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
                jSONObject.put("APPMETA", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
                jSONObject.put("TBSSDKV", 44226);
                jSONObject.put("TBSV", h2);
                if (h2 == 0) {
                    jSONObject.put("ISFORCE", true);
                }
                l = "" + h2;
                com.tencent.smtt.utils.s.a("4is" + h2);
                jSONObject.put("DOWNLOADDECOUPLECORE", !z3 ? 1 : 0);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(!z3 ? 1 : 0));
                tbsDownloadConfig.commit();
                if (h2 != 0) {
                    jSONObject.put("TBSBACKUPV", g.c(z3));
                }
                jSONObject.put("CPU", e);
                jSONObject.put("UA", b2);
                jSONObject.put("IMSI", a(i6));
                jSONObject.put("IMEI", a(h3));
                jSONObject.put("ANDROID_ID", a(k2));
                jSONObject.put("GUID", com.tencent.smtt.utils.b.f(c));
                if (!TbsShareManager.isThirdPartyApp(c)) {
                    if (h2 != 0) {
                        jSONObject.put("STATUS", QbSdk.a(c, h2) ? 0 : 1);
                        i5 = 0;
                    } else {
                        i5 = 0;
                        jSONObject.put("STATUS", 0);
                    }
                    if (com.tencent.smtt.utils.s.b(c)) {
                        g2 = TbsShareManager.getTbsStableCoreVersion(c, i5);
                        if (z3 && g2 > 0 && jSONObject.getInt("FUNCTION") == 0) {
                            jSONObject.put("FUNCTION", 1);
                        }
                    } else {
                        g2 = o.a().g(c);
                    }
                    String str6 = str;
                    jSONObject.put(str6, h2 % VivoPushException.REASON_CODE_ACCESS);
                    jSONObject.put("TBSBACKUPV", g2);
                    if (z4) {
                        jSONObject.put(str6, 0);
                        jSONObject.put("TBSBACKUPV", 0);
                    }
                }
                boolean z6 = TbsDownloadConfig.getInstance(c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
                if ((QbSdk.isEnableSensitiveApi() || (a2 = QbSdk.a(c, "can_unlzma", (Bundle) null)) == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                    i3 = 1;
                    z5 = false;
                } else {
                    i3 = 1;
                    z5 = !z6;
                }
                if (z5) {
                    jSONObject.put("REQUEST_LZMA", i3);
                }
                if (getOverSea(c)) {
                    i4 = 1;
                } else {
                    i4 = 1;
                    jSONObject.put("OVERSEA", 1);
                }
                if (z2) {
                    jSONObject.put("DOWNLOAD_FOREGROUND", i4);
                }
                TbsLog.i(str3, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
                return jSONObject;
            }
        }
        str = "TBSDV";
        jSONObject.put("REQUEST_TPATCH", m.a(c).c("tpatch_num") < 5 ? TbsShareManager.isThirdPartyApp(c) ? 2 : 1 : 0);
        z4 = false;
        jSONObject.put("TIMEZONEID", str5);
        jSONObject.put("COUNTRYISO", id);
        if (com.tencent.smtt.utils.b.c()) {
        }
        jSONObject.put("PROTOCOLVERSION", i2);
        if (TbsShareManager.isThirdPartyApp(c)) {
        }
        if (z) {
        }
        com.tencent.smtt.utils.s.a(ISMsgConstant.CHAT_TYPE_CHARGE_NO + str4);
        if (TbsShareManager.isThirdPartyApp(c)) {
        }
        jSONObject.put("APPN", c.getPackageName());
        SharedPreferences sharedPreferences2 = tbsDownloadConfig.mPreferences;
        str3 = LOGTAG;
        jSONObject.put("APPVN", a(sharedPreferences2.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
        jSONObject.put("APPVC", tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
        jSONObject.put("APPMETA", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
        jSONObject.put("TBSSDKV", 44226);
        jSONObject.put("TBSV", h2);
        if (h2 == 0) {
        }
        l = "" + h2;
        com.tencent.smtt.utils.s.a("4is" + h2);
        jSONObject.put("DOWNLOADDECOUPLECORE", !z3 ? 1 : 0);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(!z3 ? 1 : 0));
        tbsDownloadConfig.commit();
        if (h2 != 0) {
        }
        jSONObject.put("CPU", e);
        jSONObject.put("UA", b2);
        jSONObject.put("IMSI", a(i6));
        jSONObject.put("IMEI", a(h3));
        jSONObject.put("ANDROID_ID", a(k2));
        jSONObject.put("GUID", com.tencent.smtt.utils.b.f(c));
        if (!TbsShareManager.isThirdPartyApp(c)) {
        }
        boolean z62 = TbsDownloadConfig.getInstance(c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        if ((QbSdk.isEnableSensitiveApi() || (a2 = QbSdk.a(c, "can_unlzma", (Bundle) null)) == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
        }
        if (z5) {
        }
        if (getOverSea(c)) {
        }
        if (z2) {
        }
        TbsLog.i(str3, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    private static void a(int i2) {
        String str;
        int i3;
        try {
            TbsLog.i(LOGTAG, "sendRequestForOtherStableCore cpuType is " + i2 + " mJsonDataQuery is " + o + " mJsonDataDownloadUpdate is " + p);
            if (!com.tencent.smtt.utils.s.b(c)) {
                TbsLog.i(LOGTAG, "sendRequestForOtherStableCore isStableCoreForHostEnable is false and return ");
            } else if (i2 < 32) {
            } else {
                if (o == null) {
                    o = p;
                }
                if (o == null) {
                    return;
                }
                long j2 = TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, 0L);
                if (System.currentTimeMillis() - j2 < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
                    TbsLog.i(LOGTAG, "sendRequestForOtherStableCore less than and return ");
                    return;
                }
                if (i2 == 64) {
                    o.put("REQUEST_64", 1);
                } else if (i2 == 32) {
                    o.remove("REQUEST_64");
                }
                o.put("DOWNLOADDECOUPLECORE", 1);
                if (i2 == 64) {
                    if (m.a(c).c("stable_64_tpatch_fail") == 1) {
                        str = "sendRequestForOtherStableCore stable_64_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                        TbsLog.i(LOGTAG, str);
                        i3 = 0;
                    }
                    i3 = 1;
                } else {
                    if (m.a(c).c("stable_32_tpatch_fail") == 1) {
                        str = "sendRequestForOtherStableCore stable_32_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                        TbsLog.i(LOGTAG, str);
                        i3 = 0;
                    }
                    i3 = 1;
                }
                o.put("REQUEST_TPATCH", i3);
                int tbsStableCoreVersion = TbsShareManager.getTbsStableCoreVersion(c, i2);
                o.put("TBSDV", o.a().h(c) % VivoPushException.REASON_CODE_ACCESS);
                o.put("TBSBACKUPV", tbsStableCoreVersion);
                if (i3 == 0) {
                    o.put("TBSDV", 0);
                    o.put("TBSBACKUPV", 0);
                }
                if (tbsStableCoreVersion > 0) {
                    o.put("FUNCTION", 1);
                } else {
                    o.put("FUNCTION", 0);
                }
                o.put("TBSV", 0);
                String g2 = com.tencent.smtt.utils.o.a(c).g();
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] postUrl=" + g2);
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] mJsonDataQuery=" + o.toString());
                JSONObject jSONObject = o;
                t = jSONObject;
                String a2 = com.tencent.smtt.utils.g.a(g2, jSONObject.toString().getBytes("utf-8"), new g.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.4
                    @Override // com.tencent.smtt.utils.g.a
                    public void a(int i4) {
                    }
                }, false);
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] response=" + a2);
                JSONObject jSONObject2 = new JSONObject(a2);
                TbsDownloadConfig.getInstance(c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, Long.valueOf(System.currentTimeMillis()));
                TbsDownloadConfig.getInstance(c).commit();
                String string = jSONObject2.getString("DOWNLOADURL");
                long j3 = jSONObject2.getLong("TBSAPKFILESIZE");
                String string2 = jSONObject2.getString("PKGMD5");
                int i4 = jSONObject2.getInt("TBSAPKSERVERVERSION");
                int i5 = jSONObject2.getInt("RESPONSECODE");
                q = false;
                if (com.tencent.smtt.utils.s.b(c)) {
                    int tbsStableCoreVersion2 = TbsShareManager.getTbsStableCoreVersion(c, i2);
                    if (tbsStableCoreVersion2 < i4) {
                        if (a(i4, tbsStableCoreVersion2, i2)) {
                            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i2));
                            tbsDownloadConfig.commit();
                            TbsLog.i(LOGTAG, "sendRequestForOtherStableCore stable core " + i4 + " copy from old backup and return ");
                            return;
                        }
                        TbsDownloadConfig tbsDownloadConfig2 = TbsDownloadConfig.getInstance(c);
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j3));
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i2));
                        Map<String, Object> map = tbsDownloadConfig2.mSyncMap;
                        if (string2 == null) {
                            string2 = "";
                        }
                        map.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, string2);
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 1);
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i4));
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i5));
                        tbsDownloadConfig2.commit();
                        TbsLog.i(LOGTAG, "sendRequestForOtherStableCore downloadUrl is " + string, true);
                        if (!TextUtils.isEmpty(string)) {
                            g.a(false, true);
                        }
                    } else if (TextUtils.isEmpty(string) && i4 == 0 && j3 > 0) {
                        q = true;
                    }
                }
                b(i2);
                if (q) {
                    int tbsStableCoreVersion3 = TbsShareManager.getTbsStableCoreVersion(c, i2);
                    s = 0;
                    boolean a3 = a(r, tbsStableCoreVersion3, i2);
                    TbsLog.i(LOGTAG, "other cpu stable core is flowed and copyFromOldBackupDone is " + a3 + " tbsDownloadVersion is " + i4 + " oldBackupCoreVersion is " + s + " localStableCore is " + tbsStableCoreVersion3 + " cpuType is " + i2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message obtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    private static boolean a(int i2, int i3, int i4) {
        try {
            TbsLog.i(LOGTAG, "copyFromOldBackupDone newCoreVersion is " + i2 + " localStableCoreVersion is " + i3 + " cpuType is " + i4);
            if (i2 > 0 && i2 != i3) {
                File file = new File(FileUtil.a(c, 3), getBackupFileName(false, i4));
                int i5 = -1;
                if (file.exists() && file.canRead() && (i5 = com.tencent.smtt.utils.a.b(file)) <= 0) {
                    i5 = com.tencent.smtt.utils.a.a(c, file);
                }
                s = i5;
                TbsLog.i(LOGTAG, "copyFromOldBackupDone oldBackupCoreVersion is " + i5);
                if (i2 == i5) {
                    File file2 = new File(FileUtil.a(c, "com.tencent.mm", 4, true));
                    boolean b2 = FileUtil.b(file, new File(file2, getBackupFileName(false, i4)));
                    TbsLog.i(LOGTAG, "copyFromOldBackupDone #01 result is " + b2);
                    if (b2) {
                        File[] listFiles = file2.listFiles();
                        Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i4));
                        for (File file3 : listFiles) {
                            if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                file3.delete();
                            }
                        }
                        File file4 = new File(file2, com.tencent.smtt.utils.a.a(false, i4) + "." + i2);
                        if (!file4.exists()) {
                            file4.createNewFile();
                        }
                    }
                    return b2;
                }
            }
        } catch (Throwable th) {
            TbsLog.i(LOGTAG, "stack is " + Log.getStackTraceString(th));
        }
        TbsLog.i(LOGTAG, "copyFromOldBackupDone result is false  #10");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, int i2) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i2 > 0 && i2 < 45114;
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i2 = -102;
        } else {
            if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !"com.tencent.mm".equals(context.getApplicationInfo().packageName)) {
                    TbsLog.i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                tbsDownloadConfig.commit();
                m = z;
                TbsLog.i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || Build.VERSION.SDK_INT == 16 || Build.VERSION.SDK_INT == 17 || Build.VERSION.SDK_INT == 18) {
                String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                e = string;
                if (TextUtils.isEmpty(string) || com.tencent.smtt.utils.b.a(e)) {
                    return true;
                }
                TbsLog.e(LOGTAG, "can not support x86 devices!!");
                i2 = -104;
            } else {
                TbsLog.i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i2 = -103;
            }
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(Context context, boolean z, boolean z2) {
        String str;
        boolean z3;
        String str2;
        final TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        c.a().a(context, (Integer) 1000, new c.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.1
            @Override // com.tencent.smtt.sdk.c.a
            public void a(String str3) {
                TbsLog.i(TbsDownloader.LOGTAG, "Execute command [1000](" + str3 + "), force tbs downloader request");
                SharedPreferences.Editor edit = TbsDownloadConfig.this.mPreferences.edit();
                edit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
                edit.apply();
            }
        });
        if (z) {
            str = "needSendRequest true download foreground, stack: " + Log.getStackTraceString(new Throwable());
        } else {
            String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i2 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null);
            String d2 = com.tencent.smtt.utils.b.d(c);
            int e2 = com.tencent.smtt.utils.b.e(c);
            String a2 = com.tencent.smtt.utils.b.a(c, TBS_METADATA);
            TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] appVersionName=" + d2 + " oldAppVersionName=" + string + " appVersionCode=" + e2 + " oldAppVersionCode=" + i2 + " appMetadata=" + a2 + " oldAppVersionMetadata=" + string2);
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            sb.append(j2);
            sb.append(" timeNow=");
            sb.append(currentTimeMillis);
            TbsLog.i(LOGTAG, sb.toString());
            if (z2) {
                boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK);
                TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=" + contains);
                if (contains && j2 == 0) {
                    j2 = currentTimeMillis;
                }
            }
            long j3 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, 0L);
            long j4 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
            long retryInterval = tbsDownloadConfig.getRetryInterval();
            TbsLog.i(LOGTAG, "retryInterval = " + retryInterval + " s");
            TbsPVConfig.releaseInstance();
            int emergentCoreVersion = TbsPVConfig.getInstance(c).getEmergentCoreVersion();
            int i3 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            long j5 = currentTimeMillis - j2;
            long j6 = retryInterval * 1000;
            if (j5 > j6) {
                str = "needSendRequest  true  #1";
            } else if (emergentCoreVersion > o.a().h(c) && emergentCoreVersion > i3) {
                str = "emergentCoreVersion is " + emergentCoreVersion + " getTbsCoreInstalledVerInNolock is " + o.a().h(c) + " responseCoreVersion is " + i3;
            } else if (!TbsShareManager.isThirdPartyApp(c) || j3 <= 0 || currentTimeMillis - j3 <= j6 || j4 >= 11) {
                if (TbsShareManager.isThirdPartyApp(c) && QbSdk.getTbsVersion(c) == 0 && !e()) {
                    TbsLog.i(LOGTAG, "needSendRequest  true  #4");
                    o.a().e(c);
                    str2 = null;
                    z3 = true;
                    if (!z3) {
                    }
                    return z3;
                }
                if (d2 == null || e2 == 0 || a2 == null) {
                    if (TbsShareManager.isThirdPartyApp(c)) {
                        str2 = "timeNow - timeLastCheck is " + j5 + " sendRequestWithSameHostCoreVersion() is " + e() + " appVersionName is " + d2 + " appVersionCode is " + e2 + " appMetadata is " + a2 + " oldAppVersionName is " + string + " oldAppVersionCode is " + i2 + " oldAppVersionMetadata is " + string2;
                        z3 = false;
                        if (!z3 && TbsShareManager.isThirdPartyApp(c)) {
                            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                            tbsLogInfo.setErrorCode(-119);
                            tbsLogInfo.setFailDetail(str2);
                            TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                        }
                        return z3;
                    }
                } else if (!d2.equals(string) || e2 != i2 || !a2.equals(string2)) {
                    str = "needSendRequest  true  #5";
                }
                str2 = null;
                z3 = false;
                if (!z3) {
                    TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(c).tbsLogInfo();
                    tbsLogInfo2.setErrorCode(-119);
                    tbsLogInfo2.setFailDetail(str2);
                    TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                }
                return z3;
            } else {
                str = "needSendRequest  true  #3";
            }
        }
        TbsLog.i(LOGTAG, str);
        str2 = null;
        z3 = true;
        if (!z3) {
        }
        return z3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:14|(1:18)|19|20|21|(1:23)(2:139|(1:141)(15:142|25|26|27|28|29|(1:31)(1:136)|32|(1:34)(1:135)|35|1ad|45|(3:47|(1:49)(1:53)|50)(9:(1:55)|56|(1:58)|59|(6:61|(1:63)|64|(1:66)|67|(2:69|70))|71|(1:73)|74|(2:79|(2:81|82)(5:83|(1:85)|86|(3:88|(1:90)(1:127)|91)(1:128)|(4:118|(1:(1:121)(1:(1:123)(1:124)))|125|126)(7:96|(1:98)(1:117)|99|(1:101)|102|(1:104)|(5:(1:111)|112|(1:114)|115|116)(1:109))))(1:78))|51|52))|24|25|26|27|28|29|(0)(0)|32|(0)(0)|35|1ad) */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(String str, int i2, boolean z, boolean z2, boolean z3) throws Exception {
        int i3;
        JSONObject jSONObject;
        int i4;
        boolean z4;
        Integer num;
        String str2;
        String str3;
        String str4;
        int tbsVersion;
        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + ";isNeedInstall=" + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (TextUtils.isEmpty(str)) {
            tbsDownloadConfig.setDownloadInterruptCode(-108);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject2 = new JSONObject(str);
        int i5 = jSONObject2.getInt("RET");
        if (i5 != 0) {
            tbsDownloadConfig.setDownloadInterruptCode(-109);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i5);
            return false;
        }
        int i6 = jSONObject2.getInt("RESPONSECODE");
        String string = jSONObject2.getString("DOWNLOADURL");
        String optString = jSONObject2.optString("URLLIST", "");
        int i7 = jSONObject2.getInt("TBSAPKSERVERVERSION");
        if (!QbSdk.isCoreVerEnabled(c, i7)) {
            tbsDownloadConfig.setDownloadInterruptCode(-126);
            return false;
        }
        int i8 = jSONObject2.getInt("DOWNLOADMAXFLOW") * 2;
        int i9 = jSONObject2.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i10 = jSONObject2.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i11 = jSONObject2.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j2 = jSONObject2.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j3 = jSONObject2.getLong("TBSAPKFILESIZE");
        long optLong = jSONObject2.optLong("RETRY_INTERVAL", 0L);
        int optInt = jSONObject2.optInt("FLOWCTR", -1);
        int optInt2 = jSONObject2.optInt("USEX5", 1);
        i();
        h();
        if (optInt2 == 0 && (tbsVersion = QbSdk.getTbsVersion(c)) != 0) {
            c(tbsVersion);
        }
        String str5 = "";
        try {
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            i3 = i10;
            sb.append("throwable is ");
            sb.append(Log.getStackTraceString(th));
            TbsLog.i(LOGTAG, sb.toString());
        }
        if (TextUtils.isEmpty(string)) {
            str4 = "A";
        } else {
            if (!string.contains("" + i7)) {
                str5 = string;
                i3 = i10;
                com.tencent.smtt.utils.s.a("6is" + str5);
                int optInt3 = jSONObject2.optInt("USEBBACKUPVER", 0);
                optInt3 = jSONObject2.getInt("USEBBACKUPVER");
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(optInt3));
                String optString2 = jSONObject2.optString("PKGMD5", null);
                int optInt4 = jSONObject2.optInt("RESETX5", 0);
                int optInt5 = jSONObject2.optInt("UPLOADLOG", 0);
                jSONObject2.optInt("RESETDECOUPLECORE", 0);
                String optString3 = jSONObject2.optString("SETTOKEN", "");
                boolean z5 = jSONObject2.optInt("RESETTOKEN", 0) == 0;
                boolean z6 = jSONObject2.optInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT", 1) == 0;
                int optInt6 = jSONObject2.optInt("RESETTODECOUPLECORE", 0);
                synchronized (f) {
                    if (z5) {
                        jSONObject = jSONObject2;
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                    } else {
                        jSONObject = jSONObject2;
                    }
                    if (!TextUtils.isEmpty(optString3) && optString3.length() == 96) {
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, optString3 + "&" + com.tencent.smtt.utils.h.c());
                    }
                }
                if (optInt4 == 1) {
                    tbsDownloadConfig.setDownloadInterruptCode(-110);
                    QbSdk.reset(c, optInt6 == 1);
                    str2 = LOGTAG;
                    str3 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
                } else {
                    if (!z6) {
                        tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z6);
                    }
                    if (optInt5 == 1) {
                        d.removeMessages(104);
                        Message.obtain(d, 104).sendToTarget();
                    }
                    if (optInt == 1) {
                        if (optLong > 604800) {
                            optLong = 604800;
                        }
                        r13 = optLong > 0 ? optLong : 86400L;
                        TbsLog.w(LOGTAG, "Download is Flowed, next download request is " + r13 + "s later");
                        if (TbsShareManager.isThirdPartyApp(c)) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            tbsDownloadConfig.commit();
                            tbsDownloadConfig.setDownloadInterruptCode(TbsCommonCode.DOWNLOAD_FLOW_CANCEL);
                            return false;
                        }
                    }
                    if (getRetryIntervalInSeconds() >= 0) {
                        r13 = getRetryIntervalInSeconds();
                    }
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(r13));
                    if (TextUtils.isEmpty(string) && TbsShareManager.isThirdPartyApp(c)) {
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        tbsDownloadConfig.commit();
                        tbsDownloadConfig.setDownloadInterruptCode(-124);
                        str2 = LOGTAG;
                        str3 = "[TbsDownloader.readResponse] blank url,current app is third app...";
                    } else {
                        TbsLog.i(LOGTAG, "in response responseCode is " + i6);
                        if (i6 == 0) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i6));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            tbsDownloadConfig.setDownloadInterruptCode(-111);
                            tbsDownloadConfig.commit();
                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #5,responseCode=0");
                            return false;
                        }
                        int i12 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                        if (i12 > i7) {
                            g.b();
                            o.a().n(c);
                        }
                        if (TbsShareManager.isThirdPartyApp(c)) {
                            i4 = i2;
                            z4 = false;
                        } else {
                            int d2 = o.a().d(c, 0);
                            z4 = d2 >= i7;
                            TbsLog.i(LOGTAG, "tmpCoreVersion is " + d2 + " tbsDownloadVersion is" + i7);
                            i4 = i2;
                        }
                        if (i4 >= i7 || TextUtils.isEmpty(string) || z4) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            tbsDownloadConfig.commit();
                            tbsDownloadConfig.setDownloadInterruptCode(TextUtils.isEmpty(string) ? -124 : i7 <= 0 ? -125 : i4 >= i7 ? -127 : -112);
                            TbsLog.i(LOGTAG, "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i4 + " tbsDownloadVersion=" + i7 + " tbsLastDownloadVersion=" + i12 + " downloadUrl=" + string);
                            return false;
                        }
                        if (string.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                            num = 0;
                        } else {
                            g.b();
                            num = 0;
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, null);
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, null);
                        }
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i7));
                        TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i7);
                        if (i7 > 0) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, num);
                        }
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, optString);
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i6));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i8));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i9));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i3));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i11));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j2));
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j3));
                        tbsDownloadConfig.commit();
                        if (optString2 != null) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, optString2);
                        }
                        if (z2 || !z3 || !o.a().b(c, i7)) {
                            if (!z) {
                                tbsDownloadConfig.setDownloadInterruptCode(-216);
                            }
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            if (jSONObject.optInt("stop_pre_oat", 0) == 1) {
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, true);
                            }
                            tbsDownloadConfig.commit();
                            return true;
                        }
                        tbsDownloadConfig.setDownloadInterruptCode(-213);
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        str2 = LOGTAG;
                        str3 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
                    }
                }
                TbsLog.i(str2, str3);
                return false;
            }
            str4 = "B";
        }
        str5 = str4;
        i3 = i10;
        com.tencent.smtt.utils.s.a("6is" + str5);
        int optInt32 = jSONObject2.optInt("USEBBACKUPVER", 0);
        optInt32 = jSONObject2.getInt("USEBBACKUPVER");
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(optInt32));
        String optString22 = jSONObject2.optString("PKGMD5", null);
        int optInt42 = jSONObject2.optInt("RESETX5", 0);
        int optInt52 = jSONObject2.optInt("UPLOADLOG", 0);
        jSONObject2.optInt("RESETDECOUPLECORE", 0);
        String optString32 = jSONObject2.optString("SETTOKEN", "");
        if (jSONObject2.optInt("RESETTOKEN", 0) == 0) {
        }
        if (jSONObject2.optInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT", 1) == 0) {
        }
        int optInt62 = jSONObject2.optInt("RESETTODECOUPLECORE", 0);
        synchronized (f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(Context context) {
        String str;
        String replaceAll;
        if (TextUtils.isEmpty(b)) {
            Locale locale = Locale.getDefault();
            StringBuffer stringBuffer = new StringBuffer();
            String str2 = Build.VERSION.RELEASE;
            try {
                str2 = new String(str2.getBytes("UTF-8"), "ISO8859-1");
            } catch (Exception unused) {
            }
            if (str2 != null && str2.length() > 0) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append("1.0");
            }
            stringBuffer.append("; ");
            String language = locale.getLanguage();
            if (language != null) {
                stringBuffer.append(language.toLowerCase());
                String country = locale.getCountry();
                if (country != null) {
                    stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    str = country.toLowerCase();
                }
                if ("REL".equals(Build.VERSION.CODENAME)) {
                    String c2 = com.tencent.smtt.utils.s.c(context);
                    try {
                        c2 = new String(c2.getBytes("UTF-8"), "ISO8859-1");
                    } catch (Exception unused2) {
                    }
                    if (c2 == null) {
                        stringBuffer.append("; ");
                    } else if (c2.length() > 0) {
                        stringBuffer.append("; ");
                        stringBuffer.append(c2);
                    }
                }
                replaceAll = (Build.ID != null ? "" : Build.ID).replaceAll("[一-龥]", "");
                if (replaceAll == null) {
                    if (replaceAll.length() > 0) {
                        stringBuffer.append(" Build/");
                    }
                    String format = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
                    b = format;
                    return format;
                }
                stringBuffer.append(" Build/");
                replaceAll = "00";
                stringBuffer.append(replaceAll);
                String format2 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
                b = format2;
                return format2;
            }
            str = ISConstant.LANGUAGE_STATE_ENGLISH;
            stringBuffer.append(str);
            if ("REL".equals(Build.VERSION.CODENAME)) {
            }
            replaceAll = (Build.ID != null ? "" : Build.ID).replaceAll("[一-龥]", "");
            if (replaceAll == null) {
            }
            stringBuffer.append(replaceAll);
            String format22 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            b = format22;
            return format22;
        }
        return b;
    }

    private static void b(int i2) {
        JSONObject jSONObject = t;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("FUNCTION", 2);
            String g2 = com.tencent.smtt.utils.o.a(c).g();
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] postUrl=" + g2);
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] mJsonDataQueryReset=" + t.toString());
            String a2 = com.tencent.smtt.utils.g.a(g2, t.toString().getBytes("utf-8"), new g.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.5
                @Override // com.tencent.smtt.utils.g.a
                public void a(int i3) {
                }
            }, false);
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] response=" + a2);
            r = 0;
            JSONObject jSONObject2 = new JSONObject(a2);
            if (jSONObject2.getInt("RESETDECOUPLECORE") != 1) {
                r = jSONObject2.getInt("DECOUPLECOREVERSION");
                return;
            }
            Context packageContext = TbsShareManager.getPackageContext(c, "com.tencent.mm", false);
            File file = packageContext == null ? new File(FileUtil.a(c, "com.tencent.mm", 4, true)) : new File(FileUtil.a(packageContext, 4));
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] resetDecoupleCore mFilePathStable is " + file.getAbsolutePath(), true);
            File[] listFiles = file.listFiles();
            Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i2));
            for (File file2 : listFiles) {
                if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                    TbsLog.i(LOGTAG, "resetOtherCpuStableCore file is " + file2.getAbsolutePath(), true);
                    file2.delete();
                }
            }
            File file3 = new File(file, getBackupFileName(false, i2));
            TbsLog.i(LOGTAG, "resetOtherCpuStableCore file is " + file3.getAbsolutePath(), true);
            file3.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(final boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        final TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        l.b(c);
        if (QbSdk.o != null && QbSdk.o.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.o.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
            tbsDownloadConfig.setDownloadInterruptCode(-131);
            return false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (o.a().d(c)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
            tbsDownloadConfig.setDownloadInterruptCode(-132);
            return false;
        }
        if (e == null) {
            e = com.tencent.smtt.utils.b.a();
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, e);
            tbsDownloadConfig.commit();
        }
        if (!TextUtils.isEmpty(e) && !com.tencent.smtt.utils.b.a(e)) {
            tbsDownloadConfig.setDownloadInterruptCode(-104);
            TbsLog.i(LOGTAG, "TbsDownloader sendRequest cpu is invalid:" + e);
            return false;
        }
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.d(c));
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.e(c)));
        tbsDownloadConfig.commit();
        JSONObject a2 = a(z, z2, z3);
        int optInt = a2.optInt("TBSV", -1);
        if (optInt != -1) {
            long currentTimeMillis = System.currentTimeMillis();
            if (TbsShareManager.isThirdPartyApp(c)) {
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(currentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
            }
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.d(c));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.e(c)));
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, com.tencent.smtt.utils.b.a(c, TBS_METADATA));
            tbsDownloadConfig.commit();
        }
        if (optInt == -1 && !z3) {
            tbsDownloadConfig.setDownloadInterruptCode(-113);
            return false;
        }
        try {
            String g2 = com.tencent.smtt.utils.o.a(c).g();
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + g2);
            if (z) {
                try {
                    o = a2;
                } catch (Throwable th) {
                    th = th;
                    z5 = false;
                    TbsLog.i(LOGTAG, "sendrequest return false " + Log.getStackTraceString(th));
                    th.printStackTrace();
                    tbsDownloadConfig.setDownloadInterruptCode(-106);
                    return z5;
                }
            } else {
                p = a2;
            }
            String str = null;
            if (com.tencent.smtt.utils.s.d(c)) {
                try {
                    int i2 = a2.getInt("FUNCTION");
                    if (i2 == 0 && !TextUtils.isEmpty(com.tencent.smtt.utils.o.a(c).f())) {
                        str = com.tencent.smtt.utils.o.a(c).f();
                    } else if (i2 == 1 && !TextUtils.isEmpty(com.tencent.smtt.utils.o.a(c).e())) {
                        str = com.tencent.smtt.utils.o.a(c).e();
                    } else if (i2 == 2 && !TextUtils.isEmpty(com.tencent.smtt.utils.o.a(c).d())) {
                        str = com.tencent.smtt.utils.o.a(c).d();
                    }
                } catch (Throwable unused) {
                }
            }
            if (str == null) {
                if (z) {
                    return true;
                }
                str = com.tencent.smtt.utils.g.a(g2, a2.toString().getBytes("utf-8"), new g.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.3
                    @Override // com.tencent.smtt.utils.g.a
                    public void a(int i3) {
                        TbsDownloadConfig tbsDownloadConfig2;
                        int i4;
                        TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                        TbsDownloadConfig.this.commit();
                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i3);
                        if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i3 == 200) {
                            TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                            TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                            TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                            TbsDownloadConfig.this.commit();
                        }
                        if (i3 >= 300) {
                            if (z) {
                                tbsDownloadConfig2 = TbsDownloadConfig.this;
                                i4 = -107;
                            } else {
                                tbsDownloadConfig2 = TbsDownloadConfig.this;
                                i4 = -207;
                            }
                            tbsDownloadConfig2.setDownloadInterruptCode(i4);
                        }
                    }
                }, false);
                if (str != null && str.contains("HttpError")) {
                    TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                    tbsLogInfo.setErrorCode(-129);
                    tbsLogInfo.setFailDetail(str);
                    TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                }
            }
            z5 = a(str, optInt, z, z2, z4);
            try {
                TbsLog.i(LOGTAG, "sendrequest return false #2");
                return z5;
            } catch (Throwable th2) {
                th = th2;
                TbsLog.i(LOGTAG, "sendrequest return false " + Log.getStackTraceString(th));
                th.printStackTrace();
                tbsDownloadConfig.setDownloadInterruptCode(-106);
                return z5;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static void c(int i2) {
        File r2 = o.r(c);
        File file = new File(r2, "tbs_switch_disable_" + i2);
        if (file.exists()) {
            return;
        }
        try {
            boolean createNewFile = file.createNewFile();
            TbsLog.i(LOGTAG, "setTbsCoreDisabledBySwitch status: " + createNewFile);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        l.e(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    private static boolean c() {
        String str;
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(c)) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        l.a(c);
        l.b(c);
        if (a(c) || d == null) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        int tbsStableCoreVersion = com.tencent.smtt.utils.s.b(c) ? TbsShareManager.getTbsStableCoreVersion(c, 0) : o.a().g(c);
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded coreVersionForThirdApp is " + tbsStableCoreVersion + " deCoupleCoreVersion is " + i2);
        if (i2 <= 0 || i2 <= tbsStableCoreVersion) {
            str = "startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is " + i2 + " localStableCoreVersion is " + tbsStableCoreVersion;
        } else if (a(i2, tbsStableCoreVersion, 0)) {
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
            tbsDownloadConfig.commit();
            TbsLog.i(LOGTAG, "startDecoupleCoreIfNeededImpl stable core " + i2 + " copy from old backup and return ");
            return false;
        } else if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            a = true;
            d.removeMessages(108);
            Message obtain = Message.obtain(d, 108, QbSdk.n);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            str = "startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is " + TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + " deCoupleCoreVersion is " + i2 + " KEY_TBS_DOWNLOAD_V_TYPE is " + TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        TbsLog.i(LOGTAG, str);
        return false;
    }

    private static synchronized void d() {
        synchronized (TbsDownloader.class) {
            if (h == null) {
                h = n.a();
                try {
                    g = new l(c);
                    d = new Handler(h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i2 = message.what;
                            if (i2 == 109) {
                                if (TbsDownloader.g != null) {
                                    TbsDownloader.g.e();
                                    return;
                                }
                                return;
                            }
                            switch (i2) {
                                case 100:
                                    boolean z = message.arg1 == 1;
                                    boolean b2 = TbsDownloader.b(true, false, false, message.arg2 == 1);
                                    if (message.obj != null && (message.obj instanceof TbsDownloaderCallback)) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b2);
                                        String str = (TbsDownloader.c == null || TbsDownloader.c.getApplicationContext() == null || TbsDownloader.c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                                        if (b2 && !z) {
                                            if ("com.tencent.mm".equals(str) || TbsConfig.APP_QQ.equals(str)) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b2);
                                            }
                                        }
                                        ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b2, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    }
                                    if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && b2) {
                                        TbsDownloader.startDownload(TbsDownloader.c);
                                        return;
                                    }
                                    return;
                                case 101:
                                    TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.c);
                                    if (Apn.getApnType(TbsDownloader.c) != 3 && !QbSdk.canDownloadWithoutWifi()) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "not wifi,no need send request");
                                        tbsDownloadConfig.setDownloadInterruptCode(-220);
                                        QbSdk.n.onDownloadFinish(111);
                                        QbSdk.n.onInstallFinish(243);
                                        return;
                                    }
                                    TbsLog.i(TbsDownloader.LOGTAG, "---getting download file lock...");
                                    FileOutputStream b3 = FileUtil.b(TbsDownloader.c, true, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (b3 == null) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-204);
                                        QbSdk.n.onDownloadFinish(153);
                                        QbSdk.n.onInstallFinish(243);
                                        TbsLog.w(TbsDownloader.LOGTAG, "download file-lock file io exception");
                                        return;
                                    }
                                    FileLock a2 = FileUtil.a(TbsDownloader.c, b3);
                                    if (a2 == null) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-203);
                                        QbSdk.n.onDownloadFinish(177);
                                        QbSdk.n.onInstallFinish(243);
                                        TbsLog.i(TbsDownloader.LOGTAG, "download file-lock locked, core is downloading");
                                        return;
                                    }
                                    boolean z2 = message.arg1 == 1;
                                    if (TbsDownloader.b(false, z2, false, true)) {
                                        if (z2 && o.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                            TbsLog.i(TbsDownloader.LOGTAG, "needStartDownload, but try local install core firstly");
                                            QbSdk.n.onDownloadFinish(122);
                                            QbSdk.n.onInstallFinish(243);
                                            tbsDownloadConfig.setDownloadInterruptCode(-213);
                                        } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                            TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-215);
                                            TbsLog.i(TbsDownloader.LOGTAG, "start download in apk downloader...");
                                            TbsDownloader.g.a(z2, false);
                                        } else {
                                            tbsDownloadConfig.setDownloadInterruptCode(-133);
                                            QbSdk.n.onDownloadFinish(154);
                                        }
                                        TbsLog.i(TbsDownloader.LOGTAG, "------freeDownloadFileLock...");
                                        FileUtil.a(a2, b3);
                                        return;
                                    }
                                    int currentDownloadInterruptCode = TbsDownloadConfig.getInstance(TbsDownloader.c).getCurrentDownloadInterruptCode();
                                    TbsLog.i(TbsDownloader.LOGTAG, "No need to download, code is " + currentDownloadInterruptCode);
                                    QbSdk.n.onDownloadFinish(currentDownloadInterruptCode);
                                    QbSdk.n.onInstallFinish(243);
                                    TbsLog.i(TbsDownloader.LOGTAG, "------freeDownloadFileLock...");
                                    FileUtil.a(a2, b3);
                                    return;
                                case 102:
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                    int l2 = o.a().l(TbsDownloader.c);
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + l2);
                                    TbsDownloader.g.a(l2);
                                    TbsLogReport.getInstance(TbsDownloader.c).dailyReport();
                                    return;
                                case 103:
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                    if (message.arg1 == 0) {
                                        o.a().a((Context) message.obj, true);
                                        return;
                                    }
                                    return;
                                case 104:
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                    TbsLogReport.getInstance(TbsDownloader.c).reportTbsLog();
                                    return;
                                default:
                                    return;
                            }
                        }
                    };
                } catch (Exception unused) {
                    j = true;
                    TbsLog.e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    private static boolean e() {
        try {
            return TbsDownloadConfig.getInstance(c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(f().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    private static JSONArray f() {
        if (TbsShareManager.isThirdPartyApp(c)) {
            JSONArray jSONArray = new JSONArray();
            int tbsVersion = QbSdk.getTbsVersion(c);
            if (tbsVersion > 0) {
                jSONArray.put(tbsVersion);
            }
            return jSONArray;
        }
        return null;
    }

    private static boolean g() {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else if (FileUtil.b(c)) {
            if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                if (j2 >= tbsDownloadConfig.getDownloadMaxflow()) {
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i2 = -120;
                }
            }
            return true;
        } else {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    public static String getBackupFileName(boolean z) {
        return getBackupFileName(z, 0);
    }

    public static String getBackupFileName(boolean z, int i2) {
        boolean c2 = i2 == 64 ? true : i2 == 32 ? false : com.tencent.smtt.utils.b.c();
        return z ? c2 ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : c2 ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return o.a().g(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return o.a().g(context);
    }

    public static int getNextPostInterval(Context context) {
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
        return Math.max((int) (((tbsDownloadConfig.getRetryInterval() * 1000) - (System.currentTimeMillis() - j2)) / 1000), 0);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!n) {
                n = true;
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    m = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + m);
                }
                TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + m);
            }
            z = m;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return u;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static void h() {
        File r2 = o.r(c);
        if (r2 == null) {
            return;
        }
        File[] listFiles = r2.listFiles();
        Pattern compile = Pattern.compile("tbs_switch_disable_(.*)");
        for (File file : listFiles) {
            if (compile.matcher(file.getName()).find() && file.isFile() && file.exists() && file.canRead()) {
                TbsLog.i(LOGTAG, "clearTbsCoreDisableFlagFiles: " + file.getName() + "; res: " + file.delete());
            }
        }
    }

    private static void i() {
        File file = new File(o.r(c), "switch_disable_check");
        if (file.exists()) {
            return;
        }
        try {
            boolean createNewFile = file.createNewFile();
            TbsLog.i(LOGTAG, "addSwitchDisableCheckFlag status: " + createNewFile);
        } catch (IOException e2) {
            TbsLog.i(LOGTAG, "" + e2);
        }
    }

    public static boolean isDownloadForeground() {
        l lVar = g;
        return lVar != null && lVar.c();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + a);
            z = a;
        }
        return z;
    }

    public static boolean isTbsCoreDisabledBySwitch(Context context, int i2) {
        File r2 = o.r(context);
        return new File(r2, "tbs_switch_disable_" + i2).exists();
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        int i2;
        boolean z4 = true;
        TbsShareManager.mHasQueryed = true;
        Context applicationContext = context.getApplicationContext();
        c = applicationContext;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(applicationContext);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        com.tencent.smtt.utils.s.a(context, "need_download", "");
        com.tencent.smtt.utils.s.a("1");
        TbsLog.initIfNeed(context);
        TbsLog.i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        o.a().b(context, g.a == 0);
        int b2 = o.a().b(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b2);
        if (b2 != 0) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.a = 129;
            tbsLogInfo.setFailDetail("code=2" + b2);
        }
        if (b2 < 0) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b2);
            tbsDownloadConfig.setDownloadInterruptCode(-128);
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        if (o.a) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1 Static Installing, return false");
            tbsDownloadConfig.setDownloadInterruptCode(-130);
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2 Not shouldDoNeedDownload, return false");
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        d();
        if (j) {
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3 TbsApkDownloader init Exception, return false");
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a2 = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a2);
        if (a2) {
            a(z2, tbsDownloaderCallback, z3);
            i2 = -114;
        } else {
            i2 = TbsCommonCode.DOWNLOAD_NO_NEED_REQUEST;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + contains);
        if (contains || TbsShareManager.isThirdPartyApp(context)) {
            z4 = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z4 + ",hasNeedDownloadKey=" + contains);
        if (!z4) {
            int l2 = o.a().l(c);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + l2 + ",needSendRequest=" + a2);
            if (a2 || l2 <= 0) {
                d.removeMessages(103);
                if (l2 <= 0 && !a2) {
                    Message.obtain(d, 103, 0, 0, c).sendToTarget();
                }
            }
        } else if (g()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] NEEDDOWNLOAD_WILL_STARTDOWNLOAD");
        } else {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z4 = false;
        }
        if (!a2 && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(z4, 0);
        }
        return z4;
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != o.a().g(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
    }

    public static void pauseDownload() {
        TbsLog.i(LOGTAG, "called pauseDownload,downloader=" + g);
        l lVar = g;
        if (lVar != null) {
            lVar.d();
        }
    }

    public static void resumeDownload() {
        TbsLog.i(LOGTAG, "called resumeDownload,downloader=" + g);
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(109);
            d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        c = context.getApplicationContext();
    }

    public static void setRetryIntervalInSeconds(Context context, long j2) {
        if (context == null) {
            return;
        }
        if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
            u = j2;
        }
        TbsLog.i(LOGTAG, "mRetryIntervalInSeconds is " + u);
    }

    @Deprecated
    public static boolean startDecoupleCoreIfNeeded() {
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded closeStableCore ");
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            int i2 = 1;
            if (TbsShareManager.isThirdPartyApp(context)) {
                int i3 = i + 1;
                i = i3;
                if (i3 > 1) {
                    TbsLog.w(LOGTAG, "[Warning] for privacy security, TBS Only allow startDownload 1 times each process");
                    QbSdk.n.onDownloadFinish(127);
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            c = applicationContext;
            TbsLog.initIfNeed(applicationContext);
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
            tbsDownloadConfig.setDownloadInterruptCode(-200);
            TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
            if (o.a) {
                tbsDownloadConfig.setDownloadInterruptCode(-130);
                QbSdk.n.onDownloadFinish(151);
                return;
            }
            o.a().b(context, g.a == 0);
            int b2 = o.a().b(context);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b2);
            if (b2 < 0) {
                tbsDownloadConfig.setDownloadInterruptCode(-128);
                QbSdk.n.onDownloadFinish(152);
                TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b2);
                return;
            }
            a = true;
            if (Build.VERSION.SDK_INT < 8) {
                tbsDownloadConfig.setDownloadInterruptCode(-201);
                QbSdk.n.onDownloadFinish(150);
                return;
            }
            d();
            if (j) {
                tbsDownloadConfig.setDownloadInterruptCode(-202);
                QbSdk.n.onDownloadFinish(121);
                return;
            }
            if (z) {
                stopDownload();
            }
            d.removeMessages(101);
            d.removeMessages(100);
            Message obtain = Message.obtain(d, 101, QbSdk.n);
            if (!z) {
                i2 = 0;
            }
            obtain.arg1 = i2;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (j) {
            return;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
        l lVar = g;
        if (lVar != null) {
            lVar.a();
        }
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(100);
            d.removeMessages(101);
            d.removeMessages(108);
        }
    }
}