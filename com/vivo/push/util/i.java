package com.vivo.push.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.tbs.reader.ITbsReader;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.util.Map;

/* compiled from: ConvertMsgToIntentImpl.java */
public final class i extends b {
    private int e = 0;

    @Override // com.vivo.push.util.b
    protected final int a() {
        return this.e;
    }

    @Override // com.vivo.push.util.b
    protected final Intent a(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        return b(context, insideNotificationItem, notifyArriveCallbackByUser);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.vivo.push.util.b
    public final PendingIntent a(Context context, Intent intent) {
        return PendingIntent.getActivity(context, (int) SystemClock.uptimeMillis(), intent, 201326592);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00df A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:3:0x0005, B:5:0x000b, B:8:0x0013, B:17:0x003b, B:43:0x011f, B:45:0x0135, B:19:0x0045, B:20:0x0062, B:22:0x007f, B:28:0x00a1, B:29:0x00b3, B:30:0x00bd, B:32:0x00c7, B:34:0x00d3, B:39:0x00df, B:40:0x0105, B:41:0x0115, B:46:0x014b, B:23:0x0084, B:25:0x009d), top: B:53:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105 A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:3:0x0005, B:5:0x000b, B:8:0x0013, B:17:0x003b, B:43:0x011f, B:45:0x0135, B:19:0x0045, B:20:0x0062, B:22:0x007f, B:28:0x00a1, B:29:0x00b3, B:30:0x00bd, B:32:0x00c7, B:34:0x00d3, B:39:0x00df, B:40:0x0105, B:41:0x0115, B:46:0x014b, B:23:0x0084, B:25:0x009d), top: B:53:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent b(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        String packageName;
        Intent a;
        int a2;
        try {
            packageName = context.getPackageName();
        } catch (Exception e) {
            t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient parsing error : " + e.getMessage());
            this.e = 2159;
        }
        if (insideNotificationItem != null && !TextUtils.isEmpty(packageName)) {
            t.d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient getSkipType ：：" + insideNotificationItem.getSkipType());
            int skipType = insideNotificationItem.getSkipType();
            boolean z = true;
            if (skipType == 1) {
                a = a(insideNotificationItem.getParams(), packageName, context);
            } else if (skipType == 2) {
                String skipContent = insideNotificationItem.getSkipContent();
                if (!TextUtils.isEmpty(skipContent)) {
                    String lowerCase = skipContent.toLowerCase();
                    if (!lowerCase.startsWith("http://")) {
                        if (lowerCase.startsWith("https://")) {
                        }
                    }
                    if (!z) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(skipContent));
                        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                        a(intent, insideNotificationItem.getParams());
                        t.d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient url urlAddr ::".concat(String.valueOf(skipContent)));
                        a = intent;
                    } else {
                        t.c(context, " 跳转参数不合法，打开网页地址不符合要求 通知未展示 2157");
                        t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient url not legal");
                        this.e = 2157;
                        a = null;
                    }
                }
                z = false;
                if (!z) {
                }
            } else if (skipType == 3) {
                String skipContent2 = insideNotificationItem.getSkipContent();
                t.d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient ：：" + insideNotificationItem.getSkipContent());
                if (notifyArriveCallbackByUser.getIntent() != null) {
                    t.d("AndroidTwelveNotifyClickIntentParam", "notifyArriveCallbackByUser.getIntent()   not null  ");
                    try {
                        a = notifyArriveCallbackByUser.getIntent();
                        a.setSelector(null);
                        a.setFlags(335544320);
                        b(a, insideNotificationItem.getParams());
                        a2 = a(a, packageName);
                    } catch (Exception e2) {
                        t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient open activity error : ".concat(String.valueOf(skipContent2)), e2);
                        this.e = 2158;
                    }
                    if (a2 > 0) {
                        this.e = a2;
                        a = null;
                    }
                } else {
                    t.d("AndroidTwelveNotifyClickIntentParam", "notifyArriveCallbackByUser.getIntent()   is null 根据skipcontent生成跳转参数 ");
                    a = a(skipContent2, packageName, insideNotificationItem, context);
                }
            } else if (skipType == 4) {
                String skipContent3 = insideNotificationItem.getSkipContent();
                t.d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient ：：" + insideNotificationItem.getSkipContent());
                a = a(skipContent3, packageName, insideNotificationItem, context);
            } else {
                t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient skip type error : intent null");
                this.e = 2159;
                a = null;
            }
            if (a != null) {
                a.putExtra("vivo_push_messageId", b());
                a.putExtra("command_type", "reflect_receiver");
                a(a, context);
                this.e = 0;
                return a;
            }
            t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient skip type error : " + insideNotificationItem.getSkipType());
            return null;
        }
        t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient notify == null");
        this.e = 2159;
        return null;
    }

    private Intent a(String str, String str2, InsideNotificationItem insideNotificationItem, Context context) {
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            parseUri.setSelector(null);
            parseUri.setPackage(str2);
            parseUri.setFlags(335544320);
            a(parseUri, insideNotificationItem.getParams());
            int a = a(parseUri, str2);
            if (a > 0) {
                this.e = a;
                t.c(context, " 落地页未找到，通知不展示：  " + this.e);
                return null;
            }
            return parseUri;
        } catch (Exception e) {
            t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient open activity error : ".concat(String.valueOf(str)), e);
            this.e = 2158;
            return null;
        }
    }

    private Intent a(Map<String, String> map, String str, Context context) {
        Intent intent = new Intent();
        intent.setPackage(str);
        try {
            intent = context.getPackageManager().getLaunchIntentForPackage(str);
            if (intent != null) {
                intent.setFlags(335544320);
                a(intent, map);
            } else {
                this.e = 2162;
                t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient LaunchIntent is null");
            }
        } catch (Exception e) {
            t.a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient LaunchIntent Exception" + e.getMessage());
        }
        return intent;
    }

    private static Intent a(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    private static Intent b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && !intent.hasExtra(entry.getKey())) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    private int a(Intent intent, String str) {
        int a = a(intent);
        t.d("AndroidTwelveNotifyClickIntentParam", "checkSkipContentParameterLegal canfindactivity code : ".concat(String.valueOf(a)));
        if (a != 0) {
            return a;
        }
        int b = b(intent, str);
        t.d("AndroidTwelveNotifyClickIntentParam", "checkSkipContentParameterLegal packagefit code : ".concat(String.valueOf(b)));
        if (b != 0) {
            return b;
        }
        return 0;
    }

    private int a(Intent intent) {
        if (intent.resolveActivityInfo(this.c.getPackageManager(), WXMediaMessage.THUMB_LENGTH_LIMIT) == null) {
            t.a("AndroidTwelveNotifyClickIntentParam", "activity is null  ");
            t.c(this.c, " 跳转参数对应的Activity找不到 通知不展示   2162");
            return 2162;
        }
        return 0;
    }

    private int b(Intent intent, String str) {
        if (intent == null || TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder("checkSkipContentPackageFit intent = : ");
            Object obj = intent;
            if (intent == null) {
                obj = "";
            }
            sb.append(obj);
            sb.append(" mPkgName = ");
            sb.append(str);
            t.a("AndroidTwelveNotifyClickIntentParam", sb.toString());
            return 2158;
        }
        try {
            String packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : intent.getPackage();
            if (TextUtils.isEmpty(packageName) || TextUtils.equals(str, packageName)) {
                return 0;
            }
            t.d("AndroidTwelveNotifyClickIntentParam", "activity component error : local pkgName is " + str + "; but remote pkgName is " + packageName);
            Context context = this.c;
            t.a(context, " 跳转参数对应的包名不是当前应用包名    local pkgName is " + str + "; but remote pkgName is " + packageName + " code =2813");
            return 2813;
        } catch (Exception e) {
            t.a("AndroidTwelveNotifyClickIntentParam", "checkSkipContentPackage open activity error :  error " + e.getMessage());
            return 2158;
        }
    }
}