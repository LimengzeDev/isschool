package cn.sharesdk.tencent.qzone.utils;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.widget.LinearLayout;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.tools.FakeActivity;

public class QzoneShareImgArrayActivity extends FakeActivity {
    private String appid;
    private PlatformActionListener pa;

    public void setSharedCallback(PlatformActionListener platformActionListener) {
        this.pa = platformActionListener;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public void onCreate() {
        try {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            linearLayout.setOrientation(1);
            this.activity.setContentView(linearLayout);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
        try {
            Class<?> cls = Class.forName("cn.sharesdk.tencent.qq.ReceiveActivity");
            cls.getMethod("setUriScheme", String.class).invoke(null, "tencent" + this.appid);
            cls.getMethod("setPlatformActionListener", PlatformActionListener.class).invoke(null, this.pa);
        } catch (Throwable th2) {
            SSDKLog.b().a("setlistener" + th2, new Object[0]);
        }
        PendingIntent pendingIntent = (PendingIntent) this.activity.getIntent().getParcelableExtra("key_extra_pending_intent");
        if (pendingIntent != null) {
            try {
                IntentSender intentSender = pendingIntent.getIntentSender();
                Intent intent = null;
                this.activity.startIntentSenderForResult(intentSender, 0, null, 0, 0, 0);
                finish();
                return;
            } catch (Throwable th3) {
                SSDKLog.b().d("startIntentSenderForResult: " + th3, new Object[0]);
                PlatformActionListener platformActionListener = this.pa;
                if (platformActionListener != null) {
                    platformActionListener.onError(null, 9, new Throwable("-20 QQ版本过低"));
                }
                finish();
                return;
            }
        }
        SSDKLog.b().a("pI null", new Object[0]);
    }
}