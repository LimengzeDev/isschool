package com.example.is.model;

import android.content.Context;
import com.example.is.ISApplication;
import com.example.is.R;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import com.xckj.base.db.DistrictDao;
import com.xckj.base.db.SchoolDao;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.WhereCondition;

public class SchoolModel implements ISchoolModel {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public List<DBDistrict> initDbDistrictListWithSchoolList(Context context, DBDistrict dBDistrict, int i, int i2, List<String> list) {
        List<DBDistrict> arrayList = new ArrayList<>();
        if (dBDistrict.getDt_pid() != null && !IsStringUtil.isEmpty(dBDistrict.getDt_pid())) {
            arrayList = getDistrictList(context, dBDistrict, list, i2);
        }
        DBDistrict dBDistrict2 = new DBDistrict(dBDistrict.getDt_id(), context.getString(R.string.all), 0L, "");
        if (i2 == 1) {
            arrayList.add(0, dBDistrict2);
        } else if (i2 == 2) {
            arrayList.add(0, dBDistrict2);
        }
        return arrayList;
    }

    private List<DBDistrict> getDistrictList(Context context, DBDistrict dBDistrict, List<String> list, int i) {
        ArrayList arrayList = new ArrayList();
        String listToString = BaseStringUtil.listToString(list, "(", ")", "'", "'");
        if (i != 0) {
            if (i == 1) {
                return ISApplication.getDaoSession(context).queryBuilder(DBDistrict.class).where(new WhereCondition.StringCondition("DT_pid = " + dBDistrict.getDt_id() + " and (DT_id in (select distinct DT_pid from district where dt_id in (select distinct cs_district from school where sl_id in " + listToString + ")) or (DT_id in (select distinct DT_id from district where dt_id in (select distinct cs_district from school where sl_id in " + listToString + "))))"), new WhereCondition[0]).distinct().orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
            } else if (i != 2) {
                return arrayList;
            } else {
                return ISApplication.getDaoSession(context).queryBuilder(DBDistrict.class).where(new WhereCondition.StringCondition("dt_id in (select distinct cs_district from school where sl_id in " + listToString + ") and (dt_pid in (select DT_id from District where DT_pid = " + dBDistrict.getDt_id() + ") or DT_id in (select DT_id from District where DT_pid = " + dBDistrict.getDt_id() + "))"), new WhereCondition[0]).distinct().orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List list2 = ISApplication.getDaoSession(context).queryBuilder(DBSchool.class).where(SchoolDao.Properties.sl_id.in(list), new WhereCondition[0]).distinct().list();
        if (list2 != null) {
            for (int i2 = 0; i2 < list2.size(); i2++) {
                String cs_district = ((DBSchool) list2.get(i2)).getCs_district();
                int i3 = 0;
                while (true) {
                    if (i3 >= 3) {
                        break;
                    }
                    List list3 = ISApplication.getDaoSession(context).queryBuilder(DBDistrict.class).where(DistrictDao.Properties.dt_id.eq(cs_district), new WhereCondition[0]).orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
                    if (list3 != null && list3.size() >= 1) {
                        if ("0".equals(((DBDistrict) list3.get(0)).getDt_pid()) && !arrayList2.contains(((DBDistrict) list3.get(0)).getDt_id())) {
                            arrayList2.add(((DBDistrict) list3.get(0)).getDt_id());
                            arrayList.add((DBDistrict) list3.get(0));
                            break;
                        }
                        cs_district = ((DBDistrict) list3.get(0)).getDt_pid();
                    }
                    i3++;
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public List<DBSchool> initDbSchoolListWithSchoolList(Context context, DBDistrict dBDistrict, int i, int i2, List<String> list) {
        List<DBSchool> arrayList = new ArrayList<>();
        List<DBDistrict> dbAllCountyListWithSchoolList = getDbAllCountyListWithSchoolList(context, dBDistrict, i, list);
        if (dbAllCountyListWithSchoolList == null || dbAllCountyListWithSchoolList.size() == 0) {
            arrayList = ISApplication.getDaoSession(context).queryBuilder(DBSchool.class).where(SchoolDao.Properties.cs_district.eq(dBDistrict.getDt_id()), new WhereCondition[]{SchoolDao.Properties.sl_id.in(list)}).list();
        } else {
            for (int i3 = 0; i3 < dbAllCountyListWithSchoolList.size(); i3++) {
                arrayList.addAll(ISApplication.getDaoSession(context).queryBuilder(DBSchool.class).where(SchoolDao.Properties.cs_district.eq(dbAllCountyListWithSchoolList.get(i3).getDt_id()), new WhereCondition[]{SchoolDao.Properties.sl_id.in(list)}).list());
            }
            if (context.getString(R.string.all).equals(dBDistrict.getDt_name())) {
                arrayList.addAll(ISApplication.getDaoSession(context).queryBuilder(DBSchool.class).where(SchoolDao.Properties.cs_district.eq(dBDistrict.getDt_id()), new WhereCondition[]{SchoolDao.Properties.sl_id.in(list)}).list());
            }
        }
        Collections.sort(arrayList, new Comparator<DBSchool>() { // from class: com.example.is.model.SchoolModel.1
            @Override // java.util.Comparator
            public int compare(DBSchool dBSchool, DBSchool dBSchool2) {
                String cs_name = dBSchool.getCs_name();
                String cs_name2 = dBSchool2.getCs_name();
                if (cs_name != null && cs_name.length() >= 1 && cs_name2 != null && cs_name2.length() >= 1) {
                    boolean isEnglish = SchoolModel.this.isEnglish(cs_name.substring(0, 1));
                    boolean isEnglish2 = SchoolModel.this.isEnglish(cs_name2.substring(0, 1));
                    if (!isEnglish && isEnglish2) {
                        return -1;
                    }
                    if (isEnglish && !isEnglish2) {
                        return 1;
                    }
                }
                return Collator.getInstance().compare(cs_name, cs_name2);
            }
        });
        return arrayList;
    }

    private List<DBDistrict> getDbAllCountyListWithSchoolList(Context context, DBDistrict dBDistrict, int i, List<String> list) {
        ArrayList arrayList = new ArrayList();
        String listToString = BaseStringUtil.listToString(list, "(", ")", "'", "'");
        if (dBDistrict == null || dBDistrict.getDt_id() == null) {
            return arrayList;
        }
        if (i != 0) {
            if (i == 1) {
                return ISApplication.getDaoSession(context).queryBuilder(DBDistrict.class).where(new WhereCondition.StringCondition("dt_id in (select distinct cs_district from school where sl_id in " + listToString + ") and (dt_pid in (select DT_id from District where DT_pid = " + dBDistrict.getDt_id() + ") or DT_id in (select DT_id from District where DT_pid = " + dBDistrict.getDt_id() + "))"), new WhereCondition[0]).distinct().orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
            }
            arrayList.add(dBDistrict);
            return arrayList;
        }
        List list2 = ISApplication.getDaoSession(context).queryBuilder(DBDistrict.class).where(new WhereCondition.StringCondition("DT_pid = " + dBDistrict.getDt_id() + " and (DT_id in (select distinct DT_pid from district where dt_id in (select distinct cs_district from school where sl_id in " + listToString + ")) or (DT_id in (select distinct DT_id from district where dt_id in (select distinct cs_district from school where sl_id in " + listToString + "))))"), new WhereCondition[0]).distinct().orderAsc(new Property[]{DistrictDao.Properties.dt_order}).list();
        if (list2 == null || list2.size() == 0) {
            return arrayList;
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            List<DBDistrict> dbAllCountyListWithSchoolList = getDbAllCountyListWithSchoolList(context, (DBDistrict) list2.get(i2), 1, list);
            if ((dbAllCountyListWithSchoolList == null || dbAllCountyListWithSchoolList.size() == 0) && list2.size() != 0) {
                arrayList.addAll(list2);
            } else {
                arrayList.addAll(dbAllCountyListWithSchoolList);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEnglish(String str) {
        if (str.charAt(0) < 'A' || str.charAt(0) > 'Z') {
            return str.charAt(0) < 'a' || str.charAt(0) > 'z';
        }
        return false;
    }
}