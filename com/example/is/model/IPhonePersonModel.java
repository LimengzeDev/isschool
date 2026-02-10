package com.example.is.model;

import com.example.is.bean.jsonbean.PhoneGroupJsonBean;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.example.is.bean.setting.PersonBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IPhonePersonModel extends IBaseModel {
    void getPhoneGroupList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<PhoneGroupJsonBean> iBaseCallBackWithListResult);

    void getPhoneList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<PersonBean> iBaseCallBackWithListResult);

    void getPhoneSchoolList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<PhoneSchoolJsonBean> iBaseCallBackWithListResult);
}