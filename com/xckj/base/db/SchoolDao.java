package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBSchool;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class SchoolDao extends AbstractDao<DBSchool, Void> {
    public static final String TABLENAME = "SCHOOL";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property cs_district = new Property(0, String.class, "cs_district", false, "CS_DISTRICT");
        public static final Property cs_name = new Property(1, String.class, "cs_name", false, "CS_NAME");
        public static final Property cs_show = new Property(2, String.class, "cs_show", false, "CS_SHOW");
        public static final Property sl_id = new Property(3, String.class, "sl_id", false, "SL_ID");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Void getKey(DBSchool dBSchool) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBSchool dBSchool) {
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
    public Void updateKeyAfterInsert(DBSchool dBSchool, long j) {
        return null;
    }

    public SchoolDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public SchoolDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"CS_DISTRICT\" TEXT,\"CS_NAME\" TEXT,\"CS_SHOW\" TEXT,\"SL_ID\" TEXT);");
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
    public void bindValues(SQLiteStatement sQLiteStatement, DBSchool dBSchool) {
        sQLiteStatement.clearBindings();
        String cs_district = dBSchool.getCs_district();
        if (cs_district != null) {
            sQLiteStatement.bindString(1, cs_district);
        }
        String cs_name = dBSchool.getCs_name();
        if (cs_name != null) {
            sQLiteStatement.bindString(2, cs_name);
        }
        String cs_show = dBSchool.getCs_show();
        if (cs_show != null) {
            sQLiteStatement.bindString(3, cs_show);
        }
        String sl_id = dBSchool.getSl_id();
        if (sl_id != null) {
            sQLiteStatement.bindString(4, sl_id);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBSchool dBSchool) {
        databaseStatement.clearBindings();
        String cs_district = dBSchool.getCs_district();
        if (cs_district != null) {
            databaseStatement.bindString(1, cs_district);
        }
        String cs_name = dBSchool.getCs_name();
        if (cs_name != null) {
            databaseStatement.bindString(2, cs_name);
        }
        String cs_show = dBSchool.getCs_show();
        if (cs_show != null) {
            databaseStatement.bindString(3, cs_show);
        }
        String sl_id = dBSchool.getSl_id();
        if (sl_id != null) {
            databaseStatement.bindString(4, sl_id);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public DBSchool readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        return new DBSchool(cursor.isNull(i2) ? null : cursor.getString(i2), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBSchool dBSchool, int i) {
        int i2 = i + 0;
        dBSchool.setCs_district(cursor.isNull(i2) ? null : cursor.getString(i2));
        int i3 = i + 1;
        dBSchool.setCs_name(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        dBSchool.setCs_show(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        dBSchool.setSl_id(cursor.isNull(i5) ? null : cursor.getString(i5));
    }
}