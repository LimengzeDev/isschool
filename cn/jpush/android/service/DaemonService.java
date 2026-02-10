package cn.jpush.android.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.jiguang.af.g;
import cn.jiguang.w.a;

public class DaemonService extends Service {
    private static final String TAG = "DaemonService";

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        g.a(getApplicationContext(), intent != null ? intent.getExtras() : null, 2);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        a.b(TAG, "action onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        a.b(TAG, "action onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        g.a(getApplicationContext(), intent != null ? intent.getExtras() : null, 1);
        return super.onStartCommand(intent, i, i2);
    }
}