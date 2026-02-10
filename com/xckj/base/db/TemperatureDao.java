package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.base.bean.dbbean.DBTemperature;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class TemperatureDao extends AbstractDao<DBTemperature, Long> {
    public static final String TABLENAME = "TEMPERATURE";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property id = new Property(0, Integer.class, "id", true, "ID");
        public static final Property temperatureValue = new Property(1, String.class, ISKeyConstant.TEMPERATURE_VALUE, false, "TEMPERATUREVALUE");
        public static final Property cardId = new Property(2, String.class, ISKeyConstant.TEMPERATURE_CARD_ID, false, "CARDID");
        public static final Property date = new Property(3, String.class, ISKeyConstant.TEMPERATURE_DATE, false, "DATE");
        public static final Property state = new Property(4, Integer.class, "state", false, "STATE");
        public static final Property identifica = new Property(5, String.class, "identifica", false, "IDENTIFICA");
        public static final Property timestamp = new Property(6, Long.class, "timestamp", false, "TIMESTAMP");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBTemperature dBTemperature) {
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

    public TemperatureDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public TemperatureDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"ID\" INTEGER NOT NULL PRIMARY KEY ,\"TEMPERATUREVALUE\" TEXT NOT NULL,\"CARDID\" TEXT NOT NULL,\"DATE\" TEXT NOT NULL,\"STATE\" INTEGER NOT NULL,\"IDENTIFICA\" TEXT NOT NULL,\"TIMESTAMP\" LONG NOT NULL);");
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
    public DBTemperature readEntity(Cursor cursor, int i) {
        return new DBTemperature(Long.valueOf(cursor.getLong(i + 0)), cursor.getString(i + 1), cursor.getString(i + 2), cursor.getString(i + 3), Integer.valueOf(cursor.getInt(i + 4)), cursor.getString(i + 5), cursor.getLong(i + 6));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBTemperature dBTemperature, int i) {
        dBTemperature.setId(Long.valueOf(cursor.getLong(i + 0)));
        dBTemperature.setTemperatureValue(cursor.getString(i + 1));
        dBTemperature.setCardId(cursor.getString(i + 2));
        dBTemperature.setDate(cursor.getString(i + 3));
        dBTemperature.setState(Integer.valueOf(cursor.getInt(i + 4)));
        dBTemperature.setIdentifica(cursor.getString(i + 5));
        dBTemperature.setTimestamp(cursor.getLong(i + 6));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBTemperature dBTemperature) {
        databaseStatement.clearBindings();
        if (dBTemperature.getId() != null) {
            databaseStatement.bindLong(1, dBTemperature.getId().longValue());
        }
        databaseStatement.bindString(2, dBTemperature.getTemperatureValue());
        databaseStatement.bindString(3, dBTemperature.getCardId());
        databaseStatement.bindString(4, dBTemperature.getDate());
        databaseStatement.bindLong(5, dBTemperature.getState().intValue());
        databaseStatement.bindString(6, dBTemperature.getIdentifica());
        databaseStatement.bindLong(7, dBTemperature.getTimestamp());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBTemperature dBTemperature) {
        sQLiteStatement.clearBindings();
        if (dBTemperature.getId() != null) {
            sQLiteStatement.bindLong(1, dBTemperature.getId().longValue());
        }
        sQLiteStatement.bindString(2, dBTemperature.getTemperatureValue());
        sQLiteStatement.bindString(3, dBTemperature.getCardId());
        sQLiteStatement.bindString(4, dBTemperature.getDate());
        sQLiteStatement.bindLong(5, dBTemperature.getState().intValue());
        sQLiteStatement.bindString(6, dBTemperature.getIdentifica());
        sQLiteStatement.bindLong(7, dBTemperature.getTimestamp());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long updateKeyAfterInsert(DBTemperature dBTemperature, long j) {
        return dBTemperature.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(DBTemperature dBTemperature) {
        return dBTemperature.getId();
    }
}