package com.example.is.utils.net.http;

import com.example.is.bean.utils.DebugUrlBean;
import com.example.is.utils.tool.DataHolder;
import com.google.gson.Gson;
import com.xckj.base.bean.jsonbean.ISBaseJsonBean;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.HttpHelper;
import com.xckj.httplibrary.KeyValue;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ISHttpUtils {
    public static void HttpStatusGetRequest(String str, Map<String, Object> map, final ISHttpCallback iSHttpCallback) {
        Map<String, Object> addRequestParam = SSOUtils.addRequestParam(map);
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(addRequestParam);
        debugUrlBean.setHead(null);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        HttpHelper.getInstance().get(str, (Map) null, addRequestParam, new CommonHttpCallback<String>() { // from class: com.example.is.utils.net.http.ISHttpUtils.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                try {
                    ISBaseJsonBean iSBaseJsonBean = (ISBaseJsonBean) new Gson().fromJson(str2, ISBaseJsonBean.class);
                    if (iSBaseJsonBean == null) {
                        ISHttpCallback.this.onFailure(2131821106);
                    } else if (iSBaseJsonBean.getStatus() != 200) {
                        ISHttpCallback.this.onFailure(String.valueOf(iSBaseJsonBean.getMsg()));
                    } else {
                        ISHttpCallback.this.onSuccess(String.valueOf(iSBaseJsonBean.getData()));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    ISHttpCallback.this.onFailure(2131821106);
                }
            }

            public void onFail(String str2, String str3) {
                ISHttpCallback.this.onFailure(str2);
            }

            public void onFail(int i, String str2) {
                ISHttpCallback.this.onFailure(i);
            }
        }, new Object[0]);
    }

    public static void HttpStatusPostRequest(String str, Map<String, Object> map, final ISHttpCallback iSHttpCallback) {
        Map<String, Object> addRequestParam = SSOUtils.addRequestParam(map);
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(addRequestParam);
        debugUrlBean.setHead(null);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        HttpHelper.getInstance().post(str, (Map) null, addRequestParam, new CommonHttpCallback<String>() { // from class: com.example.is.utils.net.http.ISHttpUtils.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                String str3;
                Object obj = "";
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    int i = 0;
                    try {
                        i = jSONObject.getInt("status");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    try {
                        str3 = jSONObject.getString("msg");
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        str3 = "";
                    }
                    try {
                        obj = jSONObject.get("data");
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                    if (i == 200 && obj != null) {
                        ISHttpCallback.this.onSuccess(String.valueOf(obj));
                        return;
                    }
                    ISHttpCallback.this.onFailure(str3);
                } catch (Exception e4) {
                    e4.printStackTrace();
                    ISHttpCallback.this.onFailure(2131821106);
                }
            }

            public void onFail(String str2, String str3) {
                ISHttpCallback.this.onFailure(str2);
            }

            public void onFail(int i, String str2) {
                ISHttpCallback.this.onFailure(i);
            }
        }, new Object[0]);
    }

    public static <T> Cancelable get(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(map2);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return HttpHelper.getInstance().get(str, map, map2, commonHttpCallback, objArr);
    }

    public static <T> Cancelable post(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(map2);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return HttpHelper.getInstance().post(str, map, map2, commonHttpCallback, objArr);
    }

    public static <T> T getSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(map2);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return (T) HttpHelper.getInstance().getSync(str, map, map2, cls, objArr);
    }

    public static <T> T postSync(String str, Map<String, String> map, Map<String, Object> map2, Class<T> cls, Object... objArr) throws Throwable {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(map2);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return (T) HttpHelper.getInstance().postSync(str, map, map2, cls, objArr);
    }

    public static <T> Cancelable upload(String str, Map<String, String> map, List<KeyValue> list, CommonHttpCallback<T> commonHttpCallback, Object... objArr) {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParamsList(list);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return HttpHelper.getInstance().upload(str, map, list, commonHttpCallback, objArr);
    }

    public static Cancelable download(String str, Map<String, String> map, Map<String, Object> map2, CommonHttpCallback<File> commonHttpCallback, Object... objArr) {
        DebugUrlBean debugUrlBean = new DebugUrlBean();
        debugUrlBean.setUrl(str);
        debugUrlBean.setParams(map2);
        debugUrlBean.setHead(map);
        debugUrlBean.setCreatTime(new Date());
        debugUrlBean.setUrlType(0);
        DataHolder.getInstance().addDebugUrlList(debugUrlBean);
        return HttpHelper.getInstance().download(str, map, map2, commonHttpCallback, objArr);
    }
}