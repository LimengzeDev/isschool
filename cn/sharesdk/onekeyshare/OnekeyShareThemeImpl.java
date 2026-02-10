package cn.sharesdk.onekeyshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.sharesdk.framework.CustomPlatform;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.QZone;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.company.NetSDK.FinalVar;
import com.mob.MobSDK;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.UIHandler;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class OnekeyShareThemeImpl implements PlatformActionListener, Handler.Callback {
    public PlatformActionListener callback = this;
    protected Context context;
    protected ArrayList<CustomerLogo> customerLogos;
    protected ShareContentCustomizeCallback customizeCallback;
    protected boolean dialogMode;
    protected boolean disableSSO;
    protected HashMap<String, String> hiddenPlatforms;
    protected HashMap<String, Object> shareParamsMap;
    protected boolean silent;

    protected abstract void showEditPage(Context context, Platform platform, Platform.ShareParams shareParams);

    protected abstract void showPlatformPage(Context context);

    public final void setDialogMode(boolean z) {
        this.dialogMode = z;
    }

    public final void setShareParamsMap(HashMap<String, Object> hashMap) {
        this.shareParamsMap = hashMap;
    }

    public final void setSilent(boolean z) {
        this.silent = z;
    }

    public final void setCustomerLogos(ArrayList<CustomerLogo> arrayList) {
        this.customerLogos = arrayList;
    }

    public final void setHiddenPlatforms(HashMap<String, String> hashMap) {
        this.hiddenPlatforms = hashMap;
    }

    public final void setPlatformActionListener(PlatformActionListener platformActionListener) {
        if (platformActionListener == null) {
            platformActionListener = this;
        }
        this.callback = platformActionListener;
    }

    public final void setShareContentCustomizeCallback(ShareContentCustomizeCallback shareContentCustomizeCallback) {
        this.customizeCallback = shareContentCustomizeCallback;
    }

    public final void disableSSO() {
        this.disableSSO = true;
    }

    public final void show(Context context) {
        this.context = context;
        if (this.shareParamsMap.containsKey(JThirdPlatFormInterface.KEY_PLATFORM)) {
            final Platform platform = null;
            try {
                platform = ShareSDK.getPlatform(String.valueOf(this.shareParamsMap.get(JThirdPlatFormInterface.KEY_PLATFORM)));
            } catch (Throwable unused) {
            }
            final boolean z = platform instanceof CustomPlatform;
            isUseClientToShare(platform, new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.1
                @Override // cn.sharesdk.framework.ShareSDKCallback
                public void onCallback(Boolean bool) {
                    if (!OnekeyShareThemeImpl.this.silent && !z && !bool.booleanValue()) {
                        OnekeyShareThemeImpl.this.prepareForEditPage(platform);
                    } else {
                        OnekeyShareThemeImpl.this.shareSilently(platform);
                    }
                }
            });
            return;
        }
        showPlatformPage(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void isUseClientToShare(Platform platform, final ShareSDKCallback<Boolean> shareSDKCallback) {
        if (platform == null) {
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(false);
                return;
            }
            return;
        }
        String name = platform.getName();
        if (SinaWeibo.NAME.equals(name) || Wechat.NAME.equals(name) || WechatMoments.NAME.equals(name) || "WechatFavorite".equals(name) || "ShortMessage".equals(name) || FinalVar.CFG_CMD_EMAIL.equals(name) || "Qzone".equals(name) || QQ.NAME.equals(name) || "Pinterest".equals(name) || "Instagram".equals(name) || "Yixin".equals(name) || "YixinMoments".equals(name) || QZone.NAME.equals(name) || "Mingdao".equals(name) || "Line".equals(name) || "KakaoStory".equals(name) || "KakaoTalk".equals(name) || "Bluetooth".equals(name) || "WhatsApp".equals(name) || "BaiduTieba".equals(name) || "Laiwang".equals(name) || "LaiwangMoments".equals(name) || "Alipay".equals(name) || "AlipayMoments".equals(name) || "FacebookMessenger".equals(name) || "GooglePlus".equals(name) || "Dingding".equals(name) || "Youtube".equals(name) || "Meipai".equals(name) || "Telegram".equals(name) || "Douyin".equals(name) || "Oasis".equals(name) || "Tiktok".equals(name) || "Pocket".equals(name)) {
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(true);
            }
        } else if ("Evernote".equals(name)) {
            if ("true".equals(platform.getDevinfo("ShareByAppClient"))) {
                if (shareSDKCallback != null) {
                    shareSDKCallback.onCallback(true);
                }
            } else if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(false);
            }
        } else if ("Facebook".equals(name)) {
            final boolean equals = "true".equals(platform.getDevinfo("ShareByAppClient"));
            platform.isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.2
                @Override // cn.sharesdk.framework.ShareSDKCallback
                public void onCallback(Boolean bool) {
                    if (equals && bool.booleanValue()) {
                        ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                        if (shareSDKCallback2 != null) {
                            shareSDKCallback2.onCallback(true);
                        }
                    } else if (OnekeyShareThemeImpl.this.shareParamsMap.containsKey("url") && !TextUtils.isEmpty((String) OnekeyShareThemeImpl.this.shareParamsMap.get("url"))) {
                        ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                        if (shareSDKCallback3 != null) {
                            shareSDKCallback3.onCallback(true);
                        }
                    } else {
                        ShareSDKCallback shareSDKCallback4 = shareSDKCallback;
                        if (shareSDKCallback4 != null) {
                            shareSDKCallback4.onCallback(false);
                        }
                    }
                }
            });
        } else if ("LinkedIn".equals(name)) {
            final boolean equals2 = "true".equals(platform.getDevinfo("ShareByAppClient"));
            platform.isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.3
                @Override // cn.sharesdk.framework.ShareSDKCallback
                public void onCallback(Boolean bool) {
                    if (equals2 && bool.booleanValue()) {
                        ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                        if (shareSDKCallback2 != null) {
                            shareSDKCallback2.onCallback(true);
                            return;
                        }
                        return;
                    }
                    ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                    if (shareSDKCallback3 != null) {
                        shareSDKCallback3.onCallback(false);
                    }
                }
            });
        } else if (shareSDKCallback != null) {
            shareSDKCallback.onCallback(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void shareSilently(final Platform platform) {
        formateShareData(platform, new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.4
            @Override // cn.sharesdk.framework.ShareSDKCallback
            public void onCallback(Boolean bool) {
                Platform.ShareParams shareDataToShareParams;
                if (!bool.booleanValue() || (shareDataToShareParams = OnekeyShareThemeImpl.this.shareDataToShareParams(platform)) == null) {
                    return;
                }
                if (OnekeyShareThemeImpl.this.shareParamsMap != null) {
                    if (!Boolean.valueOf(OnekeyShareThemeImpl.this.shareParamsMap.containsKey("disappearsharetoast") ? ((Boolean) OnekeyShareThemeImpl.this.shareParamsMap.get("disappearsharetoast")).booleanValue() : false).booleanValue()) {
                        OnekeyShareThemeImpl.this.toast("ssdk_oks_sharing");
                    }
                }
                if (OnekeyShareThemeImpl.this.customizeCallback != null) {
                    OnekeyShareThemeImpl.this.customizeCallback.onShare(platform, shareDataToShareParams);
                }
                if (OnekeyShareThemeImpl.this.disableSSO) {
                    platform.SSOSetting(OnekeyShareThemeImpl.this.disableSSO);
                }
                platform.setPlatformActionListener(OnekeyShareThemeImpl.this.callback);
                platform.share(shareDataToShareParams);
                OnekeyShareThemeImpl.this.callback = null;
                OnekeyShareThemeImpl.this.customizeCallback = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareForEditPage(final Platform platform) {
        formateShareData(platform, new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.5
            @Override // cn.sharesdk.framework.ShareSDKCallback
            public void onCallback(Boolean bool) {
                Platform.ShareParams shareDataToShareParams;
                if (!bool.booleanValue() || (shareDataToShareParams = OnekeyShareThemeImpl.this.shareDataToShareParams(platform)) == null) {
                    return;
                }
                ShareSDK.logDemoEvent(3, platform);
                shareDataToShareParams.setOpenCustomEven(true);
                if (OnekeyShareThemeImpl.this.customizeCallback != null) {
                    OnekeyShareThemeImpl.this.customizeCallback.onShare(platform, shareDataToShareParams);
                }
                OnekeyShareThemeImpl onekeyShareThemeImpl = OnekeyShareThemeImpl.this;
                onekeyShareThemeImpl.showEditPage(onekeyShareThemeImpl.context, platform, shareDataToShareParams);
                OnekeyShareThemeImpl.this.customizeCallback = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void formateShareData(Platform platform, ShareSDKCallback<Boolean> shareSDKCallback) {
        String name = platform.getName();
        if ("Alipay".equals(name) || "AlipayMoments".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_alipay_client_inavailable");
        } else if ("KakaoTalk".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_kakaotalk_client_inavailable");
        } else if ("KakaoStory".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_kakaostory_client_inavailable");
        } else if ("Line".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_line_client_inavailable");
        } else if ("WhatsApp".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_whatsapp_client_inavailable");
        } else if ("Pinterest".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_pinterest_client_inavailable");
        } else if ("Instagram".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_instagram_client_inavailable");
        } else if (QZone.NAME.equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_qq_client_inavailable");
        } else if ("Laiwang".equals(name) || "LaiwangMoments".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_laiwang_client_inavailable");
        } else if ("YixinMoments".equals(name) || "Yixin".equals(name)) {
            realCallback(platform, shareSDKCallback, false, "ssdk_yixin_client_inavailable");
        } else if ("WechatFavorite".equals(name) || Wechat.NAME.equals(name) || WechatMoments.NAME.equals(name)) {
            realCallback(platform, shareSDKCallback, true, "ssdk_wechat_client_inavailable");
        } else if ("FacebookMessenger".equals(name)) {
            realCallback(platform, shareSDKCallback, true, "ssdk_facebookmessenger_client_inavailable");
        } else if ("Telegram".equals(name)) {
            realCallback(platform, shareSDKCallback, true, "ssdk_telegram_client_inavailable");
        } else {
            dealShareParamsMap(false);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
        if (r13 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
        if (r13 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
        r0 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010a, code lost:
        if (r13 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015b, code lost:
        if (r13 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a5, code lost:
        if (r13 != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dealShareParamsMap(boolean z) {
        if (this.shareParamsMap.containsKey("shareType")) {
            return;
        }
        int i = 1;
        String valueOf = String.valueOf(this.shareParamsMap.get("imagePath"));
        String valueOf2 = String.valueOf(this.shareParamsMap.get("videoPath"));
        String valueOf3 = String.valueOf(this.shareParamsMap.get("filePath"));
        if (valueOf != null && new File(valueOf).exists()) {
            if (!valueOf.endsWith(".gif") || !z) {
                if (this.shareParamsMap.containsKey("url")) {
                    if (!TextUtils.isEmpty((String) this.shareParamsMap.get("url"))) {
                    }
                }
                i = 2;
            }
            i = 9;
        } else if (this.shareParamsMap.containsKey("url") && !TextUtils.isEmpty((String) this.shareParamsMap.get("url"))) {
            if (this.shareParamsMap.containsKey("musicUrl")) {
                if (!TextUtils.isEmpty((String) this.shareParamsMap.get("musicUrl"))) {
                }
            }
            i = 4;
        } else if (valueOf2 != null && new File(valueOf2).exists()) {
            i = 6;
        } else if (valueOf3 == null || !new File(valueOf3).exists()) {
            Bitmap bitmap = (Bitmap) ResHelper.forceCast(this.shareParamsMap.get("viewToShare"));
            if (bitmap != null && !bitmap.isRecycled()) {
                if (this.shareParamsMap.containsKey("url") && !TextUtils.isEmpty((String) this.shareParamsMap.get("url"))) {
                    if (this.shareParamsMap.containsKey("musicUrl")) {
                        if (!TextUtils.isEmpty((String) this.shareParamsMap.get("musicUrl"))) {
                        }
                    }
                    i = 4;
                }
                i = 2;
            } else {
                Object obj = this.shareParamsMap.get("imageUrl");
                if (obj != null && !TextUtils.isEmpty(String.valueOf(obj))) {
                    if (!String.valueOf(obj).endsWith(".gif") || !z) {
                        if (this.shareParamsMap.containsKey("url") && !TextUtils.isEmpty((String) this.shareParamsMap.get("url"))) {
                            if (this.shareParamsMap.containsKey("musicUrl")) {
                                if (!TextUtils.isEmpty((String) this.shareParamsMap.get("musicUrl"))) {
                                }
                            }
                            i = 4;
                        }
                        i = 2;
                    }
                    i = 9;
                } else if (((Bitmap) this.shareParamsMap.get("imageData")) != null) {
                    if (!String.valueOf(obj).endsWith(".gif") || !z) {
                        if (this.shareParamsMap.containsKey("url") && !TextUtils.isEmpty((String) this.shareParamsMap.get("url"))) {
                            if (this.shareParamsMap.containsKey("musicUrl")) {
                                if (!TextUtils.isEmpty((String) this.shareParamsMap.get("musicUrl"))) {
                                }
                            }
                            i = 4;
                        }
                        i = 2;
                    }
                    i = 9;
                }
            }
        } else {
            i = 8;
        }
        this.shareParamsMap.put("shareType", Integer.valueOf(i));
    }

    private void realCallback(Platform platform, final ShareSDKCallback<Boolean> shareSDKCallback, final boolean z, final String str) {
        platform.isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.6
            @Override // cn.sharesdk.framework.ShareSDKCallback
            public void onCallback(Boolean bool) {
                if (bool.booleanValue()) {
                    OnekeyShareThemeImpl.this.dealShareParamsMap(z);
                    ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                    if (shareSDKCallback2 != null) {
                        shareSDKCallback2.onCallback(true);
                        return;
                    }
                    return;
                }
                OnekeyShareThemeImpl.this.toast(str);
                ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                if (shareSDKCallback3 != null) {
                    shareSDKCallback3.onCallback(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Platform.ShareParams shareDataToShareParams(Platform platform) {
        HashMap<String, Object> hashMap;
        if (platform == null || (hashMap = this.shareParamsMap) == null) {
            toast("ssdk_oks_share_failed");
            return null;
        }
        try {
            Bitmap bitmap = (Bitmap) ResHelper.forceCast(this.shareParamsMap.get("viewToShare"));
            if (TextUtils.isEmpty((String) ResHelper.forceCast(hashMap.get("imagePath"))) && bitmap != null && !bitmap.isRecycled()) {
                String cachePath = ResHelper.getCachePath(MobSDK.getContext(), "screenshot");
                File file = new File(cachePath, String.valueOf(System.currentTimeMillis()) + ".jpg");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                this.shareParamsMap.put("imagePath", file.getAbsolutePath());
            }
            return new Platform.ShareParams(this.shareParamsMap);
        } catch (Throwable th) {
            th.printStackTrace();
            toast("ssdk_oks_share_failed");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toast(final String str) {
        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.sharesdk.onekeyshare.OnekeyShareThemeImpl.7
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int stringRes = ResHelper.getStringRes(OnekeyShareThemeImpl.this.context, str);
                if (stringRes > 0) {
                    Toast.makeText(OnekeyShareThemeImpl.this.context, stringRes, 0).show();
                } else {
                    Toast.makeText(OnekeyShareThemeImpl.this.context, str, 0).show();
                }
                return false;
            }
        });
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public final void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
        Message message = new Message();
        message.arg1 = 1;
        message.arg2 = i;
        message.obj = platform;
        UIHandler.sendMessage(message, this);
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public final void onError(Platform platform, int i, Throwable th) {
        th.printStackTrace();
        Message message = new Message();
        message.arg1 = 2;
        message.arg2 = i;
        message.obj = th;
        UIHandler.sendMessage(message, this);
        ShareSDK.logDemoEvent(4, platform);
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public final void onCancel(Platform platform, int i) {
        Message message = new Message();
        message.arg1 = 3;
        message.arg2 = i;
        message.obj = platform;
        UIHandler.sendMessage(message, this);
        ShareSDK.logDemoEvent(5, platform);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.arg1;
        if (i == 1) {
            int stringRes = ResHelper.getStringRes(this.context, "ssdk_oks_share_completed");
            if (stringRes > 0) {
                toast(this.context.getString(stringRes));
                return false;
            }
            return false;
        } else if (i != 2) {
            if (i != 3) {
                return false;
            }
            toast("ssdk_oks_share_canceled");
            return false;
        } else {
            String simpleName = message.obj.getClass().getSimpleName();
            if ("WechatClientNotExistException".equals(simpleName) || "WechatTimelineNotSupportedException".equals(simpleName) || "WechatFavoriteNotSupportedException".equals(simpleName)) {
                toast("ssdk_wechat_client_inavailable");
                return false;
            } else if ("GooglePlusClientNotExistException".equals(simpleName)) {
                toast("ssdk_google_plus_client_inavailable");
                return false;
            } else if ("QQClientNotExistException".equals(simpleName)) {
                toast("ssdk_qq_client_inavailable");
                return false;
            } else if ("YixinClientNotExistException".equals(simpleName) || "YixinTimelineNotSupportedException".equals(simpleName)) {
                toast("ssdk_yixin_client_inavailable");
                return false;
            } else if ("KakaoTalkClientNotExistException".equals(simpleName)) {
                toast("ssdk_kakaotalk_client_inavailable");
                return false;
            } else if ("KakaoStoryClientNotExistException".equals(simpleName)) {
                toast("ssdk_kakaostory_client_inavailable");
                return false;
            } else if ("WhatsAppClientNotExistException".equals(simpleName)) {
                toast("ssdk_whatsapp_client_inavailable");
                return false;
            } else if ("FacebookMessengerClientNotExistException".equals(simpleName)) {
                toast("ssdk_facebookmessenger_client_inavailable");
                return false;
            } else {
                toast("ssdk_oks_share_failed");
                return false;
            }
        }
    }
}