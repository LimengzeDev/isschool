package com.example.is.view;

import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;
import java.util.Map;

public interface IQuanDeatilView extends IBaseView {
    void addComment(QuanComment quanComment);

    void changeUI(QuanItem quanItem, String str);

    void deleteQuanzi();

    void sendGiftSucc(Map<String, Object> map);

    void setGiftTypeList(ArrayList<QuanGiftJsonBean> arrayList);

    void showPayPop(Map<String, Object> map);
}