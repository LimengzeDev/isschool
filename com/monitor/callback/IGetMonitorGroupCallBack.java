package com.monitor.callback;

import com.monitor.entity.MonitorGroupJsonBean;
import java.util.ArrayList;

public interface IGetMonitorGroupCallBack {
    void getDataFail();

    void getDataSucc(ArrayList<MonitorGroupJsonBean.MonitorGroup> arrayList);
}