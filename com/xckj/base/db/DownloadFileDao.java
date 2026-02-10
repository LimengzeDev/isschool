package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xckj.base.bean.dbbean.DBDownloadFile;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class DownloadFileDao extends AbstractDao<DBDownloadFile, Long> {
    public static final String TABLENAME = "DOWNLOADFILE";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property id = new Property(0, Long.class, "id", true, "ID");
        public static final Property url = new Property(1, String.class, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, false, "URL");
        public static final Property path = new Property(2, String.class, "path", false, "PATH");
        public static final Property filename = new Property(3, String.class, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME, false, "FILENAME");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBDownloadFile dBDownloadFile) {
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

    public DownloadFileDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public DownloadFileDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"ID\" INTEGER NOT NULL PRIMARY KEY ,\"URL\" TEXT NOT NULL,\"PATH\" TEXT NOT NULL,\"FILENAME\" TEXT NOT NULL);");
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
    public DBDownloadFile readEntity(Cursor cursor, int i) {
        return new DBDownloadFile(Long.valueOf(cursor.getLong(i + 0)), cursor.getString(i + 1), cursor.getString(i + 2), cursor.getString(i + 3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBDownloadFile dBDownloadFile, int i) {
        dBDownloadFile.setId(Long.valueOf(cursor.getLong(i + 0)));
        dBDownloadFile.setUrl(cursor.getString(i + 1));
        dBDownloadFile.setPath(cursor.getString(i + 2));
        dBDownloadFile.setFileName(cursor.getString(i + 3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBDownloadFile dBDownloadFile) {
        databaseStatement.clearBindings();
        if (dBDownloadFile.getId() != null) {
            databaseStatement.bindLong(1, dBDownloadFile.getId().longValue());
        }
        databaseStatement.bindString(2, dBDownloadFile.getUrl());
        databaseStatement.bindString(3, dBDownloadFile.getPath());
        databaseStatement.bindString(4, dBDownloadFile.getFileName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(SQLiteStatement sQLiteStatement, DBDownloadFile dBDownloadFile) {
        sQLiteStatement.clearBindings();
        if (dBDownloadFile.getId() != null) {
            sQLiteStatement.bindLong(1, dBDownloadFile.getId().longValue());
        }
        sQLiteStatement.bindString(2, dBDownloadFile.getUrl());
        sQLiteStatement.bindString(3, dBDownloadFile.getPath());
        sQLiteStatement.bindString(4, dBDownloadFile.getFileName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long updateKeyAfterInsert(DBDownloadFile dBDownloadFile, long j) {
        return dBDownloadFile.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public Long getKey(DBDownloadFile dBDownloadFile) {
        return dBDownloadFile.getId();
    }
}