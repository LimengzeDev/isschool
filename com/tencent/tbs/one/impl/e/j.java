package com.tencent.tbs.one.impl.e;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tbs.one.TBSOneException;
import com.tencent.tbs.one.TBSOneManager;
import com.tencent.tbs.one.impl.common.d;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class j extends com.tencent.tbs.one.impl.a.b<Void> {
    i b;
    Bundle c;
    private boolean d;
    private Map<String, com.tencent.tbs.one.impl.a.b> e = new ConcurrentHashMap();

    public j(i iVar, Bundle bundle) {
        this.b = iVar;
        this.c = bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle, com.tencent.tbs.one.impl.common.d dVar) {
        String[] strArr;
        int i;
        final String str = this.b.b;
        this.e.remove("DEPS");
        if (dVar.b <= this.b.q.getInt("in_use_deps_version", -1)) {
            a(506, "Failed to request more recent DEPS", (Throwable) null);
            return;
        }
        String[] l = this.b.l();
        if (l == null || l.length <= 0) {
            a(507, "No in-use components", (Throwable) null);
            return;
        }
        int length = l.length;
        char c = 0;
        Bundle bundle2 = bundle;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            final String str2 = l[i3];
            d.a b = dVar.b(str2);
            if (b == null) {
                Object[] objArr = new Object[1];
                objArr[c] = str2;
                com.tencent.tbs.one.impl.a.g.b("The component %s is no longer valid", objArr);
                strArr = l;
                i = length;
            } else {
                int i4 = i2 + 1;
                final String str3 = b.a;
                final int i5 = b.c;
                Object[] objArr2 = new Object[3];
                objArr2[c] = str;
                objArr2[1] = str3;
                objArr2[2] = Integer.valueOf(i5);
                com.tencent.tbs.one.impl.a.g.a("[%s] Updating component %s#%d", objArr2);
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                Bundle bundle3 = bundle2;
                bundle3.putInt("info_from", 1);
                strArr = l;
                i = length;
                this.e.put(str3, this.b.a(bundle3, b, new com.tencent.tbs.one.impl.common.c<e<File>>() { // from class: com.tencent.tbs.one.impl.e.j.2
                    @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                    public final void a(int i6, String str4, Throwable th) {
                        if (i6 == 322) {
                            i iVar = j.this.b;
                            String str5 = str2;
                            com.tencent.tbs.one.impl.a.g.c("deleteInUseComponentNames", str5);
                            HashSet hashSet = new HashSet(Arrays.asList(iVar.l()));
                            hashSet.remove(str5);
                            SharedPreferences.Editor edit = iVar.q.edit();
                            edit.putStringSet("in_use_component_names", hashSet);
                            edit.apply();
                        }
                        com.tencent.tbs.one.impl.a.g.c("[%s] Failed to update component %s#%d, error: [%d] %s", str, str3, Integer.valueOf(i5), Integer.valueOf(i6), str4, th);
                        j jVar = j.this;
                        jVar.a(i6, "Failed to update component " + str3 + ", error: " + str4, th);
                    }

                    @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                    public final /* synthetic */ void a(Object obj) {
                        e eVar = (e) obj;
                        com.tencent.tbs.one.impl.a.g.a("[%s] Finished updating component at %s from %s", str, ((File) eVar.b).getAbsolutePath(), eVar.a);
                        j.a(j.this, str3);
                    }
                }));
                String[] strArr2 = b.f;
                if (strArr2 != null) {
                    for (final String str4 : strArr2) {
                        this.e.put(str4, this.b.a(bundle3, dVar.b(str4), new com.tencent.tbs.one.impl.common.c<e<File>>() { // from class: com.tencent.tbs.one.impl.e.j.3
                            @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                            public final void a(int i6, String str5, Throwable th) {
                                com.tencent.tbs.one.impl.a.g.c("[%s] Failed to update component %s#%d, error: [%d] %s", str, str4, Integer.valueOf(i5), Integer.valueOf(i6), str5, th);
                                j jVar = j.this;
                                jVar.a(i6, "Failed to update component " + str4 + ", error: " + str5, th);
                            }

                            @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                            public final /* synthetic */ void a(Object obj) {
                                e eVar = (e) obj;
                                com.tencent.tbs.one.impl.a.g.a("[%s] Finished updating component at %s from %s", str, ((File) eVar.b).getAbsolutePath(), eVar.a);
                                j.a(j.this, str4);
                            }
                        }));
                    }
                }
                bundle2 = bundle3;
                i2 = i4;
            }
            i3++;
            l = strArr;
            length = i;
            c = 0;
        }
        if (i2 <= 0) {
            a(508, "No valid components", (Throwable) null);
        }
    }

    static /* synthetic */ void a(j jVar, String str) {
        jVar.e.remove(str);
        if (jVar.d || jVar.e.size() > 0) {
            return;
        }
        com.tencent.tbs.one.impl.a.g.a("[%s] Finished updating", jVar.b.b);
        jVar.a((j) null);
    }

    private void c() {
        for (com.tencent.tbs.one.impl.a.b bVar : this.e.values()) {
            bVar.b();
        }
        this.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    @Override // com.tencent.tbs.one.impl.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        com.tencent.tbs.one.impl.a.g.a("[%s] Requesting the latest DEPS", this.b.b);
        final i iVar = this.b;
        final String str = iVar.b;
        File c = com.tencent.tbs.one.impl.common.f.c(iVar.c);
        if (c.exists()) {
            long j = this.b.q.getLong("last_update_time", 0L);
            long currentTimeMillis = System.currentTimeMillis();
            i iVar2 = this.b;
            String string = iVar2.q.getString("last_version_name", "");
            String c2 = com.tencent.tbs.one.impl.a.e.c(iVar2.a);
            iVar2.q.edit().putString("last_version_name", c2).apply();
            boolean z2 = (TextUtils.isEmpty(string) || string.equals(c2)) ? false : true;
            if (currentTimeMillis - j < this.b.j && !z2) {
                com.tencent.tbs.one.impl.a.g.a("[%s] the interval is not reached, last update time: %s,is new version: false", this.b.b, com.tencent.tbs.one.impl.a.e.a(j));
                z = false;
                if (!z) {
                    if (c.exists()) {
                        com.tencent.tbs.one.impl.a.d.b(c);
                    }
                    com.tencent.tbs.one.impl.a.b<e<com.tencent.tbs.one.impl.common.d>> a = iVar.a(TBSOneManager.Policy.AUTO, -1, c, this.c);
                    a.a(new com.tencent.tbs.one.impl.common.c<e<com.tencent.tbs.one.impl.common.d>>() { // from class: com.tencent.tbs.one.impl.e.j.1
                        @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                        public final void a(int i, String str2, Throwable th) {
                            com.tencent.tbs.one.impl.a.g.c("[%s] Failed to request the latest DEPS, error: [%d] %s", str, Integer.valueOf(i), str2, th);
                            j.this.a(i, str2, th);
                        }

                        @Override // com.tencent.tbs.one.impl.common.c, com.tencent.tbs.one.impl.a.m
                        public final /* synthetic */ void a(Object obj) {
                            e<com.tencent.tbs.one.impl.common.d> eVar = (e) obj;
                            com.tencent.tbs.one.impl.a.g.a("[%s] Finished Requesting the latest DEPS#%d from %s", str, Integer.valueOf(eVar.b.b), eVar.a);
                            iVar.a(eVar, true);
                            j jVar = j.this;
                            jVar.a(jVar.c, eVar.b);
                        }
                    });
                    this.e.put("DEPS", a);
                    return;
                }
                com.tencent.tbs.one.impl.common.d dVar = null;
                if (!c.exists()) {
                    com.tencent.tbs.one.impl.a.g.a("[%s] last File %s is not exist,no need download component", str, c.getAbsolutePath());
                    return;
                }
                try {
                    dVar = com.tencent.tbs.one.impl.common.d.a(c);
                } catch (TBSOneException e) {
                    a(321, "parse file " + c.getAbsolutePath() + " failed", e);
                }
                if (dVar != null) {
                    a(this.c, dVar);
                    return;
                }
                return;
            }
        } else {
            com.tencent.tbs.one.impl.a.g.a("[%s] latest file is not exist,request DEPS from server", this.b.b);
        }
        z = true;
        if (!z) {
        }
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void a(int i, String str, Throwable th) {
        com.tencent.tbs.one.impl.a.g.b("Failed to update, error: [%d] %s", Integer.valueOf(i), str);
        this.d = true;
        c();
        File c = com.tencent.tbs.one.impl.common.f.c(this.b.c);
        if (c.exists()) {
            com.tencent.tbs.one.impl.a.d.b(c);
        }
        super.a(i, str, th);
    }

    @Override // com.tencent.tbs.one.impl.a.b
    public final void b() {
        super.b();
        c();
    }
}