package com.xckj.base.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.xckj.base.db.DaoMaster;

public class MySQLiteOpenHelper extends DaoMaster.OpenHelper {
    public MySQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, str, cursorFactory);
    }

    @Override // org.greenrobot.greendao.database.DatabaseOpenHelper, android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        MigrationHelper.migrate(sQLiteDatabase, AccountDao.class);
        MigrationHelper.migrate(sQLiteDatabase, SchoolDao.class);
        MigrationHelper.migrate(sQLiteDatabase, DistrictDao.class);
        MigrationHelper.migrate(sQLiteDatabase, UserInfoDao.class);
        MigrationHelper.migrate(sQLiteDatabase, RedPacketDao.class);
        MigrationHelper.migrate(sQLiteDatabase, ChatAtUserDao.class);
        MigrationHelper.migrate(sQLiteDatabase, TemperatureDao.class);
        MigrationHelper.migrate(sQLiteDatabase, ChatMsgDao.class);
        MigrationHelper.migrate(sQLiteDatabase, NewSchoolDao.class);
        MigrationHelper.migrate(sQLiteDatabase, ChatBlockRoomDao.class);
        MigrationHelper.migrate(sQLiteDatabase, DownloadFileDao.class);
    }
}