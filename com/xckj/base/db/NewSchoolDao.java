package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBNewSchool;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class NewSchoolDao extends AbstractDao<DBNewSchool, Void> {
    public static final String TABLENAME = "NEWSCHOOL";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property sl_id = new Property(0, String.class, "sl_id", false, "SL_ID");
        public static final Property cs_name = new Property(1, String.class, "cs_name", false, "CS_NAME");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Void getKey(DBNewSchool dBNewSchool) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBNewSchool dBNewSchool) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean isEntityUpdateable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Void readKey(Cursor cursor, int i) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Void updateKeyAfterInsert(DBNewSchool dBNewSchool, long j) {
        return null;
    }

    public NewSchoolDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public NewSchoolDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"SL_ID\" TEXT,\"CS_NAME\" TEXT);");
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
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBNewSchool dBNewSchool) {
        sQLiteStatement.clearBindings();
        String sl_id = dBNewSchool.getSl_id();
        if (sl_id != null) {
            sQLiteStatement.bindString(1, sl_id);
        }
        String cs_name = dBNewSchool.getCs_name();
        if (cs_name != null) {
            sQLiteStatement.bindString(2, cs_name);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBNewSchool dBNewSchool) {
        databaseStatement.clearBindings();
        String sl_id = dBNewSchool.getSl_id();
        if (sl_id != null) {
            databaseStatement.bindString(1, sl_id);
        }
        String cs_name = dBNewSchool.getCs_name();
        if (cs_name != null) {
            databaseStatement.bindString(2, cs_name);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public DBNewSchool readEntity(Cursor cursor, int i) {
        return new DBNewSchool(cursor.getString(i + 0), cursor.getString(i + 1));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBNewSchool dBNewSchool, int i) {
        int i2 = i + 0;
        dBNewSchool.setSl_id(cursor.isNull(i2) ? null : cursor.getString(i2));
        int i3 = i + 1;
        dBNewSchool.setCs_name(cursor.isNull(i3) ? null : cursor.getString(i3));
    }
}