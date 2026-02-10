package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.zzo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;

public class zzb {
    private static zzb zzalx;
    private final Context zzahy;

    private zzb(Context context) {
        this.zzahy = context;
    }

    private final void zza(final AdvertisingIdClient.Info info, final boolean z, final long j) {
        if (Math.random() > new zzd(this.zzahy).getFloat("gads:ad_id_use_shared_preference:ping_ratio", 0.0f)) {
            return;
        }
        new Thread(new Runnable(info, z, j) { // from class: com.google.android.gms.ads.identifier.zzc
            private final AdvertisingIdClient.Info zzaly;
            private final boolean zzalz;
            private final long zzama;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.zzaly = info;
                this.zzalz = z;
                this.zzama = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AdvertisingIdClient.Info info2 = this.zzaly;
                boolean z2 = this.zzalz;
                long j2 = this.zzama;
                HashMap hashMap = new HashMap();
                hashMap.put("ad_id_size", Integer.toString(info2 == null ? -1 : info2.getId().length()));
                hashMap.put("has_gmscore", z2 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
                hashMap.put(RemoteMessageConst.Notification.TAG, "AdvertisingIdLightClient");
                hashMap.put("time_spent", Long.toString(j2));
                new zze().zzb(hashMap);
            }
        }).start();
    }

    public static zzb zzd(Context context) {
        zzb zzbVar;
        synchronized (zzb.class) {
            if (zzalx == null) {
                zzalx = new zzb(context);
            }
            zzbVar = zzalx;
        }
        return zzbVar;
    }

    public final AdvertisingIdClient.Info getInfo() {
        Context remoteContext = zzo.getRemoteContext(this.zzahy);
        AdvertisingIdClient.Info info = null;
        if (remoteContext == null) {
            zza(null, false, -1L);
            return null;
        }
        SharedPreferences sharedPreferences = remoteContext.getSharedPreferences("adid_settings", 0);
        if (sharedPreferences == null) {
            zza(null, false, -1L);
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (sharedPreferences.contains("adid_key") && sharedPreferences.contains("enable_limit_ad_tracking")) {
            info = new AdvertisingIdClient.Info(sharedPreferences.getString("adid_key", ""), sharedPreferences.getBoolean("enable_limit_ad_tracking", false));
        }
        zza(info, true, SystemClock.elapsedRealtime() - elapsedRealtime);
        return info;
    }
}