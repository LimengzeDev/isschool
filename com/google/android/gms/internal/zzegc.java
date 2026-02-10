package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
final class zzegc<K, V> implements Iterator<Map.Entry<K, V>> {
    private int pos;
    private /* synthetic */ zzefw zzndq;
    private boolean zzndr;
    private Iterator<Map.Entry<K, V>> zznds;

    private zzegc(zzefw zzefwVar) {
        this.zzndq = zzefwVar;
        this.pos = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzegc(zzefw zzefwVar, zzefx zzefxVar) {
        this(zzefwVar);
    }

    private final Iterator<Map.Entry<K, V>> zzcdo() {
        Map map;
        if (this.zznds == null) {
            map = this.zzndq.zzndk;
            this.zznds = map.entrySet().iterator();
        }
        return this.zznds;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i = this.pos + 1;
        list = this.zzndq.zzndj;
        return i < list.size() || zzcdo().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        Map.Entry<K, V> next;
        List list2;
        this.zzndr = true;
        int i = this.pos + 1;
        this.pos = i;
        list = this.zzndq.zzndj;
        if (i < list.size()) {
            list2 = this.zzndq.zzndj;
            next = (Map.Entry<K, V>) list2.get(this.pos);
        } else {
            next = zzcdo().next();
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (!this.zzndr) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzndr = false;
        this.zzndq.zzcdk();
        int i = this.pos;
        list = this.zzndq.zzndj;
        if (i >= list.size()) {
            zzcdo().remove();
            return;
        }
        zzefw zzefwVar = this.zzndq;
        int i2 = this.pos;
        this.pos = i2 - 1;
        zzefwVar.zzgx(i2);
    }
}