package com.monitor.callback;

import com.monitor.entity.MonitorItemJsonBean;
import java.util.ArrayList;

public interface IGetMonitorRightItemCallBack {
    void getDataFail();

    void getDataSucc(ArrayList<MonitorItemJsonBean.MonitorItem> arrayList, String str);
}