package com.hyphenate.chat.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import java.io.File;

public class a {
    private static final String a = "EMAdvanceDebugManager";
    private static String b;
    private static a c;
    private BroadcastReceiver d = null;
    private b f = null;
    private Context e = EMClient.getInstance().getContext();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.hyphenate.chat.a.a$4  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0030a.values().length];
            a = iArr;
            try {
                iArr[EnumC0030a.em_retrieve_dns.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnumC0030a.em_upload_dns.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnumC0030a.em_start_debug.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnumC0030a.em_stop_debug.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[EnumC0030a.em_upload_log.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[EnumC0030a.em_print_user.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[EnumC0030a.em_change_appkey.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[EnumC0030a.em_change_servers.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[EnumC0030a.em_dump_db.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: com.hyphenate.chat.a.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum EnumC0030a {
        em_retrieve_dns,
        em_upload_dns,
        em_start_debug,
        em_stop_debug,
        em_upload_log,
        em_print_user,
        em_change_appkey,
        em_change_servers,
        em_dump_db
    }

    private a() {
        b = this.e.getPackageName() + ".debug.ipc.cmd";
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
            aVar = c;
        }
        return aVar;
    }

    private void h() {
        if (this.d == null) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.hyphenate.chat.a.a.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals(a.b)) {
                        EnumC0030a enumC0030a = null;
                        try {
                            enumC0030a = EnumC0030a.valueOf(intent.getStringExtra("action"));
                        } catch (Exception unused) {
                        }
                        if (enumC0030a == null) {
                            EMLog.e(a.a, "unknow cmd action");
                            return;
                        }
                        EMMessage createReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.CMD);
                        if (intent.getStringExtra("appkey") != null) {
                            createReceiveMessage.setAttribute("appkey", intent.getStringExtra("appkey"));
                        }
                        if (intent.getStringExtra("im_server") != null) {
                            createReceiveMessage.setAttribute("im_server", intent.getStringExtra("im_server"));
                        }
                        if (intent.getStringExtra("rest_server") != null) {
                            createReceiveMessage.setAttribute("rest_server", intent.getStringExtra("rest_server"));
                        }
                        if (intent.getBooleanExtra("enable_dns", false)) {
                            createReceiveMessage.setAttribute("enable_dns", true);
                        }
                        a.this.a(createReceiveMessage, enumC0030a);
                    }
                }
            };
            this.d = broadcastReceiver;
            this.e.registerReceiver(broadcastReceiver, new IntentFilter(b));
        }
    }

    public void a(EMMessage eMMessage, EnumC0030a enumC0030a) {
        String str;
        Intent intent;
        String str2;
        switch (AnonymousClass4.a[enumC0030a.ordinal()]) {
            case 1:
                new Thread(new Runnable() { // from class: com.hyphenate.chat.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        EMLog.d(a.a, "retrieve_dns");
                        a.this.f.g();
                    }
                }).start();
                return;
            case 2:
                str = "upload dns";
                EMLog.d(a, str);
                return;
            case 3:
                a(true);
                EMClient.getInstance().setDebugMode(true);
                str = "debugmode set to true";
                EMLog.d(a, str);
                return;
            case 4:
                a(false);
                EMLog.d(a, "debugmode set to false");
                EMClient.getInstance().setDebugMode(false);
                return;
            case 5:
                this.f.a(new EMCallBack() { // from class: com.hyphenate.chat.a.a.3
                    @Override // com.hyphenate.EMCallBack
                    public void onError(int i, String str3) {
                        EMLog.d(a.a, "upload log fail, error: " + str3);
                    }

                    @Override // com.hyphenate.EMCallBack
                    public void onProgress(int i, String str3) {
                    }

                    @Override // com.hyphenate.EMCallBack
                    public void onSuccess() {
                        EMLog.d(a.a, "upload log success");
                    }
                });
                return;
            case 6:
                boolean z = EMLog.debugMode;
                if (!z) {
                    EMLog.debugMode = true;
                }
                EMLog.d(a, " usename : " + EMClient.getInstance().getCurrentUser() + "\r\n appkey  : " + this.f.k() + "\r\n SDK     : " + this.f.e());
                EMLog.debugMode = z;
                return;
            case 7:
                String stringAttribute = eMMessage.getStringAttribute("appkey", null);
                EMLog.d(a, "received change appkey cmd, appkey: " + stringAttribute);
                if (stringAttribute != null) {
                    a(stringAttribute);
                    intent = new Intent(this.e.getPackageName() + ".em_internal_debug");
                    str2 = "change_appkey";
                    intent.putExtra("debug_action", str2);
                    this.e.sendBroadcast(intent);
                    return;
                }
                return;
            case 8:
                String stringAttribute2 = eMMessage.getStringAttribute("im_server", null);
                String stringAttribute3 = eMMessage.getStringAttribute("rest_server", null);
                if (!eMMessage.getBooleanAttribute("enable_dns", false)) {
                    EMLog.d(a, "change servers to " + stringAttribute2 + " and " + stringAttribute3);
                    if (stringAttribute2 != null && stringAttribute3 != null) {
                        this.f.a(false);
                        this.f.c(stringAttribute2);
                        this.f.d(stringAttribute3);
                        a(stringAttribute2, stringAttribute3);
                        if (stringAttribute2.contains(":")) {
                            this.f.c(stringAttribute2.split(":")[0]);
                            this.f.a(Integer.valueOf(stringAttribute2.split(":")[1]).intValue());
                        }
                    }
                } else if (this.f.h()) {
                    return;
                } else {
                    this.f.a(true);
                    a((String) null, (String) null);
                }
                intent = new Intent(this.e.getPackageName() + ".em_internal_debug");
                str2 = "change_servers";
                intent.putExtra("debug_action", str2);
                this.e.sendBroadcast(intent);
                return;
            case 9:
                String absolutePath = this.e.getFilesDir().getAbsolutePath();
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (externalStorageDirectory.exists()) {
                    EasyUtils.copyFolder(absolutePath + "/easemobDB", externalStorageDirectory + "/easemobDB");
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void a(b bVar) {
        this.f = bVar;
        h();
    }

    public void a(String str) {
        c.a().c(str);
    }

    public void a(String str, String str2) {
        c.a().a(str, str2);
    }

    public void a(boolean z) {
        c.a().a(z);
    }

    public String b() {
        return c.a().i();
    }

    public String c() {
        return c.a().j();
    }

    public String d() {
        return c.a().k();
    }

    public String e() {
        return c.a().l();
    }

    public void f() {
    }
}