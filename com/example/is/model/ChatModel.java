package com.example.is.model;

import com.alipay.sdk.sys.a;
import com.example.is.bean.chat.ChatAddFriend;
import com.example.is.bean.chat.ChatFriend;
import com.example.is.bean.jsonbean.ChatAddFriendListJsonBean;
import com.example.is.bean.jsonbean.ChatFriendJsonBean;
import com.example.is.bean.jsonbean.ChatFriendListJsonBean;
import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.jsonbean.IniitChatUserJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.pinyin.PinYinKit;
import com.google.gson.Gson;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.RequestConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.xutils.http.RequestParams;

public class ChatModel implements IChatModel {
    @Override // com.example.is.model.IChatModel
    public void initUser(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        RequestParams requestParams = new RequestParams(str);
        requestParams.addBodyParameter("nickname", String.valueOf(map.get("nickname")));
        requestParams.addBodyParameter(a.f, String.valueOf(map.get(a.f)));
        requestParams.addBodyParameter("username", String.valueOf(map.get("username")).toLowerCase());
        requestParams.addBodyParameter("slid", String.valueOf(map.get("slid")));
        requestParams.addBodyParameter("iconPath", String.valueOf(map.get("iconPath")));
        map.put("username", String.valueOf(map.get("username")).toLowerCase());
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChatModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                IniitChatUserJsonBean iniitChatUserJsonBean = (IniitChatUserJsonBean) new Gson().fromJson(str2, IniitChatUserJsonBean.class);
                if (iniitChatUserJsonBean.getSuccess()) {
                    String[] split = iniitChatUserJsonBean.getMessage().split("@ispt@");
                    if (split.length >= 2) {
                        String str3 = split[0];
                        String str4 = split[1];
                        HashMap hashMap = new HashMap();
                        hashMap.put("huanxinID", str3);
                        hashMap.put("password", str4);
                        iBaseCallBackWithMapResult.onSuccess(hashMap);
                        return;
                    }
                    iBaseCallBackWithMapResult.onFail();
                    return;
                }
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResult.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChatModel
    public void initGroup(String str, Map<String, Object> map, final IBaseModel.IBaseCallBack iBaseCallBack) {
        map.put("username", String.valueOf(map.get("username")).toLowerCase());
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setConnectTimeout((int) com.alipay.sdk.data.a.g);
        requestConfig.setReadTimeout((int) com.alipay.sdk.data.a.g);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChatModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (((IniitChatUserJsonBean) new Gson().fromJson(str2, IniitChatUserJsonBean.class)).getSuccess()) {
                    iBaseCallBack.onSuccess();
                } else {
                    iBaseCallBack.onFail();
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBack.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBack.onFail();
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.IChatModel
    public void getGroupUsers(String str, final Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> iBaseCallBackWithListResult) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<ChatGroupDetailsJsonBean>() { // from class: com.example.is.model.ChatModel.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(ChatGroupDetailsJsonBean chatGroupDetailsJsonBean) {
                int count = chatGroupDetailsJsonBean.getCount();
                ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> list = chatGroupDetailsJsonBean.getList();
                String valueOf = String.valueOf(map.get("thisUserChatId"));
                Iterator<ChatGroupDetailsJsonBean.GroupUserJsonBean> it = list.iterator();
                ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean = null;
                while (it.hasNext()) {
                    ChatGroupDetailsJsonBean.GroupUserJsonBean next = it.next();
                    String nickname = next.getNickname();
                    if (nickname.lastIndexOf("(") > -1) {
                        nickname = nickname.substring(0, nickname.lastIndexOf("("));
                    }
                    next.setNickname(nickname);
                    if (!IsStringUtil.isEmpty(valueOf) && valueOf.equals(next.getReguserid())) {
                        groupUserJsonBean = next;
                    }
                }
                if (groupUserJsonBean != null) {
                    list.remove(groupUserJsonBean);
                }
                if (count < list.size()) {
                    iBaseCallBackWithListResult.onFail();
                } else {
                    iBaseCallBackWithListResult.onSuccess(list);
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChatModel
    public void getGroupSilenceWhiteUsers(String str, final Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> iBaseCallBackWithListResult) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<ChatGroupDetailsJsonBean>() { // from class: com.example.is.model.ChatModel.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(ChatGroupDetailsJsonBean chatGroupDetailsJsonBean) {
                int count = chatGroupDetailsJsonBean.getCount();
                ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> list = chatGroupDetailsJsonBean.getList();
                String.valueOf(map.get("thisUserChatId"));
                Iterator<ChatGroupDetailsJsonBean.GroupUserJsonBean> it = list.iterator();
                while (it.hasNext()) {
                    ChatGroupDetailsJsonBean.GroupUserJsonBean next = it.next();
                    String nickname = next.getNickname();
                    if (nickname.lastIndexOf("(") > -1) {
                        nickname = nickname.substring(0, nickname.lastIndexOf("("));
                    }
                    next.setNickname(nickname);
                }
                if (count < list.size()) {
                    iBaseCallBackWithListResult.onFail();
                } else {
                    iBaseCallBackWithListResult.onSuccess(list);
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChatModel
    public void updateGroupSilenceWhiteUsers(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<FlagJsonBean>() { // from class: com.example.is.model.ChatModel.5
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(FlagJsonBean flagJsonBean) {
                if (flagJsonBean == null) {
                    iBaseCallBackWithStringResultAndToastMsg.onFail(2131820918);
                } else if (flagJsonBean.isFlag()) {
                    iBaseCallBackWithStringResultAndToastMsg.onSuccess(flagJsonBean.getMsg());
                } else {
                    iBaseCallBackWithStringResultAndToastMsg.onFail(flagJsonBean.getMsg());
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChatModel
    public void getFriendList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<ChatFriend> iBaseCallBackWithListResult) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChatModel.6
            public void onCancelled() {
            }

            public void onFail(int i, String str2) {
            }

            public void onFail(String str2, String str3) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                ChatFriendListJsonBean chatFriendListJsonBean = (ChatFriendListJsonBean) new Gson().fromJson(str2, ChatFriendListJsonBean.class);
                if (chatFriendListJsonBean == null || chatFriendListJsonBean.getList() == null) {
                    iBaseCallBackWithListResult.onFail();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<ChatFriendJsonBean> it = chatFriendListJsonBean.getList().iterator();
                while (it.hasNext()) {
                    ChatFriendJsonBean next = it.next();
                    ChatFriend chatFriend = new ChatFriend();
                    chatFriend.setHuanxinID(String.valueOf(next.getFriendid()));
                    chatFriend.setSchoolName(String.valueOf(next.getSchoolname()));
                    chatFriend.setUserImg(String.valueOf(next.getPhoto()));
                    chatFriend.setUserName(String.valueOf(next.getName() + next.getType()));
                    chatFriend.setUserPhone(String.valueOf(next.getTel()));
                    try {
                        String pingYin = PinYinKit.getPingYin(next.getName());
                        String upperCase = pingYin.substring(0, 1).toUpperCase();
                        chatFriend.setPinyin(pingYin);
                        if (upperCase.matches("[A-Z]")) {
                            chatFriend.setInitialLetter(upperCase.toUpperCase());
                        } else {
                            chatFriend.setInitialLetter("#");
                        }
                    } catch (BadHanyuPinyinOutputFormatCombination e) {
                        e.printStackTrace();
                    }
                    if (IsStringUtil.isEmpty(chatFriend.getInitialLetter())) {
                        chatFriend.setInitialLetter("#");
                    }
                    if (IsStringUtil.isEmpty(chatFriend.getInitialLetter())) {
                        chatFriend.setPinyin("");
                    }
                    arrayList.add(chatFriend);
                }
                iBaseCallBackWithListResult.onSuccess(arrayList);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChatModel
    public void getAddFriendList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<ChatAddFriend> iBaseCallBackWithListResult) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChatModel.7
            public void onCancelled() {
            }

            public void onFail(int i, String str2) {
            }

            public void onFail(String str2, String str3) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                ChatAddFriendListJsonBean chatAddFriendListJsonBean = (ChatAddFriendListJsonBean) new Gson().fromJson(str2, ChatAddFriendListJsonBean.class);
                if (chatAddFriendListJsonBean == null || chatAddFriendListJsonBean.getList() == null) {
                    iBaseCallBackWithListResult.onFail();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<ChatAddFriendListJsonBean.ChatAddFriendJsonBean> it = chatAddFriendListJsonBean.getList().iterator();
                while (it.hasNext()) {
                    ChatAddFriendListJsonBean.ChatAddFriendJsonBean next = it.next();
                    ChatAddFriend chatAddFriend = new ChatAddFriend();
                    chatAddFriend.setUserid(String.valueOf(next.getUserid()));
                    chatAddFriend.setSchoolId(String.valueOf(next.getSchoolid()));
                    chatAddFriend.setSchoolName(String.valueOf(next.getSchoolName()));
                    chatAddFriend.setUserImg(String.valueOf(next.getPhoto()));
                    chatAddFriend.setUserName(String.valueOf(next.getUsername()));
                    try {
                        chatAddFriend.setPinyin(PinYinKit.getPingYin(next.getUsername()));
                    } catch (BadHanyuPinyinOutputFormatCombination e) {
                        e.printStackTrace();
                    }
                    arrayList.add(chatAddFriend);
                }
                iBaseCallBackWithListResult.onSuccess(arrayList);
            }
        }, new Object[0]);
    }
}