package com.xckj.isptchat.domain;

import com.xckj.isptchat.domain.EaseEmojicon;
import java.util.List;

public class EaseEmojiconGroupEntity {
    private List<EaseEmojicon> emojiconList;
    private int icon;
    private String name;
    private EaseEmojicon.Type type;

    public EaseEmojiconGroupEntity() {
    }

    public EaseEmojiconGroupEntity(int i, List<EaseEmojicon> list) {
        this.icon = i;
        this.emojiconList = list;
        this.type = EaseEmojicon.Type.NORMAL;
    }

    public EaseEmojiconGroupEntity(int i, List<EaseEmojicon> list, EaseEmojicon.Type type) {
        this.icon = i;
        this.emojiconList = list;
        this.type = type;
    }

    public List<EaseEmojicon> getEmojiconList() {
        return this.emojiconList;
    }

    public void setEmojiconList(List<EaseEmojicon> list) {
        this.emojiconList = list;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public EaseEmojicon.Type getType() {
        return this.type;
    }

    public void setType(EaseEmojicon.Type type) {
        this.type = type;
    }
}