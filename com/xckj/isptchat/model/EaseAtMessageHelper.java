package com.xckj.isptchat.model;

import android.content.Context;
import android.util.Log;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.BaseApplication;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.bean.dbbean.DBChatAtUser;
import com.xckj.base.db.ChatAtUserDao;
import com.xckj.base.db.DBHelper;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONArray;

public class EaseAtMessageHelper {
    private static EaseAtMessageHelper instance;
    private Map<String, Integer> atMeGroupList;
    private Context mContext;
    private List<String> toAtUserList = new ArrayList();

    public boolean isAtMeMsg(EMMessage eMMessage) {
        return false;
    }

    public static synchronized EaseAtMessageHelper get(Context context) {
        EaseAtMessageHelper easeAtMessageHelper;
        synchronized (EaseAtMessageHelper.class) {
            if (instance == null) {
                instance = new EaseAtMessageHelper(context);
            }
            easeAtMessageHelper = instance;
        }
        return easeAtMessageHelper;
    }

    private EaseAtMessageHelper(Context context) {
        this.atMeGroupList = null;
        this.mContext = context;
        this.atMeGroupList = new HashMap();
    }

    public void addAtUser(String str) {
        synchronized (this.toAtUserList) {
            if (!this.toAtUserList.contains(str)) {
                this.toAtUserList.add(str);
            }
        }
    }

    public boolean containsAtUsername(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return false;
        }
        synchronized (this.toAtUserList) {
            for (String str2 : this.toAtUserList) {
                if (str.contains(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public boolean containsAtAll(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("@");
        sb.append(EaseUI.getInstance().getContext().getString(R.string.all_members));
        return str.contains(sb.toString());
    }

    public List<String> getAtMessageUsernames(String str) {
        ArrayList arrayList = null;
        if (IsStringUtil.isEmpty(str)) {
            return null;
        }
        synchronized (this.toAtUserList) {
            for (String str2 : this.toAtUserList) {
                if (str.contains(str2)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public void parseMessages(List<EMMessage> list) {
        EMMessage[] eMMessageArr;
        int size = this.atMeGroupList.size();
        for (EMMessage eMMessage : (EMMessage[]) list.toArray(new EMMessage[list.size()])) {
            if (eMMessage.getChatType() == EMMessage.ChatType.GroupChat) {
                String to = eMMessage.getTo();
                try {
                    String[] split = eMMessage.getStringAttribute(EaseConstant.IS_AT_USER_LIST).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    int length = split.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (EMClient.getInstance().getCurrentUser().toUpperCase().equals(split[i].toUpperCase())) {
                            if (!this.atMeGroupList.containsKey(to)) {
                                this.atMeGroupList.put(to, 1);
                                break;
                            }
                            Map<String, Integer> map = this.atMeGroupList;
                            if (map != null && map.containsKey(to)) {
                                this.atMeGroupList.put(to, Integer.valueOf(this.atMeGroupList.get(to).intValue() + 1));
                            }
                        }
                        i++;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (this.atMeGroupList.size() != size) {
                    BaseApplication.getDaoSession(this.mContext).getChatAtUserDao().deleteInTx(BaseApplication.getDaoSession(this.mContext).queryBuilder(DBChatAtUser.class).where(ChatAtUserDao.Properties.userid.eq(EMClient.getInstance().getCurrentUser().toUpperCase()), new WhereCondition[0]).orderAsc(ChatAtUserDao.Properties.id).list());
                    for (String str : this.atMeGroupList.keySet()) {
                        DBChatAtUser dBChatAtUser = new DBChatAtUser(str, EMClient.getInstance().getCurrentUser().toUpperCase());
                        DBHelper.getInstance(this.mContext).addChatAtUser(dBChatAtUser);
                        Log.e("cjqlog", "parseMessages " + BaseApplication.getDaoSession(this.mContext).getChatAtUserDao().insert(dBChatAtUser));
                    }
                }
            }
        }
    }

    public void removeOneAtMeGroup(String str) {
        Map<String, Integer> map = this.atMeGroupList;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        int intValue = this.atMeGroupList.get(str).intValue();
        if (intValue <= 1) {
            this.atMeGroupList.remove(str);
            BaseApplication.getDaoSession(this.mContext).getChatAtUserDao().deleteInTx(BaseApplication.getDaoSession(this.mContext).queryBuilder(DBChatAtUser.class).where(ChatAtUserDao.Properties.userid.eq(EMClient.getInstance().getCurrentUser().toUpperCase()), ChatAtUserDao.Properties.groupid.eq(str)).orderAsc(ChatAtUserDao.Properties.id).list());
            return;
        }
        this.atMeGroupList.put(str, Integer.valueOf(intValue - 1));
    }

    public void removeAtMeGroup(String str) {
        if (this.atMeGroupList.containsKey(str)) {
            this.atMeGroupList.remove(str);
            BaseApplication.getDaoSession(this.mContext).getChatAtUserDao().deleteInTx(BaseApplication.getDaoSession(this.mContext).queryBuilder(DBChatAtUser.class).where(ChatAtUserDao.Properties.userid.eq(EMClient.getInstance().getCurrentUser().toUpperCase()), ChatAtUserDao.Properties.groupid.eq(str)).orderAsc(ChatAtUserDao.Properties.id).list());
        }
    }

    public void removeAllAtMeGroup() {
        this.atMeGroupList.clear();
        BaseApplication.getDaoSession(this.mContext).getChatAtUserDao().deleteInTx(BaseApplication.getDaoSession(this.mContext).queryBuilder(DBChatAtUser.class).where(ChatAtUserDao.Properties.groupid.eq(EMClient.getInstance().getCurrentUser().toUpperCase()), new WhereCondition[0]).orderAsc(ChatAtUserDao.Properties.id).list());
    }

    public void loginAndsetList(String str) {
        List<DBChatAtUser> list = BaseApplication.getDaoSession(this.mContext).queryBuilder(DBChatAtUser.class).where(ChatAtUserDao.Properties.userid.eq(str), new WhereCondition[0]).orderAsc(ChatAtUserDao.Properties.id).list();
        this.atMeGroupList = new HashMap();
        if (list == null || list.size() <= 0) {
            return;
        }
        for (DBChatAtUser dBChatAtUser : list) {
            this.atMeGroupList.put(dBChatAtUser.getGroupid(), 1);
        }
    }

    public boolean hasAtMeMsg(String str) {
        Map<String, Integer> map = this.atMeGroupList;
        return map != null && map.containsKey(str) && this.atMeGroupList.get(str).intValue() > 0;
    }

    public boolean hasAtMeMsg() {
        Map<String, Integer> map = this.atMeGroupList;
        return map != null && map.size() > 0;
    }

    public JSONArray atListToJsonArray(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i));
        }
        return jSONArray;
    }

    public void cleanToAtUserList() {
        synchronized (this.toAtUserList) {
            this.toAtUserList.clear();
        }
    }
}