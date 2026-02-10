package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBChatAtUser;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class ChatAtUserDao extends AbstractDao<DBChatAtUser, Long> {
    public static final String TABLENAME = "CHATATUSER";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property id = new Property(0, Long.class, "id", true, "ID");
        public static final Property groupid = new Property(1, String.class, "groupid", false, "GROUPID");
        public static final Property userid = new Property(2, String.class, "userid", false, "USERID");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBChatAtUser dBChatAtUser) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean isEntityUpdateable() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long readKey(Cursor cursor, int i) {
        return null;
    }

    public ChatAtUserDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public ChatAtUserDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"ID\" INTEGER NOT NULL PRIMARY KEY ,\"GROUPID\" TEXT NOT NULL,\"USERID\" TEXT NOT NULL);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"");
        sb.append(TABLENAME);
        sb.append("\"");
        database.execSQL(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public DBChatAtUser readEntity(Cursor cursor, int i) {
        return new DBChatAtUser(Long.valueOf(cursor.getLong(i + 0)), cursor.getString(i + 1), cursor.getString(i + 2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBChatAtUser dBChatAtUser, int i) {
        dBChatAtUser.setId(Long.valueOf(cursor.getLong(i + 0)));
        dBChatAtUser.setGroupid(cursor.getString(i + 1));
        dBChatAtUser.setUserid(cursor.getString(i + 2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBChatAtUser dBChatAtUser) {
        databaseStatement.clearBindings();
        if (dBChatAtUser.getId() != null) {
            databaseStatement.bindLong(1, dBChatAtUser.getId().longValue());
        }
        databaseStatement.bindString(2, dBChatAtUser.getGroupid());
        databaseStatement.bindString(3, dBChatAtUser.getUserid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBChatAtUser dBChatAtUser) {
        sQLiteStatement.clearBindings();
        if (dBChatAtUser.getId() != null) {
            sQLiteStatement.bindLong(1, dBChatAtUser.getId().longValue());
        }
        sQLiteStatement.bindString(2, dBChatAtUser.getGroupid());
        sQLiteStatement.bindString(3, dBChatAtUser.getUserid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long updateKeyAfterInsert(DBChatAtUser dBChatAtUser, long j) {
        return dBChatAtUser.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(DBChatAtUser dBChatAtUser) {
        return dBChatAtUser.getId();
    }
}