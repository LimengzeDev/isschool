package com.xckj.base.db;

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
import java.util.Map;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.AbstractDaoSession;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.DaoConfig;

public class DaoSession extends AbstractDaoSession {
    private final DaoConfig accoundDaoConfig;
    private final AccountDao accountDao;
    private final ChatAtUserDao chatAtUserDao;
    private final DaoConfig chatAtUserDaoConfig;
    private final ChatBlockRoomDao chatBlockRoomDao;
    private final DaoConfig chatBlockRoomDaoConfig;
    private final ChatMsgDao chatMsgDao;
    private final DaoConfig chatMsgDaoConfig;
    private final DistrictDao districtDao;
    private final DaoConfig districtDaoConfig;
    private final DownloadFileDao downloadFileDao;
    private final DaoConfig downloadFileDaoDaoConfig;
    private final NewSchoolDao newSchoolDao;
    private final DaoConfig newSchoolDaoConfig;
    private final RedPacketDao redPacketDao;
    private final DaoConfig redPacketDaoConfig;
    private final SchoolDao schoolDao;
    private final DaoConfig schoolDaoConfig;
    private final TemperatureDao temperatureDao;
    private final DaoConfig temperatureDaoConfig;
    private final UserInfoDao userInfoDao;
    private final DaoConfig userInfoDaoConfig;

    public DaoSession(Database database, IdentityScopeType identityScopeType, Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> map) {
        super(database);
        DaoConfig clone = map.get(AccountDao.class).clone();
        this.accoundDaoConfig = clone;
        clone.initIdentityScope(identityScopeType);
        AccountDao accountDao = new AccountDao(clone, this);
        this.accountDao = accountDao;
        registerDao(DBAccount.class, accountDao);
        DaoConfig clone2 = map.get(SchoolDao.class).clone();
        this.schoolDaoConfig = clone2;
        clone2.initIdentityScope(identityScopeType);
        SchoolDao schoolDao = new SchoolDao(clone2, this);
        this.schoolDao = schoolDao;
        registerDao(DBSchool.class, schoolDao);
        DaoConfig clone3 = map.get(NewSchoolDao.class).clone();
        this.newSchoolDaoConfig = clone3;
        clone3.initIdentityScope(identityScopeType);
        NewSchoolDao newSchoolDao = new NewSchoolDao(clone3, this);
        this.newSchoolDao = newSchoolDao;
        registerDao(DBNewSchool.class, newSchoolDao);
        DaoConfig clone4 = map.get(DistrictDao.class).clone();
        this.districtDaoConfig = clone4;
        clone4.initIdentityScope(identityScopeType);
        DistrictDao districtDao = new DistrictDao(clone4, this);
        this.districtDao = districtDao;
        registerDao(DBDistrict.class, districtDao);
        DaoConfig clone5 = map.get(UserInfoDao.class).clone();
        this.userInfoDaoConfig = clone5;
        clone5.initIdentityScope(identityScopeType);
        UserInfoDao userInfoDao = new UserInfoDao(clone5, this);
        this.userInfoDao = userInfoDao;
        registerDao(DBUserInfo.class, userInfoDao);
        DaoConfig clone6 = map.get(RedPacketDao.class).clone();
        this.redPacketDaoConfig = clone6;
        clone6.initIdentityScope(identityScopeType);
        RedPacketDao redPacketDao = new RedPacketDao(clone6, this);
        this.redPacketDao = redPacketDao;
        registerDao(DBRedPacket.class, redPacketDao);
        DaoConfig clone7 = map.get(ChatAtUserDao.class).clone();
        this.chatAtUserDaoConfig = clone7;
        clone7.initIdentityScope(identityScopeType);
        ChatAtUserDao chatAtUserDao = new ChatAtUserDao(clone7, this);
        this.chatAtUserDao = chatAtUserDao;
        registerDao(DBChatAtUser.class, chatAtUserDao);
        DaoConfig clone8 = map.get(TemperatureDao.class).clone();
        this.temperatureDaoConfig = clone8;
        clone8.initIdentityScope(identityScopeType);
        TemperatureDao temperatureDao = new TemperatureDao(clone8, this);
        this.temperatureDao = temperatureDao;
        registerDao(DBTemperature.class, temperatureDao);
        DaoConfig clone9 = map.get(ChatMsgDao.class).clone();
        this.chatMsgDaoConfig = clone9;
        clone9.initIdentityScope(identityScopeType);
        ChatMsgDao chatMsgDao = new ChatMsgDao(clone9, this);
        this.chatMsgDao = chatMsgDao;
        registerDao(DBChatMessage.class, chatMsgDao);
        DaoConfig clone10 = map.get(ChatBlockRoomDao.class).clone();
        this.chatBlockRoomDaoConfig = clone10;
        clone10.initIdentityScope(identityScopeType);
        ChatBlockRoomDao chatBlockRoomDao = new ChatBlockRoomDao(clone10, this);
        this.chatBlockRoomDao = chatBlockRoomDao;
        registerDao(DBBlockRoom.class, chatBlockRoomDao);
        DaoConfig clone11 = map.get(DownloadFileDao.class).clone();
        this.downloadFileDaoDaoConfig = clone11;
        clone11.initIdentityScope(identityScopeType);
        DownloadFileDao downloadFileDao = new DownloadFileDao(clone11, this);
        this.downloadFileDao = downloadFileDao;
        registerDao(DBDownloadFile.class, downloadFileDao);
    }

    public void clear() {
        this.accoundDaoConfig.getIdentityScope().clear();
        this.schoolDaoConfig.getIdentityScope().clear();
        this.districtDaoConfig.getIdentityScope().clear();
        this.userInfoDaoConfig.getIdentityScope().clear();
        this.redPacketDaoConfig.getIdentityScope().clear();
        this.chatAtUserDaoConfig.getIdentityScope().clear();
        this.temperatureDaoConfig.getIdentityScope().clear();
        this.chatMsgDaoConfig.getIdentityScope().clear();
        this.newSchoolDaoConfig.getIdentityScope().clear();
        this.chatBlockRoomDaoConfig.getIdentityScope().clear();
        this.downloadFileDaoDaoConfig.getIdentityScope().clear();
    }

    public AccountDao getAccountDao() {
        return this.accountDao;
    }

    public SchoolDao getSchoolDao() {
        return this.schoolDao;
    }

    public NewSchoolDao getNewSchoolDao() {
        return this.newSchoolDao;
    }

    public DistrictDao getDistrictDao() {
        return this.districtDao;
    }

    public UserInfoDao getUserInfoDao() {
        return this.userInfoDao;
    }

    public RedPacketDao getRedPacketDao() {
        return this.redPacketDao;
    }

    public ChatAtUserDao getChatAtUserDao() {
        return this.chatAtUserDao;
    }

    public TemperatureDao getTemperatureDao() {
        return this.temperatureDao;
    }

    public ChatMsgDao getChatMsgDao() {
        return this.chatMsgDao;
    }

    public ChatBlockRoomDao getChatBlockRoomDao() {
        return this.chatBlockRoomDao;
    }

    public DownloadFileDao getDownloadFileDao() {
        return this.downloadFileDao;
    }
}