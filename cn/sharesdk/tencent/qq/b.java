package cn.sharesdk.tencent.qq;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.authorize.SSOAuthorizeActivity;
import cn.sharesdk.framework.authorize.c;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.tencent.qq.utils.DownLoadWebPage;
import com.mob.MobSDK;
import com.mob.tools.utils.DH;
import org.json.JSONObject;

/* compiled from: QQSSOProcessor.java */
public class b extends c {
    private String d;
    private String e;
    private String f;

    public b(SSOAuthorizeActivity sSOAuthorizeActivity) {
        super(sSOAuthorizeActivity);
    }

    public void a(String str, String str2, String str3) {
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    @Override // cn.sharesdk.framework.authorize.c
    public void a() {
        if (TextUtils.isEmpty(this.f) || this.f.equals("com.tencent.qqlite")) {
            b();
            this.a.finish();
            return;
        }
        final Intent intent = new Intent();
        intent.setClassName(this.f, "com.tencent.open.agent.AgentActivity");
        try {
            DH.requester(MobSDK.getContext()).resolveActivity(intent, 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.b.1
                public void onResponse(DH.DHResponse dHResponse) {
                    if (dHResponse.resolveActivity(new int[0]) == null) {
                        b.this.a.finish();
                        if (b.this.c != null) {
                            b.this.b();
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("scope", b.this.e);
                    bundle.putString("client_id", b.this.d);
                    bundle.putString("pf", "openmobile_android");
                    bundle.putString("need_pay", "1");
                    intent.putExtra("key_params", bundle);
                    intent.putExtra("key_request_code", b.this.b);
                    intent.putExtra("key_action", "action_login");
                    try {
                        b.this.a.startActivityForResult(intent, b.this.b);
                    } catch (Throwable th) {
                        b.this.a.finish();
                        if (b.this.c != null) {
                            b.this.c.onFailed(th);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            SSDKLog b = SSDKLog.b();
            b.a("qzone auth" + th, new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.authorize.c
    public void a(int i, int i2, Intent intent) {
        this.a.finish();
        if (i2 == 0 && intent == null) {
            if (this.c != null) {
                this.c.onCancel();
            }
        } else if (intent == null) {
            if (this.c != null) {
                this.c.onFailed(new Throwable("response is empty"));
            }
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                if (this.c != null) {
                    this.c.onFailed(new Throwable("response is empty"));
                }
            } else if (!extras.containsKey("key_response")) {
                if (this.c != null) {
                    this.c.onFailed(new Throwable("response is empty"));
                }
            } else {
                String string = extras.getString("key_response");
                if (string == null || string.length() <= 0) {
                    if (this.c != null) {
                        this.c.onFailed(new Throwable("response is empty"));
                        return;
                    }
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    Bundle bundle = new Bundle();
                    bundle.putInt("ret", jSONObject.optInt("ret"));
                    bundle.putString("pay_token", jSONObject.optString("pay_token"));
                    bundle.putString("pf", jSONObject.optString("pf"));
                    bundle.putString("open_id", jSONObject.optString("openid"));
                    bundle.putString("expires_in", jSONObject.optString("expires_in"));
                    bundle.putString("pfkey", jSONObject.optString("pfkey"));
                    bundle.putString("msg", jSONObject.optString("msg"));
                    bundle.putString("access_token", jSONObject.optString("access_token"));
                    String optString = jSONObject.optString("msg");
                    if (!TextUtils.isEmpty(optString) && this.c != null) {
                        this.c.onFailed(new Throwable(optString));
                    } else if (this.c != null) {
                        this.c.onComplete(bundle);
                        this.c = null;
                    }
                } catch (Throwable th) {
                    if (this.c != null) {
                        this.c.onFailed(th);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        DownLoadWebPage downLoadWebPage = new DownLoadWebPage();
        downLoadWebPage.setListener(this.c);
        downLoadWebPage.show(this.a.getContext(), null);
    }
}