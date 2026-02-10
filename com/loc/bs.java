package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* compiled from: StatisticsManager.java */
public class bs {
    static boolean a = false;
    static int b = 20;
    private static int c = 20;
    private static WeakReference<bn> d;
    private static int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatisticsManager.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a extends ck {
        static int a = 1;
        static int b = 2;
        static int c = 3;
        private Context d;
        private br f;
        private int g;
        private List<br> h;

        a(Context context, int i) {
            this.d = context;
            this.g = i;
        }

        a(Context context, int i, br brVar) {
            this(context, i);
            this.f = brVar;
        }

        a(Context context, int i, List<br> list) {
            this(context, i);
            this.h = list;
        }

        @Override // com.loc.ck
        public final void a() {
            String str;
            String str2;
            br brVar;
            Throwable th;
            ByteArrayOutputStream byteArrayOutputStream;
            int i = this.g;
            if (i == 1) {
                try {
                    if (this.d != null && this.f != null) {
                        synchronized (bs.class) {
                            Context context = this.d;
                            if (context != null && (brVar = this.f) != null) {
                                bs.a(context, brVar.a());
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    str = "stm";
                    str2 = "as";
                }
            } else if (i != 2) {
                if (i == 3) {
                    try {
                        if (this.d == null) {
                            return;
                        }
                        bn a2 = bt.a(bs.d);
                        bt.a(this.d, a2, al.h, 1000, 307200, "2");
                        if (a2.g == null) {
                            a2.g = new bu(new by(this.d, new bv(new bz(new cb()))));
                        }
                        a2.h = 3600000;
                        if (TextUtils.isEmpty(a2.i)) {
                            a2.i = "cKey";
                        }
                        if (a2.f == null) {
                            a2.f = new cf(this.d, a2.h, a2.i, new cc(a2.a, new cd(this.d, bs.a, bs.c * 1024, bs.b * 1024, "staticUpdate", bs.e * 1024)));
                        }
                        bo.a(a2);
                        return;
                    } catch (Throwable th3) {
                        an.b(th3, "stm", "usd");
                        return;
                    }
                }
                return;
            } else {
                try {
                    synchronized (bs.class) {
                        if (this.h != null && this.d != null) {
                            ByteArrayOutputStream byteArrayOutputStream2 = null;
                            byte[] bArr = new byte[0];
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    for (br brVar2 : this.h) {
                                        if (brVar2 != null) {
                                            byteArrayOutputStream.write(brVar2.a());
                                        }
                                    }
                                    bArr = byteArrayOutputStream.toByteArray();
                                } catch (Throwable th4) {
                                    th = th4;
                                    byteArrayOutputStream2 = byteArrayOutputStream;
                                    an.b(th, "stm", "aStB");
                                    if (byteArrayOutputStream2 != null) {
                                        try {
                                            byteArrayOutputStream2.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th.printStackTrace();
                                            bs.a(this.d, bArr);
                                            return;
                                        }
                                    }
                                    bs.a(this.d, bArr);
                                    return;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th7) {
                                th = th7;
                                th.printStackTrace();
                                bs.a(this.d, bArr);
                                return;
                            }
                            bs.a(this.d, bArr);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    str = "stm";
                    str2 = "apb";
                }
            }
            an.b(th, str, str2);
        }
    }

    public static void a(Context context) {
        cj.a().b(new a(context, a.c));
    }

    static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        bn a2 = bt.a(d);
        bt.a(context, a2, al.h, 1000, 307200, "2");
        if (a2.e == null) {
            a2.e = new aw();
        }
        Random random = new Random();
        try {
            bo.a(Integer.toString(random.nextInt(100)) + Long.toString(System.nanoTime()), bArr, a2);
        } catch (Throwable th) {
            an.b(th, "stm", "wts");
        }
    }

    public static synchronized void a(br brVar, Context context) {
        synchronized (bs.class) {
            cj.a().b(new a(context, a.a, brVar));
        }
    }

    public static synchronized void a(List<br> list, Context context) {
        synchronized (bs.class) {
            if (list != null) {
                try {
                    if (list.size() != 0) {
                        cj.a().b(new a(context, a.b, list));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void a(boolean z, int i) {
        synchronized (bs.class) {
            a = z;
            e = Math.max(0, i);
        }
    }

    public static synchronized void b(List<br> list, Context context) {
        synchronized (bs.class) {
            try {
                List<br> b2 = bi.b();
                if (b2 != null && b2.size() > 0) {
                    list.addAll(b2);
                }
            } catch (Throwable unused) {
            }
            a(list, context);
        }
    }
}