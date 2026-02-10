package org.xutils.http.request;

import android.text.TextUtils;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.app.RequestTracker;

public final class UriRequestFactory {
    private static final HashMap<String, Class<? extends UriRequest>> SCHEME_CLS_MAP = new HashMap<>();
    private static Class<? extends RequestTracker> defaultTrackerCls;

    private UriRequestFactory() {
    }

    public static UriRequest getUriRequest(RequestParams requestParams, Type type) throws Throwable {
        String str;
        String uri = requestParams.getUri();
        int indexOf = uri.indexOf(Constants.COLON_SEPARATOR);
        if (indexOf > 0) {
            str = uri.substring(0, indexOf);
        } else {
            str = uri.startsWith("/") ? ISKeyConstant.IMG_UPLOAD_KEY_FILE : null;
        }
        if (!TextUtils.isEmpty(str)) {
            Class<? extends UriRequest> cls = SCHEME_CLS_MAP.get(str);
            if (cls != null) {
                return cls.getConstructor(RequestParams.class, Class.class).newInstance(requestParams, type);
            }
            if (str.startsWith("http")) {
                return new HttpRequest(requestParams, type);
            }
            if (str.equals("assets")) {
                return new AssetsRequest(requestParams, type);
            }
            if (str.equals(ISKeyConstant.IMG_UPLOAD_KEY_FILE)) {
                return new LocalFileRequest(requestParams, type);
            }
            throw new IllegalArgumentException("The url not be support: " + uri);
        }
        throw new IllegalArgumentException("The url not be support: " + uri);
    }

    public static void registerDefaultTrackerClass(Class<? extends RequestTracker> cls) {
        defaultTrackerCls = cls;
    }

    public static RequestTracker getDefaultTracker() {
        try {
            Class<? extends RequestTracker> cls = defaultTrackerCls;
            if (cls == null) {
                return null;
            }
            return cls.newInstance();
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
            return null;
        }
    }

    public static void registerRequestClass(String str, Class<? extends UriRequest> cls) {
        SCHEME_CLS_MAP.put(str, cls);
    }
}