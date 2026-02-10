package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzaf implements OnCompleteListener<Void> {
    private /* synthetic */ zzad zzfkx;

    private zzaf(zzad zzadVar) {
        this.zzfkx = zzadVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<Void> task) {
        Lock lock;
        Lock lock2;
        boolean z;
        zzad zzadVar;
        ConnectionResult connectionResult;
        boolean z2;
        Map map;
        Map map2;
        boolean zza;
        Map map3;
        Map map4;
        ConnectionResult connectionResult2;
        zzbd zzbdVar;
        ConnectionResult connectionResult3;
        Condition condition;
        Map map5;
        Map map6;
        ConnectionResult zzagr;
        Map map7;
        Map map8;
        Map map9;
        lock = this.zzfkx.zzfkd;
        lock.lock();
        try {
            z = this.zzfkx.zzfks;
            if (z) {
                if (task.isSuccessful()) {
                    zzad zzadVar2 = this.zzfkx;
                    map7 = this.zzfkx.zzfkj;
                    zzadVar2.zzfkt = new ArrayMap(map7.size());
                    map8 = this.zzfkx.zzfkj;
                    for (zzac zzacVar : map8.values()) {
                        map9 = this.zzfkx.zzfkt;
                        map9.put(zzacVar.zzafk(), ConnectionResult.zzffe);
                    }
                } else {
                    if (task.getException() instanceof AvailabilityException) {
                        AvailabilityException availabilityException = (AvailabilityException) task.getException();
                        z2 = this.zzfkx.zzfkq;
                        if (z2) {
                            zzad zzadVar3 = this.zzfkx;
                            map = this.zzfkx.zzfkj;
                            zzadVar3.zzfkt = new ArrayMap(map.size());
                            map2 = this.zzfkx.zzfkj;
                            for (zzac zzacVar2 : map2.values()) {
                                Object zzafk = zzacVar2.zzafk();
                                ConnectionResult connectionResult4 = availabilityException.getConnectionResult(zzacVar2);
                                zza = this.zzfkx.zza(zzacVar2, connectionResult4);
                                if (zza) {
                                    map3 = this.zzfkx.zzfkt;
                                    connectionResult4 = new ConnectionResult(16);
                                } else {
                                    map3 = this.zzfkx.zzfkt;
                                }
                                map3.put(zzafk, connectionResult4);
                            }
                        } else {
                            this.zzfkx.zzfkt = availabilityException.zzafh();
                        }
                        zzadVar = this.zzfkx;
                        connectionResult = zzadVar.zzagr();
                    } else {
                        Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                        this.zzfkx.zzfkt = Collections.emptyMap();
                        zzadVar = this.zzfkx;
                        connectionResult = new ConnectionResult(8);
                    }
                    zzadVar.zzfkw = connectionResult;
                }
                map4 = this.zzfkx.zzfku;
                if (map4 != null) {
                    map5 = this.zzfkx.zzfkt;
                    map6 = this.zzfkx.zzfku;
                    map5.putAll(map6);
                    zzad zzadVar4 = this.zzfkx;
                    zzagr = zzadVar4.zzagr();
                    zzadVar4.zzfkw = zzagr;
                }
                connectionResult2 = this.zzfkx.zzfkw;
                if (connectionResult2 == null) {
                    this.zzfkx.zzagp();
                    this.zzfkx.zzagq();
                } else {
                    zzad.zza(this.zzfkx, false);
                    zzbdVar = this.zzfkx.zzfkm;
                    connectionResult3 = this.zzfkx.zzfkw;
                    zzbdVar.zzc(connectionResult3);
                }
                condition = this.zzfkx.zzfko;
                condition.signalAll();
            }
        } finally {
            lock2 = this.zzfkx.zzfkd;
            lock2.unlock();
        }
    }
}