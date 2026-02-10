package com.yanzhenjie.permission.checker;

import android.os.Environment;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
public class StorageWriteTest implements PermissionTest {
    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory.exists() && externalStorageDirectory.canWrite()) {
            File file = new File(externalStorageDirectory, "ANDROID.PERMISSION.TEST");
            if (file.exists()) {
                return file.delete();
            }
            return file.createNewFile();
        }
        return false;
    }
}