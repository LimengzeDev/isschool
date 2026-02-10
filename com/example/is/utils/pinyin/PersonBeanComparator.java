package com.example.is.utils.pinyin;

import android.text.TextUtils;
import com.example.is.bean.setting.PersonBean;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class PersonBeanComparator implements Comparator<PersonBean> {
    @Override // java.util.Comparator
    public int compare(PersonBean personBean, PersonBean personBean2) {
        if (TextUtils.isDigitsOnly(personBean.getName()) && TextUtils.isDigitsOnly(personBean2.getName())) {
            return Collator.getInstance(Locale.getDefault()).compare(personBean.getName(), personBean2.getName());
        }
        if ("@".equals(personBean.getSortLetters()) || "#".equals(personBean2.getSortLetters())) {
            return -1;
        }
        if ("#".equals(personBean.getSortLetters()) || "@".equals(personBean2.getSortLetters())) {
            return 1;
        }
        if (personBean.getSortLetters().compareTo(personBean2.getSortLetters()) != 0) {
            return personBean.getSortLetters().compareTo(personBean2.getSortLetters());
        }
        return Collator.getInstance(Locale.CHINA).compare(personBean.getName(), personBean2.getName());
    }
}