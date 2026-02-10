package com.xckj.httplibrary;

import java.io.File;
import java.util.List;
import java.util.Map;

public class HttpHelper implements FrameHttpProcessor {
    private static HttpHelper instance;
    private static FrameHttpProcessor mFrameHttpProcessor;

    private HttpHelper() {
    }

    public static void init(FrameHttpProcessor frameHttpProcessor) {
        mFrameHttpProcessor = frameHttpProcessor;
    }

    public static HttpHelper getInstance() {
        HttpHelper httpHelper;
        synchronized (HttpHelper.class) {
            if (instance == null) {
                instance = new HttpHelper();
            }
            httpHelper = instance;
        }
        return httpHelper;
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable get(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        return mFrameHttpProcessor.get(str, map, map2, commonHttpCallback, objArr);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable post(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        return mFrameHttpProcessor.post(str, map, map2, commonHttpCallback, objArr);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> T getSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        return (T) mFrameHttpProcessor.getSync(str, map, map2, cls, objArr);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> T postSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        return (T) mFrameHttpProcessor.postSync(str, map, map2, cls, objArr);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable upload(String str, Map<String, String> map, List<KeyValue> list, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        return mFrameHttpProcessor.upload(str, map, list, commonHttpCallback, objArr);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public Cancelable download(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<File> commonHttpCallback, Object... objArr) {
        return mFrameHttpProcessor.download(str, map, map2, commonHttpCallback, objArr);
    }
}