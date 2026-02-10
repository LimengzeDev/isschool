package com.example.is.utils.pinyin;

import com.hyphenate.chat.EMGroup;
import java.text.Collator;
import java.util.Comparator;

public class ChatGroupComparator implements Comparator<EMGroup> {
    @Override // java.util.Comparator
    public int compare(EMGroup eMGroup, EMGroup eMGroup2) {
        Collator collator = Collator.getInstance();
        String description = eMGroup.getDescription();
        String description2 = eMGroup2.getDescription();
        if (description == null) {
            description = "";
        }
        if (description2 == null) {
            description2 = "";
        }
        String[] split = description.split("_");
        String[] split2 = description2.split("_");
        String str = split[split.length - 1];
        String str2 = split2[split2.length - 1];
        if (!str.contains("depart") || str2.contains("depart")) {
            if (str.contains("depart") || !str2.contains("depart")) {
                if (!str.contains("allte") || str2.contains("allte")) {
                    if (str.contains("allte") || !str2.contains("allte")) {
                        if (!str.contains("grade") || str2.contains("grade")) {
                            if (str.contains("grade") || !str2.contains("grade")) {
                                if (!str.contains("subject") || str2.contains("subject")) {
                                    if (str.contains("subject") || !str2.contains("subject")) {
                                        if (str.length() != 18 || str2.length() == 18) {
                                            if (str.length() == 18 || str2.length() != 18) {
                                                if (!str.contains("F") || str2.contains("F")) {
                                                    if (str.contains("F") || !str2.contains("F")) {
                                                        return collator.compare(eMGroup.getGroupName(), eMGroup2.getGroupName());
                                                    }
                                                    return 1;
                                                }
                                                return -1;
                                            }
                                            return 1;
                                        }
                                        return -1;
                                    }
                                    return 1;
                                }
                                return -1;
                            }
                            return 1;
                        }
                        return -1;
                    }
                    return 1;
                }
                return -1;
            }
            return 1;
        }
        return -1;
    }
}