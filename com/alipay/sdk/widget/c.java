package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
public class c implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0044a alertDialogC0044a;
        a.AlertDialogC0044a alertDialogC0044a2;
        Handler handler;
        a.AlertDialogC0044a alertDialogC0044a3;
        alertDialogC0044a = this.a.e;
        if (alertDialogC0044a != null) {
            alertDialogC0044a2 = this.a.e;
            if (alertDialogC0044a2.isShowing()) {
                try {
                    handler = this.a.l;
                    handler.removeMessages(1);
                    alertDialogC0044a3 = this.a.e;
                    alertDialogC0044a3.dismiss();
                } catch (Exception e) {
                    com.alipay.sdk.util.c.a(e);
                }
            }
        }
    }
}