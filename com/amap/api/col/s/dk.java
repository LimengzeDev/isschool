package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* compiled from: StatisticsManager.java */
public class dk {
    static boolean a = false;
    static int b = 20;
    private static int c = 20;
    private static WeakReference<df> d;
    private static int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatisticsManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a extends ec {
        static int a = 1;
        static int b = 2;
        static int c = 3;
        private Context d;
        private dj f;
        private int g;
        private List<dj> h;

        a(Context context, int i) {
            this.d = context;
            this.g = i;
        }

        a(Context context, int i, List<dj> list) {
            this(context, i);
            this.h = list;
        }

        a(Context context, int i, dj djVar) {
            this(context, i);
            this.f = djVar;
        }

        @Override // com.amap.api.col.s.ec
        public final void a() {
            dj djVar;
            Throwable th;
            ByteArrayOutputStream byteArrayOutputStream;
            int i = this.g;
            if (i == 1) {
                try {
                    if (this.d != null && this.f != null) {
                        synchronized (dk.class) {
                            Context context = this.d;
                            if (context != null && (djVar = this.f) != null) {
                                dk.a(context, djVar.a());
                            }
                        }
                    }
                } catch (Throwable th2) {
                    cj.c(th2, "stm", "as");
                }
            } else if (i != 2) {
                if (i == 3) {
                    try {
                        if (this.d == null) {
                            return;
                        }
                        df a2 = dl.a(dk.d);
                        dl.a(this.d, a2, ch.h, 1000, 307200, "2");
                        if (a2.g == null) {
                            a2.g = new dm(new dq(this.d, new dn(new dr(new dt()))));
                        }
                        a2.h = 3600000;
                        if (TextUtils.isEmpty(a2.i)) {
                            a2.i = "cKey";
                        }
                        if (a2.f == null) {
                            a2.f = new dx(this.d, a2.h, a2.i, new du(a2.a, new dv(this.d, dk.a, dk.c * 1024, dk.b * 1024, "staticUpdate", dk.e * 1024)));
                        }
                        dg.a(a2);
                    } catch (Throwable th3) {
                        cj.c(th3, "stm", "usd");
                    }
                }
            } else {
                try {
                    synchronized (dk.class) {
                        if (this.h != null && this.d != null) {
                            ByteArrayOutputStream byteArrayOutputStream2 = null;
                            byte[] bArr = new byte[0];
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            try {
                                for (dj djVar2 : this.h) {
                                    if (djVar2 != null) {
                                        byteArrayOutputStream.write(djVar2.a());
                                    }
                                }
                                bArr = byteArrayOutputStream.toByteArray();
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th5) {
                                    th = th5;
                                    th.printStackTrace();
                                    dk.a(this.d, bArr);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                byteArrayOutputStream2 = byteArrayOutputStream;
                                cj.c(th, "stm", "aStB");
                                if (byteArrayOutputStream2 != null) {
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (Throwable th7) {
                                        th = th7;
                                        th.printStackTrace();
                                        dk.a(this.d, bArr);
                                    }
                                }
                                dk.a(this.d, bArr);
                            }
                            dk.a(this.d, bArr);
                        }
                    }
                } catch (Throwable th8) {
                    cj.c(th8, "stm", "apb");
                }
            }
        }
    }

    public static synchronized void a(dj djVar, Context context) {
        synchronized (dk.class) {
            eb.a().b(new a(context, a.a, djVar));
        }
    }

    public static synchronized void a(List<dj> list, Context context) {
        synchronized (dk.class) {
            if (list != null) {
                try {
                    if (list.size() != 0) {
                        eb.a().b(new a(context, a.b, list));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void a(Context context) {
        eb.a().b(new a(context, a.c));
    }

    static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        df a2 = dl.a(d);
        dl.a(context, a2, ch.h, 1000, 307200, "2");
        if (a2.e == null) {
            a2.e = new cn();
        }
        Random random = new Random();
        try {
            dg.a(Integer.toString(random.nextInt(100)) + Long.toString(System.nanoTime()), bArr, a2);
        } catch (Throwable th) {
            cj.c(th, "stm", "wts");
        }
    }
}