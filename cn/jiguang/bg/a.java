package cn.jiguang.bg;

import com.amap.api.services.core.AMapException;
import com.meizu.cloud.pushsdk.constants.PushConstants;

public class a {
    public static final a a = new a(1000, "load_p");
    public static final a b = new a(1001, "p_read_conf");
    public static final a c = new a(1002, "p_file_check");
    public static final a d = new a(1003, "p_file_desc");
    public static final a e = new a(1004, "load_cl");
    public static final a f = new a(2000, "update_p");
    public static final a g = new a(AMapException.CODE_AMAP_ID_NOT_EXIST, "get_conf");
    public static final a h = new a(AMapException.CODE_AMAP_SERVICE_MAINTENANCE, "down_p");
    public static final a i = new a(2003, "down_p_check");
    public static final a j = new a(PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR, "save_conf");
    public int k;
    public String l;

    a(int i2, String str) {
        this.k = i2;
        this.l = str;
    }
}