package cn.sharesdk.framework;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import cn.sharesdk.framework.AgreementDialog;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ProvicyCanContinue;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.tencent.qq.QQ;
import com.mob.MobSDK;
import com.mob.commons.ForbThrowable;
import com.mob.commons.dialog.PolicyThrowable;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.ResHelper;
import java.util.HashMap;

/* compiled from: PlatformImpl.java */
public class f {
    private Platform a;
    private PlatformDb b;
    private d c;
    private int d;
    private int e;
    private boolean f;
    private boolean g = true;
    private boolean h;

    private String b(int i) {
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 5:
                        return "ACTION_SENDING_DIRECT_MESSAGE";
                    case 6:
                        return "ACTION_FOLLOWING_USER";
                    case 7:
                        return "ACTION_TIMELINE";
                    case 8:
                        return "ACTION_USER_INFOR";
                    case 9:
                        return "ACTION_SHARE";
                    case 10:
                        return "ACTION_GETTING_BILATERAL_LIST";
                    case 11:
                        return "ACTION_GETTING_FOLLOWER_LIST";
                    default:
                        return "ACTION_CUSTOMER";
                }
            }
            return "ACTION_GETTING_FRIEND_LIST";
        }
        return "ACTION_AUTHORIZING";
    }

    public f(Platform platform) {
        this.a = platform;
        String name = platform.getName();
        this.b = new PlatformDb(name, platform.getVersion());
        a(name);
        this.c = new d();
        c.a();
    }

    public void a(String str) {
        try {
            this.d = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "Id")).trim());
        } catch (Throwable unused) {
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog b = SSDKLog.b();
                b.a(this.a.getName() + " failed to parse Id, this will cause method getId() always returens 0", new Object[0]);
            }
        }
        try {
            this.e = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "SortId")).trim());
        } catch (Throwable unused2) {
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog b2 = SSDKLog.b();
                b2.a(this.a.getName() + " failed to parse SortId, this won't cause any problem, don't worry", new Object[0]);
            }
        }
        String devinfo = ShareSDK.getDevinfo(str, "Enable");
        if (devinfo == null) {
            this.h = true;
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog b3 = SSDKLog.b();
                b3.a(this.a.getName() + " failed to parse Enable, this will cause platform always be enable", new Object[0]);
            }
        } else {
            this.h = "true".equals(devinfo.trim());
        }
        this.a.initDevInfo(str);
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public void a(PlatformActionListener platformActionListener) {
        this.c.a(platformActionListener);
    }

    public PlatformActionListener c() {
        return this.c.a();
    }

    public boolean d() {
        return this.b.isValid();
    }

    public void a(boolean z) {
        this.f = z;
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        return this.h;
    }

    private String a(int i) {
        return "ShareSDK_" + this.a.getName() + "_" + b(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        if (ShareSDK.a()) {
            String a = a(this.a.getPlatformId(), "covert_url", (String) null);
            if (a != null) {
                a.trim();
            }
            this.g = !"false".equals(a);
            this.a.setNetworkDevinfo();
            return true;
        }
        try {
            ShareSDK.a(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.f.1
                @Override // cn.sharesdk.framework.ShareSDKCallback
                /* renamed from: a */
                public void onCallback(Boolean bool) {
                    if (bool.booleanValue()) {
                        f fVar = f.this;
                        String a2 = fVar.a(fVar.a.getPlatformId(), "covert_url", (String) null);
                        if (a2 != null) {
                            a2 = a2.trim();
                        }
                        f.this.g = !"false".equals(a2);
                        f.this.a.setNetworkDevinfo();
                    }
                }
            });
            return false;
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            return false;
        }
    }

    public String a(int i, String str, String str2) {
        String a = ShareSDK.a(i, str);
        if (TextUtils.isEmpty(a) || "null".equals(a)) {
            Platform platform = this.a;
            return platform.getDevinfo(platform.getName(), str2);
        }
        return a;
    }

    public void a(int i, Object obj) {
        this.c.a(this.a, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00bf -> B:47:0x0133). Please submit an issue!!! */
    public void b(int i, Object obj) {
        if (i == 1) {
            d dVar = this.c;
            if (dVar != null) {
                dVar.onComplete(this.a, 1, null);
            }
        } else if (i != 2) {
            switch (i) {
                case 6:
                    this.a.follow((String) obj);
                    return;
                case 7:
                    Object[] objArr = (Object[]) obj;
                    this.a.timeline(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), (String) objArr[2]);
                    return;
                case 8:
                    this.a.userInfor(obj != null ? (String) obj : null);
                    return;
                case 9:
                    final Platform.ShareParams shareParams = (Platform.ShareParams) obj;
                    d dVar2 = this.c;
                    if (dVar2 instanceof d) {
                        dVar2.a(this.a, shareParams);
                    }
                    try {
                        if (shareParams.getLoopshareCustomParams().size() > 0 && shareParams.getLoopshareCustomParams() != null) {
                            if (this.a.getName().equals(QQ.NAME)) {
                                if (!TextUtils.isEmpty(shareParams.getTitleUrl())) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.f.3
                                        /* JADX WARN: Type inference failed for: r4v2, types: [cn.sharesdk.framework.f$3$1] */
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj2) {
                                            if (!TextUtils.isEmpty(Uri.parse(shareParams.getTitleUrl()).getEncodedQuery())) {
                                                Platform.ShareParams shareParams2 = shareParams;
                                                shareParams2.setTitleUrl(shareParams.getTitleUrl() + "&mobid=" + obj2);
                                            } else {
                                                Platform.ShareParams shareParams3 = shareParams;
                                                shareParams3.setTitleUrl(shareParams.getTitleUrl() + "?mobid=" + obj2);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.f.3.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    f.this.a.doShare(shareParams);
                                                }
                                            }.start();
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th) {
                                            if (f.this.c != null) {
                                                f.this.c.onError(f.this.a, 9, th);
                                            }
                                        }
                                    });
                                } else if (this.c != null) {
                                    this.c.onError(this.a, 9, new Throwable("TitleUrl cannot be empty if setLoopshareCustomParams is used in QQ"));
                                }
                            } else if (!TextUtils.isEmpty(shareParams.getUrl())) {
                                if (this.c != null) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.f.4
                                        /* JADX WARN: Type inference failed for: r4v2, types: [cn.sharesdk.framework.f$4$1] */
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj2) {
                                            if (!TextUtils.isEmpty(Uri.parse(shareParams.getUrl()).getEncodedQuery())) {
                                                Platform.ShareParams shareParams2 = shareParams;
                                                shareParams2.setUrl(shareParams.getUrl() + "&mobid=" + obj2);
                                            } else {
                                                Platform.ShareParams shareParams3 = shareParams;
                                                shareParams3.setUrl(shareParams.getUrl() + "?mobid=" + obj2);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.f.4.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    f.this.a.doShare(shareParams);
                                                }
                                            }.start();
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th) {
                                            if (f.this.c != null) {
                                                f.this.c.onError(f.this.a, 9, th);
                                            }
                                        }
                                    });
                                }
                            } else if (this.c != null) {
                                this.c.onError(this.a, 9, new Throwable("SetUrl cannot be empty if setLoopshareCustomParams is used"));
                            }
                        } else {
                            this.a.doShare(shareParams);
                        }
                    } catch (Throwable th) {
                        SSDKLog b = SSDKLog.b();
                        b.a("PlatformImpl platform.doshare() " + th, new Object[0]);
                    }
                    return;
                default:
                    Object[] objArr2 = (Object[]) obj;
                    this.a.doCustomerProtocol(String.valueOf(objArr2[0]), String.valueOf(objArr2[1]), i, (HashMap) objArr2[2], (HashMap) objArr2[3]);
                    return;
            }
        } else {
            Object[] objArr3 = (Object[]) obj;
            this.a.getFriendList(((Integer) objArr3[0]).intValue(), ((Integer) objArr3[1]).intValue(), (String) objArr3[2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, int i) {
        if (dVar != null) {
            dVar.onError(this.a, i, new ForbThrowable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(d dVar, int i) {
        if (dVar != null) {
            dVar.onError(this.a, i, new Throwable("'appkey' is illegal"));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cn.sharesdk.framework.f$5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [cn.sharesdk.framework.f$6] */
    protected void c(final int i, final Object obj) {
        new Thread(a(i)) { // from class: cn.sharesdk.framework.f.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb() || !a.a()) {
                        return;
                    }
                    int isAuth = MobSDK.isAuth();
                    if (isAuth == 1 || isAuth == 2) {
                        f.this.j();
                        SSDKLog.b().a("The user is using the privacy version without a popup newThreadJob 001");
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("newThreadJob  " + th);
                }
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.f.6
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        f fVar = f.this;
                        fVar.a(fVar.c, i);
                    } else {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth != 1 && isAuth != 2) {
                                if (f.this.c != null) {
                                    f.this.c.onError(f.this.a, i, new PolicyThrowable());
                                }
                            } else if (a.a()) {
                                if (f.this.a.checkAuthorize(i, obj)) {
                                    f.this.b(i, obj);
                                    SSDKLog.b().a("The user is using the privacy version without a popup newThreadJob 002");
                                }
                            } else {
                                f fVar2 = f.this;
                                fVar2.b(fVar2.c, i);
                            }
                        } catch (Throwable unused) {
                            ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.f.6.1
                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onContinue() {
                                    if (!a.a()) {
                                        f.this.b(f.this.c, i);
                                    } else if (f.this.a.checkAuthorize(i, obj)) {
                                        f.this.b(i, obj);
                                    }
                                    SSDKLog.b().a("The user is using the framed privacy version newThreadJob 002");
                                }

                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onStop() {
                                    if (f.this.c != null) {
                                        f.this.c.onError(f.this.a, i, new PolicyThrowable());
                                    }
                                }

                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onError(Throwable th) {
                                    if (f.this.c != null) {
                                        f.this.c.onError(f.this.a, i, th);
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("new Thread(getThreadName(action)) " + th, new Object[0]);
                }
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cn.sharesdk.framework.f$7] */
    public void a(final Platform.ShareParams shareParams) {
        if (shareParams == null) {
            d dVar = this.c;
            if (dVar != null) {
                dVar.onError(this.a, 9, new NullPointerException());
                return;
            }
            return;
        }
        new Thread(a(1)) { // from class: cn.sharesdk.framework.f.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    f.this.a.subscribeAuth(shareParams);
                    SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "subscribeAuth start on PlatformImpl");
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a(OnekeyShare.SHARESDK_TAG, " subscribeAuth catch " + th);
                }
            }
        }.start();
    }

    public void a(final String[] strArr) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.a.a.e.a().i("no_use_gpp")) {
                if (!cn.sharesdk.framework.a.a.e.a().i("gpp_ver_sent")) {
                    AgreementDialog agreementDialog = new AgreementDialog();
                    agreementDialog.setShareParam(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.f.8
                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void consent() {
                            cn.sharesdk.framework.a.a.e.a().a(true);
                            f.this.b(strArr);
                        }

                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void refuse() {
                            if (f.this.c != null) {
                                f.this.c.onError(f.this.a, 21, null);
                            }
                        }
                    });
                    agreementDialog.show(MobSDK.getContext(), null);
                } else {
                    b(strArr);
                }
            } else {
                b(strArr);
            }
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            b(strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [cn.sharesdk.framework.f$9] */
    /* JADX WARN: Type inference failed for: r0v1, types: [cn.sharesdk.framework.f$10] */
    public void b(final String[] strArr) {
        new Thread(a(1)) { // from class: cn.sharesdk.framework.f.9
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb() || !a.a()) {
                        return;
                    }
                    int isAuth = MobSDK.isAuth();
                    if (isAuth == 1 || isAuth == 2) {
                        f.this.j();
                        SSDKLog.b().a("The user is using the privacy version without a popup authorize 001");
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("authorize(final String[] permissions) " + th, new Object[0]);
                }
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.f.10
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        f fVar = f.this;
                        fVar.a(fVar.c, 1);
                    } else {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth != 1 && isAuth != 2) {
                                if (f.this.c != null) {
                                    f.this.c.onError(f.this.a, 1, new PolicyThrowable());
                                }
                            } else if (a.a()) {
                                f.this.a.doAuthorize(strArr);
                            } else {
                                f fVar2 = f.this;
                                fVar2.b(fVar2.c, 1);
                            }
                        } catch (Throwable unused) {
                            ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.f.10.1
                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onContinue() {
                                    if (!a.a()) {
                                        f.this.b(f.this.c, 1);
                                    } else {
                                        f.this.a.doAuthorize(strArr);
                                    }
                                    SSDKLog.b().a("The user is using the privacy version with a pop-up box authorize 002");
                                }

                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onStop() {
                                    if (f.this.c != null) {
                                        f.this.c.onError(f.this.a, 1, new PolicyThrowable());
                                    }
                                }

                                @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                                public void onError(Throwable th) {
                                    if (f.this.c != null) {
                                        f.this.c.onError(f.this.a, 1, new PolicyThrowable());
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    SSDKLog b = SSDKLog.b();
                    b.a("new Thread Platform.ACTION_AUTHORIZING " + th, new Object[0]);
                }
            }
        }.start();
    }

    public void b(final Platform.ShareParams shareParams) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.a.a.e.a().i("no_use_gpp")) {
                if (!cn.sharesdk.framework.a.a.e.a().i("gpp_ver_sent")) {
                    AgreementDialog agreementDialog = new AgreementDialog();
                    agreementDialog.setShareParam(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.f.2
                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void consent() {
                            cn.sharesdk.framework.a.a.e.a().a(true);
                            f.this.c(shareParams);
                        }

                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void refuse() {
                            if (f.this.c != null) {
                                f.this.c.onError(f.this.a, 21, new Throwable("The user rejected the request to read the applist"));
                            }
                        }
                    });
                    agreementDialog.show(MobSDK.getContext(), null);
                    return;
                }
                c(shareParams);
                return;
            }
            c(shareParams);
        } catch (Throwable unused) {
            c(shareParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Platform.ShareParams shareParams) {
        try {
            if (shareParams == null) {
                d dVar = this.c;
                if (dVar != null) {
                    dVar.onError(this.a, 9, new NullPointerException());
                    return;
                }
                return;
            }
            try {
                if (!shareParams.getOpenCustomEven()) {
                    ShareSDK.logDemoEvent(3, this.a);
                }
            } catch (Throwable unused) {
            }
            c(9, shareParams);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public void b(String str) {
        c(6, str);
    }

    public void a(String str, int i, int i2) {
        c(7, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    public void c(String str) {
        c(8, str);
    }

    public void a(int i, int i2, String str) {
        c(2, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    public void a(String str, String str2, short s, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) {
        c(s | 655360, new Object[]{str, str2, hashMap, hashMap2});
    }

    public PlatformDb g() {
        return this.b;
    }

    public void h() {
        this.b.removeAccount();
    }

    public void a(String str, boolean z, ShareSDKCallback<String> shareSDKCallback) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            SSDKLog b = SSDKLog.b();
            b.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(str);
            }
        } else if (TextUtils.isEmpty(str)) {
            SSDKLog b2 = SSDKLog.b();
            b2.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(str);
            }
        } else {
            ShareSDK.a(str, z, this.a.getPlatformId(), k(), shareSDKCallback);
            SSDKLog b3 = SSDKLog.b();
            b3.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    private String k() {
        StringBuilder sb = new StringBuilder();
        try {
            if ("TencentWeibo".equals(this.a.getName())) {
                SSDKLog.b().c("user id %s ==>>", g().getUserName());
                sb.append(Data.urlEncode(g().getUserName(), "utf-8"));
            } else {
                sb.append(Data.urlEncode(g().getUserId(), "utf-8"));
            }
            sb.append("|");
            sb.append(Data.urlEncode(g().get("secretType"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("gender"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("birthday"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("educationJSONArrayStr"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("workJSONArrayStr"), "utf-8"));
        } catch (Throwable th) {
            SSDKLog.b().b(th);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PlatformActionListener i() {
        return this.c;
    }

    public String d(String str) {
        return ShareSDK.a(str);
    }

    public String a(Bitmap bitmap) {
        return ShareSDK.a(bitmap);
    }

    public String a(String str, boolean z, HashMap<String, String> hashMap) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            SSDKLog b = SSDKLog.b();
            b.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            return str;
        } else if (TextUtils.isEmpty(str)) {
            SSDKLog b2 = SSDKLog.b();
            b2.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            return str;
        } else {
            String a = cn.sharesdk.framework.a.a.a().a(str, this.a.getPlatformId(), z, k(), hashMap);
            SSDKLog b3 = SSDKLog.b();
            b3.b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            return a;
        }
    }
}