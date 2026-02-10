package com.yanzhenjie.permission.source;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

public class SupportFragmentSource extends Source {
    private Fragment mFragment;

    public SupportFragmentSource(Fragment fragment) {
        this.mFragment = fragment;
    }

    @Override // com.yanzhenjie.permission.source.Source
    public Context getContext() {
        return this.mFragment.getContext();
    }

    @Override // com.yanzhenjie.permission.source.Source
    public void startActivity(Intent intent) {
        this.mFragment.startActivity(intent);
    }
}