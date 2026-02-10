package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBChatMessage;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class ChatMsgDao extends AbstractDao<DBChatMessage, String> {
    public static final String TABLENAME = "CHATMESSAGE";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property msgid = new Property(0, String.class, "msgid", true, "MSGID");
        public static final Property sendstate = new Property(1, String.class, "sendState", false, "SENDSTATE");
        public static final Property conversationid = new Property(2, String.class, "conversationId", false, "CONVERSATIONID");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBChatMessage dBChatMessage) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean isEntityUpdateable() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public String readKey(Cursor cursor, int i) {
        return null;
    }

    public ChatMsgDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public ChatMsgDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"MSGID\" TEXT NOT NULL PRIMARY KEY,\"SENDSTATE\" TEXT NOT NULL,\"CONVERSATIONID\" TEXT NOT NULL);");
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
    public DBChatMessage readEntity(Cursor cursor, int i) {
        return new DBChatMessage(cursor.getString(i + 0), cursor.getString(i + 1), cursor.getString(i + 2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBChatMessage dBChatMessage, int i) {
        dBChatMessage.setMsgid(cursor.getString(i + 0));
        dBChatMessage.setSendState(cursor.getString(i + 1));
        dBChatMessage.setConversationid(cursor.getString(i + 2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBChatMessage dBChatMessage) {
        databaseStatement.clearBindings();
        databaseStatement.bindString(1, dBChatMessage.getMsgid());
        databaseStatement.bindString(2, dBChatMessage.getSendState());
        databaseStatement.bindString(3, dBChatMessage.getConversationid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBChatMessage dBChatMessage) {
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindString(1, dBChatMessage.getMsgid());
        sQLiteStatement.bindString(2, dBChatMessage.getSendState());
        sQLiteStatement.bindString(3, dBChatMessage.getConversationid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public String updateKeyAfterInsert(DBChatMessage dBChatMessage, long j) {
        return dBChatMessage.getMsgid();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public String getKey(DBChatMessage dBChatMessage) {
        return dBChatMessage.getMsgid();
    }
}