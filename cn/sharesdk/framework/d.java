package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.a.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.HashonHelper;
import java.util.HashMap;

/* compiled from: InnerPlatformActionListener.java */
public class d implements PlatformActionListener {
    private PlatformActionListener a;
    private HashMap<Platform, Platform.ShareParams> b = new HashMap<>();
    private int c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(PlatformActionListener platformActionListener) {
        this.a = platformActionListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlatformActionListener a() {
        return this.a;
    }

    public void a(Platform platform, Platform.ShareParams shareParams) {
        this.b.put(platform, shareParams);
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        PlatformActionListener platformActionListener = this.a;
        if (platformActionListener != null) {
            platformActionListener.onError(platform, i, th);
            this.a = null;
            this.c = 0;
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
        if (platform instanceof CustomPlatform) {
            PlatformActionListener platformActionListener = this.a;
            if (platformActionListener != null) {
                platformActionListener.onComplete(platform, i, hashMap);
                this.a = null;
                this.c = 0;
            }
        } else if (i == 1) {
            a(platform, i, hashMap);
        } else if (i == 9) {
            b(platform, i, hashMap);
        } else {
            PlatformActionListener platformActionListener2 = this.a;
            if (platformActionListener2 != null) {
                platformActionListener2.onComplete(platform, i, hashMap);
                if (Wechat.NAME.equals(platform.getName())) {
                    return;
                }
                int i2 = this.c;
                if (i2 == 0 || i2 == i) {
                    this.a = null;
                    this.c = 0;
                }
            }
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        PlatformActionListener platformActionListener = this.a;
        if (platformActionListener != null) {
            platformActionListener.onCancel(platform, i);
            this.a = null;
            this.c = 0;
        }
    }

    private void a(Platform platform, final int i, final HashMap<String, Object> hashMap) {
        final PlatformActionListener platformActionListener = this.a;
        this.a = new PlatformActionListener() { // from class: cn.sharesdk.framework.d.1
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> hashMap2) {
                d.this.a = platformActionListener;
                if (d.this.a != null) {
                    d.this.a.onComplete(platform2, i, hashMap);
                }
                cn.sharesdk.framework.a.b.b bVar = new cn.sharesdk.framework.a.b.b();
                bVar.a = platform2.getPlatformId();
                bVar.b = "TencentWeibo".equals(platform2.getName()) ? platform2.getDb().get(com.alipay.sdk.cons.c.e) : platform2.getDb().getUserId();
                bVar.c = new Hashon().fromHashMap(hashMap2);
                bVar.d = d.this.a(platform2);
                cn.sharesdk.framework.a.d a = cn.sharesdk.framework.a.d.a();
                if (a != null) {
                    a.a(bVar);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                SSDKLog.b().b(th);
                d.this.a = platformActionListener;
                if (d.this.a != null) {
                    d.this.a.onComplete(platform2, i, hashMap);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                d.this.a = platformActionListener;
                if (d.this.a != null) {
                    d.this.a.onComplete(platform2, i, hashMap);
                }
            }
        };
        platform.showUser(null);
    }

    private void b(Platform platform, int i, HashMap<String, Object> hashMap) {
        HashMap<String, Object> hashMap2;
        Platform platform2;
        Platform.ShareParams remove = this.b.remove(platform);
        if (hashMap != null) {
            remove = (Platform.ShareParams) hashMap.remove("ShareParams");
        }
        try {
            hashMap2 = (HashMap) hashMap.clone();
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            hashMap2 = hashMap;
        }
        if (remove != null) {
            cn.sharesdk.framework.a.b.f fVar = new cn.sharesdk.framework.a.b.f();
            fVar.n = remove.getCustomFlag();
            String userId = platform.getDb().getUserId();
            if ((WechatMoments.NAME.equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(userId)) {
                try {
                    platform2 = ShareSDK.getPlatform(Wechat.NAME);
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2, "InnerPlatformActionListener wechat is null", new Object[0]);
                    platform2 = null;
                }
                if (platform2 != null) {
                    userId = platform2.getDb().getUserId();
                }
            } else if ("TencentWeibo".equals(platform.getName())) {
                userId = platform.getDb().get(com.alipay.sdk.cons.c.e);
            }
            fVar.b = userId;
            fVar.a = platform.getPlatformId();
            String filterShareContent = platform.filterShareContent(remove);
            if (!TextUtils.isEmpty(filterShareContent)) {
                try {
                    fVar.d = (f.a) HashonHelper.fromJson(filterShareContent, f.a.class);
                } catch (Throwable th3) {
                    SSDKLog.b().a(th3);
                }
            } else {
                f.a filterShareContent2 = platform.filterShareContent(remove, hashMap2);
                if (filterShareContent2 != null) {
                    fVar.c = filterShareContent2.a;
                    fVar.d = filterShareContent2;
                }
            }
            if (platform != null) {
                fVar.m = b(platform);
            }
            cn.sharesdk.framework.a.d a = cn.sharesdk.framework.a.d.a();
            if (a != null) {
                a.a(fVar);
            }
        }
        PlatformActionListener platformActionListener = this.a;
        if (platformActionListener != null) {
            try {
                platformActionListener.onComplete(platform, i, hashMap);
                this.a = null;
                this.c = 0;
            } catch (Throwable th4) {
                SSDKLog.b().a(th4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Platform platform, final int i, final Object obj) {
        this.c = i;
        final PlatformActionListener platformActionListener = this.a;
        this.a = new PlatformActionListener() { // from class: cn.sharesdk.framework.d.2
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                d.this.a = platformActionListener;
                if (d.this.a != null) {
                    d.this.a.onError(platform2, i2, th);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> hashMap) {
                d.this.a = platformActionListener;
                platform2.afterRegister(i, obj);
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                d.this.a = platformActionListener;
                if (d.this.a != null) {
                    d.this.a.onCancel(platform2, i);
                }
            }
        };
        platform.doAuthorize(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Platform platform) {
        try {
            try {
                return a(platform.getDb(), new String[]{"nickname", "icon", "gender", "snsUserUrl", "resume", "secretType", "secret", "birthday", "followerCount", "favouriteCount", "shareCount", "snsregat", "snsUserLevel", "educationJSONArrayStr", "workJSONArrayStr"});
            } catch (Throwable th) {
                th = th;
                SSDKLog.b().b(th);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String b(Platform platform) {
        Platform platform2;
        PlatformDb db = platform.getDb();
        if ((WechatMoments.NAME.equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(db.getUserGender())) {
            try {
                platform2 = ShareSDK.getPlatform(Wechat.NAME);
            } catch (Throwable th) {
                SSDKLog.b().a(th, "InnerPlatformActionListener getUserDataBrief catch ", new Object[0]);
                platform2 = null;
            }
            if (platform2 != null) {
                db = platform2.getDb();
            }
        }
        try {
            return a(db, new String[]{"gender", "birthday", "secretType", "educationJSONArrayStr", "workJSONArrayStr"});
        } catch (Throwable th2) {
            SSDKLog.b().b(th2);
            return null;
        }
    }

    private String a(PlatformDb platformDb, String[] strArr) throws Throwable {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            if (i > 0) {
                sb2.append('|');
                sb.append('|');
            }
            i++;
            String str2 = platformDb.get(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                sb2.append(Data.urlEncode(str2, "utf-8"));
            }
        }
        SSDKLog.b().b("======UserData: " + sb.toString());
        return sb2.toString();
    }
}