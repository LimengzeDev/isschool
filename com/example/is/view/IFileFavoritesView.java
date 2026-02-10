package com.example.is.view;

import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.List;

public interface IFileFavoritesView extends IBaseView {
    void RefreshComplete();

    void refreshList(List<GeiFileFavoritesJsonBean.FileJsonBean> list);
}