package com.example.is.presenter;

import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.example.is.model.ClassScheduleModel;
import com.example.is.model.IClassScheduleModel;
import com.example.is.view.IClassScheduleView;
import com.xckj.base.base.BasePresenter;
import java.util.Map;

public class ClassSchedulePresenter extends BasePresenter<IClassScheduleView> {
    private ClassScheduleModel classScheduleModel = new ClassScheduleModel();
    private IClassScheduleModel.ICallBackWithClassScheduleListResult classScheduleCallBack = new IClassScheduleModel.ICallBackWithClassScheduleListResult() { // from class: com.example.is.presenter.ClassSchedulePresenter.1
        @Override // com.example.is.model.IClassScheduleModel.ICallBackWithClassScheduleListResult
        public void onSuccess(ClassScheduleJsonBean classScheduleJsonBean) {
            if (ClassSchedulePresenter.this.isViewAttached()) {
                ((IClassScheduleView) ClassSchedulePresenter.this.getView()).setClassScheduleInfo(classScheduleJsonBean);
            }
        }

        @Override // com.example.is.model.IClassScheduleModel.ICallBackWithClassScheduleListResult
        public void onFail() {
            if (ClassSchedulePresenter.this.isViewAttached()) {
                ((IClassScheduleView) ClassSchedulePresenter.this.getView()).showToastMsg(2131821470);
            }
        }
    };

    public void getClassSchedule(String str, Map<String, String> map) {
        this.classScheduleModel.getClassSchedule(str, map, this.classScheduleCallBack);
    }
}