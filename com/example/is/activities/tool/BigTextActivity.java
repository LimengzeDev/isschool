package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.example.is.R;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.isptchat.utils.EaseSmileUtils;
import java.util.HashMap;

public class BigTextActivity extends BaseActivitySimple {
    private static final String CONTENT_TEXT = "contentText";
    private String contentText;
    private boolean mScrolling = false;
    private HashMap<String, CharSequence> mSmilyContentCache = new HashMap<>();
    private TextView tv_chat_big;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.big_text);
        NaviBarUtil.initSystemBar(this);
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                this.contentText = intent.getStringExtra(CONTENT_TEXT);
            }
        } else {
            this.contentText = bundle.getString(CONTENT_TEXT);
        }
        this.tv_chat_big = (TextView) findViewById(R.id.tv_chat_big);
        this.tv_chat_big.setText(EaseSmileUtils.getSmiledText(this, this.contentText), TextView.BufferType.SPANNABLE);
        this.tv_chat_big.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.BigTextActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BigTextActivity.this.mScrolling = false;
                BigTextActivity.this.finish();
            }
        });
        this.tv_chat_big.post(new Runnable() { // from class: com.example.is.activities.tool.BigTextActivity.2
            @Override // java.lang.Runnable
            public void run() {
                if (BigTextActivity.this.tv_chat_big.getLineCount() <= 1) {
                    BigTextActivity.this.tv_chat_big.setGravity(17);
                } else {
                    BigTextActivity.this.tv_chat_big.setGravity(19);
                }
            }
        });
        ((ScrollView) findViewById(R.id.big_text_frame)).setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.activities.tool.BigTextActivity.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 2) {
                    BigTextActivity.this.mScrolling = true;
                } else if (!BigTextActivity.this.mScrolling) {
                    BigTextActivity.this.mScrolling = false;
                    BigTextActivity.this.finish();
                }
                return false;
            }
        });
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(CONTENT_TEXT, this.contentText);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super.onDestroy();
        ActivityController.finishSingleActivity(this);
    }

    public static void startBigTextActivity(Context context, String str) {
        Intent intent = new Intent(context, BigTextActivity.class);
        intent.putExtra(CONTENT_TEXT, str);
        context.startActivity(intent);
    }
}