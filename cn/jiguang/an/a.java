package cn.jiguang.an;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;

public final class a {

    /* renamed from: cn.jiguang.an.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum EnumC0010a {
        CONNECTED,
        NOT_CONNECTED,
        NO_PERMISSION,
        UNKNOWN
    }

    public static EnumC0010a a(Context context) {
        ConnectivityManager c = c(context);
        return c == null ? EnumC0010a.UNKNOWN : a(context, c);
    }

    private static EnumC0010a a(Context context, ConnectivityManager connectivityManager) {
        if (!cn.jiguang.ag.a.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            cn.jiguang.w.a.e("ConnectivityChecker", "No permission (ACCESS_NETWORK_STATE) to check network status.");
            return EnumC0010a.NO_PERMISSION;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isConnected() ? EnumC0010a.CONNECTED : EnumC0010a.NOT_CONNECTED;
        }
        cn.jiguang.w.a.e("ConnectivityChecker", "NetworkInfo is null, there's no active network.");
        return EnumC0010a.NOT_CONNECTED;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(Context context) {
        boolean z;
        String str;
        ConnectivityManager c = c(context);
        if (c == null) {
            return null;
        }
        if (cn.jiguang.ag.a.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            boolean z2 = false;
            boolean z3 = true;
            if (Build.VERSION.SDK_INT >= 23) {
                Network activeNetwork = c.getActiveNetwork();
                if (activeNetwork == null) {
                    str = "Network is null and cannot check network status";
                } else {
                    NetworkCapabilities networkCapabilities = c.getNetworkCapabilities(activeNetwork);
                    if (networkCapabilities != null) {
                        boolean hasTransport = networkCapabilities.hasTransport(3);
                        z = networkCapabilities.hasTransport(1);
                        z3 = networkCapabilities.hasTransport(0);
                        z2 = hasTransport;
                        if (z2) {
                            if (z) {
                                return "wifi";
                            }
                            if (z3) {
                                return "cellular";
                            }
                            return null;
                        }
                        return "ethernet";
                    }
                    str = "NetworkCapabilities is null and cannot check network type";
                }
            } else {
                NetworkInfo activeNetworkInfo = c.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    str = "NetworkInfo is null, there's no active network.";
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            z = false;
                            if (type == 9) {
                                z2 = true;
                            }
                        } else {
                            z = true;
                        }
                        z3 = false;
                    } else {
                        z = false;
                    }
                    if (z2) {
                    }
                }
            }
        } else {
            str = "No permission (ACCESS_NETWORK_STATE) to check network status.";
        }
        cn.jiguang.w.a.e("ConnectivityChecker", str);
        return null;
    }

    private static ConnectivityManager c(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            cn.jiguang.w.a.e("ConnectivityChecker", "ConnectivityManager is null and cannot check network status");
        }
        return connectivityManager;
    }
}