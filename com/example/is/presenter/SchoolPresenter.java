package com.example.is.presenter;

import android.content.Context;
import com.example.is.model.SchoolModel;
import com.example.is.view.ISchoolView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.bean.dbbean.DBDistrict;
import java.util.List;

public class SchoolPresenter extends BasePresenter<ISchoolView> {
    private SchoolModel mSchoolModel = new SchoolModel();

    public void initDBSchoolListByProvinceListAndSchoolList(Context context, DBDistrict dBDistrict, int i, int i2, List<DBDistrict> list, List<String> list2) {
        if (i2 == 0) {
            ((ISchoolView) getView()).showDistrictFromDb(list, i2);
        } else if (i2 == 1 || i2 == 2) {
            ((ISchoolView) getView()).showDistrictFromDb(this.mSchoolModel.initDbDistrictListWithSchoolList(context, dBDistrict, i, i2, list2), i2);
        } else if (i2 != 3) {
        } else {
            ((ISchoolView) getView()).showSchoolFromDb(this.mSchoolModel.initDbSchoolListWithSchoolList(context, dBDistrict, i, i2, list2), 0);
        }
    }
}