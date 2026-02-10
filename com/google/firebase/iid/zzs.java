package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.AttributionReporter;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzs {
    private static final long zzmmf = TimeUnit.DAYS.toMillis(7);
    private long timestamp;
    private String zzhts;
    final String zzkoo;

    private zzs(String str, String str2, long j) {
        this.zzkoo = str;
        this.zzhts = str2;
        this.timestamp = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzc(String str, String str2, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put(AttributionReporter.APP_VERSION, str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
            sb.append("Failed to encode token: ");
            sb.append(valueOf);
            Log.w("InstanceID/Store", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzs zzqj(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new zzs(jSONObject.getString("token"), jSONObject.getString(AttributionReporter.APP_VERSION), jSONObject.getLong("timestamp"));
            } catch (JSONException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
                sb.append("Failed to parse token: ");
                sb.append(valueOf);
                Log.w("InstanceID/Store", sb.toString());
                return null;
            }
        }
        return new zzs(str, null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzqk(String str) {
        return System.currentTimeMillis() > this.timestamp + zzmmf || !str.equals(this.zzhts);
    }
}