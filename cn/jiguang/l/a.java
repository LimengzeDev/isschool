package cn.jiguang.l;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ah.d;
import cn.jpush.android.api.JThirdPlatFormInterface;

public class a {
    public static String a(Context context, Uri uri) {
        Bundle call;
        try {
            String f = d.f("Oi3ZFT8+schQHSyFZbsdUg==");
            if (TextUtils.isEmpty(f)) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                call = acquireUnstableContentProviderClient.call(f, null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                call = context.getContentResolver().call(uri, f, (String) null, (Bundle) null);
            }
            if (call.getInt(JThirdPlatFormInterface.KEY_CODE, -1) == 0) {
                String string = call.getString("id");
                cn.jiguang.w.a.b("NubiaIdManager", "succeed:" + string);
                return string;
            }
            return call.getString("message");
        } catch (Exception e) {
            cn.jiguang.w.a.f("NubiaIdManager", "get ids-o err:" + e.getMessage());
            return null;
        }
    }
}