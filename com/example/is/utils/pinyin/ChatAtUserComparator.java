package com.example.is.utils.pinyin;

import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class ChatAtUserComparator implements Comparator<ChatGroupDetailsJsonBean.GroupUserJsonBean> {
    @Override // java.util.Comparator
    public int compare(ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean, ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean2) {
        return Collator.getInstance(Locale.CHINA).compare(groupUserJsonBean.getNickname(), groupUserJsonBean2.getNickname());
    }
}