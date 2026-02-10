package com.example.is.presenter;

import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.bean.jsonbean.GroupSilenceWhiteUserJsonBean;
import com.example.is.model.ChatModel;
import com.example.is.model.IChatModel;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.view.IChatSilenceWhiteView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class ChatSilenceWhitePresenter extends BasePresenter<IChatSilenceWhiteView> {
    IChatModel model = new ChatModel();
    private IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> getGroupCallBack = new IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean>() { // from class: com.example.is.presenter.ChatSilenceWhitePresenter.1
        public void onSuccess(ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> arrayList) {
            if (ChatSilenceWhitePresenter.this.isViewAttached()) {
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).hideLoading();
                ArrayList<GroupSilenceWhiteUserJsonBean> arrayList2 = new ArrayList<>();
                Iterator<ChatGroupDetailsJsonBean.GroupUserJsonBean> it = arrayList.iterator();
                while (it.hasNext()) {
                    GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean = new GroupSilenceWhiteUserJsonBean(it.next());
                    try {
                        String pingYin = PinYinKit.getPingYin(groupSilenceWhiteUserJsonBean.getNickname());
                        String upperCase = pingYin.substring(0, 1).toUpperCase();
                        groupSilenceWhiteUserJsonBean.setPinyin(pingYin);
                        if (upperCase.matches("[A-Z]")) {
                            groupSilenceWhiteUserJsonBean.setInitialLetter(upperCase.toUpperCase());
                        } else {
                            groupSilenceWhiteUserJsonBean.setInitialLetter("#");
                        }
                    } catch (BadHanyuPinyinOutputFormatCombination e) {
                        e.printStackTrace();
                    }
                    if (IsStringUtil.isEmpty(groupSilenceWhiteUserJsonBean.getInitialLetter())) {
                        groupSilenceWhiteUserJsonBean.setInitialLetter("#");
                    }
                    if (IsStringUtil.isEmpty(groupSilenceWhiteUserJsonBean.getInitialLetter())) {
                        groupSilenceWhiteUserJsonBean.setPinyin("");
                    }
                    arrayList2.add(groupSilenceWhiteUserJsonBean);
                }
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).getUserListSuccess(arrayList2);
            }
        }

        public void onFail() {
            if (ChatSilenceWhitePresenter.this.isViewAttached()) {
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).hideLoading();
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).showToastMsg(2131820904);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg updateGroupWhiteUserCallBack = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.ChatSilenceWhitePresenter.2
        public void onSuccess(String str) {
            if (ChatSilenceWhitePresenter.this.isViewAttached()) {
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).updateUserListSuccess(str);
            }
        }

        public void onFail(String str) {
            if (ChatSilenceWhitePresenter.this.isViewAttached()) {
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).showToastMsg(str);
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).hideLoading();
            }
        }

        public void onFail(int i) {
            if (ChatSilenceWhitePresenter.this.isViewAttached()) {
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).showToastMsg(i);
                ((IChatSilenceWhiteView) ChatSilenceWhitePresenter.this.getView()).hideLoading();
            }
        }
    };

    public void getGroupUsers(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IChatSilenceWhiteView) getView()).showLoading(2131821266, true);
            this.model.getGroupSilenceWhiteUsers(str, map, this.getGroupCallBack);
        }
    }

    public void updateUserWhiteList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IChatSilenceWhiteView) getView()).showLoading(2131821266, true);
            this.model.updateGroupSilenceWhiteUsers(str, map, this.updateGroupWhiteUserCallBack);
        }
    }
}