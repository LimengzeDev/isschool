package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* compiled from: WechatHandler.java */
public class k {
    private Platform a;
    private Platform.ShareParams b;
    private PlatformActionListener c;
    private AuthorizeListener d;
    private h e;

    public k(Platform platform) {
        this.a = platform;
    }

    public void a(AuthorizeListener authorizeListener) {
        this.d = authorizeListener;
    }

    public void a(Platform.ShareParams shareParams, PlatformActionListener platformActionListener) {
        this.b = shareParams;
        this.c = platformActionListener;
    }

    public void a(h hVar) {
        this.e = hVar;
    }

    public void a(WechatResp wechatResp) {
        AuthorizeListener authorizeListener;
        PlatformActionListener platformActionListener;
        PlatformActionListener platformActionListener2;
        int i = wechatResp.g;
        if (i == -4) {
            HashMap hashMap = new HashMap();
            hashMap.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap.put("errStr", wechatResp.h);
            hashMap.put("transaction", wechatResp.i);
            Throwable th = new Throwable(new Hashon().fromHashMap(hashMap));
            if (wechatResp.a() == 1 && (authorizeListener = this.d) != null) {
                authorizeListener.onError(th);
            }
        } else if (i == -3) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap2.put("errStr", wechatResp.h);
            hashMap2.put("transaction", wechatResp.i);
            Throwable th2 = new Throwable(new Hashon().fromHashMap(hashMap2));
            int a = wechatResp.a();
            if (a != 1) {
                if (a == 2 && (platformActionListener = this.c) != null) {
                    platformActionListener.onError(this.a, 9, th2);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener2 = this.d;
            if (authorizeListener2 != null) {
                authorizeListener2.onError(th2);
            }
        } else if (i == -2) {
            int a2 = wechatResp.a();
            if (a2 != 1) {
                if (a2 == 2 && (platformActionListener2 = this.c) != null) {
                    platformActionListener2.onCancel(this.a, 9);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener3 = this.d;
            if (authorizeListener3 != null) {
                authorizeListener3.onCancel();
            }
        } else if (i == 0) {
            int a3 = wechatResp.a();
            if (a3 == 1) {
                if (this.d != null) {
                    Bundle bundle = new Bundle();
                    wechatResp.b(bundle);
                    this.e.a(bundle, this.d);
                }
            } else if (a3 == 2 && this.c != null) {
                HashMap<String, Object> hashMap3 = new HashMap<>();
                hashMap3.put("ShareParams", this.b);
                this.c.onComplete(this.a, 9, hashMap3);
            }
        } else {
            HashMap hashMap4 = new HashMap();
            hashMap4.put("req", wechatResp.getClass().getSimpleName());
            hashMap4.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap4.put("errStr", wechatResp.h);
            hashMap4.put("transaction", wechatResp.i);
            Throwable th3 = new Throwable(new Hashon().fromHashMap(hashMap4));
            PlatformActionListener platformActionListener3 = this.c;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this.a, 9, th3);
            }
            AuthorizeListener authorizeListener4 = this.d;
            if (authorizeListener4 != null) {
                authorizeListener4.onError(th3);
            }
        }
    }

    public Platform.ShareParams a() {
        return this.b;
    }

    public Platform b() {
        return this.a;
    }

    public PlatformActionListener c() {
        return this.c;
    }
}