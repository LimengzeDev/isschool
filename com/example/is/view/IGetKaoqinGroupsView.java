package com.example.is.view;

import com.example.is.bean.jsonbean.GetKaoqinAllGroupsJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;
import java.util.Map;

public interface IGetKaoqinGroupsView extends IBaseView {
    void checkPhoneIdFailed(String str);

    void getAllGroupSucc(ArrayList<GetKaoqinAllGroupsJsonBean> arrayList);

    void getDataSucc(Map<String, Object> map);

    void getKaoqinGroupData();

    void requestPhoneIdFailed(String str);

    void showUpdatePhoneId(UpdatePhoneIdJsonBean updatePhoneIdJsonBean);

    void updatePhoneIdFailed(String str);
}