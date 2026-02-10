package com.monitor.callback;

import com.monitor.utils.treeDirectory.MultiChildrenBean;
import java.util.ArrayList;

public interface IGetMonitorLeftGroupCallBack {
    void getDataFail(String str);

    void getDataSucc(ArrayList<MultiChildrenBean> arrayList, String str);
}