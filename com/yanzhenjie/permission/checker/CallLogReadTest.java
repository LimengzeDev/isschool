package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import com.xckj.base.Constant.ISKeyConstant;
import com.yanzhenjie.permission.checker.PermissionTest;

/* JADX INFO: Access modifiers changed from: package-private */
public class CallLogReadTest implements PermissionTest {
    private ContentResolver mResolver;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallLogReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(CallLog.Calls.CONTENT_URI, new String[]{"_id", "number", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE}, null, null, null);
        if (query != null) {
            try {
                PermissionTest.CursorTest.read(query);
                query.close();
                return true;
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        return false;
    }
}