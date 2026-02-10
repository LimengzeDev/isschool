package com.hyphenate.chat.adapter;

import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.google.common.primitives.UnsignedBytes;
import com.hyphenate.util.EMLog;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EMAREncryptUtils {
    public static final String TAG = "EMAREncryptUtils";
    private Cipher gcmEncryptCipher;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum B64_ENCODE_FLAG {
        ONESDK_B64_DEFAULT,
        ONESDK_B64_NO_WRAP
    }

    public static byte[] b64Decode(String str) {
        return Base64.decode(str, 0);
    }

    public static byte[] b64Decode(String str, int i) {
        return Base64.decode(str, i == B64_ENCODE_FLAG.ONESDK_B64_NO_WRAP.ordinal() ? 2 : 0);
    }

    public static String b64Encode(byte[] bArr, int i) {
        return Base64.encodeToString(bArr, 0, bArr.length, i == B64_ENCODE_FLAG.ONESDK_B64_NO_WRAP.ordinal() ? 2 : 0);
    }

    public static byte[] encryptByRSAPublicKey(String str, byte[] bArr, AtomicBoolean atomicBoolean) {
        try {
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("\n", "").getBytes(), 2)));
            EMLog.d(TAG, "publicKey.getFormat:" + generatePublic.getFormat());
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, generatePublic);
            byte[] doFinal = cipher.doFinal(bArr);
            atomicBoolean.set(true);
            return doFinal;
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public static byte[] generateAESKey(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(i * 8);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] generateAESKey256() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String messageDigest(int i, byte[] bArr) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(i == 1 ? "SHA-256" : "MD5");
        } catch (Exception e) {
            e.printStackTrace();
            messageDigest = null;
        }
        byte[] digest = messageDigest != null ? messageDigest.digest(bArr) : null;
        StringBuffer stringBuffer = new StringBuffer();
        if (digest != null) {
            for (byte b : digest) {
                int i2 = b & UnsignedBytes.MAX_VALUE;
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
        }
        return stringBuffer.toString();
    }

    public String aesGcmDecrypt(String str, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(b64Decode(str, i));
            byte[] bArr2 = new byte[wrap.get()];
            wrap.get(bArr2);
            byte[] bArr3 = new byte[wrap.remaining()];
            wrap.get(bArr3);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bArr, "AES"), gCMParameterSpec);
            return new String(cipher.doFinal(bArr3));
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public String aesGcmEncrypt(String str, int i) {
        try {
            byte[] doFinal = this.gcmEncryptCipher.doFinal(str.getBytes(C.UTF8_NAME));
            byte[] iv = this.gcmEncryptCipher.getIV();
            ByteBuffer allocate = ByteBuffer.allocate(iv.length + 1 + doFinal.length);
            allocate.put((byte) iv.length);
            allocate.put(iv);
            allocate.put(doFinal);
            return b64Encode(allocate.array(), i);
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    public void initAESgcm(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            byte[] bArr2 = new byte[12];
            new SecureRandom().nextBytes(bArr2);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            this.gcmEncryptCipher = cipher;
            cipher.init(1, secretKeySpec, gCMParameterSpec);
            EMLog.d("encrypt", "init for AES gcm");
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.d(TAG, Arrays.toString(e.getStackTrace()));
        }
    }
}