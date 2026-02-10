package cn.jiguang.bl;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.bq.d;
import cn.jiguang.internal.ActionManager;

public class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.bl.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class C0014a {
        private static JDispatchAction a;

        static {
            String str;
            ActionManager.getInstance();
            JDispatchAction jDispatchAction = ActionManager.getJDispatchAction("JPortrait");
            if (jDispatchAction != null) {
                a = jDispatchAction;
                str = "instance jportrait";
            } else {
                a = new cn.jiguang.ao.a();
                str = "instance jcommon";
            }
            d.c("JCoreToJPortrait", str);
        }
    }

    private static JDispatchAction a() {
        return C0014a.a;
    }

    public static Object a(Context context, String str, Bundle bundle, Object obj) {
        d.c("JCoreToJPortrait", "onEvent jportrait action:" + str);
        return a().getDataByAction(context, "jportrait", str, bundle, obj);
    }

    public static Object a(Context context, String str, Object obj) {
        d.c("JCoreToJPortrait", "onEvent jcommon action:" + str);
        return a().getDataByAction(context, "jcommon", str, null, obj);
    }
}