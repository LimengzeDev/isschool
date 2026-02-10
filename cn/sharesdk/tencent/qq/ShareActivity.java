package cn.sharesdk.tencent.qq;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.LinearLayout;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.ShareSDKFileProvider;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.mob.MobSDK;
import com.mob.tools.FakeActivity;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ShareActivity extends FakeActivity {
    private static final List<String> OPEN_MINI_APP_TYPES = Arrays.asList("develop", "trial", "release");
    private static final String QQ_PACKAGE_NAME = "com.tencent.mobileqq";
    private static final int START_ACTIVITY_CODE = 256;
    private String appId;
    private PlatformActionListener listener;
    private Platform platform;
    private String uriScheme;

    public void setPlatformActionListener(Platform platform, PlatformActionListener platformActionListener) {
        this.platform = platform;
        this.listener = platformActionListener;
    }

    public void setAppId(String str) {
        this.uriScheme = "tencent" + str;
        this.appId = str;
    }

    public void onCreate() {
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity onCreate");
        try {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            linearLayout.setOrientation(1);
            this.activity.setContentView(linearLayout);
        } catch (Exception e) {
            SSDKLog.b().a(e);
        }
        Bundle extras = this.activity.getIntent().getExtras();
        final String string = extras.getString("title");
        final String string2 = extras.getString("titleUrl");
        final String string3 = extras.getString("summary");
        final String string4 = extras.getString("imageUrl");
        final String string5 = extras.getString("musicUrl");
        final String string6 = extras.getString("appId");
        final int i = extras.getInt("hidden");
        final String string7 = extras.getString("imagePath");
        final String string8 = extras.getString("mini_program_appid");
        final String string9 = extras.getString("mini_program_path");
        final String string10 = extras.getString("mini_program_type");
        final int i2 = extras.getInt("share_type");
        try {
            DH.requester(MobSDK.getContext()).getAppName().getPInfoForce(true, QQ_PACKAGE_NAME, 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.ShareActivity.1
                /* JADX WARN: Type inference failed for: r0v18, types: [cn.sharesdk.tencent.qq.ShareActivity$1$1] */
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        final String appName = dHResponse.getAppName();
                        int i3 = i2;
                        if (i3 == 15) {
                            if (ShareActivity.this.resultCompareVersion("8.0.8", dHResponse.getPInfoForce(new int[0]).versionName) < 0) {
                                if (ShareActivity.this.listener != null) {
                                    ShareActivity.this.listener.onError(ShareActivity.this.platform, 9, new Throwable("808以下不支持分享小程序"));
                                    return;
                                }
                                return;
                            }
                            ShareActivity.this.shareMiniProgram(string, string2, string3, string4, string7, string5, appName, string6, i, string8, string9, string10, i2);
                            if (ShareActivity.this.listener != null) {
                                ShareActivity.this.listener.onComplete(ShareActivity.this.platform, 9, new HashMap<>());
                            }
                        } else if (i3 == 22) {
                            if (TextUtils.isEmpty(string8)) {
                                if (ShareActivity.this.listener != null) {
                                    ShareActivity.this.listener.onError(ShareActivity.this.platform, 9, new Throwable("Result is MINIAPP_ID_EMPTY : -1"));
                                }
                            } else if (!ShareActivity.OPEN_MINI_APP_TYPES.contains(string10)) {
                                if (ShareActivity.this.listener != null) {
                                    ShareActivity.this.listener.onError(ShareActivity.this.platform, 9, new Throwable("Result is MINIAPP_VERSION_WRONG : -7"));
                                }
                            } else if (ShareActivity.this.resultCompareVersion("8.1.8", dHResponse.getPInfoForce(new int[0]).versionName) < 0) {
                                if (ShareActivity.this.listener != null) {
                                    ShareActivity.this.listener.onError(ShareActivity.this.platform, 9, new Throwable("Result is MINIAPP_SHOULD_DOWNLOAD : -2"));
                                }
                            } else {
                                ShareActivity.this.openMiniProgram(string8, string9, string10);
                                if (ShareActivity.this.listener != null) {
                                    ShareActivity.this.listener.onComplete(ShareActivity.this.platform, 9, new HashMap<>());
                                }
                            }
                        } else if (!TextUtils.isEmpty(string8) || !TextUtils.isEmpty(string9) || !TextUtils.isEmpty(string10) || !TextUtils.isEmpty(string) || !TextUtils.isEmpty(string3) || !TextUtils.isEmpty(string2) || ((!TextUtils.isEmpty(string7) && new File(string7).exists()) || TextUtils.isEmpty(string4))) {
                            ShareActivity.this.advancedShare(string, string2, string3, string4, string7, string5, appName, string6, i, string8, string9, string10, i2);
                        } else {
                            new Thread() { // from class: cn.sharesdk.tencent.qq.ShareActivity.1.1
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    try {
                                        String downloadBitmap = BitmapHelper.downloadBitmap(ShareActivity.this.activity, string4);
                                        SSDKLog b = SSDKLog.b();
                                        b.a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity path: " + downloadBitmap);
                                        ShareActivity.this.advancedShare(string, string2, string3, string4, downloadBitmap, string5, appName, string6, i, string8, string9, string10, i2);
                                    }
                                }
                            }.start();
                        }
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                    }
                }
            });
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openMiniProgram(final String str, final String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this.platform, 9, new Throwable("miniAppId or miniPath or miniType is null"));
                return;
            }
            return;
        }
        DH.requester(MobSDK.getContext()).getAInfoForPkg(DH.SyncMtd.getPackageName(), 128).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.ShareActivity.2
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[0]);
                    if (aInfoForPkg == null) {
                        SSDKLog.b().a("ainfo null", new Object[0]);
                        return;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(String.format("mqqapi://connect_miniapp/launch?app_type=%1$s&mini_app_id=%2$s&version=1&src_type=app&app_name=%3$s&app_id=%4$s&src_id=%5$s&mini_app_path=%6$s&mini_app_type=%7$s&open_id=%8$s", "mini_program_or_game", str, ShareActivity.encodeToString(aInfoForPkg.sourceDir), ShareActivity.encodeToString(ShareActivity.this.appId), "21", ShareActivity.encodeToString(str2), ShareActivity.encodeToString(str3), ShareActivity.encodeToString(""))));
                    intent.putExtra("pkg_name", DH.SyncMtd.getPackageName());
                    ShareActivity.this.activity.startActivity(intent);
                    if (Build.VERSION.SDK_INT >= 28) {
                        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity Build.VERSION.SDK_INT >= 28 activity.finish ");
                        ShareActivity.this.activity.finish();
                    }
                } catch (Throwable th) {
                    if (ShareActivity.this.listener != null) {
                        ShareActivity.this.listener.onError(ShareActivity.this.platform, 9, th);
                    }
                    SSDKLog b = SSDKLog.b();
                    b.a(OnekeyShare.SHARESDK_TAG, " QQ openMiniProgram catch " + th);
                    ShareActivity.this.activity.finish();
                }
            }
        });
    }

    public static String encodeToString(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Base64.encodeToString(str.getBytes("UTF-8"), 2);
            } catch (Throwable th) {
                SSDKLog b = SSDKLog.b();
                b.a("QQ convert2Base64String exception: " + th, new Object[0]);
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareMiniProgram(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, int i2) {
        advancedShare(str, str2, str3, str4, str5, str6, str7, str8, i, str9, str10, str11, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void advancedShare(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, int i2) {
        String shareScheme = getShareScheme(str, str2, str3, str4, str5, str6, str7, str8, i, str9, str10, str11, i2);
        final Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(shareScheme));
        SSDKLog b = SSDKLog.b();
        b.a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity advancedShare scheme: " + shareScheme);
        try {
            getQQClientVersion(new ShareSDKCallback<int[]>() { // from class: cn.sharesdk.tencent.qq.ShareActivity.3
                @Override // cn.sharesdk.framework.ShareSDKCallback
                /* renamed from: a */
                public void onCallback(int[] iArr) {
                    ReceiveActivity.setUriScheme(ShareActivity.this.uriScheme);
                    ReceiveActivity.setPlatformActionListener(ShareActivity.this.listener);
                    if (iArr.length <= 1 || (iArr[0] < 4 && iArr[1] < 6)) {
                        intent.putExtra("key_request_code", 0);
                    }
                    intent.putExtra("pkg_name", ShareActivity.this.activity.getPackageName());
                    ShareActivity.this.activity.startActivityForResult(intent, 256);
                    if (Build.VERSION.SDK_INT >= 28) {
                        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity Build.VERSION.SDK_INT >= 28 activity.finish ");
                        ShareActivity.this.activity.finish();
                    }
                }
            });
        } catch (Throwable th) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this.platform, 9, th);
            }
            SSDKLog b2 = SSDKLog.b();
            b2.a(OnekeyShare.SHARESDK_TAG, " QQ ShareActivity catch " + th);
            this.activity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getShareScheme(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, int i2) {
        String str12;
        String str13;
        String str14;
        String str15 = "";
        if (!TextUtils.isEmpty(str4)) {
            if (TextUtils.isEmpty(str5)) {
                if (str4.startsWith(com.alipay.sdk.cons.b.a)) {
                    try {
                        str14 = BitmapHelper.downloadBitmap(this.activity, str4);
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        str14 = null;
                        str15 = str4;
                    }
                    str12 = str14;
                    String str16 = "mqqapi://share/to_fri?src_type=app&version=1&file_type=news";
                    if (!TextUtils.isEmpty(str15)) {
                        str16 = "mqqapi://share/to_fri?src_type=app&version=1&file_type=news&image_url=" + Base64.encodeToString(str15.getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        str16 = str16 + "&title=" + Base64.encodeToString(str.getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        str16 = str16 + "&description=" + Base64.encodeToString(str3.getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        if (str7.length() > 20) {
                            str13 = str7.substring(0, 20) + "...";
                        } else {
                            str13 = str7;
                        }
                        str16 = str16 + "&app_name=" + Base64.encodeToString(str13.getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str8)) {
                        str16 = str16 + "&share_id=" + str8;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        str16 = str16 + "&url=" + Base64.encodeToString(str2.getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        str16 = str16 + "&share_qq_ext_str=" + Base64.encodeToString(str3.getBytes(), 2);
                    }
                    if (i2 == 15) {
                        if (!TextUtils.isEmpty(str9) && !TextUtils.isEmpty(str10)) {
                            str16 = str16 + "&req_type=" + Base64.encodeToString("7".getBytes(), 2);
                        }
                        if (!TextUtils.isEmpty(str9)) {
                            str16 = str16 + "&mini_program_appid=" + Base64.encodeToString(str9.getBytes(), 2);
                        }
                        if (!TextUtils.isEmpty(str10)) {
                            str16 = str16 + "&mini_program_path=" + Base64.encodeToString(str10.getBytes(), 2);
                        }
                        if (!TextUtils.isEmpty(str11)) {
                            str16 = str16 + "&mini_program_type=" + Base64.encodeToString(str11.getBytes(), 2);
                        }
                    } else if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str12)) {
                        str16 = str16 + "&req_type=" + Base64.encodeToString("5".getBytes(), 2);
                    } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2)) {
                        str16 = str16 + "&req_type=" + Base64.encodeToString("6".getBytes(), 2);
                    } else if (!TextUtils.isEmpty(str6)) {
                        str16 = (str16 + "&req_type=" + Base64.encodeToString("2".getBytes(), 2)) + "&audioUrl=" + Base64.encodeToString(str6.getBytes(), 2);
                    } else {
                        str16 = str16 + "&req_type=" + Base64.encodeToString("1".getBytes(), 2);
                    }
                    if (!TextUtils.isEmpty(str12)) {
                        try {
                            File file = new File(str12);
                            Uri a = ShareSDKFileProvider.a(MobSDK.getContext(), MobSDK.getContext().getPackageName() + ".cn.sharesdk.ShareSDKFileProvider", file);
                            MobSDK.getContext().grantUriPermission(QQ_PACKAGE_NAME, a, 3);
                            MobSDK.getContext().grantUriPermission("com.tencent.tim", a, 3);
                            str16 = str16 + "&file_uri=" + Base64.encodeToString(a.toString().getBytes(), 2);
                        } catch (Exception e) {
                            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "doShareToQQ() getUriForFile exception:" + e);
                        }
                    }
                    if (!TextUtils.isEmpty(str12)) {
                        str16 = str16 + "&file_data=" + Base64.encodeToString(str12.getBytes(), 2);
                    }
                    String str17 = i == 1 ? "10" : "00";
                    String str18 = str16 + "&cflag=" + Base64.encodeToString(str17.getBytes(), 2);
                    SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ share params: " + str18);
                    return str18;
                }
            } else {
                str12 = str5;
                String str162 = "mqqapi://share/to_fri?src_type=app&version=1&file_type=news";
                if (!TextUtils.isEmpty(str15)) {
                }
                if (!TextUtils.isEmpty(str)) {
                }
                if (!TextUtils.isEmpty(str3)) {
                }
                if (!TextUtils.isEmpty(str7)) {
                }
                if (!TextUtils.isEmpty(str8)) {
                }
                if (!TextUtils.isEmpty(str2)) {
                }
                if (!TextUtils.isEmpty(str3)) {
                }
                if (i2 == 15) {
                }
                if (!TextUtils.isEmpty(str12)) {
                }
                if (!TextUtils.isEmpty(str12)) {
                }
                if (i == 1) {
                }
                String str182 = str162 + "&cflag=" + Base64.encodeToString(str17.getBytes(), 2);
                SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ share params: " + str182);
                return str182;
            }
        }
        str15 = str4;
        str12 = str5;
        String str1622 = "mqqapi://share/to_fri?src_type=app&version=1&file_type=news";
        if (!TextUtils.isEmpty(str15)) {
        }
        if (!TextUtils.isEmpty(str)) {
        }
        if (!TextUtils.isEmpty(str3)) {
        }
        if (!TextUtils.isEmpty(str7)) {
        }
        if (!TextUtils.isEmpty(str8)) {
        }
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!TextUtils.isEmpty(str3)) {
        }
        if (i2 == 15) {
        }
        if (!TextUtils.isEmpty(str12)) {
        }
        if (!TextUtils.isEmpty(str12)) {
        }
        if (i == 1) {
        }
        String str1822 = str1622 + "&cflag=" + Base64.encodeToString(str17.getBytes(), 2);
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "QQ share params: " + str1822);
        return str1822;
    }

    private void getQQClientVersion(final ShareSDKCallback<int[]> shareSDKCallback) {
        try {
            DH.requester(MobSDK.getContext()).getPInfoForce(true, QQ_PACKAGE_NAME, 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.ShareActivity.4
                public void onResponse(DH.DHResponse dHResponse) {
                    String str;
                    try {
                        str = dHResponse.getPInfoForce(new int[0]).versionName;
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        str = "0";
                    }
                    String[] split = str.split("\\.");
                    int length = split.length;
                    int[] iArr = new int[length];
                    for (int i = 0; i < length; i++) {
                        try {
                            iArr[i] = ResHelper.parseInt(split[i]);
                        } catch (Throwable th2) {
                            SSDKLog.b().a(th2);
                            iArr[i] = 0;
                        }
                    }
                    ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                    if (shareSDKCallback2 != null) {
                        shareSDKCallback2.onCallback(iArr);
                    }
                }
            });
        } catch (Throwable unused) {
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(new int[]{0});
            }
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 256 && i2 == 0 && Build.VERSION.SDK_INT < 28) {
            this.listener.onCancel(this.platform, 9);
        }
        this.activity.finish();
    }

    public int resultCompareVersion(String str, String str2) {
        return compareVersion(str2, str);
    }

    public static int compareVersion(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null || str2 != null) {
            if (str != null || str2 == null) {
                String[] split = str.split("\\.");
                String[] split2 = str2.split("\\.");
                int i = 0;
                while (i < split.length && i < split2.length) {
                    try {
                        int parseInt = Integer.parseInt(split[i]);
                        int parseInt2 = Integer.parseInt(split2[i]);
                        if (parseInt < parseInt2) {
                            return -1;
                        }
                        if (parseInt > parseInt2) {
                            return 1;
                        }
                        i++;
                    } catch (NumberFormatException unused) {
                        return str.compareTo(str2);
                    }
                }
                if (split.length > i) {
                    return 1;
                }
                return split2.length > i ? -1 : 0;
            }
            return -1;
        }
        return 1;
    }
}