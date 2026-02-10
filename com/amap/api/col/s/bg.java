package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.br;
import com.amap.api.col.s.s;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IWeatherSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch;
import com.amap.api.services.weather.WeatherSearchQuery;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;

/* compiled from: WeatherSearchCore.java */
public final class bg implements IWeatherSearch {
    private Context a;
    private WeatherSearchQuery b;
    private WeatherSearch.OnWeatherSearchListener c;
    private LocalWeatherLiveResult d;
    private LocalWeatherForecastResult e;
    private Handler f;

    public bg(Context context) throws AMapException {
        this.f = null;
        bs a = br.a(context, h.a(false));
        if (a.a != br.c.SuccessCode) {
            throw new AMapException(a.b, 1, a.b, a.a.a());
        }
        this.a = context.getApplicationContext();
        this.f = s.a();
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final WeatherSearchQuery getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setQuery(WeatherSearchQuery weatherSearchQuery) {
        this.b = weatherSearchQuery;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void searchWeatherAsyn() {
        try {
            an.a().a(new Runnable() { // from class: com.amap.api.col.s.bg.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message obtainMessage = s.a().obtainMessage();
                    obtainMessage.arg1 = 13;
                    Bundle bundle = new Bundle();
                    if (bg.this.b == null) {
                        try {
                            throw new AMapException("无效的参数 - IllegalArgumentException");
                        } catch (AMapException e) {
                            i.a(e, "WeatherSearch", "searchWeatherAsyn");
                        }
                    } else if (bg.this.b.getType() != 1) {
                        if (bg.this.b.getType() == 2) {
                            try {
                                try {
                                    bg bgVar = bg.this;
                                    bgVar.e = bgVar.b();
                                    bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
                                } finally {
                                    s.k kVar = new s.k();
                                    obtainMessage.what = NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_VIDEOIN_IMAGE_OPT;
                                    kVar.b = bg.this.c;
                                    kVar.a = bg.this.e;
                                    obtainMessage.obj = kVar;
                                    obtainMessage.setData(bundle);
                                    bg.this.f.sendMessage(obtainMessage);
                                }
                            } catch (AMapException e2) {
                                bundle.putInt(MyLocationStyle.ERROR_CODE, e2.getErrorCode());
                                i.a(e2, "WeatherSearch", "searchWeatherAsyn");
                            } catch (Throwable th) {
                                i.a(th, "WeatherSearch", "searchWeatherAnsyThrowable");
                            }
                        }
                    } else {
                        try {
                            try {
                                bg bgVar2 = bg.this;
                                bgVar2.d = bgVar2.a();
                                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
                                s.l lVar = new s.l();
                                obtainMessage.what = NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_VIDEOIN_COLOR;
                                lVar.b = bg.this.c;
                                lVar.a = bg.this.d;
                                obtainMessage.obj = lVar;
                                obtainMessage.setData(bundle);
                                bg.this.f.sendMessage(obtainMessage);
                            } catch (AMapException e3) {
                                bundle.putInt(MyLocationStyle.ERROR_CODE, e3.getErrorCode());
                                i.a(e3, "WeatherSearch", "searchWeatherAsyn");
                                s.l lVar2 = new s.l();
                                obtainMessage.what = NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_VIDEOIN_COLOR;
                                lVar2.b = bg.this.c;
                                lVar2.a = bg.this.d;
                                obtainMessage.obj = lVar2;
                                obtainMessage.setData(bundle);
                                bg.this.f.sendMessage(obtainMessage);
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocalWeatherLiveResult a() throws AMapException {
        q.a(this.a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        ar arVar = new ar(this.a, weatherSearchQuery);
        return LocalWeatherLiveResult.createPagedResult(arVar.c_(), arVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LocalWeatherForecastResult b() throws AMapException {
        q.a(this.a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        aq aqVar = new aq(this.a, weatherSearchQuery);
        return LocalWeatherForecastResult.createPagedResult(aqVar.c_(), aqVar.b());
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setOnWeatherSearchListener(WeatherSearch.OnWeatherSearchListener onWeatherSearchListener) {
        this.c = onWeatherSearchListener;
    }
}