package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface ITakeTemperatureModel extends IBaseModel {
    void getTemperatureScope(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg);

    void updateTemperatureData(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);
}