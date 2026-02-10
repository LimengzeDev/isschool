package com.xckj.httplibrary.examples;

import android.util.Log;
import com.google.gson.Gson;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xckj.httplibrary.FrameHttpProcessor;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.R;
import com.xckj.httplibrary.RequestConfig;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.xutils.common.Callback;
import org.xutils.ex.HttpException;
import org.xutils.http.RequestParams;
import org.xutils.http.app.RedirectHandler;
import org.xutils.http.request.UriRequest;
import org.xutils.x;

public class XutilsFrameProcessor implements FrameHttpProcessor {
    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable get(String str, Map<String, String> map, Map<String, Object> map2, final CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        RequestParams requestParams = new RequestParams(str);
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    requestParams.addQueryStringParameter(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                requestParams.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        boolean z = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z = true;
            } else {
                Log.e("cjqlog", "get for() param");
            }
        }
        if (!z) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setNeedCache(true);
            setRequestConfig(requestParams, requestConfig);
        }
        return new XutilsCancelable(x.http().get(requestParams, new Callback.CommonCallback<String>() { // from class: com.xckj.httplibrary.examples.XutilsFrameProcessor.1
            @Override // org.xutils.common.Callback.CommonCallback
            public void onSuccess(String str2) {
                if (IsStringUtil.isEmpty(str2)) {
                    return;
                }
                commonHttpCallback.onRequestSuccess(str2);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z2) {
                if (th instanceof HttpException) {
                    commonHttpCallback.onFailure(R.string.network_error, String.valueOf(((HttpException) th).getCode()));
                    return;
                }
                commonHttpCallback.onFailure(R.string.network_error, ErrorCodeUtil.ERROR_UNKNOWN);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onCancelled(Callback.CancelledException cancelledException) {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onCancelled();
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onFinished() {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onRequestFinish();
            }
        }));
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable post(String str, Map<String, String> map, Map<String, Object> map2, final CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        RequestParams requestParams = new RequestParams(str);
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    if (entry.getValue() instanceof File) {
                        requestParams.addBodyParameter(entry.getKey(), (File) entry.getValue());
                    } else {
                        requestParams.addBodyParameter(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                requestParams.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        boolean z = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z = true;
            } else {
                Log.e("cjqlog", "post for() param");
            }
        }
        if (!z) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setNeedCache(true);
            setRequestConfig(requestParams, requestConfig);
        }
        return new XutilsCancelable(x.http().post(requestParams, new Callback.CommonCallback<String>() { // from class: com.xckj.httplibrary.examples.XutilsFrameProcessor.2
            @Override // org.xutils.common.Callback.CommonCallback
            public void onSuccess(String str2) {
                if (IsStringUtil.isEmpty(str2)) {
                    return;
                }
                commonHttpCallback.onRequestSuccess(str2);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z2) {
                if (th instanceof HttpException) {
                    commonHttpCallback.onFailure(R.string.network_error, String.valueOf(((HttpException) th).getCode()));
                    return;
                }
                commonHttpCallback.onFailure(R.string.network_error, ErrorCodeUtil.ERROR_UNKNOWN);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onCancelled(Callback.CancelledException cancelledException) {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onCancelled();
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onFinished() {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onRequestFinish();
            }
        }));
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> T getSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        RequestParams requestParams = new RequestParams(str);
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    if (entry.getValue() instanceof File) {
                        requestParams.addBodyParameter(entry.getKey(), (File) entry.getValue());
                    } else {
                        requestParams.addBodyParameter(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                requestParams.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        boolean z = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z = true;
            } else {
                Log.e("cjqlog", "post for() param");
            }
        }
        if (!z) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setNeedCache(true);
            setRequestConfig(requestParams, requestConfig);
        }
        return (T) x.http().getSync(requestParams, cls);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> T postSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        RequestParams requestParams = new RequestParams(str);
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    if (entry.getValue() instanceof File) {
                        requestParams.addBodyParameter(entry.getKey(), (File) entry.getValue());
                    } else {
                        requestParams.addBodyParameter(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                requestParams.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        boolean z = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z = true;
            } else {
                Log.e("cjqlog", "post for() param");
            }
        }
        if (!z) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setNeedCache(true);
            setRequestConfig(requestParams, requestConfig);
        }
        return (T) new Gson().fromJson((String) x.http().postSync(requestParams, String.class), cls);
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public <T> Cancelable upload(String str, Map<String, String> map, List<KeyValue> list, final CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        RequestParams requestParams = new RequestParams(str);
        if (list != null && list.size() > 0) {
            for (KeyValue keyValue : list) {
                if (keyValue.getKey() != null && keyValue.getValue() != null) {
                    if (keyValue.getValue() instanceof File) {
                        requestParams.addBodyParameter(keyValue.getKey(), (File) keyValue.getValue());
                    } else {
                        requestParams.addBodyParameter(keyValue.getKey(), String.valueOf(keyValue.getValue()));
                    }
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                requestParams.addHeader(entry.getKey(), entry.getValue());
            }
        }
        boolean z = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z = true;
            } else {
                Log.e("cjqlog", "upload for() param");
            }
        }
        if (!z) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setReadTimeout(60000);
            requestConfig.setConnectTimeout(60000);
            requestConfig.setNeedCache(false);
            setRequestConfig(requestParams, requestConfig);
        }
        requestParams.setMultipart(true);
        return new XutilsCancelable(x.http().post(requestParams, new Callback.ProgressCallback<String>() { // from class: com.xckj.httplibrary.examples.XutilsFrameProcessor.3
            @Override // org.xutils.common.Callback.ProgressCallback
            public void onStarted() {
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onWaiting() {
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onSuccess(String str2) {
                commonHttpCallback.onRequestSuccess(str2);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z2) {
                if (th instanceof HttpException) {
                    commonHttpCallback.onFailure(R.string.network_error, String.valueOf(((HttpException) th).getCode()));
                    return;
                }
                commonHttpCallback.onFailure(R.string.network_error, ErrorCodeUtil.ERROR_UNKNOWN);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onCancelled(Callback.CancelledException cancelledException) {
                commonHttpCallback.onCancelled();
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onFinished() {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onRequestFinish();
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onLoading(long j, long j2, boolean z2) {
                commonHttpCallback.onRequestProgress(j2 / j);
            }
        }));
    }

    @Override // com.xckj.httplibrary.FrameHttpProcessor
    public Cancelable download(String str, Map<String, String> map, Map<String, Object> map2, final CommonHttpCallback<File> commonHttpCallback, Object... objArr) {
        RequestParams requestParams = new RequestParams(str);
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    if (entry.getValue() instanceof File) {
                        requestParams.addBodyParameter(entry.getKey(), (File) entry.getValue());
                    } else {
                        requestParams.addBodyParameter(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                requestParams.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (Object obj : objArr) {
            if ((obj instanceof RequestConfig) && !z2) {
                setRequestConfig(requestParams, (RequestConfig) obj);
                z2 = true;
            } else if ((obj instanceof String) && !z) {
                requestParams.setSaveFilePath(String.valueOf(obj));
                z = true;
            } else if ((obj instanceof Boolean) && !z3) {
                requestParams.setAutoRename(((Boolean) obj).booleanValue());
                z3 = true;
            }
        }
        if (!z) {
            String str2 = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + ISConstant.FILE_SAVE_PATH_OTHER;
            String[] split = str.split("/");
            if (split.length > 0) {
                str = split[split.length - 1];
            }
            requestParams.setSaveFilePath(str2 + File.separator + str);
            requestParams.setAutoRename(false);
        }
        if (!z2) {
            RequestConfig requestConfig = new RequestConfig();
            requestConfig.setReadTimeout(60000);
            requestConfig.setConnectTimeout(60000);
            requestConfig.setNeedCache(false);
            setRequestConfig(requestParams, requestConfig);
        }
        requestParams.setRedirectHandler(new RedirectHandler() { // from class: com.xckj.httplibrary.examples.XutilsFrameProcessor.4
            @Override // org.xutils.http.app.RedirectHandler
            public RequestParams getRedirectParams(UriRequest uriRequest) throws Throwable {
                RequestParams params = uriRequest.getParams();
                String responseHeader = uriRequest.getResponseHeader("Location");
                if (!IsStringUtil.isEmpty(responseHeader)) {
                    params.setUri(responseHeader);
                }
                return params;
            }
        });
        return new XutilsCancelable(x.http().get(requestParams, new Callback.ProgressCallback<File>() { // from class: com.xckj.httplibrary.examples.XutilsFrameProcessor.5
            @Override // org.xutils.common.Callback.ProgressCallback
            public void onStarted() {
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onWaiting() {
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onSuccess(File file) {
                commonHttpCallback.onRequestSuccess(file);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z4) {
                if (th instanceof HttpException) {
                    commonHttpCallback.onFailure(R.string.network_error, String.valueOf(((HttpException) th).getCode()));
                    return;
                }
                commonHttpCallback.onFailure(R.string.network_error, ErrorCodeUtil.ERROR_UNKNOWN);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onCancelled(Callback.CancelledException cancelledException) {
                commonHttpCallback.onCancelled();
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onFinished() {
                commonHttpCallback.onRequestProgress(100.0d);
                commonHttpCallback.onRequestFinish();
            }

            @Override // org.xutils.common.Callback.ProgressCallback
            public void onLoading(long j, long j2, boolean z4) {
                commonHttpCallback.onRequestProgress(j2 / j);
            }
        }));
    }

    private void setRequestConfig(RequestParams requestParams, RequestConfig requestConfig) {
        requestParams.setConnectTimeout(requestConfig.getConnectTimeout());
        requestParams.setReadTimeout(requestConfig.getReadTimeout());
        if (requestConfig.isNeedCache()) {
            requestParams.setCacheMaxAge(requestConfig.getCacheTime());
        } else {
            requestParams.setCacheMaxAge(0L);
        }
    }
}