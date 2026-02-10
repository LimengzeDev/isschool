package com.hyphenate.chat;

import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;

public class EMEncryptUtils {
    private static final String TAG = "encrypt";

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void decryptFile(String str, String str2) {
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        int length;
        byte[] bArr;
        int read;
        RandomAccessFile randomAccessFile2 = null;
        try {
            EMLog.d(TAG, "decrypt file:" + str);
            randomAccessFile = new RandomAccessFile(str, "r");
            try {
                length = (int) randomAccessFile.length();
                bArr = new byte[length];
                read = randomAccessFile.read(bArr);
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        if (read != length) {
            EMLog.e(TAG, "error read file, file len:" + length + " readLen:" + read);
            try {
                randomAccessFile.close();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        byte[] decrypt = EMClient.getInstance().getEncryptProvider().decrypt(bArr, str2);
        fileOutputStream = new FileOutputStream(str, false);
        try {
            try {
                fileOutputStream.write(decrypt);
                EMLog.d(TAG, "decrypted file:" + str);
                try {
                    randomAccessFile.close();
                } catch (Exception unused2) {
                }
            } catch (Exception e3) {
                e = e3;
                randomAccessFile2 = randomAccessFile;
                try {
                    e.printStackTrace();
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th = th3;
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
            fileOutputStream.close();
        } catch (Exception unused6) {
        }
    }

    static String decryptMessage(String str, String str2) {
        try {
            EMLog.d(TAG, "encrypted str:" + str);
            byte[] decode = Base64.decode(str, 0);
            EMLog.d(TAG, "base64 decode bytes:" + EasyUtils.convertByteArrayToString(decode));
            byte[] decrypt = EMClient.getInstance().getEncryptProvider().decrypt(decode, str2);
            EMLog.d(TAG, "decrypt bytes:" + EasyUtils.convertByteArrayToString(decrypt));
            String str3 = new String(decrypt, C.UTF8_NAME);
            EMLog.d(TAG, "descripted str:" + str3);
            return str3;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String encryptFile(String str, String str2) {
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile = null;
        try {
            EMLog.d(TAG, "try to encrypt file:" + str);
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
            try {
                int length = (int) randomAccessFile2.length();
                EMLog.d(TAG, "try to encrypt file:" + str + " original len:" + length);
                byte[] bArr = new byte[length];
                int read = randomAccessFile2.read(bArr);
                if (read != length) {
                    EMLog.e(TAG, "error read file, file len:" + length + " readLen:" + read);
                    randomAccessFile2.close();
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused) {
                    }
                    return str;
                }
                byte[] encrypt = EMClient.getInstance().getEncryptProvider().encrypt(bArr, str2);
                int lastIndexOf = str.lastIndexOf(46);
                File createTempFile = File.createTempFile("encrypted", lastIndexOf >= 0 ? str.substring(lastIndexOf) : null);
                fileOutputStream = new FileOutputStream(createTempFile);
                try {
                    fileOutputStream.write(encrypt);
                    String absolutePath = createTempFile.getAbsolutePath();
                    EMLog.d(TAG, "generated encrypted file:" + absolutePath);
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused2) {
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused3) {
                    }
                    return absolutePath;
                } catch (Exception e) {
                    e = e;
                    randomAccessFile = randomAccessFile2;
                    try {
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused4) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused6) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused7) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    static String encryptMessage(String str, String str2) {
        try {
            EMEncryptProvider encryptProvider = EMClient.getInstance().getEncryptProvider();
            byte[] bytes = str.getBytes(C.UTF8_NAME);
            EMLog.d(TAG, "utf-8 bytes:" + EasyUtils.convertByteArrayToString(bytes));
            byte[] encrypt = encryptProvider.encrypt(bytes, str2);
            EMLog.d(TAG, "encrypted bytes:" + EasyUtils.convertByteArrayToString(encrypt));
            byte[] encode = Base64.encode(encrypt, 0);
            EMLog.d(TAG, "base64 bytes:" + EasyUtils.convertByteArrayToString(encode));
            String str3 = new String(encode);
            EMLog.d(TAG, "encrypted str:" + str3);
            return str3;
        } catch (Exception e) {
            e.printStackTrace();
            EMLog.e(TAG, "encryption error, send plain msg");
            return str;
        }
    }
}