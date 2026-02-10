package com.google.firebase.iid;

import android.text.TextUtils;

public final class zzk {
    private static final Object zzaqc = new Object();
    private final zzr zzmlv;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(zzr zzrVar) {
        this.zzmlv = zzrVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzbyq() {
        synchronized (zzaqc) {
            String string = this.zzmlv.zzhuk.getString("topic_operaion_queue", null);
            if (string != null) {
                String[] split = string.split(",");
                if (split.length > 1 && !TextUtils.isEmpty(split[1])) {
                    return split[1];
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzqa(String str) {
        synchronized (zzaqc) {
            String string = this.zzmlv.zzhuk.getString("topic_operaion_queue", "");
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + ",".length() + String.valueOf(str).length());
            sb.append(string);
            sb.append(",");
            sb.append(str);
            this.zzmlv.zzhuk.edit().putString("topic_operaion_queue", sb.toString()).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzqe(String str) {
        synchronized (zzaqc) {
            String string = this.zzmlv.zzhuk.getString("topic_operaion_queue", "");
            String valueOf = String.valueOf(str);
            if (string.startsWith(valueOf.length() != 0 ? ",".concat(valueOf) : new String(","))) {
                String valueOf2 = String.valueOf(str);
                this.zzmlv.zzhuk.edit().putString("topic_operaion_queue", string.substring((valueOf2.length() != 0 ? ",".concat(valueOf2) : new String(",")).length())).apply();
                return true;
            }
            return false;
        }
    }
}