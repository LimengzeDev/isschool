package com.example.is.utils.pinyin;

import android.text.TextUtils;
import com.example.is.bean.jsonbean.GroupSilenceWhiteUserJsonBean;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class ChatGroupSilenceComparator implements Comparator<GroupSilenceWhiteUserJsonBean> {
    @Override // java.util.Comparator
    public int compare(GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean, GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean2) {
        if (TextUtils.isDigitsOnly(groupSilenceWhiteUserJsonBean.getNickname()) && TextUtils.isDigitsOnly(groupSilenceWhiteUserJsonBean2.getNickname())) {
            return Collator.getInstance(Locale.getDefault()).compare(groupSilenceWhiteUserJsonBean.getNickname(), groupSilenceWhiteUserJsonBean2.getNickname());
        }
        if ("@".equals(groupSilenceWhiteUserJsonBean.getInitialLetter()) || "#".equals(groupSilenceWhiteUserJsonBean2.getInitialLetter())) {
            return -1;
        }
        if ("#".equals(groupSilenceWhiteUserJsonBean.getInitialLetter()) || "@".equals(groupSilenceWhiteUserJsonBean2.getInitialLetter())) {
            return 1;
        }
        if (groupSilenceWhiteUserJsonBean.getInitialLetter().compareTo(groupSilenceWhiteUserJsonBean2.getInitialLetter()) != 0) {
            return groupSilenceWhiteUserJsonBean.getInitialLetter().compareTo(groupSilenceWhiteUserJsonBean2.getInitialLetter());
        }
        return Collator.getInstance(Locale.CHINA).compare(groupSilenceWhiteUserJsonBean.getNickname(), groupSilenceWhiteUserJsonBean2.getNickname());
    }
}