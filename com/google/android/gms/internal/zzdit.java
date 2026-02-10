package com.google.android.gms.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzdit extends WeakReference<Throwable> {
    private final int zzlfx;

    public zzdit(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, null);
        Objects.requireNonNull(th, "The referent cannot be null");
        this.zzlfx = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (this == obj) {
                return true;
            }
            zzdit zzditVar = (zzdit) obj;
            if (this.zzlfx == zzditVar.zzlfx && get() == zzditVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzlfx;
    }
}