package com.xckj.base;

import android.app.Application;
import android.content.Context;
import com.xckj.base.db.DaoMaster;
import com.xckj.base.db.DaoSession;
import com.xckj.base.db.MySQLiteOpenHelper;

public class BaseApplication extends Application {
    private static DaoMaster daoMaster;
    private static DaoSession daoSession;

    public static DaoMaster getDaoMaster(Context context) {
        if (daoMaster == null) {
            daoMaster = new DaoMaster(new MySQLiteOpenHelper(context, context.getApplicationContext().getFilesDir().getAbsolutePath() + "/ISGreenDao.db", null).getWritableDatabase());
        }
        return daoMaster;
    }

    public static DaoSession getDaoSession(Context context) {
        if (daoSession == null) {
            DaoMaster daoMaster2 = getDaoMaster(context);
            daoMaster = daoMaster2;
            daoSession = daoMaster2.newSession();
        }
        return daoSession;
    }
}