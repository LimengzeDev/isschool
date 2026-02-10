package com.tencent.tbs.one.impl.e.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.neutral.netsdk.HCNetSDK;
import com.tencent.tbs.one.TBSOneCallback;
import com.tencent.tbs.one.TBSOneConfigurationKeys;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.TBSOneManager;
import com.tencent.tbs.one.TBSOneTiming;
import com.tencent.tbs.one.impl.a.f;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.l;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.a.o;
import com.tencent.tbs.one.impl.common.Statistics;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.d.a;
import com.tencent.tbs.one.impl.e.e;
import com.tencent.tbs.one.optional.TBSOneRuntimeExtension;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class a extends com.tencent.tbs.one.impl.a.b<e<File>> {
    final Context b;
    final String c;
    final String d;
    final String e;
    final int f;
    final File g;
    com.tencent.tbs.one.impl.d.a h;
    int i;
    JSONObject j;
    int k;
    String l;
    long m = -1;
    private final Bundle n;
    private final d.a o;

    public a(Context context, String str, String str2, d.a aVar, File file, Bundle bundle) {
        this.b = context;
        this.c = str;
        String str3 = aVar.d;
        this.d = TextUtils.isEmpty(str3) ? str2 : str3;
        this.e = aVar.a;
        this.f = aVar.c;
        this.g = file;
        this.n = bundle;
        this.o = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ab, code lost:
        if (r14 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ void a(a aVar, Context context, String str, String str2, final int i, String str3, final int i2) {
        PackageInfo packageInfo;
        boolean z;
        boolean z2;
        TBSOneTiming.category(aVar.c).component(aVar.e).start("requestInfo");
        JSONObject jSONObject = new JSONObject();
        int i3 = 1;
        f.a(jSONObject, "PROTV", 1);
        f.a(jSONObject, "FUNC", 1);
        f.a(jSONObject, "ABI", com.tencent.tbs.one.impl.a.e.d());
        f.a(jSONObject, "NAME", str2);
        f.a(jSONObject, "REQV", Integer.valueOf(i));
        f.a(jSONObject, "LOCV", Integer.valueOf(i2));
        String packageName = context.getPackageName();
        f.a(jSONObject, "PN", packageName);
        String b = com.tencent.tbs.one.impl.a.e.b();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e) {
            g.c("Failed to get package info for %s", packageName, e);
            packageInfo = null;
        }
        if (!TextUtils.isEmpty(b)) {
            f.a(jSONObject, "PPVN", b);
        } else if (packageInfo != null) {
            f.a(jSONObject, "PPVN", packageInfo.versionName);
        }
        Bundle bundle = aVar.n;
        if (bundle != null) {
            z = bundle.getBoolean(TBSOneConfigurationKeys.IGNORE_FLOW_CONTROL, false);
            z2 = aVar.n.getBoolean(TBSOneConfigurationKeys.IGNORE_FLOW_CONTROL_SUGGESTION, false);
        } else {
            z = false;
            z2 = false;
        }
        if (z) {
            i3 = 2;
        }
        f.a(jSONObject, "FORCE", i3);
        g.a("AutoComponentInstallationJob requestInformation  " + str + " " + str2 + " " + str3 + " " + jSONObject, new Object[0]);
        g.a("[%s] {%s} Requesting component info from %s, post data: %s", str, str2, str3, jSONObject);
        com.tencent.tbs.one.impl.d.a aVar2 = new com.tencent.tbs.one.impl.d.a(context, str3, "POST", null, jSONObject.toString().getBytes(com.tencent.tbs.one.impl.common.b.b));
        aVar.h = aVar2;
        aVar2.f = new a.InterfaceC0049a() { // from class: com.tencent.tbs.one.impl.e.a.a.3
            @Override // com.tencent.tbs.one.impl.d.a.InterfaceC0049a
            public final void a(int i4, Map<String, List<String>> map, InputStream inputStream) {
                final a aVar3 = a.this;
                final int i5 = i2;
                Context context2 = aVar3.b;
                String str4 = aVar3.c;
                String str5 = aVar3.d;
                String str6 = aVar3.e;
                g.a("[%s] {%s} Receiving component information response: [%d] %s", str4, str6, Integer.valueOf(i4), map);
                if (i4 != 200 || inputStream == null) {
                    aVar3.a(216, "Invalid component information stream, url: " + str5 + ", statusCode: " + i4, null);
                    return;
                }
                try {
                    String a = com.tencent.tbs.one.impl.a.d.a(inputStream, "utf-8");
                    try {
                        JSONObject jSONObject2 = new JSONObject(a);
                        g.a("[%s] {%s} Receiving component information data %s", str4, str6, jSONObject2);
                        int optInt = jSONObject2.optInt("CODE", -1);
                        if (optInt != 0) {
                            String optString = jSONObject2.optString("MSG");
                            aVar3.a(219, "Failed to request component " + str6 + " information, url: " + str5 + ", response code: " + optInt + ", message: " + optString, null);
                            return;
                        }
                        int optInt2 = jSONObject2.optInt("TYPE");
                        if (optInt2 == 1) {
                            String str7 = aVar3.c;
                            if (aVar3.d()) {
                                File c = com.tencent.tbs.one.impl.common.f.c(com.tencent.tbs.one.impl.common.f.a(context2.getDir("tbs", 0), str7));
                                Bundle bundle2 = new Bundle();
                                try {
                                    bundle2.putSerializable("deps", d.a(c));
                                    TBSOneManager.getInstance(context2, str7).loadComponentAsync("extension", bundle2, null);
                                } catch (TBSOneException unused) {
                                }
                            } else {
                                TBSOneManager.getInstance(context2, str7).loadComponentAsync("extension", null);
                            }
                        }
                        aVar3.k = optInt2;
                        aVar3.l = jSONObject2.optString("MD5");
                        aVar3.m = jSONObject2.optLong("BYTE");
                        aVar3.j = jSONObject2;
                        final String optString2 = jSONObject2.optString("URL");
                        TBSOneTiming.category(aVar3.c).component(aVar3.e).end("requestInfo");
                        TBSOneTiming.category(aVar3.c).component(aVar3.e).start("downloadAndUnzip");
                        g.a("[%s] {%s} Downloading component from %s", aVar3.c, aVar3.e, optString2);
                        Statistics.create(Statistics.EVENT_ACTION, aVar3.d() ? 1015 : HCNetSDK.NET_DVR_SET_RECORDCFG_V30).setComponentName(aVar3.e).setComponentVersion(aVar3.f).setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(aVar3.b, aVar3.c, aVar3.e)).setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar3.b, aVar3.c)).report();
                        aVar3.h = new com.tencent.tbs.one.impl.d.a(aVar3.b, optString2);
                        if (!aVar3.c()) {
                            aVar3.h.g = true;
                        }
                        aVar3.h.f = new a.InterfaceC0049a() { // from class: com.tencent.tbs.one.impl.e.a.a.5
                            @Override // com.tencent.tbs.one.impl.d.a.InterfaceC0049a
                            public final void a(int i6, Map<String, List<String>> map2, InputStream inputStream2) {
                                String str8;
                                File file;
                                int i7;
                                int i8;
                                int i9;
                                final a aVar4 = a.this;
                                String str9 = optString2;
                                int i10 = i5;
                                final Context context3 = aVar4.b;
                                final String str10 = aVar4.c;
                                final String str11 = aVar4.e;
                                final int i11 = aVar4.f;
                                final File file2 = aVar4.g;
                                g.a("[%s] {%s} Receiving component download response: [%d] %s", str10, str11, Integer.valueOf(i6), map2);
                                if (i6 != 200 || inputStream2 == null) {
                                    aVar4.a(220, "Invalid component download stream, url: " + str9 + ", statusCode: " + i6, null);
                                    return;
                                }
                                g.a("AutoComponentInstallationJob onDownloadResponseReceived mType  " + aVar4.k, new Object[0]);
                                if (aVar4.k == 1) {
                                    g.a("[%s] {%s} Asking runtime extension to intercept download stream", str10, str11);
                                    try {
                                        TBSOneRuntimeExtension a2 = com.tencent.tbs.one.impl.common.a.a(context3, str10, aVar4.d());
                                        HashMap hashMap = new HashMap();
                                        hashMap.put("localVersion", Integer.valueOf(i10));
                                        hashMap.put("localVersionDirectory", new File(com.tencent.tbs.one.impl.common.f.b(com.tencent.tbs.one.impl.common.f.a(context3.getDir("tbs", 0), str10), str11), String.valueOf(i10)).getAbsolutePath());
                                        hashMap.put("controlMessage", aVar4.j);
                                        str8 = "tbs";
                                        i9 = 0;
                                        file = file2;
                                        i7 = i11;
                                        int shouldInterceptComponentResponse = a2.shouldInterceptComponentResponse(str10, str11, i7, hashMap, inputStream2, file, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.a.a.7
                                            @Override // com.tencent.tbs.one.TBSOneCallback
                                            public final /* synthetic */ void onCompleted(Void r4) {
                                                g.a("[%s] {%s} Finished intercepting component download stream by runtime extension", str10, str11);
                                                a.this.i = 0;
                                                TBSOneTiming.category(str10).end("patch");
                                                Statistics.Builder componentVersion = Statistics.create(Statistics.EVENT_ACTION, 1019).setComponentName(a.this.e).setComponentVersion(a.this.f);
                                                a aVar5 = a.this;
                                                Statistics.Builder componentLocalVersion = componentVersion.setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(aVar5.b, aVar5.c, aVar5.e));
                                                a aVar6 = a.this;
                                                componentLocalVersion.setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar6.b, aVar6.c)).report();
                                                a.this.a((a) e.a(e.a.EXTENSION, file2));
                                            }

                                            @Override // com.tencent.tbs.one.TBSOneCallback
                                            public final void onError(int i12, String str12) {
                                                g.a("[%s] {%s} Failed to intercept component download stream by runtime extension: [%d] %s", str10, str11, Integer.valueOf(i12), str12);
                                                a aVar5 = a.this;
                                                aVar5.i = 0;
                                                a.a(aVar5, context3, str10, str11, i11, aVar5.d, -1);
                                            }

                                            @Override // com.tencent.tbs.one.TBSOneCallback
                                            public final void onProgressChanged(int i12, int i13) {
                                                a.this.a(com.tencent.tbs.one.impl.e.f.a(i13, 70, 100));
                                            }
                                        });
                                        if (shouldInterceptComponentResponse != 0) {
                                            g.a("[%s] {%s} Intercepted component download stream by runtime extension", str10, str11);
                                            aVar4.i = shouldInterceptComponentResponse;
                                            TBSOneTiming.category(str10).start("patch");
                                            return;
                                        }
                                        i8 = 1;
                                    } catch (TBSOneException e2) {
                                        aVar4.a(e2.getErrorCode(), e2.getMessage(), e2.getCause());
                                        return;
                                    }
                                } else {
                                    str8 = "tbs";
                                    file = file2;
                                    i7 = i11;
                                    i8 = 1;
                                    i9 = 0;
                                }
                                try {
                                    com.tencent.tbs.one.impl.e.f.a(inputStream2, aVar4.l, aVar4.m, file, null, new l.a() { // from class: com.tencent.tbs.one.impl.e.a.a.8
                                        @Override // com.tencent.tbs.one.impl.a.l.a
                                        public final void a(int i12) {
                                            a.this.a(i12);
                                        }

                                        @Override // com.tencent.tbs.one.impl.a.l.a
                                        public final boolean a() {
                                            return !a.this.a;
                                        }
                                    });
                                    TBSOneTiming.category(aVar4.c).component(aVar4.e).end("downloadAndUnzip");
                                    TBSOneTiming.category(aVar4.c).component(aVar4.e).start("install");
                                    com.tencent.tbs.one.impl.e.f.a(file, file);
                                    com.tencent.tbs.one.impl.e.f.a(file, i7, aVar4.d());
                                    com.tencent.tbs.one.impl.e.f.a(aVar4.b.getDir(str8, i9));
                                    com.tencent.tbs.one.impl.e.f.b(file);
                                    TBSOneTiming.category(aVar4.c).component(aVar4.e).end("install");
                                    Statistics.create(Statistics.EVENT_ACTION, 1018).setComponentName(aVar4.e).setComponentVersion(aVar4.f).setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(aVar4.b, aVar4.c, aVar4.e)).setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar4.b, aVar4.c)).report();
                                } catch (TBSOneException e3) {
                                    aVar4.a(e3.getErrorCode(), e3.getMessage(), e3.getCause());
                                    return;
                                } catch (Exception e4) {
                                    Object[] objArr = new Object[i8];
                                    objArr[i9] = Log.getStackTraceString(e4);
                                    g.c("null pointer occured,e=%s", objArr);
                                }
                                e a3 = e.a(e.a.ONLINE, file);
                                a3.c = aVar4.j;
                                aVar4.a((a) a3);
                            }
                        };
                        aVar3.h.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.e.a.a.6
                            @Override // com.tencent.tbs.one.impl.a.m
                            public final void a(int i6, int i7) {
                                g.a("AutoComponentInstallationJob download onProgressChanged  " + i7, new Object[0]);
                                a.this.a(com.tencent.tbs.one.impl.e.f.a(i7, 40, 100));
                            }

                            @Override // com.tencent.tbs.one.impl.a.m
                            public final void a(int i6, String str8, Throwable th) {
                                a.this.a(i6, str8, th);
                                Statistics.Builder componentVersion = Statistics.create(Statistics.EVENT_ACTION, HCNetSDK.NET_DVR_GET_USERCFG_V30).setComponentName(a.this.e).setComponentVersion(a.this.f);
                                a aVar4 = a.this;
                                Statistics.Builder componentLocalVersion = componentVersion.setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(aVar4.b, aVar4.c, aVar4.e));
                                a aVar5 = a.this;
                                componentLocalVersion.setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar5.b, aVar5.c)).report();
                            }
                        });
                    } catch (JSONException e2) {
                        aVar3.a(218, "Failed to parse component " + str6 + " information " + a + ", url: " + str5, e2);
                    }
                } catch (IOException e3) {
                    aVar3.a(217, "Failed to read component " + str6 + " information, url: " + str5, e3);
                }
            }
        };
        aVar.h.a((m) new m<Integer>() { // from class: com.tencent.tbs.one.impl.e.a.a.4
            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i4, int i5) {
                a.this.a(com.tencent.tbs.one.impl.e.f.a(i5, 0, 40));
            }

            @Override // com.tencent.tbs.one.impl.a.m
            public final void a(int i4, String str4, Throwable th) {
                a.this.a(i4, str4, th);
                Statistics.Builder componentLocalVersion = a.this.d() ? Statistics.create(Statistics.EVENT_ACTION, 1016).setComponentName(a.this.e).setComponentVersion(i).setComponentLocalVersion(i2) : Statistics.create(Statistics.EVENT_ACTION, HCNetSDK.NET_DVR_GET_USERCFG_V30).setComponentName(a.this.e).setComponentLocalVersion(i2).setComponentVersion(i);
                a aVar3 = a.this;
                componentLocalVersion.setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar3.b, aVar3.c)).report();
            }
        });
        if (z) {
            Statistics.create(Statistics.EVENT_ERROR, 223).setComponentName(str2).setComponentVersion(i).report();
        } else if (z2) {
            Statistics.create(Statistics.EVENT_ERROR, 222).setComponentName(str2).setComponentVersion(i).report();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        int shouldOverrideInstallationJob;
        final Context context = this.b;
        final String str = this.c;
        final String str2 = this.e;
        final int i = this.f;
        final File file = this.g;
        TBSOneRuntimeExtension a = com.tencent.tbs.one.impl.common.a.a(context, str);
        if (a != null && (shouldOverrideInstallationJob = a.shouldOverrideInstallationJob(str, str2, i, null, file, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.a.a.1
            @Override // com.tencent.tbs.one.TBSOneCallback
            public final /* synthetic */ void onCompleted(Void r4) {
                g.a("[%s] {%s} Finished intercepting component installation job by runtime extension", str, str2);
                a aVar = a.this;
                aVar.i = 0;
                aVar.a((a) e.a(e.a.EXTENSION, file));
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onError(int i2, String str3) {
                a aVar = a.this;
                aVar.i = 0;
                aVar.a(i2, str3, null);
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onProgressChanged(int i2, int i3) {
                a.this.a(i3);
            }
        })) != 0) {
            g.a("[%s] {%s} Intercepted component installation job by runtime extension", str, str2);
            this.i = shouldOverrideInstallationJob;
            return;
        }
        if (file.exists()) {
            com.tencent.tbs.one.impl.a.d.a(file, false);
        }
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.e.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                if (!a.this.c() && !com.tencent.tbs.one.impl.a.e.f(context)) {
                    a.super.a(201, "current network is unavialable,no need sendrequest to server", null);
                    return;
                }
                Statistics.Builder componentVersion = Statistics.create(Statistics.EVENT_ACTION, a.this.d() ? 1013 : 1003).setComponentName(a.this.e).setComponentVersion(a.this.f);
                a aVar = a.this;
                Statistics.Builder componentLocalVersion = componentVersion.setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(aVar.b, aVar.c, aVar.e));
                a aVar2 = a.this;
                componentLocalVersion.setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(aVar2.b, aVar2.c)).report();
                int c = com.tencent.tbs.one.impl.e.f.c(com.tencent.tbs.one.impl.common.f.b(com.tencent.tbs.one.impl.common.f.a(context.getDir("tbs", 0), str), str2));
                a aVar3 = a.this;
                a.a(aVar3, context, str, str2, i, aVar3.d, c);
            }
        });
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void a(int i, String str, Throwable th) {
        d.a aVar = this.o;
        String str2 = aVar == null ? "" : aVar.a;
        d.a aVar2 = this.o;
        int i2 = aVar2 == null ? -1 : aVar2.c;
        boolean z = i == 219;
        Statistics.create(Statistics.EVENT_ACTION, d() ? z ? 1017 : 1014 : z ? HCNetSDK.NET_DVR_SET_USERCFG_V30 : 1004).setComponentName(str2).setComponentVersion(i2).setComponentLocalVersion(com.tencent.tbs.one.impl.common.f.a(this.b, this.c, this.e)).setDEPSVersion(com.tencent.tbs.one.impl.common.f.a(this.b, this.c)).report();
        com.tencent.tbs.one.impl.e.f.a(this.g, System.currentTimeMillis());
        super.a(i, str, th);
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        TBSOneRuntimeExtension a;
        super.b();
        com.tencent.tbs.one.impl.d.a aVar = this.h;
        if (aVar != null) {
            aVar.b();
        }
        if (this.i == 0 || (a = com.tencent.tbs.one.impl.common.a.a(this.b, this.c)) == null) {
            return;
        }
        a.cancel(this.i);
    }

    final boolean c() {
        Bundle bundle = this.n;
        if (bundle != null) {
            return bundle.getBoolean(TBSOneConfigurationKeys.IGNORE_WIFI_STATE, false);
        }
        return false;
    }

    final boolean d() {
        Bundle bundle = this.n;
        return bundle != null && bundle.getInt("info_from", -1) == 1;
    }
}