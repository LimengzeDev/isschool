package com.sina.weibo.sdk.web.b;

import android.os.Bundle;
import com.sina.weibo.sdk.auth.AuthInfo;

public final class a extends b {
    @Override // com.sina.weibo.sdk.web.b.b
    protected final void a(Bundle bundle) {
    }

    @Override // com.sina.weibo.sdk.web.b.b
    protected final void b(Bundle bundle) {
    }

    public a() {
    }

    public a(AuthInfo authInfo, String str, String str2) {
        super(authInfo, 2, str, str2);
    }

    @Override // com.sina.weibo.sdk.web.b.b
    public final String getUrl() {
        return this.aC.getUrl();
    }
}