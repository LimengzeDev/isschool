package cn.jpush.android.w;

import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.d;
import cn.jpush.android.ad.m;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.conn.ConnectTimeoutException;

public class a {
    public static final String a = d.b(new byte[]{32, 0, 14, 41, 38, 38, 63, 1, 23, 43});
    private static final String b = d.b(new byte[]{62, 82, 38, 113, 19, 93, 73, 85, 84, 2, 23, 92, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, 93, 49, 82});
    private static HashMap<String, String> c = new HashMap<>();

    public static String a(String str) {
        HashMap<String, String> hashMap = c;
        if (hashMap == null || hashMap.size() <= 0 || !c.containsKey(str)) {
            return null;
        }
        return c.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, int i, long j) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        String str2;
        Exception e;
        AssertionError e2;
        Logger.d("HttpManager", "action:httpSimpleGet - " + str);
        i = (i < 1 || i > 10) ? 1 : 1;
        j = (j < 200 || j > JConstants.MIN) ? 2000L : 2000L;
        int i2 = 0;
        int i3 = -1;
        String str3 = null;
        while (true) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setRequestProperty("Connection", "Close");
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    i3 = httpURLConnection.getResponseCode();
                    Logger.v("HttpManager", "statusCode:" + i3);
                } catch (Throwable unused) {
                    inputStream = null;
                }
            } catch (Throwable unused2) {
                httpURLConnection = null;
                inputStream = null;
            }
            if (i3 == 200) {
                inputStream = httpURLConnection.getInputStream();
                try {
                    str2 = new String(a(inputStream), "UTF-8");
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                    try {
                        Logger.d("HttpManager", "httpSimpleGet failed,retriedCount:" + i2 + ",statusCode:" + i3);
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused5) {
                            }
                        }
                        try {
                            m.a((Closeable) inputStream);
                        } catch (AssertionError e3) {
                            str2 = str3;
                            e2 = e3;
                            Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e2.toString());
                            str3 = str2;
                            if (i2 < i) {
                            }
                        } catch (Exception e4) {
                            str2 = str3;
                            e = e4;
                            Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                            str3 = str2;
                            if (i2 < i) {
                            }
                        }
                        if (i2 < i) {
                        }
                    } catch (Throwable th) {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused6) {
                            }
                        }
                        m.a((Closeable) inputStream);
                        throw th;
                        break;
                    }
                }
                try {
                    m.a((Closeable) inputStream);
                    return str2;
                } catch (AssertionError e5) {
                    e2 = e5;
                    Logger.e("HttpManager", "Catch AssertionError to avoid http close crash - " + e2.toString());
                    str3 = str2;
                    if (i2 < i) {
                    }
                } catch (Exception e6) {
                    e = e6;
                    Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                    str3 = str2;
                    if (i2 < i) {
                    }
                }
            } else {
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused7) {
                    }
                }
                m.a((Closeable) null);
                if (i2 < i) {
                    return str3;
                }
                i2++;
                try {
                    Thread.sleep(j);
                } catch (InterruptedException unused8) {
                }
            }
        }
    }

    public static byte[] a(InputStream inputStream) {
        return m.b(inputStream);
    }

    public static byte[] a(String str, int i, int i2) {
        return a(str, i, i2, false);
    }

    public static byte[] a(String str, int i, int i2, boolean z) {
        byte[] bArr = null;
        for (int i3 = 0; i3 < i; i3++) {
            bArr = a(str, i2, z);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    public static byte[] a(String str, int i, long j, int i2) {
        byte[] bArr = null;
        for (int i3 = 0; i3 < i2; i3++) {
            bArr = b(str, i, j);
            if (bArr != null) {
                break;
            }
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x012b, code lost:
        if (r2 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x012d, code lost:
        r2.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014e, code lost:
        if (r2 == null) goto L44;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x013e: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:80:0x0143, block:B:78:0x013e */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128 A[Catch: all -> 0x0151, TRY_ENTER, TryCatch #8 {all -> 0x0151, blocks: (B:56:0x00f9, B:58:0x00fe, B:69:0x0128, B:71:0x012d, B:84:0x014b), top: B:100:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135 A[Catch: all -> 0x013d, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x013d, blocks: (B:67:0x010e, B:75:0x0135), top: B:103:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b A[Catch: all -> 0x0151, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0151, blocks: (B:56:0x00f9, B:58:0x00fe, B:69:0x0128, B:71:0x012d, B:84:0x014b), top: B:100:0x0020 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] a(String str, int i, boolean z) {
        InputStream inputStream;
        InputStream inputStream2;
        byte[] bArr;
        String str2;
        Logger.d("HttpManager", "action:httpGetIconBytes-" + str);
        if (i <= 30720) {
            i = 30720;
        }
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream3 = null;
        httpURLConnection = null;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection2.setRequestProperty("Accept-Encoding", "identity");
                        httpURLConnection2.addRequestProperty("Connection", "Close");
                        httpURLConnection2.setConnectTimeout(30000);
                        httpURLConnection2.setReadTimeout(5000);
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (responseCode == 200) {
                            int contentLength = httpURLConnection2.getContentLength();
                            inputStream2 = httpURLConnection2.getInputStream();
                            if (inputStream2 != null) {
                                try {
                                    bArr = a(inputStream2);
                                } catch (SocketTimeoutException | ConnectTimeoutException unused) {
                                    bArr = null;
                                    httpURLConnection = httpURLConnection2;
                                    if (z) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bArr = null;
                                    httpURLConnection = httpURLConnection2;
                                    Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                    if (inputStream2 != null) {
                                    }
                                }
                            } else {
                                bArr = null;
                            }
                            try {
                                if (bArr == null || contentLength == 0) {
                                    Logger.d("HttpManager", "httpGetIconBytes - Unexpected: downloaded bytes content length is 0");
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return null;
                                } else if (contentLength > i) {
                                    Logger.d("HttpManager", "httpGetIconBytes - Unexpected:icon  size too big,max size is" + i);
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return null;
                                } else if (bArr.length < contentLength) {
                                    Logger.d("HttpManager", "httpGetIconBytes - Download bytes failed. Got bytes len < header content length.");
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return null;
                                } else {
                                    inputStream3 = inputStream2;
                                }
                            } catch (SocketTimeoutException | ConnectTimeoutException unused5) {
                                httpURLConnection = httpURLConnection2;
                                if (z) {
                                    c.put(str, "1000");
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                httpURLConnection = httpURLConnection2;
                                Logger.w("HttpManager", "httpGetIconBytes failed:" + th.getMessage());
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                            }
                        } else {
                            if (400 == responseCode) {
                                str2 = "httpGetIconBytes - server response failure - " + str;
                            } else if (404 == responseCode) {
                                str2 = "httpGetIconBytes - Request path does not exist: 404 - " + str;
                            } else {
                                str2 = "httpGetIconBytes - Other wrong response status - " + responseCode + ", url:" + str;
                            }
                            Logger.d("HttpManager", str2);
                            bArr = null;
                        }
                        if (inputStream3 != null) {
                            inputStream3.close();
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (SocketTimeoutException | ConnectTimeoutException unused6) {
                        inputStream2 = null;
                        bArr = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream2 = null;
                        bArr = null;
                    }
                } catch (Throwable unused7) {
                }
            } catch (SocketTimeoutException | ConnectTimeoutException unused8) {
                inputStream2 = null;
                bArr = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream2 = null;
                bArr = null;
            }
            return bArr;
        } catch (Throwable th5) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable unused9) {
                    throw th5;
                }
            }
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th5;
        }
    }

    public static void b(String str) {
        try {
            HashMap<String, String> hashMap = c;
            if (hashMap != null) {
                hashMap.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
        if (r8 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00be, code lost:
        if (r8 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
        r8.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] b(String str, int i, long j) {
        HttpURLConnection httpURLConnection;
        Exception e;
        byte[] bArr;
        StringBuilder sb;
        String str2;
        i = (i < 1 || i > 10) ? 1 : 1;
        j = (j < 200 || j > JConstants.MIN) ? 2000L : 2000L;
        Logger.d("HttpManager", "action:httpGet - " + str);
        int i2 = -1;
        int i3 = 0;
        InputStream inputStream = null;
        HttpURLConnection httpURLConnection2 = null;
        int i4 = 0;
        while (true) {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        try {
                            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                            httpURLConnection.addRequestProperty("Connection", "Close");
                            i2 = httpURLConnection.getResponseCode();
                            Logger.v("HttpManager", "statusCode:" + i2);
                            if (i2 == 200) {
                                i4 = httpURLConnection.getContentLength();
                                inputStream = httpURLConnection.getInputStream();
                                if (inputStream == null) {
                                    bArr = null;
                                    break;
                                }
                                bArr = a(inputStream);
                                break;
                            } else if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection2 = httpURLConnection;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            throw th;
                        }
                    } catch (SSLHandshakeException e2) {
                        e = e2;
                        httpURLConnection2 = httpURLConnection;
                        Logger.dd("HttpManager", "Catch SSLHandshakeException, http client execute error!" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        bArr = null;
                        if (200 != i2) {
                        }
                        sb.append(str);
                        Logger.d("HttpManager", sb.toString());
                        return null;
                    } catch (SSLPeerUnverifiedException unused4) {
                        httpURLConnection2 = httpURLConnection;
                        Logger.ee("HttpManager", "Catch SSLPeerUnverifiedException, http client execute error!");
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        if (i3 >= i) {
                            return null;
                        }
                        i3++;
                        try {
                            Thread.sleep(i3 * j);
                        } catch (InterruptedException unused6) {
                        }
                    } catch (Exception e3) {
                        e = e3;
                        Logger.d("HttpManager", "http client execute error:" + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused7) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (SSLHandshakeException e4) {
                e = e4;
            } catch (SSLPeerUnverifiedException unused8) {
            } catch (Exception e5) {
                httpURLConnection = httpURLConnection2;
                e = e5;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused9) {
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (200 != i2) {
            try {
                if (i4 == 0) {
                    Logger.d("HttpManager", "Unexpected: downloaded bytes content length is 0");
                    return null;
                } else if (bArr.length < i4) {
                    Logger.d("HttpManager", "Download bytes failed. Got bytes len < header content length.");
                    return null;
                } else {
                    return bArr;
                }
            } catch (Exception e6) {
                sb = new StringBuilder();
                sb.append("parse response error:");
                str = e6.getMessage();
            }
        } else {
            if (400 == i2) {
                sb = new StringBuilder();
                str2 = "server response failure - ";
            } else if (404 == i2) {
                sb = new StringBuilder();
                str2 = "Request path does not exist: 404 - ";
            } else {
                sb = new StringBuilder();
                sb.append("Other wrong response status - ");
                sb.append(i2);
                str2 = ", url:";
            }
            sb.append(str2);
        }
        sb.append(str);
        Logger.d("HttpManager", sb.toString());
        return null;
    }
}