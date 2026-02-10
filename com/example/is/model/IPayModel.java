package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IPayModel extends IBaseModel {
    void createOrder(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);
}