package cn.sharesdk.tencent.qq.utils;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.authorize.SSOAuthorizeActivity;
import cn.sharesdk.framework.authorize.SSOListener;
import cn.sharesdk.framework.authorize.WebAuthorizeActivity;
import cn.sharesdk.framework.authorize.b;
import cn.sharesdk.framework.authorize.c;
import cn.sharesdk.framework.e;
import cn.sharesdk.framework.network.SSDKNetworkHelper;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.g;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.tencent.qq.ShareActivity;
import com.alipay.sdk.util.i;
import com.mob.MobSDK;
import com.mob.tools.RxMob;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: QQHelper.java */
public class a extends e {
    private static final String[] b = {"get_user_info", "get_simple_userinfo", "get_user_profile", "get_app_friends", "add_share", "list_album", "upload_pic", "add_album", "set_user_face", "get_vip_info", "get_vip_rich_info", "get_intimate_friends_weibo", "match_nick_tips_weibo", "add_t", "add_pic_t"};
    private static a c;
    private String d;
    private String[] e;
    private String f;
    private String g;
    private String h;
    private String i;

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public String getRedirectUri() {
        return "auth://tauth.qq.com/";
    }

    public static a a(Platform platform) {
        if (c == null) {
            c = new a(platform);
        }
        return c;
    }

    private a(Platform platform) {
        super(platform);
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(String[] strArr) {
        this.e = strArr;
    }

    public void a(final AuthorizeListener authorizeListener, boolean z) {
        a(new SSOListener() { // from class: cn.sharesdk.tencent.qq.utils.a.1
            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onFailed(Throwable th) {
                if (th != null) {
                    authorizeListener.onError(th);
                } else {
                    authorizeListener.onError(new Throwable("Unknown Throwable!"));
                }
            }

            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onComplete(Bundle bundle) {
                authorizeListener.onComplete(bundle);
            }

            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onCancel() {
                authorizeListener.onCancel();
            }
        });
    }

    public void b(String str) {
        this.f = str;
    }

    public HashMap<String, Object> c(String str) throws Throwable {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("access_token", str));
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        String httpGet = SSDKNetworkHelper.getInstance().httpGet("https://graph.qq.com/oauth2.0/me", arrayList, arrayList2, null, "/oauth2.0/me", b());
        if (httpGet.startsWith("callback")) {
            while (!httpGet.startsWith("{") && httpGet.length() > 0) {
                httpGet = httpGet.substring(1);
            }
            while (!httpGet.endsWith(i.d) && httpGet.length() > 0) {
                httpGet = httpGet.substring(0, httpGet.length() - 1);
            }
        }
        if (httpGet == null || httpGet.length() <= 0) {
            return null;
        }
        return new Hashon().fromJson(httpGet);
    }

    public void a() {
        RxMob.Subscribable create = RxMob.create(new RxMob.OnSubscribe() { // from class: cn.sharesdk.tencent.qq.utils.QQHelper$2
            public void call(RxMob.Subscriber subscriber) {
                String str;
                Platform platform;
                ArrayList arrayList = new ArrayList();
                str = a.this.h;
                arrayList.add(new KVPair("access_token", str));
                arrayList.add(new KVPair("unionid", "1"));
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                SSDKNetworkHelper sSDKNetworkHelper = SSDKNetworkHelper.getInstance();
                try {
                    a.this.g = sSDKNetworkHelper.httpPost("https://graph.qq.com/oauth2.0/me", arrayList, (KVPair) null, (ArrayList) null, networkTimeOut);
                    subscriber.onCompleted();
                } catch (Throwable th) {
                    th.printStackTrace();
                    platform = a.this.a;
                    platform.getDb().put("unionid", "");
                    SSDKLog.b().a("qq auth,get unionId fail", new Object[0]);
                }
            }
        });
        create.subscribeOn(RxMob.Thread.NEW_THREAD);
        create.observeOn(RxMob.Thread.IMMEDIATE);
        create.subscribe(new RxMob.Subscriber() { // from class: cn.sharesdk.tencent.qq.utils.QQHelper$3
            public void onCompleted() {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                Platform platform;
                Platform platform2;
                str = a.this.g;
                if (str != null) {
                    str2 = a.this.g;
                    if (str2.length() > 0) {
                        a aVar = a.this;
                        str3 = aVar.g;
                        aVar.g = str3.replace("callback( ", "");
                        a aVar2 = a.this;
                        str4 = aVar2.g;
                        aVar2.g = str4.replace(" );", "");
                        Hashon hashon = new Hashon();
                        str5 = a.this.g;
                        HashMap fromJson = hashon.fromJson(str5);
                        if (fromJson.containsKey("unionid")) {
                            platform2 = a.this.a;
                            platform2.getDb().put("unionid", (String) fromJson.get("unionid"));
                            return;
                        }
                        platform = a.this.a;
                        platform.getDb().put("unionid", "");
                    }
                }
            }

            public void onError(Throwable th) {
                Platform platform;
                platform = a.this.a;
                platform.getDb().put("unionid", "");
                SSDKLog.b().a("qq auth,get unionId fail", new Object[0]);
            }
        });
    }

    public void d(String str) {
        this.h = str;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public String getAuthorizeUrl() {
        String redirectUri;
        ShareSDK.logApiEvent("/oauth2.0/authorize", b());
        String c2 = c();
        try {
            redirectUri = Data.urlEncode(getRedirectUri(), "utf-8");
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            redirectUri = getRedirectUri();
        }
        return "https://graph.qq.com/oauth2.0/m_authorize?response_type=token&client_id=" + this.d + "&redirect_uri=" + redirectUri + "&display=mobile&scope=" + c2;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public b getAuthorizeWebviewClient(WebAuthorizeActivity webAuthorizeActivity) {
        return new cn.sharesdk.tencent.qq.a(webAuthorizeActivity);
    }

    private String c() {
        String[] strArr = this.e;
        if (strArr == null) {
            strArr = b;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(str);
            i++;
        }
        return sb.toString();
    }

    @Override // cn.sharesdk.framework.e, cn.sharesdk.framework.authorize.AuthorizeHelper
    public c getSSOProcessor(SSOAuthorizeActivity sSOAuthorizeActivity) {
        cn.sharesdk.tencent.qq.b bVar = new cn.sharesdk.tencent.qq.b(sSOAuthorizeActivity);
        bVar.a(5656);
        bVar.a(this.d, c(), this.i);
        return bVar;
    }

    public HashMap<String, Object> e(String str) throws Throwable {
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        arrayList.add(new KVPair<>("access_token", this.h));
        arrayList.add(new KVPair<>("oauth_consumer_key", this.d));
        arrayList.add(new KVPair<>("openid", this.f));
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        String httpGet = SSDKNetworkHelper.getInstance().httpGet("https://graph.qq.com/user/get_simple_userinfo", arrayList, arrayList2, null, "/user/get_simple_userinfo", b());
        if (httpGet == null || httpGet.length() <= 0) {
            return null;
        }
        return new Hashon().fromJson(httpGet);
    }

    public void a(Platform platform, Platform.ShareParams shareParams, PlatformActionListener platformActionListener) throws Throwable {
        g gVar = new g();
        gVar.a(this.i, "com.tencent.mobileqq.activity.JumpActivity");
        gVar.a(shareParams, platform);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("ShareParams", shareParams);
        platformActionListener.onComplete(platform, 9, hashMap);
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, PlatformActionListener platformActionListener, boolean z, int i, String str7, String str8, String str9, int i2, boolean z2) {
        String str10 = str4;
        if (z) {
            a(str, str2, str3, str4, str5, str6, platformActionListener);
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ QQHelper addShare weiboShare ");
        } else if (!z2) {
            if (platformActionListener != null) {
                platformActionListener.onError(this.a, 9, new Throwable("QQClientNotExistException"));
            }
        } else {
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ QQHelper addShare isQQInstalled ");
            if (!TextUtils.isEmpty(str4)) {
                File file = new File(str10);
                if (file.exists() && str10.startsWith("/data/")) {
                    String cachePath = ResHelper.getCachePath(MobSDK.getContext(), "images");
                    String absolutePath = new File(cachePath, System.currentTimeMillis() + file.getName()).getAbsolutePath();
                    if (ResHelper.copyFile(str10, absolutePath)) {
                        SSDKLog b2 = SSDKLog.b();
                        b2.a(OnekeyShare.SHARESDK_TAG, " QQ QQHelper imagePath " + absolutePath);
                        str10 = absolutePath;
                    } else {
                        str10 = null;
                        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ QQHelper imagePath is null");
                    }
                }
            }
            Intent intent = new Intent();
            intent.putExtra("title", str);
            intent.putExtra("titleUrl", str2);
            intent.putExtra("summary", str3);
            intent.putExtra("imagePath", str10);
            intent.putExtra("imageUrl", str5);
            intent.putExtra("musicUrl", str6);
            intent.putExtra("appId", this.d);
            intent.putExtra("hidden", i);
            intent.putExtra("mini_program_appid", str7);
            intent.putExtra("mini_program_path", str8);
            intent.putExtra("mini_program_type", str9);
            intent.putExtra("share_type", i2);
            ShareActivity shareActivity = new ShareActivity();
            shareActivity.setPlatformActionListener(this.a, platformActionListener);
            shareActivity.setAppId(this.d);
            shareActivity.show(MobSDK.getContext(), intent);
        }
    }

    public void a(final ShareSDKCallback<Boolean> shareSDKCallback) {
        DH.requester(MobSDK.getContext()).getPInfoForce(true, "com.tencent.mobileqq", 0).getPInfoForce(true, "com.tencent.tim", 0).getPInfoForce(true, "com.tencent.minihd.qq", 0).getPInfoForce(true, "com.tencent.mobileqqi", 0).getPInfoForce(true, "com.tencent.qqlite", 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.utils.a.2
            public void onResponse(DH.DHResponse dHResponse) {
                String str;
                boolean z = true;
                try {
                    PackageInfo pInfoForce = dHResponse.getPInfoForce(new int[]{0});
                    PackageInfo pInfoForce2 = dHResponse.getPInfoForce(new int[]{1});
                    PackageInfo pInfoForce3 = dHResponse.getPInfoForce(new int[]{2});
                    PackageInfo pInfoForce4 = dHResponse.getPInfoForce(new int[]{3});
                    PackageInfo pInfoForce5 = dHResponse.getPInfoForce(new int[]{4});
                    if (pInfoForce == null) {
                        pInfoForce = cn.sharesdk.framework.utils.i.a("com.tencent.mobileqq", 0);
                    }
                    if (pInfoForce2 == null) {
                        pInfoForce2 = cn.sharesdk.framework.utils.i.a("com.tencent.tim", 0);
                    }
                    if (pInfoForce3 == null) {
                        pInfoForce3 = cn.sharesdk.framework.utils.i.a("com.tencent.minihd.qq", 0);
                    }
                    if (pInfoForce4 == null) {
                        pInfoForce4 = cn.sharesdk.framework.utils.i.a("com.tencent.mobileqqi", 0);
                    }
                    if (pInfoForce5 == null) {
                        pInfoForce5 = cn.sharesdk.framework.utils.i.a("com.tencent.qqlite", 0);
                    }
                    if (pInfoForce != null) {
                        str = pInfoForce.versionName;
                        a.this.i = "com.tencent.mobileqq";
                    } else if (pInfoForce2 != null) {
                        str = pInfoForce2.versionName;
                        a.this.i = "com.tencent.tim";
                    } else if (pInfoForce3 != null) {
                        str = pInfoForce3.versionName;
                        a.this.i = "com.tencent.minihd.qq";
                    } else if (pInfoForce4 != null) {
                        str = pInfoForce4.versionName;
                        a.this.i = "com.tencent.mobileqqi";
                    } else if (pInfoForce5 != null) {
                        str = pInfoForce5.versionName;
                        a.this.i = "com.tencent.qqlite";
                    } else {
                        str = null;
                    }
                    ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                    if (shareSDKCallback2 != null) {
                        if (TextUtils.isEmpty(str)) {
                            z = false;
                        }
                        shareSDKCallback2.onCallback(Boolean.valueOf(z));
                    }
                } catch (Throwable unused) {
                    ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                    if (shareSDKCallback3 != null) {
                        shareSDKCallback3.onCallback(false);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d A[Catch: all -> 0x00cf, TryCatch #0 {all -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:13:0x0019, B:15:0x006d, B:17:0x0073, B:18:0x007b, B:21:0x009e, B:24:0x00a6, B:26:0x00be, B:27:0x00c9, B:19:0x0090), top: B:33:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[Catch: all -> 0x00cf, TryCatch #0 {all -> 0x00cf, blocks: (B:3:0x0002, B:5:0x0008, B:13:0x0019, B:15:0x006d, B:17:0x0073, B:18:0x007b, B:21:0x009e, B:24:0x00a6, B:26:0x00be, B:27:0x00c9, B:19:0x0090), top: B:33:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str, String str2, String str3, String str4, String str5, String str6, PlatformActionListener platformActionListener) {
        boolean z;
        String httpPost;
        try {
            if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5)) {
                z = false;
                String str7 = z ? "/t/add_t" : "/t/add_pic_t";
                String str8 = "https://graph.qq.com" + str7;
                ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                arrayList.add(new KVPair<>("oauth_consumer_key", this.d));
                arrayList.add(new KVPair<>("access_token", this.h));
                arrayList.add(new KVPair<>("openid", this.f));
                arrayList.add(new KVPair<>("format", "json"));
                arrayList.add(new KVPair<>("content", str3));
                if (!z) {
                    if (TextUtils.isEmpty(str4)) {
                        str4 = BitmapHelper.downloadBitmap(MobSDK.getContext(), str5);
                    }
                    httpPost = SSDKNetworkHelper.getInstance().httpPost(str8, arrayList, new KVPair<>("pic", str4), str7, b());
                } else {
                    httpPost = SSDKNetworkHelper.getInstance().httpPost(str8, arrayList, str7, b());
                }
                if (httpPost != null || httpPost.length() <= 0 || platformActionListener == null) {
                    return;
                }
                HashMap<String, Object> fromJson = new Hashon().fromJson(httpPost);
                if (((Integer) fromJson.get("ret")).intValue() != 0) {
                    platformActionListener.onError(this.a, 9, new Exception(httpPost));
                    return;
                } else {
                    platformActionListener.onComplete(this.a, 9, fromJson);
                    return;
                }
            }
            z = true;
            String str72 = z ? "/t/add_t" : "/t/add_pic_t";
            String str82 = "https://graph.qq.com" + str72;
            ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
            arrayList2.add(new KVPair<>("oauth_consumer_key", this.d));
            arrayList2.add(new KVPair<>("access_token", this.h));
            arrayList2.add(new KVPair<>("openid", this.f));
            arrayList2.add(new KVPair<>("format", "json"));
            arrayList2.add(new KVPair<>("content", str3));
            if (!z) {
            }
            if (httpPost != null) {
            }
        } catch (Throwable th) {
            if (platformActionListener != null) {
                platformActionListener.onError(this.a, 9, th);
            }
        }
    }
}