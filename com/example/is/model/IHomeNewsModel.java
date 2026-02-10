package com.example.is.model;

import com.xckj.base.base.IBaseModel;

public interface IHomeNewsModel extends IBaseModel {
    void getWeather(String str, IBaseModel.IBaseCallBackWithStringResult iBaseCallBackWithStringResult);
}