package cn.jpush.android.ab;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static volatile c a;
    private static final Object b = new Object();
    private ConcurrentHashMap<Long, a> c = new ConcurrentHashMap<>();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class a {
        public int a;
        public int b;
        public long c;
        public ArrayList<String> d;
        public Map<String, Object> e;
        public String f;
        public int g = -1;
        public int h = -1;
        public int i = 0;
        public int j;

        public a(int i, int i2, long j, ArrayList<String> arrayList, Map<String, Object> map, String str) {
            this.j = 0;
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = arrayList;
            if (i == 1 && arrayList == null) {
                this.d = new ArrayList<>();
            }
            this.e = map;
            if (i == 3 && map == null) {
                this.e = new HashMap();
            }
            this.f = str;
            this.j = 1;
        }

        public String toString() {
            return "TagAliasCacheBean{protoType=" + this.a + ", actionType=" + this.b + ", seqID=" + this.c + ", tags=" + this.d + ", pros=" + this.e + ", alias='" + this.f + "', totalPage=" + this.g + ", currPage=" + this.h + ", retryCount=" + this.i + '}';
        }
    }

    private a a(JSONObject jSONObject, a aVar) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onUpdateCacheNode,responseJson:" + jSONObject + ",tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return null;
        }
        if (TextUtils.equals(jSONObject.optString("op"), "get")) {
            if (aVar.a == 1) {
                try {
                    JSONArray optJSONArray = jSONObject.optJSONArray("tags");
                    if (optJSONArray != null && optJSONArray.length() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            arrayList.add(optJSONArray.getString(i));
                        }
                        if (arrayList.size() > 0) {
                            aVar.d.addAll(arrayList);
                        }
                    }
                } catch (Throwable th) {
                    Logger.e("TagAliasNewProtoRetryHelper", "parse tag list failed - error:" + th);
                }
            } else {
                String optString = jSONObject.optString("alias");
                if (optString != null) {
                    aVar.f = optString;
                }
            }
        }
        return aVar;
    }

    public static c a() {
        if (a == null) {
            synchronized (b) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private boolean a(Context context, int i, a aVar) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - CheckAndSendAgain, errorCode:" + i + ",tagAliasCacheNode:" + aVar);
        if (i == 1 && aVar.i == 0) {
            aVar.i++;
            if (a(context, aVar.a, aVar.c, aVar.b)) {
                return true;
            }
            return b(context, aVar);
        }
        return false;
    }

    private boolean a(Context context, a aVar) {
        String str;
        if (aVar == null) {
            str = "tagAlias cache was null";
        } else {
            Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, tagAliasCacheNode:" + aVar);
            if (aVar.h < aVar.g) {
                return true;
            }
            str = "all tags info was loaded";
        }
        Logger.d("TagAliasNewProtoRetryHelper", str);
        return false;
    }

    private boolean b(Context context, a aVar) {
        String str;
        String str2;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onSendAgain, tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "onSendAgain - tagAliasCacheNode was null");
            return false;
        }
        if (aVar.a == 1) {
            str = b.a(context, aVar.d, aVar.c, aVar.b, aVar.g, aVar.h);
        } else if (aVar.a == 2) {
            str = b.a(context, aVar.f, aVar.c, aVar.a);
        } else if (aVar.a == 3) {
            str = b.a(context, (Map<String, Object>) null, aVar.c, aVar.b);
        } else if (aVar.a != 4) {
            Logger.d("TagAliasNewProtoRetryHelper", "unsupport proto type");
            return false;
        } else {
            str = "PROTO_TYPE_PUSH_STATUS";
        }
        if (str != null) {
            if (aVar.i > 200) {
                this.c.remove(Long.valueOf(aVar.c));
                b.a(context, aVar.a, JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY, aVar.c, aVar.b);
                str2 = "same tag/alias request times greate than 200";
            } else {
                if (aVar.a == 3) {
                    b.a(context, aVar.c, str, aVar.b);
                } else if (aVar.a == 4) {
                    b.a(context, aVar.c, aVar.b);
                } else {
                    b.a(context, aVar.a, aVar.c, str);
                }
                aVar.i++;
                this.c.put(Long.valueOf(aVar.c), aVar);
                str2 = "send request success";
            }
            Logger.d("TagAliasNewProtoRetryHelper", str2);
            return true;
        }
        return false;
    }

    public int a(int i, int i2) {
        if (i == 0) {
            return i2;
        }
        if (i2 == 17) {
            try {
                return JPushInterface.ErrorCode.ERROR_CODE_ALIAS_LIMIT;
            } catch (Throwable unused) {
                return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
            }
        } else if (i2 != 100) {
            if (i2 != 1013) {
                if (i2 != 1014) {
                    switch (i2) {
                        case 1:
                        case 2:
                            return JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY;
                        case 3:
                            return JPushInterface.ErrorCode.ERROR_CODE_BLACKLIST;
                        case 4:
                            return JPushInterface.ErrorCode.ERROR_CODE_INVALIDUSER;
                        case 5:
                            return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
                        case 6:
                            return JPushInterface.ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
                        case 7:
                        case 8:
                            return JPushInterface.ErrorCode.ERROR_CODE_GET_FAILED;
                        case 9:
                            return JPushInterface.ErrorCode.ERROR_CODE_TOO_MANY_TAGS;
                        default:
                            return i2;
                    }
                }
                return JPushInterface.ErrorCode.ERROR_CODE_PROPERTY_ERROR;
            }
            return JPushInterface.ErrorCode.ERROR_CODE_APPKEY_NOT_AUTH_TO_SET_PROPERTY;
        } else {
            return JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE;
        }
    }

    public int a(long j) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasTimeOut :" + j);
        a remove = this.c.remove(Long.valueOf(j));
        Logger.d("TagAliasNewProtoRetryHelper", "onTagAliasTimeOut,removed cachenode:" + remove);
        if (remove != null) {
            return remove.a;
        }
        return 0;
    }

    public Intent a(Context context, long j, int i, Intent intent) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onProsResponse, seqID:" + j + ",errorCode:" + i + ",intent:" + intent);
        a aVar = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        } else if (a(context, i, aVar)) {
            Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
            return null;
        } else {
            if (i != 0) {
                int a2 = a(aVar.a, i);
                intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, a2);
                Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + a2);
            }
            return intent;
        }
    }

    public Intent a(Context context, long j, int i, JSONObject jSONObject, Intent intent) {
        String str;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, seqID:" + j + ",errorCode:" + i + ",intent:" + intent);
        a aVar = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (jSONObject == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "responseJson was null");
            return intent;
        } else if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        } else {
            if (!a(context, i, aVar)) {
                if (i != 0) {
                    if (i == 100) {
                        long optLong = jSONObject.optLong("wait", -1L);
                        Logger.ww("TagAliasNewProtoRetryHelper", "set tag/alias action will freeze " + optLong + " seconds");
                        if (optLong > 0) {
                            cn.jpush.android.cache.a.a(context, optLong);
                        }
                    }
                    int a2 = a(aVar.a, i);
                    intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, a2);
                    Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + a2);
                    return intent;
                }
                aVar.i = 0;
                if (aVar.b == 5) {
                    aVar.g = jSONObject.optInt("total", -1);
                    aVar.h = jSONObject.optInt("curr", -1);
                    a(jSONObject, aVar);
                }
                if (a(context, aVar)) {
                    aVar.h++;
                    Logger.d("TagAliasNewProtoRetryHelper", "load next page, currpage:" + aVar.h + ",totalPage:" + aVar.g);
                    if (a(context, aVar.a, aVar.c, aVar.b)) {
                        return null;
                    }
                    str = b(context, aVar) ? "get next page request was sended" : "get next page request was sended";
                }
                if (aVar.b == 5) {
                    if (aVar.a == 1) {
                        if (aVar.d.size() > 0) {
                            intent.putStringArrayListExtra("tags", aVar.d);
                        }
                    } else if (aVar.a == 2 && aVar.f != null) {
                        intent.putExtra("alias", aVar.f);
                    }
                } else if (aVar.b == 6) {
                    if (aVar.a == 1) {
                        intent.putExtra("validated", jSONObject.optBoolean("validated", false));
                    } else {
                        Logger.w("TagAliasNewProtoRetryHelper", "unsupport  proto type");
                    }
                }
                return intent;
            }
            str = "retry action was sended";
            Logger.d("TagAliasNewProtoRetryHelper", str);
            return null;
        }
    }

    public a a(Context context, long j, int i) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onProsResponse, seqID:" + j + ",errorCode:" + i);
        a aVar = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return aVar;
        } else if (a(context, i, aVar)) {
            Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
            return null;
        } else {
            return aVar;
        }
    }

    public void a(int i, int i2, long j, ArrayList<String> arrayList, String str, Map<String, Object> map) {
        a aVar = new a(i, i2, j, arrayList, map, str);
        Logger.d("TagAliasNewProtoRetryHelper", "action - createNewCacheNode, tagAliasCacheNode:" + aVar);
        this.c.put(Long.valueOf(j), aVar);
    }

    public void a(Context context) {
        try {
            ConcurrentHashMap<Long, a> concurrentHashMap = this.c;
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                return;
            }
            for (Map.Entry<Long, a> entry : this.c.entrySet()) {
                b(context, entry.getValue());
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        ConcurrentHashMap<Long, a> concurrentHashMap = this.c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return true;
        }
        for (Map.Entry<Long, a> entry : this.c.entrySet()) {
            a value = entry.getValue();
            if (value != null && value.a == i) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(Context context, int i, long j, int i2) {
        if ((i == 1 || i == 2 || i == 3 || i == 4) && cn.jpush.android.cache.a.j(context)) {
            Logger.w("TagAliasNewProtoRetryHelper", "tag/alias action was freezed");
            b.a(context, i, JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j, i2);
            return true;
        }
        return false;
    }
}