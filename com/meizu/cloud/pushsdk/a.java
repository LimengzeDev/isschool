package com.meizu.cloud.pushsdk;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.a.b;
import com.meizu.cloud.pushsdk.handler.a.d;
import com.meizu.cloud.pushsdk.handler.a.e;
import com.meizu.cloud.pushsdk.handler.a.f;
import com.meizu.cloud.pushsdk.handler.c;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a {
    private static volatile a c;
    private Context a;
    private final SparseArray<c> b;
    private Map<String, com.meizu.cloud.pushsdk.handler.a> d;
    private com.meizu.cloud.pushsdk.handler.a.f.a e;
    private com.meizu.cloud.pushsdk.handler.a.a.a f;

    /* renamed from: com.meizu.cloud.pushsdk.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class C0149a extends com.meizu.cloud.pushsdk.handler.a {
        public C0149a() {
        }

        public void a(Context context, Intent intent) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, intent);
                }
            }
        }

        public void a(Context context, MzPushMessage mzPushMessage) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, mzPushMessage);
                }
            }
        }

        public void a(Context context, PushSwitchStatus pushSwitchStatus) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, pushSwitchStatus);
                }
            }
        }

        public void a(Context context, RegisterStatus registerStatus) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, registerStatus);
                }
            }
        }

        public void a(Context context, SubAliasStatus subAliasStatus) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, subAliasStatus);
                }
            }
        }

        public void a(Context context, SubTagsStatus subTagsStatus) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, subTagsStatus);
                }
            }
        }

        public void a(Context context, UnRegisterStatus unRegisterStatus) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, unRegisterStatus);
                }
            }
        }

        public void a(Context context, String str) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, str);
                }
            }
        }

        public void a(Context context, String str, String str2) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, str, str2);
                }
            }
        }

        public void a(Context context, boolean z) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(context, z);
                }
            }
        }

        public void a(PushNotificationBuilder pushNotificationBuilder) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.a(pushNotificationBuilder);
                }
            }
        }

        public void b(Context context, MzPushMessage mzPushMessage) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.b(context, mzPushMessage);
                }
            }
        }

        public void b(Context context, String str) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.b(context, str);
                }
            }
        }

        public void c(Context context, MzPushMessage mzPushMessage) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.c(context, mzPushMessage);
                }
            }
        }

        public void c(Context context, String str) {
            for (Map.Entry entry : a.this.d.entrySet()) {
                com.meizu.cloud.pushsdk.handler.a aVar = (com.meizu.cloud.pushsdk.handler.a) entry.getValue();
                if (aVar != null) {
                    aVar.c(context, str);
                }
            }
        }
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, List<c> list) {
        this(context, list, null);
    }

    public a(Context context, List<c> list, com.meizu.cloud.pushsdk.handler.a aVar) {
        this.b = new SparseArray<>();
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        this.a = context.getApplicationContext();
        this.d = new HashMap();
        C0149a c0149a = new C0149a();
        if (PushConstants.PUSH_PACKAGE_NAME.equalsIgnoreCase(context.getPackageName())) {
            this.e = new com.meizu.cloud.pushsdk.handler.a.f.a(context);
            if (MinSdkChecker.isSupportNotificationSort()) {
                this.f = new com.meizu.cloud.pushsdk.handler.a.a.a(context);
            }
        }
        if (list != null) {
            a(list);
            return;
        }
        a((c) new com.meizu.cloud.pushsdk.handler.a.c(context, c0149a));
        a((c) new b(context, c0149a));
        a((c) new e(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.d.b(context, c0149a));
        a((c) new d(context, c0149a));
        a((c) new f(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.d.c(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.a(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.c(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.f(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.d(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.e(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.f.c(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.e.b(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.d.d(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.b.a(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.d.a(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.d.e(context, c0149a));
        a((c) new com.meizu.cloud.pushsdk.handler.a.f.b(context, c0149a));
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    DebugLogger.i("PushMessageProxy", "PushMessageProxy init");
                    c = new a(context);
                }
            }
        }
        return c;
    }

    public a a(c cVar) {
        this.b.put(cVar.a(), cVar);
        return this;
    }

    public a a(String str, com.meizu.cloud.pushsdk.handler.a aVar) {
        this.d.put(str, aVar);
        return this;
    }

    public a a(List<c> list) {
        if (list != null) {
            for (c cVar : list) {
                a(cVar);
            }
            return this;
        }
        throw new IllegalArgumentException("messageManagerList must not be null.");
    }

    public void a(Intent intent) {
        DebugLogger.e("PushMessageProxy", "is onMainThread " + a());
        try {
            String stringExtra = intent.getStringExtra("method");
            DebugLogger.i("PushMessageProxy", "receive action " + intent.getAction() + " method " + stringExtra);
            for (int i = 0; i < this.b.size() && !this.b.valueAt(i).b(intent); i++) {
            }
        } catch (Exception e) {
            DebugLogger.e("PushMessageProxy", "processMessage error " + e.getMessage());
        }
    }

    protected boolean a() {
        return Thread.currentThread() == this.a.getMainLooper().getThread();
    }

    public com.meizu.cloud.pushsdk.handler.a.f.a b() {
        return this.e;
    }

    public com.meizu.cloud.pushsdk.handler.a.a.a c() {
        return this.f;
    }
}