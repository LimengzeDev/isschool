package cn.sharesdk.tencent.qzone;

import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.f;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.g;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.utils.QQClientNotExistException;
import cn.sharesdk.tencent.qzone.utils.b;
import com.alipay.sdk.packet.e;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

public class QZone extends Platform {
    public static final String NAME = "QZone";
    private String a;
    private boolean b;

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
        return 6;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 2;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void initDevInfo(String str) {
        this.a = getDevinfo(e.f);
        this.b = "true".equals(getDevinfo("BypassApproval"));
        String str2 = this.a;
        if (str2 == null || str2.length() <= 0) {
            String devinfo = getDevinfo(QQ.NAME, e.f);
            this.a = devinfo;
            if (devinfo == null || devinfo.length() <= 0) {
                return;
            }
            copyDevinfo(QQ.NAME, NAME);
            this.a = getDevinfo(e.f);
            SSDKLog.b().a("Try to use the dev info of QQ, this will cause Id and SortId field are always 0.", new Object[0]);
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
            String networkDevinfo2 = getNetworkDevinfo(24, "app_id", e.f);
            this.a = networkDevinfo2;
            if (networkDevinfo2 == null || networkDevinfo2.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(24, 6);
            this.a = getNetworkDevinfo("app_id", e.f);
            SSDKLog.b().a("Try to use the dev info of QQ, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public void isClientValid(ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            b a = b.a(this);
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
        final b a = b.a(this);
        a.a(this.a);
        a.a(strArr);
        a.a(new AuthorizeListener() { // from class: cn.sharesdk.tencent.qzone.QZone.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (QZone.this.listener != null) {
                    QZone.this.listener.onError(QZone.this, 1, th);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                String string = bundle.getString("open_id");
                String string2 = bundle.getString("access_token");
                String string3 = bundle.getString("expires_in");
                QZone.this.db.putToken(string2);
                QZone.this.db.putTokenSecret("");
                try {
                    QZone.this.db.putExpiresIn(ResHelper.parseLong(string3));
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
                QZone.this.db.putUserId(string);
                String string4 = bundle.getString("pf");
                String string5 = bundle.getString("pfkey");
                String string6 = bundle.getString("pay_token");
                QZone.this.db.put("pf", string4);
                QZone.this.db.put("pfkey", string5);
                QZone.this.db.put("pay_token", string6);
                a.b(string);
                a.c(string2);
                a.a();
                QZone.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (QZone.this.listener != null) {
                    QZone.this.listener.onCancel(QZone.this, 1);
                }
            }
        }, isSSODisable());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public boolean checkAuthorize(int i, Object obj) {
        b a = b.a(this);
        if (this.isClientValid && this.b && i == 9) {
            return true;
        }
        if (isAuthValid() || i == 9) {
            a.a(this.a);
            a.b(this.db.getUserId());
            a.c(this.db.getToken());
            return true;
        }
        innerAuthorize(i, obj);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public void doShare(Platform.ShareParams shareParams) {
        b.a(this);
        SSDKLog b = SSDKLog.b();
        b.a("QZone start Share with Appid:" + this.a + "bypassApproval:" + this.b, new Object[0]);
        SSDKLog b2 = SSDKLog.b();
        StringBuilder sb = new StringBuilder();
        sb.append("QZone ShareParams:");
        sb.append(shareParams.toString());
        b2.a(sb.toString(), new Object[0]);
        if (this.isClientValid && this.b) {
            try {
                a(shareParams);
            } catch (Throwable th) {
                if (this.listener != null) {
                    this.listener.onError(this, 9, th);
                }
            }
        } else if (shareParams.isShareTencentWeibo()) {
            b(shareParams);
        } else {
            c(shareParams);
        }
    }

    private void a(Platform.ShareParams shareParams) throws Throwable {
        g gVar = new g();
        gVar.a("com.qzone", "com.qzonex.module.operation.ui.QZonePublishMoodActivity");
        gVar.a(shareParams, this);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("ShareParams", shareParams);
        this.listener.onComplete(this, 9, hashMap);
    }

    private void b(final Platform.ShareParams shareParams) {
        String imageUrl = shareParams.getImageUrl();
        final String imagePath = shareParams.getImagePath();
        final boolean isShareTencentWeibo = shareParams.isShareTencentWeibo();
        try {
            if (TextUtils.isEmpty(imagePath) && !TextUtils.isEmpty(imageUrl)) {
                shareParams.setImagePath(BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl));
                doShare(shareParams);
            } else if (!isAuthValid()) {
                final PlatformActionListener platformActionListener = getPlatformActionListener();
                setPlatformActionListener(new PlatformActionListener() { // from class: cn.sharesdk.tencent.qzone.QZone.2
                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onError(Platform platform, int i, Throwable th) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(platform, 9, th);
                        }
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
                        QZone.this.setPlatformActionListener(platformActionListener);
                        QZone.this.doShare(shareParams);
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onCancel(Platform platform, int i) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onCancel(platform, 9);
                        }
                    }
                });
                authorize();
            } else {
                String text = shareParams.getText();
                if (TextUtils.isEmpty(text)) {
                    if (this.listener != null) {
                        this.listener.onError(this, 9, new Throwable("share params' value of text is empty!"));
                        return;
                    }
                    return;
                }
                getShortLintk(text, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.tencent.qzone.QZone.3
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a */
                    public void onCallback(String str) {
                        HashMap<String, Object> a;
                        try {
                            shareParams.setText(str);
                            b a2 = b.a(QZone.this);
                            if (isShareTencentWeibo) {
                                a = a2.b(imagePath, str);
                            } else {
                                a = a2.a(imagePath, str);
                            }
                            if (a == null && QZone.this.listener != null) {
                                QZone.this.listener.onError(QZone.this, 9, new Throwable("response is empty"));
                            }
                            a.put("ShareParams", shareParams);
                            if (QZone.this.listener != null) {
                                QZone.this.listener.onComplete(QZone.this, 9, a);
                            }
                        } catch (Throwable th) {
                            if (QZone.this.listener != null) {
                                QZone.this.listener.onError(QZone.this, 9, th);
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            if (this.listener != null) {
                this.listener.onError(this, 9, th);
            }
        }
    }

    private void c(final Platform.ShareParams shareParams) {
        try {
            String imageUrl = shareParams.getImageUrl();
            String imagePath = shareParams.getImagePath();
            if (this.isClientValid) {
                String str = (TextUtils.isEmpty(imagePath) || !new File(imagePath).exists()) ? imageUrl : imagePath;
                String title = shareParams.getTitle();
                String titleUrl = shareParams.getTitleUrl();
                String site = shareParams.getSite();
                String text = shareParams.getText();
                String filePath = shareParams.getFilePath();
                String[] imageArray = shareParams.getImageArray();
                int shareType = shareParams.getShareType();
                String qQMiniProgramAppid = shareParams.getQQMiniProgramAppid();
                String qQMiniProgramPath = shareParams.getQQMiniProgramPath();
                String qQMiniProgramType = shareParams.getQQMiniProgramType();
                String imageUrl2 = shareParams.getImageUrl();
                b a = b.a(this);
                a.a(shareParams.isDisableNewTask());
                PlatformActionListener platformActionListener = new PlatformActionListener() { // from class: cn.sharesdk.tencent.qzone.QZone.4
                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onError(Platform platform, int i, Throwable th) {
                        if (QZone.this.listener != null) {
                            QZone.this.listener.onError(QZone.this, 9, th);
                        }
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
                        if (QZone.this.listener != null) {
                            hashMap.put("ShareParams", shareParams);
                            QZone.this.listener.onComplete(QZone.this, 9, hashMap);
                        }
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onCancel(Platform platform, int i) {
                        if (QZone.this.listener != null) {
                            QZone.this.listener.onCancel(QZone.this, 9);
                        }
                    }
                };
                if (imagePath == null && str == null && imageArray != null) {
                    if (imageArray.length == 0) {
                        if (this.listener != null) {
                            this.listener.onError(this, 9, new Throwable("imageArray is Empty"));
                            return;
                        }
                        return;
                    }
                    a.a(imageArray, platformActionListener);
                    return;
                }
                a.a(shareType, title, titleUrl, text, str, site, filePath, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, imageUrl2, platformActionListener);
            } else if (this.listener != null) {
                this.listener.onError(this, 9, new QQClientNotExistException());
            }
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
            HashMap<String, Object> d = b.a(this).d(str);
            if (d != null && d.size() > 0) {
                if (!d.containsKey("ret")) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable());
                        return;
                    }
                    return;
                } else if (((Integer) d.get("ret")).intValue() != 0) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable(new Hashon().fromHashMap(d)));
                        return;
                    }
                    return;
                } else {
                    if (str == this.db.getUserId()) {
                        this.db.put("nickname", String.valueOf(d.get("nickname")));
                        if (d.containsKey("figureurl_qq_2")) {
                            this.db.put("iconQQ", String.valueOf(d.get("figureurl_qq_2")));
                        } else if (d.containsKey("figureurl_qq_1")) {
                            this.db.put("iconQQ", String.valueOf(d.get("figureurl_qq_1")));
                        }
                        if (d.containsKey("figureurl_2")) {
                            this.db.put("icon", String.valueOf(d.get("figureurl_2")));
                        } else if (d.containsKey("figureurl_1")) {
                            this.db.put("icon", String.valueOf(d.get("figureurl_1")));
                        } else if (d.containsKey("figureurl")) {
                            this.db.put("icon", String.valueOf(d.get("figureurl")));
                        }
                        this.db.put("secretType", String.valueOf(d.get("is_yellow_vip")));
                        if (String.valueOf(d.get("is_yellow_vip")).equals("1")) {
                            this.db.put("snsUserLevel", String.valueOf(d.get("level")));
                        }
                        String valueOf = String.valueOf(d.get("gender"));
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
                            d.put("userTags", this.db.get("userTags"));
                        }
                        this.listener.onComplete(this, 8, d);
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
        HashMap<String, Object> a = b.a(this).a(str, str2, hashMap, hashMap2);
        if (a == null || a.size() <= 0) {
            if (this.listener != null) {
                this.listener.onError(this, i, new Throwable());
            }
        } else if (!a.containsKey("ret")) {
            if (this.listener != null) {
                this.listener.onError(this, i, new Throwable());
            }
        } else if (((Integer) a.get("ret")).intValue() != 0) {
            if (this.listener != null) {
                this.listener.onError(this, i, new Throwable(new Hashon().fromHashMap(a)));
            }
        } else if (this.listener != null) {
            this.listener.onComplete(this, i, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.sharesdk.framework.Platform
    public f.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> hashMap) {
        f.a aVar = new f.a();
        aVar.b = shareParams.getText();
        String imageUrl = shareParams.getImageUrl();
        String imagePath = shareParams.getImagePath();
        if (imagePath != null) {
            aVar.e.add(imagePath);
        } else if (hashMap.get("large_url") != null) {
            aVar.d.add(String.valueOf(hashMap.get("large_url")));
        } else if (hashMap.get("small_url") != null) {
            aVar.d.add(String.valueOf(hashMap.get("small_url")));
        } else if (imageUrl != null) {
            aVar.d.add(imageUrl);
        }
        String titleUrl = shareParams.getTitleUrl();
        if (titleUrl != null) {
            aVar.c.add(titleUrl);
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put("title", shareParams.getTitle());
        hashMap2.put("titleUrl", shareParams.getTitleUrl());
        hashMap2.put("site", shareParams.getSite());
        aVar.g = hashMap2;
        return aVar;
    }
}