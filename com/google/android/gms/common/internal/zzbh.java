package com.google.android.gms.common.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.List;

public final class zzbh {
    private final Object zzdee;
    private final List<String> zzfvp;

    private zzbh(Object obj) {
        this.zzdee = zzbp.zzu(obj);
        this.zzfvp = new ArrayList();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.zzdee.getClass().getSimpleName());
        sb.append('{');
        int size = this.zzfvp.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.zzfvp.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzbh zzg(String str, Object obj) {
        List<String> list = this.zzfvp;
        String str2 = (String) zzbp.zzu(str);
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(valueOf).length());
        sb.append(str2);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(valueOf);
        list.add(sb.toString());
        return this;
    }
}