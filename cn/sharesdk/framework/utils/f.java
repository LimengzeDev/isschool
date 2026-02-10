package cn.sharesdk.framework.utils;

import android.os.Handler;
import android.os.Message;
import com.mob.tools.MobHandlerThread;

/* compiled from: SSDKHandlerThread.java */
public abstract class f implements Handler.Callback {
    protected final Handler a = MobHandlerThread.newHandler(this);

    protected void a(Message message) {
    }

    protected abstract void b(Message message);

    protected void c(Message message) {
    }

    public void c() {
        a(0, 0, null);
    }

    public void a(int i, int i2, Object obj) {
        Message message = new Message();
        message.what = -1;
        message.arg1 = i;
        message.arg2 = i2;
        message.obj = obj;
        this.a.sendMessage(message);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == -2) {
            c(message);
            return false;
        } else if (i == -1) {
            a(message);
            return false;
        } else {
            b(message);
            return false;
        }
    }
}