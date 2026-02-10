package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface ISendRedPacketView extends IBaseView {
    void createRedPacketSucc(Map<String, Object> map);

    void senRedPacketSucc(Map<String, Object> map);
}