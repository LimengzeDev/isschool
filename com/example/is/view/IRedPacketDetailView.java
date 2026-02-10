package com.example.is.view;

import com.example.is.bean.jsonbean.RedPacketDetailJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IRedPacketDetailView extends IBaseView {
    void setRpDetails(RedPacketDetailJsonBean.AllRedpacketBean allRedpacketBean, ArrayList<RedPacketDetailJsonBean.GrabRedpacketBean> arrayList, RedPacketDetailJsonBean.RedPacketDetail redPacketDetail);
}