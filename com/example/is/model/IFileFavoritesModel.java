package com.example.is.model;

import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IFileFavoritesModel extends IBaseModel {
    void getFavoritesList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<GeiFileFavoritesJsonBean.FileJsonBean> iBaseCallBackWithListResult);
}