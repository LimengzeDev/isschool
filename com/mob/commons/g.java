package com.mob.commons;

import android.os.Message;
import android.text.TextUtils;
import com.mob.MobCommunicator;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class g {
    private static final String a = com.mob.commons.a.l.a("004IemedgjOh");
    private static g b;
    private NetCommunicator c;
    private String f;
    private SimpleDateFormat d = new SimpleDateFormat(com.mob.commons.a.l.a("0259fdfdfdfdilididilededjgglgl1l>egeg1l9gjgjemfmfmfmjghe"));
    private HashMap<String, Object> e = new HashMap<>();
    private String g = com.mob.commons.a.l.a("0088gjggekeiOfe[egFg");
    private Runnable h = new com.mob.tools.utils.i() { // from class: com.mob.commons.g.1
        @Override // com.mob.tools.utils.i
        protected void a() {
            if (b.c()) {
                g.this.b();
            }
        }
    };

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (b == null) {
                b = new g();
            }
            gVar = b;
        }
        return gVar;
    }

    private g() {
        this.f = null;
        this.f = UUID.randomUUID().toString();
    }

    public synchronized void a(int i, int i2, Throwable th, String str) {
        a(i, i2, th, null, str);
    }

    public synchronized void a(int i, int i2, String str, String str2) {
        a(i, i2, null, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void a(int i, int i2, Throwable th, String str, String str2) {
        if (th == null) {
            MobLog.getInstance().d(str, new Object[0]);
        } else {
            MobLog.getInstance().d(th);
        }
        if (e.a()) {
            return;
        }
        final Message message = new Message();
        message.what = 1;
        message.arg1 = 1;
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(System.currentTimeMillis());
        if (th == null) {
            th = str;
        }
        objArr[1] = th;
        objArr[2] = Integer.valueOf(i);
        objArr[3] = Integer.valueOf(i2);
        objArr[4] = str2;
        message.obj = objArr;
        z.d.execute(new com.mob.tools.utils.i() { // from class: com.mob.commons.g.2
            @Override // com.mob.tools.utils.i
            protected void a() {
                g.this.a(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        String valueOf;
        if (this.e.size() > 10) {
            c(this.e);
            this.e.clear();
        }
        Object[] objArr = (Object[]) message.obj;
        this.e.put(com.mob.commons.a.l.a("002 gjed"), this.f);
        ArrayList arrayList = (ArrayList) this.e.get(com.mob.commons.a.l.a("004h'ejgjCj"));
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap hashMap = new HashMap();
        hashMap.put(com.mob.commons.a.l.a("002dj"), objArr[0]);
        if (objArr[1] instanceof Throwable) {
            valueOf = a((Throwable) objArr[1]);
        } else {
            valueOf = String.valueOf(objArr[1]);
        }
        if (!TextUtils.isEmpty(valueOf)) {
            valueOf = valueOf.replaceAll("\r\n\t", " ").replaceAll("\n\t", " ").replaceAll("\n", " ");
        }
        String a2 = com.mob.commons.a.l.a("002<egfk");
        hashMap.put(a2, "[" + this.d.format(objArr[0]) + "][" + objArr[2] + "][" + objArr[3] + "][" + objArr[4] + "] " + valueOf);
        hashMap.put(com.mob.commons.a.l.a("002gj"), objArr[2]);
        hashMap.put(com.mob.commons.a.l.a("002k)el"), objArr[3]);
        hashMap.put(this.g, objArr[4]);
        arrayList.add(hashMap);
        this.e.put(com.mob.commons.a.l.a("004hJejgj!j"), arrayList);
        if (e.a()) {
            return;
        }
        DH.requester(MobSDK.getContext()).request(new DH.DHResponder() { // from class: com.mob.commons.g.3
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                com.mob.commons.a.l.a().c(10L, g.this.h);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        boolean z;
        File[] listFiles;
        if (this.e.size() > 0) {
            z = a(this.e);
            if (!z) {
                c(this.e);
            }
            this.e.clear();
        } else {
            z = true;
        }
        if (z) {
            File d = d();
            if (!d.exists() || !d.isDirectory() || (listFiles = d.listFiles()) == null || listFiles.length <= 0) {
                return;
            }
            for (File file : listFiles) {
                if (a((HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath())) && !file.delete()) {
                    file.delete();
                }
            }
        }
    }

    private boolean a(HashMap<String, Object> hashMap) {
        try {
            return b(hashMap);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            try {
                return b(hashMap);
            } catch (Throwable th2) {
                MobLog.getInstance().d(th2);
                return false;
            }
        }
    }

    private boolean b(HashMap<String, Object> hashMap) throws Throwable {
        if (hashMap == null || hashMap.isEmpty()) {
            return true;
        }
        HashMap<String, Object> e = u.e();
        e.put(com.mob.commons.a.l.a("006gFekekelekgj"), hashMap);
        c();
        HashMap hashMap2 = (HashMap) this.c.requestWithoutEncode(false, MobCommunicator.getCommonDefaultHeaders(), e, i.a().a("dtc") + "/v2/sdrl", true);
        return hashMap2 == null || hashMap2.isEmpty();
    }

    private void c() {
        if (this.c == null) {
            this.c = new NetCommunicator(1024, "ab0a0a6473d1891d388773574764b239d4ad80cb2fd3a83d81d03901c1548c13fee7c9692c326e6682b239d4c5d0021d1b607642c47ec29f10b0602908c3e6c9", "23c3c8cb41c47dd288cc7f4c218fbc7c839a34e0a0d1b2130e87b7914936b120a2d6570ee7ac66282328d50f2acfd82f2259957c89baea32547758db05de9cd7c6822304c8e45742f24bbbe41c1e12f09e18c6fab4d078065f2e5aaed94c900c66e8bbf8a120eefa7bd1fb52114d529250084f5f6f369ed4ce9645978dd30c51");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {all -> 0x005a, blocks: (B:20:0x003c, B:22:0x0040, B:25:0x004e), top: B:33:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[Catch: all -> 0x005a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x005a, blocks: (B:20:0x003c, B:22:0x0040, B:25:0x004e), top: B:33:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = null;
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            try {
                if (th2 instanceof UnknownHostException) {
                    v.a(null);
                    return "";
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (th instanceof OutOfMemoryError) {
                    }
                } catch (Throwable th4) {
                    v.a(stringWriter);
                    throw th4;
                }
            }
        }
        StringWriter stringWriter2 = new StringWriter();
        try {
            PrintWriter printWriter = new PrintWriter(stringWriter2);
            th.printStackTrace(printWriter);
            printWriter.flush();
            String stringWriter3 = stringWriter2.toString();
            v.a(stringWriter2);
            return stringWriter3;
        } catch (Throwable th5) {
            th = th5;
            stringWriter = stringWriter2;
            if (th instanceof OutOfMemoryError) {
                String message = th.getMessage();
                v.a(stringWriter);
                return message;
            }
            String a2 = com.mob.commons.a.l.a("023NfkVgjZfmAjed0figdek7edgXfm^j?ekejUf^fkjgeleleg");
            v.a(stringWriter);
            return a2;
        }
    }

    private File d() {
        return new File(ResHelper.getDataCache(MobSDK.getContext()), a);
    }

    private void c(HashMap<String, Object> hashMap) {
        File[] listFiles;
        try {
            File d = d();
            if (!d.exists() || !d.isDirectory()) {
                d.delete();
                d.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            String str = a;
            sb.append(str);
            sb.append("_");
            int i = 0;
            sb.append(0);
            File file = new File(d, sb.toString());
            if (file.exists() && (listFiles = d.listFiles()) != null && listFiles.length > 0) {
                file = new File(d, str + "_0");
                while (file.exists()) {
                    i++;
                    file = new File(d, a + "_" + i);
                }
            }
            ResHelper.saveObjectToFile(file.getPath(), hashMap);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}