package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: Access modifiers changed from: package-private */
public class l {
    private static int d = 5;
    private static int e = 1;
    private static final String[] f = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    private Handler A;
    private boolean D;
    private Context g;
    private String h;
    private String i;
    private String j;
    private File k;
    private File l;
    private long m;
    private boolean p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private HttpURLConnection u;
    private String v;
    private final TbsLogReport.TbsLogInfo w;
    private String x;
    private int y;
    private boolean z;
    private boolean c = false;
    private int n = 30000;
    private int o = 20000;
    private boolean B = false;
    private int C = d;
    String[] a = null;
    int b = 0;

    public l(Context context) throws NullPointerException {
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        this.w = TbsLogReport.getInstance(applicationContext).tbsLogInfo();
        this.v = "tbs_downloading_" + this.g.getPackageName();
        o.a();
        File r = o.r(this.g);
        this.k = r;
        Objects.requireNonNull(r, "TbsCorePrivateDir is null!");
        f();
        this.x = null;
        this.y = -1;
    }

    private long a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.w.setDownConsumeTime(currentTimeMillis - j);
        this.w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    private static File a(Context context, int i) {
        File file = new File(FileUtil.a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    private String a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    private void a(int i, String str, boolean z) {
        if (z || this.q > this.C) {
            this.w.setErrorCode(i);
            this.w.setFailDetail(str);
        }
    }

    private void a(long j) {
        this.q++;
        if (j <= 0) {
            try {
                j = m();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    public static void a(Context context) {
        try {
            TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld #00");
            File a = o.a().a(context, context.getDir("tbs_64", 0));
            FileUtil.b(a);
            if (a != null) {
                TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + a.getAbsolutePath());
            }
            File a2 = o.a().a(context, context.getDir("tbs", 0));
            FileUtil.b(a2);
            if (a2 != null) {
                TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + a2.getAbsolutePath());
            }
        } catch (Throwable th) {
            TbsLog.i(TbsDownloader.LOGTAG, "clearDecoupleDirOld stack is " + Log.getStackTraceString(th));
        }
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void a(File file, Context context) {
        boolean contains;
        synchronized (com.tencent.smtt.utils.a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        return;
                    }
                    try {
                        File c = c(context);
                        if (c != null) {
                            File file2 = new File(c, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                            file2.delete();
                            FileUtil.b(file, file2);
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]tbsApk is " + file.getAbsolutePath());
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]backUpApk is " + file2.getAbsolutePath());
                            boolean contains2 = file2.getName().contains("tbs.org");
                            if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                File[] listFiles = c.listFiles();
                                Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(contains) + "(.*)");
                                for (File file3 : listFiles) {
                                    if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                        file3.delete();
                                    }
                                }
                                File file4 = new File(c, com.tencent.smtt.utils.a.a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                if (file4.exists()) {
                                    TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                    return;
                                }
                                file4.createNewFile();
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
        this.u = httpURLConnection2;
        httpURLConnection2.setRequestProperty("User-Agent", TbsDownloader.b(this.g));
        this.u.setRequestProperty("Accept-Encoding", "identity");
        this.u.setRequestMethod("GET");
        this.u.setInstanceFollowRedirects(false);
        this.u.setConnectTimeout(this.o);
        this.u.setReadTimeout(this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
        if (r10 != r8) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(boolean z, boolean z2, File file) {
        boolean z3;
        int i;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z);
        if (file != null) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk]  verifyFile is " + file.getAbsolutePath());
        }
        File file2 = new File(this.k, !z ? "x5.tbs" : "x5.tbs.temp");
        if (file != null) {
            file2 = file;
        }
        boolean z4 = false;
        if (file2.exists()) {
            Exception exc = null;
            String string = TbsDownloadConfig.getInstance(this.g).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, null);
            String a = com.tencent.smtt.utils.a.a(file2);
            if (string == null || !string.equals(a)) {
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " md5 failed");
                if (z) {
                    this.w.setCheckErrorDetail("fileMd5 not match");
                }
                return false;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] md5(" + a + ") successful!");
            long j = 0;
            if (z) {
                long j2 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                if (file2 != null && file2.exists()) {
                    if (j2 > 0) {
                        j = file2.length();
                    }
                }
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " filelength failed");
                TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
                tbsLogInfo.setCheckErrorDetail("fileLength:" + j + ",contentLength:" + j2);
                return false;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] length(" + j + ") successful!");
            int i2 = -1;
            if (z2 && !z && (i = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)) != (i2 = com.tencent.smtt.utils.a.a(this.g, file2))) {
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " versionCode failed");
                if (z) {
                    TbsLogReport.TbsLogInfo tbsLogInfo2 = this.w;
                    tbsLogInfo2.setCheckErrorDetail("fileVersion:" + i2 + ",configVersion:" + i);
                }
                return false;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(" + i2 + ") successful!");
            if (z2 && !z) {
                String a2 = com.tencent.smtt.utils.b.a(this.g, false, file2);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a2)) {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " signature failed");
                    if (z) {
                        TbsLogReport.TbsLogInfo tbsLogInfo3 = this.w;
                        StringBuilder sb = new StringBuilder();
                        sb.append("signature:");
                        sb.append(a2 == null ? "null" : Integer.valueOf(a2.length()));
                        tbsLogInfo3.setCheckErrorDetail(sb.toString());
                    }
                    return false;
                }
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] signature successful!");
            if (z && file == null) {
                try {
                    z3 = file2.renameTo(new File(this.k, "x5.tbs"));
                } catch (Exception e2) {
                    exc = e2;
                    z3 = false;
                }
                if (!z3) {
                    a(109, a(exc), true);
                    return false;
                }
                z4 = z3;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] rename(" + z4 + ") successful!");
            return true;
        }
        return false;
    }

    public static void b(Context context) {
        File file;
        if (TbsShareManager.isThirdPartyApp(context) || com.tencent.smtt.utils.s.f(context)) {
            try {
                TbsLog.i(TbsDownloader.LOGTAG, "clearOldBackup #00");
                if (FileUtil.a(context)) {
                    String str = Environment.getExternalStorageDirectory() + File.separator;
                    if (!str.equals("")) {
                        str = str + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + context.getApplicationInfo().packageName;
                    }
                    FileUtil.b(new File(str));
                    TbsLog.i(TbsDownloader.LOGTAG, "clearOldBackup dir is " + file.getAbsolutePath());
                }
            } catch (Throwable th) {
                TbsLog.i(TbsDownloader.LOGTAG, "clearOldBackup stack is " + Log.getStackTraceString(th));
            }
        }
    }

    private boolean b(boolean z, boolean z2) {
        return a(z, z2, (File) null);
    }

    static File c(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File d(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 8) {
                File a = a(context, 4);
                if (a == null) {
                    a = a(context, 3);
                }
                if (a == null) {
                    a = a(context, 2);
                }
                return a == null ? a(context, 1) : a;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0138, code lost:
        if (r11 == 64) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d(boolean z) {
        Bundle a;
        String str;
        File file;
        com.tencent.smtt.utils.s.a(this.g);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        this.w.a = 100;
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.a(this.g);
        try {
            int i2 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
            TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess #1  cpuTypeForOtherStableCore is " + i2 + " isDownloadDecoupleCore is " + a2);
            StringBuilder sb = new StringBuilder();
            sb.append("downloadSuccess #1  responseCode is ");
            sb.append(i);
            TbsLog.i(TbsDownloader.LOGTAG, sb.toString());
            if (a2 && com.tencent.smtt.utils.s.b(this.g) && i != 3) {
                File[] listFiles = this.l.listFiles();
                Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i2));
                for (File file2 : listFiles) {
                    if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
                File file3 = new File(this.l, com.tencent.smtt.utils.a.a(false, i2) + "." + tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                if (!file3.exists()) {
                    file3.createNewFile();
                }
                boolean renameTo = new File(this.l, TbsDownloader.getBackupFileName(false) + ".tmp").renameTo(new File(this.l, TbsDownloader.getBackupFileName(false, i2)));
                String str2 = "none";
                if (i2 == 0) {
                    if (com.tencent.smtt.utils.b.c()) {
                        str2 = "stable_64_tpatch_fail";
                    }
                    str2 = "stable_32_tpatch_fail";
                } else {
                    if (i2 != 32) {
                    }
                    str2 = "stable_32_tpatch_fail";
                }
                m.a(this.g).a(str2, 0);
                TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess setStatus " + str2 + " is 0");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("downloadSuccess renameResult is ");
                sb2.append(renameTo);
                TbsLog.i(TbsDownloader.LOGTAG, sb2.toString());
            }
        } catch (Throwable th) {
            TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess stack is " + Log.getStackTraceString(th));
        }
        if (i == 5 || i == 3) {
            a = a(i, a2);
            if (a == null) {
                str = "downloadSuccess RESPONSECODE_TPATCH bundle is null ";
                TbsLog.i(TbsDownloader.LOGTAG, str);
            } else {
                TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess RESPONSECODE_TPATCH bundle is " + a);
                o.a().b(this.g, a);
            }
        } else if (i == 3 || i > 10000) {
            File c = c(this.g);
            if (c != null) {
                a = a(i, c, a2);
                o.a().b(this.g, a);
            } else {
                b();
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                tbsDownloadConfig.commit();
            }
        } else {
            int i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            o.a().a(this.g, new File(this.k, "x5.tbs").getAbsolutePath(), i3);
            if (com.tencent.smtt.utils.s.b(this.g)) {
                int i4 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess tbsCorVer is " + i3 + " stableCoreVersionServer is " + i4);
                if (i3 == i4) {
                    TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess backup");
                    file = new File(this.k, "x5.tbs");
                } else {
                    str = "downloadSuccess not backup";
                    TbsLog.i(TbsDownloader.LOGTAG, str);
                }
            } else {
                file = new File(this.k, "x5.tbs");
            }
            a(file, this.g);
        }
        a(this.g);
        b(this.g);
    }

    public static void e(Context context) {
        try {
            o.a();
            File r = o.r(context);
            new File(r, "x5.tbs").delete();
            new File(r, "x5.tbs.temp").delete();
            File c = c(context);
            if (c != null) {
                new File(c, TbsDownloader.getBackupFileName(false)).delete();
                new File(c, "x5.oversea.tbs.org").delete();
                File[] listFiles = c.listFiles();
                Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(com.tencent.smtt.utils.a.a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private boolean e(boolean z) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.k, "x5.tbs") : new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.b(file);
        }
        return true;
    }

    private void f() {
        this.q = 0;
        this.r = 0;
        this.m = -1L;
        this.j = null;
        this.p = false;
        this.s = false;
        this.t = false;
        this.z = false;
    }

    private void g() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.u = null;
        }
        int i = this.w.a;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest] download finish code: " + i);
        if (!this.s && this.z) {
            h();
        } else if (!this.c) {
            TbsDownloader.a = false;
        }
        QbSdk.n.onDownloadFinish(i);
    }

    private void h() {
        this.w.setEventTime(System.currentTimeMillis());
        String apnInfo = Apn.getApnInfo(this.g);
        if (apnInfo == null) {
            apnInfo = "";
        }
        int apnType = Apn.getApnType(this.g);
        this.w.setApn(apnInfo);
        this.w.setNetworkType(apnType);
        if (apnType != this.y || !apnInfo.equals(this.x)) {
            this.w.setNetworkChange(0);
        }
        if ((this.w.a == 0 || this.w.a == 107) && this.w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.g) || !l())) {
            a(101, (String) null, true);
        }
        TbsLogReport.getInstance(this.g).eventReport(TbsLogReport.EventType.TYPE_CDN_DOWNLOAD_STAT, this.w);
        this.w.resetArgs();
    }

    private void i() {
        int apnType = Apn.getApnType(this.g);
        String apnInfo = Apn.getApnInfo(this.g);
        String str = this.x;
        if (str != null || this.y != -1) {
            if (apnType == this.y && apnInfo.equals(str)) {
                return;
            }
            this.w.setNetworkChange(0);
        }
        this.x = apnInfo;
        this.y = apnType;
    }

    private boolean j() {
        return new File(this.k, "x5.tbs.temp").exists();
    }

    private long k() {
        File file = new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    private boolean l() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream;
        boolean z = false;
        try {
            inputStream = Runtime.getRuntime().exec("ping www.qq.com").getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i = 0;
                    do {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else if (readLine.contains("TTL") || readLine.contains("ttl")) {
                                z = true;
                                break;
                            } else {
                                i++;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                return z;
                            } finally {
                                a(inputStream);
                                a(inputStreamReader);
                                a(bufferedReader);
                            }
                        }
                    } while (i < 5);
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            inputStream = null;
        }
        return z;
    }

    private long m() {
        int i = this.q;
        return (i == 1 || i == 2) ? i * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean n() {
        HttpURLConnection httpURLConnection;
        boolean z;
        boolean z2 = Apn.getApnType(this.g) == 3;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        if (z2) {
            try {
                httpURLConnection = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(VivoPushException.REASON_CODE_ACCESS);
                    httpURLConnection.setReadTimeout(VivoPushException.REASON_CODE_ACCESS);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                    z = responseCode == 204;
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused2) {
                            }
                        }
                        z = false;
                        if (z) {
                        }
                        return z;
                    } catch (Throwable th2) {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
            }
            if (z) {
                this.B = true;
            } else {
                this.B = false;
                this.A.sendMessageDelayed(this.A.obtainMessage(150, null), 120000L);
            }
            return z;
        }
        z = false;
        if (z) {
        }
        return z;
    }

    public Bundle a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = com.tencent.smtt.utils.a.a(this.g, file2);
        File file3 = new File(this.k, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", a);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle a(int i, boolean z) {
        o a;
        Context context;
        int i2;
        File e2;
        Bundle bundle;
        File file;
        File p = o.a().p(this.g);
        int h = o.a().h(this.g);
        File file2 = new File(this.k, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            TbsLog.i(TbsDownloader.LOGTAG, "gettpatchBundle tbsApkFile is " + file2.getAbsolutePath());
            return null;
        }
        int i3 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (!z) {
            a = o.a();
            context = this.g;
            i2 = 5;
        } else if (com.tencent.smtt.utils.s.b(this.g)) {
            File file3 = this.l;
            e2 = new File(file3, TbsDownloader.getBackupFileName(false) + ".tpatch.tmp");
            bundle = new Bundle();
            bundle.putInt("operation", i);
            bundle.putInt("old_core_ver", h);
            bundle.putInt("new_core_ver", i3);
            bundle.putString("old_apk_location", p.getAbsolutePath());
            bundle.putString("new_apk_location", e2.getAbsolutePath());
            bundle.putString("diff_file_location", absolutePath);
            bundle.putString("core_type_tpatch", "not_stable");
            String a2 = FileUtil.a(this.g, 7);
            file = new File(a2);
            if (!file.exists()) {
                file.mkdirs();
            }
            bundle.putString("backup_apk", new File(a2, i3 + ".tbs").getAbsolutePath());
            if (z && com.tencent.smtt.utils.s.b(this.g)) {
                bundle.putInt("for_stable_core", 1);
            }
            if (!z) {
                bundle.putInt("for_self_core", 1);
            }
            return bundle;
        } else {
            a = o.a();
            context = this.g;
            i2 = 6;
        }
        e2 = a.e(context, i2);
        bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", h);
        bundle.putInt("new_core_ver", i3);
        bundle.putString("old_apk_location", p.getAbsolutePath());
        bundle.putString("new_apk_location", e2.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        bundle.putString("core_type_tpatch", "not_stable");
        String a22 = FileUtil.a(this.g, 7);
        file = new File(a22);
        if (!file.exists()) {
        }
        bundle.putString("backup_apk", new File(a22, i3 + ".tbs").getAbsolutePath());
        if (z) {
            bundle.putInt("for_stable_core", 1);
        }
        if (!z) {
        }
        return bundle;
    }

    public void a() {
        this.s = true;
        if (TbsShareManager.isThirdPartyApp(this.g)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.g).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            TbsLogReport.getInstance(this.g).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
    }

    public void a(int i) {
        if (o.a().s(this.g)) {
            o.a().c();
            try {
                File file = new File(this.k, "x5.tbs");
                int a = com.tencent.smtt.utils.a.a(this.g, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a(boolean z) {
        a(z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(2:291|292)|(3:501|502|(13:504|298|299|300|(3:483|484|(9:486|(1:488)|303|304|305|(2:306|(1:472)(3:308|309|(1:450)(8:311|312|(2:314|(1:429)(4:316|317|318|(2:421|422)))(1:449)|320|321|322|(5:324|(3:326|327|328)(1:413)|(1:405)(4:332|333|(2:335|(1:358)(2:339|340))(1:363)|359)|360|361)(2:414|415)|362)))|423|341|(7:343|344|(2:346|347)|348|100|101|102)(2:351|352)))|302|303|304|305|(3:306|(0)(0)|362)|423|341|(0)(0)))|(1:500)(1:297)|298|299|300|(0)|302|303|304|305|(3:306|(0)(0)|362)|423|341|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:501|502|(13:504|298|299|300|(3:483|484|(9:486|(1:488)|303|304|305|(2:306|(1:472)(3:308|309|(1:450)(8:311|312|(2:314|(1:429)(4:316|317|318|(2:421|422)))(1:449)|320|321|322|(5:324|(3:326|327|328)(1:413)|(1:405)(4:332|333|(2:335|(1:358)(2:339|340))(1:363)|359)|360|361)(2:414|415)|362)))|423|341|(7:343|344|(2:346|347)|348|100|101|102)(2:351|352)))|302|303|304|305|(3:306|(0)(0)|362)|423|341|(0)(0)))|304|305|(3:306|(0)(0)|362)|423|341|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03bb, code lost:
        if (r41 == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x04ac, code lost:
        if (r41 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04ae, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).mSyncMap.put(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, java.lang.Long.valueOf(r26));
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x04cc, code lost:
        if (r41 == false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0563, code lost:
        if (r41 != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0613, code lost:
        a(113, "tbsApkFileSize=" + r4 + "  but contentLength=" + r40.m, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x072a, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).setDownloadInterruptCode(-309);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x073b, code lost:
        r33 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0753, code lost:
        if (r40.a == null) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x075a, code lost:
        if (b(true, r8) != false) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x075c, code lost:
        if (r41 != false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0762, code lost:
        if (b(false) == false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0764, code lost:
        r33 = r4;
        r5 = r8;
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x076a, code lost:
        r40.t = true;
        r33 = r4;
        r5 = r8;
        r12 = false;
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0775, code lost:
        r40.t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x077a, code lost:
        if (r40.a == null) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x077c, code lost:
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x077e, code lost:
        r12 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0780, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).setDownloadInterruptCode(-311);
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x078b, code lost:
        r33 = r4;
        r5 = r8;
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0791, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0792, code lost:
        r15 = r4;
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0799, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x079a, code lost:
        r15 = r4;
        r5 = r8;
        r3 = r9;
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x07b2, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        r5 = new java.lang.StringBuilder();
        r5.append("downloadFlow=");
        r5.append(r3);
        r5.append(" downloadMaxflow=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x07c7, code lost:
        r14 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x07c9, code lost:
        r5.append(r14);
        a(112, r5.toString(), true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).setDownloadInterruptCode(-307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x07e1, code lost:
        r26 = r3;
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x07e7, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x07e8, code lost:
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x07f0, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x07f1, code lost:
        r26 = r3;
        r5 = r8;
        r3 = r9;
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x07f8, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x07fc, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x07fd, code lost:
        r26 = r3;
        r5 = r8;
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0801, code lost:
        r15 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0958, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0959, code lost:
        r15 = r4;
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0960, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0961, code lost:
        r15 = r4;
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0968, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0969, code lost:
        r15 = r4;
        r5 = r8;
        r4 = r0;
        r3 = r9;
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0145, code lost:
        r2.setDownloadInterruptCode(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x097c, code lost:
        a(r6);
        a(r15);
        a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0987, code lost:
        if (r40.t != false) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0989, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0994, code lost:
        if (r41 != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0996, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).mSyncMap.put(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, java.lang.Long.valueOf(r26));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0148, code lost:
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0a1b, code lost:
        if (r41 == false) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01de, code lost:
        if (r41 == false) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01e0, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).mSyncMap.put(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, java.lang.Long.valueOf(r5));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r40.g).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x021b, code lost:
        if (r41 == false) goto L572;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x09c5 A[Catch: all -> 0x0a92, TryCatch #33 {all -> 0x0a92, blocks: (B:422:0x09be, B:424:0x09c5, B:428:0x09cd, B:430:0x09d5, B:435:0x0a21, B:437:0x0a2a, B:438:0x0a31, B:439:0x0a35, B:445:0x0a5b), top: B:539:0x09be }] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a2a A[Catch: all -> 0x0a92, TryCatch #33 {all -> 0x0a92, blocks: (B:422:0x09be, B:424:0x09c5, B:428:0x09cd, B:430:0x09d5, B:435:0x0a21, B:437:0x0a2a, B:438:0x0a31, B:439:0x0a35, B:445:0x0a5b), top: B:539:0x09be }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a35 A[Catch: all -> 0x0a92, TRY_LEAVE, TryCatch #33 {all -> 0x0a92, blocks: (B:422:0x09be, B:424:0x09c5, B:428:0x09cd, B:430:0x09d5, B:435:0x0a21, B:437:0x0a2a, B:438:0x0a31, B:439:0x0a35, B:445:0x0a5b), top: B:539:0x09be }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0ab1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0b26  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x072a A[EDGE_INSN: B:533:0x072a->B:283:0x072a ?: BREAK  , EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x08f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x06b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0916 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0b04 A[EDGE_INSN: B:596:0x0b04->B:474:0x0b04 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.tencent.smtt.sdk.TbsLogReport$TbsLogInfo] */
    /* JADX WARN: Type inference failed for: r40v0, types: [com.tencent.smtt.sdk.l] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z, boolean z2) {
        TbsDownloadConfig tbsDownloadConfig;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        String str;
        int i3;
        ?? r2;
        String str2;
        long j;
        long j2;
        Throwable th;
        String str3;
        long j3;
        String str4;
        long j4;
        boolean z6;
        long j5;
        int responseCode;
        long j6;
        Throwable th2;
        InputStream inputStream;
        IOException iOException;
        FileOutputStream fileOutputStream;
        InputStream inputStream2;
        Throwable th3;
        boolean z7;
        int i4;
        String a;
        InputStream inputStream3;
        FileOutputStream fileOutputStream2;
        InputStream inputStream4;
        String contentEncoding;
        InputStream gZIPInputStream;
        byte[] bArr;
        File file;
        long j7;
        InputStream inputStream5;
        boolean z8;
        byte[] bArr2;
        String str5;
        long j8;
        InputStream inputStream6;
        TbsListener tbsListener;
        int i5;
        String str6 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME;
        if (!o.a().d(this.g) || z) {
            int i6 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            boolean z9 = true;
            boolean z10 = i6 == 1 || i6 == 2 || i6 == 4;
            this.D = z;
            String str7 = null;
            this.h = TbsDownloadConfig.getInstance(this.g).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
            String string = TbsDownloadConfig.getInstance(this.g).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
            TbsLog.i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
            this.a = null;
            this.b = 0;
            if (!z && string != null && !"".equals(string.trim())) {
                this.a = string.trim().split(";");
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.h + " backupUrlStrings=" + string + " mLocation=" + this.j + " mCanceled=" + this.s + " mHttpRequest=" + this.u);
            if (this.h == null && this.j == null) {
                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-302);
                tbsListener = QbSdk.n;
                i5 = 132;
            } else if (this.u == null || this.s) {
                f();
                TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
                long downloadMaxflow = TbsDownloadConfig.getInstance(this.g).getDownloadMaxflow();
                long j9 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                this.C = z ? e : d;
                long j10 = j9;
                boolean z11 = false;
                while (true) {
                    if (this.q > this.C) {
                        tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                        i = -305;
                        break;
                    } else if (this.r > 8) {
                        a(123, str7, z9);
                        tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                        i = -306;
                        break;
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (z) {
                            j2 = downloadMaxflow;
                        } else {
                            try {
                                j2 = downloadMaxflow;
                                try {
                                    if (currentTimeMillis - TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(str6, 0L) > 86400000) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                        TbsDownloadConfig.getInstance(this.g).mSyncMap.put(str6, Long.valueOf(currentTimeMillis));
                                        TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                                        TbsDownloadConfig.getInstance(this.g).commit();
                                        j10 = 0;
                                    } else {
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] downloadFlow=" + j10);
                                        if (j10 >= j2) {
                                            TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
                                            a(112, null, true);
                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-307);
                                        }
                                    }
                                    if (FileUtil.b(this.g)) {
                                        z9 = true;
                                    } else {
                                        TbsLog.w(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", true);
                                        a(105, null, true);
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    str2 = str6;
                                    j = j10;
                                    th = th;
                                    z4 = z10;
                                    try {
                                        if ((th instanceof SSLHandshakeException) || z || this.a == null || !b(false)) {
                                            str3 = null;
                                            th.printStackTrace();
                                            j3 = 0;
                                            a(0L);
                                            a(107, a(th), false);
                                            if (this.s) {
                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                }
                                                if (this.s) {
                                                }
                                                g();
                                                return;
                                            }
                                        } else {
                                            TbsLog.e(TbsDownloader.LOGTAG, "[startdownload]url:" + this.j + " download exception：" + th.toString());
                                            str3 = null;
                                            a(125, null, true);
                                            j3 = 0;
                                        }
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                            TbsDownloadConfig.getInstance(this.g).commit();
                                        }
                                        z10 = z4;
                                        str7 = str3;
                                        downloadMaxflow = j2;
                                        str6 = str2;
                                        j10 = j;
                                        z9 = true;
                                    } finally {
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                            TbsDownloadConfig.getInstance(this.g).commit();
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str2 = str6;
                                j = j10;
                                j2 = downloadMaxflow;
                                th = th;
                                z4 = z10;
                                if (th instanceof SSLHandshakeException) {
                                }
                                str3 = null;
                                th.printStackTrace();
                                j3 = 0;
                                a(0L);
                                a(107, a(th), false);
                                if (this.s) {
                                }
                            }
                        }
                        try {
                            this.z = z9;
                            String str8 = this.j;
                            if (str8 == null) {
                                str8 = this.h;
                            }
                            TbsLog.i(TbsDownloader.LOGTAG, "try url:" + str8 + ",mRetryTimes:" + this.q, true);
                            if (!str8.equals(this.i)) {
                                this.w.setDownloadUrl(str8);
                            }
                            this.i = str8;
                            a(str8);
                            if (this.p) {
                                str2 = str6;
                                j = j10;
                                str4 = "/";
                                j4 = currentTimeMillis;
                                z6 = z10;
                                j5 = 0;
                            } else {
                                str4 = "/";
                                long k = k();
                                StringBuilder sb = new StringBuilder();
                                str2 = str6;
                                try {
                                    sb.append("[TbsApkDownloader.startDownload] range=");
                                    sb.append(k);
                                    TbsLog.i(TbsDownloader.LOGTAG, sb.toString());
                                    j4 = currentTimeMillis;
                                    if (this.m <= 0) {
                                        try {
                                            TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + k, true);
                                            this.u.setRequestProperty("Range", "bytes=" + k + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                            z6 = z10;
                                            j = j10;
                                            j5 = k;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            j = j10;
                                            z4 = z10;
                                            if (th instanceof SSLHandshakeException) {
                                            }
                                            str3 = null;
                                            th.printStackTrace();
                                            j3 = 0;
                                            a(0L);
                                            a(107, a(th), false);
                                            if (this.s) {
                                            }
                                        }
                                    } else {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("#1 STEP 1/2 begin downloading...current/total=");
                                        sb2.append(k);
                                        sb2.append(str4);
                                        z6 = z10;
                                        j = j10;
                                        sb2.append(this.m);
                                        TbsLog.i(TbsDownloader.LOGTAG, sb2.toString(), true);
                                        HttpURLConnection httpURLConnection = this.u;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("bytes=");
                                        sb3.append(k);
                                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                        j5 = k;
                                        sb3.append(this.m);
                                        httpURLConnection.setRequestProperty("Range", sb3.toString());
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    j = j10;
                                    th = th;
                                    z4 = z10;
                                    if (th instanceof SSLHandshakeException) {
                                    }
                                    str3 = null;
                                    th.printStackTrace();
                                    j3 = 0;
                                    a(0L);
                                    a(107, a(th), false);
                                    if (this.s) {
                                    }
                                }
                            }
                            try {
                                this.w.setDownloadCancel(j5 == 0 ? 0 : 1);
                                i();
                                if (this.q >= 1) {
                                    try {
                                        this.u.addRequestProperty("Referer", this.h);
                                    } catch (Throwable th8) {
                                        th = th8;
                                        z4 = z6;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j3 = 0;
                                        a(0L);
                                        a(107, a(th), false);
                                        if (this.s) {
                                        }
                                    }
                                }
                                responseCode = this.u.getResponseCode();
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                this.w.setHttpCode(responseCode);
                                if (!z && !TbsDownloader.getOverSea(this.g) && Apn.getApnType(this.g) != 3 && !QbSdk.canDownloadWithoutWifi()) {
                                    a();
                                    a(111, null, true);
                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-324);
                                    if (QbSdk.n != null) {
                                        QbSdk.n.onDownloadFinish(111);
                                    }
                                    TbsLog.w(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                z4 = z6;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            str2 = str6;
                            j = j10;
                            z4 = z10;
                        }
                        if (this.s) {
                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                        } else if (responseCode == 200 || responseCode == 206) {
                            z3 = z6;
                            try {
                                this.m = this.u.getContentLength() + j5;
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.m);
                                this.w.setPkgSize(this.m);
                                j6 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                            } catch (Throwable th11) {
                                th = th11;
                                z4 = z3;
                            }
                            if (j6 == 0 || this.m == j6) {
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                try {
                                    inputStream3 = this.u.getInputStream();
                                } catch (IOException e2) {
                                    z4 = z3;
                                    iOException = e2;
                                    inputStream = null;
                                } catch (Throwable th12) {
                                    th2 = th12;
                                    inputStream = null;
                                }
                                if (inputStream3 == null) {
                                    z4 = z3;
                                    fileOutputStream2 = null;
                                    inputStream4 = null;
                                    break;
                                }
                                try {
                                    contentEncoding = this.u.getContentEncoding();
                                } catch (IOException e3) {
                                    z4 = z3;
                                    iOException = e3;
                                } catch (Throwable th13) {
                                    th2 = th13;
                                }
                                try {
                                    if (contentEncoding != null) {
                                        try {
                                        } catch (IOException e4) {
                                            iOException = e4;
                                            z4 = z3;
                                            inputStream = inputStream3;
                                            fileOutputStream = null;
                                            inputStream2 = null;
                                            try {
                                                iOException.printStackTrace();
                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                }
                                                this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                a(0L);
                                                a(103, a(iOException), false);
                                                a(fileOutputStream);
                                                a(inputStream2);
                                                a(inputStream);
                                                if (!z) {
                                                }
                                                z10 = z4;
                                                downloadMaxflow = j2;
                                                str6 = str2;
                                                j10 = j;
                                                z9 = true;
                                                str7 = null;
                                            } catch (Throwable th14) {
                                                th3 = th14;
                                                th2 = th3;
                                                a(fileOutputStream);
                                                a(inputStream2);
                                                a(inputStream);
                                                throw th2;
                                            }
                                        } catch (Throwable th15) {
                                            th2 = th15;
                                            inputStream = inputStream3;
                                            fileOutputStream = null;
                                            inputStream2 = null;
                                            a(fileOutputStream);
                                            a(inputStream2);
                                            a(inputStream);
                                            throw th2;
                                        }
                                        if (contentEncoding.contains("gzip")) {
                                            gZIPInputStream = new GZIPInputStream(inputStream3);
                                            bArr = new byte[8192];
                                            if (z2) {
                                                try {
                                                } catch (IOException e5) {
                                                    inputStream2 = gZIPInputStream;
                                                    z4 = z3;
                                                    inputStream = inputStream3;
                                                    fileOutputStream = null;
                                                    iOException = e5;
                                                    iOException.printStackTrace();
                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                    }
                                                    this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                    a(0L);
                                                    a(103, a(iOException), false);
                                                    a(fileOutputStream);
                                                    a(inputStream2);
                                                    a(inputStream);
                                                    if (!z) {
                                                    }
                                                    z10 = z4;
                                                    downloadMaxflow = j2;
                                                    str6 = str2;
                                                    j10 = j;
                                                    z9 = true;
                                                    str7 = null;
                                                } catch (Throwable th16) {
                                                    th2 = th16;
                                                    inputStream2 = gZIPInputStream;
                                                    inputStream = inputStream3;
                                                    fileOutputStream = null;
                                                    a(fileOutputStream);
                                                    a(inputStream2);
                                                    a(inputStream);
                                                    throw th2;
                                                }
                                                if (com.tencent.smtt.utils.s.b(this.g)) {
                                                    file = new File(this.l, TbsDownloader.getBackupFileName(false) + ".tmp");
                                                    if (file.exists()) {
                                                        file.delete();
                                                    }
                                                    TbsLog.i(TbsDownloader.LOGTAG, "fileDownloadApk is " + file.getAbsolutePath(), true);
                                                    fileOutputStream2 = new FileOutputStream(file, true);
                                                    long j11 = j5;
                                                    j7 = j4;
                                                    long currentTimeMillis2 = System.currentTimeMillis();
                                                    while (true) {
                                                        if (this.s) {
                                                            try {
                                                                break;
                                                            } catch (IOException e6) {
                                                                e = e6;
                                                                inputStream2 = gZIPInputStream;
                                                                z4 = z3;
                                                                inputStream = inputStream3;
                                                                iOException = e;
                                                                fileOutputStream = fileOutputStream2;
                                                                iOException.printStackTrace();
                                                                if (!(iOException instanceof SocketTimeoutException) && !(iOException instanceof SocketException)) {
                                                                    if (!z || FileUtil.b(this.g)) {
                                                                        a(0L);
                                                                        if (j()) {
                                                                            i4 = 106;
                                                                            a = a(iOException);
                                                                            z7 = false;
                                                                        } else {
                                                                            z7 = false;
                                                                            i4 = 104;
                                                                            a = a(iOException);
                                                                        }
                                                                        a(i4, a, z7);
                                                                        a(fileOutputStream);
                                                                        a(inputStream2);
                                                                        a(inputStream);
                                                                        if (!z) {
                                                                            TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                                        }
                                                                        z10 = z4;
                                                                        downloadMaxflow = j2;
                                                                        str6 = str2;
                                                                        j10 = j;
                                                                        z9 = true;
                                                                        str7 = null;
                                                                    } else {
                                                                        a(105, "freespace=" + com.tencent.smtt.utils.s.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.g).getDownloadMinFreeSpace(), true);
                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                                                        QbSdk.n.onDownloadFinish(105);
                                                                        a(fileOutputStream);
                                                                        a(inputStream2);
                                                                        a(inputStream);
                                                                    }
                                                                }
                                                                this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                                a(0L);
                                                                a(103, a(iOException), false);
                                                                a(fileOutputStream);
                                                                a(inputStream2);
                                                                a(inputStream);
                                                                if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                                z10 = z4;
                                                                downloadMaxflow = j2;
                                                                str6 = str2;
                                                                j10 = j;
                                                                z9 = true;
                                                                str7 = null;
                                                            }
                                                        } else {
                                                            int read = gZIPInputStream.read(bArr, 0, 8192);
                                                            if (read <= 0) {
                                                                break;
                                                            }
                                                            fileOutputStream2.write(bArr, 0, read);
                                                            fileOutputStream2.flush();
                                                            inputStream5 = gZIPInputStream;
                                                            if (!z) {
                                                                long j12 = j + read;
                                                                if (j12 >= j2) {
                                                                    break;
                                                                }
                                                                j = j12;
                                                                try {
                                                                    if (!FileUtil.b(this.g)) {
                                                                        TbsLog.i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                        a(105, "freespace=" + com.tencent.smtt.utils.s.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.g).getDownloadMinFreeSpace(), true);
                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                                                        break;
                                                                    }
                                                                } catch (IOException e7) {
                                                                    iOException = e7;
                                                                    z4 = z3;
                                                                    inputStream = inputStream3;
                                                                    inputStream2 = inputStream5;
                                                                    fileOutputStream = fileOutputStream2;
                                                                    iOException.printStackTrace();
                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                    }
                                                                    this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                                    a(0L);
                                                                    a(103, a(iOException), false);
                                                                    a(fileOutputStream);
                                                                    a(inputStream2);
                                                                    a(inputStream);
                                                                    if (!z) {
                                                                    }
                                                                    z10 = z4;
                                                                    downloadMaxflow = j2;
                                                                    str6 = str2;
                                                                    j10 = j;
                                                                    z9 = true;
                                                                    str7 = null;
                                                                } catch (Throwable th17) {
                                                                    th3 = th17;
                                                                    inputStream = inputStream3;
                                                                    inputStream2 = inputStream5;
                                                                    fileOutputStream = fileOutputStream2;
                                                                    th2 = th3;
                                                                    a(fileOutputStream);
                                                                    a(inputStream2);
                                                                    a(inputStream);
                                                                    throw th2;
                                                                }
                                                            }
                                                            long j13 = read;
                                                            try {
                                                                long a2 = a(j7, j13);
                                                                long currentTimeMillis3 = System.currentTimeMillis();
                                                                long j14 = j5 + j13;
                                                                if (currentTimeMillis3 - currentTimeMillis2 > 1000) {
                                                                    StringBuilder sb4 = new StringBuilder();
                                                                    bArr2 = bArr;
                                                                    sb4.append("#2 STEP 1/2 begin downloading...current/total=");
                                                                    sb4.append(j14);
                                                                    sb4.append(str4);
                                                                    j8 = a2;
                                                                    sb4.append(this.m);
                                                                    TbsLog.i(TbsDownloader.LOGTAG, sb4.toString(), true);
                                                                    if (QbSdk.n != null) {
                                                                        str5 = str4;
                                                                        z4 = z3;
                                                                        try {
                                                                            QbSdk.n.onDownloadProgress((int) ((j14 / this.m) * 100.0d));
                                                                        } catch (IOException e8) {
                                                                            iOException = e8;
                                                                            inputStream = inputStream3;
                                                                            inputStream2 = inputStream5;
                                                                            fileOutputStream = fileOutputStream2;
                                                                            iOException.printStackTrace();
                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                            }
                                                                            this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                                            a(0L);
                                                                            a(103, a(iOException), false);
                                                                            a(fileOutputStream);
                                                                            a(inputStream2);
                                                                            a(inputStream);
                                                                            if (!z) {
                                                                            }
                                                                            z10 = z4;
                                                                            downloadMaxflow = j2;
                                                                            str6 = str2;
                                                                            j10 = j;
                                                                            z9 = true;
                                                                            str7 = null;
                                                                        } catch (Throwable th18) {
                                                                            th3 = th18;
                                                                            inputStream = inputStream3;
                                                                            inputStream2 = inputStream5;
                                                                            fileOutputStream = fileOutputStream2;
                                                                            th2 = th3;
                                                                            a(fileOutputStream);
                                                                            a(inputStream2);
                                                                            a(inputStream);
                                                                            throw th2;
                                                                        }
                                                                    } else {
                                                                        str5 = str4;
                                                                        z4 = z3;
                                                                    }
                                                                    if (z || j14 - j11 <= Config.DEFAULT_MAX_FILE_LENGTH) {
                                                                        inputStream6 = inputStream5;
                                                                    } else {
                                                                        try {
                                                                            if (!TbsDownloader.getOverSea(this.g)) {
                                                                                if (Apn.getApnType(this.g) != 3 && !QbSdk.canDownloadWithoutWifi()) {
                                                                                    a();
                                                                                    TbsLog.i(TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
                                                                                    a(111, null, true);
                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-304);
                                                                                    break;
                                                                                }
                                                                                inputStream6 = inputStream5;
                                                                            } else {
                                                                                inputStream6 = inputStream5;
                                                                            }
                                                                            j11 = j14;
                                                                        } catch (IOException e9) {
                                                                            e = e9;
                                                                            inputStream2 = inputStream5;
                                                                            iOException = e;
                                                                            inputStream = inputStream3;
                                                                            fileOutputStream = fileOutputStream2;
                                                                            iOException.printStackTrace();
                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                                if (z) {
                                                                                }
                                                                                a(0L);
                                                                                if (j()) {
                                                                                }
                                                                                a(i4, a, z7);
                                                                                a(fileOutputStream);
                                                                                a(inputStream2);
                                                                                a(inputStream);
                                                                                if (!z) {
                                                                                }
                                                                                z10 = z4;
                                                                                downloadMaxflow = j2;
                                                                                str6 = str2;
                                                                                j10 = j;
                                                                                z9 = true;
                                                                                str7 = null;
                                                                            }
                                                                            this.n = BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                                                                            a(0L);
                                                                            a(103, a(iOException), false);
                                                                            a(fileOutputStream);
                                                                            a(inputStream2);
                                                                            a(inputStream);
                                                                            if (!z) {
                                                                            }
                                                                            z10 = z4;
                                                                            downloadMaxflow = j2;
                                                                            str6 = str2;
                                                                            j10 = j;
                                                                            z9 = true;
                                                                            str7 = null;
                                                                        } catch (Throwable th19) {
                                                                            th3 = th19;
                                                                            inputStream2 = inputStream5;
                                                                            inputStream = inputStream3;
                                                                            fileOutputStream = fileOutputStream2;
                                                                            th2 = th3;
                                                                            a(fileOutputStream);
                                                                            a(inputStream2);
                                                                            a(inputStream);
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                    currentTimeMillis2 = currentTimeMillis3;
                                                                } else {
                                                                    bArr2 = bArr;
                                                                    str5 = str4;
                                                                    z4 = z3;
                                                                    j8 = a2;
                                                                    inputStream6 = inputStream5;
                                                                }
                                                                z3 = z4;
                                                                str4 = str5;
                                                                bArr = bArr2;
                                                                j5 = j14;
                                                                gZIPInputStream = inputStream6;
                                                                j7 = j8;
                                                            } catch (IOException e10) {
                                                                e = e10;
                                                                z4 = z3;
                                                            } catch (Throwable th20) {
                                                                th3 = th20;
                                                            }
                                                        }
                                                    }
                                                    z4 = z3;
                                                    z8 = false;
                                                    if (!z8) {
                                                        inputStream4 = inputStream5;
                                                        break;
                                                    }
                                                    try {
                                                        a(fileOutputStream2);
                                                        a(inputStream5);
                                                        a(inputStream3);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        z10 = z4;
                                                        downloadMaxflow = j2;
                                                        str6 = str2;
                                                        j10 = j;
                                                        z9 = true;
                                                        str7 = null;
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                        th = th;
                                                        if (th instanceof SSLHandshakeException) {
                                                        }
                                                        str3 = null;
                                                        th.printStackTrace();
                                                        j3 = 0;
                                                        a(0L);
                                                        a(107, a(th), false);
                                                        if (this.s) {
                                                        }
                                                    }
                                                }
                                            }
                                            file = new File(this.k, "x5.tbs.temp");
                                            TbsLog.i(TbsDownloader.LOGTAG, "fileDownloadApk is " + file.getAbsolutePath(), true);
                                            fileOutputStream2 = new FileOutputStream(file, true);
                                            long j112 = j5;
                                            j7 = j4;
                                            long currentTimeMillis22 = System.currentTimeMillis();
                                            while (true) {
                                                if (this.s) {
                                                }
                                                z3 = z4;
                                                str4 = str5;
                                                bArr = bArr2;
                                                j5 = j14;
                                                gZIPInputStream = inputStream6;
                                                j7 = j8;
                                            }
                                            z4 = z3;
                                            z8 = false;
                                            if (!z8) {
                                            }
                                        }
                                    }
                                    long j1122 = j5;
                                    j7 = j4;
                                    long currentTimeMillis222 = System.currentTimeMillis();
                                    while (true) {
                                        if (this.s) {
                                        }
                                        z3 = z4;
                                        str4 = str5;
                                        bArr = bArr2;
                                        j5 = j14;
                                        gZIPInputStream = inputStream6;
                                        j7 = j8;
                                    }
                                    z4 = z3;
                                    z8 = false;
                                    if (!z8) {
                                    }
                                } catch (Throwable th22) {
                                    th3 = th22;
                                    inputStream2 = gZIPInputStream;
                                }
                                gZIPInputStream = (contentEncoding == null || !contentEncoding.contains("deflate")) ? inputStream3 : new InflaterInputStream(inputStream3, new Inflater(true));
                                bArr = new byte[8192];
                                if (z2) {
                                }
                                file = new File(this.k, "x5.tbs.temp");
                                TbsLog.i(TbsDownloader.LOGTAG, "fileDownloadApk is " + file.getAbsolutePath(), true);
                                fileOutputStream2 = new FileOutputStream(file, true);
                            } else {
                                TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j6 + "  but contentLength=" + this.m, true);
                                if (z || !(n() || (QbSdk.canDownloadWithoutWifi() && Apn.isNetworkAvailable(this.g)))) {
                                    break;
                                } else if (this.a == null || !b(false)) {
                                    break;
                                } else {
                                    if (!z) {
                                        TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                        TbsDownloadConfig.getInstance(this.g).commit();
                                    }
                                    z10 = z3;
                                    downloadMaxflow = j2;
                                    str6 = str2;
                                    j10 = j;
                                    z9 = true;
                                    str7 = null;
                                }
                                if (!z) {
                                    TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                    TbsDownloadConfig.getInstance(this.g).commit();
                                }
                            }
                        } else {
                            if (responseCode < 300 || responseCode > 307) {
                                a(102, String.valueOf(responseCode), false);
                                if (responseCode == 416) {
                                    z3 = z6;
                                    try {
                                        if (b(true, z3)) {
                                            try {
                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-323);
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                }
                                                z4 = z3;
                                                z11 = true;
                                            } catch (Throwable th23) {
                                                th = th23;
                                                z4 = z3;
                                                z11 = true;
                                                if (th instanceof SSLHandshakeException) {
                                                }
                                                str3 = null;
                                                th.printStackTrace();
                                                j3 = 0;
                                                a(0L);
                                                a(107, a(th), false);
                                                if (this.s) {
                                                }
                                            }
                                        } else {
                                            e(false);
                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-313);
                                            if (!z) {
                                            }
                                        }
                                    } catch (Throwable th24) {
                                        th = th24;
                                        z4 = z3;
                                    }
                                } else {
                                    z3 = z6;
                                    if ((responseCode == 403 || responseCode == 406) && this.m == -1) {
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-314);
                                    } else if (responseCode != 202) {
                                        int i7 = this.q;
                                        int i8 = this.C;
                                        if (i7 < i8 && responseCode == 503) {
                                            a(Long.parseLong(this.u.getHeaderField("Retry-After")));
                                            if (this.s) {
                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                if (!z) {
                                                }
                                            } else if (!z) {
                                                TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                TbsDownloadConfig.getInstance(this.g).commit();
                                            }
                                        } else if (i7 < i8 && (responseCode == 408 || responseCode == 504 || responseCode == 502)) {
                                            a(0L);
                                            if (this.s) {
                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                if (!z) {
                                                }
                                            } else if (!z) {
                                                TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                TbsDownloadConfig.getInstance(this.g).commit();
                                            }
                                        } else if (k() > 0 || this.p || responseCode == 410) {
                                            break;
                                        } else {
                                            this.p = true;
                                            if (!z) {
                                                TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                                                TbsDownloadConfig.getInstance(this.g).commit();
                                            }
                                        }
                                    }
                                }
                            } else {
                                String headerField = this.u.getHeaderField("Location");
                                if (TextUtils.isEmpty(headerField)) {
                                    a(124, null, true);
                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-312);
                                    if (!z) {
                                    }
                                } else {
                                    this.j = headerField;
                                    this.r++;
                                    z3 = z6;
                                }
                            }
                            z10 = z3;
                            downloadMaxflow = j2;
                            str6 = str2;
                            j10 = j;
                            z9 = true;
                            str7 = null;
                        }
                    }
                }
                TbsDownloadConfig.getInstance(this.g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j));
                TbsDownloadConfig.getInstance(this.g).commit();
                z3 = z6;
                z4 = z3;
                if (this.s) {
                    if (this.t) {
                        if (this.a == null && !z11) {
                            z11 = b(true, z4);
                        }
                        boolean z12 = z11;
                        this.w.setUnpkgFlag(z12 ? 1 : 0);
                        TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
                        if (z4) {
                            tbsLogInfo.setPatchUpdateFlag(0);
                        } else {
                            tbsLogInfo.setPatchUpdateFlag(z12 ? 1 : 2);
                        }
                        TbsLog.i(TbsDownloader.LOGTAG, "downloadSuccess is " + z12);
                        if (z12) {
                            d(true);
                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                            a(100, "success", true);
                            i3 = 0;
                            r2 = z12;
                        } else {
                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                            i3 = 0;
                            e(false);
                            r2 = z12;
                        }
                    } else {
                        i3 = 0;
                        r2 = z11;
                    }
                    TbsDownloadConfig tbsDownloadConfig2 = TbsDownloadConfig.getInstance(this.g);
                    if (r2 != 0) {
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig2.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i3) + 1));
                    } else {
                        int i9 = tbsDownloadConfig2.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i3) + 1;
                        tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i9));
                        if (i9 == tbsDownloadConfig2.getDownloadFailedMaxRetrytimes()) {
                            this.w.setDownloadCancel(2);
                        }
                    }
                    tbsDownloadConfig2.commit();
                    this.w.setDownFinalFlag(r2);
                } else {
                    if (this.c) {
                        i2 = 134;
                        str = "pauseDownload()";
                        z5 = true;
                    } else {
                        z5 = true;
                        i2 = 131;
                        str = "stopDownload()";
                    }
                    a(i2, str, z5);
                }
                g();
                return;
            } else {
                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-303);
                tbsListener = QbSdk.n;
                i5 = 133;
            }
        } else {
            TbsDownloader.a = false;
            i5 = -322;
            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-322);
            tbsListener = QbSdk.n;
        }
        tbsListener.onDownloadFinish(i5);
    }

    public void b() {
        a();
        e(false);
        e(true);
    }

    public boolean b(boolean z) {
        String[] strArr;
        int i;
        if ((!z || n() || (QbSdk.canDownloadWithoutWifi() && Apn.isNetworkAvailable(this.g))) && (strArr = this.a) != null && (i = this.b) >= 0 && i < strArr.length) {
            this.b = i + 1;
            this.j = strArr[i];
            this.q = 0;
            this.r = 0;
            this.m = -1L;
            this.p = false;
            this.s = false;
            this.t = false;
            this.z = false;
            return true;
        }
        return false;
    }

    public int c(boolean z) {
        File c = c(this.g);
        if (z) {
            if (c == null) {
                return 0;
            }
            return com.tencent.smtt.utils.a.a(this.g, new File(c, TbsDownloader.getBackupFileName(true)));
        } else if (c == null) {
            return 0;
        } else {
            return com.tencent.smtt.utils.a.a(this.g, new File(c, TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    public boolean c() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.D);
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        TbsLog.i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.c + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.c || !TbsDownloader.isDownloading()) {
            return;
        }
        a();
        this.c = true;
        this.z = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        TbsLog.i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.c + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.c && TbsDownloader.isDownloading()) {
            this.c = false;
            a(false);
        }
    }
}