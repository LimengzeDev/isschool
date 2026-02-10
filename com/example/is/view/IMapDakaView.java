package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface IMapDakaView extends IBaseView {
    void checkPhoneId(String str);

    void dakaSucc(String str);

    void getDataSucc(Map<String, Object> map);

    void saveKaoqinUUID(String str);
}