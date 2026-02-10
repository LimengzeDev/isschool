package com.mob.commons;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import com.mob.MobSDK;
import com.mob.tools.MDP;
import com.mob.tools.MobLog;
import com.mob.tools.log.NLog;
import com.mob.tools.network.NetCommunicator;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.FileUtils;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.SQLiteHelper;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class c {
    private static c a;
    private static volatile SQLiteHelper.SingleTableDB b;

    public static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            if (a == null) {
                a = new c();
            }
            cVar = a;
        }
        return cVar;
    }

    private c() {
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), m.a, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), m.a, true);
            }
            String absolutePath = dataCacheFile.getAbsolutePath();
            b = SQLiteHelper.getDatabase(absolutePath, C0112r.b("008OekBchcSejKeci") + "_1");
            b.addField(C0112r.b("004h:chceOe"), C0112r.b("004heTdh<h"), true);
            b.addField(C0112r.b("004?cb2chc"), C0112r.b("004heNdh]h"), true);
            b a2 = b.a();
            if (a2 != null) {
                com.mob.commons.a.l.a().a(0L, 180, a2);
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    public void a(long j, HashMap<String, Object> hashMap) {
        boolean a2 = com.mob.commons.b.a();
        NLog mobLog = MobLog.getInstance();
        mobLog.d("DH PD: " + hashMap.get(C0112r.b("004h)dbMie")) + ", to: " + a2, new Object[0]);
        if (a2) {
            z.d.execute(a.b(j, hashMap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a implements Runnable {
        private static final a[] a = new a[3];
        private long b;
        private HashMap<String, Object> c;

        private a(long j, HashMap<String, Object> hashMap) {
            this.b = j;
            this.c = hashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(long j, HashMap<String, Object> hashMap) {
            a[] aVarArr = a;
            synchronized (aVarArr) {
                for (int i = 0; i < 3; i++) {
                    a aVar = aVarArr[i];
                    if (aVar != null) {
                        aVar.b = j;
                        HashMap<String, Object> hashMap2 = aVar.c;
                        if (hashMap2 != null) {
                            hashMap2.clear();
                        }
                        aVar.c = hashMap;
                        aVarArr[i] = null;
                        return aVar;
                    }
                }
                return new a(j, hashMap);
            }
        }

        private void a() {
            try {
                a[] aVarArr = a;
                synchronized (aVarArr) {
                    for (int i = 0; i < 3; i++) {
                        if (aVarArr[i] == null) {
                            this.b = 0L;
                            HashMap<String, Object> hashMap = this.c;
                            if (hashMap != null) {
                                hashMap.clear();
                            }
                            this.c = null;
                            aVarArr[i] = this;
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p.a(p.a(p.b), new o() { // from class: com.mob.commons.c.a.1
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        DH.requester(MobSDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.commons.c.a.1.1
                            @Override // com.mob.tools.utils.DH.DHResponder
                            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                b a2;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(C0112r.b("004h)chceXe"), String.valueOf(a.this.b));
                                if (a.this.c != null) {
                                    a.this.c.put(C0112r.b("006ciiZdg2eOdb"), u.a());
                                    a.this.c.put(C0112r.b("006ciiiBdgdi"), DH.SyncMtd.getPackageName());
                                    a.this.c.put(C0112r.b("006cii7cc?e;ci"), DH.SyncMtd.getAppVersionName());
                                    long longValue = ((Long) com.mob.commons.b.a(C0112r.b("010Jeh@hYci@cheUdidbddcb"), 0L)).longValue();
                                    if (longValue != 0) {
                                        a.this.c.put(C0112r.b("010Beh-hWci'cheBdidbddcb"), Long.valueOf(longValue));
                                    }
                                }
                                contentValues.put(C0112r.b("004CcbGchc"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(DH.SyncMtd.getManufacturer()), HashonHelper.fromHashMap(a.this.c).getBytes("utf-8")), 2));
                                SQLiteHelper.insert(c.b, contentValues);
                                long longValue2 = ((Long) com.mob.commons.b.a(C0112r.b("004Icb0e5cfJi"), 2L)).longValue();
                                if (C0112r.b("004d:cj$de").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    longValue2 = 120;
                                }
                                if (!com.mob.commons.b.c() || (a2 = b.a()) == null) {
                                    return;
                                }
                                if (longValue2 <= 0) {
                                    a2.run();
                                } else if (com.mob.commons.a.l.a().a(longValue2, a2)) {
                                } else {
                                    a2.c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b implements Runnable {
        private static final b[] b;
        public boolean a = false;

        static /* synthetic */ b a() {
            return b();
        }

        static {
            b = r0;
            b[] bVarArr = {new b()};
        }

        private static b b() {
            b[] bVarArr = b;
            synchronized (bVarArr) {
                b bVar = bVarArr[0];
                if (bVar != null) {
                    bVarArr[0] = null;
                    if (bVar.a) {
                        bVar.a = false;
                    }
                    return bVar;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            b[] bVarArr = b;
            synchronized (bVarArr) {
                if (bVarArr[0] == null) {
                    bVarArr[0] = this;
                }
            }
            this.a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            DH.requester(MobSDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtType().request(new DH.DHResponder() { // from class: com.mob.commons.c.b.1
                /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
                    com.mob.commons.a.l.a().d();
                 */
                @Override // com.mob.tools.utils.DH.DHResponder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        String[][] strArr = new String[50];
                        int a = b.this.a(strArr);
                        while (true) {
                            if (a <= 0) {
                                break;
                            }
                            SparseArray a2 = b.this.a(strArr, a, dHResponse);
                            if (a2.size() == 0 && b.this.a) {
                                break;
                            }
                            if (a2.size() > 0) {
                                b.this.a(a2);
                            }
                            if (a < 50) {
                                break;
                            }
                            a = b.this.a(strArr);
                        }
                    } finally {
                        b.this.c();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(String[][] strArr) {
            Cursor cursor = null;
            int i = 0;
            try {
                cursor = SQLiteHelper.query(c.b, new String[]{C0112r.b("004h[chceUe"), C0112r.b("004=cb6chc")}, null, null, "time desc");
                if (cursor == null) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 0;
                } else if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return 0;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i2 = 0;
                    do {
                        try {
                            String[] strArr2 = new String[2];
                            strArr2[0] = cursor.getString(0);
                            strArr2[1] = cursor.getString(1);
                            long j = -1;
                            try {
                                j = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                            }
                            if (j <= currentTimeMillis) {
                                strArr[i2] = strArr2;
                                i2++;
                            }
                            if (i2 >= strArr.length) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            i = i2;
                            try {
                                MobLog.getInstance().w(th);
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return i;
                            } catch (Throwable th2) {
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } while (cursor.moveToNext());
                    if (cursor != null) {
                        try {
                            cursor.close();
                            return i2;
                        } catch (Throwable unused6) {
                            return i2;
                        }
                    }
                    return i2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append('\'');
                    sb.append(sparseArray.valueAt(i));
                    sb.append('\'');
                }
                SQLiteHelper.SingleTableDB singleTableDB = c.b;
                return SQLiteHelper.delete(singleTableDB, "time in (" + sb.toString() + ")", null);
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseArray<String> a(String[][] strArr, int i, DH.DHResponse dHResponse) {
            HashMap<String, Object> hashMap;
            ArrayList arrayList;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                hashMap = new HashMap<>();
                hashMap.put(C0112r.b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                hashMap.put(C0112r.b("006,cb]e(ccch6be"), dHResponse.getDeviceKey());
                hashMap.put(C0112r.b("005Ececjcb-ef"), DH.SyncMtd.getModel());
                hashMap.put(C0112r.b("004Lcbcfchcb"), e.a((MobProduct) null));
                hashMap.put(C0112r.b("011deh$efcjcidgUhMdb<ie"), dHResponse.getDetailNetworkTypeForStatic());
                hashMap.put(C0112r.b("015.cbAchcZdf=eh)efcjcidgebdb]ie"), Integer.valueOf(dHResponse.getDataNtType()));
                arrayList = new ArrayList();
                byte[] rawMD5 = Data.rawMD5(DH.SyncMtd.getManufacturer());
                for (int i2 = 0; i2 < i; i2++) {
                    String[] strArr2 = strArr[i2];
                    HashMap fromJson = HashonHelper.fromJson(new String(Data.AES128Decode(rawMD5, Base64.decode(strArr2[1], 2)), "utf-8").trim());
                    sparseArray.put(i2, strArr2[0]);
                    arrayList.add(fromJson);
                }
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            hashMap.put(C0112r.b("005'cb:chcXeh"), arrayList);
            hashMap.put(C0112r.b("005hTcjdgVed"), ac.a().b());
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put(C0112r.b("013Zdjeh]e]cigjddcbNedh9ch_hGdb"), aa.c());
            hashMap2.put(C0112r.b("004Ocecjchcb"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ai());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            NetCommunicator netCommunicator = new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut);
            if (!"200".equals(String.valueOf(HashonHelper.fromJson((String) netCommunicator.requestWithoutEncode(false, hashMap2, hashMap, i.a().a("gclg") + "/v6/gcl", false)).get(C0112r.b("006>eh>hch-cfeh"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    public static void a(Object... objArr) {
        try {
            h.a().a(13);
            ResHelper.deleteFileAndFolder(b(objArr));
        } catch (Throwable th) {
            h.a().a(4, th);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:41:0x00fb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private static java.io.File b(java.lang.Object... r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.c.b(java.lang.Object[]):java.io.File");
    }

    public static void a(final ArrayList<HashMap<String, Object>> arrayList, final com.mob.tools.utils.e<Void> eVar) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            DH.requester(MobSDK.getContext()).getDeviceKey().getMIUIVersion().getAdvertisingID().request(new DH.DHResponder() { // from class: com.mob.commons.c.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        File file = new File(MobSDK.getContext().getFilesDir(), C0112r.b("0035ehee$f"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            HashMap hashMap = (HashMap) it.next();
                            Boolean bool = (Boolean) hashMap.get(C0112r.b("002cTeh"));
                            boolean booleanValue = bool != null ? bool.booleanValue() : false;
                            String str = (String) hashMap.get(C0112r.b("002(deCf"));
                            String str2 = (String) hashMap.get("m");
                            String str3 = (String) hashMap.get("args");
                            Object obj = hashMap.get(C0112r.b("002Hchcb"));
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                String a2 = e.a((MobProduct) null);
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put(C0112r.b("004[cbcfchcb"), a2);
                                hashMap2.put(C0112r.b("005hOcjdg*ed"), ac.a().b());
                                hashMap2.put(C0112r.b("004Ucecjchcb"), com.mob.tools.b.c.a(MobSDK.getContext()).d().ah());
                                hashMap2.put(C0112r.b("010Yehcbdgfj8e%ciehchcjPd"), Integer.valueOf(MobSDK.SDK_VERSION_CODE));
                                hashMap2.put(C0112r.b("006ciiDdg_eUdb"), u.a());
                                hashMap2.put(C0112r.b("009ciiQdkOeb8ciSeh"), MobSDK.getAppSecret());
                                hashMap2.put(C0112r.b("006Kcbcjce7cXchId"), MobSDK.getDomain().getDomain());
                                hashMap2.put(C0112r.b("010Jdecjci!beFejVhhi?eh"), Boolean.valueOf(MobSDK.checkForceHttps()));
                                hashMap2.put(C0112r.b("009!decjciYbe dd;i.ccgg"), Boolean.valueOf(MobSDK.checkV6()));
                                hashMap2.put(C0112r.b("004ebe4dh"), Long.valueOf(((Long) com.mob.commons.b.a(C0112r.b("004ebe6dh"), 5L)).longValue()));
                                hashMap2.put(C0112r.b("002b2cb"), (String) com.mob.commons.b.a(C0112r.b("002b1cb"), C0112r.b("006Tgdgdgegegege")));
                                hashMap2.put("usridt", aa.e());
                                hashMap2.put(C0112r.b("002Mchcb"), obj);
                                if (!TextUtils.isEmpty(str3)) {
                                    hashMap2.put("args", HashonHelper.fromJson(str3));
                                }
                                hashMap2.put(C0112r.b("008Ucb*e5ccchQbe]ddcb"), dHResponse.getDeviceKey());
                                hashMap2.put("imei", null);
                                hashMap2.put("imsi", null);
                                hashMap2.put("sno", null);
                                hashMap2.put("ssno", null);
                                hashMap2.put("miui", dHResponse.getMIUIVersion());
                                hashMap2.put(C0112r.b("005<cecjcbAef"), DH.SyncMtd.getModel());
                                hashMap2.put(C0112r.b("007%de_cbhJcjcidb"), DH.SyncMtd.getManufacturer());
                                hashMap2.put(C0112r.b("005@eeci=cd_cb"), DH.SyncMtd.getBrand());
                                hashMap2.put(C0112r.b("005c$cbehchcb"), dHResponse.getAdvertisingID());
                                hashMap2.put(C0112r.b("006cii(cc@eKci"), DH.SyncMtd.getAppVersionName());
                                hashMap2.put("appVerCode", Integer.valueOf(DH.SyncMtd.getAppVersion()));
                                hashMap2.put(C0112r.b("011icb1dgPc]diGeTdf$cZceNe"), DH.SyncMtd.getPackageName());
                                hashMap2.put(C0112r.b("005]eeehehchcb"), null);
                                hashMap2.put("osint", Integer.valueOf(DH.SyncMtd.getOSVersionInt()));
                                hashMap2.put("osname", DH.SyncMtd.getOSVersionName());
                                hashMap2.put("mdpName", MDP.class.getName());
                                String fromHashMap = HashonHelper.fromHashMap(hashMap2);
                                String checkHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                if (!TextUtils.isEmpty(str2)) {
                                    File file2 = new File(file, str2);
                                    if (booleanValue) {
                                        arrayList2.add(file2.getAbsolutePath());
                                    }
                                    c.b(String.valueOf(obj), file2, booleanValue, checkHttpRequestUrl, str2, fromHashMap);
                                }
                            }
                        }
                        FileUtils.deleteFilesInDirWithFilter(file, new FileFilter() { // from class: com.mob.commons.c.1.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file3) {
                                return !arrayList2.contains(file3.getAbsolutePath());
                            }
                        });
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        } else {
            eVar.a(null);
        }
    }

    public static String a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            String f = x.f();
            if (iArr[i] < f.length()) {
                sb.append((char) (f.charAt(iArr[i]) - 2));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final String str, final File file, final boolean z, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: com.mob.commons.c.2
            @Override // java.lang.Runnable
            public void run() {
                FileOutputStream fileOutputStream;
                int i = 7;
                int i2 = 13;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (c.b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    return;
                                }
                                file.delete();
                                return;
                            }
                            if (file.exists()) {
                                file.delete();
                            }
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                        networkTimeOut.readTimout = 60000;
                                        networkTimeOut.connectionTimeout = 15000;
                                        new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                        v.a(fileOutputStream);
                                        if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                            if (c.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                return;
                                            }
                                            file.delete();
                                            return;
                                        } else if (file.exists()) {
                                            file.delete();
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        v.a(fileOutputStream);
                                        if (file.length() > 0 && TextUtils.equals(str3, Data.MD5(file))) {
                                            if (!c.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                file.delete();
                                            }
                                        } else {
                                            if (file.exists()) {
                                                file.delete();
                                            }
                                            i = 6;
                                        }
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            i2 = i;
                                            th = th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i2 = 7;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = 5;
                        }
                    } else {
                        if (file.exists()) {
                            file.delete();
                        }
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                try {
                                    NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
                                    networkTimeOut2.readTimout = 60000;
                                    networkTimeOut2.connectionTimeout = 15000;
                                    new NetworkHelper().download(str2, byteArrayOutputStream2, networkTimeOut2);
                                    v.a(byteArrayOutputStream2);
                                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                    if (byteArray.length <= 0 || !TextUtils.equals(str3, Data.MD5(byteArray))) {
                                        return;
                                    }
                                    try {
                                        c.b(str, 9, null, byteArray, str4);
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i2 = 9;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    v.a(byteArrayOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i2 = 8;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
                g.a().a(5, i2, th, str);
                MobLog.getInstance().d(th);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, int i, String str2, byte[] bArr, String str3) {
        Method[] methods;
        try {
            Method method = null;
            boolean z = false;
            for (Method method2 : com.mob.tools.c.a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i2];
                        if (annotation != null && annotation.annotationType() == com.mob.tools.c.b.class) {
                            method = method2;
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                com.mob.commons.cc.a.a(MobSDK.getContext(), bArr, str3, method);
            } else {
                com.mob.commons.cc.a.a(MobSDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th) {
            try {
                g.a().a(6, i, th, str);
                MobLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            return false;
        }
    }
}