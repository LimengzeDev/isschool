package com.mm.android.dhproxy.client;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import com.xckj.isptchat.R;

public class MainActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.array.ease_apk_file_suffix);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(2131165184, menu);
        return true;
    }
}