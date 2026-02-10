package com.yanzhenjie.permission.checker;

import android.database.Cursor;

/* JADX INFO: Access modifiers changed from: package-private */
public interface PermissionTest {
    boolean test() throws Throwable;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class CursorTest {
        public static void read(Cursor cursor) {
            int type;
            if (cursor.getCount() <= 0 || (type = cursor.getType(0)) == 0 || type == 4) {
                return;
            }
            cursor.getString(0);
        }
    }
}