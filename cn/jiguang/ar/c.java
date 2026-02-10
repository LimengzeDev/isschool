package cn.jiguang.ar;

import android.os.Bundle;
import androidx.core.view.PointerIconCompat;
import com.amap.api.services.core.AMapException;
import com.company.NetSDK.CFG_SPLITMODE;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class c {
    private static String a = "JDataUserControl";
    private static String b = "DISABLE_DATA";
    private static String c = "ENABLE_DATA";
    private HashMap<Integer, Object> d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class a {
        private static final c a = new c();
    }

    private c() {
        this.d = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        arrayList.add(2000);
        arrayList.add(3000);
        arrayList.add(1000);
        this.d.put(Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_REMOTE_ALARM_BELL), arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf((int) AMapException.CODE_AMAP_ID_NOT_EXIST));
        arrayList2.add(3001);
        arrayList2.add(1001);
        this.d.put(1100, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf((int) AMapException.CODE_AMAP_SERVICE_MAINTENANCE));
        arrayList3.add(Integer.valueOf((int) AMapException.CODE_AMAP_ROUTE_FAIL));
        arrayList3.add(1002);
        this.d.put(Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_ENCODE_AUDIO_COMPRESSION), arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(1013);
        this.d.put(1102, arrayList4);
        HashMap<Integer, Object> hashMap = this.d;
        Integer valueOf = Integer.valueOf((int) AMapException.CODE_AMAP_OVER_DIRECTION_RANGE);
        hashMap.put(1013, valueOf);
        this.d.put(2009, valueOf);
        this.d.put(Integer.valueOf((int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW), 3004);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf((int) CFG_SPLITMODE.SPLITMODE_EOF));
        arrayList5.add(2006);
        this.d.put(Integer.valueOf((int) PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW), arrayList5);
        this.d.put(2012, arrayList5);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(1009);
        Integer valueOf2 = Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_BROADCAST);
        arrayList6.add(valueOf2);
        arrayList6.add(3006);
        this.d.put(1009, arrayList6);
        this.d.put(2006, arrayList6);
        this.d.put(Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW), 3007);
        this.d.put(1011, 3008);
        this.d.put(2008, 3008);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(2009);
        arrayList7.add(3009);
        arrayList7.add(1005);
        this.d.put(2007, arrayList7);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(2003);
        arrayList8.add(3010);
        arrayList8.add(1012);
        this.d.put(1505, arrayList8);
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(1006);
        arrayList9.add(2010);
        arrayList9.add(3011);
        this.d.put(1608, arrayList9);
        ArrayList arrayList10 = new ArrayList();
        Integer valueOf3 = Integer.valueOf((int) PushConstants.NOTIFICATION_SERVICE_SEND_MESSAGE_ERROR);
        arrayList10.add(valueOf3);
        arrayList10.add(3012);
        arrayList10.add(1007);
        this.d.put(1601, arrayList10);
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(1008);
        arrayList11.add(2011);
        arrayList11.add(3013);
        this.d.put(Integer.valueOf((int) NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_LOCAL_EXT_ALARM), arrayList11);
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(2007);
        arrayList12.add(3014);
        arrayList12.add(1003);
        this.d.put(valueOf3, arrayList12);
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(2008);
        arrayList13.add(3015);
        arrayList13.add(1004);
        this.d.put(1012, arrayList13);
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(3016);
        arrayList14.add(1010);
        arrayList14.add(2012);
        this.d.put(valueOf2, arrayList14);
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(3017);
        arrayList15.add(1011);
        arrayList15.add(2013);
        this.d.put(2201, arrayList15);
        b.a();
    }

    public static c a() {
        return a.a;
    }

    public synchronized void a(Bundle bundle) {
        String str = a;
        cn.jiguang.w.a.b(str, "updateCollectConfig bundle=" + bundle);
        if (bundle != null && bundle.size() != 0) {
            b.a((ArrayList) bundle.getSerializable(b), (ArrayList) bundle.getSerializable(c));
            String str2 = a;
            cn.jiguang.w.a.b(str2, "updateCollectConfig mDisableDatas=" + b.e);
            String str3 = a;
            cn.jiguang.w.a.b(str3, "updateCollectConfig mEnableDatas=" + b.d);
        }
    }

    public synchronized boolean a(int i) {
        try {
            if (this.d.containsKey(Integer.valueOf(i))) {
                Object obj = this.d.get(Integer.valueOf(i));
                if (b.a(obj)) {
                    if (!(obj instanceof List)) {
                        return b.d.contains(obj);
                    }
                    ArrayList arrayList = new ArrayList(b.d);
                    arrayList.retainAll((List) obj);
                    return !arrayList.isEmpty();
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public synchronized boolean b(int i) {
        try {
            if (this.d.containsKey(Integer.valueOf(i))) {
                Object obj = this.d.get(Integer.valueOf(i));
                if (b.a(obj)) {
                    if (!(obj instanceof List)) {
                        return b.e.contains(obj);
                    }
                    ArrayList arrayList = new ArrayList(b.e);
                    arrayList.retainAll((List) obj);
                    return !arrayList.isEmpty();
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.w.a.b("JDataConfigManager", "isContainDisableDatas throwable=" + th);
            return false;
        }
    }
}