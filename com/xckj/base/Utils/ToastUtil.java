package com.xckj.base.Utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.xckj.base.R;

public class ToastUtil {
    private static Toast mToast;
    private static String oldMsg;
    private static Handler mHandler = new Handler(Looper.getMainLooper());
    private static Runnable runnable = new Runnable() { // from class: com.xckj.base.Utils.ToastUtil.1
        @Override // java.lang.Runnable
        public void run() {
            ToastUtil.mToast.cancel();
            Toast unused = ToastUtil.mToast = null;
        }
    };
    private static long firstTime = 0;
    private static long secondTime = 0;

    public static void showToast(final Context context, final String str) {
        if (context != null) {
            final View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.custom_toast, (ViewGroup) null);
            final TextView textView = (TextView) inflate.findViewById(R.id.toast_message);
            mHandler.removeCallbacks(runnable);
            mHandler.postDelayed(new Runnable() { // from class: com.xckj.base.Utils.ToastUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    if (ToastUtil.mToast == null) {
                        Toast unused = ToastUtil.mToast = new Toast(context);
                        ToastUtil.mToast.setDuration(0);
                        textView.setText(str);
                        ToastUtil.mToast.setView(inflate);
                        ToastUtil.mToast.show();
                        String unused2 = ToastUtil.oldMsg = str;
                        long unused3 = ToastUtil.firstTime = System.currentTimeMillis();
                        return;
                    }
                    long unused4 = ToastUtil.secondTime = System.currentTimeMillis();
                    String str2 = str;
                    if (str2 != null) {
                        if (str2.equals(ToastUtil.oldMsg)) {
                            if (ToastUtil.secondTime - ToastUtil.firstTime > 0) {
                                textView.setText(str);
                                ToastUtil.mToast.setDuration(0);
                                ToastUtil.mToast.setView(inflate);
                                ToastUtil.mToast.show();
                                return;
                            }
                            return;
                        }
                        textView.setText(str);
                        ToastUtil.mToast.setDuration(0);
                        ToastUtil.mToast.setView(inflate);
                        ToastUtil.mToast.show();
                        String unused5 = ToastUtil.oldMsg = str;
                    }
                }
            }, 200L);
            firstTime = secondTime;
        }
    }

    public static void showToast(final Context context, final int i) {
        if (context != null) {
            final View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.custom_toast, (ViewGroup) null);
            final TextView textView = (TextView) inflate.findViewById(R.id.toast_message);
            mHandler.removeCallbacks(runnable);
            mHandler.postDelayed(new Runnable() { // from class: com.xckj.base.Utils.ToastUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    if (ToastUtil.mToast == null) {
                        Toast unused = ToastUtil.mToast = new Toast(context);
                        ToastUtil.mToast.setDuration(0);
                        textView.setText(i);
                        ToastUtil.mToast.setView(inflate);
                        ToastUtil.mToast.show();
                        String unused2 = ToastUtil.oldMsg = context.getString(i);
                        long unused3 = ToastUtil.firstTime = System.currentTimeMillis();
                        return;
                    }
                    long unused4 = ToastUtil.secondTime = System.currentTimeMillis();
                    String string = context.getString(i);
                    if (string.equals(ToastUtil.oldMsg)) {
                        if (ToastUtil.secondTime - ToastUtil.firstTime > 0) {
                            textView.setText(i);
                            ToastUtil.mToast.setDuration(0);
                            ToastUtil.mToast.setView(inflate);
                            ToastUtil.mToast.show();
                            return;
                        }
                        return;
                    }
                    textView.setText(i);
                    ToastUtil.mToast.setDuration(0);
                    ToastUtil.mToast.setView(inflate);
                    ToastUtil.mToast.show();
                    String unused5 = ToastUtil.oldMsg = string;
                }
            }, 200L);
            firstTime = secondTime;
        }
    }

    public static void showToastOneTime(final Context context, final String str, final int i) {
        if (context != null) {
            final View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.custom_toast, (ViewGroup) null);
            final TextView textView = (TextView) inflate.findViewById(R.id.toast_message);
            mHandler.removeCallbacks(runnable);
            mHandler.postDelayed(new Runnable() { // from class: com.xckj.base.Utils.ToastUtil.4
                @Override // java.lang.Runnable
                public void run() {
                    Toast unused = ToastUtil.mToast = new Toast(context);
                    ToastUtil.mToast.setDuration(i);
                    textView.setText(str);
                    ToastUtil.mToast.setView(inflate);
                    ToastUtil.mToast.show();
                    String unused2 = ToastUtil.oldMsg = str;
                    long unused3 = ToastUtil.firstTime = System.currentTimeMillis();
                }
            }, 200L);
            firstTime = secondTime;
        }
    }
}