package cn.jiguang.bz;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.cn.f;
import cn.jiguang.cn.g;
import java.nio.ByteBuffer;

public class a {
    public static Pair<c, ByteBuffer> a(Context context, byte[] bArr, String str) {
        ByteBuffer wrap;
        if (bArr.length < 20) {
            cn.jiguang.bq.d.j("JCommands", "Error: received body-length short than common head-length, return null");
            return null;
        }
        byte[] bArr2 = new byte[20];
        System.arraycopy(bArr, 0, bArr2, 0, 20);
        c cVar = new c(false, bArr2);
        cn.jiguang.bq.d.c("JCommands", "parsed head - " + cVar.toString());
        int i = cVar.a - 20;
        if (i < 0) {
            cn.jiguang.bq.d.j("JCommands", "Error: totalBytes length error with no encrypted, return null");
            return null;
        }
        cn.jiguang.bq.d.a("JCommands", "body size:" + i);
        if (TextUtils.isEmpty(str)) {
            str = b.a(context);
        }
        byte[] bArr3 = new byte[i];
        System.arraycopy(bArr, 20, bArr3, 0, i);
        if (TextUtils.isEmpty(str)) {
            System.arraycopy(bArr, 20, bArr3, 0, i);
            wrap = ByteBuffer.wrap(bArr3);
        } else {
            try {
                wrap = ByteBuffer.wrap(cVar.d == 2 ? new f().b(bArr3, str) : g.a(bArr3, str, str.substring(0, 16), false));
            } catch (Exception e) {
                cn.jiguang.bq.d.c("JCommands", "decryptBytes error:" + e.getMessage());
                return null;
            }
        }
        return new Pair<>(cVar, wrap);
    }

    public static boolean a(Context context, byte[] bArr) {
        try {
            Pair<c, ByteBuffer> a = a(context, bArr, "");
            if (a != null) {
                long f = cn.jiguang.d.a.f(context);
                long j = ((c) a.first).g;
                if (f == 0 || j == 0 || f == j) {
                    cn.jiguang.bx.b.a().a(context, (c) a.first, (ByteBuffer) a.second);
                    return true;
                }
                cn.jiguang.bq.d.c("JCommands", "recv other app msg");
                cn.jiguang.e.a.b().a(context, j, bArr);
                return true;
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.bq.d.j("JCommands", "dispatchMessage error:" + th.getMessage());
            return false;
        }
    }
}