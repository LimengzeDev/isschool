package cn.sharesdk.tencent.qzone.utils;

import android.content.Intent;
import android.os.Bundle;
import cn.sharesdk.framework.authorize.SSOAuthorizeActivity;
import cn.sharesdk.framework.authorize.SSOListener;
import com.mob.MobSDK;
import com.mob.tools.utils.DH;
import org.json.JSONObject;

/* compiled from: QZoneSSOProcessor.java */
public class c extends cn.sharesdk.framework.authorize.c {
    private String d;
    private String e;

    static /* synthetic */ SSOAuthorizeActivity l(c cVar) {
        return cVar.a;
    }

    static /* synthetic */ SSOListener m(c cVar) {
        return cVar.c;
    }

    static /* synthetic */ SSOListener n(c cVar) {
        return cVar.c;
    }

    public c(SSOAuthorizeActivity sSOAuthorizeActivity) {
        super(sSOAuthorizeActivity);
    }

    public void a(String str, String str2) {
        this.d = str;
        this.e = str2;
    }

    @Override // cn.sharesdk.framework.authorize.c
    public void a() {
        final Intent intent = new Intent();
        intent.setClassName("com.tencent.mobileqq", "com.tencent.open.agent.AgentActivity");
        DH.requester(MobSDK.getContext()).getPInfoForce(true, "com.tencent.mobileqq", 0).resolveActivity(intent, 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qzone.utils.c.1
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    if (dHResponse.getPInfoForce(new int[0]) == null) {
                        c.this.a.finish();
                        if (c.this.c != null) {
                            c.this.c.onFailed(new TencentSSOClientNotInstalledException());
                        }
                    } else if (dHResponse.resolveActivity(new int[0]) == null) {
                        c.this.a.finish();
                        if (c.this.c != null) {
                            c.this.c.onFailed(new TencentSSOClientNotInstalledException());
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("scope", c.this.e);
                        bundle.putString("client_id", c.this.d);
                        bundle.putString("pf", "openmobile_android");
                        bundle.putString("need_pay", "1");
                        intent.putExtra("key_params", bundle);
                        intent.putExtra("key_request_code", c.this.b);
                        intent.putExtra("key_action", "action_login");
                        c.this.a.startActivityForResult(intent, c.this.b);
                    }
                } catch (Throwable th) {
                    c.this.a.finish();
                    if (c.this.c != null) {
                        c.this.c.onFailed(th);
                    }
                }
            }
        });
    }

    @Override // cn.sharesdk.framework.authorize.c
    public void a(int i, int i2, Intent intent) {
        this.a.finish();
        if (i2 == 0) {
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
                    if (this.c != null) {
                        this.c.onComplete(bundle);
                    }
                } catch (Throwable th) {
                    if (this.c != null) {
                        this.c.onFailed(th);
                    }
                }
            }
        }
    }
}