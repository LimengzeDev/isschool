package cn.jiguang.bv;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
public class q extends cn.jiguang.cm.b {
    private byte[] a;
    private Context b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Context context, byte[] bArr) {
        this.b = context;
        this.a = bArr;
        this.h = "TcpRecvAction";
    }

    @Override // cn.jiguang.cm.b
    public void a() {
        try {
            cn.jiguang.bx.h.a().a(this.b, "tcp_a22", null);
            cn.jiguang.bz.a.a(this.b, this.a);
        } catch (Throwable th) {
            cn.jiguang.bq.d.i("TcpRecvAction", "TcpRecvAction failed:" + th.getMessage());
        }
    }
}