package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.bean.dbbean.DBDistrict;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class DistrictDao extends AbstractDao<DBDistrict, Void> {
    public static final String TABLENAME = "DISTRICT";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property dt_id = new Property(0, String.class, "dt_id", false, "DT_ID");
        public static final Property dt_name = new Property(1, String.class, "dt_name", false, "DT_NAME");
        public static final Property dt_order = new Property(2, Long.class, "dt_order", false, "DT_ORDER");
        public static final Property dt_pid = new Property(3, String.class, "dt_pid", false, "DT_PID");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Void getKey(DBDistrict dBDistrict) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBDistrict dBDistrict) {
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
    public Void updateKeyAfterInsert(DBDistrict dBDistrict, long j) {
        return null;
    }

    public DistrictDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public DistrictDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"DT_ID\" TEXT,\"DT_NAME\" TEXT,\"DT_ORDER\" INTEGER,\"DT_PID\" TEXT);");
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
    public void bindValues(SQLiteStatement sQLiteStatement, DBDistrict dBDistrict) {
        sQLiteStatement.clearBindings();
        String dt_id = dBDistrict.getDt_id();
        if (dt_id != null) {
            sQLiteStatement.bindString(1, dt_id);
        }
        String dt_name = dBDistrict.getDt_name();
        if (dt_name != null) {
            sQLiteStatement.bindString(2, dt_name);
        }
        Long dt_order = dBDistrict.getDt_order();
        if (dt_order != null) {
            sQLiteStatement.bindLong(3, dt_order.longValue());
        }
        String dt_pid = dBDistrict.getDt_pid();
        if (dt_pid != null) {
            sQLiteStatement.bindString(4, dt_pid);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBDistrict dBDistrict) {
        databaseStatement.clearBindings();
        String dt_id = dBDistrict.getDt_id();
        if (dt_id != null) {
            databaseStatement.bindString(1, dt_id);
        }
        String dt_name = dBDistrict.getDt_name();
        if (dt_name != null) {
            databaseStatement.bindString(2, dt_name);
        }
        Long dt_order = dBDistrict.getDt_order();
        if (dt_order != null) {
            databaseStatement.bindLong(3, dt_order.longValue());
        }
        String dt_pid = dBDistrict.getDt_pid();
        if (dt_pid != null) {
            databaseStatement.bindString(4, dt_pid);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public DBDistrict readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        return new DBDistrict(cursor.isNull(i2) ? null : cursor.getString(i2), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : Long.valueOf(cursor.getLong(i4)), cursor.isNull(i5) ? null : cursor.getString(i5));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBDistrict dBDistrict, int i) {
        int i2 = i + 0;
        dBDistrict.setDt_id(cursor.isNull(i2) ? null : cursor.getString(i2));
        int i3 = i + 1;
        dBDistrict.setDt_name(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        dBDistrict.setDt_order(cursor.isNull(i4) ? null : Long.valueOf(cursor.getLong(i4)));
        int i5 = i + 3;
        dBDistrict.setDt_pid(cursor.isNull(i5) ? null : cursor.getString(i5));
    }
}