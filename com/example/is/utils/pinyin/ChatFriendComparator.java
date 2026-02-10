package com.example.is.utils.pinyin;

import android.text.TextUtils;
import com.example.is.bean.chat.ChatFriend;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class ChatFriendComparator implements Comparator<ChatFriend> {
    @Override // java.util.Comparator
    public int compare(ChatFriend chatFriend, ChatFriend chatFriend2) {
        if (TextUtils.isDigitsOnly(chatFriend.getUserName()) && TextUtils.isDigitsOnly(chatFriend2.getUserName())) {
            return Collator.getInstance(Locale.getDefault()).compare(chatFriend.getUserName(), chatFriend2.getUserName());
        }
        if ("@".equals(chatFriend.getInitialLetter()) || "#".equals(chatFriend2.getInitialLetter())) {
            return -1;
        }
        if ("#".equals(chatFriend.getInitialLetter()) || "@".equals(chatFriend2.getInitialLetter())) {
            return 1;
        }
        if (chatFriend.getInitialLetter().compareTo(chatFriend2.getInitialLetter()) != 0) {
            return chatFriend.getInitialLetter().compareTo(chatFriend2.getInitialLetter());
        }
        return Collator.getInstance(Locale.CHINA).compare(chatFriend.getUserName(), chatFriend2.getUserName());
    }
}