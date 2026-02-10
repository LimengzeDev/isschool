package com.tencent.tbs.one.impl.common;

import java.util.HashMap;
import java.util.Map;

public final class Statistics {
    public static final String EVENT_ACTION = "TBSOneAction";
    public static final String EVENT_ERROR = "TBSOneError";
    public static final String KEY_COMPONENT_LOCAL_VERSION_CODE = "COMPONENT_LOCAL_VERSION_CODE";
    public static final String KEY_COMPONENT_NAME = "COMPONENT_NAME";
    public static final String KEY_COMPONENT_VERSION_CODE = "COMPONENT_VERSION_CODE";
    public static final String KEY_DEPS_COMPONENT_LOCV = "KEY_DEPS_COMPONENT_LOCV";
    public static final String KEY_DEPS_LOCAL_VERSION_CODE = "DEPS_LOCAL_VERSION_CODE";
    public static final String KEY_DEPS_VERSION_CODE = "DEPS_VERSION_CODE";
    private static StatisticsProvider a;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Builder {
        private String a = "";
        private int b = -1;
        private String c = "";
        private int d = -1;
        private int e = -1;
        private int f = -1;
        private int g = -1;
        private String h = "";

        public void report() {
            if (Statistics.a != null) {
                HashMap hashMap = new HashMap();
                hashMap.put(Statistics.KEY_DEPS_VERSION_CODE, Integer.valueOf(this.f));
                hashMap.put(Statistics.KEY_DEPS_LOCAL_VERSION_CODE, Integer.valueOf(this.g));
                hashMap.put(Statistics.KEY_DEPS_COMPONENT_LOCV, this.h);
                hashMap.put(Statistics.KEY_COMPONENT_NAME, this.c);
                hashMap.put(Statistics.KEY_COMPONENT_VERSION_CODE, Integer.valueOf(this.d));
                hashMap.put(Statistics.KEY_COMPONENT_LOCAL_VERSION_CODE, Integer.valueOf(this.e));
                Statistics.a.reportEvent(this.a, this.b, hashMap);
            }
        }

        public Builder setComponentLocalVersion(int i) {
            this.e = i;
            return this;
        }

        public Builder setComponentName(String str) {
            this.c = str;
            return this;
        }

        public Builder setComponentVersion(int i) {
            this.d = i;
            return this;
        }

        public Builder setDEPSComponentLocalVersions(String str) {
            this.h = str;
            return this;
        }

        public Builder setDEPSLocalVersion(int i) {
            this.g = i;
            return this;
        }

        public Builder setDEPSVersion(int i) {
            this.f = i;
            return this;
        }

        public Builder setEventCode(int i) {
            this.b = i;
            return this;
        }

        public Builder setEventName(String str) {
            this.a = str;
            return this;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface StatisticsProvider {
        void reportEvent(String str, int i, Map<?, ?> map);

        void reportLog();
    }

    private Statistics() {
    }

    public static Builder create(String str, int i) {
        return new Builder().setEventName(str).setEventCode(i);
    }

    public static void initialize(StatisticsProvider statisticsProvider) {
        a = statisticsProvider;
    }

    public static void reportLog() {
        StatisticsProvider statisticsProvider = a;
        if (statisticsProvider != null) {
            statisticsProvider.reportLog();
        }
    }
}