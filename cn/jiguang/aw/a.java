package cn.jiguang.aw;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.ao.c;
import cn.jiguang.ao.g;
import com.company.NetSDK.FinalVar;
import java.util.ArrayList;
import java.util.List;

public class a {
    private static final byte[] a = {102, 120, 94, 71, 57, 37, 117, 49, 1, 0, 52, Byte.MAX_VALUE, 54, 32, 16};
    private static final byte[] b = {83, 65, 109, 40, 57, 97, 66, 79, 122, 39, 120, 116, 68, 15, 120, 122, 102};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.aw.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class C0011a {
        HandlerThread a;
        Handler b;
        private int c;
        private String d;

        C0011a(String str, int i) {
            this.c = i;
            this.d = str;
            HandlerThread handlerThread = new HandlerThread("jg_ptm_thread");
            this.a = handlerThread;
            handlerThread.start();
            this.b = new Handler(this.a.getLooper(), new Handler.Callback() { // from class: cn.jiguang.aw.a.a.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    Thread thread;
                    if (message == null || message.what != 1 || (thread = (Thread) message.obj) == null) {
                        return false;
                    }
                    thread.interrupt();
                    return false;
                }
            });
        }

        private void b(byte[] bArr, int i, int i2) {
            if (bArr == null || bArr.length < 3) {
                return;
            }
            byte[] bArr2 = {bArr[0], bArr[1], bArr[2], 0};
            Thread currentThread = Thread.currentThread();
            while (i < i2) {
                bArr2[3] = (byte) i;
                if (bArr2[3] != bArr[3]) {
                    String b = a.b(bArr2);
                    if (!b.equalsIgnoreCase(this.d)) {
                        this.b.removeCallbacksAndMessages(null);
                        Message obtainMessage = this.b.obtainMessage(1);
                        obtainMessage.obj = currentThread;
                        Bundle bundle = new Bundle();
                        bundle.putString("ip", b);
                        obtainMessage.setData(bundle);
                        this.b.sendMessageDelayed(obtainMessage, this.c);
                        g.a(new String[]{c.b(a.a) + b}, 0);
                    }
                }
                i++;
            }
        }

        void a(byte[] bArr, int i, int i2) {
            b(bArr, i, i2);
            this.a.quit();
        }
    }

    public static String a(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i & 255);
        stringBuffer.append('.');
        stringBuffer.append((i >> 8) & 255);
        stringBuffer.append('.');
        stringBuffer.append((i >> 16) & 255);
        stringBuffer.append('.');
        stringBuffer.append((i >> 24) & 255);
        return stringBuffer.toString();
    }

    public static List<cn.jiguang.av.a> a(String str) {
        cn.jiguang.av.a b2;
        List<String> a2 = g.a(new String[]{c.b(b)}, 1);
        if (a2 == null || a2.isEmpty()) {
            cn.jiguang.w.a.f("JArpHelper", "execute command failed");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : a2) {
            if (!TextUtils.isEmpty(str2) && (b2 = b(str2)) != null && b2.c.equals("0x2") && !str.equals(b2.a) && !b2.d.equals("00:00:00:00:00:00")) {
                arrayList.add(b2);
            }
        }
        return arrayList;
    }

    public static void a(String str, byte[] bArr) {
        new C0011a(str, FinalVar.EVENT_IVS_TRAFFIC_PARKINGSPACENOPARKING).a(bArr, 0, 255);
    }

    public static byte[] a(long j) {
        return new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }

    private static cn.jiguang.av.a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bytes = str.getBytes();
        cn.jiguang.av.a aVar = new cn.jiguang.av.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i >= bytes.length - 1) {
                break;
            }
            i++;
            if (bytes[i] == 32) {
                int i4 = i - i2;
                if (i4 > 1) {
                    String str2 = new String(bytes, i2, i4);
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    aVar.d = str2;
                                    break;
                                }
                            } else {
                                aVar.c = str2;
                            }
                        } else {
                            aVar.b = str2;
                        }
                    } else {
                        aVar.a = str2;
                    }
                    i3++;
                }
                i2 = i + 1;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bArr[0] & 255);
        stringBuffer.append('.');
        stringBuffer.append(bArr[1] & 255);
        stringBuffer.append('.');
        stringBuffer.append(bArr[2] & 255);
        stringBuffer.append('.');
        stringBuffer.append(bArr[3] & 255);
        return stringBuffer.toString();
    }
}