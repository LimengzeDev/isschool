package com.tencent.tbs.one.impl.common.a;

import com.tencent.tbs.one.impl.a.g;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public final class a extends com.tencent.tbs.one.impl.a.b<byte[]> {
    private String b;
    private File c;
    private ZipEntry d;
    private ZipOutputStream e;
    private int f = 0;

    public a(String str) {
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            a(1001, "Log path not exist or not directory!", new Throwable());
            return;
        }
        this.b = str;
        this.d = new ZipEntry("onelog");
        File a = a("log_", ".zip.tmp", file);
        this.c = a;
        a.getAbsolutePath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(this.c)));
            this.e = zipOutputStream;
            zipOutputStream.putNextEntry(this.d);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static File a(String str, String str2, File file) {
        File[] listFiles = file.listFiles();
        for (int i = 0; i < listFiles.length; i++) {
            String name = listFiles[i].getName();
            if (name.startsWith(str) && name.endsWith(str2)) {
                listFiles[i].delete();
            }
        }
        return new File(file, str + System.currentTimeMillis() + str2);
    }

    private void a(File file) {
        if (file.getAbsolutePath().endsWith(".zip.tmp")) {
            file.getAbsolutePath();
            return;
        }
        int i = this.f;
        this.f = i + 1;
        a(i);
        file.getAbsolutePath();
        byte[] bArr = new byte[4096];
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file), 4096);
                while (true) {
                    try {
                        int read = bufferedInputStream2.read(bArr, 0, 4096);
                        if (read == -1) {
                            this.e.flush();
                            try {
                                bufferedInputStream2.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        this.e.write(bArr, 0, read);
                    } catch (IOException e2) {
                        e = e2;
                        bufferedInputStream = bufferedInputStream2;
                        e.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                                return;
                            } catch (IOException e3) {
                                e3.printStackTrace();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void c() {
        File file = this.c;
        if (file != null) {
            file.delete();
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x012c A[EDGE_INSN: B:146:0x012c->B:67:0x012c ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0128 A[Catch: IOException -> 0x013c, all -> 0x015f, LOOP:4: B:64:0x0121->B:66:0x0128, LOOP_END, TryCatch #16 {all -> 0x015f, blocks: (B:63:0x011f, B:64:0x0121, B:66:0x0128, B:67:0x012c, B:78:0x0143), top: B:132:0x0116 }] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.zip.ZipOutputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.tencent.tbs.one.impl.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        RandomAccessFile randomAccessFile;
        IOException iOException;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        FileInputStream fileInputStream;
        byte[] bArr;
        int read;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        File file = new File(this.b);
        if (!file.isDirectory()) {
            String str = "\"" + this.b + "\" input path is not a Directory , please input the right path of the directory";
            a(1001, str, new Throwable(str));
            c();
            return;
        }
        File[] listFiles = file.listFiles();
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i].isDirectory()) {
                linkedList.add(listFiles[i]);
            } else {
                linkedList2.add(listFiles[i]);
            }
        }
        while (!linkedList.isEmpty()) {
            File[] listFiles2 = ((File) linkedList.removeFirst()).listFiles();
            for (int i2 = 0; i2 < listFiles2.length; i2++) {
                if (listFiles2[i2].isDirectory()) {
                    linkedList.add(listFiles2[i2]);
                } else {
                    linkedList2.add(listFiles2[i2]);
                }
            }
        }
        Collections.sort(linkedList2, new Comparator<File>() { // from class: com.tencent.tbs.one.impl.common.a.a.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(File file2, File file3) {
                File file4 = file2;
                File file5 = file3;
                if (file4.lastModified() > file5.lastModified()) {
                    return 1;
                }
                return file4.lastModified() < file5.lastModified() ? -1 : 0;
            }
        });
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            a((File) it.next());
        }
        ZipOutputStream zipOutputStream = this.e;
        RandomAccessFile randomAccessFile2 = 0;
        r2 = null;
        r2 = null;
        byte[] bArr2 = null;
        FileInputStream fileInputStream2 = null;
        if (zipOutputStream != null) {
            try {
                try {
                    zipOutputStream.closeEntry();
                    this.e.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } finally {
                this.e = null;
            }
        }
        try {
            randomAccessFile = new RandomAccessFile(this.c, "rw");
            try {
                try {
                    int parseInt = Integer.parseInt("00001000", 2);
                    randomAccessFile.seek(7L);
                    int read2 = randomAccessFile.read();
                    int i3 = read2 & parseInt;
                    int i4 = parseInt;
                    if (i3 > 0) {
                        randomAccessFile.seek(7L);
                        int i5 = (~parseInt) & 255 & read2;
                        randomAccessFile.write(i5);
                        i4 = i5;
                    }
                    try {
                        randomAccessFile.close();
                        iOException = i4;
                    } catch (IOException e3) {
                        g.c("Exception replace wrong zip byte! ", e3);
                        iOException = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    g.c("Exception replace wrong zip byte! ", e);
                    iOException = e;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                            iOException = e;
                        } catch (IOException e5) {
                            g.c("Exception replace wrong zip byte! ", e5);
                            iOException = e5;
                        }
                    }
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        fileInputStream = new FileInputStream(this.c);
                        try {
                            bArr = new byte[8192];
                            while (true) {
                                read = fileInputStream.read(bArr);
                                if (read != -1) {
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                            byteArrayOutputStream.flush();
                            bArr2 = byteArrayOutputStream.toByteArray();
                            try {
                                fileInputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        } catch (IOException e7) {
                            e = e7;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                }
                            }
                            byteArrayOutputStream.close();
                            c();
                            a((a) bArr2);
                        }
                        byteArrayOutputStream.close();
                        c();
                        a((a) bArr2);
                    } catch (Throwable th) {
                        fileInputStream2 = iOException;
                        th = th;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != 0) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e11) {
                        g.c("Exception replace wrong zip byte! ", e11);
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            if (randomAccessFile2 != 0) {
            }
            throw th;
        }
        byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fileInputStream = new FileInputStream(this.c);
            bArr = new byte[8192];
            while (true) {
                read = fileInputStream.read(bArr);
                if (read != -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr2 = byteArrayOutputStream.toByteArray();
            fileInputStream.close();
        } catch (IOException e13) {
            e = e13;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            if (fileInputStream2 != null) {
            }
            byteArrayOutputStream.close();
            throw th;
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e14) {
            e14.printStackTrace();
        }
        c();
        a((a) bArr2);
    }
}