package com.google.android.gms.internal;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
public final class zzefx<FieldDescriptorType> extends zzefw<FieldDescriptorType, Object> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzefx(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.zzefw
    public final void zzbht() {
        if (!isImmutable()) {
            for (int i = 0; i < zzcdi(); i++) {
                Map.Entry<FieldDescriptorType, Object> zzgw = zzgw(i);
                if (((zzeeu) zzgw.getKey()).zzccu()) {
                    zzgw.setValue(Collections.unmodifiableList((List) zzgw.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : zzcdj()) {
                if (((zzeeu) entry.getKey()).zzccu()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzbht();
    }
}