package com.example.is.view;

import com.example.is.bean.jsonbean.GroupSilenceWhiteUserJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IChatSilenceWhiteView extends IBaseView {
    void getUserListSuccess(ArrayList<GroupSilenceWhiteUserJsonBean> arrayList);

    void updateUserListSuccess(String str);
}