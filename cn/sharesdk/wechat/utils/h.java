package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.network.SSDKNetworkHelper;
import cn.sharesdk.framework.utils.SSDKLog;
import com.amap.api.services.district.DistrictSearchQuery;
import com.example.is.utils.thirdparty.push.PushUtil;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: WXAuthHelper.java */
public class h {
    private String a;
    private String b;
    private SSDKNetworkHelper c = SSDKNetworkHelper.getInstance();
    private Platform d;
    private int e;

    public h(Platform platform, int i) {
        this.d = platform;
        this.e = i;
    }

    public void a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public void a(Bundle bundle, AuthorizeListener authorizeListener) {
        String string = bundle.getString("_wxapi_sendauth_resp_url");
        if (TextUtils.isEmpty(string)) {
            if (authorizeListener != null) {
                authorizeListener.onError(null);
                return;
            }
            return;
        }
        int indexOf = string.indexOf("://oauth?");
        if (indexOf >= 0) {
            string = string.substring(indexOf + 1);
        }
        try {
            a(ResHelper.urlToBundle(string).getString(JThirdPlatFormInterface.KEY_CODE), authorizeListener);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (authorizeListener != null) {
                authorizeListener.onError(th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cn.sharesdk.wechat.utils.h$1] */
    private void a(final String str, final AuthorizeListener authorizeListener) throws Throwable {
        SSDKLog b = SSDKLog.b();
        b.a("getAuthorizeToken ==>> " + str, new Object[0]);
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("appid", h.this.a));
                    arrayList.add(new KVPair<>("secret", h.this.b));
                    arrayList.add(new KVPair<>(JThirdPlatFormInterface.KEY_CODE, str));
                    arrayList.add(new KVPair<>("grant_type", "authorization_code"));
                    String httpGet = h.this.c.httpGet("https://api.weixin.qq.com/sns/oauth2/access_token", arrayList, "/sns/oauth2/access_token", h.this.e);
                    if (TextUtils.isEmpty(httpGet)) {
                        authorizeListener.onError(new Throwable("Authorize token is empty"));
                    } else if (!httpGet.contains(PushUtil.RESPONSE_ERRCODE)) {
                        h.this.a(httpGet);
                        authorizeListener.onComplete(null);
                    } else {
                        AuthorizeListener authorizeListener2 = authorizeListener;
                        if (authorizeListener2 != null) {
                            authorizeListener2.onError(new Throwable(httpGet));
                        }
                    }
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }
        }.start();
    }

    public boolean a() {
        String str = this.d.getDb().get("refresh_token");
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(str)) {
            ArrayList<KVPair<String>> arrayList = new ArrayList<>();
            arrayList.add(new KVPair<>("appid", this.a));
            arrayList.add(new KVPair<>("refresh_token", str));
            arrayList.add(new KVPair<>("grant_type", "refresh_token"));
            try {
                String httpGet = this.c.httpGet("https://api.weixin.qq.com/sns/oauth2/refresh_token", arrayList, "/sns/oauth2/refresh_token", this.e);
                if (TextUtils.isEmpty(httpGet) || httpGet.contains(PushUtil.RESPONSE_ERRCODE)) {
                    return false;
                }
                a(httpGet);
                return true;
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cn.sharesdk.wechat.utils.h$2] */
    public void a(final PlatformActionListener platformActionListener) throws Throwable {
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                HashMap<String, Object> hashMap;
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("access_token", h.this.d.getDb().getToken()));
                    arrayList.add(new KVPair<>("openid", h.this.d.getDb().get("openid")));
                    arrayList.add(new KVPair<>("lang", "zh_CN"));
                    String httpGet = h.this.c.httpGet("https://api.weixin.qq.com/sns/userinfo", arrayList, "/sns/userinfo", h.this.e);
                    if (TextUtils.isEmpty(httpGet)) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(h.this.d, 8, new Throwable());
                            return;
                        }
                        return;
                    }
                    SSDKLog b = SSDKLog.b();
                    b.a("getUserInfo ==>>" + httpGet, new Object[0]);
                    HashMap<String, Object> fromJson = new Hashon().fromJson(httpGet);
                    if (fromJson.containsKey(PushUtil.RESPONSE_ERRCODE) && ((Integer) fromJson.get(PushUtil.RESPONSE_ERRCODE)).intValue() != 0) {
                        if (platformActionListener != null) {
                            platformActionListener.onError(h.this.d, 8, new Throwable(new Hashon().fromHashMap(fromJson)));
                            return;
                        }
                        return;
                    }
                    String valueOf = String.valueOf(fromJson.get("openid"));
                    String valueOf2 = String.valueOf(fromJson.get("nickname"));
                    int parseInt = ResHelper.parseInt(String.valueOf(fromJson.get("sex")));
                    String valueOf3 = String.valueOf(fromJson.get(DistrictSearchQuery.KEYWORDS_PROVINCE));
                    String valueOf4 = String.valueOf(fromJson.get(DistrictSearchQuery.KEYWORDS_CITY));
                    String valueOf5 = String.valueOf(fromJson.get(DistrictSearchQuery.KEYWORDS_COUNTRY));
                    String valueOf6 = String.valueOf(fromJson.get("headimgurl"));
                    String valueOf7 = String.valueOf(fromJson.get("unionid"));
                    h.this.d.getDb().put("nickname", valueOf2);
                    if (parseInt == 1) {
                        h.this.d.getDb().put("gender", "0");
                    } else if (parseInt == 2) {
                        h.this.d.getDb().put("gender", "1");
                    } else {
                        h.this.d.getDb().put("gender", "2");
                    }
                    h.this.d.getDb().putUserId(valueOf);
                    h.this.d.getDb().put("icon", valueOf6);
                    h.this.d.getDb().put(DistrictSearchQuery.KEYWORDS_PROVINCE, valueOf3);
                    h.this.d.getDb().put(DistrictSearchQuery.KEYWORDS_CITY, valueOf4);
                    h.this.d.getDb().put(DistrictSearchQuery.KEYWORDS_COUNTRY, valueOf5);
                    h.this.d.getDb().put("openid", valueOf);
                    h.this.d.getDb().put("unionid", valueOf7);
                    if (h.this.d.getDb().get("userTags") != null) {
                        hashMap = fromJson;
                        hashMap.put("userTags", h.this.d.getDb().get("userTags"));
                    } else {
                        hashMap = fromJson;
                    }
                    platformActionListener.onComplete(h.this.d, 8, hashMap);
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        SSDKLog b = SSDKLog.b();
        b.a("wechat getAuthorizeToken ==>>" + str, new Object[0]);
        HashMap fromJson = new Hashon().fromJson(str);
        String valueOf = String.valueOf(fromJson.get("access_token"));
        String valueOf2 = String.valueOf(fromJson.get("refresh_token"));
        String valueOf3 = String.valueOf(fromJson.get("expires_in"));
        this.d.getDb().put("openid", String.valueOf(fromJson.get("openid")));
        this.d.getDb().putExpiresIn(Long.valueOf(valueOf3).longValue());
        this.d.getDb().putToken(valueOf);
        this.d.getDb().put("refresh_token", valueOf2);
    }
}