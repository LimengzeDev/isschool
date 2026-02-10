package cn.jiguang.bq;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.f.g;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alipay.sdk.util.l;
import com.example.is.BuildConfig;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

public class a {
    public static String a;
    private static final String b;
    private static final String c;
    private static LinkedList<String> d;

    static {
        String b2 = cn.jiguang.cn.d.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 38, 124, 97, 69, 83, 113, 38, 117, Byte.MAX_VALUE, 31, 87, 112, 39, 122, 124, 95, 80, 106});
        b = b2;
        String b3 = cn.jiguang.cn.d.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 69, 42, 109, 33, 36, 84, 21, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 117, 101, 121, 97, 67});
        c = b3;
        a = "";
        LinkedList<String> linkedList = new LinkedList<>();
        d = linkedList;
        linkedList.clear();
        d.add(b2);
        d.add(b3);
    }

    public static String a(Context context, String str) {
        String a2;
        try {
            a2 = cn.jiguang.bk.a.a(context);
        } catch (Throwable th) {
            d.i("LogFileHelper", "getUploadToken error is " + th.getMessage());
        }
        if (TextUtils.isEmpty(a2)) {
            d.i("LogFileHelper", "request upload token failed because can't get appKey");
            return "";
        }
        g.a(context, d);
        Iterator<String> it = d.iterator();
        while (it.hasNext()) {
            String next = it.next();
            long f = cn.jiguang.d.a.f(context);
            if (f == 0) {
                d.i("LogFileHelper", "request l config failed because can't get uid");
                return null;
            }
            String i = cn.jiguang.d.a.i(context);
            if (TextUtils.isEmpty(i)) {
                d.i("LogFileHelper", "request l config failed because need register first");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.alipay.sdk.sys.a.f, a2);
            jSONObject.put("uid", f);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            jSONObject.put("key", str);
            String upperCase = g.e(i).toUpperCase();
            String upperCase2 = g.e(f + upperCase).toUpperCase();
            if (TextUtils.isEmpty(upperCase2)) {
                return null;
            }
            String encodeToString = Base64.encodeToString((f + ":" + upperCase2).getBytes(), 10);
            if (TextUtils.isEmpty(encodeToString)) {
                return null;
            }
            d.c("LogFileHelper", "url:" + next + ", param json:" + jSONObject.toString());
            HttpRequest httpRequest = new HttpRequest(next);
            httpRequest.setRequestProperty("Content-Type", "application/json");
            httpRequest.setRequestProperty("Accept", "application/json");
            httpRequest.setRequestProperty("X-Http-Platform", BuildConfig.DEVICE_TYPE);
            httpRequest.setRequestProperty("X-Http-Appkey", a2);
            httpRequest.setRequestProperty("Authorization", "Basic " + encodeToString);
            httpRequest.setRequestProperty("Charset", "UTF-8");
            httpRequest.setBody(jSONObject.toString());
            HttpResponse httpPost = HttpUtils.httpPost(context, httpRequest);
            int responseCode = httpPost.getResponseCode();
            d.c("LogFileHelper", "responseCode:" + responseCode);
            if (200 == responseCode) {
                String responseBody = httpPost.getResponseBody();
                d.c("LogFileHelper", "responseBody:" + responseBody);
                if (TextUtils.isEmpty(responseBody)) {
                    continue;
                } else {
                    d.c("LogFileHelper", "request upload token success,response body:" + responseBody);
                    JSONObject jSONObject2 = new JSONObject(responseBody);
                    if (jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                        return jSONObject2.optJSONObject("data") != null ? jSONObject2.optJSONObject("data").optString("uploadPreSignedURL") : "";
                    }
                    d.i("LogFileHelper", "start to open log ");
                    a(context, false, "", jSONObject2.optString("content"));
                }
            }
        }
        return "";
    }

    public static void a(final Context context) {
        if (context == null) {
            return;
        }
        int intValue = ((Integer) cn.jiguang.g.b.a(context, cn.jiguang.g.a.aj())).intValue();
        if (intValue <= 10) {
            intValue = 10;
        }
        cn.jiguang.cm.d.a("DELAY_TASK", new cn.jiguang.cm.b() { // from class: cn.jiguang.bq.a.1
            @Override // cn.jiguang.cm.b
            public void a() {
                String str;
                try {
                    long f = cn.jiguang.d.a.f(context);
                    if (f == 0) {
                        return;
                    }
                    String str2 = context.getFilesDir() + File.separator + c.a + File.separator;
                    File file = new File(str2 + c.b);
                    if (!file.getParentFile().exists()) {
                        d.c("LogFileHelper", "there is no log file dir!");
                        return;
                    }
                    if (file.exists() && file.length() != 0) {
                        String o = cn.jiguang.f.a.o(context);
                        String str3 = "android-" + o + "-" + f + ".aes";
                        File file2 = new File(str2 + str3);
                        if (file2.exists()) {
                            file2.delete();
                            file2.createNewFile();
                            str = " repeat Create aesFile : " + file2.getName();
                        } else {
                            file2.createNewFile();
                            str = "Create aesFile : " + file2.getName();
                        }
                        d.a("LogFileHelper", str);
                        cn.jiguang.br.a.a(cn.jiguang.bk.a.a(context), file, file2);
                        if (file2.length() == 0) {
                            d.c("LogFileHelper", "aesFile encrypt fail");
                            file2.delete();
                            return;
                        }
                        String a2 = a.a(context, str3);
                        if (TextUtils.isEmpty(a2)) {
                            d.c("LogFileHelper", "getUploadToken url is empty");
                            file2.delete();
                            return;
                        }
                        boolean a3 = cn.jiguang.br.b.a(context, a2, file2);
                        if (a3) {
                            file.delete();
                            a.a(context, a3, o, "");
                        }
                        file2.delete();
                        return;
                    }
                    d.c("LogFileHelper", "there is no log file to upload!");
                } catch (Throwable th) {
                    d.i("LogFileHelper", "startUpload error is " + th.getMessage());
                }
            }
        }, intValue * 1000);
    }

    public static void a(Context context, boolean z, String str, String str2) {
        if (((Boolean) cn.jiguang.g.b.a(context, cn.jiguang.g.a.T())).booleanValue()) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.jiguang.openlog");
            launchIntentForPackage.putExtra("uid", cn.jiguang.d.a.f(context));
            launchIntentForPackage.putExtra("appKey", cn.jiguang.bk.a.a(context));
            launchIntentForPackage.putExtra("appName", str);
            launchIntentForPackage.putExtra("content", str2);
            launchIntentForPackage.putExtra(l.c, z);
            context.startActivity(launchIntentForPackage);
        }
    }
}