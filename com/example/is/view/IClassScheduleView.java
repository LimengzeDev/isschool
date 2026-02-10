package com.example.is.view;

import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.xckj.base.base.IBaseView;

public interface IClassScheduleView extends IBaseView {
    void setClassScheduleInfo(ClassScheduleJsonBean classScheduleJsonBean);
}