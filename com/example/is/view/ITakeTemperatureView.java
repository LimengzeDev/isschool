package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface ITakeTemperatureView extends IBaseView {
    void getTemperatureScopeSuccess(Map<String, Object> map);

    void updateFailed();

    void updateSuccess();
}