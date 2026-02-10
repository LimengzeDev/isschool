package cn.jiguang.bv;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.core.view.ViewCompat;
import cn.jiguang.internal.JConstants;
import com.company.NetSDK.FinalVar;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class c {
    private static String a;
    private static AtomicBoolean b;

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context, cn.jiguang.ca.a aVar) {
        String str;
        String str2;
        byte[] a2;
        long f = cn.jiguang.d.a.f(context);
        String j = cn.jiguang.f.g.j(cn.jiguang.d.a.i(context));
        String str3 = j == null ? "" : j;
        String e = cn.jiguang.d.a.e(context);
        cn.jiguang.bx.b a3 = cn.jiguang.bx.b.a();
        byte a4 = a3.a(context);
        String f2 = a3.f();
        cn.jiguang.bq.d.h("ConnectingHelper", "Login with - juid:" + f + ", appKey:" + e + ", sdkVersion:" + f2 + ", pluginPlatformType:" + ((int) a4));
        short c = a3.c();
        int a5 = cn.jiguang.f.h.a(context);
        String a6 = cn.jiguang.cn.c.a(context);
        Object a7 = cn.jiguang.bx.e.a(context, "get_loc_info", null);
        JSONObject jSONObject = new JSONObject();
        if (a7 instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) a7;
                str = str3;
                str2 = e;
                try {
                    jSONObject.put("lat", bundle.getDouble("lat", 200.0d));
                    jSONObject.put("lng", bundle.getDouble("lot", 200.0d));
                    jSONObject.put("time", bundle.getLong("time"));
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            String jSONObject2 = jSONObject.length() <= 0 ? jSONObject.toString() : "";
            String b2 = cn.jiguang.f.g.b(String.format(Locale.ENGLISH, h(context), new Object[0]));
            String upperCase = b2 != null ? "" : b2.toUpperCase();
            String d = cn.jiguang.d.a.d(context);
            int i = cn.jiguang.bt.b.b;
            cn.jiguang.bq.d.c("ConnectingHelper", "login \n juid:" + f + "\n flag:" + ((int) c) + "\n netType:" + a5 + "\n deviceId:" + a6 + "\n locInfo:" + jSONObject2 + "\n countryCode:" + upperCase + "\n accountId:" + d + "\n sdkver:" + f2 + "\n userType :" + i);
            StringBuilder sb = new StringBuilder();
            sb.append("login with cC:");
            sb.append(upperCase);
            cn.jiguang.bq.d.e("ConnectingHelper", sb.toString());
            byte[] a8 = cn.jiguang.bz.b.a(c(context), f, str, str2, f2, (long) c, a4, a5, a6, jSONObject2, upperCase, d, i);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("pluginPlatformType:0b");
            sb2.append(Integer.toBinaryString(a4 & 255));
            cn.jiguang.bq.d.f("ConnectingHelper", sb2.toString());
            a2 = cn.jiguang.bz.b.a(context, a8);
            if (a2 == null && a2.length >= 1) {
                if (aVar.a(a2) != 0) {
                    return -2;
                }
                try {
                    Pair<cn.jiguang.bz.c, ByteBuffer> a9 = cn.jiguang.bz.a.a(context, aVar.a(com.alipay.sdk.data.a.g).array(), "");
                    if (a9 == null || a9.first == null || a9.second == null || ((cn.jiguang.bz.c) a9.first).c != 1) {
                        cn.jiguang.bq.d.k("ConnectingHelper", "Login failed - can't parse a Login Response");
                        return -4;
                    }
                    cn.jiguang.bz.d dVar = new cn.jiguang.bz.d((cn.jiguang.bz.c) a9.first, (ByteBuffer) a9.second);
                    cn.jiguang.bq.d.c("ConnectingHelper", dVar.toString());
                    int i2 = dVar.a;
                    cn.jiguang.g.b.a(context, cn.jiguang.g.a.p().a((cn.jiguang.g.a<Integer>) Integer.valueOf(dVar.d)));
                    if (i2 == 0) {
                        JConstants.tcpSessionId = dVar.b;
                        long j2 = dVar.c * 1000;
                        cn.jiguang.bt.b.a(context, j2);
                        cn.jiguang.bt.b.b(context, dVar.d);
                        cn.jiguang.bq.d.g("ConnectingHelper", "Login succeed - sid:" + JConstants.tcpSessionId + ", serverTime;" + j2);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Login  success regID:");
                        sb3.append(cn.jiguang.d.a.b(context));
                        cn.jiguang.bq.d.e("ConnectingHelper", sb3.toString());
                        a(context, f);
                        cn.jiguang.bm.e.a(context, f, cn.jiguang.d.a.b(context));
                    } else {
                        cn.jiguang.bq.d.j("ConnectingHelper", "Login failed with server error - code:" + cn.jiguang.cc.d.a(i2));
                    }
                    return i2;
                } catch (cn.jiguang.bx.f e2) {
                    cn.jiguang.bq.d.k("ConnectingHelper", "Login failed - recv msg failed wit error:" + e2);
                    return -3;
                }
            }
        }
        str = str3;
        str2 = e;
        if (jSONObject.length() <= 0) {
        }
        String b22 = cn.jiguang.f.g.b(String.format(Locale.ENGLISH, h(context), new Object[0]));
        if (b22 != null) {
        }
        String d2 = cn.jiguang.d.a.d(context);
        int i3 = cn.jiguang.bt.b.b;
        cn.jiguang.bq.d.c("ConnectingHelper", "login \n juid:" + f + "\n flag:" + ((int) c) + "\n netType:" + a5 + "\n deviceId:" + a6 + "\n locInfo:" + jSONObject2 + "\n countryCode:" + upperCase + "\n accountId:" + d2 + "\n sdkver:" + f2 + "\n userType :" + i3);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("login with cC:");
        sb4.append(upperCase);
        cn.jiguang.bq.d.e("ConnectingHelper", sb4.toString());
        byte[] a82 = cn.jiguang.bz.b.a(c(context), f, str, str2, f2, (long) c, a4, a5, a6, jSONObject2, upperCase, d2, i3);
        StringBuilder sb22 = new StringBuilder();
        sb22.append("pluginPlatformType:0b");
        sb22.append(Integer.toBinaryString(a4 & 255));
        cn.jiguang.bq.d.f("ConnectingHelper", sb22.toString());
        a2 = cn.jiguang.bz.b.a(context, a82);
        return a2 == null ? -1 : -1;
    }

    public static void a(Context context) {
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.W().a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.X().a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.d(false).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.d(true).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.ab().a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.Y().a((cn.jiguang.g.a<Boolean>) null), cn.jiguang.g.a.Z().a((cn.jiguang.g.a<Long>) null), cn.jiguang.g.a.b(true).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.b(false).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.c(true).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.c(false).a((cn.jiguang.g.a<String>) null));
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.k().a((cn.jiguang.g.a<Long>) null), cn.jiguang.g.a.l().a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.n().a((cn.jiguang.g.a<String>) null));
    }

    public static void a(Context context, int i) {
        a(context, i, true);
    }

    public static void a(Context context, int i, boolean z) {
        String str;
        StringBuilder sb;
        String str2;
        if (z) {
            String a2 = cn.jiguang.cc.d.a(i);
            cn.jiguang.bq.d.n("ConnectingHelper", "Register Failed with server error - code:" + i);
            if (!TextUtils.isEmpty(a2)) {
                cn.jiguang.bq.d.k("ConnectingHelper", "Local error description: " + a2);
            }
            cn.jiguang.bx.b.a().a(context, 0, i, a2);
        }
        String e = cn.jiguang.d.a.e(context);
        if (i != 11) {
            if (i == 1012) {
                a(context);
                return;
            }
            if (i != 10001) {
                switch (i) {
                    case 1005:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        sb.append(" 与 AppKey:");
                        sb.append(e);
                        str2 = "不匹配";
                        break;
                    case 1006:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        str2 = " 不存在";
                        break;
                    case 1007:
                        cn.jiguang.bq.d.f("ConnectingHelper", "IMEI is duplicated reported by server. Give up now. ");
                        return;
                    case 1008:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(e);
                        str2 = " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致";
                        break;
                    case 1009:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(e);
                        str2 = " 非android AppKey";
                        break;
                    default:
                        cn.jiguang.bq.d.h("ConnectingHelper", "Unhandled server response error code - " + i);
                        return;
                }
                sb.append(str2);
                str = sb.toString();
            } else {
                str = " 未在manifest中配置AppKey";
            }
            cn.jiguang.f.a.a(context, str, -1);
        }
    }

    private static void a(final Context context, final long j) {
        if (j > 0) {
            cn.jiguang.bt.b.c(new cn.jiguang.cm.b() { // from class: cn.jiguang.bv.c.1
                /* JADX WARN: Removed duplicated region for block: B:25:0x0122 A[Catch: all -> 0x014f, TRY_LEAVE, TryCatch #0 {all -> 0x014f, blocks: (B:12:0x0072, B:15:0x008d, B:16:0x0099, B:25:0x0122, B:17:0x00a0, B:19:0x00df, B:21:0x00eb, B:22:0x00fd), top: B:28:0x0072 }] */
                /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
                @Override // cn.jiguang.cm.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void a() {
                    String a2 = cn.jiguang.cn.g.a("" + j, cn.jiguang.a.a.i);
                    if (TextUtils.isEmpty(a2)) {
                        return;
                    }
                    String str = new String(Base64.encode(a2.getBytes(), 2));
                    Log.i("StatusCallback", "status: " + str);
                    Object a3 = cn.jiguang.bx.e.a(context, "uid_switch", null);
                    if (!(a3 instanceof Boolean) || !((Boolean) a3).booleanValue() || !cn.jiguang.f.a.c(context, "android.permission.READ_EXTERNAL_STORAGE") || !cn.jiguang.f.a.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                        return;
                    }
                    try {
                        String a4 = cn.jiguang.f.e.a(context, "jpush_uid");
                        cn.jiguang.bq.d.c("ConnectingHelper", "print_uid start save uid into sdcard");
                        StringBuilder sb = new StringBuilder();
                        boolean z = true;
                        if (!TextUtils.isEmpty(a4)) {
                            String b2 = cn.jiguang.cn.g.b(a4, cn.jiguang.a.a.i);
                            cn.jiguang.bq.d.c("ConnectingHelper", "print_uid readContentByMediaStore old content is " + b2);
                            sb.append(b2);
                            if (sb.indexOf(context.getPackageName() + "|" + j) != -1) {
                                z = false;
                            } else if (sb.indexOf(context.getPackageName()) == -1) {
                                sb.append(com.alipay.sdk.sys.a.b);
                                sb.append(context.getPackageName());
                                sb.append("|");
                            } else {
                                int indexOf = sb.indexOf(context.getPackageName()) + context.getPackageName().length() + 2;
                                sb.replace(indexOf, indexOf + 8, String.valueOf(j));
                            }
                            if (z) {
                                return;
                            }
                            cn.jiguang.bq.d.c("ConnectingHelper", "save new content " + sb.toString() + " into sdcard");
                            cn.jiguang.f.e.a(context, "jpush_uid", cn.jiguang.cn.g.a(sb.toString(), cn.jiguang.a.a.i));
                            return;
                        }
                        sb.append(context.getPackageName());
                        sb.append("|");
                        sb.append(j);
                        if (z) {
                        }
                    } catch (Throwable unused) {
                    }
                }
            }, new int[0]);
        }
    }

    public static void a(Context context, boolean z) {
        cn.jiguang.bq.d.c("ConnectingHelper", "setUseTcpSsl state: " + z);
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.h().a((cn.jiguang.g.a<Boolean>) Boolean.valueOf(z)));
    }

    public static void a(boolean z) {
        cn.jiguang.bq.d.c("ConnectingHelper", "changeLocalTcpSslState, state: " + z);
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean == null) {
            b = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
    }

    private static synchronized byte[] a(String str, int i, byte[] bArr, boolean z, int i2) {
        byte[] b2;
        synchronized (c.class) {
            if (TextUtils.isEmpty(str) || str.length() != 2 || bArr == null || bArr.length == 0) {
                throw new IllegalArgumentException("flag or body length error");
            }
            cn.jiguang.cc.b bVar = new cn.jiguang.cc.b(FinalVar.EVENT_IVS_TRAFFIC_PARKINGSPACENOPARKING);
            bVar.b(0);
            bVar.a(str.getBytes());
            bVar.a(i);
            bVar.b(i2);
            bVar.a(bArr);
            bVar.b(bVar.a(), 0);
            bVar.a((int) ((byte) ((z ? (byte) 1 : (byte) 0) | 16)), 4);
            b2 = bVar.b();
        }
        return b2;
    }

    public static byte[] a(String str, String str2) {
        boolean z;
        byte[] a2;
        byte[] i = cn.jiguang.f.g.i(str2);
        try {
            a2 = cn.jiguang.f.i.a(i);
        } catch (IOException unused) {
        }
        if (a2.length < i.length) {
            i = a2;
            z = true;
            int length = i.length;
            int a3 = cn.jiguang.cn.g.a();
            String a4 = cn.jiguang.cn.g.a(a3);
            return a(str, a3, cn.jiguang.cn.g.a(i, a4, a4.substring(0, 16), true), z, length);
        }
        z = false;
        int length2 = i.length;
        int a32 = cn.jiguang.cn.g.a();
        String a42 = cn.jiguang.cn.g.a(a32);
        return a(str, a32, cn.jiguang.cn.g.a(i, a42, a42.substring(0, 16), true), z, length2);
    }

    public static byte[] a(DatagramSocket datagramSocket, DatagramPacket datagramPacket) {
        datagramSocket.setSoTimeout(6000);
        datagramSocket.send(datagramPacket);
        DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1024], 1024);
        cn.jiguang.bq.d.d("ConnectingHelper", "udp Receiving...");
        datagramSocket.receive(datagramPacket2);
        int length = datagramPacket2.getLength();
        byte[] bArr = new byte[length];
        System.arraycopy(datagramPacket2.getData(), 0, bArr, 0, length);
        return bArr;
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            throw new cn.jiguang.bx.f(4, "response is empty!");
        }
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.getShort();
            wrap.getShort();
            int i = wrap.getInt();
            int i2 = i >>> 24;
            long j = i & ViewCompat.MEASURED_SIZE_MASK;
            wrap.getShort();
            int remaining = wrap.remaining();
            byte[] bArr2 = new byte[remaining];
            wrap.get(bArr2, 0, remaining);
            if (j != 0) {
                String a2 = cn.jiguang.cn.g.a(j);
                try {
                    bArr2 = cn.jiguang.cn.g.a(bArr2, a2, a2.substring(0, 16), false);
                    if (bArr2 == null) {
                        throw new cn.jiguang.bx.f(5, "decrypt response error");
                    }
                } catch (Exception unused) {
                    throw new cn.jiguang.bx.f(5, "decrypt response error");
                }
            }
            if ((i2 & 1) == 1) {
                try {
                    return cn.jiguang.f.i.b(bArr2);
                } catch (IOException unused2) {
                    return bArr2;
                }
            }
            return bArr2;
        } catch (Throwable th) {
            throw new cn.jiguang.bx.f(4, "parse head error:" + th.getMessage());
        }
    }

    public static int b(Context context, cn.jiguang.ca.a aVar) {
        String e = e(context);
        String str = cn.jiguang.cc.a.a(context).a;
        String f = f(context);
        String g = g(context);
        long b2 = cn.jiguang.bx.b.a().b();
        String d = cn.jiguang.d.a.d(context);
        cn.jiguang.bq.d.c("ConnectingHelper", "Register with: \n key:" + e + "\n apkVersion:" + str + "\n clientInfo:" + f + "\n extKey:" + g + "\n reg business:" + b2 + "\n accountId:" + d);
        byte[] a2 = cn.jiguang.bz.b.a(context, cn.jiguang.bz.b.a(c(context), e, str, f, g, b2, d));
        if (a2 == null) {
            cn.jiguang.bq.d.k("ConnectingHelper", "Register failed - encrytor reg info failed");
            return -1;
        } else if (aVar.a(a2) != 0) {
            cn.jiguang.bq.d.k("ConnectingHelper", "Register failed - send reg info failed");
            return -2;
        } else {
            try {
                Pair<cn.jiguang.bz.c, ByteBuffer> a3 = cn.jiguang.bz.a.a(context, aVar.a(com.alipay.sdk.data.a.g).array(), "");
                if (a3 == null || a3.first == null || a3.second == null || ((cn.jiguang.bz.c) a3.first).c != 0) {
                    cn.jiguang.bq.d.j("ConnectingHelper", "Register failed - can't parse a Register Response");
                    return -4;
                }
                cn.jiguang.bz.e eVar = new cn.jiguang.bz.e((cn.jiguang.bz.c) a3.first, (ByteBuffer) a3.second);
                cn.jiguang.bq.d.c("ConnectingHelper", "register response:" + eVar);
                int i = eVar.a;
                cn.jiguang.g.b.a(context, cn.jiguang.g.a.N().a((cn.jiguang.g.a<Integer>) Integer.valueOf(i)));
                if (i == 0) {
                    long j = eVar.b;
                    String str2 = eVar.c;
                    String str3 = eVar.d;
                    String str4 = eVar.e;
                    cn.jiguang.bq.d.h("ConnectingHelper", "Register succeed - juid:" + j + ", registrationId:" + str3 + ", deviceId:" + str4);
                    if (cn.jiguang.f.g.a(str3) || 0 == j) {
                        cn.jiguang.bq.d.n("ConnectingHelper", "Unexpected: registrationId/juid should not be empty. ");
                        return -5;
                    }
                    cn.jiguang.bt.b.a(context, str4);
                    cn.jiguang.bt.b.a(context, j, str2, str3);
                    cn.jiguang.bm.e.b(context, j, str3);
                    new cn.jiguang.cc.c().e(a).b(context);
                }
                return i;
            } catch (cn.jiguang.bx.f e2) {
                cn.jiguang.bq.d.k("ConnectingHelper", "Register failed - recv msg failed with error:" + e2);
                return -3;
            }
        }
    }

    private static String b(String str, String str2) {
        return !cn.jiguang.f.g.a(str) ? str : str2;
    }

    public static void b(Context context) {
        cn.jiguang.g.b.a(context, cn.jiguang.g.a.c(true).a((cn.jiguang.g.a<String>) null), cn.jiguang.g.a.c(false).a((cn.jiguang.g.a<String>) null));
    }

    public static synchronized long c(Context context) {
        long j;
        synchronized (c.class) {
            long longValue = ((Long) cn.jiguang.g.b.a(context, cn.jiguang.g.a.U())).longValue();
            if (longValue == -1) {
                longValue = Math.abs(new SecureRandom().nextInt(10000));
            }
            j = (longValue + (longValue % 2 == 0 ? 1L : 2L)) % 10000;
            cn.jiguang.g.b.a(context, cn.jiguang.g.a.U().a((cn.jiguang.g.a<Long>) Long.valueOf(j)));
        }
        return j;
    }

    public static synchronized boolean d(Context context) {
        boolean z;
        synchronized (c.class) {
            if (b == null) {
                if (context == null) {
                    context = JConstants.getAppContext(null);
                }
                boolean booleanValue = ((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.h())).booleanValue();
                if (booleanValue) {
                    booleanValue = !TextUtils.isEmpty(cn.jiguang.bk.h.a());
                }
                b = new AtomicBoolean(booleanValue);
                cn.jiguang.bq.d.c("ConnectingHelper", "use tcp ssl state: " + b.get());
            }
            z = b.get();
        }
        return z;
    }

    private static String e(Context context) {
        String a2 = cn.jiguang.cc.e.a(context);
        a = a2;
        String str = cn.jiguang.cc.a.a(context).o;
        return b(a2, " ") + "$$" + b(str, " ") + "$$" + context.getPackageName() + "$$" + cn.jiguang.d.a.e(context);
    }

    private static String f(Context context) {
        String e = cn.jiguang.bx.b.a().e();
        cn.jiguang.bq.d.c("ConnectingHelper", "regVersion:" + e);
        cn.jiguang.cc.a a2 = cn.jiguang.cc.a.a(context);
        return b(a2.b, " ") + "$$" + b(a2.c, " ") + "$$" + b(a2.d, " ") + "$$" + b(a2.e, " ") + "$$" + b(cn.jiguang.d.a.g(context), " ") + "$$" + e + "$$" + a2.g + "$$" + a2.h + "$$" + a2.l + "$$" + a2.q + com.alipay.sdk.sys.a.b + a2.r;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:22:0x00a3
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private static java.lang.String g(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.bv.c.g(android.content.Context):java.lang.String");
    }

    private static String h(Context context) {
        String str = JConstants.testCountry;
        return !TextUtils.isEmpty(str) ? str : cn.jiguang.f.a.n(context);
    }
}