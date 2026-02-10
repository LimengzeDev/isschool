package cn.jpush.android.r;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.jpush.android.ad.e;
import cn.jpush.android.ad.m;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

public class c {
    public static cn.jpush.android.d.d a(Context context, cn.jpush.android.d.d dVar) {
        String str;
        String str2;
        boolean z;
        try {
            String str3 = dVar.bh;
            if (TextUtils.isEmpty(str3)) {
                str3 = cn.jpush.android.ad.a.d(dVar.bi);
            }
            String str4 = dVar.d;
            LinkedHashMap<String, cn.jpush.android.t.b> a = a(context);
            cn.jpush.android.t.b bVar = a.get(str3);
            str = "";
            if (bVar != null) {
                str2 = bVar.b;
                if (cn.jpush.android.ad.c.a(str2)) {
                    dVar.bd = "file://" + str2;
                    bVar.c = System.currentTimeMillis();
                    Logger.d("InAppTplHelper", "use cache template, templateId: " + str3 + ", webPagePath: " + str2 + ", totalTemplateCount: " + a.values().size() + ", update template file time: " + new File(str2).setLastModified(bVar.c));
                } else {
                    a.remove(str3);
                    Logger.d("InAppTplHelper", "local config has template path, but the template file is not exist, will download again.");
                    str2 = "";
                }
                a(context, a);
            } else {
                str2 = "";
            }
            String str5 = dVar.bi;
            int i = 0;
            if (TextUtils.isEmpty(str2)) {
                Logger.d("InAppTplHelper", "no local template cache, start download template, url: " + str5);
                if (TextUtils.isEmpty(str5)) {
                    Logger.w("InAppTplHelper", "template url is Empty! Give up to download!");
                    z = false;
                } else {
                    String a2 = cn.jpush.android.w.a.a(str5, 5, 5000L);
                    boolean isEmpty = TextUtils.isEmpty(a2);
                    str = isEmpty ? "" : a2;
                    z = !isEmpty;
                }
                if (!z) {
                    Logger.w("InAppTplHelper", "NOTE: failed to download html page. Give up this.");
                    return null;
                }
                String str6 = cn.jpush.android.ad.c.a(context, "h5_tpls", 20) + str3 + ".html";
                Logger.d("InAppTplHelper", "download template success, will save to local of path: " + str6);
                if (cn.jpush.android.ad.c.b(str6, str)) {
                    dVar.bd = "file://" + str6;
                    Logger.d("InAppTplHelper", "cache h5 template to local success, templateId: " + str3 + ", path: " + dVar.bd);
                    a.put(str3, cn.jpush.android.t.b.a(str3, str6, System.currentTimeMillis()));
                    a(context, a);
                } else {
                    dVar.bd = dVar.bi;
                }
            }
            if (dVar.bm.size() > 0) {
                Logger.d("InAppTplHelper", "template has image resource, start download image to local, images: " + dVar.bm.toString());
                ArrayList<String> a3 = a(dVar.bm, context, str5.substring(0, str5.lastIndexOf("/") + 1), str4);
                if (a3 == null) {
                    Logger.w("InAppTplHelper", "Load notify in-app message image resources failed, give up this in app!");
                    return null;
                }
                Logger.d("InAppTplHelper", "Load notify in-app message image succeed, webView will open cache!");
                JSONObject jSONObject = new JSONObject(dVar.bk);
                while (i < a3.size()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("in_pic_path");
                    int i2 = i + 1;
                    sb.append(i2);
                    jSONObject.put(sb.toString(), a3.get(i));
                    i = i2;
                }
                dVar.bk = jSONObject.toString();
                Logger.d("InAppTplHelper", "http image resources replace local path, new templateData: " + dVar.bk);
            } else {
                Logger.d("InAppTplHelper", "template no image resource.");
            }
        } catch (Throwable unused) {
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062 A[Catch: all -> 0x00b4, TryCatch #2 {all -> 0x00d0, blocks: (B:3:0x0006, B:20:0x00bb, B:5:0x000c, B:7:0x0028, B:12:0x0037, B:14:0x0062, B:16:0x0097, B:11:0x0033), top: B:26:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0097 A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #2 {all -> 0x00d0, blocks: (B:3:0x0006, B:20:0x00bb, B:5:0x000c, B:7:0x0028, B:12:0x0037, B:14:0x0062, B:16:0x0097, B:11:0x0033), top: B:26:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(Context context, String str, String str2) {
        String a;
        boolean a2;
        try {
            byte[] a3 = cn.jpush.android.w.a.a(str, 3, 3145728, true);
            if (a3 == null) {
                Logger.w("InAppTplHelper", "download image resource failed, path: " + str);
                return null;
            }
            Logger.d("InAppTplHelper", "download image resource success, path: " + str);
            if (!str.startsWith(JPushConstants.HTTP_PRE) && !str.startsWith(JPushConstants.HTTPS_PRE)) {
                a = str;
                StringBuilder sb = new StringBuilder();
                sb.append(cn.jpush.android.ad.c.a(context, "j_in_app_" + str2, 0, true));
                sb.append(a);
                String sb2 = sb.toString();
                a2 = cn.jpush.android.ad.c.a(sb2, a3);
                if (a2) {
                    Logger.v("InAppTplHelper", "Succeed to load image - " + sb2 + ", cache local status: " + a2);
                    return null;
                }
                Logger.d("InAppTplHelper", "download image resource cache to local success, path: " + sb2);
                Logger.d("InAppTplHelper", "download image resource cache to local success, Uri.fromFile: " + Uri.fromFile(new File(a)));
                e.a(sb2, str);
                return sb2;
            }
            a = cn.jpush.android.ad.c.a(str, true);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cn.jpush.android.ad.c.a(context, "j_in_app_" + str2, 0, true));
            sb3.append(a);
            String sb22 = sb3.toString();
            a2 = cn.jpush.android.ad.c.a(sb22, a3);
            if (a2) {
            }
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "load h5 template image resource failed, " + th.getMessage());
            return null;
        }
    }

    private static ArrayList<String> a(ArrayList<String> arrayList, Context context, String str, String str2) {
        return a(arrayList, context, str, str2, true);
    }

    private static ArrayList<String> a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) {
        String str3;
        String str4;
        ArrayList<String> arrayList2 = new ArrayList<>();
        Logger.v("InAppTplHelper", "action:loadH5TemplateImageResources - urlPrefix:" + str);
        boolean z2 = false;
        try {
            boolean z3 = true;
            if (!cn.jpush.android.ad.a.c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
                z2 = true;
            } else {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (TextUtils.isEmpty(next) || next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                        str3 = next;
                    } else {
                        str3 = str + next;
                    }
                    if (cn.jpush.android.ad.a.a(str3, false)) {
                        byte[] a = cn.jpush.android.w.a.a(str3, 3, 1048576);
                        if (a != null) {
                            Logger.d("InAppTplHelper", "download image resource success, path: " + next);
                            if (next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                                next = cn.jpush.android.ad.c.a(next, false);
                            }
                            String str5 = cn.jpush.android.ad.c.a(context, "h5_noti_imgs", 0, z) + next;
                            boolean a2 = cn.jpush.android.ad.c.a(str5, a);
                            if (a2) {
                                arrayList2.add(str5);
                                Logger.d("InAppTplHelper", "download image resource cache to local success, path: " + str5);
                            }
                            Logger.v("InAppTplHelper", "Succeed to load image - " + str5 + ", cache local status: " + a2);
                        } else {
                            str4 = "download image resource failed, path: " + str3;
                        }
                    } else {
                        str4 = "image url " + str3 + " is not image url";
                    }
                    Logger.w("InAppTplHelper", str4);
                    z3 = false;
                }
                Logger.i("InAppTplHelper", "template image resource download completed. local image list: " + arrayList2.toString());
                z2 = z3;
            }
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "load h5 template image resource failed, " + th.getMessage());
        }
        if (z2) {
            return arrayList2;
        }
        return null;
    }

    private static LinkedHashMap<String, cn.jpush.android.t.b> a(Context context) {
        LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap = new LinkedHashMap<>();
        if (context == null) {
            Logger.w("InAppTplHelper", "readTemplateConfig context is null");
            return linkedHashMap;
        }
        FileInputStream fileInputStream = null;
        try {
            File a = cn.jpush.android.ad.c.a(context, "tpl.cache");
            if (a != null && a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(new String(m.a((InputStream) fileInputStream2)));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        cn.jpush.android.t.b a2 = cn.jpush.android.t.b.a(jSONObject.getJSONObject(keys.next()));
                        if (a2 != null) {
                            linkedHashMap.put(a2.a, a2);
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.w("InAppTplHelper", "readTemplateConfig failed, " + th.getMessage());
                        return linkedHashMap;
                    } finally {
                        m.a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LinkedHashMap<String, cn.jpush.android.t.b> a(LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap) {
        LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap2 = new LinkedHashMap<>();
        try {
            ArrayList<Map.Entry> arrayList = new ArrayList(linkedHashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, cn.jpush.android.t.b>>() { // from class: cn.jpush.android.r.c.1
                @Override // java.util.Comparator
                /* renamed from: a */
                public int compare(Map.Entry<String, cn.jpush.android.t.b> entry, Map.Entry<String, cn.jpush.android.t.b> entry2) {
                    if (entry2.getValue().c > entry.getValue().c) {
                        return 1;
                    }
                    return entry2.getValue().c < entry.getValue().c ? -1 : 0;
                }
            });
            for (Map.Entry entry : arrayList) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "sortHashMap failed, " + th.getMessage());
        }
        return linkedHashMap2;
    }

    private static void a(Context context, LinkedHashMap<String, cn.jpush.android.t.b> linkedHashMap) {
        try {
            File a = cn.jpush.android.ad.c.a(context, "tpl.cache");
            if (a == null) {
                Logger.w("InAppTplHelper", "saveTemplateConfig file is null");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (linkedHashMap.size() > 20) {
                linkedHashMap = a(linkedHashMap);
            }
            int i = 0;
            for (Map.Entry<String, cn.jpush.android.t.b> entry : linkedHashMap.entrySet()) {
                cn.jpush.android.t.b value = entry.getValue();
                if (i < 20) {
                    jSONObject.put(entry.getKey(), value.a());
                } else {
                    String str = value.b;
                    File file = new File(str);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                        Logger.d("InAppTplHelper", "exceed max template cache count, delete old template file: " + str + ", maxCacheCount: 20");
                    }
                }
                i++;
            }
            Logger.d("InAppTplHelper", "[saveTemplateConfig] template config info: " + jSONObject.toString() + ", templateSize: " + linkedHashMap.values().size());
            cn.jpush.android.ad.c.a(a.getAbsolutePath(), jSONObject.toString());
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "saveTemplateConfig failed, " + th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5 A[Catch: all -> 0x011a, TryCatch #0 {all -> 0x011a, blocks: (B:3:0x000d, B:6:0x0022, B:8:0x002c, B:10:0x0046, B:12:0x004c, B:14:0x006c, B:16:0x0072, B:22:0x0091, B:24:0x0095, B:26:0x009b, B:28:0x00a5, B:30:0x00af, B:32:0x00c9, B:34:0x00d0, B:36:0x00f0, B:38:0x00f6, B:43:0x0113, B:39:0x00fb, B:17:0x0077, B:19:0x007b), top: B:48:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113 A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #0 {all -> 0x011a, blocks: (B:3:0x000d, B:6:0x0022, B:8:0x002c, B:10:0x0046, B:12:0x004c, B:14:0x006c, B:16:0x0072, B:22:0x0091, B:24:0x0095, B:26:0x009b, B:28:0x00a5, B:30:0x00af, B:32:0x00c9, B:34:0x00d0, B:36:0x00f0, B:38:0x00f6, B:43:0x0113, B:39:0x00fb, B:17:0x0077, B:19:0x007b), top: B:48:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cn.jpush.android.d.d b(Context context, cn.jpush.android.d.d dVar) {
        JSONObject jSONObject;
        boolean z;
        boolean z2;
        JSONObject jSONObject2;
        try {
            jSONObject = new JSONObject(dVar.i);
        } catch (Throwable th) {
            Logger.w("InAppTplHelper", "load  image resource failed, " + th.getMessage());
        }
        if (jSONObject.has("image")) {
            String optString = jSONObject.optString("image");
            if (!TextUtils.isEmpty(optString)) {
                Logger.d("InAppTplHelper", "handleImage path: " + optString);
                if (optString.startsWith("http")) {
                    if (cn.jpush.android.ad.a.a(optString, true)) {
                        String a = a(context, optString, dVar.d);
                        Logger.d("InAppTplHelper", "handleImage downImage: " + a);
                        if (TextUtils.isEmpty(a)) {
                            b(context, optString, dVar.d);
                            return null;
                        }
                        jSONObject.put("image", a);
                        z = true;
                        if (10 == dVar.bs && jSONObject.has("banner")) {
                            jSONObject2 = jSONObject.getJSONObject("banner");
                            if (jSONObject2.has("small_image")) {
                                String optString2 = jSONObject2.optString("small_image");
                                if (!TextUtils.isEmpty(optString2)) {
                                    Logger.d("InAppTplHelper", "handleImage small path: " + optString2);
                                    if (optString2.startsWith("http")) {
                                        if (!cn.jpush.android.ad.a.a(optString2, true)) {
                                            cn.jpush.android.helper.c.a(context, dVar.d, 3008L, 4);
                                            Logger.d("InAppTplHelper", "handleImage small  path  is not image so delete cache message");
                                            cn.jpush.android.p.b.a().c(dVar.d);
                                            return null;
                                        }
                                        String a2 = a(context, optString2, dVar.d);
                                        Logger.d("InAppTplHelper", "handleImage  small downImage: " + a2);
                                        if (TextUtils.isEmpty(a2)) {
                                            b(context, optString2, dVar.d);
                                            return null;
                                        }
                                        jSONObject2.put("small_image", a2);
                                        z2 = true;
                                        if (z2) {
                                            dVar.i = jSONObject.toString();
                                        }
                                        return dVar;
                                    }
                                }
                            }
                        }
                        z2 = z;
                        if (z2) {
                        }
                        return dVar;
                    } else if (10 != dVar.bs) {
                        Logger.d("InAppTplHelper", "handleImage path  is not image so delete cache message");
                        cn.jpush.android.helper.c.a(context, dVar.d, 3008L, 4);
                        cn.jpush.android.p.b.a().c(dVar.d);
                        return null;
                    }
                }
            }
        }
        z = false;
        if (10 == dVar.bs) {
            jSONObject2 = jSONObject.getJSONObject("banner");
            if (jSONObject2.has("small_image")) {
            }
        }
        z2 = z;
        if (z2) {
        }
        return dVar;
    }

    private static void b(Context context, String str, String str2) {
        Logger.d("InAppTplHelper", "handleImage   downImage is null ");
        String a = cn.jpush.android.w.a.a(str);
        Logger.d("InAppTplHelper", "handleImage   downImage is null,errorCode= " + a);
        if (!TextUtils.isEmpty(a)) {
            Logger.d("InAppTplHelper", "downImage fail by network,so save it,wait network change good to show ");
            cn.jpush.android.w.a.b(str);
            return;
        }
        Logger.d("InAppTplHelper", "downImage fail by other reason，so delete message");
        cn.jpush.android.helper.c.a(context, str2, 3008L, 4);
        cn.jpush.android.p.b.a().c(str2);
    }
}