package com.example.is.presenter;

import android.app.Activity;
import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.model.IWatchesChatModel;
import com.example.is.model.WatchChatModel;
import com.example.is.view.IWatchesChatView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class WatchesChatPresenter extends BasePresenter<IWatchesChatView> {
    private IWatchesChatModel model = new WatchChatModel();
    private IBaseModel.IBaseCallBackWithListResult<WatchesChatMessage> mGetDataCallback = new IBaseModel.IBaseCallBackWithListResult<WatchesChatMessage>() { // from class: com.example.is.presenter.WatchesChatPresenter.1
        public void onSuccess(ArrayList<WatchesChatMessage> arrayList) {
            if (WatchesChatPresenter.this.isViewAttached()) {
                ((IWatchesChatView) WatchesChatPresenter.this.getView()).getDataSuccess(arrayList);
            }
        }

        public void onFail() {
            if (WatchesChatPresenter.this.isViewAttached()) {
                ((IWatchesChatView) WatchesChatPresenter.this.getView()).showToastMsg(2131821470);
            }
        }
    };

    public WatchesChatPresenter(Activity activity) {
    }

    public void requestWatchesChatData(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getWatchesChatData(str, map, this.mGetDataCallback);
        }
    }
}