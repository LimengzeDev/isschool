package cn.jiguang.bj;

import android.util.Base64;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.regex.Pattern;

public class j {
    public static final String a = cn.jiguang.bh.a.b(new byte[]{33, 1, 18, 42, 60, 35, 39, 7, 24, 32, 73, 84, 82, 116, 101, 95});
    public static final String b = cn.jiguang.bh.a.b(new byte[]{87, 69, 109, 65, 120, 98, 68, 65, 119, 107, 115});
    public static final String c = cn.jiguang.bh.a.b(new byte[]{124, 112, 70, 65, 55, 123, 115, 114, 69, 82, 112, 124, 111, 63, 125, 69, 106, 123, 119, 118, 85, 100, 112, 111, 115, 98, 68});
    private static HashMap<String, MessageDigest> d = new HashMap<>();

    public static String a(String str) {
        return new String(Base64.decode(str.getBytes(), 2));
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b2 : bArr) {
            a(stringBuffer, b2);
        }
        return stringBuffer.toString();
    }

    private static void a(StringBuffer stringBuffer, byte b2) {
        String str = a;
        stringBuffer.append(str.charAt((b2 >> 4) & 15));
        stringBuffer.append(str.charAt(b2 & 15));
    }

    public static String b(String str) {
        return c(str) ? "" : Pattern.compile("[^\\w#$@\\-一-龥]+").matcher(str).replaceAll("");
    }

    public static boolean c(String str) {
        return str == null || str.length() == 0 || str.trim().length() == 0;
    }

    public static String d(String str) {
        if (str != null && !"".equals(str)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(i.a);
                messageDigest.update(str.getBytes());
                return a(messageDigest.digest());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}