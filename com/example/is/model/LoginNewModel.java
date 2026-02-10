package com.example.is.model;

import android.app.Activity;
import android.util.Log;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.activities.login.LoadActivity;
import com.example.is.bean.jsonbean.LoginConfigJsonBean;
import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.jsonbean.PhotoPathJsonBean;
import com.example.is.bean.jsonbean.SmsGetJsonBean;
import com.example.is.bean.jsonbean.SmsRequestJsonBean;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.model.ILoginNewModel;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.hyphenate.chat.EMClient;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.AESCodingUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBAccount;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import com.xckj.base.db.DBHelper;
import com.xckj.base.db.DistrictDao;
import com.xckj.base.db.SchoolDao;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.RequestConfig;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.utils.EasePushUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.WhereCondition;

public class LoginNewModel implements ILoginNewModel {
    private static final int FLAG_ENCRYPT_MD5 = 1;
    private static final int FLAG_ENCRYPT_NULL = 0;
    private static final String REQUEST_IP_BASE = "http://app.ispt.com.cn:8084/isschool";
    private static final String URL_GET_SMS_CODE = "/data/login/sms/commons/sendBindUserSmsCodeApp.json";
    private static final String URL_IMAGE_UPLOAD = "http://pic.ispt.com.cn/isschool/data/phone/uploadPhoto.save";
    private static final String URL_LOGIN_CONFIG = "/data/phone/getInfoByTokenNew.json";
    private static final String URL_LOGIN_FLAG = "/data/phone/phoneLoginNew.json";
    private static final String URL_LOGIN_FLAG_SMS = "/data/phone/phoneLoginByCheckCode.json";
    protected Activity mContext;

    public LoginNewModel() {
    }

    public LoginNewModel(Activity activity) {
        this.mContext = activity;
    }

    @Override // com.example.is.model.ILoginNewModel
    public void sendToGetLoginFlag(InputLoginInfoBean inputLoginInfoBean, final ILoginNewModel.ILoginGetFlagCallBack iLoginGetFlagCallBack) {
        if (inputLoginInfoBean == null) {
            iLoginGetFlagCallBack.onFail(2131820918);
            return;
        }
        HashMap hashMap = new HashMap();
        if (!IsStringUtil.isEmpty(inputLoginInfoBean.getLoginInputID())) {
            hashMap.put("userID", inputLoginInfoBean.getLoginInputID());
        }
        if (!IsStringUtil.isEmpty(inputLoginInfoBean.getSchoolId())) {
            hashMap.put("slId", inputLoginInfoBean.getSchoolId());
        }
        if (!IsStringUtil.isEmpty(inputLoginInfoBean.getPassword())) {
            hashMap.put("encryptFlag", String.valueOf(1));
            hashMap.put("pwd", MDCodingUtil.md5Coding(inputLoginInfoBean.getPassword()));
        }
        hashMap.put("appname", "isapp");
        ISHttpUtils.post("http://app.ispt.com.cn:8084/isschool/data/phone/phoneLoginNew.json", null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                LoginGetFlagJsonBean loginGetFlagJsonBean = (LoginGetFlagJsonBean) new Gson().fromJson(str, LoginGetFlagJsonBean.class);
                if (loginGetFlagJsonBean == null || (!"0".equals(loginGetFlagJsonBean.getFlag()) && (loginGetFlagJsonBean.getResult() == null || loginGetFlagJsonBean.getResult().size() == 0))) {
                    iLoginGetFlagCallBack.onFail(2131820918);
                } else {
                    iLoginGetFlagCallBack.onSuccess(loginGetFlagJsonBean);
                }
            }

            public void onFail(String str, String str2) {
                iLoginGetFlagCallBack.onFail(str);
            }

            public void onFail(int i, String str) {
                iLoginGetFlagCallBack.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.ILoginNewModel
    public void sendToGetLoginFlagBySms(InputLoginInfoBean inputLoginInfoBean, final ILoginNewModel.ILoginGetFlagCallBack iLoginGetFlagCallBack) {
        if (inputLoginInfoBean == null) {
            iLoginGetFlagCallBack.onFail(2131820918);
            return;
        }
        String str = "http://app.ispt.com.cn:8084/isschool";
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
            if (!"http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                str = valueOf;
            }
        }
        String str2 = str + URL_LOGIN_FLAG_SMS;
        HashMap hashMap = new HashMap();
        if (!IsStringUtil.isEmpty(inputLoginInfoBean.getLoginInputID())) {
            hashMap.put("tel", inputLoginInfoBean.getLoginInputID());
        }
        if (!IsStringUtil.isEmpty(inputLoginInfoBean.getSmsCode())) {
            hashMap.put("checkCode", inputLoginInfoBean.getSmsCode());
        }
        hashMap.put(JThirdPlatFormInterface.KEY_TOKEN, inputLoginInfoBean.getSmsLoginToken());
        hashMap.put("appname", "isapp");
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                LoginGetFlagJsonBean loginGetFlagJsonBean = (LoginGetFlagJsonBean) new Gson().fromJson(str3, LoginGetFlagJsonBean.class);
                if (loginGetFlagJsonBean == null || (!"0".equals(loginGetFlagJsonBean.getFlag()) && (loginGetFlagJsonBean.getResult() == null || loginGetFlagJsonBean.getResult().size() == 0))) {
                    iLoginGetFlagCallBack.onFail(2131820918);
                    return;
                }
                if (loginGetFlagJsonBean.getResult() != null && loginGetFlagJsonBean.getResult().size() > 0) {
                    Iterator<LoginGetFlagJsonBean.LoginUserInfoBean> it = loginGetFlagJsonBean.getResult().iterator();
                    while (it.hasNext()) {
                        LoginGetFlagJsonBean.LoginUserInfoBean next = it.next();
                        try {
                            next.setMixPassword(AESCodingUtils.aES128Decrypt_UrlSafe(next.getMixPassword(), "1qazxsw23edczxcv"));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                iLoginGetFlagCallBack.onSuccess(loginGetFlagJsonBean);
            }

            public void onFail(String str3, String str4) {
                iLoginGetFlagCallBack.onFail(str3);
            }

            public void onFail(int i, String str3) {
                iLoginGetFlagCallBack.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.ILoginNewModel
    public void sendToGetConfig(InputLoginInfoBean inputLoginInfoBean, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        String token = inputLoginInfoBean.getToken();
        String language = inputLoginInfoBean.getLanguage();
        String schoolId = inputLoginInfoBean.getSchoolId();
        String userId = inputLoginInfoBean.getUserId();
        String smsCode = inputLoginInfoBean.getSmsCode();
        String smsVerifyToken = inputLoginInfoBean.getSmsVerifyToken();
        String aPPVersion = inputLoginInfoBean.getAPPVersion();
        String loginInterfaceIP = inputLoginInfoBean.getLoginInterfaceIP();
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
            if (!IsStringUtil.isEmpty(valueOf) && !"http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                if ((valueOf.endsWith("/isschool") && loginInterfaceIP.endsWith("/isschool")) || (valueOf.endsWith("/isedu") && loginInterfaceIP.endsWith("/isedu"))) {
                    loginInterfaceIP = valueOf;
                } else if (loginInterfaceIP.endsWith("/isschool")) {
                    loginInterfaceIP = valueOf.replace("/isedu", "/isschool");
                } else if (loginInterfaceIP.endsWith("/isedu")) {
                    loginInterfaceIP = valueOf.replace("/isschool", "/isedu");
                }
            }
        }
        if (IsStringUtil.isEmpty(loginInterfaceIP)) {
            iBaseCallBackWithMapResult.onFail();
            return;
        }
        final String str = loginInterfaceIP + URL_LOGIN_CONFIG;
        final HashMap hashMap = new HashMap();
        RequestConfig requestConfig = new RequestConfig();
        if (!IsStringUtil.isEmpty("isapp")) {
            hashMap.put("appname", "isapp");
        }
        if (!IsStringUtil.isEmpty(token)) {
            hashMap.put(JThirdPlatFormInterface.KEY_TOKEN, token);
        }
        if (!IsStringUtil.isEmpty(language)) {
            hashMap.put("language", language);
        }
        if (!IsStringUtil.isEmpty(schoolId)) {
            hashMap.put("sl_id", schoolId);
        }
        if (!IsStringUtil.isEmpty(userId)) {
            hashMap.put("userID", userId);
        }
        if (!IsStringUtil.isEmpty(smsVerifyToken)) {
            hashMap.put("loginSmsToken", smsVerifyToken);
        }
        if (!IsStringUtil.isEmpty(smsCode)) {
            hashMap.put("loginSmsCode", smsCode);
        }
        if (!IsStringUtil.isEmpty(aPPVersion)) {
            hashMap.put("version", aPPVersion);
        }
        if (ISConstant.DEBUG_MODE) {
            requestConfig.setConnectTimeout(10000);
            requestConfig.setReadTimeout(10000);
        } else {
            requestConfig.setConnectTimeout(30000);
            requestConfig.setReadTimeout(30000);
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                Log.e("cjqlog", "onSuccess " + str + hashMap);
                iBaseCallBackWithMapResult.onSuccess((Map) new Gson().fromJson(str2, new HashMap().getClass()));
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResult.onFail();
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.ILoginNewModel
    public void requestSmsCode(String str, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        String str2;
        String str3 = "http://app.ispt.com.cn:8084/isschool";
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
            if (!"http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                str3 = valueOf;
            }
        }
        String str4 = str3 + URL_GET_SMS_CODE;
        HashMap hashMap = new HashMap();
        RequestConfig requestConfig = new RequestConfig();
        UUID randomUUID = UUID.randomUUID();
        SmsRequestJsonBean smsRequestJsonBean = new SmsRequestJsonBean();
        smsRequestJsonBean.setTocken(randomUUID.toString());
        smsRequestJsonBean.setTel(str);
        try {
            str2 = AESCodingUtils.encryptToAES128_UrlSafe(new Gson().toJson(smsRequestJsonBean), "1qazxsw23edczxcv");
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        hashMap.put("param", str2);
        hashMap.put("appname", "isapp");
        requestConfig.setConnectTimeout(10000);
        requestConfig.setReadTimeout(10000);
        ISHttpUtils.post(str4, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str5) {
                SmsGetJsonBean smsGetJsonBean = (SmsGetJsonBean) new Gson().fromJson(str5, SmsGetJsonBean.class);
                if (smsGetJsonBean == null) {
                    iBaseCallBackWithStringResultAndToastMsg.onFail(2131821106);
                } else if (smsGetJsonBean.getCode() != 0) {
                    iBaseCallBackWithStringResultAndToastMsg.onFail(smsGetJsonBean.getMsg());
                } else {
                    iBaseCallBackWithStringResultAndToastMsg.onSuccess(smsGetJsonBean.getToken());
                }
            }

            public void onFail(String str5, String str6) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(str5);
            }

            public void onFail(int i, String str5) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(i);
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.ILoginNewModel
    public List<UserSelectInfoJsonBean> parseUserSelectList(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(new UserSelectInfoJsonBean(arrayList.get(i)));
            }
        }
        return arrayList2;
    }

    @Override // com.example.is.model.ILoginNewModel
    public List<DBSchool> parseSchoolSelectByArea(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                UserSelectInfoJsonBean userSelectInfoJsonBean = new UserSelectInfoJsonBean(arrayList.get(i));
                if (!IsStringUtil.isEmpty(userSelectInfoJsonBean.getSchoolId()) && !arrayList2.contains(userSelectInfoJsonBean.getSchoolId())) {
                    arrayList2.add(userSelectInfoJsonBean.getSchoolId());
                    arrayList3.add(new DBSchool("", userSelectInfoJsonBean.getSchoolName(), "", userSelectInfoJsonBean.getSchoolId()));
                }
            }
        }
        return arrayList3;
    }

    @Override // com.example.is.model.ILoginNewModel
    public List<String> parseSchoolSelect(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                UserSelectInfoJsonBean userSelectInfoJsonBean = new UserSelectInfoJsonBean(arrayList.get(i));
                if (userSelectInfoJsonBean.getSchoolId() != null && !arrayList2.contains(userSelectInfoJsonBean.getSchoolId())) {
                    arrayList2.add(userSelectInfoJsonBean.getSchoolId());
                }
            }
        }
        return arrayList2;
    }

    @Override // com.example.is.model.ILoginNewModel
    public List<DBDistrict> parseProvinceList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list2 = ISApplication.getDaoSession(this.mContext).queryBuilder(DBSchool.class).where(SchoolDao.Properties.sl_id.in(list), new WhereCondition[0]).distinct().list();
        if (list2 != null) {
            for (int i = 0; i < list2.size(); i++) {
                String cs_district = ((DBSchool) list2.get(i)).getCs_district();
                int i2 = 0;
                while (true) {
                    if (i2 >= 3) {
                        break;
                    }
                    List list3 = ISApplication.getDaoSession(this.mContext).queryBuilder(DBDistrict.class).where(DistrictDao.Properties.dt_id.eq(cs_district), new WhereCondition[0]).orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
                    if (list3 != null && list3.size() >= 1) {
                        if ("0".equals(((DBDistrict) list3.get(0)).getDt_pid()) && !arrayList2.contains(((DBDistrict) list3.get(0)).getDt_id())) {
                            arrayList2.add(((DBDistrict) list3.get(0)).getDt_id());
                            arrayList.add((DBDistrict) list3.get(0));
                            break;
                        }
                        cs_district = ((DBDistrict) list3.get(0)).getDt_pid();
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    private String queryProvinceIdBySchoolId(String str) {
        List list = ISApplication.getDaoSession(this.mContext).queryBuilder(DBSchool.class).where(SchoolDao.Properties.sl_id.eq(str), new WhereCondition[0]).list();
        if (list != null && list.size() >= 1) {
            String cs_district = ((DBSchool) list.get(0)).getCs_district();
            for (int i = 0; i < 3; i++) {
                List list2 = ISApplication.getDaoSession(this.mContext).queryBuilder(DBDistrict.class).where(DistrictDao.Properties.dt_id.eq(cs_district), new WhereCondition[0]).orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
                if (list2 != null && list2.size() >= 1) {
                    if ("0".equals(((DBDistrict) list2.get(0)).getDt_pid())) {
                        return ((DBDistrict) list2.get(0)).getDt_id();
                    }
                    cs_district = ((DBDistrict) list2.get(0)).getDt_pid();
                }
            }
        }
        return null;
    }

    @Override // com.example.is.model.ILoginNewModel
    public void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map, IBaseModel.IBaseCallBack iBaseCallBack) {
        int i;
        requestWallowTime();
        SPUtils.put(this.mContext, "schoolID", inputLoginInfoBean.getSchoolId());
        SPUtils.put(this.mContext, "userID", inputLoginInfoBean.getUserId());
        SPUtils.put(this.mContext, "userPassword", inputLoginInfoBean.getPassword());
        SPUtils.put(this.mContext, JThirdPlatFormInterface.KEY_TOKEN, inputLoginInfoBean.getToken());
        SPUtils.put(this.mContext, "loginInputId", inputLoginInfoBean.getLoginInputID());
        SPUtils.put(this.mContext, "encryptedPassword", inputLoginInfoBean.getEncryptedPassword());
        LoginConfigJsonBean loginConfigJsonBean = (LoginConfigJsonBean) new Gson().fromJson(new GsonBuilder().enableComplexMapKeySerialization().create().toJson(map), LoginConfigJsonBean.class);
        SPUtils.put(this.mContext, "schoolName", loginConfigJsonBean.getSchoolName());
        SPUtils.put(this.mContext, "userName", loginConfigJsonBean.getUserName());
        SPUtils.put(this.mContext, "posname", loginConfigJsonBean.getPosname());
        SPUtils.put(this.mContext, "userType", loginConfigJsonBean.getUserType());
        SPUtils.put(this.mContext, "userRight", loginConfigJsonBean.getRightId());
        SPUtils.put(this.mContext, "navicolor", loginConfigJsonBean.getNaviColor());
        SPUtils.put(this.mContext, "btnColor", loginConfigJsonBean.getBtnColor());
        SPUtils.put(this.mContext, "photo", loginConfigJsonBean.getPhoto());
        SPUtils.put(this.mContext, "chatPhoto", loginConfigJsonBean.getChatPhoto());
        SPUtils.put(this.mContext, "chatType", loginConfigJsonBean.getChatType());
        SPUtils.put(this.mContext, "ChatAd", loginConfigJsonBean.getChatAd());
        SPUtils.put(this.mContext, "chatPayMoney", loginConfigJsonBean.getChatPayMoney());
        SPUtils.put(this.mContext, "ChatAdStatus", loginConfigJsonBean.getChatAdStatus());
        SPUtils.put(this.mContext, "AutoLoginChat", loginConfigJsonBean.getAutoLoginChat());
        if (IsStringUtil.isEmpty(loginConfigJsonBean.getPhone())) {
            SPUtils.put(this.mContext, "phone", "");
        } else {
            SPUtils.put(this.mContext, "phone", loginConfigJsonBean.getPhone());
        }
        saveSchoolIP(loginConfigJsonBean.getEverySchoolIp());
        saveLoginInterfaceIP(inputLoginInfoBean.getLoginInterfaceIP());
        try {
            i = (int) Float.parseFloat(loginConfigJsonBean.getIsVip());
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        SPUtils.put(this.mContext, "vipFlag", Integer.valueOf(i));
        SPUtils.put(this.mContext, "language_state", loginConfigJsonBean.getLanguage());
        SPUtils.put(this.mContext, "loginFlag", true);
        if (loginConfigJsonBean.getAdList() != null && loginConfigJsonBean.getAdList().size() > 0) {
            SPUtils.put(this.mContext, "advertID", Integer.valueOf(loginConfigJsonBean.getAdList().get(0).getAdId()));
            SPUtils.put(this.mContext, "needShowAdvert", Integer.valueOf(loginConfigJsonBean.getAdList().get(0).getNeedShowAdvert()));
            SPUtils.put(this.mContext, "advertShowUrl", loginConfigJsonBean.getAdList().get(0).getAdvertshowUrl());
            SPUtils.put(this.mContext, "repeatAdvert", Integer.valueOf(loginConfigJsonBean.getAdList().get(0).getRepeatAdvert()));
        } else {
            SPUtils.put(this.mContext, "needShowAdvert", 0);
        }
        String homeUrl = loginConfigJsonBean.getHomeUrl();
        if (IsStringUtil.isEmpty(homeUrl)) {
            homeUrl = "";
        }
        SPUtils.put(this.mContext, "homeUrl", homeUrl);
        SPUtils.put(this.mContext, "contactVisibility", Boolean.valueOf(loginConfigJsonBean.getContactVisibility()));
        final LoginResultInfoBean loginResultInfoBean = new LoginResultInfoBean();
        loginResultInfoBean.setSchoolID(inputLoginInfoBean.getSchoolId());
        loginResultInfoBean.setUserID(inputLoginInfoBean.getUserId());
        loginResultInfoBean.setLogininputID(inputLoginInfoBean.getLoginInputID());
        loginResultInfoBean.setPhone(inputLoginInfoBean.getPhone());
        loginResultInfoBean.setPassword(inputLoginInfoBean.getPassword());
        loginResultInfoBean.setEncryptedPassword(inputLoginInfoBean.getEncryptedPassword());
        loginResultInfoBean.setSchoolName(loginConfigJsonBean.getSchoolName());
        loginResultInfoBean.setUserName(loginConfigJsonBean.getUserName());
        loginResultInfoBean.setPosname(loginConfigJsonBean.getPosname());
        loginResultInfoBean.setUserType(loginConfigJsonBean.getUserType());
        loginResultInfoBean.setUserRight(loginConfigJsonBean.getRightId());
        loginResultInfoBean.setIsVip(i);
        if (loginConfigJsonBean.getAdList() != null && loginConfigJsonBean.getAdList().size() > 0) {
            loginResultInfoBean.setAdvertId(loginConfigJsonBean.getAdList().get(0).getAdId());
            loginResultInfoBean.setNeedShowAdvert(loginConfigJsonBean.getAdList().get(0).getNeedShowAdvert());
            loginResultInfoBean.setAdvertshowUrl(loginConfigJsonBean.getAdList().get(0).getAdvertshowUrl());
            loginResultInfoBean.setRepeatAdvert(loginConfigJsonBean.getAdList().get(0).getRepeatAdvert());
        } else {
            loginResultInfoBean.setNeedShowAdvert(0);
        }
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
            if ("http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                loginResultInfoBean.setSchoolIp(loginConfigJsonBean.getEverySchoolIp());
                loginResultInfoBean.setLoginInterfaceIP(inputLoginInfoBean.getLoginInterfaceIP());
            } else {
                loginResultInfoBean.setSchoolIp(valueOf);
                loginResultInfoBean.setLoginInterfaceIP(valueOf);
            }
        } else {
            loginResultInfoBean.setSchoolIp(loginConfigJsonBean.getEverySchoolIp());
            loginResultInfoBean.setLoginInterfaceIP(inputLoginInfoBean.getLoginInterfaceIP());
        }
        String schoolIp = loginResultInfoBean.getSchoolIp();
        if (schoolIp.contains("/isschool")) {
            schoolIp = schoolIp.replaceAll("/isschool", "");
        } else if (schoolIp.contains("/isedu")) {
            schoolIp = schoolIp.replaceAll("/isedu", "");
        }
        loginResultInfoBean.setWebServiceUrl(schoolIp + ISConstant.WEB_SERVER_METHOD);
        if (!IsStringUtil.isEmpty(loginConfigJsonBean.getNaviColor())) {
            loginResultInfoBean.setNavicolor(loginConfigJsonBean.getNaviColor());
        } else {
            loginResultInfoBean.setNavicolor(String.valueOf(SPUtils.get(this.mContext, "navicolor", "")));
        }
        if (!IsStringUtil.isEmpty(loginConfigJsonBean.getBtnColor())) {
            loginResultInfoBean.setBtnColor(loginConfigJsonBean.getBtnColor());
        } else {
            loginResultInfoBean.setBtnColor(String.valueOf(SPUtils.get(this.mContext, "btnColor", "")));
        }
        loginResultInfoBean.setUserImage(loginConfigJsonBean.getPhoto());
        loginResultInfoBean.setGroupId(loginConfigJsonBean.getGroupid());
        if (IsStringUtil.isEmpty(loginConfigJsonBean.getChatPhoto())) {
            loginResultInfoBean.setChatPhoto(loginConfigJsonBean.getPhoto());
        } else {
            loginResultInfoBean.setChatPhoto(loginConfigJsonBean.getChatPhoto());
        }
        loginResultInfoBean.setChatType(loginConfigJsonBean.getChatType());
        loginResultInfoBean.setChatAd(loginConfigJsonBean.getChatAd());
        loginResultInfoBean.setChatAdStatus(loginConfigJsonBean.getChatAdStatus());
        loginResultInfoBean.setAutoLoginChat(loginConfigJsonBean.getAutoLoginChat());
        loginResultInfoBean.setChatPayMoney(loginConfigJsonBean.getChatPayMoney());
        loginResultInfoBean.setWxBindingImg(loginConfigJsonBean.getWxHeadImageUrl());
        loginResultInfoBean.setWxFlag(loginConfigJsonBean.getWxflag());
        loginResultInfoBean.setChatID(inputLoginInfoBean.getSchoolId() + "_" + inputLoginInfoBean.getUserId());
        StringBuilder sb = new StringBuilder();
        sb.append(loginConfigJsonBean.getUserName());
        sb.append(loginConfigJsonBean.getUserType());
        loginResultInfoBean.setChatName(sb.toString());
        loginResultInfoBean.setToken(inputLoginInfoBean.getToken());
        loginResultInfoBean.setLoginFlag(true);
        loginResultInfoBean.setVersionLastTime(((Long) SPUtils.get(this.mContext, "dbVersion_time", 0L)).longValue());
        loginResultInfoBean.setHomeUrl(loginConfigJsonBean.getHomeUrl());
        loginResultInfoBean.setContactVisibility(loginConfigJsonBean.getContactVisibility());
        loginResultInfoBean.setChangeSchoolList(loginConfigJsonBean.getChangeSchoolList());
        ((ISApplication) this.mContext.getApplication()).setLoginInfo(loginResultInfoBean);
        DBAccount dBAccount = new DBAccount();
        dBAccount.setLocalHuanxinID(loginResultInfoBean.getChatID());
        dBAccount.setUserID(loginResultInfoBean.getUserID());
        dBAccount.setSchoolID(loginResultInfoBean.getSchoolID());
        dBAccount.setUserPassword(loginResultInfoBean.getPassword());
        dBAccount.setSchoolName(loginResultInfoBean.getSchoolName());
        dBAccount.setUserName(loginResultInfoBean.getUserName());
        dBAccount.setUserHead(loginResultInfoBean.getUserImage());
        dBAccount.setPhoneNo(loginResultInfoBean.getPhone());
        dBAccount.setUserType(loginResultInfoBean.getUserType());
        dBAccount.setLoginStyle("0");
        dBAccount.setExt(loginResultInfoBean.getToken());
        dBAccount.setLoginInputID(loginResultInfoBean.getLogininputID());
        dBAccount.setLoginInterfaceIP(loginResultInfoBean.getLoginInterfaceIP());
        dBAccount.setEncryptedPassword(loginResultInfoBean.getEncryptedPassword());
        DBHelper.getInstance(this.mContext).addAccount(dBAccount);
        EaseAtMessageHelper.get(this.mContext.getApplicationContext()).loginAndsetList(loginResultInfoBean.getChatID());
        try {
            if (EMClient.getInstance().isConnected()) {
                EMClient.getInstance().logout(true);
            }
            if ("1".equals(loginConfigJsonBean.getAutoLoginChat()) && ("1".equals(loginResultInfoBean.getChatType()) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(loginResultInfoBean.getChatType()) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(loginResultInfoBean.getChatType()) && "教师".equals(loginResultInfoBean.getUserType())))) {
                final HashMap hashMap = new HashMap();
                hashMap.put("nickname", loginResultInfoBean.getUserName() + loginResultInfoBean.getUserType());
                hashMap.put("userid", loginResultInfoBean.getUserID());
                hashMap.put("slid", loginResultInfoBean.getSchoolID());
                ChatOperationUtil.initChat(this.mContext, loginResultInfoBean.getSchoolIp(), hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.model.LoginNewModel.5
                    public void onProgress() {
                    }

                    public void onSuccess() {
                        loginResultInfoBean.setChatUserId(String.valueOf(hashMap.get("huanxinID")));
                        loginResultInfoBean.setChatPassword(String.valueOf(hashMap.get("password")));
                        LoginResultInfoBean loginResultInfoBean2 = loginResultInfoBean;
                        loginResultInfoBean2.setChatName(loginResultInfoBean.getUserName() + loginResultInfoBean.getUserType());
                        EasePushUtils.getToken(LoginNewModel.this.mContext);
                    }

                    public void onFail() {
                        Log.e("cjqlog", "onError ");
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!IsStringUtil.isEmpty(loginResultInfoBean.getSchoolID()) && !IsStringUtil.isEmpty(loginResultInfoBean.getUserID())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("/");
            sb2.append(MDCodingUtil.md5Coding(loginResultInfoBean.getSchoolID() + "_" + loginResultInfoBean.getUserID()));
            sb2.append("/");
            ISConstant.FILE_SAVE_DIR_USER = sb2.toString();
        }
        iBaseCallBack.onSuccess();
    }

    @Override // com.example.is.model.ILoginNewModel
    public void saveSchoolIP(String str) {
        if (ISConstant.DEBUG_MODE) {
            String valueOf = String.valueOf(SPUtils.get(this.mContext, "customIP", ""));
            if ("http://app.ispt.com.cn:8084/isschool".equals(valueOf)) {
                SPUtils.put(this.mContext, "schoolIP", str);
                return;
            } else {
                SPUtils.put(this.mContext, "schoolIP", valueOf);
                return;
            }
        }
        SPUtils.put(this.mContext, "schoolIP", str);
    }

    private void saveLoginInterfaceIP(String str) {
        SPUtils.put(this.mContext, "loginInterfaceIP", str);
    }

    private void uploadImage(final String str, Map<String, String> map, final InputLoginInfoBean inputLoginInfoBean, final Map<String, Object> map2, final IBaseModel.IBaseCallBack iBaseCallBack) {
        final String str2 = map.get("schoolID");
        final String str3 = map.get("userID");
        final String str4 = map.get("imagePath");
        new Thread(new Runnable() { // from class: com.example.is.model.LoginNewModel.6
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new KeyValue("file", new File(str4)));
                arrayList.add(new KeyValue("slid", str2));
                arrayList.add(new KeyValue("userid", str3));
                arrayList.add(new KeyValue("appname", "isapp"));
                ISHttpUtils.upload(str, null, arrayList, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.6.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str5) {
                        String path = ((PhotoPathJsonBean) new Gson().fromJson(str5, PhotoPathJsonBean.class)).getPath();
                        if (path == null || path.equals("")) {
                            LoginNewModel.this.saveLoginInfo(inputLoginInfoBean, map2, iBaseCallBack);
                            return;
                        }
                        map2.put("appphoto", path);
                        LoginNewModel.this.saveLoginInfo(inputLoginInfoBean, map2, iBaseCallBack);
                    }

                    public void onFail(String str5, String str6) {
                        LoginNewModel.this.saveLoginInfo(inputLoginInfoBean, map2, iBaseCallBack);
                    }

                    public void onFail(int i, String str5) {
                        LoginNewModel.this.saveLoginInfo(inputLoginInfoBean, map2, iBaseCallBack);
                    }
                }, new Object[0]);
            }
        }).start();
    }

    private void requestWallowTime() {
        Activity activity = this.mContext;
        if (activity instanceof LoadActivity) {
            return;
        }
        final ISApplication iSApplication = (ISApplication) activity.getApplication();
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        String userID = loginInfo.getUserID();
        String userType = loginInfo.getUserType();
        String schoolIp = loginInfo.getSchoolIp();
        String schoolID = loginInfo.getSchoolID();
        if ("学生".equals(userType)) {
            long longValue = ((Long) SPUtils.get(this.mContext, "residueStartTime", 0L)).longValue();
            long longValue2 = ((Long) SPUtils.get(this.mContext, "residueEndTime", 0L)).longValue();
            String str = schoolIp + ISUrlConstant.GET_WALLOW_TIME__URL_WITH_SCHOOL_IP;
            HashMap hashMap = new HashMap();
            hashMap.put("sl_id", schoolID);
            hashMap.put("userid", userID);
            hashMap.put("begintime", String.valueOf(longValue));
            hashMap.put("endtime", String.valueOf(longValue2));
            ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.LoginNewModel.7
                public void onCancelled() {
                }

                public void onFail(int i, String str2) {
                }

                public void onFail(String str2, String str3) {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                }

                public void onFinish() {
                    SPUtils.put(LoginNewModel.this.mContext, "residueUseTime", 0L);
                    SPUtils.put(LoginNewModel.this.mContext, "residueStartTime", 0L);
                    SPUtils.put(LoginNewModel.this.mContext, "residueEndTime", 0L);
                    if (iSApplication.getTimer() != null) {
                        iSApplication.getTimer().cancel();
                    }
                }
            }, new Object[0]);
        }
    }
}