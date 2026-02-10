package com.example.is.view;

import com.example.is.bean.jsonbean.PhoneGroupJsonBean;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.example.is.bean.setting.PersonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IPhonePersonView extends IBaseView {
    void finishRefreshing();

    void setPhoneGroup(ArrayList<PhoneGroupJsonBean> arrayList);

    void setPhonePersonList(ArrayList<PersonBean> arrayList);

    void setPhoneSchool(ArrayList<PhoneSchoolJsonBean> arrayList);
}