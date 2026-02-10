package com.example.is.model;

import com.example.is.bean.chat.WatchesChatMessage;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IWatchesChatModel extends IBaseModel {
    void getWatchesChatData(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<WatchesChatMessage> iBaseCallBackWithListResult);
}