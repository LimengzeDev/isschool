package com.google.android.gms.dynamic;

import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: Add missing generic type declarations: [T] */
final class zzb<T> implements zzo<T> {
    private /* synthetic */ zza zzgox;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzb(zza zzaVar) {
        this.zzgox = zzaVar;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // com.google.android.gms.dynamic.zzo
    public final void zza(LifecycleDelegate lifecycleDelegate) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LifecycleDelegate lifecycleDelegate2;
        this.zzgox.zzgot = lifecycleDelegate;
        linkedList = this.zzgox.zzgov;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            lifecycleDelegate2 = this.zzgox.zzgot;
            ((zzi) it.next()).zzb(lifecycleDelegate2);
        }
        linkedList2 = this.zzgox.zzgov;
        linkedList2.clear();
        zza.zza(this.zzgox, (Bundle) null);
    }
}