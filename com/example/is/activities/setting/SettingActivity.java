package com.example.is.activities.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.R;
import com.example.is.fragments.SettingFragmentWebview;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.base.BaseFragmentSimple;

public class SettingActivity extends BaseActivitySimple {
    private SettingFragmentWebview webFragment;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_main);
        findViews();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.example.is.fragments.SettingFragmentWebview] */
    private void findViews() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        BaseFragmentSimple baseFragmentSimple = this.webFragment;
        if (baseFragmentSimple == null) {
            ?? settingFragmentWebview = new SettingFragmentWebview();
            this.webFragment = settingFragmentWebview;
            beginTransaction.add((int) R.id.fragment_container, (Fragment) settingFragmentWebview);
        } else {
            beginTransaction.show(baseFragmentSimple);
        }
        beginTransaction.commit();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SettingActivity.class));
    }
}