package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBBlockRoom;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class ChatBlockRoomDao extends AbstractDao<DBBlockRoom, Long> {
    public static final String TABLENAME = "CHATBLOCKROOM";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property id = new Property(0, Integer.class, "id", true, "ID");
        public static final Property chatroomid = new Property(1, String.class, "chatroomid", false, "CHATROOMID");
        public static final Property userchatid = new Property(2, String.class, "userchatid", false, "USERCHATID");
        public static final Property state = new Property(3, Integer.class, "state", false, "STATE");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBBlockRoom dBBlockRoom) {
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

    public ChatBlockRoomDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public ChatBlockRoomDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"ID\" INTEGER NOT NULL PRIMARY KEY ,\"CHATROOMID\" TEXT NOT NULL,\"USERCHATID\" TEXT NOT NULL,\"STATE\" INTEGER NOT NULL);");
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
    public DBBlockRoom readEntity(Cursor cursor, int i) {
        return new DBBlockRoom(Long.valueOf(cursor.getLong(i + 0)), cursor.getString(i + 1), cursor.getString(i + 2), Long.valueOf(cursor.getLong(i + 3)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBBlockRoom dBBlockRoom, int i) {
        dBBlockRoom.setId(Long.valueOf(cursor.getLong(i + 0)));
        dBBlockRoom.setChatroomid(cursor.getString(i + 1));
        dBBlockRoom.setUserchatid(cursor.getString(i + 2));
        dBBlockRoom.setState(Long.valueOf(cursor.getLong(i + 3)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBBlockRoom dBBlockRoom) {
        databaseStatement.clearBindings();
        if (dBBlockRoom.getId() != null) {
            databaseStatement.bindLong(1, dBBlockRoom.getId().longValue());
        }
        databaseStatement.bindString(2, dBBlockRoom.getChatroomid());
        databaseStatement.bindString(3, dBBlockRoom.getUserchatid());
        databaseStatement.bindLong(4, dBBlockRoom.getState().longValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBBlockRoom dBBlockRoom) {
        sQLiteStatement.clearBindings();
        if (dBBlockRoom.getId() != null) {
            sQLiteStatement.bindLong(1, dBBlockRoom.getId().longValue());
        }
        sQLiteStatement.bindString(2, dBBlockRoom.getChatroomid());
        sQLiteStatement.bindString(3, dBBlockRoom.getUserchatid());
        sQLiteStatement.bindLong(4, dBBlockRoom.getState().longValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long updateKeyAfterInsert(DBBlockRoom dBBlockRoom, long j) {
        return dBBlockRoom.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(DBBlockRoom dBBlockRoom) {
        return dBBlockRoom.getId();
    }
}