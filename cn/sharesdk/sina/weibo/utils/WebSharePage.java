package cn.sharesdk.sina.weibo.utils;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.i;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import com.mob.tools.FakeActivity;
import com.mob.tools.RxMob;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import com.sina.weibo.sdk.api.ImageObject;
import java.util.ArrayList;
import java.util.HashMap;

public class WebSharePage extends FakeActivity implements View.OnClickListener {
    private static final String SHARE_URL = "http://service.weibo.com/share/mobilesdk.php";
    private static final String UPLOAD_PIC_URL = "http://service.weibo.com/share/mobilesdk_uppic.php";
    private AuthorizeListener actionListener;
    private String appKey;
    private Button btnRetry;
    private cn.sharesdk.sina.weibo.sdk.a.a layout;
    private LinearLayout llRetry;
    private int pageStatus;
    private Platform.ShareParams params;
    private String token;
    private TextView tvBack;
    private WebView webView;

    public void setAppKey(String str, String str2) {
        this.appKey = str;
        this.token = str2;
    }

    public void setShareParams(Platform.ShareParams shareParams) {
        this.params = shareParams;
    }

    public void setListener(AuthorizeListener authorizeListener) {
        this.actionListener = authorizeListener;
    }

    public void onCreate() {
        this.layout = new cn.sharesdk.sina.weibo.sdk.a.a(getContext());
        RelativeLayout a = this.layout.a(ResHelper.getStringRes(getContext(), "ssdk_sina_web_title"));
        i.a(a);
        this.activity.setContentView(a);
        initView();
    }

    private void initView() {
        this.tvBack = this.layout.b();
        this.webView = this.layout.c();
        this.llRetry = this.layout.d();
        this.btnRetry = this.layout.a();
        this.tvBack.setOnClickListener(this);
        this.btnRetry.setOnClickListener(this);
        if (ShareSDK.isRemoveCookieOnAuthorize()) {
            CookieSyncManager.createInstance(this.activity);
            CookieManager.getInstance().removeAllCookie();
        }
        this.webView.setWebViewClient(new WebViewClient() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (WebSharePage.this.pageStatus == -1) {
                    WebSharePage.this.llRetry.setVisibility(0);
                    WebSharePage.this.webView.setVisibility(8);
                }
                WebSharePage.this.pageStatus = 0;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                String url = webView.getUrl();
                if (TextUtils.isEmpty(url) || TextUtils.isEmpty(str2)) {
                    return;
                }
                Uri parse = Uri.parse(url);
                Uri parse2 = Uri.parse(str2);
                if (parse.getHost().equals(parse2.getHost()) && parse.getScheme().equals(parse2.getScheme())) {
                    WebSharePage.this.pageStatus = -1;
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str.startsWith("sinaweibo://browser/close")) {
                    if (WebSharePage.this.actionListener != null) {
                        WebSharePage.this.reCode(str);
                        return true;
                    }
                    return true;
                }
                return false;
            }
        });
        loadWebView();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.tvBack) {
            AuthorizeListener authorizeListener = this.actionListener;
            if (authorizeListener != null) {
                authorizeListener.onCancel();
            }
            finish();
        } else if (view == this.btnRetry) {
            this.llRetry.setVisibility(8);
            this.webView.setVisibility(0);
            loadWebView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reCode(String str) {
        Bundle urlToBundle = ResHelper.urlToBundle(str);
        String string = urlToBundle.getString(JThirdPlatFormInterface.KEY_CODE);
        String string2 = urlToBundle.getString("msg");
        if (this.actionListener != null) {
            if (TextUtils.isEmpty(string)) {
                this.actionListener.onCancel();
            } else if ("0".equals(string)) {
                this.actionListener.onComplete(urlToBundle);
            } else {
                this.actionListener.onError(new Throwable(string2));
            }
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getReqUrl(final String str, final ShareSDKCallback<String> shareSDKCallback) {
        cn.sharesdk.sina.weibo.sdk.a.a(getContext(), this.activity.getPackageName(), new ShareSDKCallback<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.2
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a */
            public void onCallback(String str2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new KVPair("title", WebSharePage.this.params.getText()));
                arrayList.add(new KVPair("source", WebSharePage.this.appKey));
                arrayList.add(new KVPair("access_token", WebSharePage.this.token));
                arrayList.add(new KVPair(NewHtcHomeBadger.PACKAGENAME, WebSharePage.this.activity.getPackageName()));
                arrayList.add(new KVPair("picinfo", str));
                arrayList.add(new KVPair("luicode", "10000360"));
                arrayList.add(new KVPair("key_hash", str2));
                arrayList.add(new KVPair("lfid", "OP_" + WebSharePage.this.appKey));
                arrayList.add(new KVPair("version", "0041005000"));
                String str3 = "http://service.weibo.com/share/mobilesdk.php?" + ResHelper.encodeUrl(arrayList);
                ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                if (shareSDKCallback2 != null) {
                    shareSDKCallback2.onCallback(str3);
                }
            }
        });
    }

    private String loadWebView() {
        RxMob.Subscribable create = RxMob.create(new RxMob.OnSubscribe<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.3
            public void call(RxMob.Subscriber<String> subscriber) {
                subscriber.onNext(WebSharePage.this.getPicId());
            }
        });
        create.subscribeOn(RxMob.Thread.NEW_THREAD);
        create.observeOn(RxMob.Thread.UI_THREAD);
        create.subscribe(new RxMob.Subscriber<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.4
            public void onStart() {
                super.onStart();
            }

            public void onNext(String str) {
                WebSharePage.this.getReqUrl(str, new ShareSDKCallback<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.4.1
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a */
                    public void onCallback(String str2) {
                        if (!TextUtils.isEmpty(str2)) {
                            WebSharePage.this.webView.loadUrl(str2);
                        } else {
                            SSDKLog.b().a("data null", new Object[0]);
                        }
                    }
                });
            }

            public void onCompleted() {
                super.onCompleted();
            }

            public void onError(Throwable th) {
                SSDKLog.b().b(th);
                WebSharePage.this.getReqUrl(null, new ShareSDKCallback<String>() { // from class: cn.sharesdk.sina.weibo.utils.WebSharePage.4.2
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a */
                    public void onCallback(String str) {
                        if (!TextUtils.isEmpty(str)) {
                            WebSharePage.this.webView.loadUrl(str);
                        } else {
                            SSDKLog.b().a("data null", new Object[0]);
                        }
                    }
                });
            }
        });
        return null;
    }

    public boolean onFinish() {
        if (this.actionListener != null) {
            this.actionListener = null;
        }
        return super.onFinish();
    }

    public boolean onKeyEvent(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 0) {
            AuthorizeListener authorizeListener = this.actionListener;
            if (authorizeListener != null) {
                authorizeListener.onCancel();
            }
            finish();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:3:0x0005, B:5:0x000d, B:7:0x0019, B:13:0x0042, B:15:0x004e, B:17:0x0053, B:19:0x0060, B:22:0x0067, B:25:0x00ac, B:27:0x00b7, B:29:0x00bd, B:32:0x00c4, B:34:0x00dc, B:9:0x0026, B:11:0x0032), top: B:41:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getPicId() {
        String str;
        HashMap fromJson;
        try {
            Bitmap imageData = this.params.getImageData();
            if (imageData == null && !TextUtils.isEmpty(this.params.getImagePath())) {
                imageData = BitmapHelper.getBitmap(this.params.getImagePath());
            } else if (imageData == null && !TextUtils.isEmpty(this.params.getImageUrl())) {
                imageData = BitmapHelper.getBitmap(getContext(), this.params.getImageUrl());
            }
            if (imageData != null) {
                ImageObject imageObject = new ImageObject();
                imageObject.setImageData(imageData);
                if (imageObject.imageData != null && imageObject.imageData.length > 0) {
                    str = new String(cn.sharesdk.sina.weibo.sdk.a.a(imageObject.imageData));
                    if (TextUtils.isEmpty(str)) {
                        NetworkHelper networkHelper = new NetworkHelper();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new KVPair("img", str));
                        arrayList.add(new KVPair("oauth_timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
                        TextUtils.isEmpty(this.token);
                        TextUtils.isEmpty(this.appKey);
                        String httpPost = networkHelper.httpPost(UPLOAD_PIC_URL, arrayList, (KVPair) null, (ArrayList) null, (NetworkHelper.NetworkTimeOut) null);
                        if (!TextUtils.isEmpty(httpPost) && (fromJson = new Hashon().fromJson(httpPost)) != null && fromJson.containsKey(JThirdPlatFormInterface.KEY_CODE) && fromJson.containsKey("data")) {
                            String valueOf = String.valueOf(fromJson.get(JThirdPlatFormInterface.KEY_CODE));
                            String valueOf2 = String.valueOf(fromJson.get("data"));
                            if ("1".equals(valueOf)) {
                                if (!TextUtils.isEmpty(valueOf2)) {
                                    return valueOf2;
                                }
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
            str = null;
            if (TextUtils.isEmpty(str)) {
            }
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return null;
        }
    }

    public void onDestroy() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.setFocusable(false);
        }
    }
}