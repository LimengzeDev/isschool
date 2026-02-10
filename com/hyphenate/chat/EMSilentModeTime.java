package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMASilentModeTime;

public class EMSilentModeTime extends EMBase<EMASilentModeTime> {
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.EMASilentModeTime] */
    public EMSilentModeTime(int i, int i2) {
        this.emaObject = new EMASilentModeTime(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeTime(EMASilentModeTime eMASilentModeTime) {
        this.emaObject = eMASilentModeTime;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int getHour() {
        if (this.emaObject != 0) {
            return ((EMASilentModeTime) this.emaObject).getHour();
        }
        return 0;
    }

    public int getMinute() {
        if (this.emaObject != 0) {
            return ((EMASilentModeTime) this.emaObject).getMinute();
        }
        return 0;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public void setHour(int i) {
        ((EMASilentModeTime) this.emaObject).setHour(i);
    }

    public void setMinute(int i) {
        ((EMASilentModeTime) this.emaObject).setMinute(i);
    }
}