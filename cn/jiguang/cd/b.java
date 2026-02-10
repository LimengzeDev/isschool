package cn.jiguang.cd;

import android.content.Context;
import cn.jiguang.cd.a;

public class b {
    private static a a;
    private static final Object b = new Object();

    public static void a(Context context) {
        synchronized (b) {
            a aVar = new a(10000L, false, new a.InterfaceC0018a() { // from class: cn.jiguang.cd.b.1
                @Override // cn.jiguang.cd.a.InterfaceC0018a
                public void a(cn.jiguang.ce.a aVar2) {
                    b.b(aVar2);
                }
            }, context);
            a = aVar;
            aVar.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(cn.jiguang.ce.a aVar) {
        cn.jiguang.ce.b bVar = new cn.jiguang.ce.b();
        bVar.a("ANR");
        h.a().a(new c(bVar, aVar, aVar.a(), true));
    }
}