package cn.jiguang.q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.ah.d;
import cn.jiguang.q.c;
import java.util.concurrent.LinkedBlockingQueue;

public class b {
    Context a;
    String b = d.f("7vqR3nNqKoDAlUrx74tE1g==");
    public final LinkedBlockingQueue<IBinder> c = new LinkedBlockingQueue<>(1);
    ServiceConnection d = new ServiceConnection() { // from class: cn.jiguang.q.b.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                b.this.c.put(iBinder);
            } catch (Throwable th) {
                cn.jiguang.w.a.f("MsaOpenIDHelper", "linkedBlockingQueue error: " + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    public b(Context context) {
        this.a = context;
    }

    private void a(String str) {
        Intent intent = new Intent();
        intent.setClassName(this.b, d.f("dYE0CPNDFJTaYbJHvdYTELPkLL9xmlHysh4O1rCwUiLYHLJ6VxirNHcrSo3Xn2UJ"));
        intent.setAction(d.f("AdKS/+o+CvOMDbvCnPWRYS8wCU0Ooy6tyMT0tXjLMUvWRKeDq6D985Ar35mAOPu+"));
        intent.putExtra(d.f("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM="), str);
        try {
            intent.putExtra(d.f("iCmt493CpcicRY98bz8pUjI+wbDT5u8oLPJxFa2B2Zg="), true);
            this.a.startService(intent);
        } catch (Throwable th) {
            cn.jiguang.w.a.f("MsaOpenIDHelper", "startMsaklServer error: " + th.getMessage());
        }
    }

    public String a() {
        try {
            String packageName = this.a.getPackageName();
            a(packageName);
            Intent intent = new Intent();
            intent.setClassName(this.b, d.f("dYE0CPNDFJTaYbJHvdYTEBK/MhYfAvKlbba3ZFsuZ+on9OG47ABUmhfzcQhqhJOU"));
            intent.setAction(d.f("AdKS/+o+CvOMDbvCnPWRYUnA2ZKRLZpCerAAd95VliYNvOuVTnj4/o7GUNhJXhWl"));
            intent.putExtra(d.f("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM="), packageName);
            if (this.a.bindService(intent, this.d, 1)) {
                c.a.C0023a c0023a = new c.a.C0023a(this.c.take());
                String a = c0023a.a();
                c0023a.b();
                this.a.unbindService(this.d);
                this.a.unbindService(this.d);
                return a;
            }
            return "";
        } catch (Throwable th) {
            cn.jiguang.w.a.f("MsaOpenIDHelper", "get o failed: " + th.getMessage());
            return "";
        }
    }
}