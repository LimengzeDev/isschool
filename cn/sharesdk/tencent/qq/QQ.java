package cn.sharesdk.tencent.qq;

import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.f;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.tencent.qzone.QZone;
import com.alipay.sdk.packet.e;
import com.mob.MobSDK;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.HashMap;

public class QQ extends Platform {
    public static final String NAME = "QQ";
    private String a;
    private boolean c;
    private String d = null;
    private final Object e = new Object();
    private boolean b = true;

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> hashMap) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getBilaterals(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getFollowers(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getFollowings(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getPlatformId() {
        return 24;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void initDevInfo(String str) {
        this.a = getDevinfo(e.f);
        this.c = "true".equals(getDevinfo("BypassApproval"));
        String str2 = this.a;
        if (str2 == null || str2.length() <= 0) {
            String devinfo = getDevinfo(QZone.NAME, e.f);
            this.a = devinfo;
            if (devinfo == null || devinfo.length() <= 0) {
                return;
            }
            copyDevinfo(QZone.NAME, NAME);
            this.a = getDevinfo(e.f);
            SSDKLog.b().a("Try to use the dev info of QZone, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public String getName() {
        return NAME;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void setNetworkDevinfo() {
        String networkDevinfo = getNetworkDevinfo("app_id", e.f);
        this.a = networkDevinfo;
        if (networkDevinfo == null || networkDevinfo.length() <= 0) {
            String networkDevinfo2 = getNetworkDevinfo(6, "app_id", e.f);
            this.a = networkDevinfo2;
            if (networkDevinfo2 == null || networkDevinfo2.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(6, 24);
            this.a = getNetworkDevinfo("app_id", e.f);
            SSDKLog.b().a("Try to use the dev info of QZone, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public void isClientValid(ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            cn.sharesdk.tencent.qq.utils.a a = cn.sharesdk.tencent.qq.utils.a.a(this);
            a.a(this.a);
            a.a(shareSDKCallback);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void doAuthorize(String[] strArr) {
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ doAuthorize ");
        SSDKLog b = SSDKLog.b();
        b.a("QQ start Authorize with Appid:" + this.a, new Object[0]);
        final cn.sharesdk.tencent.qq.utils.a a = cn.sharesdk.tencent.qq.utils.a.a(this);
        a.a(this.a);
        a.a(strArr);
        a.a(new AuthorizeListener() { // from class: cn.sharesdk.tencent.qq.QQ.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (QQ.this.listener != null) {
                    QQ.this.listener.onError(QQ.this, 1, th);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                String string = bundle.getString("open_id");
                String string2 = bundle.getString("access_token");
                String string3 = bundle.getString("expires_in");
                QQ.this.db.putToken(string2);
                QQ.this.db.putTokenSecret("");
                try {
                    QQ.this.db.putExpiresIn(ResHelper.parseLong(string3));
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
                QQ.this.db.putUserId(string);
                String string4 = bundle.getString("pf");
                String string5 = bundle.getString("pfkey");
                String string6 = bundle.getString("pay_token");
                QQ.this.db.put("pf", string4);
                QQ.this.db.put("pfkey", string5);
                QQ.this.db.put("pay_token", string6);
                a.b(string);
                a.d(string2);
                a.a();
                QQ.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (QQ.this.listener != null) {
                    QQ.this.listener.onCancel(QQ.this, 1);
                }
            }
        }, isSSODisable());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public boolean checkAuthorize(int i, Object obj) {
        cn.sharesdk.tencent.qq.utils.a a = cn.sharesdk.tencent.qq.utils.a.a(this);
        if (this.isClientValid && this.c && i == 9) {
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ checkAuthorize qq.isQQInstalled() return true ");
            return true;
        } else if (isAuthValid() || (i == 9 && obj != null && (obj instanceof Platform.ShareParams) && !((Platform.ShareParams) obj).isShareTencentWeibo())) {
            a.a(this.a);
            a.b(this.db.getUserId());
            a.d(this.db.getToken());
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ checkAuthorize isAuthValid return true ");
            return true;
        } else {
            innerAuthorize(i, obj);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void doShare(final Platform.ShareParams shareParams) {
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ doShare ");
        SSDKLog b = SSDKLog.b();
        b.a("QQ start Share with Appid:" + this.a, new Object[0]);
        SSDKLog b2 = SSDKLog.b();
        b2.a("QQ ShareParams:" + shareParams.toString(), new Object[0]);
        final cn.sharesdk.tencent.qq.utils.a a = cn.sharesdk.tencent.qq.utils.a.a(this);
        if (this.c && this.isClientValid) {
            try {
                a.a(this, shareParams, this.listener);
                SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ byPassShare ");
                return;
            } catch (Throwable th) {
                if (this.listener != null) {
                    this.listener.onError(this, 9, th);
                }
                SSDKLog b3 = SSDKLog.b();
                b3.a(OnekeyShare.SHARESDK_TAG, " QQ doShare catch: " + th);
                return;
            }
        }
        final String title = shareParams.getTitle();
        final String text = shareParams.getText();
        final String imagePath = shareParams.getImagePath();
        final String imageUrl = shareParams.getImageUrl();
        final String musicUrl = shareParams.getMusicUrl();
        String titleUrl = shareParams.getTitleUrl();
        if (TextUtils.isEmpty(titleUrl)) {
            titleUrl = shareParams.getUrl();
        }
        String str = titleUrl;
        final boolean isShareTencentWeibo = shareParams.isShareTencentWeibo();
        final int hidden = shareParams.getHidden();
        final String qQMiniProgramAppid = shareParams.getQQMiniProgramAppid();
        final String qQMiniProgramPath = shareParams.getQQMiniProgramPath();
        final String qQMiniProgramType = shareParams.getQQMiniProgramType();
        final int shareType = shareParams.getShareType();
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(text) && TextUtils.isEmpty(imagePath) && TextUtils.isEmpty(imageUrl) && TextUtils.isEmpty(musicUrl) && TextUtils.isEmpty(qQMiniProgramAppid)) {
            if (this.listener != null) {
                this.listener.onError(this, 9, new Throwable("qq share must have one param at least"));
            }
        } else if (!TextUtils.isEmpty(str)) {
            getShortLintk(str, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.tencent.qq.QQ.2
                @Override // cn.sharesdk.framework.ShareSDKCallback
                /* renamed from: a */
                public void onCallback(String str2) {
                    shareParams.setTitleUrl(str2);
                    QQ.this.a(a, title, str2, text, imagePath, imageUrl, musicUrl, isShareTencentWeibo, hidden, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, shareType, shareParams);
                }
            });
        } else {
            a(a, title, str, text, imagePath, imageUrl, musicUrl, isShareTencentWeibo, hidden, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, shareType, shareParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cn.sharesdk.tencent.qq.utils.a aVar, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, String str7, String str8, String str9, int i2, final Platform.ShareParams shareParams) {
        try {
            aVar.a(str, str2, str3, str4, str5, str6, new PlatformActionListener() { // from class: cn.sharesdk.tencent.qq.QQ.3
                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onError(Platform platform, int i3, Throwable th) {
                    if (QQ.this.listener != null) {
                        QQ.this.listener.onError(QQ.this, 9, th);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onComplete(Platform platform, int i3, HashMap<String, Object> hashMap) {
                    HashMap<String, Object> hashMap2 = new HashMap<>();
                    hashMap2.put("ShareParams", shareParams);
                    if (QQ.this.listener != null) {
                        QQ.this.listener.onComplete(QQ.this, 9, hashMap2);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onCancel(Platform platform, int i3) {
                    if (QQ.this.listener != null) {
                        QQ.this.listener.onCancel(QQ.this, 9);
                    }
                }
            }, z, i, str7, str8, str9, i2, this.isClientValid);
        } catch (Throwable th) {
            if (this.listener != null) {
                this.listener.onError(this, 9, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void follow(String str) {
        if (this.listener != null) {
            this.listener.onCancel(this, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void timeline(int i, int i2, String str) {
        if (this.listener != null) {
            this.listener.onCancel(this, 7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void userInfor(String str) {
        if (str == null || str.length() < 0) {
            str = this.db.getUserId();
        }
        if (str == null || str.length() < 0) {
            if (this.listener != null) {
                this.listener.onError(this, 8, new RuntimeException("qq account is null"));
                return;
            }
            return;
        }
        try {
            HashMap<String, Object> e = cn.sharesdk.tencent.qq.utils.a.a(this).e(str);
            if (e != null && e.size() > 0) {
                if (!e.containsKey("ret")) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable());
                        return;
                    }
                    return;
                } else if (((Integer) e.get("ret")).intValue() != 0) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable(new Hashon().fromHashMap(e)));
                        return;
                    }
                    return;
                } else {
                    if (str == this.db.getUserId()) {
                        this.db.put("nickname", String.valueOf(e.get("nickname")));
                        if (e.containsKey("figureurl_qq_2")) {
                            this.db.put("icon", String.valueOf(e.get("figureurl_qq_2")));
                        } else if (e.containsKey("figureurl_qq_1")) {
                            this.db.put("icon", String.valueOf(e.get("figureurl_qq_1")));
                        }
                        if (e.containsKey("figureurl_2")) {
                            this.db.put("iconQzone", String.valueOf(e.get("figureurl_2")));
                        } else if (e.containsKey("figureurl_1")) {
                            this.db.put("iconQzone", String.valueOf(e.get("figureurl_1")));
                        } else if (e.containsKey("figureurl")) {
                            this.db.put("iconQzone", String.valueOf(e.get("figureurl")));
                        }
                        this.db.put("secretType", String.valueOf(e.get("is_yellow_vip")));
                        if (String.valueOf(e.get("is_yellow_vip")).equals("1")) {
                            this.db.put("snsUserLevel", String.valueOf(e.get("level")));
                        }
                        String valueOf = String.valueOf(e.get("gender"));
                        int stringRes = ResHelper.getStringRes(MobSDK.getContext(), "ssdk_gender_male");
                        int stringRes2 = ResHelper.getStringRes(MobSDK.getContext(), "ssdk_gender_female");
                        if (valueOf.equals(MobSDK.getContext().getString(stringRes))) {
                            this.db.put("gender", "0");
                        } else if (valueOf.equals(MobSDK.getContext().getString(stringRes2))) {
                            this.db.put("gender", "1");
                        } else {
                            this.db.put("gender", "2");
                        }
                    }
                    if (this.listener != null) {
                        if (this.db.get("userTags") != null) {
                            e.put("userTags", this.db.get("userTags"));
                        }
                        this.listener.onComplete(this, 8, e);
                        return;
                    }
                    return;
                }
            }
            if (this.listener != null) {
                this.listener.onError(this, 8, new Throwable());
            }
        } catch (Throwable th) {
            if (this.listener != null) {
                this.listener.onError(this, 8, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void getFriendList(int i, int i2, String str) {
        if (this.listener != null) {
            this.listener.onCancel(this, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) {
        if (this.listener != null) {
            this.listener.onCancel(this, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public f.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> hashMap) {
        f.a aVar = new f.a();
        String titleUrl = shareParams.getTitleUrl();
        aVar.c.add(titleUrl);
        aVar.a = this.a;
        String text = shareParams.getText();
        if (!TextUtils.isEmpty(text)) {
            aVar.b = text;
        }
        String imageUrl = shareParams.getImageUrl();
        String imagePath = shareParams.getImagePath();
        if (!TextUtils.isEmpty(imagePath)) {
            aVar.e.add(imagePath);
        } else if (!TextUtils.isEmpty(imageUrl)) {
            aVar.d.add(imageUrl);
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put("title", shareParams.getTitle());
        hashMap2.put("url", titleUrl);
        hashMap2.put("imageLocalUrl", imagePath);
        hashMap2.put("summary", text);
        k.a(new k.a() { // from class: cn.sharesdk.tencent.qq.QQ.4
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() throws Throwable {
                DH.requester(MobSDK.getContext()).getAppName().request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.QQ.4.1
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            synchronized (QQ.this.e) {
                                QQ.this.d = dHResponse.getAppName();
                                QQ.this.e.notifyAll();
                            }
                        } catch (Throwable th) {
                            SSDKLog.b().a(th);
                        }
                    }
                });
            }
        });
        synchronized (this.e) {
            try {
                this.e.wait(1000L);
            }
        }
        hashMap2.put("appName", this.d);
        aVar.g = hashMap2;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public String uploadImageToFileServer(String str) {
        return super.uploadImageToFileServer(str);
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return this.b;
    }
}