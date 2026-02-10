package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IPayJifenModel extends IBaseModel {
    void createOrder(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);

    void paySuccAndAddJifen(String str, Map<String, Object> map, IBaseModel.IBaseCallBack iBaseCallBack);
}