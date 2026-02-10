package com.monitor.utils;

abstract class MonitorLoginAbstract {
    public abstract void login(String str, String str2, String str3, String str4, String str5);

    MonitorLoginAbstract(String str, String str2, String str3, String str4, String str5) {
        login(str, str2, str3, str4, str5);
    }
}