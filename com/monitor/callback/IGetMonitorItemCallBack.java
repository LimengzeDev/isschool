package com.monitor.callback;

import com.monitor.entity.MonitorItemJsonBean;
import java.util.ArrayList;

public interface IGetMonitorItemCallBack {
    void getDataFail();

    void getDataSucc(ArrayList<MonitorItemJsonBean.MonitorItem> arrayList);
}