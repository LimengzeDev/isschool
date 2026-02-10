package com.example.is.activities.tool;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.example.is.R;
import com.tencent.smtt.sdk.TbsReaderView;
import com.xckj.base.base.BaseActivitySimple;

public class OpenFileActivity extends BaseActivitySimple implements TbsReaderView.ReaderCallback {
    private String fileUrl;
    private String localPath;
    private RelativeLayout mRelativeLayout;
    private TbsReaderView mTbsReaderView;

    public void onCallBackAction(Integer num, Object obj, Object obj2) {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        initData(bundle);
        initViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        setContentView(R.layout.activity_lock_phone);
        this.mRelativeLayout = (RelativeLayout) findViewById(R.id.layout_comment);
        View tbsReaderView = new TbsReaderView(this, this);
        this.mTbsReaderView = tbsReaderView;
        this.mRelativeLayout.addView(tbsReaderView, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void initData(Bundle bundle) {
        if (bundle != null) {
            this.fileUrl = bundle.getString("openFileUrl");
            this.localPath = bundle.getString("openFileLocalPath");
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.fileUrl = intent.getStringExtra("openFileUrl");
            this.localPath = intent.getStringExtra("openFileLocalPath");
            return;
        }
        showToastMsg(2131820918);
        finish();
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("openFileUrl", this.fileUrl);
        bundle.putString("openFileLocalPath", this.localPath);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    protected void onDestroy() {
        super.onDestroy();
    }
}