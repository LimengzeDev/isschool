package com.monitor.utils;

import android.util.Log;
import com.company.NetSDK.CB_fDisConnect;
import com.company.NetSDK.INetSDK;
import com.company.NetSDK.NET_DEVICEINFO;
import com.company.NetSDK.NET_LOGIN_PARAM;
import com.company.NetSDK.NET_PARAM;

public class DahuaLoginModule {
    public static final int NET_LOGIN_ERROR_BLACKLIST = -2147483543;
    public static final int NET_LOGIN_ERROR_BUSY = -2147483542;
    public static final int NET_LOGIN_ERROR_CONNECT = -2147483541;
    public static final int NET_LOGIN_ERROR_LOCKED = -2147483544;
    public static final int NET_LOGIN_ERROR_NETWORK = -2147483540;
    public static final int NET_LOGIN_ERROR_PASSWORD = -2147483548;
    public static final int NET_LOGIN_ERROR_RELOGGIN = -2147483545;
    public static final int NET_LOGIN_ERROR_TIMEOUT = -2147483546;
    public static final int NET_LOGIN_ERROR_USER = -2147483547;
    public static final int NET_USER_FLASEPWD_TRYTIME = -2147483562;
    private static volatile DahuaLoginModule instance;
    private NET_DEVICEINFO mDeviceInfo;
    private NET_LOGIN_PARAM pstLoginParam;
    private int mLoginType = 0;
    private int mErrorCode = 0;
    private boolean mbInit = false;
    private long mLoginHandle = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum LOGIN_TYPE {
        IP,
        P2P
    }

    private DahuaLoginModule() {
        setLoginType(LOGIN_TYPE.IP);
    }

    public static DahuaLoginModule getInstance() {
        if (instance == null) {
            synchronized (DahuaLoginModule.class) {
                if (instance == null) {
                    instance = new DahuaLoginModule();
                }
            }
        }
        return instance;
    }

    private void setLoginType(LOGIN_TYPE login_type) {
        if (LOGIN_TYPE.IP == login_type) {
            this.mLoginType = 20;
        } else if (LOGIN_TYPE.P2P == login_type) {
            this.mLoginType = 19;
        }
    }

    public NET_DEVICEINFO getDeviceInfo() {
        return this.mDeviceInfo;
    }

    public long getLoginHandle() {
        return this.mLoginHandle;
    }

    public boolean login(String str, String str2, String str3, String str4) {
        initSDK();
        if (this.mLoginHandle != 0) {
            logout();
            this.mLoginHandle = 0L;
        }
        Integer num = new Integer(0);
        this.mDeviceInfo = new NET_DEVICEINFO();
        long LoginEx = INetSDK.LoginEx(str, Integer.parseInt(str2), str3, str4, this.mLoginType, (Object) null, this.mDeviceInfo, num);
        this.mLoginHandle = LoginEx;
        if (0 == LoginEx) {
            this.mErrorCode = INetSDK.GetLastError();
            Log.e("DahuaLoginModule", "Failed to Login Device " + str);
            return false;
        }
        return true;
    }

    private void initSDK() {
        INetSDK.LoadLibrarys();
        if (this.mbInit) {
            Log.d("GifHeaderParser", "Already init.");
            return;
        }
        this.mbInit = true;
        if (!INetSDK.Init(new DeviceDisConnect())) {
            Log.e("GifHeaderParser", "init NetSDK error!");
            return;
        }
        NET_PARAM net_param = new NET_PARAM();
        net_param.nConnectTime = 6000;
        net_param.nWaittime = 6000;
        net_param.nSearchRecordTime = 30000;
        INetSDK.SetNetworkParam(net_param);
    }

    public boolean logout() {
        long j = this.mLoginHandle;
        if (0 == j) {
            return false;
        }
        boolean Logout = INetSDK.Logout(j);
        if (Logout) {
            this.mLoginHandle = 0L;
        }
        return Logout;
    }

    public int errorCode() {
        return this.mErrorCode;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class DeviceDisConnect implements CB_fDisConnect {
        public void invoke(long j, String str, int i) {
        }

        public DeviceDisConnect() {
        }
    }
}