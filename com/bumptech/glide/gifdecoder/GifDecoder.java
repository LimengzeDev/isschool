package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

public class GifDecoder {
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final int DISPOSAL_BACKGROUND = 2;
    private static final int DISPOSAL_NONE = 1;
    private static final int DISPOSAL_PREVIOUS = 3;
    private static final int DISPOSAL_UNSPECIFIED = 0;
    private static final int INITIAL_FRAME_POINTER = -1;
    private static final int MAX_STACK_SIZE = 4096;
    private static final int NULL_CODE = -1;
    public static final int STATUS_FORMAT_ERROR = 1;
    public static final int STATUS_OK = 0;
    public static final int STATUS_OPEN_ERROR = 2;
    public static final int STATUS_PARTIAL_DECODE = 3;
    private static final String TAG = "GifDecoder";
    private int[] act;
    private BitmapProvider bitmapProvider;
    private byte[] data;
    private int framePointer;
    private byte[] mainPixels;
    private int[] mainScratch;
    private GifHeaderParser parser;
    private byte[] pixelStack;
    private short[] prefix;
    private Bitmap previousImage;
    private ByteBuffer rawData;
    private boolean savePrevious;
    private int status;
    private byte[] suffix;
    private final byte[] block = new byte[256];
    private GifHeader header = new GifHeader();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface BitmapProvider {
        Bitmap obtain(int i, int i2, Bitmap.Config config);

        void release(Bitmap bitmap);
    }

    public GifDecoder(BitmapProvider bitmapProvider) {
        this.bitmapProvider = bitmapProvider;
    }

    public int getWidth() {
        return this.header.width;
    }

    public int getHeight() {
        return this.header.height;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getStatus() {
        return this.status;
    }

    public void advance() {
        this.framePointer = (this.framePointer + 1) % this.header.frameCount;
    }

    public int getDelay(int i) {
        if (i < 0 || i >= this.header.frameCount) {
            return -1;
        }
        return this.header.frames.get(i).delay;
    }

    public int getNextDelay() {
        int i;
        if (this.header.frameCount <= 0 || (i = this.framePointer) < 0) {
            return -1;
        }
        return getDelay(i);
    }

    public int getFrameCount() {
        return this.header.frameCount;
    }

    public int getCurrentFrameIndex() {
        return this.framePointer;
    }

    public void resetFrameIndex() {
        this.framePointer = -1;
    }

    public int getLoopCount() {
        return this.header.loopCount;
    }

    public synchronized Bitmap getNextFrame() {
        if (this.header.frameCount <= 0 || this.framePointer < 0) {
            String str = TAG;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "unable to decode frame, frameCount=" + this.header.frameCount + " framePointer=" + this.framePointer);
            }
            this.status = 1;
        }
        int i = this.status;
        if (i != 1 && i != 2) {
            int i2 = 0;
            this.status = 0;
            GifFrame gifFrame = this.header.frames.get(this.framePointer);
            int i3 = this.framePointer - 1;
            GifFrame gifFrame2 = i3 >= 0 ? this.header.frames.get(i3) : null;
            if (gifFrame.lct == null) {
                this.act = this.header.gct;
            } else {
                this.act = gifFrame.lct;
                if (this.header.bgIndex == gifFrame.transIndex) {
                    this.header.bgColor = 0;
                }
            }
            if (gifFrame.transparency) {
                int i4 = this.act[gifFrame.transIndex];
                this.act[gifFrame.transIndex] = 0;
                i2 = i4;
            }
            if (this.act == null) {
                String str2 = TAG;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No Valid Color Table");
                }
                this.status = 1;
                return null;
            }
            Bitmap pixels = setPixels(gifFrame, gifFrame2);
            if (gifFrame.transparency) {
                this.act[gifFrame.transIndex] = i2;
            }
            return pixels;
        }
        String str3 = TAG;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.status);
        }
        return null;
    }

    public int read(InputStream inputStream, int i) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i > 0 ? i + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr, 0, 16384);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                Log.w(TAG, "Error reading data from stream", e);
            }
        } else {
            this.status = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(TAG, "Error closing stream", e2);
            }
        }
        return this.status;
    }

    public void clear() {
        this.header = null;
        this.data = null;
        this.mainPixels = null;
        this.mainScratch = null;
        Bitmap bitmap = this.previousImage;
        if (bitmap != null) {
            this.bitmapProvider.release(bitmap);
        }
        this.previousImage = null;
    }

    public void setData(GifHeader gifHeader, byte[] bArr) {
        this.header = gifHeader;
        this.data = bArr;
        this.status = 0;
        this.framePointer = -1;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.rawData = wrap;
        wrap.rewind();
        this.rawData.order(ByteOrder.LITTLE_ENDIAN);
        this.savePrevious = false;
        Iterator<GifFrame> it = gifHeader.frames.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().dispose == 3) {
                this.savePrevious = true;
                break;
            }
        }
        this.mainPixels = new byte[gifHeader.width * gifHeader.height];
        this.mainScratch = new int[gifHeader.width * gifHeader.height];
    }

    private GifHeaderParser getHeaderParser() {
        if (this.parser == null) {
            this.parser = new GifHeaderParser();
        }
        return this.parser;
    }

    public int read(byte[] bArr) {
        this.data = bArr;
        this.header = getHeaderParser().setData(bArr).parseHeader();
        if (bArr != null) {
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            this.rawData = wrap;
            wrap.rewind();
            this.rawData.order(ByteOrder.LITTLE_ENDIAN);
            this.mainPixels = new byte[this.header.width * this.header.height];
            this.mainScratch = new int[this.header.width * this.header.height];
            this.savePrevious = false;
            Iterator<GifFrame> it = this.header.frames.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().dispose == 3) {
                    this.savePrevious = true;
                    break;
                }
            }
        }
        return this.status;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Bitmap setPixels(GifFrame gifFrame, GifFrame gifFrame2) {
        int i;
        int i2;
        Bitmap bitmap;
        int i3 = this.header.width;
        int i4 = this.header.height;
        int[] iArr = this.mainScratch;
        int i5 = 0;
        if (gifFrame2 != null && gifFrame2.dispose > 0) {
            if (gifFrame2.dispose == 2) {
                Arrays.fill(iArr, !gifFrame.transparency ? this.header.bgColor : 0);
            } else if (gifFrame2.dispose == 3 && (bitmap = this.previousImage) != null) {
                i = 2;
                bitmap.getPixels(iArr, 0, i3, 0, 0, i3, i4);
                decodeBitmapData(gifFrame);
                int i6 = 8;
                int i7 = 0;
                int i8 = 1;
                while (i5 < gifFrame.ih) {
                    if (gifFrame.interlace) {
                        if (i7 >= gifFrame.ih) {
                            i8++;
                            if (i8 == i) {
                                i7 = 4;
                            } else if (i8 == 3) {
                                i6 = 4;
                                i7 = 2;
                            } else if (i8 == 4) {
                                i6 = 2;
                                i7 = 1;
                            }
                        }
                        i2 = i7 + i6;
                    } else {
                        i2 = i7;
                        i7 = i5;
                    }
                    int i9 = i7 + gifFrame.iy;
                    if (i9 < this.header.height) {
                        int i10 = i9 * this.header.width;
                        int i11 = gifFrame.ix + i10;
                        int i12 = gifFrame.iw + i11;
                        if (this.header.width + i10 < i12) {
                            i12 = this.header.width + i10;
                        }
                        int i13 = gifFrame.iw * i5;
                        while (i11 < i12) {
                            int i14 = i13 + 1;
                            int i15 = this.act[this.mainPixels[i13] & 255];
                            if (i15 != 0) {
                                iArr[i11] = i15;
                            }
                            i11++;
                            i13 = i14;
                        }
                    }
                    i5++;
                    i7 = i2;
                }
                if (this.savePrevious && (gifFrame.dispose == 0 || gifFrame.dispose == 1)) {
                    if (this.previousImage == null) {
                        this.previousImage = getNextBitmap();
                    }
                    this.previousImage.setPixels(iArr, 0, i3, 0, 0, i3, i4);
                }
                Bitmap nextBitmap = getNextBitmap();
                nextBitmap.setPixels(iArr, 0, i3, 0, 0, i3, i4);
                return nextBitmap;
            }
        }
        i = 2;
        decodeBitmapData(gifFrame);
        int i62 = 8;
        int i72 = 0;
        int i82 = 1;
        while (i5 < gifFrame.ih) {
        }
        if (this.savePrevious) {
            if (this.previousImage == null) {
            }
            this.previousImage.setPixels(iArr, 0, i3, 0, 0, i3, i4);
        }
        Bitmap nextBitmap2 = getNextBitmap();
        nextBitmap2.setPixels(iArr, 0, i3, 0, 0, i3, i4);
        return nextBitmap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b A[LOOP:5: B:59:0x0139->B:60:0x013b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void decodeBitmapData(GifFrame gifFrame) {
        int i;
        short s;
        if (gifFrame != null) {
            this.rawData.position(gifFrame.bufferFrameStart);
        }
        int i2 = gifFrame == null ? this.header.width * this.header.height : gifFrame.ih * gifFrame.iw;
        byte[] bArr = this.mainPixels;
        if (bArr == null || bArr.length < i2) {
            this.mainPixels = new byte[i2];
        }
        if (this.prefix == null) {
            this.prefix = new short[4096];
        }
        if (this.suffix == null) {
            this.suffix = new byte[4096];
        }
        if (this.pixelStack == null) {
            this.pixelStack = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int read = read();
        int i3 = 1;
        int i4 = 1 << read;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = read + 1;
        int i8 = (1 << i7) - 1;
        for (int i9 = 0; i9 < i4; i9++) {
            this.prefix[i9] = 0;
            this.suffix[i9] = (byte) i9;
        }
        int i10 = -1;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            if (i14 >= i2) {
                break;
            }
            int i23 = 3;
            if (i15 == 0) {
                i15 = readBlock();
                if (i15 <= 0) {
                    this.status = 3;
                    break;
                }
                i16 = 0;
            }
            i18 += (this.block[i16] & 255) << i17;
            i17 += 8;
            i16 += i3;
            i15 += i10;
            int i24 = i12;
            int i25 = i11;
            int i26 = i20;
            int i27 = i21;
            while (i17 >= i25) {
                int i28 = i18 & i13;
                i18 >>= i25;
                i17 -= i25;
                if (i28 != i4) {
                    if (i28 > i24) {
                        this.status = i23;
                    } else if (i28 != i5) {
                        int i29 = i7;
                        int i30 = i26;
                        if (i30 == -1) {
                            this.pixelStack[i22] = this.suffix[i28];
                            i26 = i28;
                            i27 = i26;
                            i7 = i29;
                            i22++;
                            i23 = 3;
                            i10 = -1;
                        } else {
                            if (i28 >= i24) {
                                i = i5;
                                this.pixelStack[i22] = (byte) i27;
                                s = i30;
                                i22++;
                            } else {
                                i = i5;
                                s = i28;
                            }
                            while (s >= i4) {
                                this.pixelStack[i22] = this.suffix[s];
                                s = this.prefix[s];
                                i22++;
                                i4 = i4;
                            }
                            int i31 = i4;
                            byte[] bArr2 = this.suffix;
                            int i32 = bArr2[s] & 255;
                            int i33 = i22 + 1;
                            int i34 = i6;
                            byte b = (byte) i32;
                            this.pixelStack[i22] = b;
                            if (i24 < 4096) {
                                this.prefix[i24] = (short) i30;
                                bArr2[i24] = b;
                                i24++;
                                if ((i24 & i13) == 0) {
                                    if (i24 < 4096) {
                                        i25++;
                                        i13 += i24;
                                    }
                                    i22 = i33;
                                    while (i22 > 0) {
                                        i22--;
                                        this.mainPixels[i19] = this.pixelStack[i22];
                                        i14++;
                                        i19++;
                                    }
                                    i26 = i28;
                                    i4 = i31;
                                    i5 = i;
                                    i6 = i34;
                                    i23 = 3;
                                    i10 = -1;
                                    i27 = i32;
                                    i7 = i29;
                                }
                            }
                            i22 = i33;
                            while (i22 > 0) {
                            }
                            i26 = i28;
                            i4 = i31;
                            i5 = i;
                            i6 = i34;
                            i23 = 3;
                            i10 = -1;
                            i27 = i32;
                            i7 = i29;
                        }
                    }
                    i12 = i24;
                    i11 = i25;
                    i20 = i26;
                    i21 = i27;
                    i3 = 1;
                    i10 = -1;
                    break;
                }
                i25 = i7;
                i24 = i6;
                i13 = i8;
                i10 = -1;
                i26 = -1;
            }
            i12 = i24;
            i11 = i25;
            i21 = i27;
            i20 = i26;
            i5 = i5;
            i3 = 1;
        }
        for (int i35 = i19; i35 < i2; i35++) {
            this.mainPixels[i35] = 0;
        }
    }

    private int read() {
        try {
            return this.rawData.get() & 255;
        } catch (Exception unused) {
            this.status = 1;
            return 0;
        }
    }

    private int readBlock() {
        int read = read();
        int i = 0;
        if (read > 0) {
            while (i < read) {
                int i2 = read - i;
                try {
                    this.rawData.get(this.block, i, i2);
                    i += i2;
                } catch (Exception e) {
                    Log.w(TAG, "Error Reading Block", e);
                    this.status = 1;
                }
            }
        }
        return i;
    }

    private Bitmap getNextBitmap() {
        BitmapProvider bitmapProvider = this.bitmapProvider;
        int i = this.header.width;
        int i2 = this.header.height;
        Bitmap.Config config = BITMAP_CONFIG;
        Bitmap obtain = bitmapProvider.obtain(i, i2, config);
        if (obtain == null) {
            obtain = Bitmap.createBitmap(this.header.width, this.header.height, config);
        }
        setAlpha(obtain);
        return obtain;
    }

    private static void setAlpha(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap.setHasAlpha(true);
        }
    }
}