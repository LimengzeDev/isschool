package com.example.is.view;

import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public interface IQuanListView extends IBaseView {
    void RefreshComplete();

    void addComment(QuanComment quanComment, int i);

    void refreshList(ArrayList<QuanItem> arrayList);

    void sendGiftSucc(Map<String, Object> map);

    void setGiftTypeList(ArrayList<QuanGiftJsonBean> arrayList);

    void setHeadView();

    void showAreaPopupWindow(ArrayList<Map<String, Object>>[] arrayListArr);

    void showPayPop(HashMap<String, Object> hashMap);
}