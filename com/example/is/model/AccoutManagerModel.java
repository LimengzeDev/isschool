package com.example.is.model;

import android.app.Activity;
import com.example.is.service.ServiceHolder;
import com.hyphenate.chat.EMClient;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBAccount;
import com.xckj.base.db.DBHelper;

public class AccoutManagerModel extends LoginNewModel {
    public AccoutManagerModel(Activity activity) {
        super(activity);
    }

    public void logoutAndClearDb(DBAccount dBAccount, IBaseModel.IBaseCallBack iBaseCallBack) {
        if (dBAccount != null) {
            DBHelper.getInstance(this.mContext).deleteAccount(dBAccount);
        }
        String valueOf = String.valueOf(SPUtils.get(this.mContext, "yesvip_userid", ""));
        String valueOf2 = String.valueOf(SPUtils.get(this.mContext, "yesvip_schoolid", ""));
        String valueOf3 = String.valueOf(SPUtils.get(this.mContext, "yesvip_payname", ""));
        String valueOf4 = String.valueOf(SPUtils.get(this.mContext, "yesvip_paytype", ""));
        String valueOf5 = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
        String valueOf6 = String.valueOf(SPUtils.get(this.mContext, "schooldbversion", "0.00000000"));
        long longValue = ((Long) SPUtils.get(this.mContext, "dbVersion_time", 0L)).longValue();
        SPUtils.clear(this.mContext);
        SPUtils.put(this.mContext, "yesvip_userid", valueOf);
        SPUtils.put(this.mContext, "yesvip_schoolid", valueOf2);
        SPUtils.put(this.mContext, "yesvip_payname", valueOf3);
        SPUtils.put(this.mContext, "yesvip_paytype", valueOf4);
        SPUtils.put(this.mContext, "customIP", valueOf5);
        SPUtils.put(this.mContext, "schooldbversion", valueOf6);
        SPUtils.put(this.mContext, "dbVersion_time", Long.valueOf(longValue));
        if (EMClient.getInstance().isConnected()) {
            EMClient.getInstance().logout(true);
        }
        if (ServiceHolder.getInstance().getHxServiceIntent() != null) {
            this.mContext.stopService(ServiceHolder.getInstance().getHxServiceIntent());
            ServiceHolder.getInstance().setHxServiceIntent(null);
        }
        SPUtils.put(this.mContext, "loginFlag", false);
        iBaseCallBack.onSuccess();
    }

    public void clearDb(DBAccount dBAccount) {
        if (dBAccount != null) {
            DBHelper.getInstance(this.mContext).deleteAccount(dBAccount);
        }
    }
}