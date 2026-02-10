package com.xckj.httplibrary;

public class RequestConfig {
    private final int DEFAULT_CONNECT_TIMEOUT = 30000;
    private final int DEFAULT_READ_TIMEOUT = 30000;
    private final int DEFAULT_CACHE_TIME = 15000;
    private int connectTimeout = -1;
    private int readTimeout = -1;
    private boolean needCache = false;
    private int cacheTime = -1;

    public int getCacheTime() {
        return 0;
    }

    public int getConnectTimeout() {
        int i = this.connectTimeout;
        if (i < 0) {
            return 30000;
        }
        return i;
    }

    public void setConnectTimeout(int i) {
        this.connectTimeout = i;
    }

    public int getReadTimeout() {
        if (this.connectTimeout < 0) {
            return 30000;
        }
        return this.readTimeout;
    }

    public void setReadTimeout(int i) {
        this.readTimeout = i;
    }

    public boolean isNeedCache() {
        return this.needCache;
    }

    public void setNeedCache(boolean z) {
        this.needCache = z;
    }

    public void setCacheTime(int i) {
        this.cacheTime = i;
    }
}