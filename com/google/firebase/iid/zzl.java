package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.exoplayer2.C;
import com.google.android.gms.iid.MessengerCompat;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.util.Iterator;
import java.util.Random;

public final class zzl {
    private static PendingIntent zzhrl = null;
    private static String zzhtv = null;
    private static boolean zzhtw = false;
    private static int zzhtx;
    private static int zzhty;
    private static int zzhtz;
    private static BroadcastReceiver zzhua;
    private Context zzahy;
    private Messenger zzhrp;
    private Messenger zzhuc;
    private MessengerCompat zzhud;
    private long zzhue;
    private long zzhuf;
    private int zzhug;
    private int zzhuh;
    private long zzhui;
    private final SimpleArrayMap<String, zzp> zzmlw = new SimpleArrayMap<>();

    public zzl(Context context) {
        this.zzahy = context;
    }

    private static String zza(KeyPair keyPair, String... strArr) {
        String str;
        byte[] bytes;
        try {
            bytes = TextUtils.join("\n", strArr).getBytes(C.UTF8_NAME);
        } catch (UnsupportedEncodingException e) {
            e = e;
            str = "Unable to encode string";
        }
        try {
            PrivateKey privateKey = keyPair.getPrivate();
            Signature signature = Signature.getInstance(privateKey instanceof RSAPrivateKey ? "SHA256withRSA" : "SHA256withECDSA");
            signature.initSign(privateKey);
            signature.update(bytes);
            return FirebaseInstanceId.zzm(signature.sign());
        } catch (GeneralSecurityException e2) {
            e = e2;
            str = "Unable to sign registration request";
            Log.e("InstanceID/Rpc", str, e);
            return null;
        }
    }

    private static boolean zza(PackageManager packageManager) {
        for (ResolveInfo resolveInfo : packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0)) {
            if (zza(packageManager, resolveInfo.activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzhtw = true;
                return true;
            }
        }
        return false;
    }

    private static boolean zza(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzb(packageManager, str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length());
        sb.append("Possible malicious package ");
        sb.append(str);
        sb.append(" declares ");
        sb.append(str2);
        sb.append(" without permission");
        Log.w("InstanceID/Rpc", sb.toString());
        return false;
    }

    private final void zzasu() {
        if (this.zzhrp != null) {
            return;
        }
        zzdf(this.zzahy);
        this.zzhrp = new Messenger(new zzm(this, Looper.getMainLooper()));
    }

    public static synchronized String zzasv() {
        String num;
        synchronized (zzl.class) {
            int i = zzhtz;
            zzhtz = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Intent zzb(Bundle bundle, KeyPair keyPair) throws IOException {
        String zzasv = zzasv();
        zzo zzoVar = new zzo(null);
        synchronized (this.zzmlw) {
            this.zzmlw.put(zzasv, zzoVar);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.zzhui;
        if (j != 0 && elapsedRealtime <= j) {
            int i = this.zzhuh;
            StringBuilder sb = new StringBuilder(78);
            sb.append("Backoff mode, next request attempt: ");
            sb.append(j - elapsedRealtime);
            sb.append(" interval: ");
            sb.append(i);
            Log.w("InstanceID/Rpc", sb.toString());
            throw new IOException("RETRY_LATER");
        }
        zzasu();
        if (zzhtv == null) {
            throw new IOException("MISSING_INSTANCEID_SERVICE");
        }
        this.zzhue = SystemClock.elapsedRealtime();
        Intent intent = new Intent(zzhtw ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzhtv);
        Context context = this.zzahy;
        bundle.putString("gmsv", Integer.toString(FirebaseInstanceId.zzao(context, zzdf(context))));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", Integer.toString(FirebaseInstanceId.zzej(this.zzahy)));
        bundle.putString("app_ver_name", FirebaseInstanceId.zzdd(this.zzahy));
        bundle.putString("cliv", "fiid-11400000");
        bundle.putString(HiAnalyticsConstant.HaKey.BI_KEY_APPID, FirebaseInstanceId.zza(keyPair));
        String zzm = FirebaseInstanceId.zzm(keyPair.getPublic().getEncoded());
        bundle.putString("pub2", zzm);
        bundle.putString("sig", zza(keyPair, this.zzahy.getPackageName(), zzm));
        intent.putExtras(bundle);
        zzd(this.zzahy, intent);
        this.zzhue = SystemClock.elapsedRealtime();
        StringBuilder sb2 = new StringBuilder(String.valueOf(zzasv).length() + 5);
        sb2.append("|ID|");
        sb2.append(zzasv);
        sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        intent.putExtra("kid", sb2.toString());
        StringBuilder sb3 = new StringBuilder(String.valueOf(zzasv).length() + 5);
        sb3.append("|ID|");
        sb3.append(zzasv);
        sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        intent.putExtra("X-kid", sb3.toString());
        boolean equals = "com.google.android.gsf".equals(zzhtv);
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            String valueOf = String.valueOf(intent.getExtras());
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf).length() + 8);
            sb4.append("Sending ");
            sb4.append(valueOf);
            Log.d("InstanceID/Rpc", sb4.toString());
        }
        try {
            if (equals) {
                synchronized (this) {
                    if (zzhua == null) {
                        zzhua = new zzn(this);
                        if (Log.isLoggable("InstanceID/Rpc", 3)) {
                            Log.d("InstanceID/Rpc", "Registered GSF callback receiver");
                        }
                        IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                        intentFilter.addCategory(this.zzahy.getPackageName());
                        this.zzahy.registerReceiver(zzhua, intentFilter, "com.google.android.c2dm.permission.SEND", null);
                    }
                }
            } else {
                intent.putExtra("google.messenger", this.zzhrp);
                if (this.zzhuc != null || this.zzhud != null) {
                    Message obtain = Message.obtain();
                    obtain.obj = intent;
                    try {
                        Messenger messenger = this.zzhuc;
                        if (messenger != null) {
                            messenger.send(obtain);
                        } else {
                            this.zzhud.send(obtain);
                        }
                    } catch (RemoteException unused) {
                        if (Log.isLoggable("InstanceID/Rpc", 3)) {
                            Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                        }
                    }
                    Intent zzbyr = zzoVar.zzbyr();
                    synchronized (this.zzmlw) {
                        this.zzmlw.remove(zzasv);
                    }
                    return zzbyr;
                }
                if (zzhtw) {
                    this.zzahy.sendBroadcast(intent);
                    Intent zzbyr2 = zzoVar.zzbyr();
                    synchronized (this.zzmlw) {
                    }
                }
            }
            Intent zzbyr22 = zzoVar.zzbyr();
            synchronized (this.zzmlw) {
            }
        } catch (Throwable th) {
            synchronized (this.zzmlw) {
                this.zzmlw.remove(zzasv);
                throw th;
            }
        }
        this.zzahy.startService(intent);
    }

    private final void zzb(String str, Intent intent) {
        synchronized (this.zzmlw) {
            zzp zzpVar = (zzp) this.zzmlw.remove(str);
            if (zzpVar != null) {
                zzpVar.zzq(intent);
                return;
            }
            String valueOf = String.valueOf(str);
            Log.w("InstanceID/Rpc", valueOf.length() != 0 ? "Missing callback for ".concat(valueOf) : new String("Missing callback for "));
        }
    }

    private static boolean zzb(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzhtv = applicationInfo.packageName;
            zzhty = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private final void zzbj(String str, String str2) {
        synchronized (this.zzmlw) {
            if (str == null) {
                for (int i = 0; i < this.zzmlw.size(); i++) {
                    ((zzp) this.zzmlw.valueAt(i)).onError(str2);
                }
                this.zzmlw.clear();
            } else {
                zzp zzpVar = (zzp) this.zzmlw.remove(str);
                if (zzpVar == null) {
                    String valueOf = String.valueOf(str);
                    Log.w("InstanceID/Rpc", valueOf.length() != 0 ? "Missing callback for ".concat(valueOf) : new String("Missing callback for "));
                    return;
                }
                zzpVar.onError(str2);
            }
        }
    }

    public static synchronized void zzd(Context context, Intent intent) {
        synchronized (zzl.class) {
            if (zzhrl == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                zzhrl = PendingIntent.getBroadcast(context, 0, intent2, 0);
            }
            intent.putExtra("app", zzhrl);
        }
    }

    public static String zzdf(Context context) {
        boolean z;
        String str = zzhtv;
        if (str != null) {
            return str;
        }
        zzhtx = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        if (!com.google.android.gms.common.util.zzp.isAtLeastO()) {
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (zza(packageManager, it.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                    zzhtw = false;
                    z = true;
                    break;
                }
            }
            if (z) {
                return zzhtv;
            }
        }
        if (zza(packageManager)) {
            return zzhtv;
        }
        Log.w("InstanceID/Rpc", "Failed to resolve IID implementation package, falling back");
        if (zzb(packageManager, "com.google.android.gms")) {
            zzhtw = com.google.android.gms.common.util.zzp.isAtLeastO();
            return zzhtv;
        } else if (com.google.android.gms.common.util.zzp.zzalk() || !zzb(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID/Rpc", "Google Play services is missing, unable to get tokens");
            return null;
        } else {
            zzhtw = false;
            return zzhtv;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Intent zza(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent zzb = zzb(bundle, keyPair);
        if (zzb == null || !zzb.hasExtra("google.messenger")) {
            return zzb;
        }
        Intent zzb2 = zzb(bundle, keyPair);
        if (zzb2 == null || !zzb2.hasExtra("google.messenger")) {
            return zzb2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(Message message) {
        if (message == null) {
            return;
        }
        if (!(message.obj instanceof Intent)) {
            Log.w("InstanceID/Rpc", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof MessengerCompat) {
                this.zzhud = (MessengerCompat) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.zzhuc = (Messenger) parcelableExtra;
            }
        }
        zzi((Intent) message.obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzi(Intent intent) {
        String str;
        String str2;
        if (intent == null) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                Log.d("InstanceID/Rpc", "Unexpected response: null");
            }
        } else if (!"com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String valueOf = String.valueOf(intent.getAction());
                Log.d("InstanceID/Rpc", valueOf.length() != 0 ? "Unexpected response ".concat(valueOf) : new String("Unexpected response "));
            }
        } else {
            String stringExtra = intent.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = intent.getStringExtra("unregistered");
            }
            if (stringExtra != null) {
                this.zzhue = SystemClock.elapsedRealtime();
                this.zzhui = 0L;
                this.zzhug = 0;
                this.zzhuh = 0;
                if (stringExtra.startsWith(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                    String[] split = stringExtra.split("\\|");
                    if (!"ID".equals(split[1])) {
                        String valueOf2 = String.valueOf(stringExtra);
                        Log.w("InstanceID/Rpc", valueOf2.length() != 0 ? "Unexpected structured response ".concat(valueOf2) : new String("Unexpected structured response "));
                    }
                    String str3 = split[2];
                    if (split.length > 4) {
                        if ("SYNC".equals(split[3])) {
                            FirebaseInstanceId.zzek(this.zzahy);
                        } else if ("RST".equals(split[3])) {
                            Context context = this.zzahy;
                            zzj.zza(context, null);
                            FirebaseInstanceId.zza(context, zzj.zzbyo());
                            intent.removeExtra("registration_id");
                            zzb(str3, intent);
                            return;
                        }
                    }
                    String str4 = split[split.length - 1];
                    if (str4.startsWith(":")) {
                        str4 = str4.substring(1);
                    }
                    intent.putExtra("registration_id", str4);
                    str = str3;
                } else {
                    str = null;
                }
                if (str != null) {
                    zzb(str, intent);
                    return;
                } else if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Ignoring response without a request ID");
                    return;
                } else {
                    return;
                }
            }
            String stringExtra2 = intent.getStringExtra("error");
            if (stringExtra2 == null) {
                String valueOf3 = String.valueOf(intent.getExtras());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf3).length() + 49);
                sb.append("Unexpected response, no error or registration id ");
                sb.append(valueOf3);
                Log.w("InstanceID/Rpc", sb.toString());
                return;
            }
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String valueOf4 = String.valueOf(stringExtra2);
                Log.d("InstanceID/Rpc", valueOf4.length() != 0 ? "Received InstanceID error ".concat(valueOf4) : new String("Received InstanceID error "));
            }
            if (stringExtra2.startsWith(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                String[] split2 = stringExtra2.split("\\|");
                if (!"ID".equals(split2[1])) {
                    String valueOf5 = String.valueOf(stringExtra2);
                    Log.w("InstanceID/Rpc", valueOf5.length() != 0 ? "Unexpected structured response ".concat(valueOf5) : new String("Unexpected structured response "));
                }
                if (split2.length > 2) {
                    String str5 = split2[2];
                    String str6 = split2[3];
                    if (str6.startsWith(":")) {
                        str2 = str5;
                        stringExtra2 = str6.substring(1);
                    } else {
                        str2 = str5;
                        stringExtra2 = str6;
                    }
                } else {
                    stringExtra2 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                    str2 = null;
                }
                intent.putExtra("error", stringExtra2);
            } else {
                str2 = null;
            }
            zzbj(str2, stringExtra2);
            long longExtra = intent.getLongExtra(HttpHeaders.RETRY_AFTER, 0L);
            if (longExtra > 0) {
                this.zzhuf = SystemClock.elapsedRealtime();
                this.zzhuh = ((int) longExtra) * 1000;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int i = this.zzhuh;
                this.zzhui = elapsedRealtime + i;
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Explicit request from server to backoff: ");
                sb2.append(i);
                Log.w("InstanceID/Rpc", sb2.toString());
            } else if (("SERVICE_NOT_AVAILABLE".equals(stringExtra2) || "AUTHENTICATION_FAILED".equals(stringExtra2)) && "com.google.android.gsf".equals(zzhtv)) {
                int i2 = this.zzhug + 1;
                this.zzhug = i2;
                if (i2 >= 3) {
                    if (i2 == 3) {
                        this.zzhuh = new Random().nextInt(1000) + 1000;
                    }
                    this.zzhuh <<= 1;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    int i3 = this.zzhuh;
                    this.zzhui = elapsedRealtime2 + i3;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(stringExtra2).length() + 31);
                    sb3.append("Backoff due to ");
                    sb3.append(stringExtra2);
                    sb3.append(" for ");
                    sb3.append(i3);
                    Log.w("InstanceID/Rpc", sb3.toString());
                }
            }
        }
    }
}