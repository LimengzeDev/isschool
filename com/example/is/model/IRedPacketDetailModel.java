package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IRedPacketDetailModel extends IBaseModel {
    void getRedPacketDetail(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);
}