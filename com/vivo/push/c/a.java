package com.vivo.push.c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import com.neutral.netsdk.HCNetSDK;
import com.vivo.push.util.ag;
import com.vivo.push.util.t;
import com.vivo.push.util.z;
import com.vivo.push.x;
import java.util.HashMap;

/* compiled from: CoreConfigManager.java */
public final class a {
    private Context a;
    private HashMap<String, String> b = new HashMap<>();

    public a(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.ContentProviderClient, android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int g() {
        ContentProviderClient contentProviderClient;
        if (this.a == null) {
            return 8002;
        }
        if (this.b.size() > 0) {
            return 0;
        }
        Cursor cursor = 0;
        cursor = 0;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient = this.a.getContentResolver().acquireUnstableContentProviderClient(x.a);
                    if (contentProviderClient != null) {
                        try {
                            cursor = contentProviderClient.query(x.a, null, null, null, null);
                        } catch (Exception e) {
                            e = e;
                            t.a("CoreConfigManager", "provider exception", e);
                            if (0 != 0) {
                                try {
                                    cursor.close();
                                } catch (Exception e2) {
                                    t.a("CoreConfigManager", "close err ", e2);
                                    return HCNetSDK.NET_DVR_SET_MB_GPSPARA;
                                }
                            }
                            if (contentProviderClient == null || Build.VERSION.SDK_INT < 24) {
                                return HCNetSDK.NET_DVR_SET_MB_GPSPARA;
                            }
                            contentProviderClient.close();
                            return HCNetSDK.NET_DVR_SET_MB_GPSPARA;
                        }
                    }
                } else {
                    contentProviderClient = null;
                }
                if (cursor == 0) {
                    cursor = this.a.getContentResolver().query(x.a, null, null, null, null);
                }
                if (cursor == 0) {
                    t.a("CoreConfigManager", "cursor is null");
                    if (cursor != 0) {
                        try {
                            cursor.close();
                        } catch (Exception e3) {
                            t.a("CoreConfigManager", "close err ", e3);
                            return 8008;
                        }
                    }
                    if (contentProviderClient == null || Build.VERSION.SDK_INT < 24) {
                        return 8008;
                    }
                    contentProviderClient.close();
                    return 8008;
                }
                while (cursor.moveToNext()) {
                    String string = cursor.getString(cursor.getColumnIndex("name"));
                    String string2 = cursor.getString(cursor.getColumnIndex("value"));
                    if (!TextUtils.isEmpty(string)) {
                        this.b.put(string, string2);
                    }
                }
                if (cursor != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e4) {
                        t.a("CoreConfigManager", "close err ", e4);
                    }
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return 0;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e5) {
                        t.a("CoreConfigManager", "close err ", e5);
                        throw th;
                    }
                }
                if (0 != 0 && Build.VERSION.SDK_INT >= 24) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            contentProviderClient = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
            }
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final int a() {
        int b = b(1);
        t.d("CoreConfigManager", "isSupportNewControlStrategies : ".concat(String.valueOf(b)));
        return b;
    }

    public final int b() {
        int b = b(4);
        t.d("CoreConfigManager", "isSupportSyncProfileInfo : ".concat(String.valueOf(b)));
        return b;
    }

    public final boolean c() {
        int b = b(8);
        t.d("CoreConfigManager", "isSupportdeleteRegid : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean d() {
        int b = b(16);
        t.d("CoreConfigManager", "isSupportQueryCurrentAppState : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean e() {
        int b = b(32);
        t.d("CoreConfigManager", "isSupportCreateNotifyChannel : ".concat(String.valueOf(b)));
        return b == 0;
    }

    public final boolean f() {
        int b = b(128);
        t.d("CoreConfigManager", "isSupportAliasSubscribeCheck : ".concat(String.valueOf(b)));
        return b == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        if (r10 != 4096) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(int i) {
        if (b(i) == 0) {
            return true;
        }
        if ((i == 256 || i == 512 || i == 4096 || i == 1024 || i == 2048) && "com.vivo.pushservice".equals(z.a(this.a))) {
            long a = ag.a(this.a);
            if (i != 256) {
                if (i != 512) {
                    if (i == 1024) {
                        return a >= 4200;
                    } else if (i == 2048) {
                        return a >= 4400;
                    }
                }
                return a >= 4100;
            } else if (a >= 3700) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00b6: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:61:0x00b6 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8 A[Catch: Exception -> 0x008b, TRY_ENTER, TryCatch #2 {Exception -> 0x008b, blocks: (B:39:0x0087, B:43:0x008f, B:45:0x0093, B:54:0x00a8, B:56:0x00ad, B:58:0x00b1), top: B:75:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, String str) {
        ContentProviderClient contentProviderClient;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3 = null;
        cursor3 = null;
        r2 = null;
        r2 = null;
        r2 = null;
        String str2 = null;
        try {
            try {
                try {
                } catch (Exception e) {
                    t.a("CoreConfigManager", "queryFromCoreSdk close error", e);
                }
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
            }
        } catch (Exception e2) {
            e = e2;
            contentProviderClient = null;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            contentProviderClient = null;
        }
        if (context == null) {
            t.a("CoreConfigManager", "queryFromCoreSdk context is null");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(x.f);
            if (contentProviderClient != null) {
                try {
                    t.a("CoreConfigManager", "queryFromCoreSdk client is null");
                    cursor = contentProviderClient.query(x.f, null, "queryParameter = ?  ", new String[]{str}, null);
                } catch (Exception e3) {
                    e = e3;
                    cursor = null;
                    t.a("CoreConfigManager", "queryFromCoreSdk error ", e);
                    if (cursor != null) {
                    }
                    if (contentProviderClient != null) {
                        contentProviderClient.close();
                    }
                    return str2;
                } catch (Throwable th3) {
                    th = th3;
                    if (cursor3 != null) {
                        try {
                            cursor3.close();
                        } catch (Exception e4) {
                            t.a("CoreConfigManager", "queryFromCoreSdk close error", e4);
                            throw th;
                        }
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                    }
                    throw th;
                }
            } else {
                cursor = null;
            }
        } else {
            contentProviderClient = null;
            cursor = null;
        }
        if (cursor == null) {
            try {
                cursor = context.getContentResolver().query(x.f, null, "queryParameter = ?  ", new String[]{str}, null);
            } catch (Exception e5) {
                e = e5;
                t.a("CoreConfigManager", "queryFromCoreSdk error ", e);
                if (cursor != null) {
                    cursor.close();
                }
                if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                }
                return str2;
            }
        }
        if (cursor != null) {
            str2 = cursor.moveToFirst() ? cursor.getString(cursor.getColumnIndex("queryAppState")) : null;
            if (cursor != null) {
                cursor.close();
            }
            if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            }
            return str2;
        }
        t.a("CoreConfigManager", "queryFromCoreSdk cursor is null");
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception e6) {
                t.a("CoreConfigManager", "queryFromCoreSdk close error", e6);
            }
        }
        if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
            contentProviderClient.close();
        }
        return null;
    }

    private int b(int i) {
        int g = g();
        if (g != 0) {
            return g;
        }
        HashMap<String, String> hashMap = this.b;
        if (hashMap == null || hashMap.size() == 0) {
            return 8006;
        }
        String str = this.b.get("pushSupport");
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        try {
            return (i & Integer.parseInt(str)) > 0 ? 0 : 1;
        } catch (Exception unused) {
            return 8007;
        }
    }
}