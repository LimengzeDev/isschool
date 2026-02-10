package com.mob.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.mob.mcl.a;
import com.mob.mcl.b.b;
import com.mob.tools.network.HttpConnection;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.HashonHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class a {

    /* renamed from: com.mob.mcl.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class C0007a {
        public void a() {
        }

        public void b() {
        }
    }

    public static HttpConnection a(final b bVar) {
        return new HttpConnection() { // from class: com.mob.mcl.Tmpc$1
            @Override // com.mob.tools.network.HttpConnection
            public int getResponseCode() throws IOException {
                return b.this.b();
            }

            @Override // com.mob.tools.network.HttpConnection
            public InputStream getInputStream() throws IOException {
                return b.this.c();
            }

            @Override // com.mob.tools.network.HttpConnection
            public InputStream getErrorStream() throws IOException {
                return b.this.d();
            }

            @Override // com.mob.tools.network.HttpConnection
            public Map<String, List<String>> getHeaderFields() throws IOException {
                return b.this.e();
            }
        };
    }

    public static HttpResponseCallback a(String str, final com.mob.apc.a aVar) {
        return new HttpResponseCallback() { // from class: com.mob.mcl.Tmpc$2
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                if (httpConnection instanceof b) {
                    Bundle bundle = new Bundle();
                    new HashonHelper();
                    bundle.putString("data", HashonHelper.fromHashMap(((b) httpConnection).a()));
                    com.mob.apc.a.this.e = bundle;
                }
            }
        };
    }

    public static ActivityTracker.Tracker a(final C0007a c0007a) {
        return new ActivityTracker.Tracker() { // from class: com.mob.mcl.Tmpc$3
            private long b;
            private String c;

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    if (this.b == 0) {
                        this.b = SystemClock.elapsedRealtime();
                        a.C0007a.this.a();
                    }
                    this.c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    String str = this.c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.b = 0L;
                    this.c = null;
                    a.C0007a.this.b();
                } catch (Throwable unused) {
                }
            }
        };
    }
}