package com.hyphenate.chat;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMLogListener;
import com.hyphenate.EMMultiDeviceListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.a.a;
import com.hyphenate.chat.a.b;
import com.hyphenate.chat.a.c;
import com.hyphenate.chat.adapter.EMAChatClient;
import com.hyphenate.chat.adapter.EMAConnectionListener;
import com.hyphenate.chat.adapter.EMADeviceInfo;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMALogCallbackListener;
import com.hyphenate.chat.adapter.EMAMultiDeviceListener;
import com.hyphenate.chat.adapter.EMANetCallback;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.DeviceUuidFactory;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.hyphenate.util.NetUtils;
import com.hyphenate.util.PathUtil;
import com.hyphenate.util.Utils;
import internal.com.getkeepsafe.relinker.ReLinker;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public class EMClient {
    public static final String TAG = "EMClient";
    public static final String VERSION = "3.9.7";
    private static EMClient instance = null;
    static boolean libraryLoaded = false;
    private AppStateListener appStateListener;
    private EMChatManager chatManager;
    private EMChatRoomManager chatroomManager;
    private ClientLogListener clientLogListener;
    private ConnectivityManager connManager;
    private MyConnectionListener connectionListener;
    private EMContactManager contactManager;
    private EMAChatClient emaObject;
    private EMGroupManager groupManager;
    private b mChatConfigPrivate;
    private Context mContext;
    private MyMultiDeviceListener multiDeviceListenerImpl;
    private volatile EMPresenceManager presenceManager;
    private EMPushManager pushManager;
    private EMChatThreadManager threadManager;
    private EMTranslationManager translationManager;
    private EMUserInfoManager userInfoManager;
    private PowerManager.WakeLock wakeLock;
    private ExecutorService executor = null;
    private ExecutorService mainQueue = Executors.newSingleThreadExecutor();
    private ExecutorService sendQueue = Executors.newSingleThreadExecutor();
    private EMEncryptProvider encryptProvider = null;
    private boolean sdkInited = false;
    private List<EMConnectionListener> connectionListeners = Collections.synchronizedList(new ArrayList());
    private List<EMLogListener> logListeners = Collections.synchronizedList(new ArrayList());
    private EMSmartHeartBeat smartHeartbeat = null;
    private List<EMMultiDeviceListener> multiDeviceListeners = Collections.synchronizedList(new ArrayList());
    private EMAChatClient.EMANetwork currentNetworkType = EMAChatClient.EMANetwork.NETWORK_NONE;
    private boolean mIsLoginWithAgoraToken = false;
    private BroadcastReceiver connectivityBroadcastReceiver = new BroadcastReceiver() { // from class: com.hyphenate.chat.EMClient.11
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                EMLog.d(EMClient.TAG, "skip no connectivity action");
                return;
            }
            EMLog.d(EMClient.TAG, "connectivity receiver onReceiver");
            int i = AnonymousClass15.$SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.getNetworkTypes(EMClient.this.getContext()).ordinal()];
            EMAChatClient.EMANetwork eMANetwork = (i == 1 || i == 2) ? EMAChatClient.EMANetwork.NETWORK_WIFI : i != 3 ? i != 4 ? EMAChatClient.EMANetwork.NETWORK_NONE : EMAChatClient.EMANetwork.NETWORK_CABLE : EMAChatClient.EMANetwork.NETWORK_MOBILE;
            boolean z = EMClient.this.currentNetworkType != EMAChatClient.EMANetwork.NETWORK_NONE;
            boolean z2 = eMANetwork != EMAChatClient.EMANetwork.NETWORK_NONE;
            EMClient.this.currentNetworkType = eMANetwork;
            if (z == z2) {
                EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EMClient.this.smartHeartbeat != null) {
                            EMLog.i(EMClient.TAG, "Network availability no change, just return. " + EMClient.this.currentNetworkType + ", but check ping");
                            EMClient.this.smartHeartbeat.sendPingCheckConnection();
                        }
                    }
                });
                return;
            }
            EMLog.i(EMClient.TAG, "Network availability changed, notify... " + EMClient.this.currentNetworkType);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.11.2
                @Override // java.lang.Runnable
                public void run() {
                    EMClient.this.emaObject.onNetworkChanged(EMClient.this.currentNetworkType);
                }
            });
        }
    };
    private List<Activity> resumeActivityList = new ArrayList();
    private boolean duringChecking = false;

    /* renamed from: com.hyphenate.chat.EMClient$15  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$util$NetUtils$Types;

        static {
            int[] iArr = new int[NetUtils.Types.values().length];
            $SwitchMap$com$hyphenate$util$NetUtils$Types = iArr;
            try {
                iArr[NetUtils.Types.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.OTHERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.ETHERNET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hyphenate$util$NetUtils$Types[NetUtils.Types.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface AppStateListener {
        void onBackground();

        void onForeground();
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface CheckResultListener {
        void onResult(int i, int i2, String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class ClientLogListener extends EMALogCallbackListener {
        ClientLogListener() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onLogCallback$0$com-hyphenate-chat-EMClient$ClientLogListener  reason: not valid java name */
        public /* synthetic */ void m145lambda$onLogCallback$0$comhyphenatechatEMClient$ClientLogListener(String str) {
            synchronized (EMClient.this.logListeners) {
                for (EMLogListener eMLogListener : EMClient.this.logListeners) {
                    try {
                        eMLogListener.onLog(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMALogCallbackListener, com.hyphenate.chat.adapter.EMALogCallbackListenerInterface
        public void onLogCallback(final String str) {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient$ClientLogListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.ClientLogListener.this.m145lambda$onLogCallback$0$comhyphenatechatEMClient$ClientLogListener(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class MyConnectionListener extends EMAConnectionListener {
        MyConnectionListener() {
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onConnected() {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            for (EMConnectionListener eMConnectionListener : EMClient.this.connectionListeners) {
                                eMConnectionListener.onConnected();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onDisconnected(final int i) {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.2
                /* JADX WARN: Can't wrap try/catch for region: R(16:3|4|(8:(1:(1:13))(1:45)|14|15|(2:18|16)|19|20|(4:33|34|(2:37|35)|38)|29)|46|(1:48)|14|15|(1:16)|19|20|(0)|33|34|(1:35)|38|29) */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
                    r1 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:
                    r1.printStackTrace();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x00be, code lost:
                    r1 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
                    r1.printStackTrace();
                 */
                /* JADX WARN: Removed duplicated region for block: B:21:0x007e A[Catch: Exception -> 0x008a, all -> 0x00c4, LOOP:0: B:19:0x0078->B:21:0x007e, LOOP_END, TRY_LEAVE, TryCatch #2 {Exception -> 0x008a, blocks: (B:18:0x006c, B:19:0x0078, B:21:0x007e), top: B:50:0x006c, outer: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00b2 A[Catch: Exception -> 0x00be, all -> 0x00c4, LOOP:1: B:35:0x00ac->B:37:0x00b2, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x00be, blocks: (B:34:0x00a0, B:35:0x00ac, B:37:0x00b2), top: B:46:0x00a0, outer: #1 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    int i2;
                    synchronized (EMClient.this.connectionListeners) {
                        int i3 = i;
                        if (i3 != 206) {
                            if (i3 == 207) {
                                EMSessionManager.getInstance().clearLastLoginUser();
                                EMSessionManager.getInstance().clearLastLoginToken();
                                EMSessionManager.getInstance().clearLastLoginPwd();
                            } else if (i3 != 213 && i3 != 214 && i3 != 216 && i3 != 217 && i3 != 220 && i3 != 305) {
                            }
                            for (EMConnectionListener eMConnectionListener : EMClient.this.connectionListeners) {
                                eMConnectionListener.onDisconnected(i);
                            }
                            i2 = i;
                            if (i2 != 206 || i2 == 207 || i2 == 213 || i2 == 220 || i2 == 305 || i2 == 214 || i2 == 216 || i2 == 217) {
                                for (EMConnectionListener eMConnectionListener2 : EMClient.this.connectionListeners) {
                                    eMConnectionListener2.onLogout(i);
                                }
                            }
                        }
                        EMSessionManager.getInstance().clearLastLoginToken();
                        EMSessionManager.getInstance().clearLastLoginPwd();
                        if (EMClient.this.isSdkInited()) {
                            c.a().i("");
                            c.a().h("");
                        }
                        while (r1.hasNext()) {
                        }
                        i2 = i;
                        if (i2 != 206) {
                        }
                        while (r1.hasNext()) {
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onReceiveToken(String str, long j) {
            if (TextUtils.isEmpty(str) || j <= 0) {
                EMLog.e(EMClient.TAG, "onReceiveToken: params received is invalid");
                return;
            }
            EMClient.this.initLoginWithAgoraData(true, String.valueOf(j), j - System.currentTimeMillis());
            EMClient.this.saveToken();
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public void onTokenNotification(final int i) {
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyConnectionListener.3
                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    synchronized (EMClient.this.connectionListeners) {
                        try {
                            i2 = i;
                        } catch (Exception e) {
                            e.printStackTrace();
                            EMLog.e(EMClient.TAG, "MyConnectionListener onTokenNotification Exception: " + e.getMessage());
                        }
                        if (i2 != 108 && i2 != 401) {
                            for (EMConnectionListener eMConnectionListener : EMClient.this.connectionListeners) {
                                EMLog.d(EMClient.TAG, "MyConnectionListener onTokenWillExpire code: " + i);
                                eMConnectionListener.onTokenWillExpire();
                            }
                        }
                        EMClient.this.logout();
                        for (EMConnectionListener eMConnectionListener2 : EMClient.this.connectionListeners) {
                            EMLog.d(EMClient.TAG, "MyConnectionListener onTokenExpired code: " + i);
                            eMConnectionListener2.onTokenExpired();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAConnectionListener, com.hyphenate.chat.adapter.EMAConnectionListenerInterface
        public boolean verifyServerCert(List<String> list, String str) {
            String str2;
            if (list == null) {
                str2 = "List<String> certschain : null ";
            } else if (TextUtils.isEmpty(str)) {
                str2 = "domain is empty or null ";
            } else {
                EMLog.d(EMClient.TAG, "domain = " + str);
                X509Certificate[] convertToCerts = EasyUtils.convertToCerts(list);
                try {
                    new X509TrustManagerExtensions(EasyUtils.getSystemDefaultTrustManager()).checkServerTrusted(convertToCerts, convertToCerts[0].getType(), str);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    EMLog.e(EMClient.TAG, e.getMessage());
                    str2 = "List<String> certschain :" + list.toString();
                }
            }
            EMLog.d(EMClient.TAG, str2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class MyMultiDeviceListener extends EMAMultiDeviceListener {
        MyMultiDeviceListener() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onThreadEvent$0$com-hyphenate-chat-EMClient$MyMultiDeviceListener  reason: not valid java name */
        public /* synthetic */ void m146lambda$onThreadEvent$0$comhyphenatechatEMClient$MyMultiDeviceListener(int i, String str, List list) {
            synchronized (EMClient.this.multiDeviceListeners) {
                for (EMMultiDeviceListener eMMultiDeviceListener : EMClient.this.multiDeviceListeners) {
                    try {
                        eMMultiDeviceListener.onChatThreadEvent(i, str, list);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onContactEvent(final int i, final String str, final String str2) {
            EMLog.d(EMClient.TAG, "onContactEvent:" + i + " target:" + str + " ext:" + str2);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            for (EMMultiDeviceListener eMMultiDeviceListener : EMClient.this.multiDeviceListeners) {
                                eMMultiDeviceListener.onContactEvent(i, str, str2);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onGroupEvent(final int i, final String str, final List<String> list) {
            EMLog.d(EMClient.TAG, "onGroupEvent:" + i + " target:" + str + " usernames:" + list);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.MyMultiDeviceListener.2
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (EMClient.this.multiDeviceListeners) {
                        try {
                            for (EMMultiDeviceListener eMMultiDeviceListener : EMClient.this.multiDeviceListeners) {
                                eMMultiDeviceListener.onGroupEvent(i, str, list);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAMultiDeviceListener, com.hyphenate.chat.adapter.EMAMultiDeviceListenerInterface
        public void onThreadEvent(final int i, final String str, final List<String> list) {
            EMLog.d(EMClient.TAG, "onThreadEvent:" + i + " target:" + str + " usernames:" + list);
            EMClient.this.execute(new Runnable() { // from class: com.hyphenate.chat.EMClient$MyMultiDeviceListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EMClient.MyMultiDeviceListener.this.m146lambda$onThreadEvent$0$comhyphenatechatEMClient$MyMultiDeviceListener(i, str, list);
                }
            });
        }
    }

    private EMClient() {
    }

    private boolean _loadLibrary(String str) {
        return _loadLibrary(str, true);
    }

    private boolean _loadLibrary(String str, boolean z) {
        try {
            ReLinker.loadLibrary(this.mContext, str);
            return true;
        } catch (Throwable th) {
            if (z) {
                th.printStackTrace();
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLogout(CheckResultListener checkResultListener) {
        if (!isLoggedInBefore()) {
            logout();
            notifyCheckResult(checkResultListener, 5, 0, "");
        }
        this.duringChecking = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void getChatToken(String str, String str2, EMCallBack eMCallBack) {
        String str3;
        EMAError eMAError = new EMAError();
        String chatTokenbyAgoraToken = this.emaObject.getChatTokenbyAgoraToken(str2, eMAError);
        if (eMAError.errCode() == 0) {
            EMLog.d(TAG, "getChatTokenbyAgoraToken success");
            if (chatTokenbyAgoraToken == null || chatTokenbyAgoraToken.length() <= 0) {
                EMLog.e(TAG, "getChatTokenbyAgoraToken response is null");
                str3 = "getChatTokenbyAgoraToken response is null or empty!";
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(chatTokenbyAgoraToken);
                    String optString = jSONObject.optString("access_token");
                    String optString2 = jSONObject.optString("expire_timestamp");
                    long longValue = Long.valueOf(optString2).longValue() - System.currentTimeMillis();
                    if (TextUtils.isEmpty(optString)) {
                        throw new Exception("chatToken  is null or empty!");
                    }
                    initLoginWithAgoraData(true, optString2, longValue);
                    _login(str.toLowerCase(), optString, eMCallBack, false, EMLoginType.LOGIN_AGORA_TOKEN);
                } catch (Exception e) {
                    EMLog.e(TAG, "getChatTokenbyAgoraToken Exception:" + e.getMessage());
                    str3 = "getChatTokenbyAgoraToken Exception:" + e.getMessage();
                }
            }
            eMCallBack.onError(1, str3);
        } else {
            eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
            EMLog.e(TAG, "getChatTokenbyAgoraToken failed error:" + eMAError.errCode() + "  errorMessage:" + eMAError.errMsg());
        }
    }

    private String getDidInfo() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.HARDWARE;
        int i = Build.VERSION.SDK_INT;
        String str4 = Build.VERSION.RELEASE;
        return str + "/" + str2 + "/" + str3 + "/" + i + "/" + str4;
    }

    public static EMClient getInstance() {
        if (instance == null) {
            synchronized (EMClient.class) {
                if (instance == null) {
                    instance = new EMClient();
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getLocationString(boolean z) {
        JSONObject deviceInfo = !z ? getDeviceInfo() : null;
        return deviceInfo == null ? "" : deviceInfo.toString();
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() != 0) {
            throw new HyphenateException(eMAError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLoginWithAgoraData(boolean z, String str, long j) {
        this.mIsLoginWithAgoraToken = z;
        if (z) {
            EMSessionManager.getInstance().setLoginWithAgoraData(z, str, j);
        } else {
            EMSessionManager.getInstance().clearLoginWithAgoraTokenData();
        }
    }

    private void initManagers() {
        EMHttpClient.getInstance().onInit(this.mChatConfigPrivate);
        chatManager();
        contactManager();
        groupManager();
        chatroomManager();
        presenceManager();
        chatThreadManager();
        setNatvieNetworkCallback();
        EMSessionManager.getInstance().init(this, this.emaObject.getSessionManager());
    }

    private void loadLibrary() {
        if (libraryLoaded) {
            return;
        }
        _loadLibrary("cipherdb", false);
        ReLinker.loadLibrary(this.mContext, "hyphenate");
        libraryLoaded = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCheckResult(CheckResultListener checkResultListener, int i, int i2, String str) {
        if (checkResultListener == null) {
            return;
        }
        checkResultListener.onResult(i, i2, str);
    }

    private void registerActivityLifecycleCallbacks() {
        if (Utils.isSdk14()) {
            ((Application) this.mContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.hyphenate.chat.EMClient.12
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    if (EMClient.this.resumeActivityList.contains(activity)) {
                        return;
                    }
                    EMClient.this.resumeActivityList.add(activity);
                    if (EMClient.this.resumeActivityList.size() != 1 || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onForeground();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    EMClient.this.resumeActivityList.remove(activity);
                    if (!EMClient.this.resumeActivityList.isEmpty() || EMClient.this.appStateListener == null) {
                        return;
                    }
                    EMClient.this.appStateListener.onBackground();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveToken() {
        if (this.emaObject == null) {
            return;
        }
        EMAError eMAError = new EMAError();
        String userToken = this.emaObject.getUserToken(false, eMAError);
        if (eMAError.errCode() == 0) {
            EMSessionManager.getInstance().setLastLoginToken(userToken);
            EMSessionManager.getInstance().setLastLoginWithToken(true);
            EMSessionManager.getInstance().clearLastLoginPwd();
            if (this.mIsLoginWithAgoraToken) {
                EMSessionManager.getInstance().startCountDownTokenAvailableTime(this.connectionListener);
            }
        }
    }

    void _login(final String str, final String str2, final EMCallBack eMCallBack, final boolean z, final EMLoginType eMLoginType) {
        if (getChatConfigPrivate() == null || !this.sdkInited) {
            eMCallBack.onError(1, "");
            return;
        }
        EMLog.e(TAG, "emchat manager login in process:" + Process.myPid());
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.8
            @Override // java.lang.Runnable
            public void run() {
                EMLog.e(EMClient.TAG, "emchat manager login in process:" + Process.myPid() + " threadName:" + Thread.currentThread().getName() + " ID:" + Thread.currentThread().getId());
                if (str == null) {
                    eMCallBack.onError(101, "Invalid user name");
                    return;
                }
                EMAError eMAError = new EMAError();
                EMClient.this.emaObject.login(str, str2, z, eMLoginType.ordinal(), eMAError);
                if (eMAError.errCode() == 0) {
                    EMSessionManager.getInstance().setLastLoginUser(str);
                    if (eMLoginType == EMLoginType.LOGIN_TOKEN || eMLoginType == EMLoginType.LOGIN_AGORA_TOKEN) {
                        EMClient.this.saveToken();
                    } else {
                        EMSessionManager.getInstance().setLastLoginPwd(str2);
                        EMSessionManager.getInstance().setLastLoginWithToken(false);
                        EMSessionManager.getInstance().clearLastLoginToken();
                    }
                    EMClient.this.onNewLogin();
                    EMPushHelper.getInstance().register();
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                    if (eMAError.errCode() == 200 && EMClient.this.mIsLoginWithAgoraToken) {
                        EMClient.this.emaObject.renewToken(str2);
                        EMSessionManager.getInstance().setLastLoginToken(str2);
                        EMSessionManager.getInstance().startCountDownTokenAvailableTime(EMClient.this.connectionListener);
                    }
                }
                if (eMAError.errCode() == 0) {
                    if (EMClient.this.getOptions().isEnableStatistics()) {
                        EMClient eMClient = EMClient.this;
                        eMClient.setPresence(eMClient.getLocationString(z));
                    } else {
                        EMLog.d(EMClient.TAG, "statistics is not enabled");
                    }
                }
                if (eMAError.errCode() == 202) {
                    EMSessionManager.getInstance().clearLastLoginPwd();
                    EMSessionManager.getInstance().clearLastLoginToken();
                }
            }
        });
    }

    public void addConnectionListener(final EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            if (!this.connectionListeners.contains(eMConnectionListener)) {
                this.connectionListeners.add(eMConnectionListener);
            }
        }
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.6
            @Override // java.lang.Runnable
            public void run() {
                if (EMClient.this.isConnected()) {
                    eMConnectionListener.onConnected();
                } else {
                    eMConnectionListener.onDisconnected(2);
                }
            }
        });
    }

    public void addLogListener(EMLogListener eMLogListener) {
        if (eMLogListener == null) {
            return;
        }
        synchronized (this.logListeners) {
            if (!this.logListeners.contains(eMLogListener)) {
                this.logListeners.add(eMLogListener);
            }
        }
    }

    public void addMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.add(eMMultiDeviceListener);
    }

    public void changeAppkey(String str) throws HyphenateException {
        EMAError changeAppkey = this.emaObject.changeAppkey(str);
        if (changeAppkey.errCode() == 0) {
            getOptions().updatePath(str);
        }
        handleError(changeAppkey);
    }

    public EMChatManager chatManager() {
        if (this.chatManager == null) {
            synchronized (EMClient.class) {
                if (this.chatManager == null) {
                    this.chatManager = new EMChatManager(this, this.emaObject.getChatManager(), this.emaObject.getReactionManager());
                }
            }
        }
        return this.chatManager;
    }

    public EMChatThreadManager chatThreadManager() {
        if (this.threadManager == null) {
            synchronized (EMClient.class) {
                if (this.threadManager == null) {
                    this.threadManager = new EMChatThreadManager(this, this.emaObject.getThreadManager());
                }
            }
        }
        return this.threadManager;
    }

    public EMChatRoomManager chatroomManager() {
        if (this.chatroomManager == null) {
            synchronized (EMClient.class) {
                if (this.chatroomManager == null) {
                    this.chatroomManager = new EMChatRoomManager(this, this.emaObject.getChatRoomManager());
                }
            }
        }
        return this.chatroomManager;
    }

    public void check(final String str, final String str2, final CheckResultListener checkResultListener) {
        if (this.duringChecking) {
            EMLog.i("EMServiceChecker", "During service checking, please hold on...");
            return;
        }
        this.duringChecking = true;
        if (isLoggedInBefore()) {
            str = getCurrentUser();
            str2 = EMSessionManager.getInstance().getLastLoginPwd();
        }
        new Thread(new Runnable() { // from class: com.hyphenate.chat.EMClient.14
            @Override // java.lang.Runnable
            public void run() {
                EMClient.this.emaObject.check(str, str2, new EMAChatClient.CheckResultListener() { // from class: com.hyphenate.chat.EMClient.14.1
                    @Override // com.hyphenate.chat.adapter.EMAChatClient.CheckResultListener
                    public void onResult(int i, int i2, String str3) {
                        EMLog.i("EMServiceChecker", "type: " + i + ", result: " + i2 + ", desc: " + str3);
                        EMClient.this.notifyCheckResult(checkResultListener, i, i2, str3);
                        if (i2 != 0) {
                            EMClient.this.duringChecking = false;
                        } else if (i == 3) {
                            EMClient.this.checkLogout(checkResultListener);
                        }
                    }
                });
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void checkTokenAvailability() {
        if (this.mIsLoginWithAgoraToken) {
            EMSessionManager.getInstance().checkTokenAvailability(this.connectionListener);
        }
    }

    public String compressLogs() throws HyphenateException {
        EMAError eMAError = new EMAError();
        String compressLogs = this.emaObject.compressLogs(eMAError);
        handleError(eMAError);
        return compressLogs;
    }

    public EMContactManager contactManager() {
        if (this.contactManager == null) {
            synchronized (EMClient.class) {
                if (this.contactManager == null) {
                    this.contactManager = new EMContactManager(this, this.emaObject.getContactManager());
                }
            }
        }
        return this.contactManager;
    }

    public void createAccount(String str, String str2) throws HyphenateException {
        String lowerCase = str.toLowerCase();
        if (!Pattern.compile("^[a-zA-Z0-9_.-]+$").matcher(lowerCase).find()) {
            throw new HyphenateException(205, "illegal user name");
        }
        handleError(this.emaObject.createAccount(lowerCase, str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void disconnect() {
        EMLog.d(TAG, "disconnect");
        this.emaObject.disconnect();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void executeOnMainQueue(Runnable runnable) {
        this.mainQueue.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void executeOnSendQueue(Runnable runnable) {
        this.sendQueue.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void forceReconnect() {
        EMLog.d(TAG, "forceReconnect");
        disconnect();
        reconnect();
    }

    public String getAccessToken() {
        return getChatConfigPrivate().m();
    }

    public b getChatConfigPrivate() {
        return this.mChatConfigPrivate;
    }

    public Context getContext() {
        return this.mContext;
    }

    public synchronized String getCurrentUser() {
        if (EMSessionManager.getInstance().currentUser != null && EMSessionManager.getInstance().currentUser.username != null && !EMSessionManager.getInstance().currentUser.username.equals("")) {
            return EMSessionManager.getInstance().currentUser.username;
        }
        return EMSessionManager.getInstance().getLastLoginUser();
    }

    public JSONObject getDeviceInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceid", new DeviceUuidFactory(this.mContext).getDeviceUuid().toString());
            jSONObject.put("app-id", this.mContext.getPackageName());
            jSONObject.put("hid", getInstance().getCurrentUser());
            jSONObject.put("os", "android");
            jSONObject.put("os-version", Build.VERSION.RELEASE);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
        } catch (JSONException e) {
            EMLog.d(TAG, e.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EMEncryptProvider getEncryptProvider() {
        if (this.encryptProvider == null) {
            EMLog.d(TAG, "encrypt provider is not set, create default");
            this.encryptProvider = new EMEncryptProvider() { // from class: com.hyphenate.chat.EMClient.10
                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] decrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.emaObject.getSessionManager().decrypt(new String(bArr)).getBytes();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return bArr;
                    }
                }

                @Override // com.hyphenate.chat.EMEncryptProvider
                public byte[] encrypt(byte[] bArr, String str) {
                    try {
                        return EMClient.this.emaObject.getSessionManager().encrypt(new String(bArr)).getBytes();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return bArr;
                    }
                }
            };
        }
        return this.encryptProvider;
    }

    public List<EMDeviceInfo> getLoggedInDevicesFromServer(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMADeviceInfo> loggedInDevicesFromServer = this.emaObject.getLoggedInDevicesFromServer(str, str2, eMAError);
        handleError(eMAError);
        ArrayList arrayList = new ArrayList();
        for (EMADeviceInfo eMADeviceInfo : loggedInDevicesFromServer) {
            arrayList.add(new EMDeviceInfo(eMADeviceInfo));
        }
        return arrayList;
    }

    public EMOptions getOptions() {
        return this.mChatConfigPrivate.b();
    }

    public void getUserTokenFromServer(final String str, final String str2, final EMValueCallBack<String> eMValueCallBack) {
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.7
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                String userTokenFromServer = EMClient.this.emaObject.getUserTokenFromServer(str, str2, eMAError);
                if (eMValueCallBack == null) {
                    return;
                }
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(userTokenFromServer);
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public EMGroupManager groupManager() {
        if (this.groupManager == null) {
            synchronized (EMClient.class) {
                if (this.groupManager == null) {
                    this.groupManager = new EMGroupManager(this, this.emaObject.getGroupManager());
                }
            }
        }
        return this.groupManager;
    }

    public void init(Context context, EMOptions eMOptions) {
        if (this.sdkInited) {
            return;
        }
        final EMTimeTag eMTimeTag = new EMTimeTag();
        eMTimeTag.start();
        this.mContext = context.getApplicationContext();
        this.connManager = (ConnectivityManager) context.getSystemService("connectivity");
        registerActivityLifecycleCallbacks();
        loadLibrary();
        b bVar = new b();
        this.mChatConfigPrivate = bVar;
        bVar.a(context, eMOptions);
        eMOptions.setConfig(this.mChatConfigPrivate);
        getChatConfigPrivate().f(new DeviceUuidFactory(context).getDeviceUuid().toString());
        b chatConfigPrivate = getChatConfigPrivate();
        chatConfigPrivate.i(Build.MANUFACTURER + Build.MODEL);
        getChatConfigPrivate().g(getDidInfo());
        getChatConfigPrivate().h(UUID.randomUUID().toString());
        EMPushConfig pushConfig = eMOptions.getPushConfig();
        if (pushConfig == null) {
            pushConfig = new EMPushConfig.Builder(this.mContext).build();
        }
        EMPushHelper.getInstance().init(context, new EMPushConfig.Builder(this.mContext, pushConfig).build());
        this.emaObject = EMAChatClient.create(this.mChatConfigPrivate.a);
        ClientLogListener clientLogListener = new ClientLogListener();
        this.clientLogListener = clientLogListener;
        this.emaObject.addLogCallbackListener(clientLogListener);
        MyConnectionListener myConnectionListener = new MyConnectionListener();
        this.connectionListener = myConnectionListener;
        this.emaObject.addConnectionListener(myConnectionListener);
        MyMultiDeviceListener myMultiDeviceListener = new MyMultiDeviceListener();
        this.multiDeviceListenerImpl = myMultiDeviceListener;
        this.emaObject.addMultiDeviceListener(myMultiDeviceListener);
        this.executor = Executors.newCachedThreadPool();
        initManagers();
        this.mIsLoginWithAgoraToken = EMSessionManager.getInstance().getIsLoginWithAgoraToken();
        final String lastLoginUser = EMSessionManager.getInstance().getLastLoginUser();
        EMLog.e(TAG, "is autoLogin : " + eMOptions.getAutoLogin());
        EMLog.e(TAG, "lastLoginUser : " + lastLoginUser);
        EMLog.e(TAG, "hyphenate SDK is initialized with version : " + getChatConfigPrivate().e());
        this.wakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, "emclient");
        com.hyphenate.notification.core.b.a().a(context);
        this.sdkInited = true;
        this.mContext.registerReceiver(this.connectivityBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        onNetworkChanged();
        if (!eMOptions.getAutoLogin() || !isLoggedInBefore()) {
            eMTimeTag.stop();
            EMLog.d(TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
            return;
        }
        final String lastLoginToken = EMSessionManager.getInstance().getLastLoginToken();
        final String lastLoginPwd = EMSessionManager.getInstance().getLastLoginPwd();
        EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
        final EMCallBack eMCallBack = new EMCallBack() { // from class: com.hyphenate.chat.EMClient.1
            @Override // com.hyphenate.EMCallBack
            public void onError(int i, String str) {
                Log.d(EMClient.TAG, "hyphenate login onError");
                eMTimeTag.stop();
                EMLog.d(EMClient.TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i, String str) {
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                EMSessionManager.getInstance().currentUser = new EMContact(lastLoginUser);
                Log.d(EMClient.TAG, "hyphenate login onSuccess");
                eMTimeTag.stop();
                EMLog.d(EMClient.TAG, "[Collector][sdk init]init time is : " + eMTimeTag.timeStr());
            }
        };
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.2
            @Override // java.lang.Runnable
            public void run() {
                EMClient.this.getChatConfigPrivate().b(lastLoginUser);
                EMClient.this.groupManager().loadAllGroups();
                EMClient.this.chatManager().loadAllConversationsFromDB();
                EMClient.this._login(lastLoginUser, EMSessionManager.getInstance().isLastLoginWithToken() ? lastLoginToken : lastLoginPwd, eMCallBack, true, EMSessionManager.getInstance().isLastLoginWithToken() ? EMLoginType.LOGIN_TOKEN : EMLoginType.LOGIN_PASSWORD);
            }
        });
    }

    public boolean isConnected() {
        return this.emaObject.isConnected();
    }

    public boolean isFCMAvailable() {
        return EMPushHelper.getInstance().getPushType() == EMPushType.FCM;
    }

    public boolean isLoggedIn() {
        return this.emaObject.isLoggedIn();
    }

    public boolean isLoggedInBefore() {
        EMSessionManager eMSessionManager = EMSessionManager.getInstance();
        String lastLoginUser = eMSessionManager.getLastLoginUser();
        if (TextUtils.isEmpty(lastLoginUser)) {
            return false;
        }
        String lastLoginPwd = eMSessionManager.getLastLoginPwd();
        String lastLoginToken = eMSessionManager.getLastLoginToken();
        if (lastLoginUser != null && !lastLoginUser.isEmpty()) {
            if (lastLoginPwd != null && !lastLoginPwd.isEmpty()) {
                return true;
            }
            if (lastLoginToken != null && !lastLoginToken.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSdkInited() {
        return this.sdkInited;
    }

    public void kickAllDevices(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickAllDevices(str, str2, eMAError);
        handleError(eMAError);
    }

    public void kickDevice(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.kickDevice(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public void login(String str, String str2, EMCallBack eMCallBack) {
        if (str == null || str2 == null || str.equals("") || str2.equals("")) {
            eMCallBack.onError(110, "username or password is null or empty!");
        } else if (TextUtils.isEmpty(getChatConfigPrivate().k())) {
            eMCallBack.onError(110, "please setup your App Key  either in AndroidManifest.xml or through the EMOptions");
        } else if (!this.sdkInited) {
            eMCallBack.onError(1, "sdk not initialized");
        } else {
            String lowerCase = str.toLowerCase();
            initLoginWithAgoraData(false, "", 0L);
            _login(lowerCase, str2, eMCallBack, false, EMLoginType.LOGIN_PASSWORD);
        }
    }

    public void loginWithAgoraToken(String str, String str2, EMCallBack eMCallBack) {
        if (TextUtils.isEmpty(getChatConfigPrivate().k())) {
            eMCallBack.onError(110, "please setup your App Key  either in AndroidManifest.xml or through the EMOptions");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            eMCallBack.onError(110, "username or agoraToken is null or empty!");
        } else if (this.sdkInited) {
            _login(str.toLowerCase(), str2, eMCallBack, false, EMLoginType.LOGIN_AGORA_TOKEN);
        } else {
            eMCallBack.onError(1, "sdk not initialized");
        }
    }

    public void loginWithToken(String str, String str2, EMCallBack eMCallBack) {
        if (TextUtils.isEmpty(getChatConfigPrivate().k())) {
            eMCallBack.onError(110, "please setup your App Key  either in AndroidManifest.xml or through the EMOptions");
        } else if (str == null || str2 == null || str.equals("") || str2.equals("")) {
            eMCallBack.onError(110, "username or token is null or empty!");
        } else if (!this.sdkInited) {
            eMCallBack.onError(1, "sdk not initialized");
        } else {
            String lowerCase = str.toLowerCase();
            initLoginWithAgoraData(false, "", 0L);
            _login(lowerCase, str2, eMCallBack, false, EMLoginType.LOGIN_TOKEN);
        }
    }

    public int logout(boolean z) {
        if (this.emaObject.isLogout()) {
            EMPushHelper.getInstance().unregister(false);
            EMLog.e(TAG, "already logout, skip unbind token");
        } else {
            String q = c.a().q();
            String r = c.a().r();
            if (!TextUtils.isEmpty(q) && !TextUtils.isEmpty(r)) {
                try {
                    pushManager().unBindDeviceToken();
                } catch (Exception unused) {
                    return 212;
                }
            } else if (!EMPushHelper.getInstance().unregister(z)) {
                return 212;
            }
        }
        logout();
        return 0;
    }

    void logout() {
        EMLog.d(TAG, " SDK Logout");
        try {
            BroadcastReceiver broadcastReceiver = this.connectivityBroadcastReceiver;
            if (broadcastReceiver != null) {
                this.mContext.unregisterReceiver(broadcastReceiver);
            }
        } catch (Exception unused) {
        }
        EMSessionManager.getInstance().clearLastLoginUser();
        EMSessionManager.getInstance().clearLastLoginToken();
        EMSessionManager.getInstance().clearLoginWithAgoraTokenData();
        EMSmartHeartBeat eMSmartHeartBeat = this.smartHeartbeat;
        if (eMSmartHeartBeat != null) {
            eMSmartHeartBeat.stop();
        }
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
        EMAChatClient eMAChatClient = this.emaObject;
        if (eMAChatClient != null) {
            eMAChatClient.logout();
        }
        EMChatManager eMChatManager = this.chatManager;
        if (eMChatManager != null) {
            eMChatManager.onLogout();
        }
        EMGroupManager eMGroupManager = this.groupManager;
        if (eMGroupManager != null) {
            eMGroupManager.onLogout();
        }
        EMContactManager eMContactManager = this.contactManager;
        if (eMContactManager != null) {
            eMContactManager.onLogout();
        }
        EMChatRoomManager eMChatRoomManager = this.chatroomManager;
        if (eMChatRoomManager != null) {
            eMChatRoomManager.onLogout();
        }
        try {
            a.a().f();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (b.a()) {
            com.hyphenate.a.a.c();
        }
    }

    void logout(final EMCallBack eMCallBack) {
        Thread thread = new Thread() { // from class: com.hyphenate.chat.EMClient.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onProgress(0, null);
                }
                EMClient.this.logout();
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        };
        thread.setPriority(9);
        thread.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hyphenate.chat.EMClient$4] */
    public void logout(final boolean z, final EMCallBack eMCallBack) {
        new Thread() { // from class: com.hyphenate.chat.EMClient.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int logout = EMClient.this.logout(z);
                if (logout != 0) {
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onError(logout, "faild to unbind device token");
                        return;
                    }
                    return;
                }
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onSuccess();
                }
            }
        }.start();
    }

    public void notifyTokenExpired(String str) {
        if (this.connectionListener == null || !this.mIsLoginWithAgoraToken) {
            return;
        }
        try {
            String optString = new JSONObject(str).optString("error_description");
            EMLog.e(TAG, "notifyTokenExpired--errorDescription:" + optString);
            if (optString.contains("milliseconds ago") || optString.contains("has expired") || optString.contains("Unable to authenticate due to expired access Token")) {
                this.connectionListener.onTokenNotification(401);
                EMLog.e(TAG, "notifyTokenExpired--onTokenNotification(401) ");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onNetworkChanged() {
        try {
            if (!NetUtils.isWifiConnected(this.mContext) && !NetUtils.isOthersConnected(this.mContext)) {
                if (NetUtils.isMobileConnected(this.mContext)) {
                    EMLog.d(TAG, "has mobile connection");
                    this.currentNetworkType = EMAChatClient.EMANetwork.NETWORK_MOBILE;
                    this.emaObject.onNetworkChanged(EMAChatClient.EMANetwork.NETWORK_MOBILE);
                    return;
                } else if (NetUtils.isEthernetConnected(this.mContext)) {
                    EMLog.d(TAG, "has ethernet connection");
                    this.currentNetworkType = EMAChatClient.EMANetwork.NETWORK_CABLE;
                    this.emaObject.onNetworkChanged(EMAChatClient.EMANetwork.NETWORK_CABLE);
                    return;
                } else {
                    this.currentNetworkType = EMAChatClient.EMANetwork.NETWORK_NONE;
                    EMLog.d(TAG, "no data connection");
                    this.emaObject.onNetworkChanged(EMAChatClient.EMANetwork.NETWORK_NONE);
                    return;
                }
            }
            EMLog.d(TAG, "has wifi connection");
            this.currentNetworkType = EMAChatClient.EMANetwork.NETWORK_WIFI;
            this.emaObject.onNetworkChanged(EMAChatClient.EMANetwork.NETWORK_WIFI);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onNetworkChanged(EMAChatClient.EMANetwork eMANetwork) {
        this.emaObject.onNetworkChanged(eMANetwork);
    }

    void onNewLogin() {
        EMLog.d(TAG, "on new login created");
        PathUtil.getInstance().initDirs(getChatConfigPrivate().k(), EMSessionManager.getInstance().getLastLoginUser(), this.mContext);
        a.a().a(this.mChatConfigPrivate);
        if (this.smartHeartbeat == null) {
            this.smartHeartbeat = EMSmartHeartBeat.create(this.mContext);
        }
        if (getChatConfigPrivate().a.hasHeartBeatCustomizedParams()) {
            this.smartHeartbeat.setCustomizedParams(getChatConfigPrivate().a.getWifiHeartBeatCustomizedParams(), getChatConfigPrivate().a.getMobileHeartBeatCustomizedParams());
        }
        this.smartHeartbeat.onInit();
        if (getOptions().getFixedInterval() != -1) {
            this.smartHeartbeat.setFixedInterval(getOptions().getFixedInterval());
        }
    }

    public EMPresenceManager presenceManager() {
        if (this.presenceManager == null) {
            synchronized (EMClient.class) {
                if (this.presenceManager == null) {
                    this.presenceManager = new EMPresenceManager(this.emaObject.getPresenceManager());
                }
            }
        }
        return this.presenceManager;
    }

    public EMPushManager pushManager() {
        if (this.pushManager == null) {
            synchronized (EMClient.class) {
                if (this.pushManager == null) {
                    this.pushManager = new EMPushManager(this, this.emaObject.getPushMnager());
                }
            }
        }
        return this.pushManager;
    }

    void reconnect() {
        EMLog.d(TAG, "reconnect");
        this.wakeLock.acquire();
        this.emaObject.reconnect();
        if (this.wakeLock.isHeld()) {
            this.wakeLock.release();
        }
    }

    public void removeConnectionListener(EMConnectionListener eMConnectionListener) {
        if (eMConnectionListener == null) {
            return;
        }
        synchronized (this.connectionListeners) {
            this.connectionListeners.remove(eMConnectionListener);
        }
    }

    public void removeLogListener(EMLogListener eMLogListener) {
        if (eMLogListener == null) {
            return;
        }
        synchronized (this.logListeners) {
            this.logListeners.remove(eMLogListener);
        }
    }

    public void removeMultiDeviceListener(EMMultiDeviceListener eMMultiDeviceListener) {
        this.multiDeviceListeners.remove(eMMultiDeviceListener);
    }

    public void renewToken(final String str) {
        if (this.mIsLoginWithAgoraToken && this.emaObject.isLoggedIn()) {
            execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.3
                @Override // java.lang.Runnable
                public void run() {
                    EMClient eMClient = EMClient.this;
                    eMClient.getChatToken(eMClient.getCurrentUser(), str, new EMCallBack() { // from class: com.hyphenate.chat.EMClient.3.1
                        @Override // com.hyphenate.EMCallBack
                        public void onError(int i, String str2) {
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onProgress(int i, String str2) {
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onSuccess() {
                        }
                    });
                }
            });
        } else {
            EMLog.e(TAG, "the method  excepted to be called when login by agoraToken and login state is loggeIn");
        }
    }

    public void sendFCMTokenToServer(String str) {
        EMLog.d(TAG, "sendFCMTokenToServer: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(getCurrentUser())) {
            EMLog.i(TAG, "No user login currently, stop upload the token.");
            return;
        }
        EMPushType pushType = EMPushHelper.getInstance().getPushType();
        EMLog.i(TAG, "pushType: " + pushType);
        if (pushType == EMPushType.FCM) {
            EMPushHelper.getInstance().onReceiveToken(pushType, str);
        }
    }

    public void sendHMSPushTokenToServer(String str) {
        if (EMPushHelper.getInstance().getPushType() == EMPushType.HMSPUSH) {
            EMPushHelper.getInstance().onReceiveToken(EMPushType.HMSPUSH, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean sendPing(boolean z, long j) {
        return this.emaObject.sendPing(z, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAppStateListener(AppStateListener appStateListener) {
        this.appStateListener = appStateListener;
    }

    public void setDebugMode(boolean z) {
        String e;
        if (this.sdkInited && (e = a.a().e()) != null) {
            z = Boolean.parseBoolean(e);
        }
        EMLog.debugMode = z;
        getChatConfigPrivate().c(z);
    }

    void setEncryptProvider(EMEncryptProvider eMEncryptProvider) {
        this.encryptProvider = eMEncryptProvider;
    }

    void setNatvieNetworkCallback() {
        this.mChatConfigPrivate.a.setNetCallback(new EMANetCallback() { // from class: com.hyphenate.chat.EMClient.9
            @Override // com.hyphenate.chat.adapter.EMANetCallback
            public int getNetState() {
                EMAChatClient.EMANetwork eMANetwork;
                if (NetUtils.hasDataConnection(EMClient.this.mContext)) {
                    if (NetUtils.isWifiConnected(EMClient.this.mContext) || NetUtils.isOthersConnected(EMClient.this.mContext)) {
                        eMANetwork = EMAChatClient.EMANetwork.NETWORK_WIFI;
                    } else if (NetUtils.isMobileConnected(EMClient.this.mContext)) {
                        eMANetwork = EMAChatClient.EMANetwork.NETWORK_MOBILE;
                    } else if (NetUtils.isEthernetConnected(EMClient.this.mContext)) {
                        eMANetwork = EMAChatClient.EMANetwork.NETWORK_CABLE;
                    }
                    return eMANetwork.ordinal();
                }
                eMANetwork = EMAChatClient.EMANetwork.NETWORK_NONE;
                return eMANetwork.ordinal();
            }
        });
    }

    void setPresence(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        execute(new Runnable() { // from class: com.hyphenate.chat.EMClient.13
            @Override // java.lang.Runnable
            public void run() {
                EMClient.this.emaObject.setPresence(str);
            }
        });
    }

    public EMTranslationManager translationManager() {
        if (this.translationManager == null) {
            synchronized (EMClient.class) {
                if (this.translationManager == null) {
                    this.translationManager = new EMTranslationManager(this.emaObject.getTranslateManager());
                }
            }
        }
        return this.translationManager;
    }

    public void uploadLog(EMCallBack eMCallBack) {
        chatManager().emaObject.uploadLog();
    }

    public EMUserInfoManager userInfoManager() {
        if (this.userInfoManager == null) {
            synchronized (EMClient.class) {
                if (this.userInfoManager == null) {
                    this.userInfoManager = new EMUserInfoManager(this.emaObject.getUserInfoManager());
                }
            }
        }
        return this.userInfoManager;
    }
}