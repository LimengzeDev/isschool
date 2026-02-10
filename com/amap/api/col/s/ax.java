package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.br;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistanceSearch;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import com.company.NetSDK.CtrlType;

/* compiled from: DistanceSearchCore.java */
public class ax implements IDistanceSearch {
    private static final String a = "ax";
    private Context b;
    private Handler c;
    private DistanceSearch.OnDistanceSearchListener d;

    public ax(Context context) throws AMapException {
        bs a2 = br.a(context, h.a(false));
        if (a2.a != br.c.SuccessCode) {
            throw new AMapException(a2.b, 1, a2.b, a2.a.a());
        }
        this.b = context.getApplicationContext();
        this.c = s.a();
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public DistanceResult calculateRouteDistance(DistanceSearch.DistanceQuery distanceQuery) throws AMapException {
        try {
            q.a(this.b);
            if (distanceQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (a(distanceQuery)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DistanceSearch.DistanceQuery m18clone = distanceQuery.m18clone();
            DistanceResult b = new j(this.b, m18clone).b();
            if (b != null) {
                b.setDistanceQuery(m18clone);
            }
            return b;
        } catch (AMapException e) {
            i.a(e, a, "calculateWalkRoute");
            throw e;
        }
    }

    private static boolean a(DistanceSearch.DistanceQuery distanceQuery) {
        return distanceQuery.getDestination() == null || distanceQuery.getOrigins() == null || distanceQuery.getOrigins().size() <= 0;
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void calculateRouteDistanceAsyn(final DistanceSearch.DistanceQuery distanceQuery) {
        an.a().a(new Runnable() { // from class: com.amap.api.col.s.ax.1
            @Override // java.lang.Runnable
            public final void run() {
                Message obtainMessage = s.a().obtainMessage();
                obtainMessage.what = CtrlType.SDK_CTRL_NET_KEYBOARD;
                obtainMessage.arg1 = 16;
                Bundle bundle = new Bundle();
                DistanceResult distanceResult = null;
                try {
                    try {
                        distanceResult = ax.this.calculateRouteDistance(distanceQuery);
                        bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
                    } catch (AMapException e) {
                        bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
                    }
                } finally {
                    obtainMessage.obj = ax.this.d;
                    bundle.putParcelable(com.alipay.sdk.util.l.c, distanceResult);
                    obtainMessage.setData(bundle);
                    ax.this.c.sendMessage(obtainMessage);
                }
            }
        });
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void setDistanceSearchListener(DistanceSearch.OnDistanceSearchListener onDistanceSearchListener) {
        this.d = onDistanceSearchListener;
    }
}