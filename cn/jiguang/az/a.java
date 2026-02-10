package cn.jiguang.az;

import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class a {
    public static List<String> a = new ArrayList();
    public static List<String> b = new ArrayList();
    public static List<String> c = new ArrayList();
    public static List<String> d = new ArrayList();
    public static List<String> e = new ArrayList();
    public static List<String> f = new ArrayList();

    static {
        List<String> list;
        List asList;
        if (TextUtils.isEmpty("")) {
            return;
        }
        for (String str : new String(Base64.decode("", 2)).split("~")) {
            String[] split = str.split("-");
            if (split[0].equals("imei")) {
                list = a;
                asList = Arrays.asList(split[1].split("\\|"));
            } else if (split[0].equals("iccid")) {
                list = b;
                asList = Arrays.asList(split[1].split("\\|"));
            } else if (split[0].equals("imsi")) {
                list = c;
                asList = Arrays.asList(split[1].split("\\|"));
            } else if (split[0].equals("meid")) {
                list = d;
                asList = Arrays.asList(split[1].split("\\|"));
            } else if (split[0].equals("gsm")) {
                list = e;
                asList = Arrays.asList(split[1].split("\\|"));
            }
            list.addAll(asList);
        }
        f.addAll(e);
        f.addAll(a);
        f.addAll(c);
        f.addAll(b);
        f.addAll(d);
    }

    public static String a(int i, int i2) {
        List<String> list;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 || i2 >= e.size()) {
                            return "";
                        }
                        list = e;
                    } else if (i2 >= b.size()) {
                        return "";
                    } else {
                        list = b;
                    }
                } else if (i2 >= d.size()) {
                    return "";
                } else {
                    list = d;
                }
            } else if (i2 >= c.size()) {
                return "";
            } else {
                list = c;
            }
        } else if (i2 >= a.size()) {
            return "";
        } else {
            list = a;
        }
        return list.get(i2);
    }
}