package com.example.is.view;

import com.example.is.bean.jsonbean.ScanFaceJsonBean;
import com.xckj.base.base.IBaseView;

public interface IScanFaceView extends IBaseView {
    void getDataFailed();

    void getDataSucc(ScanFaceJsonBean scanFaceJsonBean);
}