package com.example.is.view;

import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IChatAtUserView extends IBaseView {
    void getUserListSuccess(ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> arrayList);
}