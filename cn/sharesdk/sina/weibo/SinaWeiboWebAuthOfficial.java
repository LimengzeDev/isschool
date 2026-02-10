package cn.sharesdk.sina.weibo;

import android.os.Bundle;
import android.widget.LinearLayout;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import com.mob.tools.FakeActivity;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.openapi.IWBAPI;
import com.sina.weibo.sdk.openapi.SdkListener;
import com.sina.weibo.sdk.openapi.WBAPIFactory;

public class SinaWeiboWebAuthOfficial extends FakeActivity {
    private String appkey;
    private IWBAPI iwbapi;
    private AuthorizeListener listener;
    private String permissions;
    private String redirectUrl;

    public SinaWeiboWebAuthOfficial(String str, String str2, String str3, AuthorizeListener authorizeListener) {
        this.appkey = str;
        this.redirectUrl = str2;
        this.permissions = str3;
        this.listener = authorizeListener;
    }

    public void onCreate() {
        super.onCreate();
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onCreate ");
        try {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            linearLayout.setOrientation(1);
            this.activity.setContentView(linearLayout);
        } catch (Exception e) {
            SSDKLog.b().a(e);
            SSDKLog b = SSDKLog.b();
            b.a("SinaWeiboOfficialAuth onCreate exception " + e.getMessage());
        }
        k.a(new k.a() { // from class: cn.sharesdk.sina.weibo.SinaWeiboWebAuthOfficial.1
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() throws Throwable {
                try {
                    AuthInfo authInfo = new AuthInfo(SinaWeiboWebAuthOfficial.this.activity, SinaWeiboWebAuthOfficial.this.appkey, SinaWeiboWebAuthOfficial.this.redirectUrl, SinaWeiboWebAuthOfficial.this.permissions);
                    SinaWeiboWebAuthOfficial sinaWeiboWebAuthOfficial = SinaWeiboWebAuthOfficial.this;
                    sinaWeiboWebAuthOfficial.iwbapi = WBAPIFactory.createWBAPI(sinaWeiboWebAuthOfficial.activity);
                    SinaWeiboWebAuthOfficial.this.iwbapi.registerApp(SinaWeiboWebAuthOfficial.this.activity, authInfo, new SdkListener() { // from class: cn.sharesdk.sina.weibo.SinaWeiboWebAuthOfficial.1.1
                        public void onInitSuccess() {
                            SinaWeibo.initFlag = true;
                            SSDKLog.b().a("WB init Sucess", new Object[0]);
                        }

                        public void onInitFailure(Exception exc) {
                            if (SinaWeiboWebAuthOfficial.this.listener != null) {
                                SinaWeiboWebAuthOfficial.this.listener.onError(exc);
                            }
                            SSDKLog b2 = SSDKLog.b();
                            b2.a("SinaWeiboShareOfficial", "WeiboInitFailure " + exc);
                        }
                    });
                } catch (Throwable th) {
                    SSDKLog b2 = SSDKLog.b();
                    b2.a("SinaWeiboOfficialAuth", "onCreate AuthInfo " + th);
                }
            }
        });
        k.a(new k.a() { // from class: cn.sharesdk.sina.weibo.SinaWeiboWebAuthOfficial.2
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() throws Throwable {
                try {
                    if (SinaWeibo.initFlag) {
                        SinaWeiboWebAuthOfficial.this.loginManager();
                    }
                    SSDKLog.b().a("SinaWeiboOfficialAuth onCreate loginManager() ");
                } catch (Throwable th) {
                    if (SinaWeiboWebAuthOfficial.this.listener != null) {
                        SinaWeiboWebAuthOfficial.this.listener.onError(new Throwable("Authorize catch: " + th));
                    }
                    SSDKLog b2 = SSDKLog.b();
                    b2.a("SinaWeiboOfficialAuth onCreate catch: " + th);
                    SinaWeiboWebAuthOfficial.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginManager() {
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onCreate ");
        IWBAPI iwbapi = this.iwbapi;
        if (iwbapi != null) {
            iwbapi.authorizeWeb(this.activity, new WbAuthListener() { // from class: cn.sharesdk.sina.weibo.SinaWeiboWebAuthOfficial.3
                public void onComplete(Oauth2AccessToken oauth2AccessToken) {
                    Bundle bundle = new Bundle();
                    bundle.putString("access_token", oauth2AccessToken.getAccessToken());
                    bundle.putString("expires_in", String.valueOf(oauth2AccessToken.getExpiresTime()));
                    bundle.putString("refresh_token", oauth2AccessToken.getRefreshToken());
                    bundle.putString("username", oauth2AccessToken.getScreenName());
                    bundle.putString("uid", oauth2AccessToken.getUid());
                    SinaWeiboWebAuthOfficial.this.listener.onComplete(bundle);
                    SinaWeiboWebAuthOfficial.this.finish();
                }

                public void onError(UiError uiError) {
                    SinaWeiboWebAuthOfficial.this.listener.onError(new Throwable("errorCode: " + uiError.errorCode + " errorMessage: " + uiError.errorMessage + " errorDetail: " + uiError.errorDetail));
                    SinaWeiboWebAuthOfficial.this.finish();
                }

                public void onCancel() {
                    SinaWeiboWebAuthOfficial.this.listener.onCancel();
                    SinaWeiboWebAuthOfficial.this.finish();
                }
            });
            return;
        }
        AuthorizeListener authorizeListener = this.listener;
        if (authorizeListener != null) {
            authorizeListener.onError(new Throwable("SinaWeibo SDK init failed"));
        }
        finish();
    }

    public void onResume() {
        super.onResume();
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onResume");
    }

    public void onPause() {
        super.onPause();
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onPause");
    }

    public void onStop() {
        super.onStop();
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onStop");
    }

    public void onDestroy() {
        super.onDestroy();
        SSDKLog.b().a("SinaWeiboWebAuthOfficial onDestroy");
    }
}