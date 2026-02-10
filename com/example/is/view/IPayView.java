package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface IPayView extends IBaseView {
    void PaySucc();

    void createOrderSucc(Map<String, Object> map);
}