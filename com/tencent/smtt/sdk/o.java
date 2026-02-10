package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
public class o {
    private static o c;
    private FileLock e;
    private FileOutputStream f;
    private static final ReentrantLock h = new ReentrantLock();
    private static final Lock i = new ReentrantLock();
    private static FileLock k = null;
    private static final ThreadLocal<Integer> l = new ThreadLocal<Integer>() { // from class: com.tencent.smtt.sdk.o.1
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Integer initialValue() {
            return 0;
        }
    };
    private static Handler m = null;
    static boolean a = false;
    static final FileFilter b = new FileFilter() { // from class: com.tencent.smtt.sdk.o.2
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 21 || !name.endsWith(".dex")) {
                if (Build.VERSION.SDK_INT < 26 || !name.endsWith(".prof")) {
                    return Build.VERSION.SDK_INT < 26 || !name.equals("oat");
                }
                return false;
            }
            return false;
        }
    };
    private static int n = 0;
    private static boolean o = false;
    private int d = 0;
    private boolean g = false;
    private boolean j = false;
    private int p = -1;

    private o() {
        if (m == null) {
            m = new Handler(n.a().getLooper()) { // from class: com.tencent.smtt.sdk.o.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i2 = message.what;
                    if (i2 == 1) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        Object[] objArr = (Object[]) message.obj;
                        o.this.b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i2 == 2) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        o.this.a((Context) objArr2[0], (Context) objArr2[1], ((Integer) objArr2[2]).intValue());
                    } else if (i2 == 3) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        Object[] objArr3 = (Object[]) message.obj;
                        o.this.b((Context) objArr3[0], (Bundle) objArr3[1]);
                    } else if (i2 != 4) {
                    } else {
                        TbsLog.i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr4 = (Object[]) message.obj;
                        o.this.a((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    private void A(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File e = e(context, 5);
        File p = p(context);
        if (e == null || p == null) {
            return;
        }
        e.renameTo(p);
        TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #09");
        e(context, false);
    }

    private void B(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File e = e(context, 0);
        if (e != null) {
            FileUtil.a(e, false);
        }
        m.a(context).c(0, 5);
        m.a(context).c(-1);
        QbSdk.a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized o a() {
        o oVar;
        synchronized (o.class) {
            if (c == null) {
                synchronized (o.class) {
                    if (c == null) {
                        c = new o();
                    }
                }
            }
            oVar = c;
        }
        return oVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008f -> B:58:0x00a9). Please submit an issue!!! */
    private void a(int i2, String str, Context context) {
        BufferedInputStream bufferedInputStream;
        new File(str).delete();
        TbsLog.i("TbsInstaller", "Local tbs apk(" + str + ") is deleted!", true);
        File file = new File(QbSdk.getTbsFolderDir(context), "core_unzip_tmp");
        if (file.canRead()) {
            File file2 = new File(file, "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                    try {
                        properties.load(bufferedInputStream);
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                        try {
                            properties.setProperty("tbs_local_installation", "true");
                            properties.store(bufferedOutputStream2, (String) null);
                            TbsLog.i("TbsInstaller", "TBS_LOCAL_INSTALLATION is set!", true);
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            bufferedInputStream.close();
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            try {
                                th.printStackTrace();
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                            } catch (Throwable th2) {
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public static void a(Context context) {
        String str;
        if (u(context)) {
            return;
        }
        if (a(context, "core_unzip_tmp")) {
            TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
            str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
        } else if (a(context, "core_share_backup_tmp")) {
            TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
            str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
        } else if (!a(context, "core_copy_tmp")) {
            return;
        } else {
            TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
            str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
        }
        TbsLog.e("TbsInstaller", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x041e, code lost:
        if (r4 == r7) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b8 A[Catch: all -> 0x04e7, Exception -> 0x04eb, TryCatch #16 {Exception -> 0x04eb, all -> 0x04e7, blocks: (B:65:0x0220, B:67:0x022c, B:69:0x0235, B:84:0x028d, B:106:0x02b8, B:107:0x02c6, B:109:0x02c9, B:111:0x02d5, B:113:0x02e1, B:115:0x02ed, B:117:0x02f3, B:120:0x0300, B:123:0x0314, B:125:0x031a, B:126:0x0336, B:129:0x0368, B:132:0x0380, B:135:0x03ab, B:127:0x0363, B:88:0x0293, B:99:0x02ac, B:103:0x02b2), top: B:222:0x0220 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x037e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03c3 A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03d4 A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03e3 A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x042f A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x043b A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0467 A[Catch: Exception -> 0x0508, all -> 0x0523, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x046f A[Catch: Exception -> 0x0508, all -> 0x0523, TRY_LEAVE, TryCatch #0 {all -> 0x0523, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d2, B:27:0x00ec, B:30:0x011a, B:35:0x012a, B:42:0x013a, B:43:0x0143, B:45:0x0149, B:49:0x018c, B:54:0x01b1, B:56:0x01bb, B:59:0x01d9, B:60:0x01e1, B:63:0x01ed, B:137:0x03ba, B:139:0x03c3, B:141:0x03c9, B:145:0x03da, B:147:0x03e3, B:150:0x0420, B:144:0x03d4, B:151:0x0423, B:153:0x042f, B:154:0x0437, B:156:0x0444, B:158:0x0467, B:164:0x048d, B:165:0x04a5, B:159:0x046f, B:155:0x043b, B:170:0x04b2, B:175:0x04bb, B:174:0x04b8, B:176:0x04bc, B:192:0x0529, B:194:0x0540, B:198:0x054e, B:182:0x04f3, B:186:0x050e), top: B:204:0x00a2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Context context, Context context2, int i2) {
        Exception exc;
        File file;
        int c2;
        int b2;
        Exception exc2;
        Properties properties;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        boolean z;
        boolean z2;
        File d;
        TbsLogReport tbsLogReport;
        String str;
        int i3;
        int i4;
        SharedPreferences sharedPreferences;
        BufferedInputStream bufferedInputStream2;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-524);
        if (d(context2)) {
            return;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread start!  tbsCoreTargetVer is " + i2);
        if ((Build.VERSION.SDK_INT >= 11 ? context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i2) {
            TbsLog.e("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- version:" + i2 + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-525);
        } else if (!s(context2)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-526);
        } else {
            Lock lock = i;
            boolean tryLock = lock.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread #1 locked is " + tryLock);
            if (!tryLock) {
                c();
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-538);
                return;
            }
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                try {
                    c2 = m.a(context2).c("copy_core_ver");
                    b2 = m.a(context2).b("copy_status");
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e) {
                exc = e;
                file = null;
            }
            if (c2 == i2) {
                QbSdk.n.onInstallFinish(220);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                reentrantLock.unlock();
                lock.unlock();
                c();
                return;
            }
            int h2 = h(context2);
            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread tbsCoreInstalledVer=" + h2);
            if (h2 == i2) {
                QbSdk.n.onInstallFinish(220);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have same version is " + h2);
                reentrantLock.unlock();
                lock.unlock();
                c();
                return;
            }
            int b3 = m.a(context2).b();
            if ((b3 > 0 && i2 > b3) || (c2 > 0 && i2 > c2)) {
                n(context2);
            }
            if (b2 == 3 && h2 > 0 && (i2 > h2 || i2 == 88888888)) {
                n(context2);
                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- update TBS.....", true);
                b2 = -1;
            }
            if (!FileUtil.b(context2)) {
                long a2 = com.tencent.smtt.utils.s.a();
                long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context2).getDownloadMinFreeSpace();
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-529);
                TbsLogReport.getInstance(context2).setInstallErrorCode(210, "rom is not enough when copying tbs core! curAvailROM=" + a2 + ",minReqRom=" + downloadMinFreeSpace);
                reentrantLock.unlock();
                lock.unlock();
                c();
            } else if (b2 > 0) {
                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have copied is " + g(context2));
                reentrantLock.unlock();
                lock.unlock();
                c();
            } else {
                if (b2 == 0) {
                    int c3 = m.a(context2).c("copy_retry_num");
                    if (c3 > 2) {
                        TbsLogReport.getInstance(context2).setInstallErrorCode(211, "exceed copy retry num!");
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-530);
                        reentrantLock.unlock();
                        lock.unlock();
                        c();
                        return;
                    }
                    m.a(context2).a("copy_retry_num", c3 + 1);
                }
                File p = p(context);
                File e2 = e(context2, 1);
                try {
                    if (p == null || e2 == null) {
                        if (p == null) {
                            TbsLogReport.getInstance(context2).setInstallErrorCode(213, "src-dir is null when copying tbs core!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-535);
                        }
                        if (e2 == null) {
                            TbsLogReport.getInstance(context2).setInstallErrorCode(214, "dst-dir is null when copying tbs core!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-536);
                        }
                    } else {
                        m.a(context2).a(i2, 0);
                        com.tencent.smtt.utils.q qVar = new com.tencent.smtt.utils.q();
                        qVar.a(p);
                        long currentTimeMillis = System.currentTimeMillis();
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-551);
                        boolean a3 = FileUtil.a(p, e2, b);
                        StringBuilder sb = new StringBuilder();
                        sb.append("TbsInstaller-copyTbsCoreInThread time=");
                        try {
                            sb.append(System.currentTimeMillis() - currentTimeMillis);
                            TbsLog.i("TbsInstaller", sb.toString());
                            if (a3) {
                                qVar.b(p);
                                if (!qVar.a()) {
                                    TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread copy-verify fail!");
                                    FileUtil.a(e2, true);
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(213, "TbsCopy-Verify fail after copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-531);
                                    reentrantLock.unlock();
                                    lock.unlock();
                                    c();
                                    return;
                                }
                                try {
                                    try {
                                        File file2 = new File(e2, "1");
                                        properties = new Properties();
                                        try {
                                            if (file2.exists()) {
                                                BufferedInputStream bufferedInputStream3 = new BufferedInputStream(new FileInputStream(file2));
                                                try {
                                                    properties.load(bufferedInputStream3);
                                                    bufferedInputStream2 = bufferedInputStream3;
                                                    z = true;
                                                } catch (Exception e3) {
                                                    bufferedInputStream = bufferedInputStream3;
                                                    exc2 = e3;
                                                    try {
                                                        exc2.printStackTrace();
                                                        if (bufferedInputStream != null) {
                                                        }
                                                        z = true;
                                                        if (z) {
                                                        }
                                                        z2 = true;
                                                        TbsLog.i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                                        if (!z) {
                                                        }
                                                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                                        TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #04");
                                                        e(context2, true);
                                                        d = l.d(context);
                                                        if (d != null) {
                                                        }
                                                        m.a(context2).a(i2, 1);
                                                        if (this.j) {
                                                        }
                                                        tbsLogReport.setInstallErrorCode(i3, str);
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i2);
                                                        if (Build.VERSION.SDK_INT >= 11) {
                                                        }
                                                        try {
                                                            SharedPreferences.Editor edit = sharedPreferences.edit();
                                                            edit.putInt("tbs_preload_x5_counter", i4);
                                                            edit.putInt("tbs_preload_x5_recorder", i4);
                                                            edit.putInt("tbs_preload_x5_version", i2);
                                                            edit.commit();
                                                        } catch (Throwable th3) {
                                                            TbsLog.e("TbsInstaller", "Init tbs_preload_x5_counter#2 exception:" + Log.getStackTraceString(th3));
                                                        }
                                                        com.tencent.smtt.utils.s.a(context2);
                                                        h.unlock();
                                                        i.unlock();
                                                        c();
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        if (bufferedInputStream != null) {
                                                            try {
                                                                bufferedInputStream.close();
                                                            } catch (IOException e4) {
                                                                e4.printStackTrace();
                                                            }
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bufferedInputStream = bufferedInputStream3;
                                                    if (bufferedInputStream != null) {
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                z = false;
                                                bufferedInputStream2 = null;
                                            }
                                            if (bufferedInputStream2 != null) {
                                                try {
                                                    bufferedInputStream2.close();
                                                } catch (IOException e5) {
                                                    e5.printStackTrace();
                                                }
                                            }
                                        } catch (Exception e6) {
                                            exc2 = e6;
                                            bufferedInputStream = null;
                                            exc2.printStackTrace();
                                            if (bufferedInputStream != null) {
                                                try {
                                                    bufferedInputStream.close();
                                                } catch (IOException e7) {
                                                    e7.printStackTrace();
                                                }
                                            }
                                            z = true;
                                            if (z) {
                                            }
                                            z2 = true;
                                            TbsLog.i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                            if (!z) {
                                            }
                                            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                            TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #04");
                                            e(context2, true);
                                            d = l.d(context);
                                            if (d != null) {
                                                File file3 = new File(d, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                                if (com.tencent.smtt.utils.s.b(context2)) {
                                                }
                                                l.a(file3, context2);
                                            }
                                            m.a(context2).a(i2, 1);
                                            if (this.j) {
                                            }
                                            tbsLogReport.setInstallErrorCode(i3, str);
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                            TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i2);
                                            if (Build.VERSION.SDK_INT >= 11) {
                                            }
                                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                                            edit2.putInt("tbs_preload_x5_counter", i4);
                                            edit2.putInt("tbs_preload_x5_recorder", i4);
                                            edit2.putInt("tbs_preload_x5_version", i2);
                                            edit2.commit();
                                            com.tencent.smtt.utils.s.a(context2);
                                            h.unlock();
                                            i.unlock();
                                            c();
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        bufferedInputStream = null;
                                    }
                                } catch (Exception e8) {
                                    exc2 = e8;
                                    properties = null;
                                }
                                if (z) {
                                    File[] listFiles = e2.listFiles();
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-552);
                                    for (File file4 : listFiles) {
                                        if (!"1".equals(file4.getName()) && !file4.getName().endsWith(".dex") && !"tbs.conf".equals(file4.getName()) && !file4.isDirectory() && !file4.getName().endsWith(".prof")) {
                                            String a4 = com.tencent.smtt.utils.a.a(file4);
                                            String property = properties.getProperty(file4.getName(), "");
                                            if (property.equals("") || !a4.equals(property)) {
                                                TbsLog.e("TbsInstaller", "md5_check_failure for (" + file4.getName() + ") targetMd5:" + property + ", realMd5:" + a4);
                                                z2 = false;
                                                break;
                                            }
                                            TbsLog.i("TbsInstaller", "md5_check_success for (" + file4.getName() + ")");
                                        }
                                    }
                                }
                                z2 = true;
                                TbsLog.i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                if (!z && !z2) {
                                    TbsLog.e("TbsInstaller", "copyTbsCoreInThread - md5 incorrect -> delete destTmpDir!");
                                    FileUtil.a(e2, true);
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(213, "TbsCopy-Verify md5 fail after copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-532);
                                    h.unlock();
                                    i.unlock();
                                    c();
                                    return;
                                }
                                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #04");
                                e(context2, true);
                                d = l.d(context);
                                if (d != null && d.exists()) {
                                    File file32 = new File(d, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                    if (com.tencent.smtt.utils.s.b(context2)) {
                                        int i5 = TbsDownloadConfig.getInstance(context2).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                        int tbsStableCoreVersion = TbsShareManager.getTbsStableCoreVersion(context2, 0);
                                        int b4 = com.tencent.smtt.utils.a.b(file32);
                                        TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread decoupleCoreVersion is " + i5 + " localStableCoreVersionMyCpu is " + tbsStableCoreVersion + " srcBackupFileCoreVersion is " + b4);
                                        if (tbsStableCoreVersion < i5) {
                                        }
                                    }
                                    l.a(file32, context2);
                                }
                                m.a(context2).a(i2, 1);
                                if (this.j) {
                                    tbsLogReport = TbsLogReport.getInstance(context2);
                                    str = "continueInstallWithout core success";
                                    i3 = 220;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(context2);
                                    str = "success";
                                    i3 = 220;
                                }
                                tbsLogReport.setInstallErrorCode(i3, str);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i2);
                                if (Build.VERSION.SDK_INT >= 11) {
                                    sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                    i4 = 0;
                                } else {
                                    i4 = 0;
                                    sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                                }
                                SharedPreferences.Editor edit22 = sharedPreferences.edit();
                                edit22.putInt("tbs_preload_x5_counter", i4);
                                edit22.putInt("tbs_preload_x5_recorder", i4);
                                edit22.putInt("tbs_preload_x5_version", i2);
                                edit22.commit();
                                com.tencent.smtt.utils.s.a(context2);
                            } else {
                                TbsLog.i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread fail!");
                                m.a(context2).a(i2, 2);
                                FileUtil.a(e2, false);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-534);
                                TbsLogReport.getInstance(context2).setInstallErrorCode(212, "copy fail!");
                            }
                        } catch (Exception e9) {
                            e = e9;
                            exc = e;
                            file = e2;
                            TbsLogReport.getInstance(context2).setInstallErrorCode(215, exc.toString());
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-537);
                            try {
                                FileUtil.a(file, false);
                                m.a(context2).a(0, -1);
                            } catch (Exception e10) {
                                TbsLog.e("TbsInstaller", "[TbsInstaller-copyTbsCoreInThread] delete dstTmpDir throws exception:" + e10.getMessage() + Constants.ACCEPT_TIME_SEPARATOR_SP + e10.getCause());
                            }
                            h.unlock();
                            i.unlock();
                            c();
                        } catch (Throwable th7) {
                            th = th7;
                            Throwable th8 = th;
                            h.unlock();
                            i.unlock();
                            c();
                            throw th8;
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                h.unlock();
                i.unlock();
                c();
            }
        }
    }

    private boolean a(Context context, File file, boolean z) {
        StringBuilder sb;
        TbsDownloadConfig tbsDownloadConfig;
        int i2;
        TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs start isDecoupleCore is " + z);
        if (FileUtil.c(file)) {
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file2 = z ? new File(tbsFolderDir, "core_share_decouple") : new File(tbsFolderDir, "core_unzip_tmp");
                if (file2.exists() && !TbsDownloader.a(context)) {
                    FileUtil.b(file2);
                }
            } catch (Throwable th) {
                TbsLog.e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
            }
            File e = z ? e(context, 2) : e(context, 0);
            if (e != null) {
                boolean z2 = true;
                try {
                    try {
                        try {
                            FileUtil.a(e);
                            if (z) {
                                FileUtil.a(e, true);
                            }
                            boolean a2 = FileUtil.a(file, e);
                            if (a2) {
                                a2 = a(e, context);
                            }
                            if (z) {
                                for (String str : e.list()) {
                                    File file3 = new File(e, str);
                                    if (file3.getName().endsWith(".dex")) {
                                        file3.delete();
                                    }
                                }
                                try {
                                    new File(r(context), "x5.tbs").delete();
                                } catch (Exception unused) {
                                }
                            }
                            if (a2) {
                                TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #05");
                                e(context, true);
                            } else {
                                FileUtil.b(e);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                                TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + e.exists());
                            }
                            return a2;
                        } finally {
                            TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                            com.tencent.smtt.utils.s.a("11");
                        }
                    } catch (Exception e2) {
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                        TbsLogReport.getInstance(context).setInstallErrorCode(207, e2);
                        if (((e == null || !e.exists()) ? false : false) && e != null) {
                            try {
                                FileUtil.b(e);
                                TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + e.exists());
                            } catch (Throwable th2) {
                                th = th2;
                                sb = new StringBuilder();
                                sb.append("copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:");
                                sb.append(Log.getStackTraceString(th));
                                TbsLog.e("TbsInstaller", sb.toString());
                                TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                                com.tencent.smtt.utils.s.a("11");
                                return false;
                            }
                        }
                        TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                        com.tencent.smtt.utils.s.a("11");
                        return false;
                    }
                } catch (IOException e3) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(206, e3);
                    if (((e == null || !e.exists()) ? false : false) && e != null) {
                        try {
                            FileUtil.b(e);
                            TbsLog.e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + e.exists());
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder();
                            sb.append("copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:");
                            sb.append(Log.getStackTraceString(th));
                            TbsLog.e("TbsInstaller", sb.toString());
                            TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                            com.tencent.smtt.utils.s.a("11");
                            return false;
                        }
                    }
                    TbsLog.i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    com.tencent.smtt.utils.s.a("11");
                    return false;
                }
            }
            TbsLogReport.getInstance(context).setInstallErrorCode(205, "tmp unzip dir is null!");
            tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            i2 = -521;
        } else {
            TbsLogReport.getInstance(context).setInstallErrorCode(204, "apk is invalid!");
            tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            i2 = -520;
        }
        tbsDownloadConfig.setInstallInterruptCode(i2);
        return false;
    }

    static boolean a(Context context, String str) {
        StringBuilder sb;
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        if (!file.exists()) {
            sb = new StringBuilder();
            str2 = "#1# ";
        } else if (new File(file, "tbs.conf").exists()) {
            TbsLog.i("TbsInstaller", "isPrepareTbsCore", "#3# " + str);
            return true;
        } else {
            sb = new StringBuilder();
            str2 = "#2# ";
        }
        sb.append(str2);
        sb.append(str);
        TbsLog.i("TbsInstaller", "isPrepareTbsCore", sb.toString());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(File file, Context context) {
        Properties properties;
        Exception e;
        BufferedInputStream bufferedInputStream;
        boolean z;
        boolean z2;
        File[] listFiles;
        TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - " + file + ", " + context);
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                File file2 = new File(file, "1");
                properties = new Properties();
                try {
                    if (file2.exists()) {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                        try {
                            try {
                                properties.load(bufferedInputStream);
                                bufferedInputStream2 = bufferedInputStream;
                                z = true;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                if (bufferedInputStream != null) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                z = true;
                                TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
                                if (z) {
                                }
                                z2 = true;
                                TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
                                if (z) {
                                }
                                TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                                return true;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream2 = bufferedInputStream;
                            if (bufferedInputStream2 != null) {
                            }
                            throw th;
                        }
                    } else {
                        z = false;
                    }
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                } catch (Exception e5) {
                    bufferedInputStream = null;
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            properties = null;
            e = e7;
            bufferedInputStream = null;
        }
        TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
        if (z) {
            for (File file3 : file.listFiles()) {
                if (!"1".equals(file3.getName()) && !file3.getName().endsWith(".dex") && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                    String a2 = com.tencent.smtt.utils.a.a(file3);
                    String property = properties.getProperty(file3.getName(), "");
                    if (property.equals("") || !property.equals(a2)) {
                        TbsLog.e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ") targetMd5:" + property + ", realMd5:" + a2);
                        z2 = false;
                        break;
                    }
                    TbsLog.i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                }
            }
        }
        z2 = true;
        TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
        if (z || z2) {
            TbsLog.i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
            return true;
        }
        TbsLog.e("TbsInstaller", "finalCheckForTbsCoreValidity - Verify failed after unzipping!");
        return false;
    }

    public static void b() {
        l.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:278:0x047b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, String str, int i2) {
        boolean z;
        int i3;
        int i4;
        String str2;
        int i5;
        SharedPreferences sharedPreferences;
        TbsLogReport tbsLogReport;
        int t;
        String str3;
        String str4;
        boolean z2;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-501);
        if (d(context)) {
            TbsLog.i("TbsInstaller", "isTbsLocalInstalled --> no installation!", true);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-502);
            QbSdk.n.onInstallFinish(-502);
            return;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsApkPath=" + str);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentThreadName=" + Thread.currentThread().getName());
        if ((Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i2) {
            TbsLog.e("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- version:" + i2 + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-503);
            QbSdk.n.onInstallFinish(-503);
        } else if (!FileUtil.b(context)) {
            long a2 = com.tencent.smtt.utils.s.a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-504);
            String str5 = "rom is not enough when installing tbs core! curAvailROM=" + a2 + ",minReqRom=" + downloadMinFreeSpace;
            TbsLogReport.getInstance(context).setInstallErrorCode(210, str5);
            TbsLog.i("TbsInstaller", str5);
            QbSdk.n.onInstallFinish(210);
        } else if (!s(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-505);
            TbsLog.i("TbsInstaller", "getInstalling file lock failed,return!");
            QbSdk.n.onInstallFinish(-505);
        } else {
            Lock lock = i;
            boolean tryLock = lock.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread locked =" + tryLock);
            if (!tryLock) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-519);
                c();
                return;
            }
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-507);
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                int c2 = m.a(context).c("copy_core_ver");
                int b2 = m.a(context).b();
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreCopyVer =" + c2);
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstallVer =" + b2);
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer =" + i2);
                if ((b2 > 0 && i2 > b2) || (c2 > 0 && i2 > c2)) {
                    n(context);
                }
                int c3 = m.a(context).c();
                int h2 = h(context);
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus1=" + c3);
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstalledVer=" + h2);
                if (c3 < 0 || c3 >= 2) {
                    if (c3 == 3 && h2 >= 0 && (i2 > h2 || i2 == 88888888)) {
                        n(context);
                        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- update TBS.....", true);
                        c3 = -1;
                    }
                    z = false;
                } else {
                    TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- retry.....", true);
                    z = true;
                }
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-508);
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus2=" + c3);
                if (c3 < 1) {
                    TbsLog.i("TbsInstaller", "STEP 2/2 begin installation.....", true);
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-509);
                    if (z) {
                        int c4 = m.a(context).c("unzip_retry_num");
                        if (c4 > 10) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(201, "exceed unzip retry num!");
                            B(context);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-510);
                            try {
                                reentrantLock.unlock();
                                lock.unlock();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            try {
                                c();
                                return;
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                return;
                            }
                        }
                        m.a(context).b(c4 + 1);
                    }
                    if (str == null) {
                        str4 = m.a(context).d("install_apk_path");
                        if (str4 == null) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(202, "apk path is null!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                            try {
                                reentrantLock.unlock();
                                lock.unlock();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            try {
                                c();
                                return;
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                return;
                            }
                        }
                    } else {
                        str4 = str;
                    }
                    TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreInThread apkPath =" + str4);
                    i4 = b(context, str4);
                    if (i4 == 0) {
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-512);
                        TbsLogReport.getInstance(context).setInstallErrorCode(203, "apk version is 0!");
                        try {
                            reentrantLock.unlock();
                            lock.unlock();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        try {
                            c();
                            return;
                        } catch (Exception e6) {
                            e6.printStackTrace();
                            return;
                        }
                    }
                    m.a(context).a("install_apk_path", str4);
                    m.a(context).c(i4, 0);
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-548);
                    if (!b(context, new File(str4))) {
                        TbsLogReport.getInstance(context).setInstallErrorCode(207, "unzipTbsApk failed");
                        try {
                            reentrantLock.unlock();
                            lock.unlock();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                        try {
                            c();
                            return;
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            return;
                        }
                    }
                    if (z) {
                        int b3 = m.a(context).b("unlzma_status");
                        if (b3 > 5) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(223, "exceed unlzma retry num!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-553);
                            B(context);
                            l.e(context);
                            TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, true);
                            TbsDownloadConfig.getInstance(context).commit();
                            try {
                                reentrantLock.unlock();
                                lock.unlock();
                            } catch (Exception e9) {
                                e9.printStackTrace();
                            }
                            try {
                                c();
                                return;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                return;
                            }
                        }
                        m.a(context).d(b3 + 1);
                    }
                    TbsLog.i("TbsInstaller", "unlzma begin");
                    int i6 = TbsDownloadConfig.getInstance().mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                    if (h(context) != 0) {
                        Object a3 = QbSdk.a(context, "can_unlzma", (Bundle) null);
                        if ((a3 == null || !(a3 instanceof Boolean)) ? false : ((Boolean) a3).booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("responseCode", i6);
                            bundle.putString("unzip_temp_path", TbsDownloader.a(context) ? o(context).getAbsolutePath() : e(context, 0).getAbsolutePath());
                            Object a4 = QbSdk.a(context, "unlzma", bundle);
                            if (a4 == null) {
                                TbsLog.i("TbsInstaller", "unlzma return null");
                                TbsLogReport.getInstance(context).setInstallErrorCode(222, "unlzma is null");
                            } else {
                                if (!(a4 instanceof Boolean)) {
                                    if (!(a4 instanceof Bundle)) {
                                        if (a4 instanceof Throwable) {
                                            TbsLog.i("TbsInstaller", "unlzma failure because Throwable" + Log.getStackTraceString((Throwable) a4));
                                            TbsLogReport.getInstance(context).setInstallErrorCode(222, (Throwable) a4);
                                        }
                                    }
                                    z2 = true;
                                } else if (((Boolean) a4).booleanValue()) {
                                    TbsLog.i("TbsInstaller", "unlzma success");
                                    z2 = true;
                                } else {
                                    TbsLog.i("TbsInstaller", "unlzma return false");
                                    TbsLogReport.getInstance(context).setInstallErrorCode(222, "unlzma return false");
                                }
                                if (!z2) {
                                    try {
                                        reentrantLock.unlock();
                                        lock.unlock();
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                    try {
                                        c();
                                        return;
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                        return;
                                    }
                                }
                            }
                            z2 = false;
                            if (!z2) {
                            }
                        }
                    }
                    TbsLog.i("TbsInstaller", "unlzma finished");
                    m.a(context).c(i4, 1);
                    i3 = 2;
                } else {
                    if (TbsDownloader.a(context)) {
                        if (str == null) {
                            str2 = m.a(context).d("install_apk_path");
                            if (str2 == null) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(202, "apk path is null!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                try {
                                    reentrantLock.unlock();
                                    lock.unlock();
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                                try {
                                    c();
                                    return;
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                    return;
                                }
                            }
                        } else {
                            str2 = str;
                        }
                        a(context, new File(str2), true);
                    }
                    i3 = 2;
                    i4 = 0;
                }
                if (c3 < i3) {
                    if (z) {
                        int c5 = m.a(context).c("dexopt_retry_num");
                        if (c5 > 10) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(208, "exceed dexopt retry num!");
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-514);
                            B(context);
                            try {
                                reentrantLock.unlock();
                                lock.unlock();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                            try {
                                c();
                                return;
                            } catch (Exception e16) {
                                e16.printStackTrace();
                                return;
                            }
                        }
                        m.a(context).a(c5 + 1);
                    }
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-549);
                    if (!g(context, 0)) {
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-515);
                        try {
                            reentrantLock.unlock();
                            lock.unlock();
                        } catch (Exception e17) {
                            e17.printStackTrace();
                        }
                        try {
                            c();
                            return;
                        } catch (Exception e18) {
                            e18.printStackTrace();
                            return;
                        }
                    }
                    m.a(context).c(i4, 2);
                    TbsLog.i("TbsInstaller", "STEP 2/2 installation completed! you can restart!", true);
                    l.a(context);
                    l.b(context);
                    TbsLog.i("TbsInstaller", "STEP 2/2 installation completed! you can restart! version:" + i2);
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-516);
                    if (Build.VERSION.SDK_INT >= 11) {
                        sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                        i5 = 0;
                    } else {
                        i5 = 0;
                        sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                    }
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putInt("tbs_preload_x5_counter", i5);
                    edit.putInt("tbs_preload_x5_recorder", i5);
                    edit.putInt("tbs_preload_x5_version", i2);
                    edit.commit();
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-517);
                    if (i2 == 88888888) {
                        a(i2, str, context);
                    }
                    if (this.j) {
                        tbsLogReport = TbsLogReport.getInstance(context);
                        t = t(context);
                        str3 = "continueInstallWithout core success";
                    } else {
                        tbsLogReport = TbsLogReport.getInstance(context);
                        t = t(context);
                        str3 = "success";
                    }
                    tbsLogReport.setInstallErrorCode(t, str3);
                } else if (c3 == i3) {
                    QbSdk.n.onInstallFinish(200);
                }
                try {
                    h.unlock();
                    i.unlock();
                } catch (Exception e19) {
                    e19.printStackTrace();
                }
                try {
                    c();
                } catch (Exception e20) {
                    e20.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    h.unlock();
                    i.unlock();
                } catch (Exception e21) {
                    e21.printStackTrace();
                }
                try {
                    c();
                } catch (Exception e22) {
                    e22.printStackTrace();
                }
                throw th;
            }
        }
    }

    private boolean b(Context context, File file) {
        return a(context, file, false);
    }

    private int c(Context context, Bundle bundle) {
        int i2;
        int a2;
        TbsLogReport tbsLogReport;
        int i3;
        TbsDownloadConfig tbsDownloadConfig;
        try {
            Bundle a3 = QbSdk.a(context, bundle);
            TbsLog.i("TbsInstaller", "tpatch finished,ret is" + a3);
            int i4 = a3.getInt("patch_result");
            if (i4 != 0) {
                String string = bundle.getString("new_apk_location");
                if (!TextUtils.isEmpty(string)) {
                    FileUtil.b(new File(string));
                }
                TbsLogReport.getInstance(context).setInstallErrorCode(i4, "tpatch fail,patch error_code=" + i4);
                return 1;
            }
            String string2 = bundle.getString("new_apk_location");
            int i5 = bundle.getInt("new_core_ver");
            try {
                i2 = bundle.getInt("for_stable_core");
            } catch (Throwable unused) {
                i2 = 0;
            }
            if (i2 == 1) {
                File file = new File(FileUtil.a(context, "com.tencent.mm", 4, true));
                int i6 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                File[] listFiles = file.listFiles();
                Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i6));
                for (File file2 : listFiles) {
                    if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
                File file3 = new File(file, com.tencent.smtt.utils.a.a(false, i6) + "." + tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                if (!file3.exists()) {
                    file3.createNewFile();
                }
                a2 = TbsShareManager.getTbsStableCoreVersion(context, i6);
            } else {
                a2 = a(new File(string2));
            }
            TbsLog.i("TbsInstaller", "doTpatch wholeFile is " + i2 + " version is " + i5 + " patchVersion is " + a2);
            if (i5 == a2) {
                if (TbsDownloader.a(context)) {
                    TbsLog.i("TbsInstaller", "Tpatch decouple success!");
                    tbsLogReport = TbsLogReport.getInstance(context);
                    i3 = TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
                } else {
                    TbsLog.i("TbsInstaller", "Tpatch success!");
                    tbsLogReport = TbsLogReport.getInstance(context);
                    i3 = TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS;
                }
                tbsLogReport.setInstallErrorCode(i3, "");
                return 0;
            }
            TbsLog.i("TbsInstaller", "version not equals!!!" + i5 + "patchVersion:" + a2);
            TbsLogReport.getInstance(context).setInstallErrorCode(240, "version=" + i5 + ",patchVersion=" + a2);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, "patch exception" + Log.getStackTraceString(e));
            return 1;
        }
    }

    private boolean c(Context context, File file) {
        try {
            File[] listFiles = file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.o.4
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().endsWith(".jar");
                }
            });
            int length = listFiles.length;
            if (Build.VERSION.SDK_INT < 16 && context.getPackageName() != null && context.getPackageName().equalsIgnoreCase(TbsConfig.APP_DEMO)) {
                try {
                    Thread.sleep(5000L);
                } catch (Exception unused) {
                }
            }
            ClassLoader classLoader = context.getClassLoader();
            for (int i2 = 0; i2 < length; i2++) {
                TbsLog.i("TbsInstaller", "jarFile: " + listFiles[i2].getAbsolutePath());
                new DexClassLoader(listFiles[i2].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(209, e.toString());
            TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    private synchronized boolean c(Context context, boolean z) {
        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        if (s(context)) {
            ReentrantLock reentrantLock = h;
            boolean tryLock = reentrantLock.tryLock();
            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch Locked =" + tryLock);
            if (tryLock) {
                int b2 = m.a(context).b("tpatch_status");
                int a2 = a(false, context);
                TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch copyStatus =" + b2);
                TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =" + a2);
                if (b2 == 1) {
                    if (a2 == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                    } else if (z) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                    }
                    x(context);
                    z2 = true;
                }
                reentrantLock.unlock();
            }
            c();
            return z2;
        }
        return false;
    }

    private boolean d(Context context, File file) {
        File[] listFiles;
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String a2 = f.a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a2)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.o.5
                @Override // java.io.FileFilter
                public boolean accept(File file5) {
                    return file5.getName().endsWith(".jar");
                }
            })) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + a2.replaceAll("tbs_sdk_extension_dex", substring) + " --dex-location=" + a().p(context) + File.separator + substring + ".jar").waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    private synchronized boolean d(Context context, boolean z) {
        if (context != null) {
            if ("com.tencent.mm".equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, " ");
            }
        }
        TbsLog.i("TbsInstaller", "enableTbsCoreFromUnzip", "canRenameTmpDir =" + z);
        TbsLog.i("TbsInstaller", "enableTbsCoreFromUnzip", "#1#");
        boolean z2 = false;
        try {
        } catch (Exception e) {
            QbSdk.a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
        if (s(context)) {
            TbsLog.i("TbsInstaller", "enableTbsCoreFromUnzip", "#2# getInstallFileLock Success!!");
            ReentrantLock reentrantLock = h;
            boolean tryLock = reentrantLock.tryLock();
            TbsLog.i("TbsInstaller", "enableTbsCoreFromUnzip", "locked=" + tryLock);
            if (tryLock) {
                try {
                    int c2 = m.a(context).c();
                    TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + c2);
                    int a2 = a(false, context);
                    if (c2 == 2) {
                        TbsLog.i("TbsInstaller", "enableTbsCoreFromUnzip", "#4# In Rename Logic");
                        if (a2 == 0) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                        } else if (z) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                        }
                        w(context);
                        z2 = true;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    h.unlock();
                    throw th;
                }
            }
            c();
            return z2;
        }
        return false;
    }

    private void e(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(225, "setTmpFolderCoreToRead context is null");
            TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead inner return #01");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead inner tmp file delete #01");
                FileUtil.b(file);
            } else if (file.exists()) {
                TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead inner tmp file already exist #01");
            } else {
                TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead inner tmp file create #01");
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(225, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
            TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead inner exception #01");
        }
    }

    private void f(Context context, int i2) {
        TbsLog.i("TbsInstaller", "proceedTpatchStatus,result=" + i2);
        if (i2 == 0) {
            TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #03");
            e(context, true);
            m.a(context).b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    private boolean g(Context context, int i2) {
        File e;
        boolean z;
        TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i2);
        boolean z2 = false;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    e = e(context, 1);
                } else if (i2 != 2) {
                    TbsLog.e("TbsInstaller", "doDexoptOrDexoat mode error: " + i2);
                    return false;
                } else {
                    e = p(context);
                }
            } else if (TbsDownloader.a(context)) {
                return true;
            } else {
                e = e(context, 0);
            }
            String property = System.getProperty("java.vm.version");
            z = property != null && property.startsWith(ISMsgConstant.CHAT_TYPE_CHARGE_NO);
            boolean z3 = Build.VERSION.SDK_INT == 23;
            boolean z4 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
            if (z && z3 && !z4) {
                z2 = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(209, e2.toString());
        }
        if (z2 && d(context, e)) {
            TbsLog.i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
            return true;
        } else if (!z) {
            TbsLog.i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
            return c(context, e);
        } else {
            TbsLog.i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
            TbsLog.i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File r(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    private int t(Context context) {
        boolean z = m.a(context).d() == 1;
        boolean a2 = TbsDownloader.a(context);
        if (z) {
            if (a2) {
                return TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS;
            }
            return 221;
        } else if (a2) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        } else {
            return 200;
        }
    }

    private static boolean u(Context context) {
        String str;
        if (context == null) {
            str = "#1#";
        } else {
            try {
                if (new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.i("TbsInstaller", "getTmpFolderCoreToRead", "#2#");
                    return true;
                }
                TbsLog.i("TbsInstaller", "getTmpFolderCoreToRead", "#3#");
                return false;
            } catch (Exception unused) {
                str = "#4#";
            }
        }
        TbsLog.i("TbsInstaller", "getTmpFolderCoreToRead", str);
        return true;
    }

    private boolean v(Context context) {
        TbsLog.i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        FileLock e = FileUtil.e(context);
        k = e;
        if (e == null) {
            TbsLog.i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    private void w(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!v(context)) {
            TbsLog.i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            y(context);
            z(context);
            TbsLog.i("TbsInstaller", "after renameTbsCoreShareDir");
            TbsLog.i("TbsInstaller", "is thirdapp and not chmod");
            m.a(context).a(0);
            m.a(context).b(0);
            m.a(context).d(0);
            m.a(context).a("incrupdate_retry_num", 0);
            m.a(context).c(0, 3);
            m.a(context).a("");
            m.a(context).a("tpatch_num", 0);
            m.a(context).c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i2 <= 0 || i2 == a().g(context) || i2 != a().h(context)) {
                    TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + a().g(context) + " getTbsCoreInstalledVerInNolock is " + a().h(context));
                } else {
                    m(context);
                }
            }
            l.set(0);
            n = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(219, "exception when renameing from unzip:" + th.toString());
            TbsLog.e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        f(context);
    }

    private void x(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (!v(context)) {
            TbsLog.i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            y(context);
            A(context);
            m.a(context).b(0, -1);
            m.a(context).a("tpatch_num", 0);
            l.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, "exception when renameing from tpatch:" + e.toString());
        }
        f(context);
    }

    private void y(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.a(p(context), false);
    }

    private void z(Context context) {
        TbsLogReport tbsLogReport;
        int i2;
        TbsLog.i("TbsInstaller", "TbsInstaller--renameShareDir");
        File e = e(context, 0);
        File p = p(context);
        if (e == null || p == null) {
            TbsLog.i("TbsInstaller", "renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=" + e + "tbsSharePath=" + p);
            return;
        }
        boolean renameTo = e.renameTo(p);
        TbsLog.i("TbsInstaller", "renameTbsCoreShareDir rename success=" + renameTo);
        com.tencent.smtt.utils.s.a("8is" + renameTo);
        if (context != null && "com.tencent.mm".equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            if (renameTo) {
                tbsLogReport = TbsLogReport.getInstance(context);
                i2 = TbsListener.ErrorCode.RENAME_SUCCESS;
            } else {
                tbsLogReport = TbsLogReport.getInstance(context);
                i2 = TbsListener.ErrorCode.RENAME_FAIL;
            }
            tbsLogReport.setInstallErrorCode(i2, " ");
        }
        TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #07");
        e(context, false);
    }

    int a(File file) {
        BufferedInputStream bufferedInputStream = null;
        try {
            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + file);
            File file2 = new File(file, "tbs.conf");
            if (file2.exists()) {
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused) {
                        }
                        return 0;
                    }
                    int parseInt = Integer.parseInt(property);
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused2) {
                    }
                    return parseInt;
                } catch (Exception unused3) {
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th;
                }
            }
            return 0;
        } catch (Exception unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public int a(boolean z, Context context) {
        if (z || l.get().intValue() <= 0) {
            l.set(Integer.valueOf(h(context)));
        }
        return l.get().intValue();
    }

    File a(Context context, int i2, boolean z) {
        String str;
        String str2;
        File tbsFolderDir = QbSdk.getTbsFolderDir(context);
        switch (i2) {
            case 0:
                str = "core_unzip_tmp";
                break;
            case 1:
                str = "core_copy_tmp";
                break;
            case 2:
                str = "core_unzip_tmp_decouple";
                break;
            case 3:
                str = "core_share_backup";
                break;
            case 4:
                str = "core_share_backup_tmp";
                break;
            case 5:
                str = "tpatch_tmp";
                break;
            case 6:
                str = "tpatch_decouple_tmp";
                break;
            default:
                str = "";
                break;
        }
        TbsLog.i("TbsInstaller", "type=" + i2 + "needMakeDir=" + z + "folder=" + str);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (z) {
                str2 = file.mkdir() ? "getCoreDir,no need mkdir" : "getCoreDir,mkdir false";
            }
            TbsLog.i("TbsInstaller", str2);
            return null;
        }
        return file;
    }

    File a(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a(Context context, File file) {
        File file2 = new File(file, "core_share_decouple");
        if (file2.isDirectory() || file2.mkdir()) {
            return file2;
        }
        return null;
    }

    public void a(Context context, int i2) {
        TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #01 ");
        e(context, true);
        m.a(context).c(i2, 2);
    }

    void a(Context context, Bundle bundle) {
        if (bundle == null || context == null) {
            return;
        }
        Object[] objArr = {context, bundle};
        Message message = new Message();
        message.what = 3;
        message.obj = objArr;
        m.sendMessage(message);
    }

    public void a(Context context, File file, int i2) {
        FileOutputStream b2 = FileUtil.b(context, true, "core_unzip.lock");
        FileLock a2 = FileUtil.a(context, b2);
        if (a2 == null) {
            TbsLog.i("TbsInstaller", "can not get Core unzip FileLock,skip!!!");
            return;
        }
        TbsLog.i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
        boolean a3 = a(context, file, false);
        TbsLog.i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + a3);
        com.tencent.smtt.utils.s.a(context, "copy_host_core_v3", ("coreVersionIs" + i2) + "_ret=is=" + a3);
        if (a3) {
            a().a(context, i2);
        }
        FileUtil.a(a2, b2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Context context, String str, int i2) {
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i2)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        m.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Context context, boolean z) {
        int c2;
        int b2;
        String d;
        int c3;
        int b3;
        boolean z2 = true;
        if (z) {
            this.j = true;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (s(context)) {
            ReentrantLock reentrantLock = h;
            if (reentrantLock.tryLock()) {
                try {
                    c2 = m.a(context).c();
                    b2 = m.a(context).b();
                    d = m.a(context).d("install_apk_path");
                    c3 = m.a(context).c("copy_core_ver");
                    b3 = m.a(context).b("copy_status");
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    h.unlock();
                    throw th;
                }
            } else {
                d = null;
                c2 = -1;
                b2 = 0;
                c3 = 0;
                b3 = -1;
            }
            c();
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + c2);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + b2);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + d);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + c3);
            TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + b3);
            int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (i2 != 1 && i2 != 2 && i2 != 4) {
                z2 = false;
            }
            if (!z2 && i2 != 0 && i2 != 5) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                a(context, bundle);
            }
            if (c2 > -1 && c2 < 2) {
                a(context, d, b2);
            }
            if (b3 == 0) {
                b(context, c3);
            }
        }
    }

    public boolean a(Context context, File[] fileArr) {
        return false;
    }

    public int b(Context context) {
        if (u(context)) {
            if (a(context, "core_unzip_tmp")) {
                return -1;
            }
            if (a(context, "core_share_backup_tmp")) {
                return -2;
            }
            if (a(context, "core_copy_tmp")) {
                return -3;
            }
            return a(context, "tpatch_tmp") ? -4 : 1;
        }
        return 0;
    }

    int b(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x02ac: MOVE  (r10 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:107:0x02a5 */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x07e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Bundle bundle2;
        int i2;
        int i3;
        Bundle bundle3;
        String str9;
        int i4;
        File file;
        TbsLogReport tbsLogReport;
        String str10;
        int i5;
        int c2;
        int i6;
        String str11;
        StringBuilder sb;
        String str12;
        TbsLogReport tbsLogReport2;
        String str13;
        int i7;
        File file2;
        String str14;
        int i8;
        TbsLogReport tbsLogReport3;
        String str15;
        int i9;
        File file3;
        int c3;
        String str16;
        Bundle bundle4;
        TbsLogReport tbsLogReport4;
        StringBuilder sb2;
        TbsLog.i("TbsInstaller", "TbsInstaller installLocalTbsCoreExInThreadthread " + Thread.currentThread().getName() + Log.getStackTraceString(new Throwable()));
        if (d(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-539);
            return;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread");
        if (bundle == null || context == null) {
            return;
        }
        if (!FileUtil.b(context)) {
            long a2 = com.tencent.smtt.utils.s.a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsLogReport.getInstance(context).setInstallErrorCode(210, "rom is not enough when patching tbs core! curAvailROM=" + a2 + ",minReqRom=" + downloadMinFreeSpace);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-540);
        } else if (!s(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-541);
        } else {
            Lock lock = i;
            boolean tryLock = lock.tryLock();
            StringBuilder sb3 = new StringBuilder();
            String str17 = " stableCoreVersionServer is ";
            sb3.append("TbsInstaller-installLocalTesCoreExInThread locked=");
            sb3.append(tryLock);
            TbsLog.i("TbsInstaller", sb3.toString());
            if (!tryLock) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-547);
                c();
                return;
            }
            int i10 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            try {
                QbSdk.setTBSInstallingStatus(true);
                if (i10 == 5 || i10 == 3) {
                    str = "PATCH_SUCCESS tbsCorVer is ";
                    try {
                        c2 = c(context, bundle);
                        try {
                            sb = new StringBuilder();
                        } catch (Exception e) {
                            e = e;
                            i3 = c2;
                            str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                            str7 = str17;
                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                            str3 = "incrUpdate fail! patch ret=";
                            str6 = "decouple incrUpdate fail! patch ret=";
                            str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        } catch (Throwable th) {
                            th = th;
                            i6 = c2;
                            str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                            str11 = str17;
                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                            str3 = "incrUpdate fail! patch ret=";
                            str6 = "decouple incrUpdate fail! patch ret=";
                            str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str3 = "incrUpdate fail! patch ret=";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str7 = str17;
                        i3 = 2;
                        bundle3 = null;
                        str17 = str7;
                        try {
                            StringBuilder sb4 = new StringBuilder();
                            str8 = str;
                            try {
                                sb4.append("installLocalTbsCoreExInThread exception:");
                                sb4.append(Log.getStackTraceString(e));
                                TbsLog.i("TbsInstaller", sb4.toString());
                                e.printStackTrace();
                                try {
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                    TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                    i.unlock();
                                    c();
                                    if (i10 != 5) {
                                        f(context, 1);
                                        return;
                                    }
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                    TbsLog.i("TbsInstaller", str4);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str2, true);
                                    TbsDownloadConfig.getInstance(context).commit();
                                    if (TbsDownloader.a(context)) {
                                        tbsLogReport = TbsLogReport.getInstance(context);
                                        str10 = str6 + 1;
                                        i5 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                    } else {
                                        tbsLogReport = TbsLogReport.getInstance(context);
                                        str10 = str3 + 1;
                                        i5 = 217;
                                    }
                                    tbsLogReport.setInstallErrorCode(i5, str10);
                                    QbSdk.setTBSInstallingStatus(false);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bundle2 = bundle3;
                                    i2 = 1;
                                    i.unlock();
                                    c();
                                    String str18 = str3;
                                    if (i10 != 5) {
                                        f(context, i2);
                                        return;
                                    }
                                    if (i2 == 0) {
                                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                        m.a(context).a("incrupdate_retry_num", 0);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                        m.a(context).c(0, -1);
                                        m.a(context).c(1);
                                        String string = bundle2.getString("apk_path");
                                        if (com.tencent.smtt.utils.s.b(context)) {
                                            int i11 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                            int i12 = bundle2.getInt("tbs_core_ver");
                                            TbsLog.i("TbsInstaller", str8 + i12 + str17 + i11);
                                            if (i12 == i11) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "PATCH_SUCCESS backup");
                                                file = new File(string);
                                            }
                                            b(context, string, bundle2.getInt("tbs_core_ver"));
                                            if (TbsDownloader.a(context)) {
                                                m.a(context).c(-1);
                                            }
                                        } else {
                                            file = new File(string);
                                        }
                                        l.a(file, context);
                                        b(context, string, bundle2.getInt("tbs_core_ver"));
                                        if (TbsDownloader.a(context)) {
                                        }
                                    } else if (i2 != 2) {
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                        TbsLog.i("TbsInstaller", str4);
                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str2, true);
                                        TbsDownloadConfig.getInstance(context).commit();
                                        boolean a3 = TbsDownloader.a(context);
                                        TbsLogReport tbsLogReport5 = TbsLogReport.getInstance(context);
                                        if (a3) {
                                            str9 = str6 + i2;
                                            i4 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                        } else {
                                            str9 = str18 + i2;
                                            i4 = 217;
                                        }
                                        tbsLogReport5.setInstallErrorCode(i4, str9);
                                    } else {
                                        TbsLog.i("TbsInstaller", str5);
                                    }
                                    QbSdk.setTBSInstallingStatus(false);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                i2 = i3;
                                bundle2 = bundle3;
                                i.unlock();
                                c();
                                String str182 = str3;
                                if (i10 != 5) {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str8 = str;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str3 = "incrUpdate fail! patch ret=";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str17 = str17;
                        str8 = str;
                        bundle2 = null;
                        i2 = 2;
                        i.unlock();
                        c();
                        String str1822 = str3;
                        if (i10 != 5) {
                        }
                    }
                    try {
                        sb.append("TbsInstaller-installLocalTesCoreExInThread doTpatch result is ");
                        sb.append(c2);
                        TbsLog.i("TbsInstaller", sb.toString());
                        if (c2 == 1) {
                            try {
                                str17 = str17;
                                try {
                                    m.a(context).a("tpatch_num", m.a(context).c("tpatch_num") + 1);
                                    String string2 = bundle.getString("core_type_tpatch");
                                    if (string2.equals("stable_core_0")) {
                                        if (com.tencent.smtt.utils.b.c()) {
                                            m.a(context).a("stable_64_tpatch_fail", 1);
                                            str12 = "TbsInstaller-installLocalTesCoreExInThread doTpatch set result TBS_CORE_STABLE_TPATCH_FAIL_64 is 1";
                                        } else {
                                            m.a(context).a("stable_32_tpatch_fail", 1);
                                            str12 = "TbsInstaller-installLocalTesCoreExInThread doTpatch set result TBS_CORE_STABLE_TPATCH_FAIL_32 is 1";
                                        }
                                    } else if (string2.equals("stable_core_32")) {
                                        m.a(context).a("stable_32_tpatch_fail", 1);
                                        str12 = "TbsInstaller-installLocalTesCoreExInThread doTpatch set result TBS_CORE_STABLE_TPATCH_FAIL_32 is 1";
                                    } else if (string2.equals("stable_core_64")) {
                                        m.a(context).a("stable_64_tpatch_fail", 1);
                                        str12 = "TbsInstaller-installLocalTesCoreExInThread doTpatch set result TBS_CORE_STABLE_TPATCH_FAIL_64 is 1";
                                    }
                                    TbsLog.i("TbsInstaller", str12);
                                } catch (Exception e3) {
                                    e = e3;
                                    str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                    str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                    str7 = str17;
                                    str6 = "decouple incrUpdate fail! patch ret=";
                                    str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                    bundle3 = null;
                                    i3 = c2;
                                    str3 = "incrUpdate fail! patch ret=";
                                    str17 = str7;
                                    StringBuilder sb42 = new StringBuilder();
                                    str8 = str;
                                    sb42.append("installLocalTbsCoreExInThread exception:");
                                    sb42.append(Log.getStackTraceString(e));
                                    TbsLog.i("TbsInstaller", sb42.toString());
                                    e.printStackTrace();
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                    TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                    i.unlock();
                                    c();
                                    if (i10 != 5) {
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str8 = str;
                                    str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                    str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                    str6 = "decouple incrUpdate fail! patch ret=";
                                    str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                    bundle2 = null;
                                    i2 = c2;
                                    str3 = "incrUpdate fail! patch ret=";
                                    i.unlock();
                                    c();
                                    String str18222 = str3;
                                    if (i10 != 5) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                str7 = str17;
                                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                            } catch (Throwable th7) {
                                th = th7;
                                str8 = str;
                                str17 = str17;
                            }
                        } else {
                            str17 = str17;
                        }
                        lock.unlock();
                        c();
                        if (i10 == 5) {
                            f(context, c2);
                            return;
                        }
                        if (c2 == 0) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                            m.a(context).a("incrupdate_retry_num", 0);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                            m.a(context).c(0, -1);
                            m.a(context).c(1);
                            Bundle bundle5 = null;
                            String string3 = bundle5.getString("apk_path");
                            if (com.tencent.smtt.utils.s.b(context)) {
                                int i13 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                int i14 = bundle5.getInt("tbs_core_ver");
                                TbsLog.i("TbsInstaller", str + i14 + str17 + i13);
                                if (i14 == i13) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "PATCH_SUCCESS backup");
                                    file2 = new File(string3);
                                }
                                Bundle bundle6 = null;
                                b(context, string3, bundle6.getInt("tbs_core_ver"));
                                if (TbsDownloader.a(context)) {
                                    m.a(context).c(-1);
                                }
                            } else {
                                file2 = new File(string3);
                            }
                            l.a(file2, context);
                            Bundle bundle62 = null;
                            b(context, string3, bundle62.getInt("tbs_core_ver"));
                            if (TbsDownloader.a(context)) {
                            }
                        } else if (c2 == 2) {
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                        } else {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                            TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                            TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsDownloadConfig.getInstance(context).commit();
                            if (TbsDownloader.a(context)) {
                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                str13 = "decouple incrUpdate fail! patch ret=" + c2;
                                i7 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                            } else {
                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                str13 = "incrUpdate fail! patch ret=" + c2;
                                i7 = 217;
                            }
                            tbsLogReport2.setInstallErrorCode(i7, str13);
                        }
                        QbSdk.setTBSInstallingStatus(false);
                    } catch (Exception e5) {
                        e = e5;
                        str7 = str17;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        i3 = c2;
                        str3 = "incrUpdate fail! patch ret=";
                        bundle3 = null;
                        str17 = str7;
                        StringBuilder sb422 = new StringBuilder();
                        str8 = str;
                        sb422.append("installLocalTbsCoreExInThread exception:");
                        sb422.append(Log.getStackTraceString(e));
                        TbsLog.i("TbsInstaller", sb422.toString());
                        e.printStackTrace();
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                        TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                        i.unlock();
                        c();
                        if (i10 != 5) {
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str11 = str17;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        i6 = c2;
                        str3 = "incrUpdate fail! patch ret=";
                        str17 = str11;
                        str8 = str;
                        i2 = i6;
                        bundle2 = null;
                        i.unlock();
                        c();
                        String str182222 = str3;
                        if (i10 != 5) {
                        }
                    }
                } else {
                    try {
                        if (h(context) > 0) {
                            try {
                                try {
                                    if (m.a(context).d() != 1) {
                                        if ((i10 == 1 || i10 == 2 || i10 == 4) || i10 == 0) {
                                            str8 = "PATCH_SUCCESS tbsCorVer is ";
                                        } else {
                                            try {
                                                c3 = m.a(context).c("incrupdate_retry_num");
                                            } catch (Throwable th9) {
                                                th = th9;
                                                str8 = "PATCH_SUCCESS tbsCorVer is ";
                                            }
                                            try {
                                                if (c3 > 5) {
                                                    TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                                    String string4 = bundle.getString("old_apk_location");
                                                    String string5 = bundle.getString("new_apk_location");
                                                    String string6 = bundle.getString("diff_file_location");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        FileUtil.b(new File(string4));
                                                    }
                                                    if (!TextUtils.isEmpty(string5)) {
                                                        FileUtil.b(new File(string5));
                                                    }
                                                    if (!TextUtils.isEmpty(string6)) {
                                                        FileUtil.b(new File(string6));
                                                    }
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(224, "incrUpdate exceed retry max num");
                                                    lock.unlock();
                                                    c();
                                                    if (i10 == 5) {
                                                        f(context, 2);
                                                        return;
                                                    }
                                                    TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                                str8 = "PATCH_SUCCESS tbsCorVer is ";
                                                m.a(context).a("incrupdate_retry_num", c3 + 1);
                                                File r = r(context);
                                                if (r != null && new File(r, "x5.tbs").exists()) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                                    bundle2 = QbSdk.a(context, bundle);
                                                    if (bundle2 == null) {
                                                        try {
                                                            TbsLogReport tbsLogReport6 = TbsLogReport.getInstance(context);
                                                            StringBuilder sb5 = new StringBuilder();
                                                            str14 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                            try {
                                                                sb5.append("result null : ");
                                                                sb5.append(bundle.getInt("new_core_ver"));
                                                                tbsLogReport6.setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, sb5.toString());
                                                                i8 = 1;
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                bundle3 = bundle2;
                                                                str3 = "incrUpdate fail! patch ret=";
                                                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                                str7 = str17;
                                                                str = str8;
                                                                str2 = str14;
                                                                i3 = 1;
                                                                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                                str6 = "decouple incrUpdate fail! patch ret=";
                                                                str17 = str7;
                                                                StringBuilder sb4222 = new StringBuilder();
                                                                str8 = str;
                                                                sb4222.append("installLocalTbsCoreExInThread exception:");
                                                                sb4222.append(Log.getStackTraceString(e));
                                                                TbsLog.i("TbsInstaller", sb4222.toString());
                                                                e.printStackTrace();
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                                TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                                i.unlock();
                                                                c();
                                                                if (i10 != 5) {
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                str3 = "incrUpdate fail! patch ret=";
                                                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                                str2 = str14;
                                                                i2 = 1;
                                                                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                                str6 = "decouple incrUpdate fail! patch ret=";
                                                                i.unlock();
                                                                c();
                                                                String str1822222 = str3;
                                                                if (i10 != 5) {
                                                                }
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            bundle3 = bundle2;
                                                            str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                            str3 = "incrUpdate fail! patch ret=";
                                                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                            str7 = str17;
                                                            str = str8;
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                            str3 = "incrUpdate fail! patch ret=";
                                                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                        }
                                                    } else {
                                                        str14 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                        try {
                                                            i8 = bundle2.getInt("patch_result");
                                                            if (i8 != 0) {
                                                                try {
                                                                    tbsLogReport4 = TbsLogReport.getInstance(context);
                                                                    sb2 = new StringBuilder();
                                                                    bundle4 = bundle2;
                                                                } catch (Exception e8) {
                                                                    e = e8;
                                                                    bundle4 = bundle2;
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    i2 = i8;
                                                                    str3 = "incrUpdate fail! patch ret=";
                                                                    str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                                    str2 = str14;
                                                                }
                                                                try {
                                                                    sb2.append("result ");
                                                                    sb2.append(i8);
                                                                    sb2.append(" : ");
                                                                    sb2.append(bundle.getInt("new_core_ver"));
                                                                    tbsLogReport4.setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, sb2.toString());
                                                                } catch (Exception e9) {
                                                                    e = e9;
                                                                    str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                                    str7 = str17;
                                                                    str = str8;
                                                                    str2 = str14;
                                                                    bundle3 = bundle4;
                                                                    i3 = i8;
                                                                    str3 = "incrUpdate fail! patch ret=";
                                                                    str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                                    str6 = "decouple incrUpdate fail! patch ret=";
                                                                    str17 = str7;
                                                                    StringBuilder sb42222 = new StringBuilder();
                                                                    str8 = str;
                                                                    sb42222.append("installLocalTbsCoreExInThread exception:");
                                                                    sb42222.append(Log.getStackTraceString(e));
                                                                    TbsLog.i("TbsInstaller", sb42222.toString());
                                                                    e.printStackTrace();
                                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                                    TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                                    i.unlock();
                                                                    c();
                                                                    if (i10 != 5) {
                                                                    }
                                                                } catch (Throwable th13) {
                                                                    th = th13;
                                                                    i2 = i8;
                                                                    str3 = "incrUpdate fail! patch ret=";
                                                                    str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                                    str2 = str14;
                                                                    bundle2 = bundle4;
                                                                    str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                                    str6 = "decouple incrUpdate fail! patch ret=";
                                                                    i.unlock();
                                                                    c();
                                                                    String str18222222 = str3;
                                                                    if (i10 != 5) {
                                                                    }
                                                                }
                                                            } else {
                                                                bundle4 = bundle2;
                                                            }
                                                            bundle2 = bundle4;
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            str3 = "incrUpdate fail! patch ret=";
                                                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                            str7 = str17;
                                                            str = str8;
                                                            str2 = str14;
                                                            bundle3 = bundle2;
                                                            i3 = 2;
                                                            str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                            str6 = "decouple incrUpdate fail! patch ret=";
                                                            str17 = str7;
                                                            StringBuilder sb422222 = new StringBuilder();
                                                            str8 = str;
                                                            sb422222.append("installLocalTbsCoreExInThread exception:");
                                                            sb422222.append(Log.getStackTraceString(e));
                                                            TbsLog.i("TbsInstaller", sb422222.toString());
                                                            e.printStackTrace();
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                            TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                            i.unlock();
                                                            c();
                                                            if (i10 != 5) {
                                                            }
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            str3 = "incrUpdate fail! patch ret=";
                                                            str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                            str2 = str14;
                                                            i2 = 2;
                                                            str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                            str6 = "decouple incrUpdate fail! patch ret=";
                                                            i.unlock();
                                                            c();
                                                            String str182222222 = str3;
                                                            if (i10 != 5) {
                                                            }
                                                        }
                                                    }
                                                    lock.unlock();
                                                    c();
                                                    if (i10 != 5) {
                                                        f(context, i8);
                                                        return;
                                                    }
                                                    if (i8 == 0) {
                                                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                        m.a(context).a("incrupdate_retry_num", 0);
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                        m.a(context).c(0, -1);
                                                        m.a(context).c(1);
                                                        String string7 = bundle2.getString("apk_path");
                                                        if (com.tencent.smtt.utils.s.b(context)) {
                                                            int i15 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                                            int i16 = bundle2.getInt("tbs_core_ver");
                                                            TbsLog.i("TbsInstaller", str8 + i16 + str17 + i15);
                                                            if (i16 == i15) {
                                                                TbsLog.i(TbsDownloader.LOGTAG, "PATCH_SUCCESS backup");
                                                                file3 = new File(string7);
                                                            }
                                                            b(context, string7, bundle2.getInt("tbs_core_ver"));
                                                            if (TbsDownloader.a(context)) {
                                                                m.a(context).c(-1);
                                                            }
                                                        } else {
                                                            file3 = new File(string7);
                                                        }
                                                        l.a(file3, context);
                                                        b(context, string7, bundle2.getInt("tbs_core_ver"));
                                                        if (TbsDownloader.a(context)) {
                                                        }
                                                    } else if (i8 == 2) {
                                                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                                    } else {
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str14, true);
                                                        TbsDownloadConfig.getInstance(context).commit();
                                                        if (TbsDownloader.a(context)) {
                                                            tbsLogReport3 = TbsLogReport.getInstance(context);
                                                            str15 = "decouple incrUpdate fail! patch ret=" + i8;
                                                            i9 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                        } else {
                                                            tbsLogReport3 = TbsLogReport.getInstance(context);
                                                            str15 = "incrUpdate fail! patch ret=" + i8;
                                                            i9 = 217;
                                                        }
                                                        tbsLogReport3.setInstallErrorCode(i9, str15);
                                                    }
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                str3 = "incrUpdate fail! patch ret=";
                                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                str7 = str17;
                                                str = str16;
                                                i3 = 2;
                                                bundle3 = null;
                                                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                str6 = "decouple incrUpdate fail! patch ret=";
                                                str17 = str7;
                                                StringBuilder sb4222222 = new StringBuilder();
                                                str8 = str;
                                                sb4222222.append("installLocalTbsCoreExInThread exception:");
                                                sb4222222.append(Log.getStackTraceString(e));
                                                TbsLog.i("TbsInstaller", sb4222222.toString());
                                                e.printStackTrace();
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                i.unlock();
                                                c();
                                                if (i10 != 5) {
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                                str3 = "incrUpdate fail! patch ret=";
                                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                                bundle2 = null;
                                                i2 = 2;
                                                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                                                str6 = "decouple incrUpdate fail! patch ret=";
                                                i.unlock();
                                                c();
                                                String str1822222222 = str3;
                                                if (i10 != 5) {
                                                }
                                            }
                                        }
                                        str14 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                        i8 = 2;
                                        bundle2 = null;
                                        lock.unlock();
                                        c();
                                        if (i10 != 5) {
                                        }
                                    }
                                } catch (Throwable th16) {
                                    th = th16;
                                    str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                    str8 = "PATCH_SUCCESS tbsCorVer is ";
                                }
                            } catch (Exception e12) {
                                e = e12;
                                str = "PATCH_SUCCESS tbsCorVer is ";
                                str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                                str3 = "incrUpdate fail! patch ret=";
                                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                                str7 = str17;
                            }
                        }
                        str = "PATCH_SUCCESS tbsCorVer is ";
                    } catch (Exception e13) {
                        e = e13;
                        str = "PATCH_SUCCESS tbsCorVer is ";
                        str3 = "incrUpdate fail! patch ret=";
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str7 = str17;
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                    } catch (Throwable th17) {
                        th = th17;
                        str8 = "PATCH_SUCCESS tbsCorVer is ";
                        str3 = "incrUpdate fail! patch ret=";
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                    }
                    try {
                        QbSdk.setTBSInstallingStatus(false);
                        lock.unlock();
                        c();
                        if (i10 == 5) {
                            f(context, 2);
                            return;
                        }
                        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                        QbSdk.setTBSInstallingStatus(false);
                    } catch (Exception e14) {
                        e = e14;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str3 = "incrUpdate fail! patch ret=";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        i3 = 2;
                        bundle3 = null;
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        str7 = str17;
                        str17 = str7;
                        StringBuilder sb42222222 = new StringBuilder();
                        str8 = str;
                        sb42222222.append("installLocalTbsCoreExInThread exception:");
                        sb42222222.append(Log.getStackTraceString(e));
                        TbsLog.i("TbsInstaller", sb42222222.toString());
                        e.printStackTrace();
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                        TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                        i.unlock();
                        c();
                        if (i10 != 5) {
                        }
                    } catch (Throwable th18) {
                        th = th18;
                        str8 = str;
                        str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                        str17 = str17;
                        str3 = "incrUpdate fail! patch ret=";
                        str6 = "decouple incrUpdate fail! patch ret=";
                        str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                        i2 = 2;
                        str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                        bundle2 = null;
                        i.unlock();
                        c();
                        String str18222222222 = str3;
                        if (i10 != 5) {
                        }
                    }
                }
            } catch (Exception e15) {
                e = e15;
                str = "PATCH_SUCCESS tbsCorVer is ";
                str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                str3 = "incrUpdate fail! patch ret=";
                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                str7 = str17;
                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                str6 = "decouple incrUpdate fail! patch ret=";
            } catch (Throwable th19) {
                th = th19;
                str = "PATCH_SUCCESS tbsCorVer is ";
                str2 = TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD;
                str3 = "incrUpdate fail! patch ret=";
                str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
                str5 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
                str6 = "decouple incrUpdate fail! patch ret=";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Context context, boolean z) {
        String str;
        if (QbSdk.b) {
            return;
        }
        if (Build.VERSION.SDK_INT < 8) {
            TbsLog.e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
            return;
        }
        TbsLog.i("TbsInstaller", "installTbsCoreIfNeeded", "#1# check local x5core prepared to install");
        if (TbsShareManager.isThirdPartyApp(context) && m.a(context).b("remove_old_core") == 1 && z) {
            try {
                FileUtil.b(a().p(context));
                TbsLog.i("TbsInstaller", "installTbsCoreIfNeeded", "thirdAPP success--> delete old core_share Directory");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            m.a(context).a("remove_old_core", 0);
        }
        if (u(context)) {
            TbsLog.i("TbsInstaller", "installTbsCoreIfNeeded", "#2# try to install tbs core from tmp dir");
            if (a(context, "core_unzip_tmp") && d(context, z)) {
                str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip !!";
            } else if (!a(context, "tpatch_tmp") || !c(context, z)) {
                TbsLog.i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                return;
            } else {
                str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch !!";
            }
            TbsLog.i("TbsInstaller", str, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(Context context, int i2) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i2);
        TbsLog.i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context c2 = c(context, i2);
        if (c2 == null) {
            TbsLog.i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
            return false;
        }
        Object[] objArr = {c2, context, Integer.valueOf(i2)};
        Message message = new Message();
        message.what = 2;
        message.obj = objArr;
        m.sendMessage(message);
        return true;
    }

    @Deprecated
    public Context c(Context context, int i2) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        int i2 = this.d;
        if (i2 <= 0) {
            TbsLog.i("TbsInstaller", "releaseTbsInstallingFileLock currentTbsFileLockStackCount=" + this.d + "call stack:" + Log.getStackTraceString(new Throwable()));
        } else if (i2 > 1) {
            TbsLog.i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
            this.d--;
        } else {
            if (i2 == 1) {
                TbsLog.i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
                FileUtil.a(this.e, this.f);
                this.d = 0;
            }
        }
    }

    public void c(Context context) {
        TbsLog.i("TbsInstaller", "setTmpFolderCoreToRead call #02");
        e(context, true);
        m.a(context).c(g(context), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d(Context context, int i2) {
        return a(e(context, i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Context context) {
        File file = new File(p(context), "tbs.conf");
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        Properties properties = new Properties();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                boolean booleanValue = Boolean.valueOf(properties.getProperty("tbs_local_installation", "false")).booleanValue();
                if (booleanValue) {
                    try {
                        if (System.currentTimeMillis() - file.lastModified() > 259200000) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = booleanValue;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            th.printStackTrace();
                            return z;
                        } finally {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                TbsLog.i("TbsInstaller", "TBS_LOCAL_INSTALLATION is:" + booleanValue + " expired=" + z);
                boolean z2 = booleanValue & (!z);
                try {
                    bufferedInputStream2.close();
                    return z2;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File e(Context context, int i2) {
        return a(context, i2, true);
    }

    public void e(Context context) {
        BufferedInputStream bufferedInputStream;
        try {
            File file = new File(p(context), "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream);
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        properties.setProperty("tbs_local_installation", "false");
                        properties.store(bufferedOutputStream2, (String) null);
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable unused2) {
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (bufferedInputStream == null) {
                            return;
                        }
                        bufferedInputStream.close();
                    }
                } catch (Throwable unused4) {
                }
            } catch (Throwable unused5) {
                bufferedInputStream = null;
            }
            bufferedInputStream.close();
        } catch (Throwable unused6) {
        }
    }

    public void f(Context context) {
        FileLock fileLock = k;
        if (fileLock != null) {
            FileUtil.a(context, fileLock);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g(Context context) {
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(o(context), "tbs.conf");
            if (file.exists()) {
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused) {
                        }
                        return 0;
                    }
                    int parseInt = Integer.parseInt(property);
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused2) {
                    }
                    return parseInt;
                } catch (Exception unused3) {
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    throw th;
                }
            }
            return 0;
        } catch (Exception unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(Context context) {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(p(context), "tbs.conf");
                if (file.exists()) {
                    TbsLog.i("TbsInstaller", "getTbsCoreInstalledVerInNolock tbsPropFile is " + file.getAbsolutePath());
                    Properties properties = new Properties();
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                    try {
                        properties.load(bufferedInputStream2);
                        bufferedInputStream2.close();
                        String property = properties.getProperty("tbs_core_version");
                        if (property == null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e) {
                                TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e.toString());
                            }
                            return 0;
                        }
                        int parseInt = Integer.parseInt(property);
                        if (n == 0) {
                            n = parseInt;
                        }
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e2) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                        }
                        return parseInt;
                    } catch (Exception e3) {
                        e = e3;
                        bufferedInputStream = bufferedInputStream2;
                        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e4.toString());
                            }
                        }
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e5.toString());
                            }
                        }
                        throw th;
                    }
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(Context context) {
        int i2 = n;
        return i2 != 0 ? i2 : h(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Context context) {
        if (n != 0) {
            return;
        }
        n = h(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k(Context context) {
        return new File(p(context), "tbs.conf").exists();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l(Context context) {
        if (!s(context)) {
            return -1;
        }
        ReentrantLock reentrantLock = h;
        boolean tryLock = reentrantLock.tryLock();
        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + tryLock);
        if (!tryLock) {
            c();
            return 0;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(p(context), "tbs.conf");
                if (!file.exists()) {
                    try {
                        if (reentrantLock.isHeldByCurrentThread()) {
                            reentrantLock.unlock();
                        }
                    } catch (Throwable th) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th);
                    }
                    c();
                    return 0;
                }
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e.toString());
                        }
                        try {
                            ReentrantLock reentrantLock2 = h;
                            if (reentrantLock2.isHeldByCurrentThread()) {
                                reentrantLock2.unlock();
                            }
                        } catch (Throwable th2) {
                            TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                        }
                        c();
                        return 0;
                    }
                    ThreadLocal<Integer> threadLocal = l;
                    threadLocal.set(Integer.valueOf(Integer.parseInt(property)));
                    int intValue = threadLocal.get().intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                    }
                    try {
                        ReentrantLock reentrantLock3 = h;
                        if (reentrantLock3.isHeldByCurrentThread()) {
                            reentrantLock3.unlock();
                        }
                    } catch (Throwable th3) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                    }
                    c();
                    return intValue;
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                    TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e4.toString());
                        }
                    }
                    try {
                        ReentrantLock reentrantLock4 = h;
                        if (reentrantLock4.isHeldByCurrentThread()) {
                            reentrantLock4.unlock();
                        }
                    } catch (Throwable th4) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th4);
                    }
                    c();
                    return 0;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            TbsLog.i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e5.toString());
                        }
                    }
                    try {
                        ReentrantLock reentrantLock5 = h;
                        if (reentrantLock5.isHeldByCurrentThread()) {
                            reentrantLock5.unlock();
                        }
                    } catch (Throwable th6) {
                        TbsLog.e("TbsInstaller", "TbsRenameLock.unlock exception: " + th6);
                    }
                    c();
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public boolean m(Context context) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        m.a(context).a(0);
        m.a(context).b(0);
        m.a(context).d(0);
        m.a(context).a("incrupdate_retry_num", 0);
        if (TbsDownloader.a(context)) {
            return;
        }
        m.a(context).c(0, -1);
        m.a(context).a("");
        m.a(context).a("copy_retry_num", 0);
        m.a(context).c(-1);
        m.a(context).a(0, -1);
        FileUtil.a(e(context, 0), true);
        FileUtil.a(e(context, 1), true);
    }

    File o(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File p(Context context) {
        return a((Context) null, context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File q(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean s(Context context) {
        if (this.d > 0) {
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.d++;
            return true;
        }
        FileOutputStream b2 = FileUtil.b(context, true, "tbslock.txt");
        this.f = b2;
        if (b2 == null) {
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
            return false;
        }
        FileLock a2 = FileUtil.a(context, b2);
        this.e = a2;
        if (a2 == null) {
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
            return false;
        }
        TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
        this.d++;
        return true;
    }
}