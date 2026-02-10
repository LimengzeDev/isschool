package com.example.is.view;

import com.xckj.base.base.IBaseView;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import java.util.List;

public interface ISchoolView extends IBaseView {
    void showDistrictFromDb(List<DBDistrict> list, int i);

    void showSchoolFromDb(List<DBSchool> list, int i);
}