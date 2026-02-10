package com.example.is.model;

import com.example.is.model.IKaoqinHistoryModel;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.KeyValue;
import java.util.List;
import java.util.Map;

public interface IMapDakaModel extends IBaseModel {
    void getKaoqinPlaceInfo(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg);

    void requestDaka(String str, List<KeyValue> list, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);

    void requestUpdateKaoqinUUID(String str, Map<String, Object> map, IKaoqinHistoryModel.IGetUUIDCallBack iGetUUIDCallBack);
}