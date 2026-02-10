package com.example.is.model;

import com.example.is.bean.chat.ChatAddFriend;
import com.example.is.bean.chat.ChatFriend;
import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IChatModel extends IBaseModel {
    void getAddFriendList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<ChatAddFriend> iBaseCallBackWithListResult);

    void getFriendList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<ChatFriend> iBaseCallBackWithListResult);

    void getGroupSilenceWhiteUsers(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> iBaseCallBackWithListResult);

    void getGroupUsers(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> iBaseCallBackWithListResult);

    void initGroup(String str, Map<String, Object> map, IBaseModel.IBaseCallBack iBaseCallBack);

    void initUser(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);

    void updateGroupSilenceWhiteUsers(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);
}