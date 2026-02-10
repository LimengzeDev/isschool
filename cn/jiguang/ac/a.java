package cn.jiguang.ac;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import cn.jiguang.af.f;
import cn.jiguang.ah.e;
import cn.jiguang.ao.i;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class a extends e {
    private static long f;
    private Context a;
    private cn.jiguang.ad.a b;
    private String c;
    private final HashMap<String, Boolean> e = new HashMap<>();

    /* renamed from: cn.jiguang.ac.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class C0007a extends e {
        private Context a;

        public C0007a(Context context) {
            this.a = context;
            this.d = "JWake#RequestConfigAction";
        }

        @Override // cn.jiguang.ah.e
        public void a() {
            a.d(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b implements ServiceConnection {
        private Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                cn.jiguang.w.a.b("JWake", "unbind wake ServiceConnection");
                this.a.getApplicationContext().unbindService(this);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JWake", "onServiceConnected throwable" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public a(Context context, String str) {
        this.a = context;
        this.c = str;
        this.d = "JWake";
    }

    public static Intent a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent parseUri = Intent.parseUri(str, i);
        Intent intent = new Intent(parseUri);
        parseUri.addCategory("android.intent.category.BROWSABLE");
        parseUri.setComponent(null);
        if (Build.VERSION.SDK_INT >= 15) {
            parseUri.setSelector(null);
        }
        return intent;
    }

    public static Object a(Context context, Object obj) {
        if (obj instanceof List) {
            return cn.jiguang.af.c.a(cn.jiguang.af.b.b(context), (List) obj);
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0190, code lost:
        r0 = cn.jiguang.af.c.a(r6);
        r0.putInt(com.alipay.sdk.packet.e.p, 16);
        r18.addAccount(r10.type, "cn.jiguang.sdk.wake", null, r0, null, null, null);
        cn.jiguang.w.a.b("JWake", "use ACCOUNT wake up ,start add account to:" + r10.type);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c3, code lost:
        cn.jiguang.ah.c.e(r32, "JWake_account");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c8, code lost:
        r0 = true;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01cb, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01cc, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x021f, code lost:
        cn.jiguang.w.a.b("JWake", "Fail to add account  caused by:" + r0);
        r11.b.put(16, 101);
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0520 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017c A[Catch: all -> 0x021e, TryCatch #22 {all -> 0x021e, blocks: (B:46:0x0170, B:48:0x017c, B:49:0x0181, B:51:0x0184, B:53:0x0190, B:61:0x01d5, B:62:0x01fe, B:63:0x020b, B:64:0x020f), top: B:300:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x020f A[Catch: all -> 0x021e, TRY_LEAVE, TryCatch #22 {all -> 0x021e, blocks: (B:46:0x0170, B:48:0x017c, B:49:0x0181, B:51:0x0184, B:53:0x0190, B:61:0x01d5, B:62:0x01fe, B:63:0x020b, B:64:0x020f), top: B:300:0x0170 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<cn.jiguang.ad.b> a(Context context, List<cn.jiguang.ad.c> list) {
        String str;
        boolean z;
        Iterator<cn.jiguang.ad.c> it;
        String str2;
        ArrayList arrayList;
        HashMap hashMap;
        int i;
        String str3;
        HashMap hashMap2;
        String str4;
        boolean z2;
        String[] strArr;
        AccountManager accountManager;
        HashMap<Integer, Integer> hashMap3;
        int i2;
        int i3;
        boolean z3;
        Object obj;
        boolean z4;
        String str5 = "fail to start instrumentation caused by: ";
        cn.jiguang.w.a.b("JWake", "[wake] wakeTargets:" + list);
        cn.jiguang.ah.c.e(context, "JWake");
        cn.jiguang.ah.c.a(context);
        if (list == null || list.size() <= 0) {
            cn.jiguang.w.a.f("JWake", "there are no wakeTarget");
            return null;
        }
        HashMap hashMap4 = new HashMap();
        hashMap4.put("from_package", context.getPackageName());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("di", cn.jiguang.ah.d.h(context));
            hashMap4.put("jg_extras", jSONObject.toString());
        } catch (Throwable unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<cn.jiguang.ad.c> it2 = list.iterator();
        while (it2.hasNext()) {
            cn.jiguang.ad.c next = it2.next();
            cn.jiguang.w.a.b("JWake", "start wake target:" + next);
            if (next == null) {
                str = "wakeTarget is null, continue another wake";
            } else if (next.c == 2) {
                str = "command this app is not allow to wake package:" + next.a + ",service:" + next.b;
            } else {
                cn.jiguang.ad.b bVar = new cn.jiguang.ad.b();
                bVar.a = next.a;
                int i4 = next.g & 1;
                String str6 = com.alipay.sdk.packet.e.p;
                if (i4 == 0 || next.e == null || cn.jiguang.af.a.a(context)) {
                    z = false;
                } else {
                    try {
                        Bundle a = cn.jiguang.af.c.a(hashMap4);
                        a.putInt(com.alipay.sdk.packet.e.p, 8);
                        Intent intent = next.e;
                        boolean a2 = a(context, a, intent);
                        if (!a2 && next.f != null) {
                            intent = next.f;
                            cn.jiguang.w.a.b("JWake", "will wake backupActivity:" + intent);
                            a2 = a(context, a, intent);
                        }
                        if (a2) {
                            try {
                                cn.jiguang.w.a.b("JWake", "use ACTIVITY wake up ,start activity:" + next.a + "," + intent);
                                bVar.b.put(8, 1);
                                z4 = true;
                            } catch (Throwable th) {
                                obj = th;
                                z4 = true;
                                cn.jiguang.w.a.b("JWake", "Fail to start activity caused by:" + obj);
                                bVar.b.put(8, 101);
                                z = z4;
                                if ((next.g & 2) != 0) {
                                    try {
                                        accountManager = (AccountManager) context.getSystemService("account");
                                        if (accountManager == null) {
                                        }
                                        hashMap3.put(i2, i3);
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                if (z) {
                                }
                            }
                        } else {
                            bVar.b.put(8, 101);
                            z4 = false;
                        }
                    } catch (Throwable th3) {
                        obj = th3;
                        z4 = false;
                    }
                    z = z4;
                }
                if ((next.g & 2) != 0 && next.h != null) {
                    accountManager = (AccountManager) context.getSystemService("account");
                    if (accountManager == null) {
                        AuthenticatorDescription[] authenticatorTypes = accountManager.getAuthenticatorTypes();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= authenticatorTypes.length) {
                                z3 = false;
                                break;
                            }
                            AuthenticatorDescription authenticatorDescription = authenticatorTypes[i5];
                            if (authenticatorDescription.type.equals(next.h)) {
                                break;
                            }
                            i5++;
                        }
                        if (z3) {
                            hashMap3 = bVar.b;
                            i2 = 16;
                            i3 = 1;
                        } else {
                            cn.jiguang.w.a.b("JWake", "start add account failed ,not found the target type :" + next.h);
                            bVar.b.put(16, 103);
                        }
                    } else {
                        hashMap3 = bVar.b;
                        i2 = 16;
                        i3 = 102;
                    }
                    hashMap3.put(i2, i3);
                }
                if (z) {
                    cn.jiguang.w.a.b("JWake", "wake success, continue wake other target");
                    arrayList2.add(bVar);
                } else {
                    if ((next.g & 8) != 0 && !TextUtils.isEmpty(next.i)) {
                        try {
                            String[] split = next.i.split(com.alipay.sdk.sys.a.b);
                            int length = split.length;
                            int i6 = 0;
                            while (i6 < length) {
                                try {
                                    String str7 = split[i6];
                                    boolean z5 = z;
                                    try {
                                        Bundle a3 = cn.jiguang.af.c.a(hashMap4);
                                        it = it2;
                                        try {
                                            a3.putInt(com.alipay.sdk.packet.e.p, 64);
                                            strArr = split;
                                            try {
                                                z = context.startInstrumentation(new ComponentName(next.a, str7), null, a3);
                                                try {
                                                    cn.jiguang.w.a.b("JWake", "use INSTRUMENTATION wake up ,start instrumentation: " + next.a + ", " + str7 + ", state: " + z);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                z = z5;
                                                try {
                                                    cn.jiguang.w.a.b("JWake", str5 + th);
                                                    z5 = z;
                                                    try {
                                                        bVar.b.put(64, 101);
                                                        z = z5;
                                                        i6++;
                                                        it2 = it;
                                                        split = strArr;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        z = z5;
                                                        cn.jiguang.w.a.b("JWake", str5 + th);
                                                        bVar.b.put(64, 101);
                                                        if (z) {
                                                        }
                                                        it2 = it;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            strArr = split;
                                            z = z5;
                                            cn.jiguang.w.a.b("JWake", str5 + th);
                                            z5 = z;
                                            bVar.b.put(64, 101);
                                            z = z5;
                                            i6++;
                                            it2 = it;
                                            split = strArr;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        it = it2;
                                    }
                                    if (z) {
                                        try {
                                            bVar.b.put(64, 1);
                                            cn.jiguang.ah.c.e(context, "JWakeinstrument");
                                            z = z;
                                            break;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            z = z;
                                            cn.jiguang.w.a.b("JWake", str5 + th);
                                            z5 = z;
                                            bVar.b.put(64, 101);
                                            z = z5;
                                            i6++;
                                            it2 = it;
                                            split = strArr;
                                        }
                                    } else {
                                        z5 = z;
                                        try {
                                            bVar.b.put(64, 102);
                                        } catch (Throwable th11) {
                                            th = th11;
                                            z = z5;
                                            cn.jiguang.w.a.b("JWake", str5 + th);
                                            z5 = z;
                                            bVar.b.put(64, 101);
                                            z = z5;
                                            i6++;
                                            it2 = it;
                                            split = strArr;
                                        }
                                        z = z5;
                                        i6++;
                                        it2 = it;
                                        split = strArr;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    it = it2;
                                    cn.jiguang.w.a.b("JWake", str5 + th);
                                    bVar.b.put(64, 101);
                                    if (z) {
                                    }
                                    it2 = it;
                                }
                            }
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    }
                    it = it2;
                    if (z) {
                        cn.jiguang.w.a.b("JWake", "instrumentation wake success, continue wake other target");
                        arrayList2.add(bVar);
                    } else if ((next.g & 4) == 0) {
                        arrayList2.add(bVar);
                        cn.jiguang.w.a.b("JWake", "wake end, no service or provider wake, wakeType: " + next.g);
                    } else {
                        int i7 = !TextUtils.isEmpty(next.b) ? (Build.VERSION.SDK_INT < 26 || next.c < 26) ? 3 : 2 : 0;
                        if (!TextUtils.isEmpty(next.d)) {
                            i7 |= 4;
                        }
                        int i8 = i7;
                        cn.jiguang.w.a.b("JWake", "use OLD wake up ,wake type is :" + i8);
                        int i9 = i8 & 2;
                        if (i9 != 0 || (i8 & 1) != 0) {
                            String[] split2 = next.b.split(com.alipay.sdk.sys.a.b);
                            int length2 = split2.length;
                            int i10 = 0;
                            while (i10 < length2) {
                                String str8 = split2[i10];
                                str2 = str5;
                                String[] strArr2 = split2;
                                ComponentName componentName = new ComponentName(next.a, str8);
                                Intent intent2 = new Intent();
                                intent2.setComponent(componentName);
                                int i11 = length2;
                                if (Build.VERSION.SDK_INT >= 12) {
                                    intent2.setFlags(32);
                                }
                                Bundle a4 = cn.jiguang.af.c.a(hashMap4);
                                a4.putInt(str6, 2);
                                if (a4 != null) {
                                    intent2.putExtras(a4);
                                }
                                boolean z6 = !TextUtils.equals(str8, "cn.jpush.android.service.DaemonService");
                                arrayList = arrayList2;
                                if (i9 != 0) {
                                    try {
                                        i = i9;
                                        try {
                                            hashMap = hashMap4;
                                            try {
                                                boolean bindService = context.getApplicationContext().bindService(intent2, new b(context), 1);
                                                if (bindService && z6) {
                                                    cn.jiguang.ah.c.e(context, "JWakedservice");
                                                }
                                                str3 = str6;
                                                try {
                                                    bVar.b.put(2, Integer.valueOf(bindService ? 1 : 102));
                                                    cn.jiguang.w.a.b("JWake", "use bindService wake up, state: " + bindService + ", is d config: " + z6);
                                                    if (bindService) {
                                                        break;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    cn.jiguang.w.a.f("JWake", "bindService throwable:" + th.getMessage());
                                                    bVar.b.put(2, 101);
                                                    if ((i8 & 1) != 0) {
                                                    }
                                                    i10++;
                                                    str5 = str2;
                                                    split2 = strArr2;
                                                    length2 = i11;
                                                    arrayList2 = arrayList;
                                                    i9 = i;
                                                    hashMap4 = hashMap;
                                                    str6 = str3;
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                str3 = str6;
                                                cn.jiguang.w.a.f("JWake", "bindService throwable:" + th.getMessage());
                                                bVar.b.put(2, 101);
                                                if ((i8 & 1) != 0) {
                                                }
                                                i10++;
                                                str5 = str2;
                                                split2 = strArr2;
                                                length2 = i11;
                                                arrayList2 = arrayList;
                                                i9 = i;
                                                hashMap4 = hashMap;
                                                str6 = str3;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            hashMap = hashMap4;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        hashMap = hashMap4;
                                        i = i9;
                                    }
                                } else {
                                    hashMap = hashMap4;
                                    i = i9;
                                    str3 = str6;
                                }
                                if ((i8 & 1) != 0) {
                                    try {
                                        boolean z7 = context.startService(intent2) != null;
                                        if (z7 && z6) {
                                            cn.jiguang.ah.c.e(context, "JWakedservice");
                                        }
                                        bVar.b.put(1, Integer.valueOf(z7 ? 1 : 102));
                                        cn.jiguang.w.a.b("JWake", "use startService wake up, state: " + z7 + ", is d config: " + z6);
                                        if (z7) {
                                            break;
                                        }
                                    } catch (Throwable th18) {
                                        cn.jiguang.w.a.f("JWake", "startService throwable:" + th18.getMessage());
                                        bVar.b.put(1, 101);
                                    }
                                }
                                i10++;
                                str5 = str2;
                                split2 = strArr2;
                                length2 = i11;
                                arrayList2 = arrayList;
                                i9 = i;
                                hashMap4 = hashMap;
                                str6 = str3;
                            }
                        }
                        str2 = str5;
                        hashMap = hashMap4;
                        arrayList = arrayList2;
                        str3 = str6;
                        if ((i8 & 4) != 0) {
                            String[] split3 = next.d.split(com.alipay.sdk.sys.a.b);
                            int length3 = split3.length;
                            int i12 = 0;
                            while (i12 < length3) {
                                String str9 = split3[i12];
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(next.a);
                                    sb.append(".DownloadProvider");
                                    z2 = !TextUtils.equals(str9, sb.toString());
                                } catch (Throwable th19) {
                                    th = th19;
                                    hashMap2 = hashMap;
                                    str4 = str3;
                                }
                                if (TextUtils.isEmpty(str9)) {
                                    hashMap2 = hashMap;
                                    str4 = str3;
                                    i12++;
                                    hashMap = hashMap2;
                                    str3 = str4;
                                } else {
                                    ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                                    if (!str9.startsWith("content://")) {
                                        str9 = "content://" + str9;
                                    }
                                    hashMap2 = hashMap;
                                    str4 = str3;
                                    try {
                                        hashMap2.put(str4, PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION);
                                        String b2 = cn.jiguang.af.c.b(hashMap2);
                                        if (!TextUtils.isEmpty(b2)) {
                                            str9 = str9 + b2;
                                        }
                                        Cursor query = contentResolver.query(Uri.parse(str9), null, null, null, null);
                                        if (query != null && !query.isClosed()) {
                                            query.close();
                                        }
                                        try {
                                            bVar.b.put(4, 1);
                                            if (z2) {
                                                cn.jiguang.ah.c.e(context, "JWakedprovider");
                                            }
                                            cn.jiguang.w.a.b("JWake", "use provider wake up, state: true, is d config: " + z2);
                                            cn.jiguang.w.a.b("JWake", "wakeResult:" + bVar.toString());
                                            ArrayList arrayList3 = arrayList;
                                            arrayList3.add(bVar);
                                            arrayList2 = arrayList3;
                                            hashMap4 = hashMap2;
                                            str5 = str2;
                                        } catch (Throwable th20) {
                                            th = th20;
                                            cn.jiguang.w.a.f("JWake", "getContentResolver throwable:" + th.getMessage());
                                            bVar.b.put(4, 101);
                                            i12++;
                                            hashMap = hashMap2;
                                            str3 = str4;
                                        }
                                    } catch (Throwable th21) {
                                        th = th21;
                                        cn.jiguang.w.a.f("JWake", "getContentResolver throwable:" + th.getMessage());
                                        bVar.b.put(4, 101);
                                        i12++;
                                        hashMap = hashMap2;
                                        str3 = str4;
                                    }
                                }
                            }
                        }
                        hashMap2 = hashMap;
                        cn.jiguang.w.a.b("JWake", "wakeResult:" + bVar.toString());
                        ArrayList arrayList32 = arrayList;
                        arrayList32.add(bVar);
                        arrayList2 = arrayList32;
                        hashMap4 = hashMap2;
                        str5 = str2;
                    }
                    it2 = it;
                }
            }
            cn.jiguang.w.a.f("JWake", str);
        }
        return arrayList2;
    }

    public static void a(Context context) {
        try {
            cn.jiguang.ah.d.a(new C0007a(context));
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWake", "[requestConfig failed] " + th.getMessage());
        }
    }

    private static void a(Context context, cn.jiguang.ad.a aVar) {
        boolean z = true;
        cn.jiguang.af.a.a(context, ((aVar.b && aVar.d) && cn.jiguang.ah.c.b(context)) ? false : false);
        c.a(context, aVar.l, f);
    }

    public static void a(Context context, String str) {
        try {
            cn.jiguang.ah.d.a(new a(context, str));
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWake", "[doAction failed] " + str + " :" + th.getMessage());
        }
    }

    private static boolean a(Context context, Bundle bundle, Intent intent) {
        String str;
        try {
            if (intent == null) {
                cn.jiguang.w.a.f("JWake", "Fail to start activity ,activityIntent is null !!");
                return false;
            }
            intent.addFlags(276824064);
            intent.putExtras(bundle);
            context.startActivity(intent);
            if (intent.getComponent() != null) {
                String className = intent.getComponent().getClassName();
                if (!"cn.jpush.android.service.DActivity".equals(className) && !"cn.jpush.android.service.BActivity".equals(className)) {
                    str = "JWake_activity";
                    cn.jiguang.ah.c.e(context, str);
                    return true;
                }
                str = "JWake_dactivity";
                cn.jiguang.ah.c.e(context, str);
                return true;
            }
            return true;
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JWake", "Fail to start activity caused by:" + th);
            return false;
        }
    }

    private boolean a(Intent intent, String str, boolean z) {
        return cn.jiguang.af.a.a(this.a, str, intent, z);
    }

    private boolean a(String str) {
        StringBuilder sb;
        String str2;
        if (this.b.p != null && this.b.p.contains(str)) {
            sb = new StringBuilder();
            sb.append(str);
            str2 = " is in black list";
        } else if (TextUtils.isEmpty(this.b.n)) {
            return false;
        } else {
            if (this.b.n.equals("exclude")) {
                if (!this.b.o.contains(str)) {
                    return false;
                }
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is in excloude list";
            } else if (!this.b.n.equals("include") || this.b.o.contains(str)) {
                return false;
            } else {
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is not in include list";
            }
        }
        sb.append(str2);
        cn.jiguang.w.a.b("JWake", sb.toString());
        return true;
    }

    private boolean a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (String str : list) {
                        if (this.e.containsKey(str)) {
                            Boolean bool = this.e.get(str);
                            if (bool == null || !bool.booleanValue()) {
                                return true;
                            }
                            cn.jiguang.w.a.b("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                        boolean e = cn.jiguang.ag.a.e(this.a, str);
                        this.e.put(str, Boolean.valueOf(e));
                        if (e) {
                            cn.jiguang.w.a.b("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.w.a.f("JWake", "checkSafeStatus error:" + th);
            }
        }
        return true;
    }

    public static Object b(Context context) {
        boolean b2 = cn.jiguang.ah.c.b(context);
        cn.jiguang.w.a.b("JWake", "isActionUserEnable :" + b2);
        return Boolean.valueOf(b2);
    }

    private boolean b() {
        boolean b2 = cn.jiguang.ah.c.b(this.a);
        cn.jiguang.w.a.b("JWake", "isActionUserEnable :" + b2);
        return b2;
    }

    private void c() {
        long j = this.b.l;
        f = cn.jiguang.ah.c.f(this.a, "JWakeConfigHelper");
        long currentTimeMillis = System.currentTimeMillis();
        cn.jiguang.w.a.b("JWake", "[refeshWakeConfig] currentTimeMillis:" + currentTimeMillis + ",lastBusinessTime:" + f + ",wakeConfigInterval:" + j);
        if (currentTimeMillis - f < j) {
            cn.jiguang.w.a.b("JWake", "need not get wake config");
            return;
        }
        cn.jiguang.ad.a d = d(this.a);
        if (d != null) {
            this.b = d;
        }
        c.a(this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cn.jiguang.ad.a d(Context context) {
        try {
            JSONObject a = cn.jiguang.af.b.a(context);
            if (a != null) {
                cn.jiguang.af.b.a(context, i.b(a.toString()));
                return cn.jiguang.af.b.a(context, a);
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWake", "[requestConfigNow] failed:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<cn.jiguang.ad.c> d() {
        StringBuilder sb;
        String str;
        HashMap<String, cn.jiguang.ad.c> hashMap;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        String str4;
        boolean a;
        Intent intent;
        ArrayList arrayList = new ArrayList();
        HashMap<String, cn.jiguang.ad.c> a2 = cn.jiguang.af.c.a(this.a);
        HashMap<String, cn.jiguang.ad.c> a3 = cn.jiguang.af.c.a(this.a, a2);
        HashMap hashMap2 = (HashMap) this.b.k;
        long f2 = cn.jiguang.ah.c.f(this.a, "JWake_account");
        long f3 = cn.jiguang.ah.c.f(this.a, "JWake_activity");
        long f4 = cn.jiguang.ah.c.f(this.a, "JWake_dactivity");
        long f5 = cn.jiguang.ah.c.f(this.a, "JWakedservice");
        long f6 = cn.jiguang.ah.c.f(this.a, "JWakedprovider");
        HashMap<String, cn.jiguang.ad.c> hashMap3 = a3;
        HashMap<String, cn.jiguang.ad.c> hashMap4 = a2;
        long f7 = cn.jiguang.ah.c.f(this.a, "JWakeinstrument");
        long currentTimeMillis = System.currentTimeMillis();
        boolean z3 = currentTimeMillis - f2 >= this.b.q;
        boolean z4 = currentTimeMillis - f3 >= this.b.s;
        boolean z5 = currentTimeMillis - f5 >= this.b.t;
        boolean z6 = currentTimeMillis - f6 >= this.b.u;
        boolean z7 = currentTimeMillis - f7 >= this.b.v;
        boolean z8 = currentTimeMillis - f4 >= this.b.r || this.c.equals("start");
        cn.jiguang.w.a.b("JWake", "currentTimeMillis:" + currentTimeMillis + ",lastAccountTime:" + f2 + ",lastActivityTime:" + f3 + ",lastDActivityTime:" + f4 + ",lastDServiceTime:" + f5 + ",lastDProviderTime: " + f6 + ", lastInstrumentTime: " + f7);
        if (hashMap2 != null) {
            Iterator it = hashMap2.entrySet().iterator();
            while (it.hasNext() && arrayList.size() < this.b.f) {
                Map.Entry entry = (Map.Entry) it.next();
                String str5 = (String) entry.getKey();
                if (!a(str5)) {
                    if (cn.jiguang.af.e.a(this.a, str5)) {
                        sb = new StringBuilder();
                        sb.append("[");
                        sb.append(str5);
                        str = "] is alive now.";
                    } else {
                        cn.jiguang.ad.d dVar = (cn.jiguang.ad.d) entry.getValue();
                        if (dVar.a == 0) {
                            sb = new StringBuilder();
                            sb.append(str5);
                            str = " not need any method to wake, type is 0";
                        } else {
                            Intent intent2 = null;
                            HashMap<String, cn.jiguang.ad.c> hashMap5 = hashMap4;
                            cn.jiguang.ad.c a4 = (hashMap4 == null || !hashMap5.containsKey(str5)) ? dVar.d ? cn.jiguang.af.c.a(this.a, str5) : null : hashMap5.get(str5);
                            if (a4 != null || hashMap3 == null) {
                                hashMap = hashMap3;
                            } else {
                                hashMap = hashMap3;
                                if (hashMap.containsKey(str5)) {
                                    a4 = hashMap.get(str5);
                                }
                            }
                            if (a4 == null) {
                                cn.jiguang.w.a.f("JWake", str5 + " not found targetInfo");
                            } else {
                                a4.g = dVar.a;
                                a4.k = dVar.g;
                                if ((a4.g & 2) == 0 || !z3) {
                                    z = false;
                                } else {
                                    a4.h = dVar.e;
                                    z = true;
                                }
                                if (!z3) {
                                    cn.jiguang.w.a.b("JWake", "not account time");
                                }
                                try {
                                    if ((a4.g & 1) != 0) {
                                        if (TextUtils.isEmpty(dVar.f)) {
                                            if (z8) {
                                                intent2 = new Intent();
                                                intent2.setClassName(str5, "cn.jpush.android.service.DActivity");
                                                intent = new Intent();
                                                intent.setClassName(str5, "cn.jpush.android.service.BActivity");
                                                a = a(intent2, str5, false) | a(intent, str5, false);
                                                if (a || (intent2 == null && intent == null)) {
                                                    cn.jiguang.w.a.f("JWake", "do not use Activity wake , activityEnable = " + a + ",  intent=" + intent2);
                                                } else {
                                                    if (intent2 != null) {
                                                        try {
                                                            a4.e = intent2;
                                                            a4.f = intent;
                                                        } catch (URISyntaxException e) {
                                                            e = e;
                                                            cn.jiguang.w.a.h("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                            if ((a4.g & 4) == 0) {
                                                            }
                                                            if ((a4.g & 8) != 0) {
                                                            }
                                                            if (z2) {
                                                            }
                                                            hashMap4 = hashMap5;
                                                            hashMap3 = hashMap;
                                                        }
                                                    } else {
                                                        a4.e = intent;
                                                    }
                                                    z = true;
                                                }
                                            } else {
                                                cn.jiguang.w.a.b("JWake", "not DActivity time");
                                                intent = null;
                                                a = false;
                                                if (a) {
                                                }
                                                cn.jiguang.w.a.f("JWake", "do not use Activity wake , activityEnable = " + a + ",  intent=" + intent2);
                                            }
                                        } else if (z4) {
                                            Intent a5 = a(dVar.f, 0);
                                            a = a(a5, str5, true);
                                            intent = null;
                                            intent2 = a5;
                                            if (a) {
                                            }
                                            cn.jiguang.w.a.f("JWake", "do not use Activity wake , activityEnable = " + a + ",  intent=" + intent2);
                                        } else {
                                            cn.jiguang.w.a.b("JWake", "not custom Activity time");
                                            intent = null;
                                            a = false;
                                            if (a) {
                                            }
                                            cn.jiguang.w.a.f("JWake", "do not use Activity wake , activityEnable = " + a + ",  intent=" + intent2);
                                        }
                                    }
                                } catch (URISyntaxException e2) {
                                    e = e2;
                                }
                                if ((a4.g & 4) == 0) {
                                    if (TextUtils.isEmpty(dVar.h)) {
                                        str3 = "Service name is empty";
                                    } else if (z5) {
                                        a4.b = dVar.h;
                                        z2 = true;
                                        if (!TextUtils.isEmpty(dVar.i)) {
                                            str4 = "Provider authority is empty";
                                        } else if (z6) {
                                            a4.d = dVar.i;
                                            z2 = true;
                                        } else {
                                            str4 = "not Provider time";
                                        }
                                        cn.jiguang.w.a.b("JWake", str4);
                                    } else {
                                        str3 = "not Service time";
                                    }
                                    cn.jiguang.w.a.b("JWake", str3);
                                    z2 = z;
                                    if (!TextUtils.isEmpty(dVar.i)) {
                                    }
                                    cn.jiguang.w.a.b("JWake", str4);
                                } else {
                                    z2 = z;
                                }
                                if ((a4.g & 8) != 0) {
                                    if (TextUtils.isEmpty(dVar.j)) {
                                        str2 = "Instrumentation name is empty";
                                    } else if (!z7) {
                                        str2 = "not instrumentation time";
                                    } else if (cn.jiguang.af.e.b(this.a, str5)) {
                                        a4.i = dVar.j;
                                        z2 = true;
                                    } else {
                                        str2 = "not instrumentation for forbidding";
                                    }
                                    cn.jiguang.w.a.b("JWake", str2);
                                }
                                if (z2) {
                                    arrayList.add(a4);
                                }
                            }
                            hashMap4 = hashMap5;
                            hashMap3 = hashMap;
                        }
                    }
                    sb.append(str);
                    cn.jiguang.w.a.b("JWake", sb.toString());
                }
            }
        }
        return arrayList;
    }

    @Override // cn.jiguang.ah.e
    public void a() {
        try {
            cn.jiguang.w.a.b("JWake", "wake with:" + this.c);
            if (!cn.jiguang.ah.d.e(this.a)) {
                cn.jiguang.w.a.f("JWake", "can't w because not r yet");
                return;
            }
            this.b = cn.jiguang.af.b.b(this.a);
            c();
            cn.jiguang.w.a.b("JWake", "use config:" + this.b);
            a(this.a, this.b);
            if (!b()) {
                cn.jiguang.w.a.b("JWake", "wake is disabled by user");
                return;
            }
            if (this.b.a && this.b.c) {
                if (this.b.y == 7) {
                    cn.jiguang.w.a.b("JWake", "all wakeup type is unsupported of app, not wakeup any package");
                    return;
                } else if (this.b.i && this.c.equals("start")) {
                    if (!a(this.b.z)) {
                        cn.jiguang.w.a.b("JWake", "wake is disabled by unsafe package");
                        return;
                    }
                    f.a().a(this.a, this.b, d());
                    return;
                } else if (!this.b.h) {
                    cn.jiguang.w.a.b("JWake", "time disabled");
                    return;
                } else {
                    long f2 = cn.jiguang.ah.c.f(this.a, "JWake");
                    long j = this.b.g;
                    long currentTimeMillis = System.currentTimeMillis();
                    cn.jiguang.w.a.b("JWake", "[wakeUp]currentTimeMillis:" + currentTimeMillis + ",lastBusinessTime:" + f2 + ",wakeInterval:" + j);
                    if (currentTimeMillis - f2 < j) {
                        cn.jiguang.w.a.b("JWake", "need not wake up");
                        return;
                    } else if (!a(this.b.z)) {
                        cn.jiguang.w.a.b("JWake", "wake is disabled by unsafe package");
                        return;
                    } else {
                        f.a().a(this.a, this.b, d());
                        return;
                    }
                }
            }
            cn.jiguang.w.a.b("JWake", "wake is disabled by server");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JWake", "wake failed:" + th.getMessage());
        }
    }
}