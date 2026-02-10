package com.tencent.tbs.one.impl.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.tbs.one.TBSOneCallback;
import com.tencent.tbs.one.TBSOneComponent;
import com.tencent.tbs.one.TBSOneConfigurationKeys;
import com.tencent.tbs.one.TBSOneDebugger;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.TBSOneManager;
import com.tencent.tbs.one.TBSOneOnlineService;
import com.tencent.tbs.one.impl.a.k;
import com.tencent.tbs.one.impl.a.m;
import com.tencent.tbs.one.impl.a.o;
import com.tencent.tbs.one.impl.common.Statistics;
import com.tencent.tbs.one.impl.common.d;
import com.tencent.tbs.one.impl.e.e;
import com.vivo.push.util.VivoPushException;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

public final class i extends h {
    public SharedPreferences q;
    g r;
    private final Object s;
    private final Object t;
    private Set<String> u;
    private Set<String> v;
    private boolean w;
    private final Runnable x;
    private com.tencent.tbs.one.impl.b.b y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.tbs.one.impl.e.i$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TBSOneManager.Policy.values().length];
            a = iArr;
            try {
                iArr[TBSOneManager.Policy.BUILTIN_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TBSOneManager.Policy.BUILTIN_ASSETS_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TBSOneManager.Policy.LOCAL_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TBSOneManager.Policy.ONLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TBSOneManager.Policy.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public i(Context context, String str) {
        super(context, str);
        this.s = new Object();
        this.t = new Object();
        this.w = false;
        this.x = new Runnable() { // from class: com.tencent.tbs.one.impl.e.i.1
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                i iVar = i.this;
                String str2 = iVar.b;
                g gVar = iVar.r;
                if (gVar != null) {
                    if (gVar.a != null) {
                        com.tencent.tbs.one.impl.a.g.a("[%s] %s in updating", str2, "Early out for idle task,");
                        i.this.j();
                        return;
                    }
                }
                for (com.tencent.tbs.one.impl.c.b bVar : i.this.f.values()) {
                    if (bVar.d && bVar.i == null) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        com.tencent.tbs.one.impl.a.g.a("[%s] %s in loading component", str2, "Early out for idle task,");
                        i.this.j();
                        return;
                    }
                }
                f.a(i.this.a);
                f.d(i.this.c);
                if (!i.this.i) {
                    com.tencent.tbs.one.impl.a.g.a("[%s] %s disabled", str2, "Early out for auto update,");
                } else if (i.this.b()) {
                    i.this.e();
                } else {
                    com.tencent.tbs.one.impl.a.g.a("[%s] %s not use online service", str2, "Early out for auto update,");
                }
            }
        };
        SharedPreferences sharedPreferences = context.getSharedPreferences(String.format("com.tencent.tbs.one.%s.prefs", str), 4);
        this.q = sharedPreferences;
        if (!sharedPreferences.contains("last_update_time")) {
            k();
        }
        this.u = this.q.getStringSet("disabled_component_names", new HashSet());
        this.v = this.q.getStringSet("disabled_local_components", new HashSet());
        com.tencent.tbs.one.impl.a.g.a("[%s] Disabled components {%s} from preferences", str, TextUtils.join(", ", this.u));
        j();
    }

    private com.tencent.tbs.one.impl.a.b<e<File>> a(TBSOneManager.Policy policy, d.a aVar, final File file, Bundle bundle) {
        final Context context = this.a;
        String str = this.b;
        int i = AnonymousClass6.a[policy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    final String m = m();
                    final String str2 = aVar.d;
                    final int i2 = aVar.c;
                    return new com.tencent.tbs.one.impl.a.b<e<File>>() { // from class: com.tencent.tbs.one.impl.e.i.5
                        /* JADX INFO: Access modifiers changed from: protected */
                        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0076: MOVE  (r5 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:23:0x0076 */
                        @Override // com.tencent.tbs.one.impl.a.b
                        public final void a() {
                            InputStream inputStream;
                            IOException e;
                            Closeable closeable;
                            Closeable closeable2 = null;
                            try {
                                try {
                                    inputStream = com.tencent.tbs.one.impl.a.d.a(context, m, str2);
                                    try {
                                        com.tencent.tbs.one.impl.a.d.a(inputStream, file, (File) null);
                                        com.tencent.tbs.one.impl.a.d.a(inputStream);
                                        try {
                                            File file2 = file;
                                            f.a(file2, file2);
                                            f.a(file, i2);
                                            a((AnonymousClass5) e.a(e.a.LOCAL, file));
                                        } catch (TBSOneException e2) {
                                            a(e2.getErrorCode(), e2.getMessage(), e2.getCause());
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        a(313, "Failed to unzip local component from " + str2 + " to " + file.getAbsolutePath() + ", localRepository: " + m, e);
                                        com.tencent.tbs.one.impl.a.d.a(inputStream);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    closeable2 = closeable;
                                    com.tencent.tbs.one.impl.a.d.a(closeable2);
                                    throw th;
                                }
                            } catch (IOException e4) {
                                inputStream = null;
                                e = e4;
                            } catch (Throwable th2) {
                                th = th2;
                                com.tencent.tbs.one.impl.a.d.a(closeable2);
                                throw th;
                            }
                        }
                    };
                } else if (i != 4) {
                    if (i != 5) {
                        return null;
                    }
                    return new com.tencent.tbs.one.impl.e.a.a(context, str, f(), aVar, file, bundle);
                } else {
                    return new com.tencent.tbs.one.impl.e.d.a(context, str, aVar, file, bundle);
                }
            }
            return new com.tencent.tbs.one.impl.e.b.a.a(context, str, aVar, file, bundle, m());
        }
        return new com.tencent.tbs.one.impl.e.c.a(context, str, aVar, file, bundle, m());
    }

    private void a(e<com.tencent.tbs.one.impl.common.d> eVar, Set<String> set) {
        Object obj = eVar.c;
        if (obj instanceof JSONObject) {
            String str = this.b;
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject optJSONObject = jSONObject.optJSONObject("SWITCH");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (optJSONObject.optInt(next, 0) == 1) {
                        set.add(next);
                        int c = f.c(a(next));
                        SharedPreferences.Editor edit = this.q.edit();
                        edit.putInt(next, c);
                        edit.apply();
                    }
                }
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("RESET");
            if (optJSONObject2 != null) {
                Iterator<String> keys2 = optJSONObject2.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    if (optJSONObject2.optInt(next2, 0) == 1) {
                        File a = a(next2, f.c(a(next2)));
                        if (a.exists()) {
                            f.e(a);
                            com.tencent.tbs.one.impl.a.g.a("[%s] Reset component %s", str, a.getAbsolutePath());
                        } else {
                            com.tencent.tbs.one.impl.a.g.c("[%s] Failed to reset component, %s does not exist", str, a.getAbsolutePath());
                        }
                    }
                }
            }
            if (jSONObject.optInt("ULOG") == 1) {
                Statistics.reportLog();
            }
        }
    }

    private boolean a(File file, TBSOneManager.Policy policy) {
        String str = this.b;
        if (file.exists()) {
            try {
                com.tencent.tbs.one.impl.common.d a = com.tencent.tbs.one.impl.common.d.a(file);
                com.tencent.tbs.one.impl.common.d dVar = null;
                if (policy == TBSOneManager.Policy.BUILTIN_FIRST) {
                    dVar = com.tencent.tbs.one.impl.common.d.a(com.tencent.tbs.one.impl.common.f.c(com.tencent.tbs.one.impl.common.f.a(this.a), str));
                } else if (policy == TBSOneManager.Policy.BUILTIN_ASSETS_ONLY) {
                    try {
                        AssetManager assets = this.a.getAssets();
                        InputStream open = assets.open("webkit/repo/" + str + "/DEPS");
                        if (open == null) {
                            return false;
                        }
                        dVar = com.tencent.tbs.one.impl.common.d.a(open);
                        if (!a.a.equals(dVar.a)) {
                            com.tencent.tbs.one.impl.a.g.a("[%s] Ignoring existing DEPS, builtin DEPS name has changed %s => %s", str, a.a, dVar.a);
                            return true;
                        }
                    } catch (Throwable unused) {
                        return false;
                    }
                }
                if (a.b < dVar.b) {
                    com.tencent.tbs.one.impl.a.g.a("[%s] Ignoring existing DEPS, builtin DEPS version has changed %d => %d", str, Integer.valueOf(a.b), Integer.valueOf(dVar.b));
                    return true;
                }
            } catch (TBSOneException unused2) {
            }
        }
        return false;
    }

    private boolean a(String str, TBSOneCallback tBSOneCallback) {
        if (this.u.contains(str)) {
            if (tBSOneCallback != null) {
                tBSOneCallback.onError(501, "The component has disabled");
                return false;
            }
            return false;
        }
        return true;
    }

    private void i(String str) {
        File d = com.tencent.tbs.one.impl.common.f.d(com.tencent.tbs.one.impl.common.f.a(this.a.getDir("tbs", 0), Process.myPid()), this.b);
        com.tencent.tbs.one.impl.a.d.d(d.getParentFile());
        if (!d.exists()) {
            com.tencent.tbs.one.impl.a.d.a(d);
        }
        HashSet hashSet = new HashSet(Arrays.asList(l()));
        hashSet.add(str);
        SharedPreferences.Editor edit = this.q.edit();
        edit.putStringSet("in_use_component_names", hashSet);
        edit.apply();
    }

    private String m() {
        Object g = g(TBSOneConfigurationKeys.LOCAL_REPOSITORY_PATH);
        return g instanceof String ? (String) g : "/android_asset/";
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final TBSOneManager.Policy a() {
        Object g = g("overridden_policy");
        return g instanceof TBSOneManager.Policy ? (TBSOneManager.Policy) g : g instanceof String ? TBSOneManager.Policy.valueOf(g.toString()) : super.a();
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>> a(Bundle bundle, m<e<com.tencent.tbs.one.impl.common.d>> mVar) {
        boolean z;
        TBSOneManager.Policy a = a();
        if (a == TBSOneManager.Policy.BUILTIN_ONLY) {
            return super.a(bundle, mVar);
        }
        String str = this.b;
        boolean z2 = false;
        com.tencent.tbs.one.impl.a.g.a("[%s] Installing DEPS, policy: %s", str, a);
        File b = com.tencent.tbs.one.impl.common.f.b(this.c);
        if (h()) {
            com.tencent.tbs.one.impl.a.g.a("[%s] Applying the last update", str);
            Context context = this.a;
            f.a(context);
            k i = i();
            if (i != null) {
                k a2 = k.a(com.tencent.tbs.one.impl.common.f.e(b, ".lock"));
                if (a2 != null) {
                    if (h()) {
                        File[] listFiles = com.tencent.tbs.one.impl.common.f.b(context).listFiles();
                        if (listFiles != null) {
                            for (File file : listFiles) {
                                if (!file.getName().equals(String.valueOf(Process.myPid())) && com.tencent.tbs.one.impl.common.f.d(file, str).exists()) {
                                    com.tencent.tbs.one.impl.a.g.a("[%s] The category is being used by process %s", str, file.getName());
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                        if (z) {
                            com.tencent.tbs.one.impl.a.g.a("[%s] %s the category is being used by other processes", str, "Early out for applying the last update,");
                        } else {
                            try {
                                com.tencent.tbs.one.impl.a.d.b(com.tencent.tbs.one.impl.common.f.c(this.c), b);
                            } catch (IOException e) {
                                com.tencent.tbs.one.impl.a.g.c("[%s] Failed to apply the last update", str, e);
                            }
                        }
                    } else {
                        com.tencent.tbs.one.impl.a.g.a("[%s] %s the last update has applied by another process", str, "Early out for applying the last update,");
                    }
                    a2.a();
                } else {
                    com.tencent.tbs.one.impl.a.g.a("[%s] %s the DEPS installation lock is busy", str, "Early out for applying the last update,");
                }
                i.a();
            } else {
                com.tencent.tbs.one.impl.a.g.a("[%s] %s the update lock is busy", str, "Early out for applying the last update,");
            }
        }
        com.tencent.tbs.one.impl.a.g.a("PolicyManagerImpl installDEPS exclusiveJob targetFile is " + b, new Object[0]);
        TBSOneManager.Policy a3 = a();
        com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>> bVar = null;
        Object obj = this.e.get(TBSOneConfigurationKeys.PERMANENT_VERSION);
        int intValue = obj instanceof Integer ? ((Integer) obj).intValue() : -1;
        TBSOneManager.Policy policy = TBSOneManager.Policy.AUTO;
        if (a3 == policy || a3 == (policy = TBSOneManager.Policy.LOCAL_ONLY) || a3 == (policy = TBSOneManager.Policy.ONLINE)) {
            bVar = a(policy, intValue, b, bundle);
        } else if (a3 == TBSOneManager.Policy.BUILTIN_ASSETS_ONLY) {
            z2 = a(b, a3);
            bVar = a(TBSOneManager.Policy.BUILTIN_ASSETS_ONLY, intValue, b, bundle);
        } else if (a3 == TBSOneManager.Policy.BUILTIN_FIRST) {
            z2 = a(b, a3);
            bVar = new com.tencent.tbs.one.impl.a.h(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.BUILTIN_ONLY, intValue, b, bundle), a(TBSOneManager.Policy.AUTO, intValue, b, bundle)});
        } else if (a3 == TBSOneManager.Policy.BUILTIN_ASSETS_FIRST) {
            bVar = new com.tencent.tbs.one.impl.a.h<>(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.BUILTIN_ASSETS_ONLY, intValue, b, bundle), a(TBSOneManager.Policy.AUTO, intValue, b, bundle)});
        } else if (a3 == TBSOneManager.Policy.LOCAL_FIRST) {
            bVar = new com.tencent.tbs.one.impl.a.h<>(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.LOCAL_ONLY, intValue, b, bundle), a(TBSOneManager.Policy.AUTO, intValue, b, bundle)});
        }
        d dVar = new d(z2, bVar, b);
        dVar.a((m) new m<e<com.tencent.tbs.one.impl.common.d>>() { // from class: com.tencent.tbs.one.impl.e.i.3
            @Override // com.tencent.tbs.one.impl.a.m
            public final /* bridge */ /* synthetic */ void a(e<com.tencent.tbs.one.impl.common.d> eVar) {
                i.this.a(eVar, false);
            }
        });
        dVar.a((m) mVar);
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    @Override // com.tencent.tbs.one.impl.e.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.tencent.tbs.one.impl.a.b<e<File>> a(Bundle bundle, d.a aVar, m<e<File>> mVar) {
        com.tencent.tbs.one.impl.a.h a;
        com.tencent.tbs.one.impl.a.h hVar;
        TBSOneManager.Policy a2 = a();
        if (a2 == TBSOneManager.Policy.BUILTIN_ONLY) {
            return super.a(bundle, aVar, mVar);
        }
        com.tencent.tbs.one.impl.a.g.a("[%s] Installing component %s, version: %d, policy: %s", this.b, aVar.a, Integer.valueOf(aVar.c), a2);
        File a3 = a(aVar.a, aVar.c);
        com.tencent.tbs.one.impl.a.d.d(a3.getParentFile());
        TBSOneManager.Policy policy = TBSOneManager.Policy.AUTO;
        if (a2 != policy && a2 != (policy = TBSOneManager.Policy.LOCAL_ONLY) && a2 != (policy = TBSOneManager.Policy.ONLINE)) {
            if (a2 == TBSOneManager.Policy.BUILTIN_FIRST) {
                hVar = new com.tencent.tbs.one.impl.a.h(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.BUILTIN_ONLY, aVar, a3, bundle), a(TBSOneManager.Policy.AUTO, aVar, a3, bundle)});
            } else {
                policy = TBSOneManager.Policy.BUILTIN_ASSETS_ONLY;
                if (a2 != policy) {
                    if (a2 == TBSOneManager.Policy.BUILTIN_ASSETS_FIRST) {
                        hVar = new com.tencent.tbs.one.impl.a.h(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.BUILTIN_ASSETS_ONLY, aVar, a3, bundle), a(TBSOneManager.Policy.AUTO, aVar, a3, bundle)});
                    } else if (a2 != TBSOneManager.Policy.LOCAL_FIRST) {
                        a = null;
                        c cVar = new c(this.a, aVar, a, a3, bundle != null ? bundle.getInt("time_out", VivoPushException.REASON_CODE_ACCESS) : VivoPushException.REASON_CODE_ACCESS);
                        cVar.a((m) mVar);
                        return cVar;
                    } else {
                        hVar = new com.tencent.tbs.one.impl.a.h(new com.tencent.tbs.one.impl.a.b[]{a(TBSOneManager.Policy.LOCAL_ONLY, aVar, a3, bundle), a(TBSOneManager.Policy.AUTO, aVar, a3, bundle)});
                    }
                }
            }
            a = hVar;
            c cVar2 = new c(this.a, aVar, a, a3, bundle != null ? bundle.getInt("time_out", VivoPushException.REASON_CODE_ACCESS) : VivoPushException.REASON_CODE_ACCESS);
            cVar2.a((m) mVar);
            return cVar2;
        }
        a = a(policy, aVar, a3, bundle);
        c cVar22 = new c(this.a, aVar, a, a3, bundle != null ? bundle.getInt("time_out", VivoPushException.REASON_CODE_ACCESS) : VivoPushException.REASON_CODE_ACCESS);
        cVar22.a((m) mVar);
        return cVar22;
    }

    public final com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>> a(TBSOneManager.Policy policy, int i, final File file, Bundle bundle) {
        com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>> bVar;
        final Context context = this.a;
        String str = this.b;
        int i2 = AnonymousClass6.a[policy.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    final String m = m();
                    bVar = new com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>>() { // from class: com.tencent.tbs.one.impl.e.i.4
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.tencent.tbs.one.impl.a.b
                        public final void a() {
                            InputStream inputStream = null;
                            try {
                                try {
                                    inputStream = com.tencent.tbs.one.impl.a.d.a(context, m, "DEPS");
                                    String a = com.tencent.tbs.one.impl.a.d.a(inputStream, "utf-8", file);
                                    com.tencent.tbs.one.impl.common.d a2 = com.tencent.tbs.one.impl.common.d.a(a);
                                    com.tencent.tbs.one.impl.a.d.a(a, "utf-8", file);
                                    com.tencent.tbs.one.impl.a.d.a(inputStream);
                                    a((AnonymousClass4) e.a(e.a.LOCAL, a2));
                                } catch (TBSOneException e) {
                                    a(e.getErrorCode(), e.getMessage(), e.getCause());
                                    com.tencent.tbs.one.impl.a.d.a(inputStream);
                                } catch (IOException e2) {
                                    a(303, "Failed to copy local DEPS from " + m + " to " + file.getAbsolutePath(), e2);
                                    com.tencent.tbs.one.impl.a.d.a(inputStream);
                                }
                            } catch (Throwable th) {
                                com.tencent.tbs.one.impl.a.d.a(inputStream);
                                throw th;
                            }
                        }
                    };
                } else if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return com.tencent.tbs.one.impl.a.a(this, i, file, bundle);
                } else {
                    bVar = new com.tencent.tbs.one.impl.e.d.b(context, str, f(), file);
                }
                return bVar;
            }
            return new com.tencent.tbs.one.impl.e.b.a.b(context, str, file);
        }
        return new com.tencent.tbs.one.impl.e.c.b(context, str, file);
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void a(Bundle bundle, String str, TBSOneCallback<File> tBSOneCallback) {
        if (a(str, (TBSOneCallback) tBSOneCallback)) {
            super.a(bundle, str, tBSOneCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.e.h
    public final void a(e<com.tencent.tbs.one.impl.common.d> eVar) {
        super.a(eVar);
        SharedPreferences.Editor edit = this.q.edit();
        edit.putInt("in_use_deps_version", eVar.b.b);
        edit.apply();
    }

    public final void a(e<com.tencent.tbs.one.impl.common.d> eVar, boolean z) {
        String str;
        if (eVar.a != e.a.ONLINE) {
            return;
        }
        HashSet hashSet = new HashSet();
        a(eVar, hashSet);
        com.tencent.tbs.one.impl.a.g.a("[%s] Disabled components {%s} from server", this.b, TextUtils.join(", ", hashSet));
        SharedPreferences.Editor edit = this.q.edit();
        if (z) {
            this.u = hashSet;
            str = "disabled_component_names";
        } else {
            this.v = hashSet;
            str = "disabled_local_components";
        }
        edit.putStringSet(str, hashSet);
        edit.apply();
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void a(String str, Bundle bundle, TBSOneCallback<TBSOneComponent> tBSOneCallback) {
        i(str);
        super.a(str, bundle, tBSOneCallback);
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void a(String str, Object obj) {
        super.a(str, obj);
        if (str == null) {
            return;
        }
        if (str.equals(TBSOneConfigurationKeys.PERMANENT_VERSION)) {
            a(false);
        }
        if (obj == null) {
            return;
        }
        if (str.equals(TBSOneConfigurationKeys.GUID)) {
            com.tencent.tbs.one.impl.a.e.a(obj == null ? "" : obj.toString());
        }
        if (str.equals(TBSOneConfigurationKeys.PPVN)) {
            com.tencent.tbs.one.impl.a.e.b(obj != null ? obj.toString() : "");
        }
        if (str.equals(TBSOneConfigurationKeys.DISABLE_QUERY_RUNNING_PROCESSES)) {
            com.tencent.tbs.one.impl.a.e.a(com.tencent.tbs.one.impl.a.e.a(obj));
        }
        if (str.equals(TBSOneConfigurationKeys.ENABLE_CONSOLE_LOGGING)) {
            com.tencent.tbs.one.impl.a.g.a(com.tencent.tbs.one.impl.a.e.a(obj));
        }
        if (str.equals(TBSOneConfigurationKeys.NEED_UPDATE_AT_UPGRADE) && (obj instanceof Boolean)) {
            this.k = ((Boolean) obj).booleanValue();
        }
        if (str.equals(TBSOneConfigurationKeys.UPDATE_INTERVAL) && (obj instanceof Long)) {
            this.j = ((Long) obj).longValue();
        }
        if (str.equals(TBSOneConfigurationKeys.IGNORE_UPDATE_FLOW_CONTROL) && (obj instanceof Boolean)) {
            this.l = ((Boolean) obj).booleanValue();
        }
        if (str.equals(TBSOneConfigurationKeys.IGNORE_UPDATE_WIFI_NETWORK) && (obj instanceof Boolean)) {
            this.m = ((Boolean) obj).booleanValue();
        }
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            j();
        }
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void b(String str, Bundle bundle, TBSOneCallback<File> tBSOneCallback) {
        i(str);
        if (a(str, (TBSOneCallback) tBSOneCallback)) {
            super.b(str, bundle, tBSOneCallback);
        }
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final boolean b(String str) {
        File[] listFiles;
        File a = a(str);
        if (a.exists() && (listFiles = a.listFiles()) != null) {
            File b = com.tencent.tbs.one.impl.common.f.b(this.c);
            if (b.exists()) {
                try {
                    d.a b2 = com.tencent.tbs.one.impl.common.d.a(b).b(str);
                    if (b2 == null) {
                        return false;
                    }
                    String[] strArr = b2.f;
                    if (strArr != null) {
                        for (String str2 : strArr) {
                            if (!b(str2)) {
                                return false;
                            }
                        }
                    }
                    for (File file : listFiles) {
                        if (file.isDirectory() && f.g(file)) {
                            return true;
                        }
                    }
                    return false;
                } catch (TBSOneException e) {
                    com.tencent.tbs.one.impl.a.g.c("[%s] Failed to parse DEPS file %s", this.b, b.getAbsolutePath(), e);
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final TBSOneOnlineService c() {
        g gVar;
        if (b()) {
            synchronized (this.s) {
                if (this.r == null) {
                    this.r = new g(this);
                }
                gVar = this.r;
            }
            return gVar;
        }
        return null;
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final int[] c(String str) {
        File[] listFiles;
        int i;
        File a = a(str);
        if (!a.exists() || (listFiles = a.listFiles()) == null) {
            return new int[0];
        }
        int[] iArr = new int[listFiles.length];
        int i2 = 0;
        for (File file : listFiles) {
            if (file.isDirectory() && f.g(file)) {
                try {
                    i = i2 + 1;
                } catch (Exception unused) {
                }
                try {
                    iArr[i2] = Integer.parseInt(file.getName());
                    i2 = i;
                } catch (Exception unused2) {
                    i2 = i;
                    com.tencent.tbs.one.impl.a.g.c("[%s] Failed to parse installed version from path %s", this.b, file.getAbsolutePath());
                }
            }
        }
        return Arrays.copyOfRange(iArr, 0, i2);
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final TBSOneDebugger d() {
        com.tencent.tbs.one.impl.b.b bVar;
        synchronized (this.t) {
            if (this.y == null) {
                this.y = new com.tencent.tbs.one.impl.b.b(this.b);
            }
            bVar = this.y;
        }
        return bVar;
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final void e() {
        if (this.w) {
            return;
        }
        this.w = true;
        TBSOneOnlineService c = c();
        if (c == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (this.l) {
            bundle.putBoolean(TBSOneConfigurationKeys.IGNORE_FLOW_CONTROL_SUGGESTION, true);
        }
        if (this.m) {
            bundle.putBoolean(TBSOneConfigurationKeys.IGNORE_WIFI_STATE, true);
        }
        c.update(bundle, new TBSOneCallback<Void>() { // from class: com.tencent.tbs.one.impl.e.i.2
            @Override // com.tencent.tbs.one.TBSOneCallback
            public final /* synthetic */ void onCompleted(Void r1) {
                i.this.k();
            }

            @Override // com.tencent.tbs.one.TBSOneCallback
            public final void onError(int i, String str) {
            }
        });
    }

    public final String f() {
        Object g = g(TBSOneConfigurationKeys.ONLINE_SERVICE_URL);
        return g instanceof String ? (String) g : "https://tbsone.imtt.qq.com";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File g() {
        return new File(this.c, "incomplete-update");
    }

    public final boolean h() {
        boolean exists = com.tencent.tbs.one.impl.common.f.c(this.c).exists();
        boolean z = !g().exists();
        com.tencent.tbs.one.impl.a.g.a("[%s] Checking update availability, exists: %b, complete: %b", this.b, Boolean.valueOf(exists), Boolean.valueOf(z));
        return exists && z;
    }

    @Override // com.tencent.tbs.one.impl.e.h
    public final boolean h(String str) {
        return str == null || this.q.getInt(str, -1) == f.c(a(str));
    }

    public final k i() {
        return k.a(com.tencent.tbs.one.impl.common.f.e(com.tencent.tbs.one.impl.common.f.c(this.c), ".lock"));
    }

    final void j() {
        Handler a = o.a();
        a.removeCallbacks(this.x);
        a.postDelayed(this.x, 10000L);
    }

    final void k() {
        SharedPreferences.Editor edit = this.q.edit();
        edit.putLong("last_update_time", System.currentTimeMillis());
        edit.apply();
    }

    public final String[] l() {
        return (String[]) this.q.getStringSet("in_use_component_names", new HashSet()).toArray(new String[0]);
    }
}