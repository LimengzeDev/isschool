package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.heytap.mcssdk.constant.IntentConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.security.KeyPair;
import java.util.Map;

public final class zzj {
    private static Map<String, zzj> zzhtm = new ArrayMap();
    static String zzhts;
    private static zzr zzmlt;
    private static zzl zzmlu;
    private Context mContext;
    private KeyPair zzhtp;
    private String zzhtq;

    private zzj(Context context, String str, Bundle bundle) {
        this.zzhtq = "";
        this.mContext = context.getApplicationContext();
        this.zzhtq = str;
    }

    public static synchronized zzj zza(Context context, Bundle bundle) {
        zzj zzjVar;
        synchronized (zzj.class) {
            String string = bundle == null ? "" : bundle.getString("subtype");
            if (string == null) {
                string = "";
            }
            Context applicationContext = context.getApplicationContext();
            if (zzmlt == null) {
                zzmlt = new zzr(applicationContext);
                zzmlu = new zzl(applicationContext);
            }
            zzhts = Integer.toString(FirebaseInstanceId.zzej(applicationContext));
            zzjVar = zzhtm.get(string);
            if (zzjVar == null) {
                zzjVar = new zzj(applicationContext, string, bundle);
                zzhtm.put(string, zzjVar);
            }
        }
        return zzjVar;
    }

    public static zzr zzbyo() {
        return zzmlt;
    }

    public static zzl zzbyp() {
        return zzmlu;
    }

    public final long getCreationTime() {
        return zzmlt.zzqf(this.zzhtq);
    }

    public final String getToken(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            boolean z = true;
            if (bundle.getString(RemoteMessageConst.TTL) != null || "jwt".equals(bundle.getString(IntentConstant.TYPE))) {
                z = false;
            } else {
                zzs zzo = zzmlt.zzo(this.zzhtq, str, str2);
                if (zzo != null && !zzo.zzqk(zzhts)) {
                    return zzo.zzkoo;
                }
            }
            String zzb = zzb(str, str2, bundle);
            if (zzb != null && z) {
                zzmlt.zza(this.zzhtq, str, str2, zzb, zzhts);
            }
            return zzb;
        }
        throw new IOException("MAIN_THREAD");
    }

    public final void zza(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        zzmlt.zzf(this.zzhtq, str, str2);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("delete", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        zzb(str, str2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final KeyPair zzasr() {
        if (this.zzhtp == null) {
            this.zzhtp = zzmlt.zzqi(this.zzhtq);
        }
        if (this.zzhtp == null) {
            this.zzhtp = zzmlt.zzqg(this.zzhtq);
        }
        return this.zzhtp;
    }

    public final void zzass() {
        zzmlt.zzqh(this.zzhtq);
        this.zzhtp = null;
    }

    public final String zzb(String str, String str2, Bundle bundle) throws IOException {
        if (str2 != null) {
            bundle.putString("scope", str2);
        }
        bundle.putString("sender", str);
        if (!"".equals(this.zzhtq)) {
            str = this.zzhtq;
        }
        bundle.putString("subtype", str);
        bundle.putString("X-subtype", str);
        Intent zza = zzmlu.zza(bundle, zzasr());
        if (zza != null) {
            String stringExtra = zza.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = zza.getStringExtra("unregistered");
            }
            if (stringExtra == null) {
                String stringExtra2 = zza.getStringExtra("error");
                if (stringExtra2 != null) {
                    throw new IOException(stringExtra2);
                }
                String valueOf = String.valueOf(zza.getExtras());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
                sb.append("Unexpected response from GCM ");
                sb.append(valueOf);
                Log.w("InstanceID/Rpc", sb.toString(), new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            return stringExtra;
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}