package cn.jiguang.o;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import cn.jiguang.ah.d;

public class a {
    private Context a;

    public a(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055 A[Catch: Exception -> 0x0072, TryCatch #0 {Exception -> 0x0072, blocks: (B:14:0x0045, B:16:0x0055, B:18:0x005b, B:19:0x0067, B:20:0x006b, B:9:0x000d, B:11:0x0038, B:10:0x0023, B:12:0x003d), top: B:25:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[Catch: Exception -> 0x0072, TRY_LEAVE, TryCatch #0 {Exception -> 0x0072, blocks: (B:14:0x0045, B:16:0x0055, B:18:0x005b, B:19:0x0067, B:20:0x006b, B:9:0x000d, B:11:0x0038, B:10:0x0023, B:12:0x003d), top: B:25:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(int i, String str) {
        String f;
        Uri parse;
        Cursor query;
        try {
        } catch (Exception e) {
            cn.jiguang.w.a.f("VivoDB", "get id error: " + e.getMessage());
        }
        if (i == 0) {
            f = d.f("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1zTqeaHqknpahXd0Fww8QTTjy7MHX7/1f2JKNuxQ9omA==");
        } else if (i == 1) {
            f = d.f("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1mRRRjMzvkebo9eb3zqoVhCi2GjcOItUY/+C68T3lxGg==") + str;
        } else if (i != 2) {
            parse = null;
            query = this.a.getContentResolver().query(parse, null, null, null, null);
            if (query == null) {
                r1 = query.moveToNext() ? query.getString(query.getColumnIndex("value")) : null;
                query.close();
            } else {
                cn.jiguang.w.a.b("VivoDB", "return cursor is null,return");
            }
            return r1;
        } else {
            f = d.f("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1FXRr9EgPkoDQnyVgIu2tARnCHNUAAn6DU1ZkzxwPHKA==") + str;
        }
        parse = Uri.parse(f);
        query = this.a.getContentResolver().query(parse, null, null, null, null);
        if (query == null) {
        }
        return r1;
    }
}