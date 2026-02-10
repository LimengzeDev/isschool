package com.mob.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class a {
    private boolean a = false;
    private final byte[] b = new byte[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String a() {
        C0001a j = ab.a().j();
        if (j == null || TextUtils.isEmpty(j.c())) {
            return null;
        }
        return j.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String b() {
        String str;
        Throwable th;
        try {
            str = a();
            try {
            } catch (Throwable th2) {
                th = th2;
                MobLog.getInstance().d(th);
                return str;
            }
        } catch (Throwable th3) {
            str = null;
            th = th3;
        }
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            C0001a a = new b().a();
            if (a != null) {
                str = a.c();
            }
            return str;
        }
        return str;
    }

    public void a(final MobProduct mobProduct, final com.mob.tools.utils.e<Void> eVar) {
        MobLog.getInstance().d("di init", new Object[0]);
        DH.RequestBuilder grammaticalGender = DH.requester(MobSDK.getContext()).getAdvertisingID().getCarrier().getMemoryInfo().getSizeInfo().cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersion().getInnerAppLanguage().getGrammaticalGender();
        if (((Integer) com.mob.commons.b.a("ndi", 0)).intValue() == 1) {
            grammaticalGender.getLATime(m.a("028j7ba-bgbj*dgcadg>gd=bd!jebKdgDgLfi6fdbCba6dKbhbj!g-cg(g")).getLATime(m.a("035j@baQbgbj_dgcadg,gdGbd'j^deKbgafeKbgdgAg7bfdg:dgg,bg<cOchdgbjcgbdYe")).getLATime(m.a("028jVba@bgbjOdgcadgNgd6bdYje8bi%a6cfdg0dgg.bg(cSchdgbjbadd")).getLATime(m.a("005j+baYbgb")).getLATime(m.a("012jZba,bgbjDdgcadg*gdKbd")).getLATime(m.a("018j,ba>bgbj[dgcadgIgdMbdMj9bedgCd0bhdg")).getLATime(m.a("045jMba;bgbj'dgcadg8gd:bdHjWbedgMd3bhdg?j*dfOj(dg6dggGbg:cAchdgbfcdbgWcEchOd bh.hQbhbg2cgUbjcgbdPe"));
        }
        grammaticalGender.request(new DH.DHResponder() { // from class: com.mob.commons.a.1
            /* JADX WARN: Removed duplicated region for block: B:13:0x008c A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00ac, blocks: (B:3:0x0001, B:4:0x0007, B:5:0x0008, B:11:0x002e, B:13:0x008c, B:15:0x0092, B:16:0x0094, B:20:0x00a2, B:19:0x009d), top: B:29:0x0001 }] */
            @Override // com.mob.tools.utils.DH.DHResponder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z;
                try {
                    synchronized (a.this.b) {
                        String a = a.this.a(e.a, dHResponse);
                        HashMap e = a.this.e();
                        boolean a2 = a.this.a(e, dHResponse);
                        boolean f = a.this.f();
                        a aVar = a.this;
                        if (!a2 && !f) {
                            z = false;
                            aVar.a = z;
                            boolean a3 = a.this.a(e, mobProduct, dHResponse);
                            MobLog.getInstance().d("map: " + e + "\nisCh: " + a2 + ", isG: " + f + ", isReg: " + a3, ", udif:" + a.this.a);
                            if (a.this.a) {
                                if (TextUtils.isEmpty(a)) {
                                    a = e.a;
                                }
                                a.this.a(e, a, dHResponse);
                            }
                            if (!a2 || a3) {
                                a.this.a(e);
                            }
                        }
                        z = true;
                        aVar.a = z;
                        boolean a32 = a.this.a(e, mobProduct, dHResponse);
                        MobLog.getInstance().d("map: " + e + "\nisCh: " + a2 + ", isG: " + f + ", isReg: " + a32, ", udif:" + a.this.a);
                        if (a.this.a) {
                        }
                        if (!a2) {
                        }
                        a.this.a(e);
                    }
                } finally {
                    eVar.a(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, DH.DHResponse dHResponse) {
        try {
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
        if (com.mob.commons.b.c()) {
            C0001a j = ab.a().j();
            if (j == null || j.a(ab.a().b("key_request_duid_time", 0L)) || y.a().d()) {
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(m.a("004hebg"), 1);
                hashMap.put(m.a("005(bdbiba!de"), DH.SyncMtd.getModel());
                hashMap.put(m.a("007IcdEbag=bibhca"), DH.SyncMtd.getManufacturer());
                hashMap.put("admt", dHResponse.getAdvertisingID());
                hashMap.put("oamt", com.mob.tools.b.c.a(MobSDK.getContext()).d().ah());
                hashMap.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
                hashMap.put(m.a("004Hbhbabgba"), y.a().e());
                hashMap.put(NotifyType.VIBRATE, y.a().b());
                hashMap.put(m.a("004hGbebgba"), y.a().g());
                hashMap.put(m.a("005Qbabhbdbgba"), y.a().h());
                hashMap.put(m.a("008g)bi8h[bfbabhbddg"), y.a().i());
                if (j == null) {
                    hashMap.put(m.a("004Xbabebgba"), str);
                    hashMap.put("genType", "common");
                } else {
                    hashMap.put(m.a("004@babebgba"), j.c());
                    hashMap.put("gt", Long.valueOf(j.d()));
                    hashMap.put("genType", j.e());
                    hashMap.put("expTime", Long.valueOf(j.f()));
                    hashMap.put(m.a("002%ch!h"), j.g());
                }
                NetCommunicator netCommunicator = new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd");
                HashMap hashMap2 = (HashMap) netCommunicator.requestWithoutEncode(true, null, hashMap, i.a().a("dg") + "/v4/dgen", true);
                if (hashMap2 != null) {
                    ab.a().a("key_request_duid_time", System.currentTimeMillis());
                    String str2 = (String) hashMap2.get(m.a("0040bhbabgba"));
                    if (!TextUtils.isEmpty(str2)) {
                        y.a().a(str2);
                    }
                    C0001a a = C0001a.a(HashonHelper.fromHashMap(hashMap2));
                    if (a != null) {
                        ab.a().a(a);
                        return a.c();
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap, MobProduct mobProduct, DH.DHResponse dHResponse) {
        if (mobProduct == null) {
            mobProduct = new MobProduct() { // from class: com.mob.commons.Authorizer$2
                @Override // com.mob.commons.MobProduct
                public String getProductTag() {
                    return m.a("006Gcbeffafaefce");
                }

                @Override // com.mob.commons.MobProduct
                public int getSdkver() {
                    return MobSDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z = false;
        try {
            HashMap hashMap2 = (HashMap) hashMap.get(m.a("007bhhJccEc!cdbi"));
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(m.a("007bhhEccDc]cdbi"), hashMap2);
                z = true;
            }
            HashMap hashMap3 = (HashMap) hashMap2.get(DH.SyncMtd.getPackageName());
            String str = hashMap3 != null ? (String) hashMap3.get(mobProduct.getProductTag()) : null;
            String a = u.a();
            if (str == null || !str.equals(a)) {
                if (a(mobProduct, hashMap, dHResponse)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return z;
    }

    private boolean a(MobProduct mobProduct, HashMap<String, Object> hashMap, DH.DHResponse dHResponse) throws Throwable {
        if (com.mob.commons.b.c()) {
            HashMap<String, Object> hashMap2 = new HashMap<>();
            hashMap2.put(m.a("007hPbhbibabeXag"), mobProduct.getProductTag());
            C0001a j = ab.a().j();
            String c2 = j != null ? j.c() : null;
            String valueOf = String.valueOf(DH.SyncMtd.getPackageName());
            hashMap2.put(m.a("006bhh7cf8d_ca"), u.a());
            hashMap2.put(m.a("004+babebgba"), c2);
            hashMap2.put(m.a("006bhhhJcfch"), valueOf);
            hashMap2.put(m.a("006bhh@bb0dKbh"), String.valueOf(DH.SyncMtd.getAppVersion()));
            hashMap2.put(m.a("006'dgbacfbbSdPbh"), String.valueOf(mobProduct.getSdkver()));
            hashMap2.put(m.a("007cdgCdebibhcf"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
            HashMap<String, String> hashMap3 = new HashMap<>();
            hashMap3.put(m.a("013^cidg8d^bhficcba>dcgXbg;gEca"), aa.c());
            hashMap3.put(m.a("004<bdbibgba"), dHResponse.getODH());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = VivoPushException.REASON_CODE_ACCESS;
            networkTimeOut.connectionTimeout = VivoPushException.REASON_CODE_ACCESS;
            HashMap fromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(i.a().a("dg") + m.a("006j+badgbgchAc"), hashMap2, hashMap3, networkTimeOut));
            if (m.a("004g!bhbeHd").equals(String.valueOf(fromJson.get(m.a("004^bh'dAbe>h"))))) {
                this.a = true;
            }
            if ("200".equals(String.valueOf(fromJson.get(m.a("006Xdg%gbgZbedg"))))) {
                HashMap hashMap4 = (HashMap) hashMap.get(m.a("007bhh.cc1c cdbi"));
                HashMap hashMap5 = (HashMap) hashMap4.get(valueOf);
                if (hashMap5 == null) {
                    hashMap5 = new HashMap();
                }
                hashMap5.put(mobProduct.getProductTag(), u.a());
                hashMap4.put(valueOf, hashMap5);
                hashMap.put(m.a("007bhhYccBcDcdbi"), hashMap4);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HashMap<String, Object> hashMap, String str, DH.DHResponse dHResponse) {
        try {
            if (com.mob.commons.b.c()) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m.a("005gFbicf2dc"), ac.a().b());
                for (Map.Entry entry : ((HashMap) hashMap.get(m.a("010Eba^dNbbbg.ad@ccAc<cdbi"))).entrySet()) {
                    hashMap2.put(entry.getKey(), entry.getValue());
                }
                try {
                    hashMap2.put(m.a("007ab4bhbhbgPd3bh"), Integer.valueOf(Integer.parseInt(String.valueOf(hashMap2.get(m.a("007ab?bhbhbgLdKbh"))))));
                } catch (Throwable unused) {
                }
                hashMap2.put(m.a("004Rbabebgba"), str);
                HashMap<String, Long> memoryInfo = dHResponse.getMemoryInfo();
                HashMap<String, HashMap<String, Long>> sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    hashMap2.put(m.a("003%bh?bKbd"), memoryInfo.get(m.a("005g9bi5gbe")));
                }
                if (sizeInfo != null) {
                    HashMap<String, Long> hashMap3 = sizeInfo.get(m.a("006Qdgba4ab+bhba"));
                    if (hashMap3 != null) {
                        hashMap2.put(m.a("013;dgbaUab)bhbacj6gRbibhNb>ch?d"), hashMap3.get(m.a("005gAbiKgbe")));
                    }
                    HashMap<String, Long> hashMap4 = sizeInfo.get(m.a("004UbaVbgb"));
                    if (hashMap4 != null) {
                        hashMap2.put(m.a("011Eba7bgb:cjTgUbibh3b7chSd"), hashMap4.get(m.a("005gPbiXgbe")));
                    }
                }
                try {
                    String str2 = (String) hashMap2.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        hashMap2.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                hashMap2.put(m.a("0060bhbibdccbdch"), dHResponse.getMIUIVersion());
                String encodeToString = Base64.encodeToString(Data.AES128Encode(c(), HashonHelper.fromHashMap(hashMap2)), 2);
                HashMap<String, Object> hashMap5 = new HashMap<>();
                hashMap5.put("m", encodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = i.a().a("dg") + m.a("006j7babgOcEcdbi");
                HashMap<String, String> hashMap6 = new HashMap<>();
                hashMap6.put(m.a("0136cidgBd*bhficcbaJdcg.bg3g;ca"), aa.c());
                hashMap6.put(m.a("004Bbdbibgba"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ai());
                if ("200".equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, hashMap5, hashMap6, networkTimeOut)).get(m.a("0069dg9gbg;bedg"))))) {
                    ab.a().a(ab.a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    private String c() {
        return m.a("0160dgbacfbjXaZbibdbdbi4cbh-bjdgbacf");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File d() {
        return ResHelper.getDataCacheFile(MobSDK.getContext(), m.b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> e() {
        try {
            return a(DH.SyncMtd.getModel(), ResHelper.readFromFileNoCompress(d()));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return new HashMap<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final HashMap<String, Object> hashMap) {
        p.a(p.a(p.c), new o() { // from class: com.mob.commons.a.2
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                ResHelper.writeToFileNoCompress(a.this.d(), a.b(DH.SyncMtd.getModel(), hashMap));
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap, DH.DHResponse dHResponse) {
        boolean z;
        boolean z2;
        int i;
        HashMap<String, Object> a;
        boolean z3 = true;
        if (hashMap == null) {
            hashMap = new HashMap<>();
            z = true;
        } else {
            z = false;
        }
        HashMap hashMap2 = (HashMap) hashMap.get(m.a("010RbaCd]bbbgMad6ccRc[cdbi"));
        if (hashMap2 == null) {
            hashMap2 = new HashMap();
            hashMap.put(m.a("0105baEd1bbbg1ad'ccKcVcdbi"), hashMap2);
            z = true;
        }
        Object obj = hashMap2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z2 = false;
        } else {
            hashMap2.put("admt", advertisingID);
            z2 = true;
        }
        Object obj2 = hashMap2.get(m.a("004(biEbVbgba"));
        String ah = com.mob.tools.b.c.a(MobSDK.getContext()).d().ah();
        if ((obj2 != null || TextUtils.isEmpty(ah)) && (obj2 == null || String.valueOf(obj2).equals(ah))) {
            i = 0;
        } else {
            hashMap2.put(m.a("004'bi)bNbgba"), ah);
            z2 = true;
            i = 1;
        }
        Object obj3 = hashMap2.get(m.a("004 bhbabgba"));
        String c2 = y.a().c();
        if ((obj3 == null && !TextUtils.isEmpty(c2)) || (obj3 != null && !String.valueOf(obj3).equals(c2))) {
            hashMap2.put(m.a("004$bhbabgba"), c2);
            i |= 2;
            z2 = true;
        }
        Object obj4 = hashMap2.get(m.a("005Ibabhbdbgba"));
        String h = y.a().h();
        if ((obj4 == null && !TextUtils.isEmpty(h)) || (obj4 != null && !String.valueOf(obj4).equals(h))) {
            hashMap2.put(m.a("005Hbabhbdbgba"), h);
            i |= 4;
            z2 = true;
        }
        Object obj5 = hashMap2.get(m.a("004h)bebgba"));
        String g = y.a().g();
        if ((obj5 == null && !TextUtils.isEmpty(g)) || (obj5 != null && !String.valueOf(obj5).equals(g))) {
            hashMap2.put(m.a("004hZbebgba"), g);
            i |= 8;
            z2 = true;
        }
        Object obj6 = hashMap2.get(NotifyType.VIBRATE);
        String b2 = y.a().b();
        if ((obj6 == null && !TextUtils.isEmpty(b2)) || (obj6 != null && !String.valueOf(obj6).equals(b2))) {
            hashMap2.put(NotifyType.VIBRATE, b2);
            z2 = true;
        }
        hashMap2.put("cid_modify", Integer.valueOf(i));
        if (z2) {
            z = true;
        }
        Object obj7 = hashMap2.get(m.a("005Tbdbiba0de"));
        String model = DH.SyncMtd.getModel();
        if (model != null && !model.equals(obj7)) {
            hashMap2.put(m.a("005Rbdbiba)de"), model);
            z = true;
        }
        Object obj8 = hashMap2.get(m.a("007=cd8bag2bibhca"));
        String manufacturer = DH.SyncMtd.getManufacturer();
        if (manufacturer != null && !manufacturer.equals(obj8)) {
            hashMap2.put(m.a("007Rcd1bag3bibhca"), manufacturer);
            z = true;
        }
        Object obj9 = hashMap2.get(m.a("007ab[bhbhbg*dKbh"));
        String carrier = dHResponse.getCarrier();
        if (carrier != null && !carrier.equals(obj9)) {
            hashMap2.put(m.a("007ab%bhbhbg0d<bh"), carrier);
            z = true;
        }
        Object obj10 = hashMap2.get(m.a("006>dgcadgbbQdEbh"));
        String oSVersionName = DH.SyncMtd.getOSVersionName();
        if (oSVersionName != null && !oSVersionName.equals(obj10)) {
            hashMap2.put(m.a("006 dgcadgbb,d-bh"), oSVersionName);
            z = true;
        }
        Object obj11 = hashMap2.get(m.a("002TcgHh"));
        boolean cx = dHResponse.cx();
        if (obj11 == null || !String.valueOf(cx ? 1 : 0).equals(String.valueOf(obj11))) {
            hashMap2.put(m.a("0023cgZh"), Integer.valueOf(cx ? 1 : 0));
            z = true;
        }
        Object obj12 = hashMap2.get(m.a("007GddbhJdb'cfJdEba"));
        boolean isRooted = dHResponse.isRooted();
        hashMap2.put(m.a("007?ddbh@dbUcf@dGba"), Boolean.valueOf(isRooted));
        if ((obj12 == null && isRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(isRooted)))) {
            z = true;
        }
        String valueOf = String.valueOf(hashMap2.get("prelangmt"));
        String valueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(valueOf, valueOf2)) {
            hashMap2.put("prelangmt", valueOf2);
            z = true;
        }
        Object obj13 = hashMap2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            hashMap2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z = true;
        }
        if (((Integer) com.mob.commons.b.a("ndi", 0)).intValue() == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fbt", Long.valueOf(dHResponse.getLATime(0)));
            linkedHashMap.put("fwt", Long.valueOf(dHResponse.getLATime(1)));
            linkedHashMap.put("fls", Long.valueOf(dHResponse.getLATime(2)));
            linkedHashMap.put("fda", Long.valueOf(dHResponse.getLATime(3)));
            linkedHashMap.put("fsm", Long.valueOf(dHResponse.getLATime(4)));
            linkedHashMap.put("fus", Long.valueOf(dHResponse.getLATime(5)));
            linkedHashMap.put("fsf", Long.valueOf(dHResponse.getLATime(6)));
            String fromHashMap = HashonHelper.fromHashMap(linkedHashMap);
            if (!TextUtils.equals((String) hashMap2.get("fsuud"), fromHashMap)) {
                hashMap2.put("fsuud", fromHashMap);
                hashMap2.put(m.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                hashMap2.put(m.a("010_baRd^bbbgCad7dacaWhd"), dHResponse.getDeviceType());
                hashMap2.put(m.a("003hbHba"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
                hashMap2.put(m.a("010Mdg$aBbhZddc4dgbgebWd"), dHResponse.getScreenSize());
                a = com.mob.commons.b.d.a(MobSDK.getContext());
                if (a != null && a.size() > 0) {
                    hashMap2.putAll(a);
                }
                return z3;
            }
        }
        z3 = z;
        hashMap2.put(m.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        hashMap2.put(m.a("010_baRd^bbbgCad7dacaWhd"), dHResponse.getDeviceType());
        hashMap2.put(m.a("003hbHba"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        hashMap2.put(m.a("010Mdg$aBbhZddc4dgbgebWd"), dHResponse.getScreenSize());
        a = com.mob.commons.b.d.a(MobSDK.getContext());
        if (a != null) {
            hashMap2.putAll(a);
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        long b2 = ab.a().b(ab.a, -1L);
        if (b2 != -1) {
            return System.currentTimeMillis() >= b2 + (((Long) com.mob.commons.b.a(m.a("005%babgchKbh"), 2592000L)).longValue() * 1000);
        }
        ab.a().a(ab.a, System.currentTimeMillis());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] b(String str, HashMap<String, Object> hashMap) {
        String fromHashMap = HashonHelper.fromHashMap(hashMap);
        try {
            return Data.AES128Encode(str, fromHashMap);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return fromHashMap.getBytes();
        }
    }

    private static HashMap<String, Object> a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b {
        private static final List<String> a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");
        private List<String> b;

        private b() {
        }

        public C0001a a() {
            c();
            return b();
        }

        private void c() {
            c e;
            if (MobSDK.SDK_VERSION_CODE + 30 >= d()) {
                e = ab.a().i();
            } else {
                e = e();
            }
            if (e != null && e.c() != null) {
                this.b = e.c();
            }
            if (this.b == null) {
                this.b = a;
            }
        }

        private int d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        private c e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String httpPostNew = networkHelper.httpPostNew(i.a().a("dg") + "/getDuidBlacklist", null, null, networkTimeOut);
                HashMap fromJson = HashonHelper.fromJson(httpPostNew);
                if (fromJson != null && !fromJson.isEmpty()) {
                    if (!"200".equals(String.valueOf(fromJson.get(m.a("006.dgGgbg-bedg"))))) {
                        throw new Throwable("RS is illegal: " + httpPostNew);
                    }
                    String valueOf = String.valueOf(fromJson.get(m.a("0041baObgb")));
                    if (!TextUtils.isEmpty(valueOf)) {
                        c a2 = c.a(Data.AES128Decode(f(), Base64.decode(valueOf, 0)));
                        ab.a().a(a2);
                        return a2;
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
            return null;
        }

        private String f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        public C0001a b() {
            boolean z = true;
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final String[] strArr = new String[1];
            DH.requester(MobSDK.getContext()).getAdvertisingID().request(new DH.DHResponder() { // from class: com.mob.commons.a.b.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    try {
                        strArr[0] = dHResponse.getAdvertisingID();
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
            try {
                countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
            try {
                String model = DH.SyncMtd.getModel();
                String trim = model == null ? null : model.trim();
                String h = y.a().h();
                if (TextUtils.isEmpty(h)) {
                    h = (TextUtils.isEmpty(strArr[0]) || this.b.contains(strArr[0])) ? null : strArr[0];
                }
                if (TextUtils.isEmpty(h)) {
                    h = a(SystemClock.elapsedRealtime());
                } else {
                    z = false;
                }
                String str = trim + Constants.COLON_SEPARATOR + h + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + ((Object) null);
                String byteToHex = !TextUtils.isEmpty(str) ? Data.byteToHex(Data.SHA1(str)) : null;
                if (z) {
                    byteToHex = "s_" + byteToHex;
                }
                C0001a c0001a = new C0001a(byteToHex, System.currentTimeMillis(), "client", 0L, Base64.encodeToString(str.getBytes(), 2));
                ab.a().a(c0001a);
                return c0001a;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return null;
            }
        }

        private String a(long j) {
            String uuid = UUID.randomUUID().toString();
            return TextUtils.isEmpty(uuid) ? b(j) : uuid;
        }

        private String b(long j) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            String str = null;
            try {
                long nextLong = new SecureRandom().nextLong();
                long currentTimeMillis = j + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(nextLong);
                        dataOutputStream.writeLong(currentTimeMillis);
                        str = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        v.a(dataOutputStream, byteArrayOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            MobLog.getInstance().d(th);
                            v.a(dataOutputStream, byteArrayOutputStream);
                            return str;
                        } catch (Throwable th2) {
                            v.a(dataOutputStream, byteArrayOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            }
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c {
        private List<String> a;
        private List<String> b;

        public c(List<String> list, List<String> list2) {
            this.a = list;
            this.b = list2;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:4:0x0007, B:6:0x0013, B:8:0x0017, B:13:0x0026, B:15:0x002e, B:17:0x0032, B:22:0x0041, B:18:0x0039, B:20:0x003d, B:9:0x001e, B:11:0x0022), top: B:27:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c a(String str) {
            List<String> list;
            Object obj;
            List<String> list2;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap fromJson = HashonHelper.fromJson(str);
                    Object obj2 = fromJson.get("idfas");
                    if (obj2 != null) {
                        if (obj2 instanceof String) {
                            list = b((String) obj2);
                        } else if (obj2 instanceof List) {
                            list = (List) obj2;
                        }
                        obj = fromJson.get("oiid");
                        if (obj != null) {
                            if (obj instanceof String) {
                                list2 = b((String) obj);
                            } else if (obj instanceof List) {
                                list2 = (List) obj;
                            }
                            return new c(list, list2);
                        }
                        list2 = null;
                        return new c(list, list2);
                    }
                    list = null;
                    obj = fromJson.get("oiid");
                    if (obj != null) {
                    }
                    list2 = null;
                    return new c(list, list2);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return null;
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("idfas", this.a);
            hashMap.put("oiid", this.b);
            return hashMap;
        }

        public List<String> c() {
            return this.a;
        }

        public List<String> d() {
            return this.b;
        }

        private static List<String> b(String str) {
            String[] split;
            if (!TextUtils.isEmpty(str) && (split = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && split.length > 0) {
                return new ArrayList(Arrays.asList(split));
            }
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mob.commons.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class C0001a {
        private String a;
        private long b;
        private String c;
        private long d;
        private String e;

        public C0001a(String str, long j, String str2, long j2, String str3) {
            this.a = str;
            this.b = j;
            this.c = str2;
            this.d = j2;
            this.e = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:4:0x0007, B:7:0x001f, B:11:0x0027, B:13:0x0035, B:17:0x003e, B:19:0x0050, B:23:0x0059, B:25:0x0063, B:27:0x0067, B:32:0x007b, B:34:0x0083, B:36:0x0087, B:42:0x009c, B:38:0x008f, B:40:0x0093, B:28:0x006e, B:30:0x0072), top: B:47:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static C0001a a(String str) {
            long j;
            Object obj;
            long j2;
            long intValue;
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap fromJson = HashonHelper.fromJson(str);
                    String str2 = (String) fromJson.get(m.a("004Pbabebgba"));
                    if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                        str2 = null;
                    }
                    String str3 = (String) fromJson.get("genType");
                    String str4 = (TextUtils.isEmpty(str3) || TextUtils.equals("null", str3)) ? null : str3;
                    String str5 = (String) fromJson.get(m.a("002.chIh"));
                    String str6 = (TextUtils.isEmpty(str5) || TextUtils.equals("null", str5)) ? null : str5;
                    Object obj2 = fromJson.get("gt");
                    if (obj2 != null) {
                        if (obj2 instanceof Long) {
                            j = ((Long) obj2).longValue();
                        } else if (obj2 instanceof Integer) {
                            j = ((Integer) obj2).intValue();
                        }
                        obj = fromJson.get("expTime");
                        if (obj != null) {
                            if (obj instanceof Long) {
                                intValue = ((Long) obj).longValue();
                            } else if (obj instanceof Integer) {
                                intValue = ((Integer) obj).intValue();
                            }
                            j2 = intValue;
                            return new C0001a(str2, j, str4, j2, str6);
                        }
                        j2 = 0;
                        return new C0001a(str2, j, str4, j2, str6);
                    }
                    j = 0;
                    obj = fromJson.get("expTime");
                    if (obj != null) {
                    }
                    j2 = 0;
                    return new C0001a(str2, j, str4, j2, str6);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return null;
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(m.a("004+babebgba"), this.a);
            hashMap.put("gt", Long.valueOf(this.b));
            hashMap.put("genType", this.c);
            hashMap.put("expTime", Long.valueOf(this.d));
            hashMap.put(m.a("0026chPh"), this.e);
            return hashMap;
        }

        public String c() {
            return this.a;
        }

        public long d() {
            return this.b;
        }

        public String e() {
            return this.c;
        }

        public long f() {
            return this.d;
        }

        public String g() {
            return this.e;
        }

        public boolean a(long j) {
            long j2 = this.d;
            return j2 == 0 || j + (j2 * 1000) <= System.currentTimeMillis();
        }
    }
}