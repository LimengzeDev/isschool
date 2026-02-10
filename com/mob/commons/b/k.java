package com.mob.commons.b;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.mob.commons.b.h;
import com.mob.commons.s;
import com.mob.tools.MobLog;

public class k extends h {
    public k(Context context) {
        super(context);
    }

    @Override // com.mob.commons.b.h
    protected h.b b() {
        h.b bVar = new h.b();
        bVar.a = a(s.a("007Tej]fiQghfdeefl"), (String) null);
        return bVar;
    }

    private String a(String str, String str2) {
        Bundle b = b(str, str2);
        if (a(b)) {
            return b.getString(s.a("002*didc"));
        }
        if (b != null) {
            return b.getString(s.a("0075df>f;fifiYdJej0f"));
        }
        return null;
    }

    private Bundle b(String str, String str2) {
        Bundle bundle = null;
        try {
            Uri parse = Uri.parse(s.a("036cWdk8eifeikllcePdl0eUdgffdi>d8dldidcSfei9di1i7ec+l9didc%feiZdi>iMec"));
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = this.a.getContentResolver().acquireUnstableContentProviderClient(parse);
                bundle = acquireUnstableContentProviderClient.call(str, str2, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 11) {
                bundle = this.a.getContentResolver().call(parse, str, str2, (Bundle) null);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return bundle;
    }

    private boolean a(Bundle bundle) {
        return bundle != null && bundle.getInt(s.a("004c;dkdcFf"), -1) == 0;
    }
}