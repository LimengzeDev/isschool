package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMABase;

/* JADX INFO: Access modifiers changed from: package-private */
public class EMBase<T> {
    protected T emaObject;

    public boolean equals(Object obj) {
        T t = this.emaObject;
        return (t == null || !(t instanceof EMABase) || obj == null || !(obj instanceof EMBase)) ? (t == null || !(t instanceof EMABase) || obj == null || !(obj instanceof EMABase)) ? super.equals(obj) : t.equals(obj) : t.equals(((EMBase) obj).emaObject);
    }

    public int hashCode() {
        T t = this.emaObject;
        return (t == null || !(t instanceof EMABase)) ? super.hashCode() : t.hashCode();
    }
}