package com.tencent.tbs.one.impl.e.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.tbs.one.TBSOneCallback;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.TBSOneTiming;
import com.tencent.tbs.one.impl.a.f;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.a.n;
import com.tencent.tbs.one.impl.common.Statistics;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.d.a;
import com.tencent.tbs.one.impl.e.e;
import com.tencent.tbs.one.optional.TBSOneRuntimeExtension;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class b extends com.tencent.tbs.one.impl.a.b<e<d>> implements a.InterfaceC0049a {
    int b;
    private final Context c;
    private final String d;
    private final String e;
    private final String[] f;
    private final int g;
    private final File h;
    private com.tencent.tbs.one.impl.d.a i;
    private Bundle j;

    public b(Context context, String str, String str2, String[] strArr, int i, File file, Bundle bundle) {
        this.c = context;
        this.d = str;
        this.e = str2;
        this.f = strArr;
        this.g = i;
        this.h = file;
        this.j = bundle;
    }

    private static int a(Context context, String str) {
        return context.getSharedPreferences(String.format("com.tencent.tbs.one.%s.prefs", str), 4).getInt("in_use_deps_version", -1);
    }

    private JSONObject c() {
        try {
            return f.a(com.tencent.tbs.sdk.a.a);
        } catch (Throwable th) {
            g.c("[%s] Failed to get component sdk versions", this.d, th);
            return new JSONObject();
        }
    }

    private JSONObject d() {
        File[] listFiles = com.tencent.tbs.one.impl.common.f.d(com.tencent.tbs.one.impl.common.f.a(this.c.getDir("tbs", 0), this.d)).listFiles();
        JSONObject jSONObject = new JSONObject();
        if (listFiles != null) {
            for (File file : listFiles) {
                f.a(jSONObject, file.getName(), Integer.valueOf(com.tencent.tbs.one.impl.e.f.c(file)));
            }
        }
        return jSONObject;
    }

    private JSONArray e() {
        JSONArray jSONArray = new JSONArray();
        Context context = this.c;
        String str = this.d;
        String[] strArr = this.f;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (!str2.equals(context.getPackageName())) {
                    try {
                        int a = a(context.createPackageContext(str2, 2), str);
                        if (a != -1) {
                            jSONArray.put(a);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    @Override // com.tencent.tbs.one.impl.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        PackageInfo packageInfo;
        String b;
        Object obj;
        int shouldOverrideInstallationJob;
        Context context = this.c;
        final String str = this.d;
        final File file = this.h;
        TBSOneTiming.category(str).start("depsRequest");
        TBSOneRuntimeExtension a = com.tencent.tbs.one.impl.common.a.a(context, str);
        if (a != null && (shouldOverrideInstallationJob = a.shouldOverrideInstallationJob(str, "DEPS", -1, null, file, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.a.b.1
            @Override // com.tencent.tbs.one.TBSOneCallback
            public final /* synthetic */ void onCompleted(Void r4) {
                g.a("[%s] Finished intercepting DEPS installation job by runtime extension", str);
                b.this.b = 0;
                try {
                    b.this.a((b) e.a(e.a.EXTENSION, d.a(file)));
                } catch (TBSOneException e) {
                    b.this.a(e.getErrorCode(), e.getMessage(), e.getCause());
                }
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onError(int i, String str2) {
                b bVar = b.this;
                bVar.b = 0;
                bVar.a(i, str2, (Throwable) null);
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onProgressChanged(int i, int i2) {
                b.this.a(i2);
            }
        })) != 0) {
            g.a("[%s] Intercepted DEPS installation job by runtime extension", str);
            this.b = shouldOverrideInstallationJob;
            return;
        }
        JSONObject jSONObject = new JSONObject();
        final int a2 = a(context, str);
        f.a(jSONObject, "ONEV", 5);
        f.a(jSONObject, "DEPSV", Integer.valueOf(a2));
        f.a(jSONObject, "HSTV", e());
        f.a(jSONObject, "SDKV", c());
        f.a(jSONObject, "LOCV", d());
        int i = this.g;
        if (i != -1) {
            f.a(jSONObject, "REQV", Integer.valueOf(i));
        }
        f.a(jSONObject, "PROTV", 1);
        f.a(jSONObject, "FUNC", 0);
        String packageName = context.getPackageName();
        f.a(jSONObject, "PN", packageName);
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = null;
        try {
            packageInfo = packageManager.getPackageInfo(packageName, 0);
            try {
                f.a(jSONObject, "PPVC", Integer.valueOf(packageInfo.versionCode));
            } catch (PackageManager.NameNotFoundException e) {
                e = e;
                g.c("Failed to get package info for %s", packageName, e);
                b = com.tencent.tbs.one.impl.a.e.b();
                if (TextUtils.isEmpty(b)) {
                }
                applicationInfo = packageManager.getApplicationInfo(packageName, 128);
                if (applicationInfo != null) {
                }
                f.a(jSONObject, "BVR", Build.VERSION.RELEASE);
                f.a(jSONObject, "ABI", com.tencent.tbs.one.impl.a.e.d());
                f.a(jSONObject, "IMEI", com.tencent.tbs.one.impl.a.e.c());
                f.a(jSONObject, "GUID", com.tencent.tbs.one.impl.a.e.a());
                f.a(jSONObject, "ADRID", com.tencent.tbs.one.impl.a.e.a(context));
                f.a(jSONObject, "UA", com.tencent.tbs.one.impl.a.e.d(context));
                f.a(jSONObject, "UNIQUEID", n.a(context));
                g.a("[%s] Requesting DEPS from %s, post data: %s", str, this.e, jSONObject);
                Statistics.create(Statistics.EVENT_ACTION, 1000).setDEPSLocalVersion(a2).setDEPSComponentLocalVersions(com.tencent.tbs.one.impl.common.f.b(context, this.d)).report();
                com.tencent.tbs.one.impl.d.a aVar = new com.tencent.tbs.one.impl.d.a(context, this.e, "POST", null, jSONObject.toString().getBytes(com.tencent.tbs.one.impl.common.b.b));
                this.i = aVar;
                aVar.f = this;
                aVar.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.e.a.b.2
                    @Override // com.tencent.tbs.one.impl.a.m
                    public final void a(int i2, int i3) {
                        b.this.a(i3);
                    }

                    @Override // com.tencent.tbs.one.impl.a.m
                    public final void a(int i2, String str2, Throwable th) {
                        b.this.a(i2, str2, th);
                        Statistics.create(Statistics.EVENT_ACTION, 1002).setDEPSVersion(a2).report();
                    }
                });
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            packageInfo = null;
        }
        b = com.tencent.tbs.one.impl.a.e.b();
        if (TextUtils.isEmpty(b)) {
            f.a(jSONObject, "PPVN", b);
        } else if (packageInfo != null) {
            f.a(jSONObject, "PPVN", packageInfo.versionName);
        }
        try {
            applicationInfo = packageManager.getApplicationInfo(packageName, 128);
        } catch (Exception e3) {
            g.c("Failed to get application info for %s", packageName, e3);
        }
        if (applicationInfo != null) {
            f.a(jSONObject, "TAPI", Integer.valueOf(applicationInfo.targetSdkVersion));
            if (applicationInfo.metaData != null && (obj = applicationInfo.metaData.get(TbsDownloader.TBS_METADATA)) != null) {
                try {
                    f.a(jSONObject, "META", Integer.toHexString(Integer.parseInt(String.valueOf(obj))));
                } catch (Exception e4) {
                    g.c("Failed to parse meta data %s", obj, e4);
                }
            }
        }
        f.a(jSONObject, "BVR", Build.VERSION.RELEASE);
        f.a(jSONObject, "ABI", com.tencent.tbs.one.impl.a.e.d());
        f.a(jSONObject, "IMEI", com.tencent.tbs.one.impl.a.e.c());
        f.a(jSONObject, "GUID", com.tencent.tbs.one.impl.a.e.a());
        f.a(jSONObject, "ADRID", com.tencent.tbs.one.impl.a.e.a(context));
        f.a(jSONObject, "UA", com.tencent.tbs.one.impl.a.e.d(context));
        f.a(jSONObject, "UNIQUEID", n.a(context));
        g.a("[%s] Requesting DEPS from %s, post data: %s", str, this.e, jSONObject);
        Statistics.create(Statistics.EVENT_ACTION, 1000).setDEPSLocalVersion(a2).setDEPSComponentLocalVersions(com.tencent.tbs.one.impl.common.f.b(context, this.d)).report();
        com.tencent.tbs.one.impl.d.a aVar2 = new com.tencent.tbs.one.impl.d.a(context, this.e, "POST", null, jSONObject.toString().getBytes(com.tencent.tbs.one.impl.common.b.b));
        this.i = aVar2;
        aVar2.f = this;
        aVar2.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.e.a.b.2
            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i2, int i3) {
                b.this.a(i3);
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i2, String str2, Throwable th) {
                b.this.a(i2, str2, th);
                Statistics.create(Statistics.EVENT_ACTION, 1002).setDEPSVersion(a2).report();
            }
        });
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void a(int i, String str, Throwable th) {
        com.tencent.tbs.one.impl.e.f.a(this.h, System.currentTimeMillis());
        super.a(i, str, th);
    }

    @Override // com.tencent.tbs.one.impl.d.a.InterfaceC0049a
    public final void a(int i, Map<String, List<String>> map, InputStream inputStream) {
        int shouldInterceptDEPSResponse;
        Context context = this.c;
        final String str = this.d;
        String str2 = this.e;
        final File file = this.h;
        g.a("[%s] Receiving DEPS response: [%d] %s", str, Integer.valueOf(i), map);
        if (i != 200 || inputStream == null) {
            a(210, "Invalid DEPS response stream, url: " + str2 + ", statusCode: " + i, (Throwable) null);
            return;
        }
        TBSOneRuntimeExtension a = com.tencent.tbs.one.impl.common.a.a(context, str);
        if (a != null && (shouldInterceptDEPSResponse = a.shouldInterceptDEPSResponse(str, null, inputStream, file, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.a.b.3
            @Override // com.tencent.tbs.one.TBSOneCallback
            public final /* synthetic */ void onCompleted(Void r4) {
                g.a("[%s] Finished intercepting DEPS response stream by runtime extension", str);
                b.this.b = 0;
                try {
                    b.this.a((b) e.a(e.a.EXTENSION, d.a(file)));
                } catch (TBSOneException e) {
                    b.this.a(e.getErrorCode(), e.getMessage(), e.getCause());
                }
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onError(int i2, String str3) {
                b bVar = b.this;
                bVar.b = 0;
                bVar.a(i2, str3, (Throwable) null);
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onProgressChanged(int i2, int i3) {
                b.this.a(com.tencent.tbs.one.impl.e.f.a(i3, 50, 100));
            }
        })) != 0) {
            g.a("[%s] Intercepted DEPS response stream by runtime extension", str);
            this.b = shouldInterceptDEPSResponse;
            return;
        }
        try {
            String a2 = com.tencent.tbs.one.impl.a.d.a(inputStream, "utf-8");
            try {
                JSONObject jSONObject = new JSONObject(a2);
                g.a("AutoDEPSInstallationJob onResponseReceived Receiving DEPS data is " + jSONObject, new Object[0]);
                g.a("[%s] Receiving DEPS data %s", str, jSONObject);
                int optInt = jSONObject.optInt("CODE", -1);
                if (optInt != 0) {
                    String optString = jSONObject.optString("MSG");
                    a(213, "Failed to request DEPS, url: " + str2 + ", response code: " + optInt + ", message: " + optString, (Throwable) null);
                    return;
                }
                String optString2 = jSONObject.optString("DEPS");
                try {
                    d a3 = d.a(optString2);
                    com.tencent.tbs.one.impl.a.d.a(optString2, "utf-8", file);
                    Statistics.create(Statistics.EVENT_ACTION, 1001).setDEPSVersion(a3.b).report();
                    e a4 = e.a(e.a.ONLINE, a3);
                    a4.c = jSONObject;
                    TBSOneTiming.category(this.d).end("depsRequest");
                    a((b) a4);
                } catch (TBSOneException e) {
                    a(e.getErrorCode(), e.getMessage(), e.getCause());
                } catch (IOException e2) {
                    a(305, "Failed to save online DEPS to " + file.getAbsolutePath(), e2);
                }
            } catch (JSONException e3) {
                a(212, "Failed to parse DEPS response " + a2 + ", url: " + str2, e3);
            }
        } catch (IOException e4) {
            a(211, "Failed to read DEPS response, url:" + str2, e4);
        }
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        TBSOneRuntimeExtension a;
        super.b();
        com.tencent.tbs.one.impl.d.a aVar = this.i;
        if (aVar != null) {
            aVar.b();
        }
        if (this.b == 0 || (a = com.tencent.tbs.one.impl.common.a.a(this.c, this.d)) == null) {
            return;
        }
        a.cancel(this.b);
    }
}