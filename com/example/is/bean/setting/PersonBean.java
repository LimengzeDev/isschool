package com.example.is.bean.setting;

import com.example.is.utils.pinyin.PinYinKit;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.ArrayList;

public class PersonBean {
    private ArrayList<String> iconList;
    private String id;
    private boolean isFriend;
    private String name;
    private ArrayList<String> nameArray;
    private int notShowNumberApp;
    private String phone1;
    private String phone2;
    private String photo;
    private String schoolId;
    private String shortPhone;
    private int showNumber;
    private String sortLetters;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPhone1() {
        return this.phone1;
    }

    public void setPhone1(String str) {
        this.phone1 = str;
    }

    public String getPhone2() {
        return this.phone2;
    }

    public void setPhone2(String str) {
        this.phone2 = str;
    }

    public String getShortPhone() {
        return this.shortPhone;
    }

    public void setShortPhone(String str) {
        this.shortPhone = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public ArrayList<String> getIconList() {
        return this.iconList;
    }

    public void setIconList(ArrayList<String> arrayList) {
        this.iconList = arrayList;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public String getSortLetters() {
        return this.sortLetters;
    }

    public void setSortLetters(String str) {
        this.sortLetters = str;
    }

    public int getNotShowNumberApp() {
        return this.notShowNumberApp;
    }

    public void setNotShowNumberApp(int i) {
        this.notShowNumberApp = i;
    }

    public int getShowNumber() {
        return this.showNumber;
    }

    public void setShowNumber(int i) {
        this.showNumber = i;
    }

    public boolean isFriend() {
        return this.isFriend;
    }

    public void setFriend(boolean z) {
        this.isFriend = z;
    }

    public ArrayList<String> getNameArray() {
        return this.nameArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initSearchArray() {
        String str;
        this.nameArray = new ArrayList<>();
        if (!IsStringUtil.isEmpty(this.name)) {
            this.nameArray.add(this.name);
        }
        String str2 = null;
        try {
            str = PinYinKit.getPingYin(this.name);
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            str2 = PinYinKit.getFirstPingYin(this.name);
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            if (!IsStringUtil.isEmpty(str)) {
            }
            if (IsStringUtil.isEmpty(str2)) {
            }
        }
        if (!IsStringUtil.isEmpty(str)) {
            this.nameArray.add(str);
        }
        if (IsStringUtil.isEmpty(str2)) {
            this.nameArray.add(str2);
        }
    }
}