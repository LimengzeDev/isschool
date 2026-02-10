package cn.jiguang.ao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class g {
    private static final byte[] a = {90, 65, 111, 105, 56, 125, 81, 78, 126, 38, 68, 100, 94, 84, 112, 101, 115};
    private static final byte[] b = {118, 85, 84, 75, 125, 120, 101, 89, 77, 124};
    private static final byte[] c = {116, 72, 69, 122};
    private static final byte[] d = {39, 101, 104, 67, 84, 124, 101, 57, 115, 89, 78, 54, 123, 126};

    public static Process a(String[] strArr) {
        try {
            Class<?> cls = Class.forName(c.b(a));
            Method declaredMethod = cls.getDeclaredMethod(c.b(b), new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = cls.getDeclaredMethod(c.b(c), String.class);
            declaredMethod2.setAccessible(true);
            return (Process) declaredMethod2.invoke(invoke, strArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        if (r5 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0132, code lost:
        if (r5 != null) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca A[Catch: IOException -> 0x00c6, DONT_GENERATE, TRY_LEAVE, TryCatch #7 {IOException -> 0x00c6, blocks: (B:47:0x00c2, B:51:0x00ca), top: B:91:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118 A[Catch: IOException -> 0x0114, TRY_LEAVE, TryCatch #2 {IOException -> 0x0114, blocks: (B:61:0x0110, B:65:0x0118), top: B:85:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [int] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> a(String[] strArr, int i) {
        Process process;
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        BufferedReader bufferedReader2 = null;
        ArrayList arrayList = i != 0 ? new ArrayList() : null;
        try {
            try {
                try {
                    process = a(strArr);
                } catch (Throwable unused) {
                    bufferedReader = 2;
                    String[] strArr2 = new String[strArr.length + 2];
                    System.arraycopy(new String[]{c.b(d), "-c"}, 0, strArr2, 0, 2);
                    System.arraycopy(strArr, 0, strArr2, 2, strArr.length);
                    process = a(strArr2);
                }
                if (i != 0) {
                    try {
                        i = new InputStreamReader(process.getInputStream());
                        try {
                            bufferedReader = new BufferedReader(i);
                            while (true) {
                                try {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    arrayList.add(readLine);
                                } catch (IOException e2) {
                                    e = e2;
                                    cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " exception:" + e.getMessage());
                                    if (bufferedReader != null) {
                                    }
                                    if (i != 0) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " throwable:" + th.getMessage());
                                }
                            }
                            bufferedReader2 = bufferedReader;
                            bufferedReader = bufferedReader;
                            i = i;
                        } catch (IOException e3) {
                            bufferedReader = null;
                            e = e3;
                        } catch (Throwable th3) {
                            bufferedReader = null;
                            th = th3;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        bufferedReader = null;
                        e = e;
                        i = bufferedReader;
                        cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " exception:" + e.getMessage());
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                i = new StringBuilder();
                                i.append("executeCommand  exception:");
                                i.append(e5.getMessage());
                                cn.jiguang.w.a.f("JCommonShellHelper", i.toString());
                            }
                        }
                        if (i != 0) {
                            i.close();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        th = th;
                        i = bufferedReader;
                        cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " throwable:" + th.getMessage());
                    }
                } else {
                    i = 0;
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e6) {
                        i = new StringBuilder();
                        i.append("executeCommand  exception:");
                        i.append(e6.getMessage());
                        cn.jiguang.w.a.f("JCommonShellHelper", i.toString());
                    }
                }
                if (i != 0) {
                    i.close();
                }
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e7) {
                        cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand  exception:" + e7.getMessage());
                        if (process != null) {
                        }
                    }
                }
                if (i != 0) {
                    i.close();
                }
                if (process != null) {
                    try {
                        process.exitValue();
                    } catch (IllegalThreadStateException unused2) {
                        process.destroy();
                    }
                }
            }
        } catch (IOException e8) {
            e = e8;
            process = null;
            bufferedReader = null;
            e = e;
            i = bufferedReader;
            cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " exception:" + e.getMessage());
            if (bufferedReader != null) {
            }
            if (i != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
            process = null;
            bufferedReader = null;
            th = th;
            i = bufferedReader;
            cn.jiguang.w.a.f("JCommonShellHelper", "executeCommand " + Arrays.toString(strArr) + " throwable:" + th.getMessage());
        }
        return arrayList;
    }
}