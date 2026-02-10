package cn.jiguang.y;

import android.content.Context;
import cn.jiguang.common.n.d;
import cn.jpush.android.api.InAppSlotParams;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

public class b extends cn.jiguang.ah.b {
    private Context a;

    @Override // cn.jiguang.ah.b
    protected String a(Context context) {
        this.a = context;
        return "JDataCollectStatistic";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean a(Context context, String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void b(Context context, String str) {
        super.b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public void c(Context context, String str) {
        if (cn.jiguang.ar.a.a().g(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ARMSCHEDULE)) {
            return;
        }
        try {
            JSONArray a = a.a(context);
            if (a != null && a.length() != 0) {
                ArrayList<JSONArray> a2 = d.a(a);
                if (a2 != null && !a2.isEmpty()) {
                    int i = 0;
                    int size = a2.size();
                    while (i < size) {
                        JSONObject jSONObject = new JSONObject();
                        i++;
                        jSONObject.put("slice_index", i);
                        jSONObject.put("slice_count", size);
                        jSONObject.put("data", a2.get(i));
                        jSONObject.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                        cn.jiguang.ah.d.a(context, jSONObject, "collect_statistic");
                        cn.jiguang.ah.d.a(context, (Object) jSONObject);
                    }
                    a.b(context);
                    super.c(context, str);
                    return;
                }
                cn.jiguang.w.a.f("JDataCollectStatistic", "statistic data partition failed");
                return;
            }
            cn.jiguang.w.a.b("JDataCollectStatistic", "no collect statistic data to report");
        } catch (Throwable th) {
            cn.jiguang.w.a.f("JDataCollectStatistic", "collect data report failed: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.ah.b
    public boolean d(Context context, String str) {
        return super.d(context, str);
    }
}