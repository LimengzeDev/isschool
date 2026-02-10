package com.example.is.model;

import com.alipay.sdk.util.i;
import com.example.is.bean.jsonbean.PhoneGroupJsonBean;
import com.example.is.bean.jsonbean.PhoneGroupListJsonBean;
import com.example.is.bean.jsonbean.PhoneListJsonBean;
import com.example.is.bean.jsonbean.PhonePersonJsonBean;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.example.is.bean.setting.PersonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.pinyin.PinYinKit;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class PhonePersonModel implements IPhonePersonModel {
    @Override // com.example.is.model.IPhonePersonModel
    public void getPhoneSchoolList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<PhoneSchoolJsonBean> iBaseCallBackWithListResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userID", String.valueOf(map.get("userID")));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PhonePersonModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.PhonePersonModel$1$1] */
            public void onSuccess(String str2) {
                if (str2 != null && !str2.equals("")) {
                    iBaseCallBackWithListResult.onSuccess((ArrayList) new Gson().fromJson(str2, new TypeToken<List<PhoneSchoolJsonBean>>() { // from class: com.example.is.model.PhonePersonModel.1.1
                    }.getType()));
                    return;
                }
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IPhonePersonModel
    public void getPhoneGroupList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<PhoneGroupJsonBean> iBaseCallBackWithListResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userID", String.valueOf(map.get("userID")));
        if (!IsStringUtil.isEmpty(String.valueOf(map.get("select_slid")))) {
            hashMap.put("select_slid", String.valueOf(map.get("select_slid")));
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PhonePersonModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (str2 != null && !str2.equals("")) {
                    PhoneGroupListJsonBean phoneGroupListJsonBean = (PhoneGroupListJsonBean) new Gson().fromJson(str2, PhoneGroupListJsonBean.class);
                    if (phoneGroupListJsonBean == null || phoneGroupListJsonBean.getList() == null || phoneGroupListJsonBean.getList().size() == 0) {
                        iBaseCallBackWithListResult.onFail();
                        return;
                    } else {
                        iBaseCallBackWithListResult.onSuccess(phoneGroupListJsonBean.getList());
                        return;
                    }
                }
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IPhonePersonModel
    public void getPhoneList(String str, final Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<PersonBean> iBaseCallBackWithListResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userID", String.valueOf(map.get("userID")));
        hashMap.put("subject", String.valueOf(map.get("subject")));
        if (map.get("select_slid") != null && !"".equals(map.get("select_slid"))) {
            hashMap.put("select_slid", String.valueOf(map.get("select_slid")));
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PhonePersonModel.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (str2 != null && !str2.equals("")) {
                    PhoneListJsonBean phoneListJsonBean = (PhoneListJsonBean) new Gson().fromJson(str2, PhoneListJsonBean.class);
                    if (phoneListJsonBean == null || phoneListJsonBean.getList() == null) {
                        iBaseCallBackWithListResult.onFail();
                        return;
                    }
                    int notShowNumberApp = phoneListJsonBean.getNotShowNumberApp();
                    ArrayList arrayList = new ArrayList();
                    Iterator<PhonePersonJsonBean> it = phoneListJsonBean.getList().iterator();
                    while (it.hasNext()) {
                        PhonePersonJsonBean next = it.next();
                        PersonBean personBean = new PersonBean();
                        personBean.setNotShowNumberApp(notShowNumberApp);
                        personBean.setShowNumber(0);
                        personBean.setId(next.getT_No());
                        personBean.setName(next.getT_Name());
                        personBean.setPhone1(next.getT_Mobil1());
                        personBean.setPhone2(next.getT_Mobil2());
                        personBean.setShortPhone(next.getT_ShortMobil());
                        personBean.setPhoto(next.getT_Photo());
                        personBean.setFriend(next.isFriend());
                        if (IsStringUtil.isEmpty(next.getSl_id())) {
                            personBean.setSchoolId(String.valueOf(map.get("sl_id")));
                        } else {
                            personBean.setSchoolId(next.getSl_id());
                        }
                        String[] split = next.getIdentityName().split(i.b);
                        if (split.length == 0) {
                            personBean.setIconList(new ArrayList<>());
                        } else {
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            Collections.addAll(arrayList2, split);
                            personBean.setIconList(arrayList2);
                        }
                        try {
                            String upperCase = PinYinKit.getPingYin(next.getT_Name()).substring(0, 1).toUpperCase();
                            if (upperCase.matches("[A-Z]")) {
                                personBean.setSortLetters(upperCase.toUpperCase());
                            } else {
                                personBean.setSortLetters("#");
                            }
                            personBean.initSearchArray();
                        } catch (BadHanyuPinyinOutputFormatCombination e) {
                            e.printStackTrace();
                        }
                        if (IsStringUtil.isEmpty(personBean.getSortLetters())) {
                            personBean.setSortLetters("#");
                        }
                        arrayList.add(personBean);
                    }
                    iBaseCallBackWithListResult.onSuccess(arrayList);
                    return;
                }
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }
}