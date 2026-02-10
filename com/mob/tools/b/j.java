package com.mob.tools.b;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0112r;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

public class j {
    static volatile IBinder a = null;
    private static int b = 0;
    private static volatile int c = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:14:0x004d, B:16:0x0051, B:17:0x0055, B:7:0x0025, B:9:0x003d, B:11:0x0043, B:12:0x0048), top: B:37:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:14:0x004d, B:16:0x0051, B:17:0x0055, B:7:0x0025, B:9:0x003d, B:11:0x0043, B:12:0x0048), top: B:37:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set<String> a(Context context, int i) {
        Set<String> a2;
        HandlerThread handlerThread = new HandlerThread(z.a + "XPL-1");
        handlerThread.start();
        Set<String> set = null;
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (i == 1) {
            a2 = a(context, true, handlerThread);
        } else {
            if (i == 4 && !C0112r.b("005_ce4eDchfccf").equalsIgnoreCase(c.a(context).d().m()) && a()) {
                a2 = a(context, handlerThread);
            }
            if (Build.VERSION.SDK_INT < 18) {
                handlerThread.quitSafely();
            } else {
                handlerThread.quit();
            }
            return set;
        }
        set = a2;
        if (Build.VERSION.SDK_INT < 18) {
        }
        return set;
    }

    public static Set<String> a(Context context, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0112r.b("002Dch d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, "err" + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                a(context, C0112r.b("007icb:dg.c.di>e"), new String[]{C0112r.b("004fXchehUh"), "packages"}, file2, file3, file4, handlerThread);
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String b2 = C0112r.b("008icb7dgJcYdiOej");
                                for (String readLine = bufferedReader2.readLine(); readLine != null; readLine = bufferedReader2.readLine()) {
                                    String trim = readLine.trim();
                                    if (trim.length() > b2.length() && trim.substring(0, b2.length()).equalsIgnoreCase(b2)) {
                                        String trim2 = trim.substring(b2.length()).trim();
                                        if (!TextUtils.isEmpty(trim2)) {
                                            hashSet.add(trim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                v.a(bufferedReader, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    public static Set<String> a(Context context, boolean z, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0112r.b("002'ch:d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, "err" + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z) {
                    a(context, C0112r.b("007icbAdg_c7di@e"), new String[]{C0112r.b("016Qcdcf4e>cidbgjLcbhWchccchBhPchPe eh"), "-a", C0112r.b("026cdDcbcicjchcbckch$dhedhAckGcbhJchcjEd(ckgbecdddf"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    a(context, C0112r.b("007icbXdg_cDdi2e"), new String[]{C0112r.b("016$cdcfFe%cidbgj[cbh_chccch7h=chBe%eh"), "-a", C0112r.b("026cd5cbcicjchcbckchJdhedh5ckPcbhOchcjSd@ckgbecdddf"), "-c", C0112r.b("032cd4cbcicjchcbckch;dhedhOck0bche>dicjcidbckedecdjdfdcejfhfi"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String b2 = C0112r.b("012icb(dg>c)diFeJdf:c)ceWe1hh");
                                for (String readLine = bufferedReader2.readLine(); readLine != null; readLine = bufferedReader2.readLine()) {
                                    String trim = readLine.trim();
                                    if (trim.length() > b2.length() && trim.substring(0, b2.length()).equalsIgnoreCase(b2)) {
                                        String trim2 = trim.substring(b2.length()).trim();
                                        if (!TextUtils.isEmpty(trim2)) {
                                            hashSet.add(trim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                v.a(bufferedReader, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    private static int a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object a2;
        FileOutputStream fileOutputStream3 = null;
        try {
            IBinder iBinder = (IBinder) com.mob.tools.a.d.a(context).a(C0112r.b("025cdXcbcicjchcbckcjehckdk.e,ciccch_beTgb)cdc+diRe ci"), (Object) null, C0112r.b("0101diMeh@dkDeCciccch[be"), new Class[]{String.class}, new Object[]{str}, (Object[]) null);
            if (iBinder == null || (a2 = com.mob.tools.a.d.a(context).a(C0112r.b("024cd5cbcicjchcbckcjehckdkIgeff^dc6cff2ee$cb3dg"))) == null) {
                v.a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream4 = new FileOutputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream2 = new FileOutputStream(file3);
                    try {
                        com.mob.tools.a.d.a(context).a(IBinder.class, iBinder, C0112r.b("0126ehFgeff'dccjceceAcd]cb"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(C0112r.b("024cdHcbcicjchcbckcjehckdk9geffBdcHcffGeeZcb7dg")), ResultReceiver.class}, new Object[]{fileOutputStream4.getFD(), fileOutputStream.getFD(), fileOutputStream2.getFD(), strArr, a2, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Object[]) null);
                        v.a(fileOutputStream4, fileOutputStream, fileOutputStream2);
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream3 = fileOutputStream4;
                        v.a(fileOutputStream3, fileOutputStream, fileOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
    }

    public static Object a(Context context, String str, int i) throws Throwable {
        return a(context, str, i, c(), a(context));
    }

    private static Object a(Context context, String str, int i, int i2, int i3) throws Throwable {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        if (a == null) {
            a = (IBinder) com.mob.tools.a.d.a(context).a(C0112r.b("025cd5cbcicjchcbckcjehckdk,e.ciccchRbe;gbKcdcZdiRe8ci"), (Object) null, C0112r.b("010KdiWeh[dk?e@ciccchAbe"), new Class[]{String.class}, new Object[]{C0112r.b("007icb5dg>cAdi0e")}, (Object[]) null);
        }
        if (a != null) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C0112r.b("034cd6cbcicjchcbck]bVcj]dhedh?ck7i@ceckddfk>cb6dg]c)di*e4gbAcdcFdi3e+ci"));
                obtain.writeString(str);
                obtain.writeInt(i);
                obtain.writeInt(i2);
                a.transact(i3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readTypedObject(b());
            } finally {
                obtain2.recycle();
                obtain.recycle();
                com.mob.tools.a.d.a(context).b(context);
            }
        }
        return null;
    }

    private static Parcelable.Creator<?> b() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C0112r.b("030cdKcbcicjchcbckSbLcjQdhedhEck2iIceckfkTcbFdg%cOdiLeQdd>dJdecj")), C0112r.b("007Idcfifhecebfgfi"));
    }

    private static int a(Context context) throws Throwable {
        int i = b;
        if (i != 0) {
            return i;
        }
        String b2 = C0112r.b("034cd=cbcicjchcbckMb2cjSdhedhUck'i1ceckddfkRcbMdg(c4di3eKgb9cdc]di[eSci");
        String b3 = C0112r.b("004:dkTh3cfee");
        int intValue = ((Integer) com.mob.tools.a.d.a(context).a(b2 + "$" + b3, C0112r.b("026;ebfiecdfdkecdcebddfgdfcgdi(eh'fkCcb3dg<c1di$e8dd0d)decj"), null, 0)).intValue();
        b = intValue;
        return intValue;
    }

    private static int c() {
        if (c != Integer.MIN_VALUE) {
            return c;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                int intValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C0112r.b("021cdBcbcicjchcbckcjehckdjehAe9ciej0cd:cb;fe")), C0112r.b("009Ndi%eh*djehMeZciddcb"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
                c = intValue;
                return intValue;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return 0;
    }

    public static boolean a() {
        try {
            if (C0112r.b("006g2cf4cNef_eHch").equalsIgnoreCase(DH.SyncMtd.getManufacturer())) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final int[] iArr = new int[1];
                DH.requester(MobSDK.getContext()).getHmOsDetailedVer().request(new DH.DHResponder() { // from class: com.mob.tools.b.j.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        String hmOsDetailedVer = dHResponse.getHmOsDetailedVer();
                        if (hmOsDetailedVer == null) {
                            hmOsDetailedVer = "";
                        }
                        iArr[0] = "3.0.0.200".compareTo(hmOsDetailedVer);
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
                return iArr[0] > 0;
            }
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }
}