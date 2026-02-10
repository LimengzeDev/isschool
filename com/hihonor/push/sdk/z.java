package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.mcssdk.constant.Constants;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

public class z implements Handler.Callback {
    public static final z c = new z();
    public final Handler a;
    public final Map<w, a> b = new ConcurrentHashMap(5, 0.75f, 1);

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class b implements i0 {
        public f1<?> a;

        public b(f1<?> f1Var) {
            this.a = f1Var;
        }
    }

    public z() {
        HandlerThread handlerThread = new HandlerThread("HonorApiManager");
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper(), this);
    }

    public <TResult> a1<TResult> a(f1<TResult> f1Var) {
        n0<TResult> n0Var = new n0<>();
        f1Var.a = n0Var;
        Log.i("HonorApiManager", "sendRequest start");
        Handler handler = this.a;
        handler.sendMessage(handler.obtainMessage(1, f1Var));
        return n0Var.a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                f1 f1Var = (f1) message.obj;
                w wVar = f1Var.d;
                if (wVar != null && this.b.containsKey(wVar) && (aVar = this.b.get(wVar)) != null) {
                    synchronized (aVar) {
                        String str = f1Var.b;
                        aVar.b.remove(f1Var);
                        if (aVar.a.peek() == null || aVar.b.peek() == null) {
                            aVar.a();
                            z.this.b.remove(aVar.e);
                        }
                    }
                }
                return true;
            }
            return false;
        }
        f1<?> f1Var2 = (f1) message.obj;
        w wVar2 = f1Var2.d;
        a aVar2 = this.b.get(wVar2);
        if (aVar2 == null) {
            Log.i("HonorApiManager", "connect and send request, create new connection manager.");
            aVar2 = new a(wVar2);
            this.b.put(wVar2, aVar2);
        }
        synchronized (aVar2) {
            com.hihonor.push.sdk.b.a(z.this.a);
            String str2 = f1Var2.b;
            if (((d0) aVar2.c).a()) {
                aVar2.a(f1Var2);
            } else {
                aVar2.a.add(f1Var2);
                HonorPushErrorEnum honorPushErrorEnum = aVar2.d;
                if (honorPushErrorEnum != null && honorPushErrorEnum.getErrorCode() != 0) {
                    aVar2.a(aVar2.d);
                } else {
                    synchronized (aVar2) {
                        com.hihonor.push.sdk.b.a(z.this.a);
                        if (((d0) aVar2.c).a()) {
                            Log.i("HonorApiManager", "client is connected");
                        } else {
                            if (((d0) aVar2.c).a.get() == 5) {
                                Log.i("HonorApiManager", "client is isConnecting");
                            } else {
                                d0 d0Var = (d0) aVar2.c;
                                d0Var.getClass();
                                Log.i("PushConnectionClient", " ==== PUSHSDK VERSION 70061303 ====");
                                int i2 = d0Var.a.get();
                                Log.i("PushConnectionClient", "enter connect, connection Status: " + i2);
                                if (i2 != 3 && i2 != 5 && i2 != 4) {
                                    l lVar = l.e;
                                    int b2 = com.hihonor.push.sdk.b.b(lVar.a());
                                    if (b2 == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                        d0Var.a.set(5);
                                        RemoteServiceBean a2 = com.hihonor.push.sdk.b.a(lVar.a());
                                        Log.i("PushConnectionClient", "enter bindCoreService.");
                                        f0 f0Var = new f0(a2);
                                        d0Var.d = f0Var;
                                        f0Var.b = new c0(d0Var);
                                        if (!a2.checkServiceInfo()) {
                                            Objects.toString(f0Var.a);
                                            f0Var.a(8002004);
                                        } else {
                                            Intent intent = new Intent();
                                            String packageName = f0Var.a.getPackageName();
                                            String packageAction = f0Var.a.getPackageAction();
                                            String packageServiceName = f0Var.a.getPackageServiceName();
                                            if (!TextUtils.isEmpty(packageServiceName)) {
                                                intent.setComponent(new ComponentName(packageName, packageServiceName));
                                            } else {
                                                intent.setAction(packageAction);
                                                intent.setPackage(packageName);
                                            }
                                            synchronized (f0.e) {
                                                if (lVar.a().bindService(intent, f0Var, 1)) {
                                                    Handler handler = f0Var.c;
                                                    if (handler != null) {
                                                        handler.removeMessages(1001);
                                                    } else {
                                                        f0Var.c = new Handler(Looper.getMainLooper(), new e0(f0Var));
                                                    }
                                                    f0Var.c.sendEmptyMessageDelayed(1001, Constants.MILLS_OF_EXCEPTION_TIME);
                                                } else {
                                                    f0Var.d = true;
                                                    f0Var.a(8002001);
                                                }
                                            }
                                        }
                                    } else {
                                        d0Var.a(b2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class a implements b0.a {
        public final Queue<f1<?>> a = new LinkedList();
        public final Queue<f1<?>> b = new LinkedList();
        public final b0 c = new d0(this);
        public HonorPushErrorEnum d = null;
        public final w e;

        public a(w wVar) {
            this.e = wVar;
        }

        public final synchronized void a(HonorPushErrorEnum honorPushErrorEnum) {
            Log.i("HonorApiManager", "onConnectionFailed");
            com.hihonor.push.sdk.b.a(z.this.a);
            for (f1<?> f1Var : this.a) {
                f1Var.b(honorPushErrorEnum.toApiException(), null);
            }
            this.a.clear();
            this.d = honorPushErrorEnum;
            a();
            z.this.b.remove(this.e);
        }

        public final synchronized void b() {
            Log.i("HonorApiManager", "onConnected");
            com.hihonor.push.sdk.b.a(z.this.a);
            this.d = null;
            for (f1<?> f1Var : this.a) {
                a(f1Var);
            }
            this.a.clear();
        }

        public final synchronized void a(f1<?> f1Var) {
            Type type;
            this.b.add(f1Var);
            b0 b0Var = this.c;
            b bVar = new b(f1Var);
            f1Var.getClass();
            Object obj = null;
            try {
                Type genericSuperclass = f1Var.getClass().getGenericSuperclass();
                Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                if (cls != null && !cls.isPrimitive()) {
                    obj = cls.newInstance();
                }
            } catch (Exception e) {
                c.a("In newResponseInstance, instancing exception." + e.getMessage());
            }
            h0 h0Var = new h0(obj, bVar);
            Log.i("IpcTransport", "start transport parse. " + f1Var.b);
            IPushInvoke iPushInvoke = ((d0) b0Var).b;
            String str = f1Var.b;
            RequestHeader requestHeader = f1Var.e;
            IMessageEntity iMessageEntity = f1Var.c;
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            MessageCodec.formMessageEntity(requestHeader, bundle);
            MessageCodec.formMessageEntity(iMessageEntity, bundle2);
            DataBuffer dataBuffer = new DataBuffer(str, bundle, bundle2);
            if (iPushInvoke != null) {
                try {
                    iPushInvoke.call(dataBuffer, h0Var);
                } catch (Exception e2) {
                    e2.toString();
                }
            }
            Log.i("IpcTransport", "end transport parse.");
        }

        public void a() {
            com.hihonor.push.sdk.b.a(z.this.a);
            d0 d0Var = (d0) this.c;
            int i = d0Var.a.get();
            Log.i("PushConnectionClient", "enter disconnect, connection Status: " + i);
            if (i != 3) {
                if (i != 5) {
                    return;
                }
                d0Var.a.set(4);
                return;
            }
            f0 f0Var = d0Var.d;
            if (f0Var != null) {
                f0Var.b();
            }
            d0Var.a.set(1);
        }
    }
}