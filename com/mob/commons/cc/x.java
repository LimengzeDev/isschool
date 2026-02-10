package com.mob.commons.cc;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigInteger;
import java.net.UnknownHostException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class x {
    public static int a() {
        return 70;
    }

    private x() {
    }

    public static c a(String... strArr) {
        return a((Object[]) strArr);
    }

    public static c a(byte[]... bArr) {
        return a((Object[]) bArr);
    }

    private static c a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i = 1; i < objArr.length; i++) {
            cVar.a(objArr[i]);
        }
        return cVar;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c {
        private d a;

        private c(Object obj) {
            this.a = new d(obj);
        }

        public c a(Object obj) {
            this.a.a(obj);
            return this;
        }

        public d a(String str, Object obj) {
            return this.a.a(str, obj);
        }

        public d a(String str, Class<?> cls) {
            return this.a.a(str, cls);
        }

        public void a() throws Throwable {
            this.a.a();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class d {
        private ArrayList<Object> a;
        private ArrayList<Object> b;
        private HashMap<String, Object> c;
        private HashMap<String, Object> d;
        private String e;
        private HashMap<Class<?>, Class<? extends t<?>>> f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.a = arrayList;
            arrayList.add(obj);
            this.b = new ArrayList<>();
            this.c = new HashMap<>();
            this.d = new HashMap<>();
            this.f = new HashMap<>();
            this.c.put("t_map", this.d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Object obj) {
            this.a.add(obj);
        }

        public d a(String str, Object obj) {
            this.c.put(str, obj);
            return this;
        }

        public d a(String str, Class<?> cls) {
            w.a.put(str, cls);
            return this;
        }

        public d a(String str) {
            this.e = str;
            return this;
        }

        public <T> d a(Class<T> cls, Class<? extends t<T>> cls2) {
            this.f.put(cls, cls2);
            return this;
        }

        public void a() throws Throwable {
            byte[] bArr;
            InputStream byteArrayInputStream;
            ArrayList<y> arrayList = new ArrayList<>();
            String str = this.e;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
                System.arraycopy(bArr, 0, new byte[16], 0, Math.min(bArr.length, 16));
            } else {
                bArr = null;
            }
            try {
                u uVar = new u();
                Iterator<Object> it = this.a.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        byteArrayInputStream = new FileInputStream((String) next);
                    } else if (next instanceof byte[]) {
                        byteArrayInputStream = new ByteArrayInputStream((byte[]) next);
                    } else {
                        throw new ClassCastException("program is not string or byte array");
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    a(byteArrayInputStream, arrayList, uVar);
                    this.d.put("l_t", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends t<?>>> entry : this.f.entrySet()) {
                    uVar.a(entry.getKey(), entry.getValue());
                }
                new w(arrayList, this.b).a(this.c, uVar);
            } catch (Throwable th) {
                th = th;
                if (bArr != null) {
                    String cls = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof v) {
                        th = th.getCause();
                    }
                    throw new v(a(bArr, cls + " " + a(th)), th);
                }
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:18:0x0032, B:20:0x0036, B:24:0x0042), top: B:44:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0042 A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:18:0x0032, B:20:0x0036, B:24:0x0042), top: B:44:0x0032 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String a(Throwable th) {
            if (th == null) {
                return "";
            }
            StringWriter stringWriter = null;
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                try {
                    if (th2 instanceof UnknownHostException) {
                        return "";
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        if (!(th instanceof OutOfMemoryError)) {
                            String a = com.mob.commons.l.a("023(glMhk'gn<kfe2gjhefl^fehWgn7k+flfk_gTglkhfmfmfh");
                            if (stringWriter != null) {
                                try {
                                    stringWriter.close();
                                } catch (Throwable unused) {
                                }
                            }
                            return a;
                        }
                        String message = th.getMessage();
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        return message;
                    } catch (Throwable th4) {
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        throw th4;
                    }
                }
            }
            StringWriter stringWriter2 = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter(stringWriter2);
                th.printStackTrace(printWriter);
                printWriter.flush();
                printWriter.close();
                String stringWriter3 = stringWriter2.toString();
                try {
                    stringWriter2.close();
                } catch (Throwable unused4) {
                }
                return stringWriter3;
            } catch (Throwable th5) {
                th = th5;
                stringWriter = stringWriter2;
                if (!(th instanceof OutOfMemoryError)) {
                }
            }
        }

        private String a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr != null) {
                try {
                    byte[] bytes = str.getBytes("UTF-8");
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.mob.commons.l.a("003+hfikgn"));
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.mob.commons.l.a("003Uhfikgn"));
                    sb.append(com.mob.commons.l.a("003n@ikgf"));
                    sb.append(com.mob.commons.l.a("008EhlVnHinkegfgnkmin"));
                    sb.append(com.mob.commons.l.a("006f)fefefk0g6gl"));
                    Provider provider = Security.getProvider(com.mob.commons.l.a("002+hlgf"));
                    if (provider != null) {
                        cipher = Cipher.getInstance(sb.toString(), provider);
                    } else {
                        cipher = Cipher.getInstance(sb.toString(), com.mob.commons.l.a("002Qhlgf"));
                    }
                    cipher.init(1, secretKeySpec);
                    byte[] bArr2 = new byte[cipher.getOutputSize(bytes.length)];
                    cipher.doFinal(bArr2, cipher.update(bytes, 0, bytes.length, bArr2, 0));
                    return new BigInteger(1, bArr2).toString(16);
                } catch (Throwable unused) {
                    return "";
                }
            }
            return str;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:6|(2:7|8)|(21:(24:12|13|14|15|26|27|(1:29)|30|31|(1:33)|34|35|(1:37)|38|39|(1:41)|42|43|(1:45)|46|47|(9:49|50|51|53|54|55|(3:57|58|59)|68|69)(3:132|(1:134)|135)|70|(4:72|(1:74)(1:124)|75|(4:(3:78|(2:80|81)(1:83)|82)|84|85|(8:87|88|89|(7:98|99|101|102|103|104|105)|91|92|93|94)(2:120|121))(2:122|123))(2:125|126))|26|27|(0)|30|31|(0)|34|35|(0)|38|39|(0)|42|43|(0)|46|47|(0)(0)|70|(0)(0))|141|142|143|144|13|14|15) */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x01e2, code lost:
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x01e3, code lost:
            r7 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x01e5, code lost:
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x01ec, code lost:
            r2.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x01f0, code lost:
            r7.close();
         */
        /* JADX WARN: Removed duplicated region for block: B:107:0x01ec A[Catch: all -> 0x01f3, TRY_ENTER, TryCatch #7 {all -> 0x01f3, blocks: (B:107:0x01ec, B:108:0x01f0), top: B:127:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x01f0 A[Catch: all -> 0x01f3, TRY_LEAVE, TryCatch #7 {all -> 0x01f3, blocks: (B:107:0x01ec, B:108:0x01f0), top: B:127:0x01ea }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[Catch: all -> 0x01df, LOOP:0: B:18:0x0041->B:19:0x0043, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[Catch: all -> 0x01df, LOOP:1: B:21:0x0056->B:22:0x0058, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[Catch: all -> 0x01df, LOOP:2: B:24:0x006b->B:25:0x006d, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: all -> 0x01df, LOOP:3: B:27:0x0080->B:28:0x0082, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0097 A[Catch: all -> 0x01df, LOOP:4: B:30:0x0095->B:31:0x0097, LOOP_END, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0103 A[Catch: all -> 0x01df, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01d7 A[Catch: all -> 0x01df, TryCatch #12 {all -> 0x01df, blocks: (B:17:0x0033, B:19:0x0043, B:20:0x0051, B:22:0x0058, B:23:0x0066, B:25:0x006d, B:26:0x007b, B:28:0x0082, B:29:0x0090, B:31:0x0097, B:32:0x00a5, B:34:0x00ab, B:43:0x00da, B:56:0x00fb, B:58:0x0103, B:60:0x011a, B:62:0x012d, B:65:0x013f, B:67:0x014c, B:68:0x014f, B:69:0x015a, B:71:0x0162, B:92:0x01c7, B:93:0x01ce, B:94:0x01cf, B:95:0x01d6, B:61:0x0124, B:96:0x01d7, B:97:0x01de, B:50:0x00e6, B:52:0x00ed, B:51:0x00ea, B:55:0x00f1), top: B:137:0x0033 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a(InputStream inputStream, ArrayList<y> arrayList, u uVar) throws Throwable {
            InputStream inputStream2;
            long currentTimeMillis;
            int read;
            InputStream gZIPInputStream;
            DataInputStream dataInputStream;
            int readInt;
            int i;
            int readInt2;
            int i2;
            int readInt3;
            int i3;
            int readInt4;
            int i4;
            int readInt5;
            int i5;
            a aVar;
            ByteArrayInputStream byteArrayInputStream;
            ByteArrayInputStream byteArrayInputStream2;
            if (inputStream.read() != 70) {
                inputStream.close();
                return;
            }
            DataInputStream dataInputStream2 = null;
            try {
                currentTimeMillis = System.currentTimeMillis();
                read = inputStream.read();
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
            }
            try {
                if (read != 1 && read != 2) {
                    gZIPInputStream = inputStream;
                    inputStream2 = new BufferedInputStream(gZIPInputStream, 4096);
                    dataInputStream = new DataInputStream(inputStream2);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(null);
                    readInt = dataInputStream.readInt();
                    for (i = 0; i < readInt; i++) {
                        arrayList2.add(Integer.valueOf(dataInputStream.readInt()));
                    }
                    readInt2 = dataInputStream.readInt();
                    for (i2 = 0; i2 < readInt2; i2++) {
                        arrayList2.add(Long.valueOf(dataInputStream.readLong()));
                    }
                    readInt3 = dataInputStream.readInt();
                    for (i3 = 0; i3 < readInt3; i3++) {
                        arrayList2.add(Float.valueOf(dataInputStream.readFloat()));
                    }
                    readInt4 = dataInputStream.readInt();
                    for (i4 = 0; i4 < readInt4; i4++) {
                        arrayList2.add(Double.valueOf(dataInputStream.readDouble()));
                    }
                    readInt5 = dataInputStream.readInt();
                    for (i5 = 0; i5 < readInt5; i5++) {
                        arrayList2.add(Boolean.valueOf(dataInputStream.readBoolean()));
                    }
                    int readInt6 = dataInputStream.readInt();
                    if (read != 2) {
                        byte[] bArr = new byte[dataInputStream.readInt()];
                        dataInputStream.readFully(bArr);
                        try {
                            byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                            try {
                                DataInputStream dataInputStream3 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(byteArrayInputStream2), 2048));
                                for (int i6 = 0; i6 < readInt6; i6++) {
                                    try {
                                        arrayList2.add(dataInputStream3.readUTF());
                                    } catch (Throwable th2) {
                                        th = th2;
                                        dataInputStream2 = dataInputStream3;
                                        if (dataInputStream2 != null) {
                                            dataInputStream2.close();
                                        } else if (byteArrayInputStream2 != null) {
                                            byteArrayInputStream2.close();
                                        }
                                        throw th;
                                    }
                                }
                                dataInputStream3.close();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            byteArrayInputStream2 = null;
                        }
                    } else {
                        for (int i7 = 0; i7 < readInt6; i7++) {
                            arrayList2.add(dataInputStream.readUTF());
                        }
                    }
                    if (dataInputStream.readByte() == 15) {
                        throw new RuntimeException("data has offset in pos 1");
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    this.d.put("lc_t", Long.valueOf(currentTimeMillis2 - currentTimeMillis));
                    if (dataInputStream.readBoolean()) {
                        aVar = new b(arrayList2, dataInputStream, arrayList.size());
                    } else {
                        aVar = new a(arrayList2, dataInputStream, arrayList.size());
                    }
                    int readInt7 = dataInputStream.readInt();
                    boolean readBoolean = dataInputStream.readBoolean();
                    if (dataInputStream.readByte() != 25) {
                        throw new RuntimeException("data has offset in pos 2");
                    }
                    for (int i8 = 0; i8 < readInt7; i8++) {
                        y yVar = new y();
                        yVar.a = dataInputStream.readByte();
                        if (readBoolean) {
                            aVar.a(yVar);
                        }
                        yVar.a(aVar);
                        arrayList.add(yVar);
                    }
                    if (dataInputStream.readByte() != 39) {
                        throw new RuntimeException("data has offset in pos 3");
                    }
                    long currentTimeMillis3 = System.currentTimeMillis();
                    this.d.put("lcmd_t", Long.valueOf(currentTimeMillis3 - currentTimeMillis2));
                    try {
                        byte[] bArr2 = new byte[dataInputStream.readInt()];
                        dataInputStream.readFully(bArr2);
                        if (read == 2) {
                            try {
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                try {
                                    DataInputStream dataInputStream4 = new DataInputStream(new GZIPInputStream(byteArrayInputStream));
                                    try {
                                        byte[] bArr3 = new byte[dataInputStream4.readInt()];
                                        dataInputStream4.readFully(bArr3);
                                        dataInputStream4.close();
                                        bArr2 = bArr3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        dataInputStream2 = dataInputStream4;
                                        if (dataInputStream2 != null) {
                                            dataInputStream2.close();
                                        } else if (byteArrayInputStream != null) {
                                            byteArrayInputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                byteArrayInputStream = null;
                            }
                        }
                        uVar.a(bArr2);
                        this.d.put("mreg_t", Long.valueOf(System.currentTimeMillis() - currentTimeMillis3));
                    } catch (Throwable unused) {
                    }
                    try {
                        dataInputStream.close();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(null);
                readInt = dataInputStream.readInt();
                while (i < readInt) {
                }
                readInt2 = dataInputStream.readInt();
                while (i2 < readInt2) {
                }
                readInt3 = dataInputStream.readInt();
                while (i3 < readInt3) {
                }
                readInt4 = dataInputStream.readInt();
                while (i4 < readInt4) {
                }
                readInt5 = dataInputStream.readInt();
                while (i5 < readInt5) {
                }
                int readInt62 = dataInputStream.readInt();
                if (read != 2) {
                }
                if (dataInputStream.readByte() == 15) {
                }
            } catch (Throwable th8) {
                th = th8;
                dataInputStream2 = dataInputStream;
                try {
                    if (dataInputStream2 == null) {
                    }
                } catch (Throwable unused3) {
                }
                throw th;
            }
            inputStream2 = inputStream;
            gZIPInputStream = new GZIPInputStream(inputStream2);
            inputStream2 = new BufferedInputStream(gZIPInputStream, 4096);
            dataInputStream = new DataInputStream(inputStream2);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        protected ArrayList<Object> a;
        protected DataInputStream b;
        protected int c;

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            this.a = arrayList;
            this.b = dataInputStream;
            this.c = i;
        }

        public void a() throws Throwable {
            this.b.readShort();
        }

        public <T> T b() throws Throwable {
            return (T) this.a.get(this.b.readShort());
        }

        public void a(y yVar) throws Throwable {
            yVar.b = (String) this.a.get(this.b.readShort());
            yVar.c = this.b.readShort();
        }

        public int c() {
            return this.c;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b extends a {
        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i) {
            super(arrayList, dataInputStream, i);
        }

        @Override // com.mob.commons.cc.x.a
        public void a() throws Throwable {
            this.b.readInt();
        }

        @Override // com.mob.commons.cc.x.a
        public <T> T b() throws Throwable {
            return (T) this.a.get(this.b.readInt());
        }

        @Override // com.mob.commons.cc.x.a
        public void a(y yVar) throws Throwable {
            yVar.b = (String) this.a.get(this.b.readInt());
            yVar.c = this.b.readInt();
        }
    }
}