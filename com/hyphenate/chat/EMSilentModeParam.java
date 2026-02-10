package com.hyphenate.chat;

import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.adapter.EMASilentModeParam;
import com.hyphenate.chat.adapter.EMASilentModeTime;

public class EMSilentModeParam extends EMBase<EMASilentModeParam> {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum EMSilentModeParamType {
        REMIND_TYPE,
        SILENT_MODE_DURATION,
        SILENT_MODE_INTERVAL
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hyphenate.chat.adapter.EMASilentModeParam, T] */
    public EMSilentModeParam(EMSilentModeParamType eMSilentModeParamType) {
        this.emaObject = new EMASilentModeParam();
        ((EMASilentModeParam) this.emaObject).setParamType(eMSilentModeParamType.ordinal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMSilentModeParam(EMASilentModeParam eMASilentModeParam) {
        this.emaObject = eMASilentModeParam;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public EMSilentModeParam setParamType(EMSilentModeParamType eMSilentModeParamType) {
        ((EMASilentModeParam) this.emaObject).setParamType(eMSilentModeParamType.ordinal());
        return this;
    }

    public EMSilentModeParam setRemindType(EMPushManager.EMPushRemindType eMPushRemindType) {
        ((EMASilentModeParam) this.emaObject).setRemindType(eMPushRemindType.ordinal() + 1);
        return this;
    }

    public EMSilentModeParam setSilentModeDuration(int i) {
        ((EMASilentModeParam) this.emaObject).setSilentDuration(i);
        return this;
    }

    public EMSilentModeParam setSilentModeInterval(EMSilentModeTime eMSilentModeTime, EMSilentModeTime eMSilentModeTime2) {
        ((EMASilentModeParam) this.emaObject).setStartTime((EMASilentModeTime) eMSilentModeTime.emaObject);
        ((EMASilentModeParam) this.emaObject).setEndTime((EMASilentModeTime) eMSilentModeTime2.emaObject);
        return this;
    }
}