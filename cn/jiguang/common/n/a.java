package cn.jiguang.common.n;

import android.os.Build;
import cn.jiguang.common.m.h;
import cn.jiguang.common.m.i;
import java.io.File;
import java.util.regex.Pattern;

public class a extends b {
    private static final boolean e = new File("/dev/cpuctl/tasks").exists();
    private static final Pattern f = Pattern.compile("^([A-Za-z]{1}[A-Za-z0-9_]*[\\.|:])*[A-Za-z][A-Za-z0-9_]*$");
    public final boolean a;
    public final int b;

    /* renamed from: cn.jiguang.common.n.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class C0020a extends Exception {
        public C0020a(int i) {
            super(String.format("The process %d does not belong to any application", Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(int i) {
        super(i);
        int a;
        boolean z;
        String substring;
        if (this.c == null || !f.matcher(this.c).matches() || !new File("/data/data", a()).exists()) {
            throw new C0020a(i);
        }
        if (e) {
            cn.jiguang.common.m.a b = b();
            cn.jiguang.common.m.b a2 = b.a("cpuacct");
            cn.jiguang.common.m.b a3 = b.a("cpu");
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    if (a3 == null || a2 == null || !a2.c.contains("pid_")) {
                        throw new C0020a(i);
                    }
                    int i2 = !a3.c.contains("bg_non_interactive");
                    substring = a2.c.split("/")[1].replace("uid_", "");
                    i = i2;
                } else if (a3 == null || a2 == null || !a3.c.contains("apps")) {
                    throw new C0020a(i);
                } else {
                    int i3 = !a3.c.contains("bg_non_interactive");
                    substring = a2.c.substring(a2.c.lastIndexOf("/") + 1);
                    i = i3;
                }
                a = Integer.parseInt(substring);
                z = i;
            } catch (Throwable unused) {
                a = g().a();
                z = i;
            }
        } else {
            h f2 = f();
            i g = g();
            boolean z2 = f2.m() == 0;
            a = g.a();
            z = z2;
        }
        this.a = z;
        this.b = a;
    }

    public String a() {
        return this.c.split(":")[0];
    }
}