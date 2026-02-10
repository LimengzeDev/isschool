package com.xckj.isptchat.domain;

public class EaseEmojicon {
    private int bigIcon;
    private String bigIconPath;
    private String emojiText;
    private int icon;
    private String iconPath;
    private String identityCode;
    private String name;
    private Type type;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum Type {
        NORMAL,
        BIG_EXPRESSION
    }

    public EaseEmojicon() {
    }

    public EaseEmojicon(int i, String str) {
        this.icon = i;
        this.emojiText = str;
        this.type = Type.NORMAL;
    }

    public EaseEmojicon(int i, String str, Type type) {
        this.icon = i;
        this.emojiText = str;
        this.type = type;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public int getBigIcon() {
        return this.bigIcon;
    }

    public void setBigIcon(int i) {
        this.bigIcon = i;
    }

    public String getEmojiText() {
        return this.emojiText;
    }

    public void setEmojiText(String str) {
        this.emojiText = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public Type getType() {
        return this.type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getIconPath() {
        return this.iconPath;
    }

    public void setIconPath(String str) {
        this.iconPath = str;
    }

    public String getBigIconPath() {
        return this.bigIconPath;
    }

    public void setBigIconPath(String str) {
        this.bigIconPath = str;
    }

    public String getIdentityCode() {
        return this.identityCode;
    }

    public void setIdentityCode(String str) {
        this.identityCode = str;
    }

    public static String newEmojiText(int i) {
        if (Character.charCount(i) == 1) {
            return String.valueOf(i);
        }
        return new String(Character.toChars(i));
    }
}