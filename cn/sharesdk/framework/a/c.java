package cn.sharesdk.framework.a;

import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.a.e;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.MobCommunicator;
import com.mob.MobSDK;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: Protocols.java */
public class c {
    private static MobCommunicator h;
    private e a = e.a();
    private NetworkHelper b = new NetworkHelper();
    private Hashon c = new Hashon();
    private String d;
    private String e;
    private boolean f;
    private HashMap<String, String> g;

    static /* synthetic */ MobCommunicator e() {
        return f();
    }

    private static synchronized MobCommunicator f() {
        MobCommunicator mobCommunicator;
        synchronized (c.class) {
            if (h == null) {
                h = new MobCommunicator(1024, "bb7addd7e33383b74e82aba9b1d274c73aea6c0c71fcc88730270f630dbe490e1d162004f74e9532f98e17004630fbea9b346de63c23e83a7dfad70dd47cebfd", "288e7c44e01569a905386e6341baabfcde63ec37d0f0835cc662c299a5d0072970808a7fa434f0a51fa581d09d5ec4350ba5d548eafbe1fd956fb3afd678c1fb6134c904668652ec5cceb5d85da337a0f2f13ea457cca74a01b3ba0f4c809ad30d382bba2562ec9b996ae44c3700731c1b914997ef826331759e4084a019a03f");
            }
            mobCommunicator = h;
        }
        return mobCommunicator;
    }

    private static synchronized MobCommunicator g() {
        MobCommunicator mobCommunicator;
        synchronized (c.class) {
            if (h == null) {
                h = new MobCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b671a8ca5d78efede48e291a3f", "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1");
            }
            mobCommunicator = h;
        }
        return mobCommunicator;
    }

    public c() {
        try {
            this.g = (HashMap) this.a.l("buffered_server_paths");
        } catch (Throwable unused) {
            this.g = new HashMap<>();
        }
        h();
    }

    private void h() {
        this.d = (DH.SyncMtd.getPackageName() + "/" + DH.SyncMtd.getAppVersionName()) + " ShareSDK/3.10.21 " + ("Android/" + DH.SyncMtd.getOSVersionInt());
        try {
            this.e = MobSDK.dynamicModifyUrl("api-share.mob.com");
        } catch (Throwable th) {
            this.e = MobSDK.checkRequestUrl("api-share.mob.com");
            SSDKLog.b().a("001 dynamicModifyUrl catch, no problem " + th, new Object[0]);
        }
        this.f = true;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SSDKLog.b().a("duid === " + str, new Object[0]);
        this.d += " " + str;
    }

    public void b(String str) {
        this.e = str;
    }

    public void a(HashMap<String, String> hashMap) {
        this.g = hashMap;
        this.a.a("buffered_server_paths", hashMap);
    }

    private String i() {
        return this.e + "/conn";
    }

    public HashMap<String, Object> a() throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair(com.alipay.sdk.sys.a.f, MobSDK.getAppkey()));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 30000;
        String httpPost = this.b.httpPost(i(), arrayList, (KVPair) null, arrayList2, networkTimeOut);
        SSDKLog.b().c(" isConnectToServer response == %s", httpPost);
        return this.c.fromJson(httpPost);
    }

    private String j() {
        HashMap<String, String> hashMap = this.g;
        if (hashMap != null && hashMap.containsKey("/date")) {
            return this.g.get("/date") + "/date";
        }
        return this.e + "/date";
    }

    public long b() throws Throwable {
        String str;
        if (this.a.i()) {
            try {
                str = this.b.httpGet(j(), (ArrayList) null, (ArrayList) null, (NetworkHelper.NetworkTimeOut) null);
            } catch (Throwable th) {
                SSDKLog.b().a(th);
                str = "{}";
            }
            HashMap fromJson = this.c.fromJson(str);
            if (fromJson.containsKey(com.alipay.sdk.tid.b.f)) {
                try {
                    long currentTimeMillis = System.currentTimeMillis() - ResHelper.parseLong(String.valueOf(fromJson.get(com.alipay.sdk.tid.b.f)));
                    this.a.a("service_time", Long.valueOf(currentTimeMillis));
                    return currentTimeMillis;
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2);
                    return this.a.b();
                }
            }
            return this.a.b();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String k() {
        return this.e + "/conf5";
    }

    public void a(final ShareSDKCallback<HashMap<String, Object>> shareSDKCallback) throws Throwable {
        DH.requester(MobSDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getNetworkType().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.c.1
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    String networkType = dHResponse.getNetworkType();
                    if (!"none".equals(networkType) && !TextUtils.isEmpty(networkType)) {
                        String appkey = MobSDK.getAppkey();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new KVPair(com.alipay.sdk.sys.a.f, appkey));
                        arrayList.add(new KVPair(com.alipay.sdk.packet.e.n, dHResponse.getDeviceKey()));
                        arrayList.add(new KVPair("plat", String.valueOf(DH.SyncMtd.getPlatformCode())));
                        arrayList.add(new KVPair("apppkg", DH.SyncMtd.getPackageName()));
                        arrayList.add(new KVPair("appver", String.valueOf(DH.SyncMtd.getAppVersion())));
                        arrayList.add(new KVPair("sdkver", String.valueOf(ShareSDK.SDK_VERSION_CODE)));
                        arrayList.add(new KVPair("networktype", dHResponse.getDetailNetworkTypeForStatic()));
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = 10000;
                        networkTimeOut.connectionTimeout = 10000;
                        String httpPost = c.this.b.httpPost(c.this.k(), arrayList, (KVPair) null, arrayList2, networkTimeOut);
                        HashMap fromJson = new Hashon().fromJson(httpPost);
                        if (fromJson.containsKey("error")) {
                            if (String.valueOf(fromJson.get("error")).contains("'appkey' is illegal")) {
                                if (TextUtils.isEmpty(appkey)) {
                                    cn.sharesdk.framework.b.a().b();
                                } else {
                                    cn.sharesdk.framework.a.a = true;
                                }
                            }
                        } else if (!TextUtils.isEmpty(appkey)) {
                            cn.sharesdk.framework.a.b = appkey;
                        }
                        SSDKLog.b().c(" get server config response == %s", httpPost);
                        shareSDKCallback.onCallback(c.this.c.fromJson(httpPost));
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("getServerConfig" + th, new Object[0]);
                }
            }
        });
    }

    private String l() {
        try {
            return MobSDK.dynamicModifyUrl("up.mob.com/upload/image");
        } catch (Throwable th) {
            SSDKLog b = SSDKLog.b();
            b.a("002 dynamicModifyUrl catch, no problem " + th, new Object[0]);
            return MobSDK.checkRequestUrl("up.mob.com/upload/image");
        }
    }

    public HashMap<String, Object> c(String str) throws Throwable {
        KVPair kVPair = new KVPair("file", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
        String httpPost = this.b.httpPost(l(), (ArrayList) null, kVPair, arrayList, (NetworkHelper.NetworkTimeOut) null);
        SSDKLog.b().c("upload file response == %s", httpPost);
        return this.c.fromJson(httpPost);
    }

    private String m() {
        HashMap<String, String> hashMap = this.g;
        if (hashMap != null && hashMap.containsKey("/log5")) {
            return this.g.get("/log5") + "/log5";
        }
        return this.e + "/log5";
    }

    public boolean a(String str, boolean z) {
        try {
            if (MobSDK.isMob()) {
                HashMap hashMap = new HashMap();
                hashMap.put("m", str);
                hashMap.put("t", z ? "1" : "0");
                String str2 = (String) g().requestSynchronized(hashMap, m(), false);
                SSDKLog.b().c("> Upload All Log  resp: %s", str2);
                if (!TextUtils.isEmpty(str2)) {
                    if (((Integer) this.c.fromJson(str2).get("status")).intValue() != 200) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String n() {
        try {
            return MobSDK.dynamicModifyUrl("l.mob.com/url/shareSdkEncryptMapping.do");
        } catch (Throwable th) {
            SSDKLog b = SSDKLog.b();
            b.a("003 dynamicModifyUrl catch, no problem " + th, new Object[0]);
            return MobSDK.checkRequestUrl("l.mob.com/url/shareSdkEncryptMapping.do");
        }
    }

    public void a(String str, final ArrayList<String> arrayList, final int i, final String str2, final ShareSDKCallback<HashMap<String, Object>> shareSDKCallback) throws Throwable {
        DH.requester(MobSDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getScreenSize().getCarrier().getNetworkType().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.c.2
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    String networkType = dHResponse.getNetworkType();
                    if ("none".equals(networkType) || TextUtils.isEmpty(networkType) || !c.this.f) {
                        return;
                    }
                    boolean c = c.this.a.c();
                    boolean d = c.this.a.d();
                    StringBuilder sb = new StringBuilder();
                    sb.append(Data.urlEncode(DH.SyncMtd.getPackageName(), "utf-8"));
                    sb.append("|");
                    sb.append(Data.urlEncode(DH.SyncMtd.getAppVersionName(), "utf-8"));
                    sb.append("|");
                    sb.append(Data.urlEncode(String.valueOf(ShareSDK.SDK_VERSION_CODE), "utf-8"));
                    sb.append("|");
                    sb.append(Data.urlEncode(String.valueOf(DH.SyncMtd.getPlatformCode()), "utf-8"));
                    sb.append("|");
                    sb.append(Data.urlEncode(dHResponse.getDetailNetworkTypeForStatic(), "utf-8"));
                    sb.append("|");
                    if (c) {
                        sb.append(Data.urlEncode(String.valueOf(DH.SyncMtd.getOSVersionInt()), "utf-8"));
                        sb.append("|");
                        sb.append(Data.urlEncode(dHResponse.getScreenSize(), "utf-8"));
                        sb.append("|");
                        sb.append(Data.urlEncode(DH.SyncMtd.getManufacturer(), "utf-8"));
                        sb.append("|");
                        sb.append(Data.urlEncode(DH.SyncMtd.getModel(), "utf-8"));
                        sb.append("|");
                        sb.append(Data.urlEncode(dHResponse.getCarrier(), "utf-8"));
                        sb.append("|");
                    } else {
                        sb.append("|||||");
                    }
                    if (d) {
                        sb.append(str2);
                    } else {
                        sb.append(str2.split("\\|")[0]);
                        sb.append("|||||");
                    }
                    String sb2 = sb.toString();
                    SSDKLog.b().c("shorLinkMsg ===>>>>", sb2);
                    String encodeToString = Base64.encodeToString(Data.AES128Encode(Data.rawMD5(String.format("%s:%s", dHResponse.getDeviceKey(), MobSDK.getAppkey())), sb2), 2);
                    new ArrayList().add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
                    NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                    networkTimeOut.readTimout = 5000;
                    networkTimeOut.connectionTimeout = 5000;
                    HashMap hashMap = new HashMap();
                    hashMap.put("key", MobSDK.getAppkey());
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList2.add(URLEncoder.encode((String) arrayList.get(i2), "UTF-8"));
                    }
                    hashMap.put("urls", arrayList2);
                    hashMap.put("deviceid", dHResponse.getDeviceKey());
                    hashMap.put("snsplat", Integer.valueOf(i));
                    if (TextUtils.isEmpty(str2)) {
                        SSDKLog.b().a("shortLinkMsg null", new Object[0]);
                        return;
                    }
                    hashMap.put("m", encodeToString);
                    HashMap hashMap2 = (HashMap) c.e().requestSynchronized(hashMap, c.this.n(), false);
                    SSDKLog.b().c("> SERVER_SHORT_LINK_URL  resp: %s", hashMap2);
                    if (hashMap2.size() == 0) {
                        c.this.f = false;
                    } else if (hashMap2.get("data") != null) {
                        shareSDKCallback.onCallback(hashMap2);
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("getShortLink" + th, new Object[0]);
                    ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                    if (shareSDKCallback2 != null) {
                        shareSDKCallback2.onCallback(new HashMap());
                    }
                }
            }
        });
    }

    private String o() {
        HashMap<String, String> hashMap = this.g;
        if (hashMap != null && hashMap.containsKey("/snsconf")) {
            return this.g.get("/snsconf") + "/snsconf";
        }
        return this.e + "/snsconf";
    }

    public HashMap<String, Object> d(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair(com.alipay.sdk.sys.a.f, MobSDK.getAppkey()));
        arrayList.add(new KVPair(com.alipay.sdk.packet.e.n, str));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        return this.c.fromJson(this.b.httpPost(o(), arrayList, (KVPair) null, arrayList2, networkTimeOut));
    }

    public void a(cn.sharesdk.framework.a.b.c cVar) throws Throwable {
        cn.sharesdk.framework.a.a.d.a(cVar.toString(), cVar.e);
    }

    public ArrayList<cn.sharesdk.framework.a.a.c> c() throws Throwable {
        ArrayList<cn.sharesdk.framework.a.a.c> a = cn.sharesdk.framework.a.a.d.a();
        return a == null ? new ArrayList<>() : a;
    }

    public void a(ArrayList<String> arrayList) throws Throwable {
        cn.sharesdk.framework.a.a.d.a(arrayList);
    }

    public HashMap<String, Object> d() throws Throwable {
        return this.c.fromJson(this.a.g());
    }

    public void b(HashMap<String, Object> hashMap) throws Throwable {
        this.a.g(this.c.fromHashMap(hashMap));
    }

    public HashMap<String, Object> a(String str, String str2) throws Throwable {
        byte[] decode = Base64.decode(str, 2);
        return this.c.fromJson(new String(Data.AES128Decode(Data.rawMD5(MobSDK.getAppkey() + ":" + str2), decode), "UTF-8").trim());
    }

    public HashMap<String, Object> a(String str, ArrayList<String> arrayList, int i, String str2, HashMap<String, String> hashMap) throws Throwable {
        if (this.f) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new KVPair("key", MobSDK.getAppkey()));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                arrayList2.add(new KVPair("urls", arrayList.get(i2).toString()));
            }
            arrayList2.add(new KVPair("deviceid", hashMap.get("dk")));
            arrayList2.add(new KVPair("snsplat", String.valueOf(i)));
            String a = a(str2, hashMap);
            if (TextUtils.isEmpty(a)) {
                return null;
            }
            arrayList2.add(new KVPair("m", a));
            new ArrayList().add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 5000;
            networkTimeOut.connectionTimeout = 5000;
            HashMap hashMap2 = new HashMap();
            hashMap2.put("key", MobSDK.getAppkey());
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(URLEncoder.encode(arrayList.get(i3), "UTF-8"));
            }
            hashMap2.put("urls", arrayList3);
            hashMap2.put("deviceid", hashMap.get("dk"));
            hashMap2.put("snsplat", Integer.valueOf(i));
            if (TextUtils.isEmpty(a)) {
                return null;
            }
            hashMap2.put("m", a);
            HashMap<String, Object> hashMap3 = (HashMap) f().requestSynchronized(hashMap2, n(), false);
            SSDKLog.b().c("> SERVER_SHORT_LINK_URL  resp: %s", hashMap3);
            if (hashMap3.size() == 0) {
                this.f = false;
                return null;
            } else if (hashMap3.get("data") == null) {
                return null;
            } else {
                return hashMap3;
            }
        }
        return null;
    }

    private String a(String str, HashMap<String, String> hashMap) throws Throwable {
        boolean c = this.a.c();
        boolean d = this.a.d();
        StringBuilder sb = new StringBuilder();
        sb.append(Data.urlEncode(DH.SyncMtd.getPackageName(), "utf-8"));
        sb.append("|");
        sb.append(Data.urlEncode(DH.SyncMtd.getAppVersionName(), "utf-8"));
        sb.append("|");
        sb.append(Data.urlEncode(String.valueOf(ShareSDK.SDK_VERSION_CODE), "utf-8"));
        sb.append("|");
        sb.append(Data.urlEncode(String.valueOf(DH.SyncMtd.getPlatformCode()), "utf-8"));
        sb.append("|");
        sb.append(Data.urlEncode(hashMap.get("dnwktfs"), "utf-8"));
        sb.append("|");
        if (c) {
            sb.append(Data.urlEncode(String.valueOf(DH.SyncMtd.getOSVersionInt()), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(hashMap.get("srs"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(DH.SyncMtd.getManufacturer(), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(DH.SyncMtd.getModel(), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(hashMap.get("car"), "utf-8"));
            sb.append("|");
        } else {
            sb.append("|||||");
        }
        if (d) {
            sb.append(str);
        } else {
            sb.append(str.split("\\|")[0]);
            sb.append("|||||");
        }
        String sb2 = sb.toString();
        SSDKLog.b().c("shorLinkMsg ===>>>>", sb2);
        return Base64.encodeToString(Data.AES128Encode(Data.rawMD5(String.format("%s:%s", hashMap.get("dk"), MobSDK.getAppkey())), sb2), 2);
    }
}