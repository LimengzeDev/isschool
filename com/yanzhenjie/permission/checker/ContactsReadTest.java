package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.yanzhenjie.permission.checker.PermissionTest;

/* JADX INFO: Access modifiers changed from: package-private */
public class ContactsReadTest implements PermissionTest {
    private ContentResolver mResolver;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContactsReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"_id", "data1"}, null, null, null);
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