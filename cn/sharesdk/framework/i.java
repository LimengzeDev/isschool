package cn.sharesdk.framework;

import android.app.Activity;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import com.mob.MobSDK;
import com.mob.commons.eventrecoder.EventRecorder;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: ShareSDKCoreThread.java */
public class i extends cn.sharesdk.framework.utils.f {
    private a b;
    private boolean k;
    private boolean j = true;
    private HashMap<String, HashMap<String, String>> c = new HashMap<>();
    private ArrayList<Platform> d = new ArrayList<>();
    private HashMap<String, Integer> e = new HashMap<>();
    private HashMap<Integer, String> f = new HashMap<>();
    private HashMap<Integer, CustomPlatform> g = new HashMap<>();
    private HashMap<Integer, HashMap<String, Object>> h = new HashMap<>();
    private HashMap<Integer, Service> i = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ShareSDKCoreThread.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum a {
        INITIALIZING,
        READY
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void b(Message message) {
    }

    public void a(Activity activity) {
        h.a(activity);
    }

    public Activity a() {
        return h.b();
    }

    public void a(boolean z) {
        h.a(z);
    }

    public boolean b() {
        return h.c();
    }

    @Override // cn.sharesdk.framework.utils.f
    public void c() {
        this.b = a.INITIALIZING;
        SSDKLog.a();
        EventRecorder.prepare();
        h();
        super.c();
    }

    private void h() {
        synchronized (this.c) {
            this.c.clear();
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            newInstance.setNamespaceAware(true);
            XmlPullParser newPullParser = newInstance.newPullParser();
            InputStream inputStream = null;
            try {
                inputStream = MobSDK.getContext().getAssets().open("ShareSDK.xml");
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
            newPullParser.setInput(inputStream, "utf-8");
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (eventType == 2) {
                    String name = newPullParser.getName();
                    HashMap<String, String> hashMap = new HashMap<>();
                    int attributeCount = newPullParser.getAttributeCount();
                    for (int i = 0; i < attributeCount; i++) {
                        hashMap.put(newPullParser.getAttributeName(i), newPullParser.getAttributeValue(i).trim());
                    }
                    this.c.put(name, hashMap);
                }
            }
            inputStream.close();
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [cn.sharesdk.framework.i$1] */
    @Override // cn.sharesdk.framework.utils.f
    protected void a(Message message) {
        synchronized (this.i) {
            synchronized (this.d) {
                try {
                    String checkRecord = EventRecorder.checkRecord(ShareSDK.SDK_TAG);
                    if (!TextUtils.isEmpty(checkRecord)) {
                        cn.sharesdk.framework.a.a.a().a((HashMap<String, Object>) null);
                        SSDKLog b = SSDKLog.b();
                        b.a("EventRecorder checkRecord result ==" + checkRecord);
                        g();
                    }
                    EventRecorder.clear();
                    this.d.clear();
                    ArrayList<Platform> a2 = h.a();
                    if (a2 != null) {
                        this.d.addAll(a2);
                    }
                    Iterator<Platform> it = this.d.iterator();
                    while (it.hasNext()) {
                        Platform next = it.next();
                        this.f.put(Integer.valueOf(next.getPlatformId()), next.getName());
                        this.e.put(next.getName(), Integer.valueOf(next.getPlatformId()));
                    }
                    h.a(this.a);
                    this.b = a.READY;
                    new Thread() { // from class: cn.sharesdk.framework.i.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            i.this.a((ShareSDKCallback<Boolean>) null);
                        }
                    }.start();
                    this.b = a.READY;
                    this.d.notify();
                    this.i.notify();
                }
            }
        }
    }

    public void a(Class<? extends Service> cls) {
        synchronized (this.i) {
            if (this.i.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            Service newInstance = cls.newInstance();
            this.i.put(Integer.valueOf(cls.hashCode()), newInstance);
            newInstance.onBind();
        }
    }

    public void b(Class<? extends Service> cls) {
        synchronized (this.i) {
            int hashCode = cls.hashCode();
            if (this.i.containsKey(Integer.valueOf(hashCode))) {
                this.i.get(Integer.valueOf(hashCode)).onUnbind();
                this.i.remove(Integer.valueOf(hashCode));
            }
        }
    }

    public <T extends Service> T c(Class<T> cls) {
        T cast;
        synchronized (this.i) {
            if (this.b == a.INITIALIZING) {
                this.i.wait();
            }
            cast = cls.cast(this.i.get(Integer.valueOf(cls.hashCode())));
        }
        return cast;
    }

    public void d(Class<? extends CustomPlatform> cls) {
        synchronized (this.g) {
            if (this.g.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            CustomPlatform newInstance = cls.newInstance();
            this.g.put(Integer.valueOf(cls.hashCode()), newInstance);
            if (newInstance != null && newInstance.b()) {
                this.f.put(Integer.valueOf(newInstance.getPlatformId()), newInstance.getName());
                this.e.put(newInstance.getName(), Integer.valueOf(newInstance.getPlatformId()));
            }
        }
    }

    public void e(Class<? extends CustomPlatform> cls) {
        int hashCode = cls.hashCode();
        synchronized (this.g) {
            this.g.remove(Integer.valueOf(hashCode));
        }
    }

    public Platform a(String str) {
        Platform[] d;
        if (str == null || (d = d()) == null) {
            return null;
        }
        for (Platform platform : d) {
            if (str.equals(platform.getName())) {
                return platform;
            }
        }
        return null;
    }

    public Platform[] d() {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.d) {
            if (this.b == a.INITIALIZING) {
                this.d.wait();
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Platform> it = this.d.iterator();
        while (it.hasNext()) {
            Platform next = it.next();
            if (next != null && next.b()) {
                next.a();
                arrayList.add(next);
            }
        }
        h.a(arrayList);
        for (Map.Entry<Integer, CustomPlatform> entry : this.g.entrySet()) {
            CustomPlatform value = entry.getValue();
            if (value != null && value.b()) {
                arrayList.add(value);
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        Platform[] platformArr = new Platform[size];
        for (int i = 0; i < size; i++) {
            platformArr[i] = (Platform) arrayList.get(i);
        }
        SSDKLog.b().c("sort list use time: %s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return platformArr;
    }

    public void a(int i) {
        NetworkHelper.connectionTimeout = i;
    }

    public void b(int i) {
        NetworkHelper.readTimout = i;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public boolean e() {
        return this.k;
    }

    public void a(int i, Platform platform) {
        h.a(i, platform);
    }

    public void a(String str, int i) {
        h.a(str, i);
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        synchronized (this.c) {
            HashMap<String, String> hashMap2 = this.c.get(str);
            if (hashMap2 == null) {
                hashMap2 = new HashMap<>();
            }
            synchronized (hashMap2) {
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        hashMap2.put(key, String.valueOf(value));
                    }
                }
            }
            this.c.put(str, hashMap2);
        }
        synchronized (this.d) {
            if (this.b == a.INITIALIZING) {
                this.d.wait();
            }
        }
        Iterator<Platform> it = this.d.iterator();
        while (it.hasNext()) {
            Platform next = it.next();
            if (next != null && next.getName().equals(str)) {
                next.a();
                return;
            }
        }
    }

    public void a(List<HashMap<String, Object>> list) {
        synchronized (this.c) {
            for (HashMap<String, Object> hashMap : list) {
                String str = null;
                HashMap<String, String> hashMap2 = new HashMap<>();
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key.equals("platformName")) {
                        str = String.valueOf(entry.getValue());
                    }
                    if (value != null) {
                        hashMap2.put(key, String.valueOf(value));
                    }
                }
                this.c.put(str, hashMap2);
            }
        }
        synchronized (this.d) {
            if (this.b == a.INITIALIZING) {
                this.d.wait();
            }
        }
    }

    public String c(int i) {
        String str;
        synchronized (this.d) {
            synchronized (this.g) {
                str = this.f.get(Integer.valueOf(i));
            }
        }
        return str;
    }

    public int b(String str) {
        synchronized (this.d) {
            synchronized (this.g) {
                if (this.e.containsKey(str)) {
                    return this.e.get(str).intValue();
                }
                return 0;
            }
        }
    }

    public void a(String str, String str2) {
        synchronized (this.c) {
            this.c.put(str2, this.c.get(str));
        }
    }

    public void a(int i, int i2) {
        synchronized (this.h) {
            this.h.put(Integer.valueOf(i2), this.h.get(Integer.valueOf(i)));
        }
    }

    public String b(String str, String str2) {
        synchronized (this.c) {
            HashMap<String, String> hashMap = this.c.get(str);
            if (hashMap == null) {
                return null;
            }
            return hashMap.get(str2);
        }
    }

    public String a(int i, String str) {
        synchronized (this.h) {
            HashMap<String, Object> hashMap = this.h.get(Integer.valueOf(i));
            String str2 = null;
            if (hashMap == null) {
                return null;
            }
            Object obj = hashMap.get(str);
            if (obj != null) {
                str2 = String.valueOf(obj);
            }
            return str2;
        }
    }

    public boolean f() {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> hashMap = this.h;
            return hashMap != null && hashMap.size() > 0;
        }
    }

    public void a(final ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            if (a.READY != this.b) {
                SSDKLog.b().a("Statistics module unopened", new Object[0]);
                if (shareSDKCallback != null) {
                    shareSDKCallback.onCallback(false);
                    return;
                }
                return;
            }
            DH.requester(MobSDK.getContext()).getDeviceKey().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.i.2
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        final String deviceKey = dHResponse.getDeviceKey();
                        if (TextUtils.isEmpty(deviceKey)) {
                            SSDKLog.b().a("dk null", new Object[0]);
                            ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                            if (shareSDKCallback2 != null) {
                                shareSDKCallback2.onCallback(false);
                                return;
                            }
                            return;
                        }
                        final cn.sharesdk.framework.a.a a2 = cn.sharesdk.framework.a.a.a();
                        HashMap a3 = i.this.a(a2, a2.c(), deviceKey);
                        if (!((a3 == null || a3.size() <= 0) ? false : i.this.a(a3))) {
                            i.this.a(a2, shareSDKCallback, deviceKey);
                        } else {
                            k.a(new k.a() { // from class: cn.sharesdk.framework.i.2.1
                                @Override // cn.sharesdk.framework.utils.k.a
                                public void a() throws Throwable {
                                    i.this.a(a2, shareSDKCallback, deviceKey);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                        if (shareSDKCallback3 != null) {
                            shareSDKCallback3.onCallback(false);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cn.sharesdk.framework.a.a aVar, ShareSDKCallback<Boolean> shareSDKCallback, String str) {
        try {
            HashMap<String, Object> b = aVar.b(str);
            HashMap<String, Object> a2 = a(aVar, b, str);
            if (a2 != null && a2.size() > 0) {
                if (a(a2)) {
                    aVar.a(b);
                    if (shareSDKCallback != null) {
                        shareSDKCallback.onCallback(true);
                    }
                }
            } else {
                SSDKLog.b().a("d i n");
                if (shareSDKCallback != null) {
                    shareSDKCallback.onCallback(false);
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(cn.sharesdk.framework.a.a aVar, HashMap<String, Object> hashMap, String str) {
        try {
            if (hashMap.containsKey("error")) {
                SSDKLog.b().c("ShareSDK parse sns config ==>>", new Hashon().fromHashMap(hashMap));
                return null;
            } else if (!hashMap.containsKey("res")) {
                SSDKLog.b().a("ShareSDK platform config result ==>>", "SNS configuration is empty");
                return null;
            } else {
                String str2 = (String) hashMap.get("res");
                if (str2 == null) {
                    return null;
                }
                return aVar.a(str2, str);
            }
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap) {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> a2 = h.a(hashMap);
            if (a2 == null || a2.size() <= 0) {
                return false;
            }
            this.h.clear();
            this.h = a2;
            return true;
        }
    }

    public void a(String str, boolean z, int i, String str2, ShareSDKCallback<String> shareSDKCallback) {
        if (a.READY == this.b) {
            cn.sharesdk.framework.a.a.a().a(str, i, z, str2, shareSDKCallback);
        } else if (shareSDKCallback != null) {
            shareSDKCallback.onCallback(str);
        }
    }

    public void g() {
        try {
            ResHelper.clearCache(MobSDK.getContext());
        } catch (Throwable th) {
            SSDKLog.b().b(th);
        }
    }
}