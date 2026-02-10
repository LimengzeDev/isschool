package cn.bingoogolapple.qrcode.core;

import android.graphics.PointF;

public class ScanResult {
    String result;
    PointF[] resultPoints;

    public ScanResult(String str) {
        this.result = str;
    }

    public ScanResult(String str, PointF[] pointFArr) {
        this.result = str;
        this.resultPoints = pointFArr;
    }
}