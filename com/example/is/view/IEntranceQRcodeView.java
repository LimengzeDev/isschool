package com.example.is.view;

import com.xckj.base.base.IBaseView;

public interface IEntranceQRcodeView extends IBaseView {
    void getQRceodeFail(int i);

    void getQRceodeFail(String str);

    void getQRceodeSuccWithBase64(String str);

    void getQRceodeSuccWithUrl(String str);
}