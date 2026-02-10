package com.example.is.utils.thirdparty.push;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import cn.jpush.android.api.JPushInterface;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.activities.login.LoadActivity;
import com.example.is.activities.monitor.NewMonitorListLibActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.quan.QuanActivity;
import com.example.is.activities.tool.CommentActivity;
import com.example.is.bean.jsonbean.JPushJsonBean;
import com.example.is.bean.jsonbean.JpushActivityJsonBean;
import com.example.is.bean.jsonbean.JpushChatOperationJsonBean;
import com.example.is.bean.jsonbean.JpushOperationJsonBean;
import com.example.is.bean.jsonbean.JpushUserOperationJsonBean;
import com.example.is.bean.jsonbean.JpushWebJsonBean;
import com.example.is.broadcast.ISBroadcastConstant;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.BroadcastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.ActivityController;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class MyJPushReceiver extends BroadcastReceiver {
    private static final String TAG = "JIGUANG-Example";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            Log.d(TAG, "[MyReceiver] onReceive - " + intent.getAction() + ", extras: " + printBundle(extras));
            if (JPushInterface.ACTION_REGISTRATION_ID.equals(intent.getAction())) {
                extras.getString(JPushInterface.EXTRA_REGISTRATION_ID);
            } else if (JPushInterface.ACTION_MESSAGE_RECEIVED.equals(intent.getAction())) {
                processCustomMessage(context, extras);
            } else if (JPushInterface.ACTION_NOTIFICATION_RECEIVED.equals(intent.getAction())) {
                extras.getInt(JPushInterface.EXTRA_NOTIFICATION_ID);
                extras.getString(JPushInterface.EXTRA_ALERT);
            } else if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                if (!clickNoticeMessage(context, extras) && !AppInfoUtil.isAppOnForeground(context)) {
                    AppInfoUtil.openApp(context, context.getPackageName());
                }
            } else if (!JPushInterface.ACTION_RICHPUSH_CALLBACK.equals(intent.getAction())) {
                if (JPushInterface.ACTION_CONNECTION_CHANGE.equals(intent.getAction())) {
                    boolean booleanExtra = intent.getBooleanExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                    Log.w(TAG, "[MyReceiver]" + intent.getAction() + " connected state change to " + booleanExtra);
                } else {
                    Log.d(TAG, "[MyReceiver] Unhandled intent - " + intent.getAction());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String printBundle(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        for (String str : bundle.keySet()) {
            if (str.equals(JPushInterface.EXTRA_NOTIFICATION_ID)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getInt(str));
            } else if (str.equals(JPushInterface.EXTRA_CONNECTION_CHANGE)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getBoolean(str));
            } else if (!str.equals(JPushInterface.EXTRA_EXTRA)) {
                sb.append("\nkey:" + str + ", value:" + bundle.get(str));
            } else if (IsStringUtil.isEmpty(bundle.getString(JPushInterface.EXTRA_EXTRA))) {
                Log.i(TAG, "This message has no Extra data");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(bundle.getString(JPushInterface.EXTRA_EXTRA));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        sb.append("\nkey:" + str + ", value: [" + next + " - " + jSONObject.optString(next) + "]");
                    }
                } catch (JSONException unused) {
                    Log.e(TAG, "Get message extra JSON error!");
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0137, code lost:
        if (r7 == 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0141, code lost:
        if (com.xckj.base.Utils.tool.IsStringUtil.isEmpty(com.xckj.base.Constant.ISConstant.NOW_CHAT_GROUP_ID) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014d, code lost:
        if (com.xckj.base.Constant.ISConstant.NOW_CHAT_GROUP_ID.equals(r10.getChatRoomId()) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014f, code lost:
        com.xckj.base.Constant.ISConstant.IS_IN_BLOCK_HOME = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void processCustomMessage(Context context, Bundle bundle) {
        Gson gson;
        JPushJsonBean jPushJsonBean;
        char c;
        if (context == null || bundle == null) {
            return;
        }
        String string = bundle.getString(JPushInterface.EXTRA_EXTRA);
        if (IsStringUtil.isEmpty(string)) {
            return;
        }
        try {
            gson = new Gson();
            jPushJsonBean = (JPushJsonBean) gson.fromJson(string, JPushJsonBean.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jPushJsonBean != null && !IsStringUtil.isEmpty(jPushJsonBean.getOperationType())) {
            if (1 > Integer.parseInt(jPushJsonBean.getProtocolVersion())) {
                ToastUtil.showToast(context, 2131821616);
                return;
            }
            String operationType = jPushJsonBean.getOperationType();
            char c2 = 65535;
            switch (operationType.hashCode()) {
                case -1814848554:
                    if (operationType.equals(JPushJsonBean.OperationType.PHONE_OPERATION)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1655966961:
                    if (operationType.equals("activity")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1437854400:
                    if (operationType.equals(JPushJsonBean.OperationType.CHAT_OPERATION)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1065174541:
                    if (operationType.equals(JPushJsonBean.OperationType.USER_OPERATION)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 117588:
                    if (operationType.equals(JPushJsonBean.OperationType.WEB)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                JpushWebJsonBean jpushWebJsonBean = (JpushWebJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushWebJsonBean.class);
                if (IsStringUtil.isEmpty(jpushWebJsonBean.getUrl())) {
                    return;
                }
                context.startActivity(ISFirstWebviewActivity.getIntentWithUrl(context, jpushWebJsonBean.getUrl(), jpushWebJsonBean.getParams(), ""));
                return;
            }
            if (c != 1) {
                if (c == 2) {
                    try {
                        CommentActivity.startMyActivity(context, (JpushOperationJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushOperationJsonBean.class));
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                } else if (c != 3) {
                    if (c != 4) {
                        return;
                    }
                    JpushUserOperationJsonBean jpushUserOperationJsonBean = (JpushUserOperationJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushUserOperationJsonBean.class);
                    if (IsStringUtil.isEmpty(jpushUserOperationJsonBean.getOperationFlag())) {
                        return;
                    }
                    String operationFlag = jpushUserOperationJsonBean.getOperationFlag();
                    if (operationFlag.hashCode() == -1097329270 && operationFlag.equals(JpushUserOperationJsonBean.OperationType.LOGOUT_USER)) {
                        c2 = 0;
                    }
                    Intent intent = new Intent();
                    intent.setAction(ISBroadcastConstant.LOGIN_LOG_OUT);
                    intent.putExtra("showLoginAlert", true);
                    if (IsStringUtil.isEmpty(jpushUserOperationJsonBean.getMsg())) {
                        intent.putExtra("loginAlertMessage", context.getString(R.string.pwd_changed_and_relogin));
                    } else {
                        intent.putExtra("loginAlertMessage", jpushUserOperationJsonBean.getMsg());
                    }
                    BroadcastUtil.sendIsBroadcast(context, intent);
                    return;
                } else {
                    try {
                        JpushChatOperationJsonBean jpushChatOperationJsonBean = (JpushChatOperationJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushChatOperationJsonBean.class);
                        if (IsStringUtil.isEmpty(jpushChatOperationJsonBean.getOperationFlag())) {
                            return;
                        }
                        String operationFlag2 = jpushChatOperationJsonBean.getOperationFlag();
                        int hashCode = operationFlag2.hashCode();
                        if (hashCode != -1598643661) {
                            if (hashCode == 872486392 && operationFlag2.equals(JpushChatOperationJsonBean.OperationType.BLOCK_USER)) {
                                c2 = 0;
                            }
                        } else if (operationFlag2.equals(JpushChatOperationJsonBean.OperationType.CANCLE_BLOCK)) {
                            c2 = 1;
                        }
                        if (IsStringUtil.isEmpty(ISConstant.NOW_CHAT_GROUP_ID) || !ISConstant.NOW_CHAT_GROUP_ID.equals(jpushChatOperationJsonBean.getChatRoomId())) {
                            return;
                        }
                        ISConstant.IS_IN_BLOCK_HOME = true;
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
            }
            try {
                JpushActivityJsonBean jpushActivityJsonBean = (JpushActivityJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushActivityJsonBean.class);
                ArrayList<JpushActivityJsonBean.ParamsJsonBean> params = jpushActivityJsonBean.getParams();
                if (IsStringUtil.isEmpty(jpushActivityJsonBean.getModule())) {
                    return;
                }
                Intent intent2 = new Intent();
                String module = jpushActivityJsonBean.getModule();
                switch (module.hashCode()) {
                    case 3052376:
                        if (module.equals("chat")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 3481937:
                        if (module.equals("quan")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 197654802:
                        if (module.equals("blockComment")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 1236319578:
                        if (module.equals("monitor")) {
                            c2 = 1;
                            break;
                        }
                        break;
                }
                if (c2 == 0) {
                    intent2.setClass(context, CommentActivity.class);
                } else if (c2 == 1) {
                    intent2.setClass(context, NewMonitorListLibActivity.class);
                } else if (c2 == 2) {
                    intent2.setClass(context, QuanActivity.class);
                } else if (c2 == 3) {
                    if (EMClient.getInstance().isConnected()) {
                        intent2.setClass(context, CommentActivity.class);
                    } else {
                        ToastUtil.showToast(context, (int) R.string.please_login_first);
                        return;
                    }
                }
                if (params != null && params.size() > 0) {
                    Iterator<JpushActivityJsonBean.ParamsJsonBean> it = params.iterator();
                    while (it.hasNext()) {
                        JpushActivityJsonBean.ParamsJsonBean next = it.next();
                        intent2.putExtra(next.getName(), next.getParam());
                    }
                }
                intent2.setFlags(268435456);
                context.startActivity(intent2);
                return;
            } catch (Exception e4) {
                e4.printStackTrace();
                return;
            }
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014c A[Catch: Exception -> 0x0198, TRY_LEAVE, TryCatch #0 {Exception -> 0x0198, blocks: (B:9:0x0014, B:11:0x0023, B:14:0x002f, B:16:0x003a, B:18:0x0041, B:34:0x0075, B:37:0x0090, B:38:0x009f, B:56:0x00d3, B:58:0x00da, B:60:0x00e4, B:67:0x0104, B:69:0x010a, B:70:0x010e, B:72:0x0114, B:73:0x0126, B:75:0x012f, B:76:0x0148, B:61:0x00ea, B:63:0x00f1, B:64:0x00f7, B:65:0x00fd, B:40:0x00a3, B:43:0x00ad, B:46:0x00b7, B:49:0x00c2, B:77:0x014c, B:80:0x0164, B:82:0x017c, B:84:0x0182, B:85:0x0193, B:81:0x0170, B:23:0x0055, B:26:0x0060), top: B:91:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean clickNoticeMessage(Context context, Bundle bundle) {
        char c;
        Intent intentWithUrl;
        if (context != null && bundle != null) {
            String string = bundle.getString(JPushInterface.EXTRA_EXTRA);
            if (IsStringUtil.isEmpty(string)) {
                return false;
            }
            try {
                Gson gson = new Gson();
                JPushJsonBean jPushJsonBean = (JPushJsonBean) gson.fromJson(string, JPushJsonBean.class);
                if (jPushJsonBean != null && !IsStringUtil.isEmpty(jPushJsonBean.getOperationType())) {
                    if (1 < Integer.parseInt(jPushJsonBean.getProtocolVersion())) {
                        ToastUtil.showToast(context, 2131821616);
                        return false;
                    }
                    String operationType = jPushJsonBean.getOperationType();
                    int hashCode = operationType.hashCode();
                    char c2 = 65535;
                    if (hashCode == -1655966961) {
                        if (operationType.equals("activity")) {
                            c = 1;
                            if (c != 0) {
                            }
                            return true;
                        }
                        c = 65535;
                        if (c != 0) {
                        }
                        return true;
                    }
                    if (hashCode == 117588 && operationType.equals(JPushJsonBean.OperationType.WEB)) {
                        c = 0;
                        if (c != 0) {
                            JpushWebJsonBean jpushWebJsonBean = (JpushWebJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushWebJsonBean.class);
                            if (IsStringUtil.isEmpty(jpushWebJsonBean.getUrl())) {
                                intentWithUrl = ISFirstWebviewActivity.getIntentWithViewName(context, ISUrlConstant.PUSH_WEB_VIEWNAME_DEFULT_WITH_SCHOOL_IP, jpushWebJsonBean.getParams(), "");
                            } else {
                                intentWithUrl = ISFirstWebviewActivity.getIntentWithUrl(context, jpushWebJsonBean.getUrl(), jpushWebJsonBean.getParams(), "");
                            }
                            if (!tabIsRunning()) {
                                Intent intent = new Intent(context, LoadActivity.class);
                                intent.putExtra("jumpIntent", intentWithUrl);
                                intent.setFlags(268435456);
                                context.startActivity(intent);
                            } else {
                                context.startActivity(intentWithUrl);
                            }
                        } else if (c == 1) {
                            JpushActivityJsonBean jpushActivityJsonBean = (JpushActivityJsonBean) gson.fromJson(jPushJsonBean.getOperationParam(), JpushActivityJsonBean.class);
                            ArrayList<JpushActivityJsonBean.ParamsJsonBean> params = jpushActivityJsonBean.getParams();
                            if (IsStringUtil.isEmpty(jpushActivityJsonBean.getModule())) {
                                return false;
                            }
                            Intent intent2 = new Intent();
                            String module = jpushActivityJsonBean.getModule();
                            switch (module.hashCode()) {
                                case 3052376:
                                    if (module.equals("chat")) {
                                        c2 = 3;
                                        break;
                                    }
                                    break;
                                case 3481937:
                                    if (module.equals("quan")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                                case 197654802:
                                    if (module.equals("blockComment")) {
                                        c2 = 0;
                                        break;
                                    }
                                    break;
                                case 1236319578:
                                    if (module.equals("monitor")) {
                                        c2 = 1;
                                        break;
                                    }
                                    break;
                            }
                            if (c2 == 0) {
                                intent2.setClass(context, CommentActivity.class);
                            } else if (c2 == 1) {
                                intent2.setClass(context, NewMonitorListLibActivity.class);
                            } else if (c2 == 2) {
                                intent2.setClass(context, QuanActivity.class);
                            } else if (c2 == 3) {
                                if (EMClient.getInstance().isConnected()) {
                                    intent2.setClass(context, ChatActivity.class);
                                } else {
                                    ToastUtil.showToast(context, (int) R.string.please_login_first);
                                    return false;
                                }
                            } else {
                                ToastUtil.showToast(context, (int) R.string.nonsupport_function);
                                return false;
                            }
                            if (params != null && params.size() > 0) {
                                Iterator<JpushActivityJsonBean.ParamsJsonBean> it = params.iterator();
                                while (it.hasNext()) {
                                    JpushActivityJsonBean.ParamsJsonBean next = it.next();
                                    intent2.putExtra(next.getName(), next.getParam());
                                }
                            }
                            intent2.addFlags(268435456);
                            if (!tabIsRunning()) {
                                Intent intent3 = new Intent();
                                intent3.setAction("com.xctec.startAPP");
                                intent3.addCategory("android.intent.category.DEFAULT");
                                intent3.putExtra("jumpIntent", intent2);
                                intent3.setFlags(268435456);
                                context.startActivity(intent3);
                            } else {
                                context.startActivity(intent2);
                            }
                        }
                        return true;
                    }
                    c = 65535;
                    if (c != 0) {
                    }
                    return true;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private boolean tabIsRunning() {
        for (Activity activity : ActivityController.isActivityList) {
            if (activity instanceof TabActivity) {
                return true;
            }
        }
        return false;
    }
}