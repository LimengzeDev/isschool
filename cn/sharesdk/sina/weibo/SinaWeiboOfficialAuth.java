package cn.sharesdk.sina.weibo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import com.mob.MobSDK;
import com.mob.tools.FakeActivity;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.openapi.IWBAPI;
import com.sina.weibo.sdk.openapi.SdkListener;
import com.sina.weibo.sdk.openapi.WBAPIFactory;

public class SinaWeiboOfficialAuth extends FakeActivity {
    private String appkey;
    private IWBAPI iwbapi;
    private AuthorizeListener listener;
    private String permissions;
    private String redirectUrl;

    public SinaWeiboOfficialAuth(String str, String str2, String str3, AuthorizeListener authorizeListener) {
        this.appkey = str;
        this.redirectUrl = str2;
        this.permissions = str3;
        this.listener = authorizeListener;
    }

    public void onCreate() {
        SSDKLog.b().a("SinaWeiboOfficialAuth onCreate ");
        try {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            linearLayout.setOrientation(1);
            this.activity.setContentView(linearLayout);
        } catch (Exception e) {
            SSDKLog.b().a(e);
            SSDKLog b = SSDKLog.b();
            b.a("SinaWeiboOfficialAuth onCreate exception " + e.getMessage());
            AuthorizeListener authorizeListener = this.listener;
            if (authorizeListener != null && authorizeListener != null) {
                authorizeListener.onError(new Throwable("SinaWeibo SDK init failed"));
            }
            finish();
        }
        k.a(new k.a() { // from class: cn.sharesdk.sina.weibo.SinaWeiboOfficialAuth.1
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() throws Throwable {
                try {
                    AuthInfo authInfo = new AuthInfo(SinaWeiboOfficialAuth.this.activity, SinaWeiboOfficialAuth.this.appkey, SinaWeiboOfficialAuth.this.redirectUrl, SinaWeiboOfficialAuth.this.permissions);
                    SinaWeiboOfficialAuth sinaWeiboOfficialAuth = SinaWeiboOfficialAuth.this;
                    sinaWeiboOfficialAuth.iwbapi = WBAPIFactory.createWBAPI(sinaWeiboOfficialAuth.activity);
                    SinaWeiboOfficialAuth.this.iwbapi.registerApp(SinaWeiboOfficialAuth.this.activity, authInfo, new SdkListener() { // from class: cn.sharesdk.sina.weibo.SinaWeiboOfficialAuth.1.1
                        public void onInitSuccess() {
                            SinaWeibo.initFlag = true;
                            SSDKLog.b().a("WB init Sucess", new Object[0]);
                        }

                        public void onInitFailure(Exception exc) {
                            if (SinaWeiboOfficialAuth.this.listener != null) {
                                SinaWeiboOfficialAuth.this.listener.onError(exc);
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
        k.a(new k.a() { // from class: cn.sharesdk.sina.weibo.SinaWeiboOfficialAuth.2
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() throws Throwable {
                try {
                    if (SinaWeibo.initFlag) {
                        SinaWeiboOfficialAuth.this.loginManager();
                    }
                    SSDKLog.b().a("SinaWeiboOfficialAuth onCreate loginManager() ");
                } catch (Throwable th) {
                    if (SinaWeiboOfficialAuth.this.listener != null) {
                        SinaWeiboOfficialAuth.this.listener.onError(new Throwable("Authorize catch: " + th));
                    }
                    SSDKLog b2 = SSDKLog.b();
                    b2.a("SinaWeiboOfficialAuth onCreate catch: " + th);
                    SinaWeiboOfficialAuth.this.finish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginManager() {
        SSDKLog.b().a("SinaWeiboOfficialAuth loginManager");
        IWBAPI iwbapi = this.iwbapi;
        if (iwbapi != null) {
            iwbapi.authorizeClient(this.activity, new WbAuthListener() { // from class: cn.sharesdk.sina.weibo.SinaWeiboOfficialAuth.3
                public void onComplete(Oauth2AccessToken oauth2AccessToken) {
                    Bundle bundle = new Bundle();
                    bundle.putString("access_token", oauth2AccessToken.getAccessToken());
                    bundle.putString("expires_in", String.valueOf(oauth2AccessToken.getExpiresTime()));
                    bundle.putString("refresh_token", oauth2AccessToken.getRefreshToken());
                    bundle.putString("username", oauth2AccessToken.getScreenName());
                    bundle.putString("uid", oauth2AccessToken.getUid());
                    SinaWeiboOfficialAuth.this.listener.onComplete(bundle);
                    SinaWeiboOfficialAuth.this.finish();
                }

                public void onError(UiError uiError) {
                    SinaWeiboOfficialAuth sinaWeiboOfficialAuth = SinaWeiboOfficialAuth.this;
                    sinaWeiboOfficialAuth.showWebAuthActivity(sinaWeiboOfficialAuth.listener);
                    SinaWeiboOfficialAuth.this.finish();
                }

                public void onCancel() {
                    SinaWeiboOfficialAuth.this.listener.onCancel();
                    SinaWeiboOfficialAuth.this.finish();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void showWebAuthActivity(AuthorizeListener authorizeListener) {
        new SinaWeiboWebAuthOfficial(this.appkey, this.redirectUrl, this.permissions, authorizeListener).show(MobSDK.getContext(), null);
        SSDKLog.b().a("SinaWeibo SDK Web showWebAuthActivity ");
    }

    private String join(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        return join(objArr, str, 0, objArr.length);
    }

    private String join(Object[] objArr, String str, int i, int i2) {
        if (objArr == null) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        int i3 = i2 - i;
        if (i3 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i3 * 16);
        if (objArr[i] != null) {
            sb.append(objArr[i]);
        }
        while (true) {
            i++;
            if (i < i2) {
                sb.append(str);
                if (objArr[i] != null) {
                    sb.append(objArr[i]);
                }
            } else {
                return sb.toString();
            }
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        IWBAPI iwbapi = this.iwbapi;
        if (iwbapi != null) {
            iwbapi.authorizeCallback(this.activity, i, i2, intent);
        }
        SSDKLog.b().a("SinaWeiboOfficialAuth onActivityResult");
    }

    public void onResume() {
        super.onResume();
        SSDKLog.b().a("SinaWeiboOfficialAuth onResume");
    }

    public void onPause() {
        super.onPause();
        SSDKLog.b().a("SinaWeiboOfficialAuth onPause");
    }

    public void onStop() {
        super.onStop();
        SSDKLog.b().a("SinaWeiboOfficialAuth onStop");
    }

    public void onDestroy() {
        super.onDestroy();
        SSDKLog.b().a("SinaWeiboOfficialAuth onDestroy");
    }
}