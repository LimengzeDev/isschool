package com.xckj.isptchat.model.styles;

import android.graphics.drawable.Drawable;

public class EaseMessageListItemStyle {
    private Drawable myBubbleBg;
    private Drawable otherBubbleBg;
    private boolean showAvatar;
    private boolean showUserNick;

    public EaseMessageListItemStyle(Builder builder) {
        this.showUserNick = builder.showUserNick;
        this.showAvatar = builder.showAvatar;
        this.myBubbleBg = builder.myBubbleBg;
        this.otherBubbleBg = builder.otherBubbleBg;
    }

    public boolean isShowUserNick() {
        return this.showUserNick;
    }

    public void setShowUserNick(boolean z) {
        this.showUserNick = z;
    }

    public boolean isShowAvatar() {
        return this.showAvatar;
    }

    public void setShowAvatar(boolean z) {
        this.showAvatar = z;
    }

    public Drawable getMyBubbleBg() {
        return this.myBubbleBg;
    }

    public void setMyBubbleBg(Drawable drawable) {
        this.myBubbleBg = drawable;
    }

    public Drawable getOtherBubbleBg() {
        return this.otherBubbleBg;
    }

    public void setOtherBubbleBg(Drawable drawable) {
        this.otherBubbleBg = drawable;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class Builder {
        private Drawable myBubbleBg;
        private Drawable otherBubbleBg;
        private boolean showAvatar;
        private boolean showUserNick;

        public Builder showUserNick(boolean z) {
            this.showUserNick = z;
            return this;
        }

        public Builder showAvatar(boolean z) {
            this.showAvatar = z;
            return this;
        }

        public Builder myBubbleBg(Drawable drawable) {
            this.myBubbleBg = drawable;
            return this;
        }

        public Builder otherBuddleBg(Drawable drawable) {
            this.otherBubbleBg = drawable;
            return this;
        }

        public EaseMessageListItemStyle build() {
            return new EaseMessageListItemStyle(this);
        }
    }
}