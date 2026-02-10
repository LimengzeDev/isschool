package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.KeyValue;
import java.util.List;

public interface IChatGroupSelectModel extends IBaseModel {
    void UploadFileToSelectGroup(String str, List<KeyValue> list, IBaseModel.IBaseCallBackWithStringResult iBaseCallBackWithStringResult);
}