package com.xckj.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xckj.base.Constant.ISSPConstant;
import com.xckj.base.bean.dbbean.DBAccount;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AccountDao extends AbstractDao<DBAccount, String> {
    public static final String TABLENAME = "ACCOUNT";

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Properties {
        public static final Property localHuanxinID = new Property(0, String.class, "huanxinID", true, "LOCALHUANXINID");
        public static final Property userID = new Property(1, String.class, "userID", false, "USERID");
        public static final Property schoolID = new Property(2, String.class, "schoolID", false, "SCHOOLID");
        public static final Property userPassword = new Property(3, String.class, "userPassword", false, "USERPASSWORD");
        public static final Property schoolName = new Property(4, String.class, "schoolName", false, "SCHOOLNAME");
        public static final Property userName = new Property(5, String.class, "userName", false, "USERNAME");
        public static final Property userHead = new Property(6, String.class, "userHead", false, "USERHEAD");
        public static final Property phoneNo = new Property(7, String.class, "phoneNo", false, "PHONENO");
        public static final Property userType = new Property(8, String.class, "userType", false, "USERTYPE");
        public static final Property loginStyle = new Property(9, String.class, ISSPConstant.SP_LOGIN_STYLE, false, "LOGINSTYLE");
        public static final Property ext = new Property(10, String.class, "ext", false, "EXT");
        public static final Property loginInputID = new Property(11, String.class, "loginInputID", false, "LOGININPUTID");
        public static final Property loginInterfaceIP = new Property(12, String.class, ISSPConstant.SP_LOGIN_INTERFACE_IP, false, "LOGININTERFACEIP");
        public static final Property encryptedPassword = new Property(13, String.class, ISSPConstant.SP_ENCRYPTED_PASSWORD, false, "ENCRYPTEDPASSWORD");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public boolean hasKey(DBAccount dBAccount) {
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

    public AccountDao(DaoConfig daoConfig) {
        super(daoConfig);
    }

    public AccountDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
    }

    public static void createTable(Database database, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        database.execSQL("CREATE TABLE " + str + "\"" + TABLENAME + "\" (\"LOCALHUANXINID\" TEXT NOT NULL PRIMARY KEY,\"USERID\" TEXT NOT NULL,\"SCHOOLID\" TEXT NOT NULL,\"USERPASSWORD\" TEXT NOT NULL,\"SCHOOLNAME\" TEXT NOT NULL,\"USERNAME\" TEXT NOT NULL,\"USERHEAD\" TEXT NOT NULL,\"PHONENO\" TEXT,\"USERTYPE\" TEXT NOT NULL,\"LOGINSTYLE\" TEXT NOT NULL,\"EXT\" TEXT,\"LOGININPUTID\" TEXT,\"LOGININTERFACEIP\" TEXT,\"ENCRYPTEDPASSWORD\" TEXT);");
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
    public void bindValues(SQLiteStatement sQLiteStatement, DBAccount dBAccount) {
        sQLiteStatement.clearBindings();
        sQLiteStatement.bindString(1, dBAccount.getLocalHuanxinID());
        sQLiteStatement.bindString(2, dBAccount.getUserID());
        sQLiteStatement.bindString(3, dBAccount.getSchoolID());
        sQLiteStatement.bindString(4, dBAccount.getUserPassword());
        sQLiteStatement.bindString(5, dBAccount.getSchoolName());
        sQLiteStatement.bindString(6, dBAccount.getUserName());
        sQLiteStatement.bindString(7, dBAccount.getUserHead());
        String phoneNo = dBAccount.getPhoneNo();
        if (phoneNo != null) {
            sQLiteStatement.bindString(8, phoneNo);
        }
        sQLiteStatement.bindString(9, dBAccount.getUserType());
        sQLiteStatement.bindString(10, dBAccount.getLoginStyle());
        String ext = dBAccount.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(11, ext);
        }
        String loginInputID = dBAccount.getLoginInputID();
        if (loginInputID != null) {
            sQLiteStatement.bindString(12, loginInputID);
        }
        String loginInterfaceIP = dBAccount.getLoginInterfaceIP();
        if (loginInterfaceIP != null) {
            sQLiteStatement.bindString(13, loginInterfaceIP);
        }
        String encryptedPassword = dBAccount.getEncryptedPassword();
        if (encryptedPassword != null) {
            sQLiteStatement.bindString(14, encryptedPassword);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public void bindValues(DatabaseStatement databaseStatement, DBAccount dBAccount) {
        databaseStatement.clearBindings();
        databaseStatement.bindString(1, dBAccount.getLocalHuanxinID());
        databaseStatement.bindString(2, dBAccount.getUserID());
        databaseStatement.bindString(3, dBAccount.getSchoolID());
        databaseStatement.bindString(4, dBAccount.getUserPassword());
        databaseStatement.bindString(5, dBAccount.getSchoolName());
        databaseStatement.bindString(6, dBAccount.getUserName());
        databaseStatement.bindString(7, dBAccount.getUserHead());
        String phoneNo = dBAccount.getPhoneNo();
        if (phoneNo != null) {
            databaseStatement.bindString(8, phoneNo);
        }
        databaseStatement.bindString(9, dBAccount.getUserType());
        databaseStatement.bindString(10, dBAccount.getLoginStyle());
        String ext = dBAccount.getExt();
        if (ext != null) {
            databaseStatement.bindString(11, ext);
        }
        String loginInputID = dBAccount.getLoginInputID();
        if (loginInputID != null) {
            databaseStatement.bindString(12, loginInputID);
        }
        String loginInterfaceIP = dBAccount.getLoginInterfaceIP();
        if (loginInterfaceIP != null) {
            databaseStatement.bindString(13, loginInterfaceIP);
        }
        String encryptedPassword = dBAccount.getEncryptedPassword();
        if (encryptedPassword != null) {
            databaseStatement.bindString(14, encryptedPassword);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.AbstractDao
    public DBAccount readEntity(Cursor cursor, int i) {
        int i2 = i + 7;
        int i3 = i + 10;
        return new DBAccount(cursor.getString(i + 0), cursor.getString(i + 1), cursor.getString(i + 2), cursor.getString(i + 3), cursor.getString(i + 4), cursor.getString(i + 5), cursor.getString(i + 6), cursor.isNull(i2) ? null : cursor.getString(i2), cursor.getString(i + 8), cursor.getString(i + 9), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.getString(i + 11), cursor.getString(i + 12), cursor.getString(i + 13));
    }

    @Override // org.greenrobot.greendao.AbstractDao
    public void readEntity(Cursor cursor, DBAccount dBAccount, int i) {
        dBAccount.setLocalHuanxinID(cursor.getString(i + 0));
        dBAccount.setUserID(cursor.getString(i + 1));
        dBAccount.setSchoolID(cursor.getString(i + 2));
        dBAccount.setUserPassword(cursor.getString(i + 3));
        dBAccount.setSchoolName(cursor.getString(i + 4));
        dBAccount.setUserName(cursor.getString(i + 5));
        dBAccount.setUserHead(cursor.getString(i + 6));
        int i2 = i + 7;
        dBAccount.setPhoneNo(cursor.isNull(i2) ? null : cursor.getString(i2));
        dBAccount.setUserType(cursor.getString(i + 8));
        dBAccount.setLoginStyle(cursor.getString(i + 9));
        int i3 = i + 10;
        dBAccount.setExt(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 11;
        dBAccount.setLoginInputID(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 12;
        dBAccount.setLoginInterfaceIP(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 13;
        dBAccount.setEncryptedPassword(cursor.isNull(i6) ? null : cursor.getString(i6));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public String updateKeyAfterInsert(DBAccount dBAccount, long j) {
        return dBAccount.getLocalHuanxinID();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.AbstractDao
    public String getKey(DBAccount dBAccount) {
        if (dBAccount.getLocalHuanxinID() != null) {
            return dBAccount.getLocalHuanxinID();
        }
        return null;
    }
}