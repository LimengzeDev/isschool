package cn.bingoogolapple.qrcode.zbar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.ScanResult;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.sourceforge.zbar.Image;
import net.sourceforge.zbar.ImageScanner;
import net.sourceforge.zbar.Symbol;

public class ZBarView extends QRCodeView {
    private List<BarcodeFormat> mFormatList;
    private ImageScanner mScanner;

    static {
        System.loadLibrary("iconv");
    }

    public ZBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setupReader();
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    protected void setupReader() {
        ImageScanner imageScanner = new ImageScanner();
        this.mScanner = imageScanner;
        imageScanner.setConfig(0, 256, 3);
        this.mScanner.setConfig(0, 257, 3);
        this.mScanner.setConfig(0, 0, 0);
        for (BarcodeFormat barcodeFormat : getFormats()) {
            this.mScanner.setConfig(barcodeFormat.getId(), 0, 1);
        }
    }

    public Collection<BarcodeFormat> getFormats() {
        if (this.mBarcodeType == BarcodeType.ONE_DIMENSION) {
            return BarcodeFormat.ONE_DIMENSION_FORMAT_LIST;
        }
        if (this.mBarcodeType == BarcodeType.TWO_DIMENSION) {
            return BarcodeFormat.TWO_DIMENSION_FORMAT_LIST;
        }
        if (this.mBarcodeType == BarcodeType.ONLY_QR_CODE) {
            return Collections.singletonList(BarcodeFormat.QRCODE);
        }
        if (this.mBarcodeType == BarcodeType.ONLY_CODE_128) {
            return Collections.singletonList(BarcodeFormat.CODE128);
        }
        if (this.mBarcodeType == BarcodeType.ONLY_EAN_13) {
            return Collections.singletonList(BarcodeFormat.EAN13);
        }
        if (this.mBarcodeType == BarcodeType.HIGH_FREQUENCY) {
            return BarcodeFormat.HIGH_FREQUENCY_FORMAT_LIST;
        }
        if (this.mBarcodeType == BarcodeType.CUSTOM) {
            return this.mFormatList;
        }
        return BarcodeFormat.ALL_FORMAT_LIST;
    }

    public void setType(BarcodeType barcodeType, List<BarcodeFormat> list) {
        List<BarcodeFormat> list2;
        this.mBarcodeType = barcodeType;
        this.mFormatList = list;
        if (this.mBarcodeType == BarcodeType.CUSTOM && ((list2 = this.mFormatList) == null || list2.isEmpty())) {
            throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 formatList 不能为空");
        }
        setupReader();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    public ScanResult processData(byte[] bArr, int i, int i2, boolean z) {
        Image image = new Image(i, i2, "Y800");
        Rect scanBoxAreaRect = this.mScanBoxView.getScanBoxAreaRect(i2);
        if (scanBoxAreaRect != null && !z && scanBoxAreaRect.left + scanBoxAreaRect.width() <= i && scanBoxAreaRect.top + scanBoxAreaRect.height() <= i2) {
            image.setCrop(scanBoxAreaRect.left, scanBoxAreaRect.top, scanBoxAreaRect.width(), scanBoxAreaRect.height());
        }
        image.setData(bArr);
        return new ScanResult(processData(image));
    }

    private String processData(Image image) {
        String data;
        if (this.mScanner.scanImage(image) == 0) {
            return null;
        }
        Iterator it = this.mScanner.getResults().iterator();
        while (it.hasNext()) {
            Symbol symbol = (Symbol) it.next();
            if (symbol.getType() != 0) {
                if (Build.VERSION.SDK_INT >= 19) {
                    data = new String(symbol.getDataBytes(), StandardCharsets.UTF_8);
                } else {
                    data = symbol.getData();
                }
                if (!TextUtils.isEmpty(data)) {
                    boolean isNeedAutoZoom = isNeedAutoZoom(symbol);
                    if ((isShowLocationPoint() || isNeedAutoZoom) && transformToViewCoordinates(symbol.getLocationPoints(), null, isNeedAutoZoom, data)) {
                        return null;
                    }
                    return data;
                }
            }
        }
        return null;
    }

    private boolean isNeedAutoZoom(Symbol symbol) {
        return isAutoZoom() && symbol.getType() == 64;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    public ScanResult processBitmapData(Bitmap bitmap) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Image image = new Image(width, height, "RGB4");
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            image.setData(iArr);
            return new ScanResult(processData(image.convert("Y800")));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}