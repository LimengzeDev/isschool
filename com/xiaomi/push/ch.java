package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.xckj.base.Constant.BlockConstant;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ch {
    protected static Context a;

    /* renamed from: a  reason: collision with other field name */
    private static a f218a;

    /* renamed from: a  reason: collision with other field name */
    private static ch f219a;
    private static String c;
    private static String d;

    /* renamed from: a  reason: collision with other field name */
    private long f221a;

    /* renamed from: a  reason: collision with other field name */
    private cg f222a;

    /* renamed from: a  reason: collision with other field name */
    protected b f223a;

    /* renamed from: a  reason: collision with other field name */
    private String f224a;

    /* renamed from: a  reason: collision with other field name */
    protected final Map<String, ce> f225a;

    /* renamed from: b  reason: collision with other field name */
    private final long f226b;

    /* renamed from: b  reason: collision with other field name */
    private String f227b;

    /* renamed from: c  reason: collision with other field name */
    private long f228c;
    protected static final Map<String, cd> b = new HashMap();

    /* renamed from: a  reason: collision with other field name */
    protected static boolean f220a = false;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        ch a(Context context, cg cgVar, b bVar, String str);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface b {
        String a(String str);
    }

    private String f() {
        return "host_fallbacks";
    }

    protected String b() {
        return "resolver.msg.xiaomi.net";
    }

    public static synchronized ch a() {
        ch chVar;
        synchronized (ch.class) {
            chVar = f219a;
            if (chVar == null) {
                throw new IllegalStateException("the host manager is not initialized yet.");
            }
        }
        return chVar;
    }

    public static synchronized void a(a aVar) {
        synchronized (ch.class) {
            f218a = aVar;
            f219a = null;
        }
    }

    public static synchronized void a(Context context, cg cgVar, b bVar, String str, String str2, String str3) {
        synchronized (ch.class) {
            Context applicationContext = context.getApplicationContext();
            a = applicationContext;
            if (applicationContext == null) {
                a = context;
            }
            if (f219a == null) {
                a aVar = f218a;
                if (aVar == null) {
                    f219a = new ch(context, cgVar, bVar, str, str2, str3);
                } else {
                    f219a = aVar.a(context, cgVar, bVar, str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ch(Context context, cg cgVar, b bVar, String str) {
        this(context, cgVar, bVar, str, null, null);
    }

    protected ch(Context context, cg cgVar, b bVar, String str, String str2, String str3) {
        this.f225a = new HashMap();
        this.f224a = "0";
        this.f221a = 0L;
        this.f226b = 15L;
        this.f228c = 0L;
        this.f227b = "isp_prov_city_country_ip";
        this.f223a = bVar;
        if (cgVar == null) {
            this.f222a = new cg() { // from class: com.xiaomi.push.ch.1
                @Override // com.xiaomi.push.cg
                public boolean a(String str4) {
                    return true;
                }
            };
        } else {
            this.f222a = cgVar;
        }
        this.f224a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? g() : str3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public static String m193a() {
        if (a == null) {
            return "unknown";
        }
        try {
            aw m110a = av.m110a();
            if (m110a == null) {
                return "unknown";
            }
            if (m110a.a() == 1) {
                return "WIFI-UNKNOWN";
            }
            return m110a.m120a() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + m110a.m122b();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public cd m195a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public cd b(String str) {
        return a(str, true);
    }

    public cd a(String str, boolean z) {
        cd e;
        com.xiaomi.channel.commonutils.logger.b.b("HostManager", "-->getFallbacksByHost(): host=", str, ", fetchRemoteIfNeed=", Boolean.valueOf(z));
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (this.f222a.a(str)) {
            cd c2 = c(str);
            return (c2 == null || !c2.b()) ? (z && av.m117a(a) && (e = e(str)) != null) ? e : new cd(str, c2) { // from class: com.xiaomi.push.ch.2
                cd a;
                final /* synthetic */ cd b;

                @Override // com.xiaomi.push.cd
                public boolean b() {
                    return false;
                }

                {
                    this.b = c2;
                    this.a = c2;
                    this.f215b = this.f215b;
                    if (c2 != null) {
                        this.f = c2.f;
                    }
                }

                @Override // com.xiaomi.push.cd
                public synchronized ArrayList<String> a(boolean z2) {
                    ArrayList<String> arrayList;
                    arrayList = new ArrayList<>();
                    cd cdVar = this.a;
                    if (cdVar != null) {
                        arrayList.addAll(cdVar.a(true));
                    }
                    synchronized (ch.b) {
                        cd cdVar2 = ch.b.get(this.f215b);
                        if (cdVar2 != null) {
                            Iterator<String> it = cdVar2.a(true).iterator();
                            while (it.hasNext()) {
                                String next = it.next();
                                if (arrayList.indexOf(next) == -1) {
                                    arrayList.add(next);
                                }
                            }
                            arrayList.remove(this.f215b);
                            arrayList.add(this.f215b);
                        }
                    }
                    return arrayList;
                }

                @Override // com.xiaomi.push.cd
                public synchronized void a(String str2, cc ccVar) {
                    cd cdVar = this.a;
                    if (cdVar != null) {
                        cdVar.a(str2, ccVar);
                    }
                }
            } : c2;
        }
        return null;
    }

    protected cd c(String str) {
        ce ceVar;
        cd a2;
        synchronized (this.f225a) {
            m199a();
            ceVar = this.f225a.get(str);
        }
        if (ceVar == null || (a2 = ceVar.a()) == null) {
            return null;
        }
        return a2;
    }

    public cd d(String str) {
        cd cdVar;
        Map<String, cd> map = b;
        synchronized (map) {
            cdVar = map.get(str);
        }
        return cdVar;
    }

    protected cd e(String str) {
        if (System.currentTimeMillis() - this.f228c > this.f221a * 60 * 1000) {
            this.f228c = System.currentTimeMillis();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(str);
            cd cdVar = a(arrayList).get(0);
            if (cdVar != null) {
                this.f221a = 0L;
                return cdVar;
            }
            long j = this.f221a;
            if (j < 15) {
                this.f221a = j + 1;
                return null;
            }
            return null;
        }
        return null;
    }

    private ArrayList<cd> a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m204e();
        synchronized (this.f225a) {
            m199a();
            for (String str : this.f225a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        Map<String, cd> map = b;
        synchronized (map) {
            for (Object obj : map.values().toArray()) {
                cd cdVar = (cd) obj;
                if (!cdVar.b()) {
                    b.remove(cdVar.f215b);
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<cd> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = av.d(a) ? "wifi" : "wap";
            String a2 = a(arrayList, str2, this.f224a, true);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject3 = new JSONObject(a2);
                com.xiaomi.channel.commonutils.logger.b.b(a2);
                if ("OK".equalsIgnoreCase(jSONObject3.getString("S"))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString("province");
                    String string2 = jSONObject4.getString("city");
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString(ISKeyConstant.HTTP_KEY_WIFI_MAC);
                    String string5 = jSONObject4.getString("country");
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray optJSONArray = jSONObject5.optJSONArray(str3);
                        if (optJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m14a("no bucket found for " + str3);
                            jSONObject = jSONObject5;
                        } else {
                            cd cdVar2 = new cd(str3);
                            int i3 = 0;
                            while (i3 < optJSONArray.length()) {
                                String string6 = optJSONArray.getString(i3);
                                if (TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                } else {
                                    jSONObject2 = jSONObject5;
                                    cdVar2.a(new ck(string6, optJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i2, cdVar2);
                            cdVar2.g = string5;
                            cdVar2.c = string;
                            cdVar2.e = string3;
                            cdVar2.f = string4;
                            cdVar2.d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                cdVar2.a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                cdVar2.b(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has("ttl")) {
                                cdVar2.a(jSONObject4.getInt("ttl") * 1000);
                            }
                            m198a(cdVar2.a());
                        }
                        i2++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject optJSONObject = jSONObject4.optJSONObject("reserved");
                    if (optJSONObject != null) {
                        long j = jSONObject4.has("reserved-ttl") ? jSONObject4.getInt("reserved-ttl") * 1000 : 604800000L;
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m14a("no bucket found for " + next);
                            } else {
                                cd cdVar3 = new cd(next);
                                cdVar3.a(j);
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    String string7 = optJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        cdVar3.a(new ck(string7, optJSONArray2.length() - i4));
                                    }
                                }
                                Map<String, cd> map2 = b;
                                synchronized (map2) {
                                    if (this.f222a.a(next)) {
                                        map2.put(next, cdVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cd cdVar4 = arrayList2.get(i5);
            if (cdVar4 != null) {
                a(arrayList.get(i5), cdVar4);
            }
        }
        m202c();
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(ArrayList<String> arrayList, String str, String str2, boolean z) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<au> arrayList3 = new ArrayList();
        arrayList3.add(new as(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, str));
        if (str.equals("wap")) {
            arrayList3.add(new as("conpt", a(av.m113a(a))));
        }
        if (z) {
            arrayList3.add(new as("reserved", "1"));
        }
        arrayList3.add(new as("uuid", str2));
        arrayList3.add(new as(BlockConstant.KEY_BLOCK_LIST, bc.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new as("countrycode", com.xiaomi.push.service.b.a(a).b()));
        arrayList3.add(new as("push_sdk_vc", String.valueOf((int) BuildConfig.VERSION_CODE)));
        String b2 = b();
        cd c2 = c(b2);
        String format = String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", b2);
        if (c2 == null) {
            arrayList2.add(format);
            Map<String, cd> map = b;
            synchronized (map) {
                cd cdVar = map.get(b2);
                if (cdVar != null) {
                    Iterator<String> it = cdVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = c2.a(format);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder buildUpon = Uri.parse(it2.next()).buildUpon();
            for (au auVar : arrayList3) {
                buildUpon.appendQueryParameter(auVar.a(), auVar.b());
            }
            try {
                b bVar = this.f223a;
                if (bVar == null) {
                    return av.a(a, new URL(buildUpon.toString()));
                }
                return bVar.a(buildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("network exception: " + e.getMessage());
        throw e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m197a() {
        synchronized (this.f225a) {
            this.f225a.clear();
        }
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f225a) {
            for (Map.Entry<String, ce> entry : this.f225a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public void a(String str, cd cdVar) {
        if (TextUtils.isEmpty(str) || cdVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + cdVar);
        } else if (this.f222a.a(str)) {
            synchronized (this.f225a) {
                m199a();
                if (this.f225a.containsKey(str)) {
                    this.f225a.get(str).a(cdVar);
                } else {
                    ce ceVar = new ce(str);
                    ceVar.a(cdVar);
                    this.f225a.put(str, ceVar);
                }
            }
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m200b() {
        ArrayList<String> arrayList;
        synchronized (this.f225a) {
            m199a();
            arrayList = new ArrayList<>(this.f225a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ce ceVar = this.f225a.get(arrayList.get(size));
                if (ceVar != null && ceVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<cd> a2 = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (a2.get(i) != null) {
                a(arrayList.get(i), a2.get(i));
            }
        }
    }

    protected String d() {
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        File file;
        try {
            file = new File(a.getFilesDir(), f());
        } catch (Throwable th) {
            th = th;
            bufferedInputStream = null;
            fileInputStream = null;
        }
        if (!file.isFile()) {
            x.a((Closeable) null);
            x.a((Closeable) null);
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            bufferedInputStream = new BufferedInputStream(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
        try {
            String str = new String(h.a(m194a(), x.a((InputStream) bufferedInputStream)), StandardCharsets.UTF_8);
            com.xiaomi.channel.commonutils.logger.b.b("load host fallbacks = " + str);
            return str;
        } catch (Throwable th3) {
            th = th3;
            try {
                com.xiaomi.channel.commonutils.logger.b.m14a("load host exception " + th.getMessage());
                return null;
            } finally {
                x.a((Closeable) bufferedInputStream);
                x.a((Closeable) fileInputStream);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    protected boolean m199a() {
        synchronized (this.f225a) {
            if (f220a) {
                return true;
            }
            f220a = true;
            this.f225a.clear();
            String d2 = d();
            if (TextUtils.isEmpty(d2)) {
                return false;
            }
            m201b(d2);
            com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
            return true;
        }
    }

    public static void a(String str, String str2) {
        Map<String, cd> map = b;
        cd cdVar = map.get(str);
        synchronized (map) {
            if (cdVar == null) {
                cd cdVar2 = new cd(str);
                cdVar2.a(604800000L);
                cdVar2.m186a(str2);
                map.put(str, cdVar2);
            } else {
                cdVar.m186a(str2);
            }
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m202c() {
        FileOutputStream fileOutputStream;
        Closeable closeable;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        synchronized (this.f225a) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    String jSONObject = m196a().toString();
                    com.xiaomi.channel.commonutils.logger.b.b("persist host fallbacks = " + jSONObject);
                    if (TextUtils.isEmpty(jSONObject)) {
                        fileOutputStream = null;
                    } else {
                        fileOutputStream = a.openFileOutput(f(), 0);
                        try {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            try {
                                bufferedOutputStream.write(h.b(m194a(), jSONObject.getBytes(StandardCharsets.UTF_8)));
                                bufferedOutputStream.flush();
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (Exception e2) {
                                e = e2;
                                com.xiaomi.channel.commonutils.logger.b.m14a("persist bucket failure: " + e.getMessage());
                                x.a(bufferedOutputStream);
                                x.a(fileOutputStream);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bufferedOutputStream = null;
                            e = e;
                            com.xiaomi.channel.commonutils.logger.b.m14a("persist bucket failure: " + e.getMessage());
                            x.a(bufferedOutputStream);
                            x.a(fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            closeable = null;
                            th = th;
                            x.a(closeable);
                            x.a(fileOutputStream);
                            throw th;
                        }
                    }
                    x.a(bufferedOutputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    x.a(closeable);
                    x.a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                closeable = null;
            }
            x.a(fileOutputStream);
        }
    }

    /* renamed from: d  reason: collision with other method in class */
    public void m203d() {
        String e = e();
        try {
            File file = new File(a.getFilesDir(), e);
            if (file.exists()) {
                boolean delete = file.delete();
                StringBuilder sb = new StringBuilder();
                sb.append("Delete old host fallbacks file ");
                sb.append(e);
                sb.append(delete ? " successful." : " failed.");
                com.xiaomi.channel.commonutils.logger.b.m14a(sb.toString());
            } else {
                com.xiaomi.channel.commonutils.logger.b.b("Old host fallbacks file " + e + " does not exist.");
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Delete old host fallbacks file " + e + " error: " + e2.getMessage());
        }
    }

    protected String e() {
        if ("com.xiaomi.xmsf".equals(c)) {
            return c;
        }
        return c + ":pushservice";
    }

    /* renamed from: a  reason: collision with other method in class */
    private byte[] m194a() {
        return bb.m142a(a.getPackageName() + "_key_salt");
    }

    private String g() {
        try {
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: e  reason: collision with other method in class */
    public void m204e() {
        String next;
        synchronized (this.f225a) {
            for (ce ceVar : this.f225a.values()) {
                ceVar.a(true);
            }
            while (true) {
                for (boolean z = false; !z; z = true) {
                    Iterator<String> it = this.f225a.keySet().iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (this.f225a.get(next).m189a().isEmpty()) {
                            break;
                        }
                    }
                }
                this.f225a.remove(next);
            }
        }
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m198a(String str) {
        this.f227b = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    protected JSONObject m196a() {
        JSONObject jSONObject;
        synchronized (this.f225a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            for (ce ceVar : this.f225a.values()) {
                jSONArray.put(ceVar.m190a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (cd cdVar : b.values()) {
                jSONArray2.put(cdVar.m185a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* renamed from: b  reason: collision with other method in class */
    protected void m201b(String str) {
        synchronized (this.f225a) {
            this.f225a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") != 2) {
                throw new JSONException("Bad version");
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("data");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    ce a2 = new ce().a(optJSONArray.getJSONObject(i));
                    this.f225a.put(a2.m188a(), a2);
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("reserved");
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = optJSONArray2.getJSONObject(i2);
                    String optString = jSONObject2.optString("host");
                    if (!TextUtils.isEmpty(optString)) {
                        try {
                            cd a3 = new cd(optString).a(jSONObject2);
                            b.put(a3.f215b, a3);
                            com.xiaomi.channel.commonutils.logger.b.m14a("load local reserved host for " + a3.f215b);
                        } catch (JSONException unused) {
                            com.xiaomi.channel.commonutils.logger.b.m14a("parse reserved host fail.");
                        }
                    }
                }
            }
        }
    }
}