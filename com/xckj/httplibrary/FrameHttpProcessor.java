package com.xckj.httplibrary;

import java.io.File;
import java.util.List;
import java.util.Map;

public interface FrameHttpProcessor {
    Cancelable download(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<File> commonHttpCallback, Object... objArr);

    <T> Cancelable get(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr);

    <T> T getSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable;

    <T> Cancelable post(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr);

    <T> T postSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable;

    <T> Cancelable upload(String str, Map<String, String> map, List<KeyValue> list, CommonHttpCallback<T> commonHttpCallback, Object... objArr);
}