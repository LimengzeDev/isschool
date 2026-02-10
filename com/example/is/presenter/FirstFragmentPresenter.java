package com.example.is.presenter;

import com.example.is.model.ChatModel;
import com.example.is.model.IChatModel;
import com.example.is.view.IFirstFragmentView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;

public class FirstFragmentPresenter extends BasePresenter<IFirstFragmentView> {
    private IBaseModel.IBaseCallBack initGroupCallBack;
    private IBaseModel.IBaseCallBackWithMapResult initUserCallBack;
    IChatModel model = new ChatModel();
}