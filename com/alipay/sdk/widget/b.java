package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
public class b implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0044a alertDialogC0044a;
        a.AlertDialogC0044a alertDialogC0044a2;
        a.AlertDialogC0044a alertDialogC0044a3;
        Handler handler;
        a.AlertDialogC0044a alertDialogC0044a4;
        boolean z;
        alertDialogC0044a = this.a.e;
        if (alertDialogC0044a == null) {
            a aVar = this.a;
            a aVar2 = this.a;
            aVar.e = new a.AlertDialogC0044a(aVar2.f);
            alertDialogC0044a4 = this.a.e;
            z = this.a.k;
            alertDialogC0044a4.setCancelable(z);
        }
        try {
            alertDialogC0044a2 = this.a.e;
            if (alertDialogC0044a2.isShowing()) {
                return;
            }
            alertDialogC0044a3 = this.a.e;
            alertDialogC0044a3.show();
            handler = this.a.l;
            handler.sendEmptyMessageDelayed(1, 15000L);
        } catch (Exception e) {
            com.alipay.sdk.util.c.a(e);
        }
    }
}