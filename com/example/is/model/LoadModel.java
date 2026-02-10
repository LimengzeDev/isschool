package com.example.is.model;

import android.app.Activity;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.bean.jsonbean.ServerDbVersionJsonBean;
import com.example.is.service.ServiceHolder;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import com.xckj.base.db.DBHelper;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class LoadModel extends LoginNewModel {
    private double dServerDbVersion = 0.0d;

    public LoadModel(Activity activity) {
        this.mContext = activity;
    }

    public void getServerDbVersion(final IBaseModel.IBaseCallBack iBaseCallBack, final IBaseModel.IBaseCallBack iBaseCallBack2) {
        ISHttpUtils.post(ISUrlConstant.URL_ALL_VERSION, null, null, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoadModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                ServerDbVersionJsonBean serverDbVersionJsonBean = (ServerDbVersionJsonBean) new Gson().fromJson(str, ServerDbVersionJsonBean.class);
                double parseDouble = Double.parseDouble(String.valueOf(SPUtils.get(LoadModel.this.mContext, "schooldbversion", "0.00000000")));
                if (LoadModel.this.isFloathString(serverDbVersionJsonBean.getVersion())) {
                    LoadModel.this.dServerDbVersion = Double.parseDouble(serverDbVersionJsonBean.getVersion());
                }
                List list = ISApplication.getDaoSession(LoadModel.this.mContext).queryBuilder(DBSchool.class).list();
                if (LoadModel.this.dServerDbVersion != parseDouble || list == null || list.size() == 0) {
                    iBaseCallBack.onProgress();
                    LoadModel.this.updateSchoolDb(iBaseCallBack2);
                    return;
                }
                iBaseCallBack.onFail();
            }

            public void onFail(String str, String str2) {
                iBaseCallBack.onFail();
            }

            public void onFail(int i, String str) {
                iBaseCallBack.onFail();
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.model.LoadModel$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 extends CommonHttpCallback<String> {
        final /* synthetic */ IBaseModel.IBaseCallBack val$dbUpdateCallBack;

        public void onCancelled() {
        }

        public void onFinish() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass2(IBaseModel.IBaseCallBack iBaseCallBack) {
            this.val$dbUpdateCallBack = iBaseCallBack;
        }

        public void onSuccess(String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                final JSONArray jSONArray = jSONObject.getJSONArray("District");
                final JSONArray jSONArray2 = jSONObject.getJSONArray("School");
                final JSONArray jSONArray3 = jSONObject.getJSONArray("SchoolEdu");
                new Thread(new Runnable() { // from class: com.example.is.model.LoadModel.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            DBHelper.getInstance(LoadModel.this.mContext).deleteAllDistrict();
                            DBHelper.getInstance(LoadModel.this.mContext).deleteAllSchool();
                            for (int i = 0; i < jSONArray3.length(); i++) {
                                JSONObject jSONObject2 = jSONArray3.getJSONObject(i);
                                DBHelper.getInstance(LoadModel.this.mContext).addSchool(new DBSchool(jSONObject2.getString("cs_district"), jSONObject2.getString("cs_name"), jSONObject2.getString("cs_show"), jSONObject2.getString("sl_id")));
                            }
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                                DBHelper.getInstance(LoadModel.this.mContext).addDistrict(new DBDistrict(jSONObject3.getString("dt_id"), jSONObject3.getString("dt_name"), Long.valueOf(jSONObject3.getLong("dt_order")), jSONObject3.getString("dt_pid")));
                            }
                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                JSONObject jSONObject4 = jSONArray2.getJSONObject(i3);
                                DBHelper.getInstance(LoadModel.this.mContext).addSchool(new DBSchool(jSONObject4.getString("cs_district"), jSONObject4.getString("cs_name"), jSONObject4.getString("cs_show"), jSONObject4.getString("sl_id")));
                            }
                            SPUtils.put(LoadModel.this.mContext, "schooldbversion", String.valueOf(LoadModel.this.dServerDbVersion));
                            LoadModel.this.mContext.runOnUiThread(new Runnable() { // from class: com.example.is.model.LoadModel.2.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass2.this.val$dbUpdateCallBack.onSuccess();
                                }
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            } catch (JSONException e) {
                e.printStackTrace();
                this.val$dbUpdateCallBack.onFail();
            }
        }

        public void onFail(String str, String str2) {
            this.val$dbUpdateCallBack.onFail();
        }

        public void onFail(int i, String str) {
            this.val$dbUpdateCallBack.onFail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSchoolDb(IBaseModel.IBaseCallBack iBaseCallBack) {
        ISHttpUtils.post(ISUrlConstant.URL_ALL_SCHOOL, null, null, new AnonymousClass2(iBaseCallBack), new Object[0]);
    }

    public void logout(IBaseModel.IBaseCallBack iBaseCallBack) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFloathString(String str) {
        if (str == null) {
            return false;
        }
        if (!str.contains(".")) {
            return isNumberString(str);
        }
        String[] split = str.split("\\.");
        return split.length == 2 && isNumberString(split[0]) && isNumberString(split[1]);
    }

    private boolean isNumberString(String str) {
        if (str.length() <= 0) {
            return false;
        }
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            if (!"0123456789".contains(str.substring(i, i2))) {
                return false;
            }
            i = i2;
        }
        return true;
    }
}