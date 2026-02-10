package com.hyphenate.chat.adapter;

public class EMABase {
    long nativeHandler = 0;

    native boolean _equals(EMABase eMABase);

    native int _hashCode();

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof EMABase)) {
            EMABase eMABase = (EMABase) obj;
            if (this.nativeHandler == eMABase.nativeHandler || _equals(eMABase)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int _hashCode = _hashCode();
        return _hashCode == 0 ? super.hashCode() : _hashCode;
    }
}