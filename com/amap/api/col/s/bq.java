package com.amap.api.col.s;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
public final class bq {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return bu.e(c(str));
    }

    public static String b(String str) {
        return bu.f(d(str));
    }

    private static byte[] a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            cg.a(th, "MD5", "gmb");
            return null;
        }
    }

    private static byte[] c(String str) {
        try {
            return e(str);
        } catch (Throwable th) {
            cg.a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    private static byte[] d(String str) {
        try {
            return e(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    private static byte[] e(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(bu.c("ETUQ1"));
        messageDigest.update(bu.a(str));
        return messageDigest.digest();
    }

    public static String a(byte[] bArr) {
        return bu.e(a(bArr, bu.c("ETUQ1")));
    }
}