package com.xckj.base.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.AbstractDaoMaster;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseOpenHelper;
import org.greenrobot.greendao.database.StandardDatabase;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public class DaoMaster extends AbstractDaoMaster {
    public static final int SCHEMA_VERSION = 14;

    public static void createAllTables(Database database, boolean z) {
        AccountDao.createTable(database, z);
        SchoolDao.createTable(database, z);
        NewSchoolDao.createTable(database, z);
        DistrictDao.createTable(database, z);
        UserInfoDao.createTable(database, z);
        RedPacketDao.createTable(database, z);
        ChatAtUserDao.createTable(database, z);
        TemperatureDao.createTable(database, z);
        ChatMsgDao.createTable(database, z);
        ChatBlockRoomDao.createTable(database, z);
        DownloadFileDao.createTable(database, z);
    }

    public static void dropAllTables(Database database, boolean z) {
        AccountDao.dropTable(database, z);
        SchoolDao.dropTable(database, z);
        NewSchoolDao.dropTable(database, z);
        DistrictDao.dropTable(database, z);
        UserInfoDao.dropTable(database, z);
        RedPacketDao.dropTable(database, z);
        ChatAtUserDao.dropTable(database, z);
        TemperatureDao.dropTable(database, z);
        ChatMsgDao.dropTable(database, z);
        ChatBlockRoomDao.dropTable(database, z);
        DownloadFileDao.dropTable(database, z);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new StandardDatabase(sQLiteDatabase));
    }

    public DaoMaster(Database database) {
        super(database, 14);
        registerDaoClass(AccountDao.class);
        registerDaoClass(DistrictDao.class);
        registerDaoClass(SchoolDao.class);
        registerDaoClass(NewSchoolDao.class);
        registerDaoClass(UserInfoDao.class);
        registerDaoClass(RedPacketDao.class);
        registerDaoClass(ChatAtUserDao.class);
        registerDaoClass(TemperatureDao.class);
        registerDaoClass(ChatMsgDao.class);
        registerDaoClass(ChatBlockRoomDao.class);
        registerDaoClass(DownloadFileDao.class);
    }

    @Override // org.greenrobot.greendao.AbstractDaoMaster
    public DaoSession newSession() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    @Override // org.greenrobot.greendao.AbstractDaoMaster
    public DaoSession newSession(IdentityScopeType identityScopeType) {
        return new DaoSession(this.db, identityScopeType, this.daoConfigMap);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class OpenHelper extends DatabaseOpenHelper {
        public OpenHelper(Context context, String str) {
            super(context, str, 14);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 14);
        }

        @Override // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onCreate(Database database) {
            Log.i("greenDAO", "Creating tables for schema version 14");
            DaoMaster.createAllTables(database, false);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }

        @Override // org.greenrobot.greendao.database.DatabaseOpenHelper
        public void onUpgrade(Database database, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            DaoMaster.dropAllTables(database, true);
            onCreate(database);
        }
    }
}