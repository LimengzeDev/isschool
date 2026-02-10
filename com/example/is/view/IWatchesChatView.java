package com.example.is.view;

import com.example.is.bean.chat.WatchesChatMessage;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IWatchesChatView extends IBaseView {
    void getDataSuccess(ArrayList<WatchesChatMessage> arrayList);
}