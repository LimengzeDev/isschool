package com.example.is.view;

import com.example.is.bean.quan.QuanItem;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;
import java.util.HashMap;

public interface IQuanConterView extends IBaseView {
    void RefreshComplete();

    void refreshList(ArrayList<QuanItem> arrayList);

    void setHeadView(HashMap<String, Object> hashMap);
}