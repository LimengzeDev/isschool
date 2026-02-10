package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface ISendRedPacketModel extends IBaseModel {
    void sendRedPacket(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);
}