package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.ad;
import com.amap.api.col.s.dd;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import java.util.Map;

/* compiled from: BasicHandler.java */
public abstract class a<T, V> extends bp {
    protected T b;
    protected Context e;
    protected boolean a = true;
    protected int c = 1;
    protected String d = "";
    private int k = 1;
    protected String f = "";

    protected abstract V a(String str) throws AMapException;

    protected abstract String a_();

    @Override // com.amap.api.col.s.dd
    public final String c() {
        return "sea";
    }

    protected ad.b d() {
        return null;
    }

    @Override // com.amap.api.col.s.dd
    public Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.dd
    public Map<String, String> f() {
        return null;
    }

    public a(Context context, T t) {
        a(context, t);
    }

    private void a(Context context, T t) {
        this.e = context;
        this.b = t;
        this.c = 1;
        b(ServiceSettings.getInstance().getSoTimeOut());
        a(ServiceSettings.getInstance().getConnectionTimeOut());
    }

    private String j() {
        return this.f;
    }

    private String z() {
        String a = a();
        if (a != null) {
            try {
                int indexOf = a.indexOf(".com/");
                int indexOf2 = a.indexOf("?");
                if (indexOf2 == -1) {
                    return a.substring(indexOf + 5);
                }
                return a.substring(indexOf + 5, indexOf2);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    protected V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            i.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        i.b(str);
        return a(str);
    }

    public final V b() throws AMapException {
        if (this.b != null) {
            try {
                return A();
            } catch (AMapException e) {
                am.a(z(), j(), e);
                throw e;
            }
        }
        return null;
    }

    private V A() throws AMapException {
        Object obj;
        ad adVar;
        ad.c a;
        try {
            ad.b d = d();
            boolean b = ad.a().b(d);
            boolean z = false;
            int i = 0;
            V v = null;
            boolean z2 = false;
            while (i < this.c) {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            int protocol = ServiceSettings.getInstance().getProtocol();
                            bo.a().a(this.e);
                            dc b2 = dc.b();
                            if (b && (a = ad.a().a(d)) != null && a.a != null) {
                                v = (V) a.a;
                                try {
                                    am.a(this.e, d.a, a.b);
                                    z2 = true;
                                } catch (bh e) {
                                    e = e;
                                    z2 = true;
                                    am.a(this.e, z(), System.currentTimeMillis() - currentTimeMillis, z);
                                    i++;
                                    if (i >= this.c) {
                                        if (!com.amap.api.maps2d.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOWN.equals(e.a()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                    try {
                                        Thread.sleep(this.k * 1000);
                                        if (b && !z2) {
                                            ad.a().a(d, v);
                                        }
                                        z = false;
                                    } catch (InterruptedException unused) {
                                        if (!com.amap.api.maps2d.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps2d.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.a(), 1, e.c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.c());
                                    }
                                } catch (AMapException e2) {
                                    e = e2;
                                    z2 = true;
                                    am.a(this.e, z(), System.currentTimeMillis() - currentTimeMillis, z);
                                    i++;
                                    if (i >= this.c) {
                                        throw e;
                                    }
                                    if (b && !z2) {
                                        adVar = ad.a();
                                        adVar.a(d, v);
                                    }
                                    z = false;
                                } catch (Throwable th) {
                                    th = th;
                                    obj = v;
                                    z2 = true;
                                    if (b) {
                                        ad.a().a(d, obj);
                                    }
                                    throw th;
                                }
                            }
                            if (v == null) {
                                byte[] a2 = a(protocol, b2, this);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                v = b(a2);
                                am.a(this.e, z(), currentTimeMillis2 - currentTimeMillis, true);
                            }
                            i = this.c;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = v;
                        if (b && !z2) {
                            ad.a().a(d, obj);
                        }
                        throw th;
                    }
                } catch (bh e3) {
                    e = e3;
                } catch (AMapException e4) {
                    e = e4;
                }
                if (b && !z2) {
                    adVar = ad.a();
                    adVar.a(d, v);
                }
                z = false;
            }
            return v;
        } catch (AMapException e5) {
            throw e5;
        } catch (Throwable th4) {
            th4.printStackTrace();
            throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
        }
    }

    private byte[] a(int i, dc dcVar, bp bpVar) throws bh {
        de e;
        a(i == 1 ? dd.c.HTTP : dd.c.HTTPS);
        if (this.a) {
            e = dc.a(bpVar);
        } else {
            e = dc.e(bpVar);
        }
        if (e != null) {
            byte[] bArr = e.a;
            this.f = e.d;
            return bArr;
        }
        return null;
    }

    private V b(byte[] bArr) throws AMapException {
        return a(bArr);
    }
}