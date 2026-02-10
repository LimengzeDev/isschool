package com.xckj.base.db;

import android.content.Context;
import com.xckj.base.BaseApplication;
import com.xckj.base.bean.dbbean.DBAccount;
import com.xckj.base.bean.dbbean.DBBlockRoom;
import com.xckj.base.bean.dbbean.DBChatAtUser;
import com.xckj.base.bean.dbbean.DBChatMessage;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBDownloadFile;
import com.xckj.base.bean.dbbean.DBNewSchool;
import com.xckj.base.bean.dbbean.DBRedPacket;
import com.xckj.base.bean.dbbean.DBSchool;
import com.xckj.base.bean.dbbean.DBTemperature;
import com.xckj.base.bean.dbbean.DBUserInfo;
import java.util.ArrayList;
import java.util.List;

public class DBHelper {
    private static volatile DBHelper instance;
    private static Context mContext;
    private AccountDao accountDao;
    private ChatAtUserDao chatAtUserDao;
    private ChatBlockRoomDao chatBlockRoomDao;
    private ChatMsgDao chatMsgDao;
    private DistrictDao districtDao;
    private DownloadFileDao downloadFileDao;
    private NewSchoolDao newSchoolDao;
    private RedPacketDao redPacketDao;
    private SchoolDao schoolDao;
    private TemperatureDao temperatureDao;
    private UserInfoDao userInfoDao;

    private DBHelper() {
    }

    public static DBHelper getInstance(Context context) {
        if (instance == null) {
            synchronized (DBHelper.class) {
                if (instance == null) {
                    instance = new DBHelper();
                    if (mContext == null) {
                        mContext = context.getApplicationContext();
                    }
                    DaoSession daoSession = BaseApplication.getDaoSession(mContext);
                    instance.accountDao = daoSession.getAccountDao();
                    instance.schoolDao = daoSession.getSchoolDao();
                    instance.districtDao = daoSession.getDistrictDao();
                    instance.userInfoDao = daoSession.getUserInfoDao();
                    instance.redPacketDao = daoSession.getRedPacketDao();
                    instance.chatAtUserDao = daoSession.getChatAtUserDao();
                    instance.temperatureDao = daoSession.getTemperatureDao();
                    instance.chatMsgDao = daoSession.getChatMsgDao();
                    instance.newSchoolDao = daoSession.getNewSchoolDao();
                    instance.chatBlockRoomDao = daoSession.getChatBlockRoomDao();
                    instance.downloadFileDao = daoSession.getDownloadFileDao();
                }
            }
        }
        return instance;
    }

    public List<DBUserInfo> getAllUserInfo() {
        return this.userInfoDao.loadAll();
    }

    public void addUserInfo(DBUserInfo dBUserInfo) {
        this.userInfoDao.insertOrReplace(dBUserInfo);
    }

    public void deleteUserInfo(DBUserInfo dBUserInfo) {
        this.userInfoDao.delete(dBUserInfo);
    }

    public void deleteAllUserInfo() {
        this.userInfoDao.deleteAll();
    }

    public void updateUserInfo(DBUserInfo dBUserInfo) {
        this.userInfoDao.update(dBUserInfo);
    }

    public List<DBAccount> getAllAccount() {
        return this.accountDao.loadAll();
    }

    public void addAccount(DBAccount dBAccount) {
        this.accountDao.insertOrReplace(dBAccount);
    }

    public void deleteAccount(DBAccount dBAccount) {
        this.accountDao.delete(dBAccount);
    }

    public void deleteAllAccount() {
        this.accountDao.deleteAll();
    }

    public void updateAccount(DBAccount dBAccount) {
        this.accountDao.update(dBAccount);
    }

    public List<DBSchool> getAllSchool() {
        return this.schoolDao.loadAll();
    }

    public void addSchool(DBSchool dBSchool) {
        this.schoolDao.insertOrReplace(dBSchool);
    }

    public void deleteSchool(DBSchool dBSchool) {
        this.schoolDao.delete(dBSchool);
    }

    public void deleteAllSchool() {
        this.schoolDao.deleteAll();
    }

    public void updateSchool(DBSchool dBSchool) {
        this.schoolDao.update(dBSchool);
    }

    public List<DBNewSchool> getAllNewSchool() {
        return this.newSchoolDao.loadAll();
    }

    public List<DBNewSchool> getNewSchoolByWhere(String str, String... strArr) {
        return this.newSchoolDao.queryRaw(str, strArr);
    }

    public void addNewSchool(DBNewSchool dBNewSchool) {
        this.newSchoolDao.insertOrReplace(dBNewSchool);
    }

    public void deleteNewSchool(DBNewSchool dBNewSchool) {
        this.newSchoolDao.delete(dBNewSchool);
    }

    public void deleteAllNewSchool() {
        this.newSchoolDao.deleteAll();
    }

    public void updateNewSchool(DBNewSchool dBNewSchool) {
        this.newSchoolDao.update(dBNewSchool);
    }

    public List<DBDistrict> getAllDistrict() {
        return this.districtDao.loadAll();
    }

    public void addDistrict(DBDistrict dBDistrict) {
        this.districtDao.insertOrReplace(dBDistrict);
    }

    public void deleteDistrict(DBDistrict dBDistrict) {
        this.districtDao.delete(dBDistrict);
    }

    public void deleteAllDistrict() {
        this.districtDao.deleteAll();
    }

    public void updateDistrict(DBDistrict dBDistrict) {
        this.districtDao.update(dBDistrict);
    }

    public List<DBRedPacket> getAllRedPacket() {
        return this.redPacketDao.loadAll();
    }

    public void addRedPacket(DBRedPacket dBRedPacket) {
        this.redPacketDao.insertOrReplace(dBRedPacket);
    }

    public void deleteRedPacket(DBRedPacket dBRedPacket) {
        this.redPacketDao.delete(dBRedPacket);
    }

    public void deleteAllRedPacket() {
        this.redPacketDao.deleteAll();
    }

    public void updateRedPacket(DBRedPacket dBRedPacket) {
        this.redPacketDao.update(dBRedPacket);
    }

    public List<DBTemperature> getAllTemperature() {
        return this.temperatureDao.loadAll();
    }

    public long addTemperature(DBTemperature dBTemperature) {
        return this.temperatureDao.insertOrReplace(dBTemperature);
    }

    public void deleteTemperatureList(ArrayList<DBTemperature> arrayList) {
        this.temperatureDao.deleteInTx(arrayList);
    }

    public void deleteTemperature(DBTemperature dBTemperature) {
        this.temperatureDao.delete(dBTemperature);
    }

    public void deleteAllTemperature() {
        this.temperatureDao.deleteAll();
    }

    public void updateTemperature(DBTemperature dBTemperature) {
        this.temperatureDao.update(dBTemperature);
    }

    public void updateTemperature(List<DBTemperature> list) {
        this.temperatureDao.updateInTx(list);
    }

    public List<DBChatMessage> getAllChatMsg() {
        return this.chatMsgDao.loadAll();
    }

    public void addChatMsg(DBChatMessage dBChatMessage) {
        this.chatMsgDao.insertOrReplace(dBChatMessage);
    }

    public void deleteChatMsg(DBChatMessage dBChatMessage) {
        this.chatMsgDao.delete(dBChatMessage);
    }

    public void deleteAllChatMsg() {
        this.chatMsgDao.deleteAll();
    }

    public void updateChatMsg(DBChatMessage dBChatMessage) {
        this.chatMsgDao.update(dBChatMessage);
    }

    public List<DBChatAtUser> getAllChatAtUser() {
        return this.chatAtUserDao.loadAll();
    }

    public void addChatAtUser(DBChatAtUser dBChatAtUser) {
        this.chatAtUserDao.insertOrReplace(dBChatAtUser);
    }

    public void deleteChatAtUser(DBChatAtUser dBChatAtUser) {
        this.chatAtUserDao.delete(dBChatAtUser);
    }

    public void deleteAllChatAtUser() {
        this.chatAtUserDao.deleteAll();
    }

    public void updateChatAtUser(DBChatAtUser dBChatAtUser) {
        this.chatAtUserDao.update(dBChatAtUser);
    }

    public List<DBBlockRoom> getAllBlockRoom() {
        return this.chatBlockRoomDao.loadAll();
    }

    public List<DBBlockRoom> getBlockRoomByWhere(String str, String... strArr) {
        return this.chatBlockRoomDao.queryRaw(str, strArr);
    }

    public void addBlockRoom(DBBlockRoom dBBlockRoom) {
        this.chatBlockRoomDao.insertOrReplace(dBBlockRoom);
    }

    public void deleteBlockRoom(DBBlockRoom dBBlockRoom) {
        this.chatBlockRoomDao.delete(dBBlockRoom);
    }

    public void deleteAllBlockRoom() {
        this.chatBlockRoomDao.deleteAll();
    }

    public void updateBlockRoom(DBBlockRoom dBBlockRoom) {
        this.chatBlockRoomDao.update(dBBlockRoom);
    }

    public List<DBDownloadFile> getAllDownloadFile() {
        return this.downloadFileDao.loadAll();
    }

    public void addDownloadFile(DBDownloadFile dBDownloadFile) {
        this.downloadFileDao.insertOrReplace(dBDownloadFile);
    }

    public void deleteDownloadFile(DBDownloadFile dBDownloadFile) {
        this.downloadFileDao.delete(dBDownloadFile);
    }

    public void deleteAllDownloadFile() {
        this.downloadFileDao.deleteAll();
    }
}