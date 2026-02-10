package com.mob.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.mob.MobSDK;
import com.mob.commons.s;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.xckj.httplibrary.ErrorCodeUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class DH {
    public static final int GPI_STRATEGY_VALIDITY_3_MINUTE = 180000;
    public static final int GPI_STRATEGY_VALIDITY_ALL = 0;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface DHResponder {
        void onResponse(DHResponse dHResponse) throws Throwable;
    }

    public static RequestBuilder requester(Context context) {
        return new RequestBuilder(context);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class RequestBuilder {
        private final Context a;
        private final LinkedList<a> b;

        public RequestBuilder getBtM() {
            return this;
        }

        public RequestBuilder getDeviceId() {
            return this;
        }

        public RequestBuilder getDrID() {
            return this;
        }

        public RequestBuilder getIMEI() {
            return this;
        }

        public RequestBuilder getIMSI() {
            return this;
        }

        public RequestBuilder getSdcardState() {
            return this;
        }

        public RequestBuilder getSerialno() {
            return this;
        }

        public RequestBuilder getSimSerialNumber() {
            return this;
        }

        public RequestBuilder getTopActivity() {
            return this;
        }

        public RequestBuilder getUpM() {
            return this;
        }

        public RequestBuilder queryIMEI() {
            return this;
        }

        public RequestBuilder queryIMSI() {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class a {
            public final String a;
            public final Object[] b;

            private a(String str, Object... objArr) {
                this.a = str;
                this.b = objArr;
            }
        }

        private RequestBuilder(Context context) {
            this.b = new LinkedList<>();
            this.a = context;
        }

        public void request(final DHResponder dHResponder) {
            try {
                boolean z = Looper.getMainLooper() == Looper.myLooper();
                final Boolean bool = com.mob.tools.c.a.b.get();
                final Boolean bool2 = com.mob.tools.c.a.c.get();
                final boolean z2 = z;
                Runnable runnable = new Runnable() { // from class: com.mob.tools.utils.DH.RequestBuilder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.mob.tools.c.a.a.set(true);
                            com.mob.tools.c.a.b.set(bool);
                            com.mob.tools.c.a.c.set(bool2);
                            final DHResponse a2 = RequestBuilder.this.a();
                            DHResponder dHResponder2 = dHResponder;
                            if (dHResponder2 != null) {
                                if (z2) {
                                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.tools.utils.DH.RequestBuilder.1.1
                                        @Override // android.os.Handler.Callback
                                        public boolean handleMessage(Message message) {
                                            try {
                                                dHResponder.onResponse(a2);
                                            } catch (Throwable th) {
                                                MobLog.getInstance().d(th, "Error from caller", new Object[0]);
                                            }
                                            return false;
                                        }
                                    });
                                } else {
                                    dHResponder2.onResponse(a2);
                                }
                            }
                            com.mob.tools.c.a.a.set(false);
                            com.mob.tools.c.a.b.set(false);
                            com.mob.tools.c.a.c.set(false);
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                            RequestBuilder.this.a(dHResponder);
                        }
                    }
                };
                if (z) {
                    z.g.execute(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                if (dHResponder != null) {
                    a(dHResponder);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(DHResponder dHResponder) {
            if (dHResponder != null) {
                try {
                    dHResponder.onResponse(new DHResponse());
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "Error from caller", new Object[0]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DHResponse a() {
            DHResponse dHResponse = new DHResponse();
            for (int i = 0; i < this.b.size(); i++) {
                a aVar = this.b.get(i);
                try {
                    dHResponse.a(aVar.a, a(aVar.a, aVar.b));
                } catch (Throwable th) {
                    try {
                        MobLog.getInstance().d(th);
                        dHResponse.a(aVar.a, (Object) null, true);
                    } catch (Throwable th2) {
                        MobLog.getInstance().d(th2);
                    }
                }
            }
            return dHResponse;
        }

        private Object a(String str, Object[] objArr) throws Throwable {
            if ("gmpfo".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    int intValue = ((Integer) objArr[1]).intValue();
                    return com.mob.tools.b.c.a(this.a).d().b(false, 0, (String) objArr[0], intValue);
                }
                throw new Throwable("params illegal: " + objArr);
            } else if ("gmpfofce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    int intValue2 = ((Integer) objArr[2]).intValue();
                    return com.mob.tools.b.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], intValue2);
                }
                throw new Throwable("params illegal: " + objArr);
            } else if ("getMpfos".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    int intValue3 = ((Integer) objArr[2]).intValue();
                    return com.mob.tools.b.c.a(this.a).d().b(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], intValue3);
                }
                throw new Throwable("params illegal: " + objArr);
            } else if ("cird".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().a());
            } else {
                if ("gsimt".equals(str)) {
                    return com.mob.tools.b.c.a(this.a).d().a(false);
                }
                if ("gsimtfce".equals(str)) {
                    if (objArr != null && objArr.length == 1) {
                        return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue());
                    }
                    throw new Throwable("params illegal: " + objArr);
                } else if ("gbsi".equals(str)) {
                    return com.mob.tools.b.c.a(this.a).d().b(false);
                } else {
                    if ("gbsifce".equals(str)) {
                        if (objArr != null && objArr.length == 1) {
                            return com.mob.tools.b.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue());
                        }
                        throw new Throwable("params illegal: " + objArr);
                    } else if ("gstmpts".equals(str)) {
                        if (objArr != null && objArr.length == 1) {
                            return com.mob.tools.b.c.a(this.a).d().a((String) objArr[0]);
                        }
                        throw new Throwable("params illegal: " + objArr);
                    } else if ("gscsz".equals(str)) {
                        return com.mob.tools.b.c.a(this.a).d().C();
                    } else {
                        if ("gcrie".equals(str)) {
                            return com.mob.tools.b.c.a(this.a).d().c(false);
                        }
                        if ("gcriefce".equals(str)) {
                            if (objArr != null && objArr.length == 1) {
                                return com.mob.tools.b.c.a(this.a).d().c(((Boolean) objArr[0]).booleanValue());
                            }
                            throw new Throwable("params illegal: " + objArr);
                        } else if ("gcrnm".equals(str)) {
                            return com.mob.tools.b.c.a(this.a).d().d(false);
                        } else {
                            if ("gcrnmfce".equals(str)) {
                                if (objArr != null && objArr.length == 1) {
                                    return com.mob.tools.b.c.a(this.a).d().d(((Boolean) objArr[0]).booleanValue());
                                }
                                throw new Throwable("params illegal: " + objArr);
                            } else if ("gsnmd".equals(str)) {
                                return com.mob.tools.b.c.a(this.a).d().S();
                            } else {
                                if ("gsnmdfp".equals(str)) {
                                    if (objArr != null && objArr.length == 1) {
                                        return com.mob.tools.b.c.a(this.a).d().c((String) objArr[0]);
                                    }
                                    throw new Throwable("params illegal: " + objArr);
                                } else if ("gneyp".equals(str)) {
                                    return com.mob.tools.b.c.a(this.a).d().f(false);
                                } else {
                                    if ("gneypnw".equals(str)) {
                                        return com.mob.tools.b.c.a(this.a).d().D();
                                    }
                                    if ("gneypfce".equals(str)) {
                                        if (objArr != null && objArr.length == 1) {
                                            return com.mob.tools.b.c.a(this.a).d().f(((Boolean) objArr[0]).booleanValue());
                                        }
                                        throw new Throwable("params illegal: " + objArr);
                                    } else if ("cknavbl".equals(str)) {
                                        return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().G());
                                    } else {
                                        if ("gnktpfs".equals(str)) {
                                            return com.mob.tools.b.c.a(this.a).d().E();
                                        }
                                        if ("gdtlnktpfs".equals(str)) {
                                            return com.mob.tools.b.c.a(this.a).d().F();
                                        }
                                        if ("gdvk".equals(str)) {
                                            return com.mob.tools.b.c.a(this.a).d().Q();
                                        }
                                        if ("gdvkfc".equals(str)) {
                                            if (objArr != null && objArr.length == 1) {
                                                return com.mob.tools.b.c.a(this.a).d().g(((Boolean) objArr[0]).booleanValue());
                                            }
                                            throw new Throwable("params illegal: " + objArr);
                                        } else if ("gpnmmt".equals(str)) {
                                            return com.mob.tools.b.c.a(this.a).d().U();
                                        } else {
                                            if ("gpnmfp".equals(str)) {
                                                if (objArr != null && objArr.length == 1) {
                                                    return com.mob.tools.b.c.a(this.a).d().d((String) objArr[0]);
                                                }
                                                throw new Throwable("params illegal: " + objArr);
                                            } else if ("gia".equals(str)) {
                                                if (objArr != null && objArr.length == 1) {
                                                    return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), false);
                                                }
                                                throw new Throwable("params illegal: " + objArr);
                                            } else if ("giafce".equals(str)) {
                                                if (objArr != null && objArr.length == 2) {
                                                    return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), ((Boolean) objArr[1]).booleanValue());
                                                }
                                                throw new Throwable("params illegal: " + objArr);
                                            } else if ("gsl".equals(str)) {
                                                return com.mob.tools.b.c.a(this.a).d().P();
                                            } else {
                                                if ("gscpt".equals(str)) {
                                                    return com.mob.tools.b.c.a(this.a).d().R();
                                                }
                                                if ("gavti".equals(str)) {
                                                    return com.mob.tools.b.c.a(this.a).d().j();
                                                }
                                                if ("glctn".equals(str)) {
                                                    if (objArr != null && objArr.length == 3) {
                                                        return com.mob.tools.b.c.a(this.a).d().a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue());
                                                    }
                                                    throw new Throwable("params illegal: " + objArr);
                                                } else if ("gtecloc".equals(str)) {
                                                    return com.mob.tools.b.c.a(this.a).d().p();
                                                } else {
                                                    if ("gnbclin".equals(str)) {
                                                        return com.mob.tools.b.c.a(this.a).d().q();
                                                    }
                                                    if ("gdvtp".equals(str)) {
                                                        return com.mob.tools.b.c.a(this.a).d().o();
                                                    }
                                                    if ("wmcwi".equals(str)) {
                                                        return com.mob.tools.b.c.a(this.a).d().r();
                                                    }
                                                    if ("ipgist".equals(str)) {
                                                        if (objArr != null && objArr.length == 1) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().b((String) objArr[0]));
                                                        }
                                                        throw new Throwable("params illegal: " + objArr);
                                                    } else if ("gcuin".equals(str)) {
                                                        return com.mob.tools.b.c.a(this.a).d().w();
                                                    } else {
                                                        if ("gtydvin".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().x();
                                                        }
                                                        if ("gqmkn".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().y();
                                                        }
                                                        if ("gszin".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().z();
                                                        }
                                                        if ("gmrin".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().A();
                                                        }
                                                        if ("gmivsn".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().k();
                                                        }
                                                        if ("cx".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().b());
                                                        }
                                                        if ("ckpd".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().c());
                                                        }
                                                        if ("ubenbl".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().h());
                                                        }
                                                        if ("dvenbl".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().g());
                                                        }
                                                        if ("ckua".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().f());
                                                        }
                                                        if ("vnmt".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().e());
                                                        }
                                                        if ("degb".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().d());
                                                        }
                                                        if ("iwpxy".equals(str)) {
                                                            return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().i());
                                                        }
                                                        if ("gflv".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().J();
                                                        }
                                                        if ("gbsbd".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().K();
                                                        }
                                                        if ("gbfspy".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().L();
                                                        }
                                                        if ("gbplfo".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().M();
                                                        }
                                                        if ("gdntp".equals(str)) {
                                                            return Integer.valueOf(com.mob.tools.b.c.a(this.a).d().H());
                                                        }
                                                        if ("qritsvc".equals(str)) {
                                                            if (objArr != null && objArr.length == 2) {
                                                                int intValue4 = ((Integer) objArr[1]).intValue();
                                                                return com.mob.tools.b.c.a(this.a).d().a((Intent) objArr[0], intValue4);
                                                            }
                                                            throw new Throwable("params illegal: " + objArr);
                                                        } else if ("rsaciy".equals(str)) {
                                                            if (objArr != null && objArr.length == 2) {
                                                                int intValue5 = ((Integer) objArr[1]).intValue();
                                                                return com.mob.tools.b.c.a(this.a).d().b((Intent) objArr[0], intValue5);
                                                            }
                                                            throw new Throwable("params illegal: " + objArr);
                                                        } else if ("gpgif".equals(str)) {
                                                            if (objArr != null && objArr.length == 2) {
                                                                int intValue6 = ((Integer) objArr[1]).intValue();
                                                                return com.mob.tools.b.c.a(this.a).d().a(false, 0, (String) objArr[0], intValue6);
                                                            }
                                                            throw new Throwable("params illegal: " + objArr);
                                                        } else if ("gpgiffcin".equals(str)) {
                                                            if (objArr != null && objArr.length == 3) {
                                                                int intValue7 = ((Integer) objArr[2]).intValue();
                                                                return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], intValue7);
                                                            }
                                                            throw new Throwable("params illegal: " + objArr);
                                                        } else if ("gpgifstrg".equals(str)) {
                                                            if (objArr != null && objArr.length == 3) {
                                                                int intValue8 = ((Integer) objArr[2]).intValue();
                                                                return com.mob.tools.b.c.a(this.a).d().a(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], intValue8);
                                                            }
                                                            throw new Throwable("params illegal: " + objArr);
                                                        } else if ("giads".equals(str)) {
                                                            return com.mob.tools.b.c.a(this.a).d().N();
                                                        } else {
                                                            if ("gdvda".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ab();
                                                            }
                                                            if ("gdvdtnas".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ac();
                                                            }
                                                            if ("galtut".equals(str)) {
                                                                return Long.valueOf(com.mob.tools.b.c.a(this.a).d().ad());
                                                            }
                                                            if ("gdvme".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ae();
                                                            }
                                                            if ("gcrup".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().af();
                                                            }
                                                            if ("gcifm".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ag();
                                                            }
                                                            if ("godm".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ah();
                                                            }
                                                            if ("godhm".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ai();
                                                            }
                                                            if ("galdm".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().aj();
                                                            }
                                                            if ("gtaif".equals(str)) {
                                                                return com.mob.tools.b.c.a(this.a).d().ak();
                                                            }
                                                            if ("gtaifprm".equals(str)) {
                                                                if (objArr != null && objArr.length == 2) {
                                                                    int intValue9 = ((Integer) objArr[1]).intValue();
                                                                    return com.mob.tools.b.c.a(this.a).d().a((String) objArr[0], intValue9);
                                                                }
                                                                throw new Throwable("params illegal: " + objArr);
                                                            } else if ("gtaifprmfce".equals(str)) {
                                                                if (objArr != null && objArr.length == 3) {
                                                                    int intValue10 = ((Integer) objArr[2]).intValue();
                                                                    return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), (String) objArr[1], intValue10);
                                                                }
                                                                throw new Throwable("params illegal: " + objArr);
                                                            } else if ("gtbdt".equals(str)) {
                                                                return Long.valueOf(com.mob.tools.b.c.a(this.a).d().am());
                                                            } else {
                                                                if ("gtscnin".equals(str)) {
                                                                    return Double.valueOf(com.mob.tools.b.c.a(this.a).d().an());
                                                                }
                                                                if ("gtscnppi".equals(str)) {
                                                                    return Integer.valueOf(com.mob.tools.b.c.a(this.a).d().ao());
                                                                }
                                                                if ("ishmos".equals(str)) {
                                                                    return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().ap());
                                                                }
                                                                if ("gthmosv".equals(str)) {
                                                                    return com.mob.tools.b.c.a(this.a).d().aq();
                                                                }
                                                                if ("gthmosdtlv".equals(str)) {
                                                                    return com.mob.tools.b.c.a(this.a).d().ar();
                                                                }
                                                                if ("gthmpmst".equals(str)) {
                                                                    return Integer.valueOf(com.mob.tools.b.c.a(this.a).d().as());
                                                                }
                                                                if ("gthmepmst".equals(str)) {
                                                                    return Integer.valueOf(com.mob.tools.b.c.a(this.a).d().at());
                                                                }
                                                                if ("gtinnerlangmt".equals(str)) {
                                                                    return com.mob.tools.b.c.a(this.a).d().au();
                                                                }
                                                                if ("gtgramgendt".equals(str)) {
                                                                    return Integer.valueOf(com.mob.tools.b.c.a(this.a).d().av());
                                                                }
                                                                if ("gtelcmefce".equals(str)) {
                                                                    return com.mob.tools.b.c.a(this.a).d().a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
                                                                } else if ("gtmwfo".equals(str)) {
                                                                    return com.mob.tools.b.c.a(this.a).d().e(false);
                                                                } else {
                                                                    if ("wmcwifce".equals(str)) {
                                                                        if (objArr != null && objArr.length == 1) {
                                                                            return com.mob.tools.b.c.a(this.a).d().e(((Boolean) objArr[0]).booleanValue());
                                                                        }
                                                                        throw new Throwable("params illegal: " + objArr);
                                                                    } else if ("gtaifok".equals(str)) {
                                                                        return com.mob.tools.b.c.a(this.a).d().al();
                                                                    } else {
                                                                        if ("gtmcdi".equals(str)) {
                                                                            return com.mob.tools.b.c.a(this.a).d().a(false);
                                                                        }
                                                                        if ("gtmcdifce".equals(str)) {
                                                                            if (objArr != null && objArr.length == 1) {
                                                                                return com.mob.tools.b.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue());
                                                                            }
                                                                            throw new Throwable("params illegal: " + objArr);
                                                                        } else if ("gtmbcdi".equals(str)) {
                                                                            return com.mob.tools.b.c.a(this.a).d().b(false);
                                                                        } else {
                                                                            if ("gtmbcdifce".equals(str)) {
                                                                                if (objArr != null && objArr.length == 1) {
                                                                                    return com.mob.tools.b.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue());
                                                                                }
                                                                                throw new Throwable("params illegal: " + objArr);
                                                                            } else if ("miwpy".equals(str)) {
                                                                                return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().i());
                                                                            } else {
                                                                                if ("gtmnbclfo".equals(str)) {
                                                                                    return com.mob.tools.b.c.a(this.a).d().q();
                                                                                }
                                                                                if ("ctedebbing".equals(str)) {
                                                                                    return Boolean.valueOf(com.mob.tools.b.c.a(this.a).d().aw());
                                                                                }
                                                                                if ("gteacifo".equals(str)) {
                                                                                    return com.mob.tools.b.c.a(this.a).d().ax();
                                                                                }
                                                                                if ("gtdm".equals(str)) {
                                                                                    if (objArr != null && objArr.length == 1) {
                                                                                        return com.mob.tools.b.c.a(this.a).d().h(((Boolean) objArr[0]).booleanValue());
                                                                                    }
                                                                                    throw new Throwable("params illegal: " + objArr);
                                                                                } else if ("gtlstactme".equals(str)) {
                                                                                    if (objArr != null && objArr.length == 1) {
                                                                                        return Long.valueOf(com.mob.tools.b.c.a(this.a).d().f((String) objArr[0]));
                                                                                    }
                                                                                    throw new Throwable("params illegal: " + objArr);
                                                                                } else {
                                                                                    return null;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        public RequestBuilder isRooted() {
            this.b.add(new a("cird", new Object[0]));
            return this;
        }

        public RequestBuilder getSSID() {
            this.b.add(new a("gsimt", new Object[0]));
            return this;
        }

        public RequestBuilder getSSIDForce(boolean z) {
            this.b.add(new a("gsimtfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getBssid() {
            this.b.add(new a("gbsi", new Object[0]));
            return this;
        }

        public RequestBuilder getBssidForce(boolean z) {
            this.b.add(new a("gbsifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getSystemProperties(String str) {
            this.b.add(new a("gstmpts", new Object[]{str}));
            return this;
        }

        public RequestBuilder getScreenSize() {
            this.b.add(new a("gscsz", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrier() {
            this.b.add(new a("gcrie", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierForce(boolean z) {
            this.b.add(new a("gcriefce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getCarrierName() {
            this.b.add(new a("gcrnm", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierNameForce(boolean z) {
            this.b.add(new a("gcrnmfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getSignMD5() {
            this.b.add(new a("gsnmd", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5ForPkg(String str) {
            this.b.add(new a("gsnmdfp", new Object[]{str}));
            return this;
        }

        @Deprecated
        public RequestBuilder getNetworkType() {
            this.b.add(new a("gneyp", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeNew() {
            this.b.add(new a("gneypnw", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForce(boolean z) {
            this.b.add(new a("gneypfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder checkNetworkAvailable() {
            this.b.add(new a("cknavbl", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForStatic() {
            this.b.add(new a("gnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getDetailNetworkTypeForStatic() {
            this.b.add(new a("gdtlnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKey() {
            this.b.add(new a("gdvk", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKeyFromCache(boolean z) {
            this.b.add(new a("gdvkfc", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getAppName() {
            this.b.add(new a("gpnmmt", new Object[0]));
            return this;
        }

        public RequestBuilder getAppNameForPkg(String str) {
            this.b.add(new a("gpnmfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getIA(boolean z) {
            this.b.add(new a("gia", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getIAForce(boolean z, boolean z2) {
            this.b.add(new a("giafce", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}));
            return this;
        }

        public RequestBuilder getSA() {
            this.b.add(new a("gsl", new Object[0]));
            return this;
        }

        public RequestBuilder getAdvertisingID() {
            this.b.add(new a("gavti", new Object[0]));
            return this;
        }

        public RequestBuilder getLocation(int i, int i2, boolean z) {
            this.b.add(new a("glctn", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getCLoc() {
            this.b.add(new a("gtecloc", new Object[0]));
            return this;
        }

        public RequestBuilder getNeighboringCellInfo() {
            this.b.add(new a("gnbclin", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceType() {
            this.b.add(new a("gdvtp", new Object[0]));
            return this;
        }

        public RequestBuilder getCurrentWifiInfo() {
            this.b.add(new a("wmcwi", new Object[0]));
            return this;
        }

        public RequestBuilder isPackageInstalled(String str) {
            this.b.add(new a("ipgist", new Object[]{str}));
            return this;
        }

        public RequestBuilder getCPUInfo() {
            this.b.add(new a("gcuin", new Object[0]));
            return this;
        }

        public RequestBuilder getTTYDriversInfo() {
            this.b.add(new a("gtydvin", new Object[0]));
            return this;
        }

        public RequestBuilder getQemuKernel() {
            this.b.add(new a("gqmkn", new Object[0]));
            return this;
        }

        public RequestBuilder getSizeInfo() {
            this.b.add(new a("gszin", new Object[0]));
            return this;
        }

        public RequestBuilder getMemoryInfo() {
            this.b.add(new a("gmrin", new Object[0]));
            return this;
        }

        public RequestBuilder getMIUIVersion() {
            this.b.add(new a("gmivsn", new Object[0]));
            return this;
        }

        public RequestBuilder cx() {
            this.b.add(new a("cx", new Object[0]));
            return this;
        }

        public RequestBuilder checkPad() {
            this.b.add(new a("ckpd", new Object[0]));
            return this;
        }

        public RequestBuilder usbEnable() {
            this.b.add(new a("ubenbl", new Object[0]));
            return this;
        }

        public RequestBuilder devEnable() {
            this.b.add(new a("dvenbl", new Object[0]));
            return this;
        }

        public RequestBuilder checkUA() {
            this.b.add(new a("ckua", new Object[0]));
            return this;
        }

        public RequestBuilder vpn() {
            this.b.add(new a("vnmt", new Object[0]));
            return this;
        }

        public RequestBuilder debugable() {
            this.b.add(new a("degb", new Object[0]));
            return this;
        }

        public RequestBuilder isWifiProxy() {
            this.b.add(new a("iwpxy", new Object[0]));
            return this;
        }

        public RequestBuilder getFlavor() {
            this.b.add(new a("gflv", new Object[0]));
            return this;
        }

        public RequestBuilder getBaseband() {
            this.b.add(new a("gbsbd", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardFromSysProperty() {
            this.b.add(new a("gbfspy", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardPlatform() {
            this.b.add(new a("gbplfo", new Object[0]));
            return this;
        }

        public RequestBuilder getDataNtType() {
            this.b.add(new a("gdntp", new Object[0]));
            return this;
        }

        public RequestBuilder queryIntentServices(Intent intent, int i) {
            this.b.add(new a("qritsvc", new Object[]{intent, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder resolveActivity(Intent intent, int i) {
            this.b.add(new a("rsaciy", new Object[]{intent, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getPInfo(String str, int i) {
            this.b.add(new a("gpgif", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getPInfoForce(boolean z, String str, int i) {
            this.b.add(new a("gpgiffcin", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getPInfoStrategy(int i, String str, int i2) {
            this.b.add(new a("gpgifstrg", new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2)}));
            return this;
        }

        public RequestBuilder getIPAddress() {
            this.b.add(new a("giads", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceData() {
            this.b.add(new a("gdvda", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceDataNotAES() {
            this.b.add(new a("gdvdtnas", new Object[0]));
            return this;
        }

        public RequestBuilder getAppLastUpdateTime() {
            this.b.add(new a("galtut", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceName() {
            this.b.add(new a("gdvme", new Object[0]));
            return this;
        }

        public RequestBuilder getCgroup() {
            this.b.add(new a("gcrup", new Object[0]));
            return this;
        }

        public RequestBuilder getCInfo() {
            this.b.add(new a("gcifm", new Object[0]));
            return this;
        }

        public RequestBuilder getOD() {
            this.b.add(new a("godm", new Object[0]));
            return this;
        }

        public RequestBuilder getODH() {
            this.b.add(new a("godhm", new Object[0]));
            return this;
        }

        public RequestBuilder getALLD() {
            this.b.add(new a("galdm", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfo() {
            this.b.add(new a("gtaif", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfoForPkg(String str, int i) {
            this.b.add(new a("gtaifprm", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getAInfoForPkgForce(boolean z, String str, int i) {
            this.b.add(new a("gtaifprmfce", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getBdT() {
            this.b.add(new a("gtbdt", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenInch() {
            this.b.add(new a("gtscnin", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenPpi() {
            this.b.add(new a("gtscnppi", new Object[0]));
            return this;
        }

        public RequestBuilder isHmOs() {
            this.b.add(new a("ishmos", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsVer() {
            this.b.add(new a("gthmosv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsDetailedVer() {
            this.b.add(new a("gthmosdtlv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmPMState() {
            this.b.add(new a("gthmpmst", new Object[0]));
            return this;
        }

        public RequestBuilder getHmEPMState() {
            this.b.add(new a("gthmepmst", new Object[0]));
            return this;
        }

        public RequestBuilder getInnerAppLanguage() {
            this.b.add(new a("gtinnerlangmt", new Object[0]));
            return this;
        }

        public RequestBuilder getGrammaticalGender() {
            this.b.add(new a("gtgramgendt", new Object[0]));
            return this;
        }

        public RequestBuilder getPosCommForce(int i, int i2, boolean z, boolean z2) {
            this.b.add(new a("gtelcmefce", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)}));
            return this;
        }

        public RequestBuilder getMwfo() {
            this.b.add(new a("gtmwfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMwfoForce(boolean z) {
            this.b.add(new a("wmcwifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMwlfo() {
            this.b.add(new a("gtaifok", new Object[0]));
            return this;
        }

        public RequestBuilder getMcdi() {
            this.b.add(new a("gtmcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMcdiForce(boolean z) {
            this.b.add(new a("gtmcdifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMbcdi() {
            this.b.add(new a("gtmbcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdiForce(boolean z) {
            this.b.add(new a("gtmbcdifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder isMwpy() {
            this.b.add(new a("miwpy", new Object[0]));
            return this;
        }

        public RequestBuilder getMnbclfo() {
            this.b.add(new a("gtmnbclfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMpfo(String str, int i) {
            this.b.add(new a("gmpfo", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getMpfof(boolean z, String str, int i) {
            this.b.add(new a("gmpfofce", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getMpfos(int i, String str, int i2) {
            this.b.add(new a("getMpfos", new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2)}));
            return this;
        }

        public RequestBuilder checkDebbing() {
            this.b.add(new a("ctedebbing", new Object[0]));
            return this;
        }

        public RequestBuilder getACIfo() {
            this.b.add(new a("gteacifo", new Object[0]));
            return this;
        }

        public RequestBuilder getDM(boolean z) {
            this.b.add(new a("gtdm", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getLATime(String str) {
            this.b.add(new a("gtlstactme", new Object[]{str}));
            return this;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class DHResponse {
        private String A;
        private Object C;
        private ArrayList<HashMap<String, Object>> D;
        private String E;
        private HashMap<String, Object> F;
        private HashMap<String, Object> H;
        private ArrayList<ArrayList<String>> I;
        private String J;
        private HashMap<String, HashMap<String, Long>> K;
        private HashMap<String, Long> L;
        private String M;
        private boolean N;
        private boolean O;
        private boolean P;
        private boolean Q;
        private boolean R;
        private boolean S;
        private boolean T;
        private boolean U;
        private String V;
        private String W;
        private String X;
        private String Y;
        private int Z;
        private boolean a;
        private String aA;
        private int aB;
        private int aC;
        private String aD;
        private int aE;
        private HashMap<String, Object> aG;
        private ArrayList<HashMap<String, Object>> aI;
        private String aJ;
        private String aL;
        private boolean aN;
        private ArrayList<HashMap<String, Object>> aO;
        private boolean aS;
        private ArrayList<HashMap<String, Object>> aT;
        private String aU;
        private String af;
        private String ag;
        private String ah;
        private long ai;
        private String aj;
        private String ak;
        private String al;
        private String am;
        private String an;
        private HashMap<String, Object> ao;
        private ApplicationInfo ap;
        private String as;
        private String at;
        private String au;
        private long av;
        private double aw;
        private int ax;
        private boolean ay;
        private String az;
        private String b;
        private String d;
        private String g;
        private String h;
        private String j;
        private String l;
        private String n;
        private String o;
        private boolean q;
        private String r;
        private String s;
        private String t;
        private String v;
        private ArrayList<HashMap<String, String>> z;
        private LinkedList<String> c = new LinkedList<>();
        private LinkedList<String> e = new LinkedList<>();
        private LinkedList<String> f = new LinkedList<>();
        private LinkedList<String> i = new LinkedList<>();
        private LinkedList<String> k = new LinkedList<>();
        private LinkedList<String> m = new LinkedList<>();
        private LinkedList<String> p = new LinkedList<>();
        private LinkedList<String> u = new LinkedList<>();
        private LinkedList<String> w = new LinkedList<>();
        private LinkedList<ArrayList<HashMap<String, String>>> x = new LinkedList<>();
        private LinkedList<ArrayList<HashMap<String, String>>> y = new LinkedList<>();
        private LinkedList<Location> B = new LinkedList<>();
        private LinkedList<Boolean> G = new LinkedList<>();
        private LinkedList<List<ResolveInfo>> aa = new LinkedList<>();
        private LinkedList<ResolveInfo> ab = new LinkedList<>();
        private LinkedList<PackageInfo> ac = new LinkedList<>();
        private LinkedList<PackageInfo> ad = new LinkedList<>();
        private LinkedList<PackageInfo> ae = new LinkedList<>();
        private LinkedList<ApplicationInfo> aq = new LinkedList<>();
        private LinkedList<ApplicationInfo> ar = new LinkedList<>();
        private LinkedList<List> aF = new LinkedList<>();
        private LinkedList<HashMap<String, Object>> aH = new LinkedList<>();
        private LinkedList<String> aK = new LinkedList<>();
        private LinkedList<String> aM = new LinkedList<>();
        private LinkedList<Object> aP = new LinkedList<>();
        private LinkedList<Object> aQ = new LinkedList<>();
        private LinkedList<Object> aR = new LinkedList<>();
        private LinkedList<Long> aV = new LinkedList<>();

        public String getDeviceId() {
            return null;
        }

        public String getIMEI() {
            return null;
        }

        public String getIMSI() {
            return null;
        }

        public boolean getSdcardState() {
            return false;
        }

        public String getSerialno() {
            return null;
        }

        public String getSimSerialNumber() {
            return null;
        }

        public Activity getTopActivity() {
            return null;
        }

        public String[] queryIMEI() {
            return null;
        }

        public String[] queryIMSI() {
            return null;
        }

        void a(String str, Object obj) throws Throwable {
            a(str, obj, false);
        }

        void a(String str, Object obj, boolean z) throws Throwable {
            if ("gmpfo".equals(str)) {
                LinkedList<Object> linkedList = this.aP;
                if (z) {
                    obj = null;
                }
                linkedList.add(obj);
            } else if ("gmpfofce".equals(str)) {
                LinkedList<Object> linkedList2 = this.aQ;
                if (z) {
                    obj = null;
                }
                linkedList2.add(obj);
            } else if ("getMpfos".equals(str)) {
                LinkedList<Object> linkedList3 = this.aR;
                if (z) {
                    obj = null;
                }
                linkedList3.add(obj);
            } else {
                boolean z2 = false;
                z2 = false;
                if ("cird".equals(str)) {
                    this.a = z ? false : ((Boolean) obj).booleanValue();
                } else if ("gsimt".equals(str)) {
                    this.b = z ? null : (String) obj;
                } else if ("gsimtfce".equals(str)) {
                    this.c.add(z ? null : (String) obj);
                } else if ("gbsi".equals(str)) {
                    this.d = z ? null : (String) obj;
                } else if ("gbsifce".equals(str)) {
                    this.e.add(z ? null : (String) obj);
                } else if ("gstmpts".equals(str)) {
                    this.f.add(z ? null : (String) obj);
                } else if ("gscsz".equals(str)) {
                    this.g = z ? null : (String) obj;
                } else if ("gcrie".equals(str)) {
                    this.h = z ? null : (String) obj;
                } else if ("gcriefce".equals(str)) {
                    this.i.add(z ? null : (String) obj);
                } else if ("gcrnm".equals(str)) {
                    this.j = z ? null : (String) obj;
                } else if ("gcrnmfce".equals(str)) {
                    this.k.add(z ? null : (String) obj);
                } else if ("gsnmd".equals(str)) {
                    this.l = z ? null : (String) obj;
                } else if ("gsnmdfp".equals(str)) {
                    this.m.add(z ? null : (String) obj);
                } else if ("gneyp".equals(str)) {
                    this.n = z ? null : (String) obj;
                } else if ("gneypnw".equals(str)) {
                    this.o = z ? null : (String) obj;
                } else if ("gneypfce".equals(str)) {
                    this.p.add(z ? null : (String) obj);
                } else if ("cknavbl".equals(str)) {
                    this.q = z ? false : ((Boolean) obj).booleanValue();
                } else if ("gnktpfs".equals(str)) {
                    this.r = z ? null : (String) obj;
                } else if ("gdtlnktpfs".equals(str)) {
                    this.s = z ? null : (String) obj;
                } else if ("gdvk".equals(str)) {
                    this.t = z ? null : (String) obj;
                } else if ("gdvkfc".equals(str)) {
                    this.u.add(z ? null : (String) obj);
                } else if ("gpnmmt".equals(str)) {
                    this.v = z ? null : (String) obj;
                } else if ("gpnmfp".equals(str)) {
                    this.w.add(z ? null : (String) obj);
                } else if ("gia".equals(str)) {
                    this.x.add(z ? null : (ArrayList) obj);
                } else if ("giafce".equals(str)) {
                    this.y.add(z ? null : (ArrayList) obj);
                } else if ("gsl".equals(str)) {
                    this.z = z ? null : (ArrayList) obj;
                } else if ("gavti".equals(str)) {
                    this.A = z ? null : (String) obj;
                } else if ("glctn".equals(str)) {
                    this.B.add(z ? null : (Location) obj);
                } else if ("gtecloc".equals(str)) {
                    if (z) {
                        obj = null;
                    }
                    this.C = obj;
                } else if ("gnbclin".equals(str)) {
                    this.D = z ? null : (ArrayList) obj;
                } else if ("gdvtp".equals(str)) {
                    this.E = z ? null : (String) obj;
                } else if ("wmcwi".equals(str)) {
                    this.F = z ? null : (HashMap) obj;
                } else if ("ipgist".equals(str)) {
                    this.G.add(Boolean.valueOf(z ? false : ((Boolean) obj).booleanValue()));
                } else if ("gcuin".equals(str)) {
                    this.H = z ? null : (HashMap) obj;
                } else if ("gtydvin".equals(str)) {
                    this.I = z ? null : (ArrayList) obj;
                } else if ("gqmkn".equals(str)) {
                    this.J = z ? null : (String) obj;
                } else if ("gszin".equals(str)) {
                    this.K = z ? null : (HashMap) obj;
                } else if ("gmrin".equals(str)) {
                    this.L = z ? null : (HashMap) obj;
                } else if ("gmivsn".equals(str)) {
                    this.M = z ? null : (String) obj;
                } else if ("cx".equals(str)) {
                    this.N = z ? false : ((Boolean) obj).booleanValue();
                } else if ("ckpd".equals(str)) {
                    this.O = z ? false : ((Boolean) obj).booleanValue();
                } else if ("ubenbl".equals(str)) {
                    this.P = z ? false : ((Boolean) obj).booleanValue();
                } else if ("dvenbl".equals(str)) {
                    this.Q = z ? false : ((Boolean) obj).booleanValue();
                } else if ("ckua".equals(str)) {
                    this.R = z ? false : ((Boolean) obj).booleanValue();
                } else if ("vnmt".equals(str)) {
                    this.S = z ? false : ((Boolean) obj).booleanValue();
                } else if ("degb".equals(str)) {
                    this.T = z ? false : ((Boolean) obj).booleanValue();
                } else if ("iwpxy".equals(str)) {
                    this.U = z ? false : ((Boolean) obj).booleanValue();
                } else if ("gflv".equals(str)) {
                    this.V = z ? null : (String) obj;
                } else if ("gbsbd".equals(str)) {
                    this.W = z ? null : (String) obj;
                } else if ("gbfspy".equals(str)) {
                    this.X = z ? null : (String) obj;
                } else if ("gbplfo".equals(str)) {
                    this.Y = z ? null : (String) obj;
                } else if ("gdntp".equals(str)) {
                    this.Z = z ? 0 : ((Integer) obj).intValue();
                } else if ("qritsvc".equals(str)) {
                    this.aa.add(z ? null : (List) obj);
                } else if ("rsaciy".equals(str)) {
                    this.ab.add(z ? null : (ResolveInfo) obj);
                } else if ("gpgif".equals(str)) {
                    this.ac.add(z ? null : (PackageInfo) obj);
                } else if ("gpgiffcin".equals(str)) {
                    this.ad.add(z ? null : (PackageInfo) obj);
                } else if ("gpgifstrg".equals(str)) {
                    this.ae.add(z ? null : (PackageInfo) obj);
                } else if ("giads".equals(str)) {
                    this.af = z ? null : (String) obj;
                } else if ("gdvda".equals(str)) {
                    this.ag = z ? null : (String) obj;
                } else if ("gdvdtnas".equals(str)) {
                    this.ah = z ? null : (String) obj;
                } else {
                    if ("galtut".equals(str)) {
                        this.ai = z ? 0L : ((Long) obj).longValue();
                    } else if ("gdvme".equals(str)) {
                        this.aj = z ? null : (String) obj;
                    } else if ("gcrup".equals(str)) {
                        this.ak = z ? null : (String) obj;
                    } else if ("gcifm".equals(str)) {
                        this.al = z ? null : (String) obj;
                    } else if ("godm".equals(str)) {
                        this.am = z ? null : (String) obj;
                    } else if ("godhm".equals(str)) {
                        this.an = z ? null : (String) obj;
                    } else if ("galdm".equals(str)) {
                        this.ao = z ? null : (HashMap) obj;
                    } else if ("gtaif".equals(str)) {
                        this.ap = z ? null : (ApplicationInfo) obj;
                    } else if ("gtaifprm".equals(str)) {
                        this.aq.add(z ? null : (ApplicationInfo) obj);
                    } else if ("gtaifprmfce".equals(str)) {
                        this.ar.add(z ? null : (ApplicationInfo) obj);
                    } else if ("gtbdt".equals(str)) {
                        this.av = z ? 0L : ((Long) obj).longValue();
                    } else if ("gtscnin".equals(str)) {
                        this.aw = z ? 0.0d : ((Double) obj).doubleValue();
                    } else if ("gtscnppi".equals(str)) {
                        this.ax = z ? 0 : ((Integer) obj).intValue();
                    } else if ("ishmos".equals(str)) {
                        this.ay = z ? false : ((Boolean) obj).booleanValue();
                    } else if ("gthmosv".equals(str)) {
                        this.az = z ? null : (String) obj;
                    } else if ("gthmosdtlv".equals(str)) {
                        this.aA = z ? null : (String) obj;
                    } else {
                        if ("gthmpmst".equals(str)) {
                            this.aB = z ? -1 : ((Integer) obj).intValue();
                        } else if ("gthmepmst".equals(str)) {
                            this.aC = z ? -1 : ((Integer) obj).intValue();
                        } else if ("gtinnerlangmt".equals(str)) {
                            this.aD = z ? null : (String) obj;
                        } else if ("gtgramgendt".equals(str)) {
                            this.aE = z ? 0 : ((Integer) obj).intValue();
                        } else if ("gtelcmefce".equals(str)) {
                            this.aF.add(z ? null : (List) obj);
                        } else if ("gtmwfo".equals(str)) {
                            this.aG = z ? null : (HashMap) obj;
                        } else if ("wmcwifce".equals(str)) {
                            this.aH.add(z ? null : (HashMap) obj);
                        } else if ("gtaifok".equals(str)) {
                            this.aI = z ? null : (ArrayList) obj;
                        } else if ("gtmcdi".equals(str)) {
                            this.aJ = z ? null : (String) obj;
                        } else if ("gtmcdifce".equals(str)) {
                            this.aK.add(z ? null : (String) obj);
                        } else if ("gtmbcdi".equals(str)) {
                            this.aL = z ? null : (String) obj;
                        } else if ("gtmbcdifce".equals(str)) {
                            this.aM.add(z ? null : (String) obj);
                        } else if ("miwpy".equals(str)) {
                            this.aN = z ? false : ((Boolean) obj).booleanValue();
                        } else if ("gtmnbclfo".equals(str)) {
                            this.aO = z ? null : (ArrayList) obj;
                        } else if ("ctedebbing".equals(str)) {
                            if (!z && ((Boolean) obj).booleanValue()) {
                                z2 = true;
                            }
                            this.aS = z2;
                        } else if ("gteacifo".equals(str)) {
                            this.aT = z ? null : (ArrayList) obj;
                        } else if ("gtdm".equals(str)) {
                            this.aU = z ? null : (String) obj;
                        } else if ("gtlstactme".equals(str)) {
                            this.aV.add(Long.valueOf(z ? -1L : ((Long) obj).longValue()));
                        } else {
                            throw new Throwable("Unknown name to set: " + str + ", value: " + obj);
                        }
                    }
                }
            }
        }

        public boolean isRooted() {
            return this.a;
        }

        public String getSSID() {
            return this.b;
        }

        public String getSSIDForce(int... iArr) {
            return (String) a(this.c, (Object) null, iArr);
        }

        public String getBssid() {
            return this.d;
        }

        public String getBssidForce(int... iArr) {
            return (String) a(this.e, (Object) null, iArr);
        }

        public String getSystemProperties(int... iArr) {
            return (String) a(this.f, (Object) null, iArr);
        }

        public String getScreenSize() {
            return this.g;
        }

        public String getCarrier() {
            return this.h;
        }

        public String getCarrierForce(int... iArr) {
            return (String) a(this.i, ErrorCodeUtil.ERROR_UNKNOWN, iArr);
        }

        public String getCarrierName() {
            return this.j;
        }

        public String getCarrierNameForce(int... iArr) {
            return (String) a(this.k, (Object) null, iArr);
        }

        public String getSignMD5() {
            return this.l;
        }

        public String getSignMD5ForPkg(int... iArr) {
            return (String) a(this.m, (Object) null, iArr);
        }

        public String getNetworkType() {
            return this.n;
        }

        public String getNetworkTypeNew() {
            return this.o;
        }

        public String getNetworkTypeForce(int... iArr) {
            return (String) a(this.p, s.a("004eAdk>ef"), iArr);
        }

        public boolean checkNetworkAvailable() {
            return this.q;
        }

        public String getNetworkTypeForStatic() {
            return this.r;
        }

        public String getDetailNetworkTypeForStatic() {
            return this.s;
        }

        public String getDeviceKey() {
            return this.t;
        }

        public String getDeviceKeyFromCache(int... iArr) {
            return (String) a(this.u, (Object) null, iArr);
        }

        public String getAppName() {
            return this.v;
        }

        public String getAppNameForPkg(int... iArr) {
            return (String) a(this.w, (Object) null, iArr);
        }

        public ArrayList<HashMap<String, String>> getIA(int... iArr) {
            return (ArrayList) a(this.x, new ArrayList(), iArr);
        }

        public ArrayList<HashMap<String, String>> getIAForce(int... iArr) {
            return (ArrayList) a(this.y, new ArrayList(), iArr);
        }

        public ArrayList<HashMap<String, String>> getSA() {
            return this.z;
        }

        public String getAdvertisingID() {
            return this.A;
        }

        public Location getLocation(int... iArr) {
            return (Location) a(this.B, (Object) null, iArr);
        }

        public Object getCLoc() {
            return this.C;
        }

        public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
            return this.D;
        }

        public String getDeviceType() {
            return this.E;
        }

        public HashMap<String, Object> getCurrentWifiInfo() {
            return this.F;
        }

        public boolean isPackageInstalled(int... iArr) {
            return ((Boolean) a((LinkedList<boolean>) this.G, false, iArr)).booleanValue();
        }

        public HashMap<String, Object> getCPUInfo() {
            return this.H;
        }

        public ArrayList<ArrayList<String>> getTTYDriversInfo() {
            return this.I;
        }

        public String getQemuKernel() {
            return this.J;
        }

        public HashMap<String, HashMap<String, Long>> getSizeInfo() {
            return this.K;
        }

        public HashMap<String, Long> getMemoryInfo() {
            return this.L;
        }

        public String getMIUIVersion() {
            return this.M;
        }

        public boolean cx() {
            return this.N;
        }

        public boolean checkPad() {
            return this.O;
        }

        public boolean usbEnable() {
            return this.P;
        }

        public boolean devEnable() {
            return this.Q;
        }

        public boolean checkUA() {
            return this.R;
        }

        public boolean vpn() {
            return this.S;
        }

        public boolean debugable() {
            return this.T;
        }

        public boolean isWifiProxy() {
            return this.U;
        }

        public String getFlavor() {
            return this.V;
        }

        public String getBaseband() {
            return this.W;
        }

        public String getBoardFromSysProperty() {
            return this.X;
        }

        public String getBoardPlatform() {
            return this.Y;
        }

        public int getDataNtType() {
            return this.Z;
        }

        public List<ResolveInfo> queryIntentServices(int... iArr) {
            return (List) a(this.aa, (Object) null, iArr);
        }

        public ResolveInfo resolveActivity(int... iArr) {
            return (ResolveInfo) a(this.ab, (Object) null, iArr);
        }

        public PackageInfo getPInfo(int... iArr) {
            return (PackageInfo) a(this.ac, (Object) null, iArr);
        }

        public PackageInfo getPInfoForce(int... iArr) {
            return (PackageInfo) a(this.ad, (Object) null, iArr);
        }

        public PackageInfo getPInfoStrategy(int... iArr) {
            return (PackageInfo) a(this.ae, (Object) null, iArr);
        }

        public String getIPAddress() {
            return this.af;
        }

        public String getDeviceData() {
            return this.ag;
        }

        public String getDeviceDataNotAES() {
            return this.ah;
        }

        public long getAppLastUpdateTime() {
            return this.ai;
        }

        public String getDeviceName() {
            return this.aj;
        }

        public String getCgroup() {
            return this.ak;
        }

        public String getCInfo() {
            return this.al;
        }

        public String getOD() {
            return this.am;
        }

        public String getODH() {
            return this.an;
        }

        public HashMap<String, Object> getALLD() {
            return this.ao;
        }

        public ApplicationInfo getAInfo() {
            return this.ap;
        }

        public ApplicationInfo getAInfoForPkg(int... iArr) {
            return (ApplicationInfo) a(this.aq, (Object) null, iArr);
        }

        public ApplicationInfo getAInfoForPkgForce(int... iArr) {
            return (ApplicationInfo) a(this.ar, (Object) null, iArr);
        }

        public String getDrID() {
            return this.as;
        }

        public String getBtM() {
            return this.at;
        }

        public String getUpM() {
            return this.au;
        }

        public long getBdT() {
            return this.av;
        }

        public double getScreenInch() {
            return this.aw;
        }

        public int getScreenPpi() {
            return this.ax;
        }

        public boolean isHmOs() {
            return this.ay;
        }

        public String getHmOsVer() {
            return this.az;
        }

        public String getHmOsDetailedVer() {
            return this.aA;
        }

        public int getHmPMState() {
            return this.aB;
        }

        public int getHmEPMState() {
            return this.aC;
        }

        public String getInnerAppLanguage() {
            return this.aD;
        }

        public int getGrammaticalGender() {
            return this.aE;
        }

        public List getPosCommForce(int... iArr) {
            return (List) a(this.aF, (Object) null, iArr);
        }

        public HashMap<String, Object> getMwfo() {
            return this.aG;
        }

        public HashMap<String, Object> getMwfoForce(int... iArr) {
            return (HashMap) a(this.aH, (Object) null, iArr);
        }

        public ArrayList<HashMap<String, Object>> getMwlfo() {
            return this.aI;
        }

        public String getMcdi() {
            return this.aJ;
        }

        public String getMcdiForce(int... iArr) {
            return (String) a(this.aK, (Object) null, iArr);
        }

        public String getMbcdi() {
            return this.aL;
        }

        public String getMbcdiForce(int... iArr) {
            return (String) a(this.aM, (Object) null, iArr);
        }

        public boolean isMwpy() {
            return this.aN;
        }

        public ArrayList<HashMap<String, Object>> getMnbclfo() {
            return this.aO;
        }

        public Object getMpfo(int... iArr) {
            return a(this.aP, (Object) null, iArr);
        }

        public Object getMpfof(int... iArr) {
            return a(this.aQ, (Object) null, iArr);
        }

        public Object getMpfos(int... iArr) {
            return a(this.aR, (Object) null, iArr);
        }

        public boolean checkDebbing() {
            return this.aS;
        }

        public ArrayList<HashMap<String, Object>> getACIfo() {
            return this.aT;
        }

        public String getDM() {
            return this.aU;
        }

        public long getLATime(int... iArr) {
            return ((Long) a((LinkedList<long>) this.aV, -1L, iArr)).longValue();
        }

        private static <T> T a(LinkedList<T> linkedList, T t, int... iArr) {
            if (linkedList != null) {
                try {
                    if (iArr.length == 0) {
                        return linkedList.get(0);
                    }
                    if (iArr[0] < linkedList.size()) {
                        return linkedList.get(iArr[0]);
                    }
                    NLog mobLog = MobLog.getInstance();
                    mobLog.w("WARNING: " + iArr[0] + " out of bound, size: " + linkedList.size());
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class SyncMtd {
        public static int getPlatformCode() {
            return 1;
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
            return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
            try {
                return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr);
            } catch (Throwable th) {
                if (th instanceof InvocationTargetException) {
                    String name = th.getClass().getName();
                    String message = th.getMessage();
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        name = cause.getClass().getName();
                        message = cause.getMessage();
                    }
                    NLog mobLog = MobLog.getInstance();
                    mobLog.d("Exception: " + name + ": " + message, new Object[0]);
                    return null;
                } else if (th instanceof PackageManager.NameNotFoundException) {
                    NLog mobLog2 = MobLog.getInstance();
                    mobLog2.d("Exception: " + th.getClass().getName() + ": " + th.getMessage(), new Object[0]);
                    return null;
                } else {
                    MobLog.getInstance().d(th);
                    return null;
                }
            }
        }

        public static Object getSystemServiceSafe(String str) {
            return v.d(str);
        }

        public static String getSandboxPath() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().R();
        }

        public static boolean checkPermission(String str) {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().e(str);
        }

        public static boolean isInMainProcess() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().X();
        }

        public static String getPackageName() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().T();
        }

        public static String getCurrentProcessName() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().Y();
        }

        public static String getAppVersionName() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().W();
        }

        public static String Base64AES(String str, String str2) {
            return Data.Base64AES(str, str2);
        }

        public static Object currentActivityThread() {
            return v.b();
        }

        public static Context getApplication() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().aa();
        }

        public static int getOSVersionInt() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().s();
        }

        public static String getOSVersionName() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().t();
        }

        public static String getOSLanguage() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().u();
        }

        public static String getAppLanguage() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().B();
        }

        public static String getOSCountry() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().v();
        }

        public static String getTimezone() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().I();
        }

        public static void hideSoftInput(View view) {
            v.a(view);
        }

        public static void showSoftInput(View view) {
            v.b(view);
        }

        public static String getModel() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().l();
        }

        public static String getManufacturer() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().m();
        }

        public static String getBrand() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().n();
        }

        public static int getAppVersion() {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().V();
        }

        public static String getSystemProperties(String str) {
            return com.mob.tools.b.c.a(MobSDK.getContext()).d().a(str);
        }
    }
}