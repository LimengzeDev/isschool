package cn.sharesdk.framework.authorize;

import android.content.Intent;

/* compiled from: SSOProcessor.java */
public abstract class c {
    protected SSOAuthorizeActivity a;
    protected int b;
    protected SSOListener c;

    public abstract void a();

    public void a(int i, int i2, Intent intent) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Intent intent) {
    }

    public c(SSOAuthorizeActivity sSOAuthorizeActivity) {
        this.a = sSOAuthorizeActivity;
        this.c = sSOAuthorizeActivity.getHelper().getSSOListener();
    }

    public void a(int i) {
        this.b = i;
    }
}