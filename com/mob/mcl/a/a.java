package com.mob.mcl.a;

import android.content.Context;
import android.os.Bundle;
import com.mob.MobSDK;
import com.mob.apc.b;
import com.mob.mcl.MobMCL;
import com.mob.mcl.c.h;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.network.StringPart;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class a {
    private static volatile a a;
    private volatile Set<String> b;
    private String c;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    private a() {
    }

    public void a(Context context, b.InterfaceC0000b interfaceC0000b) {
        this.c = MobMCL.SDK_TAG;
        com.mob.apc.b.a(context);
        boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
        a2.b("init apc, main p: " + isInMainProcess);
        if (isInMainProcess) {
            com.mob.apc.b.a(this.c, interfaceC0000b);
        }
    }

    public boolean b() {
        return this.b != null && this.b.size() > 0;
    }

    public void a(final e<Void> eVar) {
        if (!h.b().j) {
            if (eVar != null) {
                eVar.a(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        boolean isInMainProcess = DH.SyncMtd.isInMainProcess();
        com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
        a2.b("qy tp svc, main p: " + isInMainProcess);
        if (!isInMainProcess) {
            arrayList.add(MobSDK.getContext().getPackageName());
        }
        com.mob.apc.b.a(new e<List<String>>() { // from class: com.mob.mcl.a.a.1
            @Override // com.mob.tools.utils.e
            public void a(List<String> list) {
                arrayList.addAll(list);
                com.mob.mcl.d.b a3 = com.mob.mcl.d.b.a();
                a3.b("qy : " + arrayList.toString());
                a.this.b = new LinkedHashSet();
                for (String str : arrayList) {
                    com.mob.apc.a aVar = new com.mob.apc.a();
                    aVar.a = 1;
                    try {
                        com.mob.mcl.d.b a4 = com.mob.mcl.d.b.a();
                        a4.b("sd apc mg : " + aVar.toString() + " to ->" + str);
                        com.mob.apc.a a5 = com.mob.apc.b.a(1, str, a.this.c, aVar, 5000L);
                        if (a5 != null && a5.e != null && a5.a == 1 && a5.e.getBoolean("isTcpAvailable")) {
                            a.this.b.add(str);
                        }
                    } catch (Throwable th) {
                        com.mob.mcl.d.b a6 = com.mob.mcl.d.b.a();
                        a6.b("query tcp exp : " + th.getMessage());
                    }
                }
                com.mob.mcl.d.b a7 = com.mob.mcl.d.b.a();
                a7.b("apc available pg : " + a.this.b.toString());
                e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(null);
                }
            }
        });
    }

    public com.mob.apc.a a(int i, Bundle bundle, String str, int i2) {
        try {
            com.mob.apc.a aVar = new com.mob.apc.a();
            aVar.a = i;
            aVar.e = bundle;
            com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
            a2.b("apc fw mg : " + i + " " + aVar.toString() + " to ->" + str);
            return com.mob.apc.b.a(1, str, this.c, aVar, i2);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return null;
        }
    }

    public String a(String str, String str2, HashMap<String, String> hashMap, StringPart stringPart, int i, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        com.mob.apc.a a2;
        if (b()) {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(this.b);
            for (String str3 : arrayList) {
                com.mob.apc.a aVar = new com.mob.apc.a();
                aVar.a = 2;
                aVar.e = b.a(str, str2, hashMap, stringPart, i, networkTimeOut);
                try {
                    com.mob.mcl.d.b a3 = com.mob.mcl.d.b.a();
                    a3.b("apc sd mg : " + aVar.toString() + " to ->" + str3);
                    a2 = com.mob.apc.b.a(1, str3, this.c, aVar, (long) networkTimeOut.readTimout);
                } catch (Throwable th) {
                    com.mob.mcl.d.b.a().a(th);
                }
                if (a2 != null && a2.a == 2 && a2.e != null) {
                    Bundle bundle = a2.e;
                    com.mob.mcl.d.b a4 = com.mob.mcl.d.b.a();
                    a4.b("apc receive rp mg : " + bundle.getString("data"));
                    str = bundle.getString("data");
                    return str;
                }
                com.mob.mcl.d.b a5 = com.mob.mcl.d.b.a();
                a5.b("apc receive rp : " + a2);
            }
            return null;
        }
        com.mob.mcl.d.b.a().a("apc list is null");
        return null;
    }

    public com.mob.apc.a a(String str, com.mob.apc.a aVar) {
        com.mob.mcl.d.b a2 = com.mob.mcl.d.b.a();
        a2.a("apc received mg " + aVar + " from -> " + str);
        if (aVar != null) {
            com.mob.apc.a aVar2 = new com.mob.apc.a();
            aVar2.a = aVar.a;
            if (aVar.a == 1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isTcpAvailable", h.b().e());
                aVar2.e = bundle;
                return aVar2;
            } else if (aVar.a == 2) {
                aVar2.d = b.a(aVar.e);
                return aVar2;
            } else if (aVar.a == 9004) {
                return aVar2;
            } else {
                return null;
            }
        }
        return null;
    }

    public void b(String str, com.mob.apc.a aVar) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString("data", str);
            aVar.e = bundle;
        }
    }
}