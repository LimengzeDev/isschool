package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface IPayJifenView extends IBaseView {
    void addJifenSucc();

    void createOrderSucc(Map<String, Object> map);
}