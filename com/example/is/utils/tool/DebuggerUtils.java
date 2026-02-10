package com.example.is.utils.tool;

import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.xckj.base.Constant.ISConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Locale;

public class DebuggerUtils {
    static /* synthetic */ boolean access$000() {
        return isUnderTraced();
    }

    public static boolean isDebuggable(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void checkDebuggableInNotDebugModel(Context context) {
        if (isDebuggable(context)) {
            System.exit(0);
        }
        new Thread(new Runnable() { // from class: com.example.is.utils.tool.DebuggerUtils.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(ISConstant.UPDATE_TIME_INTERVAL);
                        if (Debug.isDebuggerConnected()) {
                            System.exit(0);
                        }
                        if (DebuggerUtils.access$000()) {
                            System.exit(0);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, "SafeGuardThread").start();
        if (isUnderTraced()) {
            System.exit(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isUnderTraced() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid())))));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (readLine.contains("TracerPid")) {
                    String[] split = readLine.split(":");
                    if (split.length == 2 && Integer.parseInt(split[1].trim()) != 0) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}