package com.xckj.base.Utils.tool;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.vivo.push.PushClientConstants;
import com.xckj.base.R;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.bean.utils.PhoneInfo;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.Reader;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class PhoneInfoUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static String imsiRestult = null;
    private static String mPhoneNumber = "";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class NetState {
        public static final int CONNECTION_2G = 2;
        public static final int CONNECTION_3G = 3;
        public static final int CONNECTION_4G = 4;
        public static final int CONNECTION_WIFI = 1;
        public static final int NO_NET_CONNECTION = 0;
    }

    public static String getMacAddress(Context context) {
        String readLine;
        String str = "";
        try {
            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address").getInputStream()));
            while (true) {
                if (lineNumberReader.readLine() == null) {
                    break;
                }
                str = str + readLine.trim();
            }
            lineNumberReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return IsStringUtil.isEmpty(str) ? getMacAddr() : str;
    }

    public static String getOSVersion(Context context) {
        Log.e("MODEL", "VERSION.RELEASE:*****" + Build.VERSION.RELEASE);
        return Build.VERSION.RELEASE;
    }

    public static String getImsi(final Activity activity) {
        if (IsStringUtil.isEmpty(imsiRestult)) {
            if (ContextCompat.checkSelfPermission(activity, Permission.READ_PHONE_STATE) != 0) {
                PermissionDialog.showPermissionDialog(activity, activity.getString(R.string.permission_no_phone_info_imei), new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.1
                    @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        AndPermission.with(activity).permission(Permission.READ_PHONE_STATE).onGranted(new Action() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.1.2
                            static final /* synthetic */ boolean $assertionsDisabled = false;

                            @Override // com.yanzhenjie.permission.Action
                            public void onAction(List<String> list) {
                                TelephonyManager telephonyManager = (TelephonyManager) activity.getSystemService("phone");
                                if (IsStringUtil.isEmpty(telephonyManager.getSubscriberId())) {
                                    return;
                                }
                                String unused = PhoneInfoUtil.imsiRestult = telephonyManager.getSubscriberId();
                            }
                        }).onDenied(new Action() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.1.1
                            @Override // com.yanzhenjie.permission.Action
                            public void onAction(List<String> list) {
                                if (list.contains(Permission.READ_PHONE_STATE)) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(activity);
                                    ISAlertDialog iSAlertDialog2 = new ISAlertDialog(activity, R.style.ISDialogTheme);
                                    iSAlertDialog2.setTitle(R.string.toast_tishi);
                                    iSAlertDialog2.setMessage(activity.getString(R.string.permission_no_phone_info_imei));
                                    iSAlertDialog2.setCancelable(false);
                                    iSAlertDialog2.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.1.1.1
                                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            permissionSetting.execute();
                                            iSAlertDialog3.dismiss();
                                        }
                                    });
                                    iSAlertDialog2.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.1.1.2
                                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                        public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                            permissionSetting.cancel();
                                            iSAlertDialog3.dismiss();
                                        }
                                    });
                                }
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else if (Build.VERSION.SDK_INT < 29) {
                TelephonyManager telephonyManager = (TelephonyManager) activity.getSystemService("phone");
                if (!IsStringUtil.isEmpty(telephonyManager.getSubscriberId())) {
                    imsiRestult = telephonyManager.getSubscriberId();
                }
            } else {
                imsiRestult = Settings.Secure.getString(activity.getApplicationContext().getContentResolver(), "android_id");
            }
        }
        return BaseStringUtil.getUnNullString(imsiRestult).toUpperCase();
    }

    public static String getPhoneNumber(final Activity activity) {
        if (ContextCompat.checkSelfPermission(activity, Permission.READ_PHONE_STATE) != 0) {
            PermissionDialog.showPermissionDialog(activity, activity.getString(R.string.permission_no_phone_info_get_phone_number), new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.2
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(activity).permission(Permission.READ_PHONE_STATE).onGranted(new Action() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.2.2
                        @Override // com.yanzhenjie.permission.Action
                        public void onAction(List<String> list) {
                            String unused = PhoneInfoUtil.mPhoneNumber = ((TelephonyManager) activity.getSystemService("phone")).getLine1Number();
                        }
                    }).onDenied(new Action() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.2.1
                        @Override // com.yanzhenjie.permission.Action
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(activity, Permission.READ_PHONE_STATE)) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(activity);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(activity, R.style.ISDialogTheme);
                                iSAlertDialog2.setTitle(R.string.toast_tishi);
                                iSAlertDialog2.setMessage(activity.getString(R.string.permission_no_phone_info_get_phone_number));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.2.1.1
                                    @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                        String unused = PhoneInfoUtil.mPhoneNumber = "";
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.2.1.2
                                    @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                        String unused = PhoneInfoUtil.mPhoneNumber = "";
                                    }
                                });
                                return;
                            }
                            ToastUtil.showToast(activity, R.string.permission_no_phone_info_get_phone_number);
                            String unused = PhoneInfoUtil.mPhoneNumber = "";
                        }
                    }).start();
                }
            }, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.tool.PhoneInfoUtil.3
                @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    String unused = PhoneInfoUtil.mPhoneNumber = "";
                }
            });
        }
        if (mPhoneNumber == null) {
            mPhoneNumber = "";
        }
        return mPhoneNumber;
    }

    public static String getPhoneSerialNo(Context context) {
        return Settings.System.getString(context.getContentResolver(), "android_id");
    }

    public static String getWifiMacAddress(Context context) {
        return BaseStringUtil.getUnNullString(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getBSSID()).toUpperCase();
    }

    public static PhoneInfo getPhoneInfo(Context context) {
        PhoneInfo phoneInfo = new PhoneInfo();
        String phoneSerialNo = getPhoneSerialNo(context);
        WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
        phoneInfo.setPhoneID(BaseStringUtil.getUnNullString(phoneSerialNo).toUpperCase());
        if (getNetType(context) != 1) {
            phoneInfo.setWifiMAC("");
            phoneInfo.setWifiSSID("");
        } else {
            phoneInfo.setWifiMAC(BaseStringUtil.getUnNullString(connectionInfo.getBSSID()).toUpperCase());
            phoneInfo.setWifiSSID(BaseStringUtil.getUnNullString(connectionInfo.getSSID()).replaceAll("\"", ""));
        }
        return phoneInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3 A[Catch: Exception -> 0x00af, TRY_LEAVE, TryCatch #0 {Exception -> 0x00af, blocks: (B:55:0x00ab, B:59:0x00b3), top: B:63:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getMacFromFile(Context context) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String[] split;
        String[] split2;
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                fileReader = new FileReader(new File("/proc/net/arp"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            fileReader = null;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            fileReader = null;
        }
        try {
            bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                        stringBuffer.append("\n");
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (fileReader != null) {
                            fileReader.close();
                        }
                        String intToIp = intToIp(((WifiManager) context.getSystemService("wifi")).getDhcpInfo().gateway);
                        if (stringBuffer.length() > 1) {
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileReader != null) {
                        fileReader.close();
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            fileReader.close();
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
            }
            if (fileReader != null) {
            }
            throw th;
        }
        String intToIp2 = intToIp(((WifiManager) context.getSystemService("wifi")).getDhcpInfo().gateway);
        if (stringBuffer.length() > 1) {
            for (String str : new String(stringBuffer).split("\n")) {
                if (str != null) {
                    int i = 1;
                    boolean z = false;
                    for (String str2 : str.split(" ")) {
                        if (!IsStringUtil.isEmpty(str2)) {
                            if (i == 1 && str2.equals(intToIp2)) {
                                z = true;
                            }
                            if (i == 4 && z) {
                                return str2;
                            }
                            i++;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    private static String intToIp(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static boolean isSdcardExist() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static boolean isSamsung() {
        return "samsung".equals(Build.BRAND);
    }

    public static boolean isLocationEnabled(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void closeBar() {
        try {
            new Build.VERSION_CODES();
            new Build.VERSION();
            Runtime runtime = Runtime.getRuntime();
            runtime.exec(new String[]{"su", "-c", "service call activity 42 s16 com.android.systemui"}).waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showBar(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PushClientConstants.COM_ANDROID_SYSTEMUI, "com.android.systemui.SystemUIService"));
        ServiceUtil.startService(context, intent);
    }

    public static boolean isNotificationEnabled(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int getNetType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 1;
        }
        if (type == 0) {
            int subtype = activeNetworkInfo.getSubtype();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (subtype != 13 || telephonyManager.isNetworkRoaming()) {
                if (subtype == 3 || subtype == 8 || (subtype == 5 && !telephonyManager.isNetworkRoaming())) {
                    return 3;
                }
                if (subtype != 1 && subtype != 2 && subtype == 4) {
                    telephonyManager.isNetworkRoaming();
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0091: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:40:0x0091 */
    public static synchronized boolean checkGetRootAuth() {
        Process process;
        DataOutputStream dataOutputStream;
        Exception e;
        DataOutputStream dataOutputStream2;
        synchronized (PhoneInfoUtil.class) {
            DataOutputStream dataOutputStream3 = null;
            try {
                try {
                    try {
                        Log.i("phoneInfo", "to exec su");
                        process = Runtime.getRuntime().exec("su");
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream3 = dataOutputStream2;
                    }
                } catch (Exception e2) {
                    dataOutputStream = null;
                    e = e2;
                    process = null;
                } catch (Throwable th2) {
                    th = th2;
                    process = null;
                }
                try {
                    dataOutputStream = new DataOutputStream(process.getOutputStream());
                    try {
                        dataOutputStream.writeBytes("exit\n");
                        dataOutputStream.flush();
                        int waitFor = process.waitFor();
                        Log.i("phoneInfo", "exitValue=" + waitFor);
                        boolean z = waitFor == 0;
                        try {
                            dataOutputStream.close();
                            if (process != null) {
                                process.destroy();
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        return z;
                    } catch (Exception e4) {
                        e = e4;
                        Log.i("phoneInfo", "Unexpected error - Here is what I know: " + e.getMessage());
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                                return false;
                            }
                        }
                        if (process != null) {
                            process.destroy();
                        }
                        return false;
                    }
                } catch (Exception e6) {
                    dataOutputStream = null;
                    e = e6;
                } catch (Throwable th3) {
                    th = th3;
                    if (dataOutputStream3 != null) {
                        try {
                            dataOutputStream3.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                    if (process != null) {
                        process.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static String getMacAddr() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
        }
        return getMacFinal();
    }

    public static String getMacFinal() {
        String str;
        try {
            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream()));
            String str2 = "";
            while (str2 != null) {
                str2 = lineNumberReader.readLine();
                if (str2 != null) {
                    str = str2.trim();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        str = "";
        if ("".equals(str)) {
            try {
                return loadFileAsString("/sys/class/net/eth0/address").toUpperCase().substring(0, 17);
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }
        return str;
    }

    public static String loadFileAsString(String str) throws Exception {
        FileReader fileReader = new FileReader(str);
        String loadReaderAsString = loadReaderAsString(fileReader);
        fileReader.close();
        return loadReaderAsString;
    }

    public static String loadReaderAsString(Reader reader) throws Exception {
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[4096];
        int read = reader.read(cArr);
        while (read >= 0) {
            sb.append(cArr, 0, read);
            read = reader.read(cArr);
        }
        return sb.toString();
    }
}