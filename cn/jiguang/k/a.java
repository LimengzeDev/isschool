package cn.jiguang.k;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.ah.d;

public class a {
    private Context a;
    private String b;

    public a(Context context) {
        this.b = "";
        this.a = context;
        this.b = d.f("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO");
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Cursor query = this.a.getContentResolver().query(Uri.parse(this.b), null, null, new String[]{str}, null);
            if (query != null) {
                r1 = query.moveToNext() ? query.getString(query.getColumnIndex("value")) : null;
                query.close();
            } else {
                cn.jiguang.w.a.b("MeizuDB", "return cursor is null,return");
            }
        } catch (Exception e) {
            cn.jiguang.w.a.f("MeizuDB", "getId error: " + e.getMessage());
        }
        return r1;
    }
}