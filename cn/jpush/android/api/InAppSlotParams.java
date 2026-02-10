package cn.jpush.android.api;

import org.json.JSONException;
import org.json.JSONObject;

public class InAppSlotParams {
    public int a = 0;
    public String b = "";
    public String c = "";

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class Builder {
        InAppSlotParams a = new InAppSlotParams();

        public InAppSlotParams build() {
            return this.a;
        }

        public Builder setAdEvent(String str) {
            this.a.c = str;
            return this;
        }

        public Builder setAdSlot(String str) {
            this.a.b = str;
            return this;
        }

        public Builder setSequence(int i) {
            this.a.a = i;
            return this;
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface SLOT_KEY {
        public static final String EVENT = "event";
        public static final String SEQ = "sequence";
        public static final String SLOT = "slot";
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InAppSlotParams parseJSONString(String str) {
        InAppSlotParams inAppSlotParams = new InAppSlotParams();
        try {
            JSONObject jSONObject = new JSONObject(str);
            inAppSlotParams.a = jSONObject.optInt(SLOT_KEY.SEQ, 0);
            inAppSlotParams.b = jSONObject.optString(SLOT_KEY.SLOT, "");
            inAppSlotParams.c = jSONObject.optString("event", "");
        } catch (Throwable unused) {
        }
        return inAppSlotParams;
    }

    public String toJSONString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SLOT_KEY.SEQ, this.a);
            jSONObject.put(SLOT_KEY.SLOT, this.b);
            jSONObject.put("event", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "InAppSlotParams{sequence=" + this.a + ", adSlot='" + this.b + "', adEvent='" + this.c + "'}";
    }
}