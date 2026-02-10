package com.yanzhenjie.permission.source;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

public class AppActivitySource extends Source {
    private Activity mActivity;

    public AppActivitySource(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.yanzhenjie.permission.source.Source
    public Context getContext() {
        return this.mActivity;
    }

    @Override // com.yanzhenjie.permission.source.Source
    public void startActivity(Intent intent) {
        this.mActivity.startActivity(intent);
    }
}