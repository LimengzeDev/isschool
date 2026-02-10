package com.huawei.secure.android.common.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

public class ZipUtil {
    private static final String a = "ZipUtil";
    private static final int b = 104857600;
    private static final int c = 100;
    private static final int d = 4096;
    private static final String e = "..";
    private static final String[] f = {"..\\", "../", "./", ".\\.\\", "%00", "..%2F", "..%5C", ".%2F"};

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:60:0x00ff
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private static java.util.List<java.io.File> a(java.io.File r18, java.io.File r19, long r20, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.a(java.io.File, java.io.File, long, boolean, boolean):java.util.List");
    }

    private static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (a(file.getParentFile())) {
            try {
                return file.createNewFile();
            } catch (IOException unused) {
                Log.e(a, "createOrExistsFile IOException ");
                return false;
            }
        }
        return false;
    }

    private static File c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(str);
    }

    private static String d(String str) {
        int lastIndexOf;
        return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(lastIndexOf + 1);
    }

    private static void e(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            c(file);
        } else if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                for (File file2 : listFiles) {
                    e(file2);
                }
                c(file);
                return;
            }
            c(file);
        }
    }

    @Deprecated
    public static boolean unZip(String str, String str2, boolean z) throws SecurityCommonException {
        return unZip(str, str2, 104857600L, 100, z);
    }

    public static List<File> unZipNew(String str, String str2, boolean z) throws SecurityCommonException {
        return unZipNew(str, str2, 104857600L, 100, z);
    }

    private static void c(File file) {
        if (file == null || file.delete()) {
            return;
        }
        LogsUtil.e(a, "delete file error");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.a, "unzip  over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
        r2 = false;
        r3 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.io.OutputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unZip(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        ZipInputStream zipInputStream;
        ?? r10;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream;
        ?? r7;
        String normalize;
        FileOutputStream fileOutputStream3;
        FileInputStream fileInputStream2;
        String str3 = str2;
        boolean z2 = false;
        if (a(str, str2, j, i)) {
            if (str3.endsWith(File.separator) && str2.length() > File.separator.length()) {
                str3 = str3.substring(0, str2.length() - File.separator.length());
            }
            boolean z3 = true;
            int i2 = 4096;
            byte[] bArr = new byte[4096];
            ArrayList arrayList = new ArrayList();
            FileInputStream fileInputStream3 = null;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
                    fileOutputStream2 = null;
                    int i3 = 0;
                    while (true) {
                        try {
                            try {
                                ZipEntry nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                String replaceAll = nextEntry.getName().replaceAll("\\\\", "/");
                                File file = new File(str3, replaceAll);
                                if (e(Normalizer.normalize(replaceAll, Normalizer.Form.NFKC))) {
                                    Log.e(a, "zipPath is a invalid path: " + d(normalize));
                                    z3 = false;
                                    break;
                                }
                                if (z && file.exists() && file.isFile()) {
                                    e(file);
                                }
                                if (nextEntry.isDirectory()) {
                                    d(file);
                                    arrayList.add(file);
                                    fileInputStream2 = fileInputStream3;
                                } else {
                                    File parentFile = file.getParentFile();
                                    if (parentFile != null && !parentFile.exists()) {
                                        d(parentFile);
                                    }
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        r10 = new BufferedOutputStream(fileOutputStream);
                                        while (true) {
                                            try {
                                                try {
                                                    int read = zipInputStream.read(bArr, z2 ? 1 : 0, i2);
                                                    if (read == -1) {
                                                        break;
                                                    }
                                                    i3 += read;
                                                    if (i3 <= j) {
                                                        z2 = false;
                                                        r10.write(bArr, 0, read);
                                                        i2 = 4096;
                                                    } else {
                                                        try {
                                                            break;
                                                        } catch (IOException e2) {
                                                            e = e2;
                                                            fileOutputStream3 = fileOutputStream;
                                                            z2 = false;
                                                            fileOutputStream = fileOutputStream3;
                                                            fileInputStream3 = fileInputStream;
                                                            try {
                                                                LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                                                fileInputStream = fileInputStream3;
                                                                r7 = r10;
                                                                fileOutputStream2 = fileOutputStream;
                                                                a(fileInputStream, (BufferedOutputStream) r7, zipInputStream, fileOutputStream2);
                                                                if (!z2) {
                                                                }
                                                                return z2;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                a(fileInputStream3, (BufferedOutputStream) r10, zipInputStream, fileOutputStream);
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fileInputStream3 = fileInputStream;
                                                    a(fileInputStream3, (BufferedOutputStream) r10, zipInputStream, fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                                fileOutputStream3 = fileOutputStream;
                                            }
                                        }
                                        arrayList.add(file);
                                        r10.flush();
                                        IOUtil.closeSecure((OutputStream) r10);
                                        IOUtil.closeSecure((OutputStream) fileOutputStream);
                                        fileInputStream2 = r10;
                                        fileOutputStream2 = fileOutputStream;
                                    } catch (IOException e4) {
                                        e = e4;
                                        r10 = fileInputStream3;
                                        fileInputStream3 = fileInputStream;
                                        LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                        fileInputStream = fileInputStream3;
                                        r7 = r10;
                                        fileOutputStream2 = fileOutputStream;
                                        a(fileInputStream, (BufferedOutputStream) r7, zipInputStream, fileOutputStream2);
                                        if (!z2) {
                                        }
                                        return z2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r10 = fileInputStream3;
                                        fileInputStream3 = fileInputStream;
                                        a(fileInputStream3, (BufferedOutputStream) r10, zipInputStream, fileOutputStream);
                                        throw th;
                                    }
                                }
                                try {
                                    zipInputStream.closeEntry();
                                    i2 = 4096;
                                    fileInputStream3 = fileInputStream2;
                                } catch (IOException e5) {
                                    e = e5;
                                    FileOutputStream fileOutputStream4 = fileOutputStream2;
                                    r10 = fileInputStream2;
                                    fileOutputStream3 = fileOutputStream4;
                                    fileOutputStream = fileOutputStream3;
                                    fileInputStream3 = fileInputStream;
                                    LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                    fileInputStream = fileInputStream3;
                                    r7 = r10;
                                    fileOutputStream2 = fileOutputStream;
                                    a(fileInputStream, (BufferedOutputStream) r7, zipInputStream, fileOutputStream2);
                                    if (!z2) {
                                    }
                                    return z2;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                fileOutputStream = fileOutputStream2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream = fileOutputStream2;
                        }
                    }
                    IOUtil.closeSecure((InputStream) zipInputStream);
                    IOUtil.closeSecure((InputStream) fileInputStream);
                    z2 = z3;
                    r7 = fileInputStream3;
                } catch (IOException e7) {
                    e = e7;
                    zipInputStream = null;
                    r10 = null;
                    fileOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    zipInputStream = null;
                    r10 = null;
                    fileOutputStream = null;
                }
            } catch (IOException e8) {
                e = e8;
                zipInputStream = null;
                r10 = null;
                fileOutputStream = null;
            } catch (Throwable th6) {
                th = th6;
                zipInputStream = null;
                r10 = null;
                fileOutputStream = null;
            }
            a(fileInputStream, (BufferedOutputStream) r7, zipInputStream, fileOutputStream2);
            if (!z2) {
                a(arrayList);
            }
            return z2;
        }
        return false;
    }

    public static List<File> unZipNew(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        if (a(str, str2, j, i)) {
            if (str2.endsWith(File.separator) && str2.length() > File.separator.length()) {
                str2 = str2.substring(0, str2.length() - File.separator.length());
            }
            return a(c(str), c(str2), j, z, false);
        }
        return null;
    }

    private static void d(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        LogsUtil.e(a, "mkdirs error , files exists or IOException.");
    }

    private static File b(String str) {
        a(str);
        return new File(str);
    }

    private static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(a, "isContainInvalidStr: name is null");
            return false;
        } else if (str.equals(e)) {
            return true;
        } else {
            for (String str2 : f) {
                if (str.contains(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str) || !e(str)) {
            return;
        }
        Log.e(a, "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    private static boolean a(File file) {
        return file != null && (!file.exists() ? !file.mkdirs() : !file.isDirectory());
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c3 -> B:45:0x00c6). Please submit an issue!!! */
    private static boolean a(String str, long j, int i, boolean z) {
        ZipFile zipFile;
        ZipEntry nextElement;
        boolean z2 = false;
        ZipFile zipFile2 = null;
        try {
            try {
                try {
                    if (!z) {
                        zipFile = new ZipFile(str);
                    } else {
                        LogsUtil.i(a, "not a utf8 zip file, use gbk open zip file : " + str);
                        zipFile = new ZipFile(str, Charset.forName("GBK"));
                    }
                    ZipFile zipFile3 = zipFile;
                    Enumeration<? extends ZipEntry> entries = zipFile3.entries();
                    long j2 = 0;
                    boolean z3 = true;
                    int i2 = 0;
                    while (true) {
                        if (!entries.hasMoreElements()) {
                            break;
                        }
                        try {
                            nextElement = entries.nextElement();
                            j2 += nextElement.getSize();
                            i2++;
                        } catch (IllegalArgumentException e2) {
                            LogsUtil.i(a, "not a utf8 zip file, IllegalArgumentException : " + e2.getMessage());
                            if (Build.VERSION.SDK_INT >= 24) {
                                z3 = a(str, j, i, true);
                                z2 = z3;
                                zipFile3.close();
                                return z2;
                            }
                            LogsUtil.e(a, "File is not a utf8 zip file and Build.VERSION_CODES < 24");
                            z3 = false;
                        }
                        if (e(nextElement.getName()) || i2 >= i || j2 > j || nextElement.getSize() == -1) {
                            break;
                        }
                    }
                    LogsUtil.e(a, "File name is invalid or too many files or too big");
                    zipFile3.close();
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            zipFile2.close();
                        } catch (IOException unused) {
                            LogsUtil.e(a, "close zipFile IOException ");
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                LogsUtil.e(a, "close zipFile IOException ");
            }
        } catch (IOException e3) {
            LogsUtil.e(a, "not a valid zip file, IOException : " + e3.getMessage());
            if (0 != 0) {
                zipFile2.close();
            }
        }
        return z2;
    }

    private static boolean a(String str, String str2, long j, int i) throws SecurityCommonException {
        if (!TextUtils.isEmpty(str) && !e(str)) {
            if (!TextUtils.isEmpty(str2) && !e(str2)) {
                if (a(str, j, i, false)) {
                    return true;
                }
                LogsUtil.e(a, "zip file contains valid chars or too many files");
                throw new SecurityCommonException("unsecure zipfile!");
            }
            LogsUtil.e(a, "target directory is not valid");
            return false;
        }
        LogsUtil.e(a, "zip file is not valid");
        return false;
    }

    private static boolean a(List<File> list) {
        try {
            for (File file : list) {
                e(file);
            }
            return true;
        } catch (Exception e2) {
            LogsUtil.e(a, "unzip fail delete file failed" + e2.getMessage());
            return false;
        }
    }

    private static void a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }
}