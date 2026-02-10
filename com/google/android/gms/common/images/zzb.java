package com.google.android.gms.common.images;

import android.net.Uri;
import com.google.android.gms.common.internal.zzbf;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzb {
    public final Uri uri;

    public zzb(Uri uri) {
        this.uri = uri;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzb) {
            if (this == obj) {
                return true;
            }
            return zzbf.equal(((zzb) obj).uri, this.uri);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.uri});
    }
}