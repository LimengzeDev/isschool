package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public final class Id3Decoder extends SimpleMetadataDecoder {
    private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
    private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
    private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
    private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
    private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
    private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
    private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
    private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
    public static final int ID3_HEADER_LENGTH = 10;
    public static final int ID3_TAG = 4801587;
    private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
    private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
    private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
    private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
    public static final FramePredicate NO_FRAMES_PREDICATE = new FramePredicate() { // from class: com.google.android.exoplayer2.metadata.id3.Id3Decoder$$ExternalSyntheticLambda0
        @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return Id3Decoder.lambda$static$0(i, i2, i3, i4, i5);
        }
    };
    private static final String TAG = "Id3Decoder";
    private final FramePredicate framePredicate;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface FramePredicate {
        boolean evaluate(int majorVersion, int id0, int id1, int id2, int id3);
    }

    private static int delimiterLength(int encodingByte) {
        return (encodingByte == 0 || encodingByte == 3) ? 1 : 2;
    }

    private static String getCharsetName(int encodingByte) {
        return encodingByte != 1 ? encodingByte != 2 ? encodingByte != 3 ? C.ISO88591_NAME : C.UTF8_NAME : "UTF-16BE" : C.UTF16_NAME;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$static$0(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public Id3Decoder() {
        this(null);
    }

    public Id3Decoder(FramePredicate framePredicate) {
        this.framePredicate = framePredicate;
    }

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    protected Metadata decode(MetadataInputBuffer inputBuffer, ByteBuffer buffer) {
        return decode(buffer.array(), buffer.limit());
    }

    public Metadata decode(byte[] data, int size) {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(data, size);
        Id3Header decodeHeader = decodeHeader(parsableByteArray);
        if (decodeHeader == null) {
            return null;
        }
        int position = parsableByteArray.getPosition();
        int i = decodeHeader.majorVersion == 2 ? 6 : 10;
        int i2 = decodeHeader.framesSize;
        if (decodeHeader.isUnsynchronized) {
            i2 = removeUnsynchronization(parsableByteArray, decodeHeader.framesSize);
        }
        parsableByteArray.setLimit(position + i2);
        boolean z = false;
        if (!validateFrames(parsableByteArray, decodeHeader.majorVersion, i, false)) {
            if (decodeHeader.majorVersion != 4 || !validateFrames(parsableByteArray, 4, i, true)) {
                int i3 = decodeHeader.majorVersion;
                StringBuilder sb = new StringBuilder(56);
                sb.append("Failed to validate ID3 tag with majorVersion=");
                sb.append(i3);
                Log.w(TAG, sb.toString());
                return null;
            }
            z = true;
        }
        while (parsableByteArray.bytesLeft() >= i) {
            Id3Frame decodeFrame = decodeFrame(decodeHeader.majorVersion, parsableByteArray, z, i, this.framePredicate);
            if (decodeFrame != null) {
                arrayList.add(decodeFrame);
            }
        }
        return new Metadata(arrayList);
    }

    private static Id3Header decodeHeader(ParsableByteArray data) {
        if (data.bytesLeft() < 10) {
            Log.w(TAG, "Data too short to be an ID3 tag");
            return null;
        }
        int readUnsignedInt24 = data.readUnsignedInt24();
        boolean z = false;
        if (readUnsignedInt24 != 4801587) {
            String valueOf = String.valueOf(String.format("%06X", Integer.valueOf(readUnsignedInt24)));
            Log.w(TAG, valueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(valueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
            return null;
        }
        int readUnsignedByte = data.readUnsignedByte();
        data.skipBytes(1);
        int readUnsignedByte2 = data.readUnsignedByte();
        int readSynchSafeInt = data.readSynchSafeInt();
        if (readUnsignedByte == 2) {
            if ((readUnsignedByte2 & 64) != 0) {
                Log.w(TAG, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (readUnsignedByte == 3) {
            if ((readUnsignedByte2 & 64) != 0) {
                int readInt = data.readInt();
                data.skipBytes(readInt);
                readSynchSafeInt -= readInt + 4;
            }
        } else if (readUnsignedByte != 4) {
            StringBuilder sb = new StringBuilder(57);
            sb.append("Skipped ID3 tag with unsupported majorVersion=");
            sb.append(readUnsignedByte);
            Log.w(TAG, sb.toString());
            return null;
        } else {
            if ((readUnsignedByte2 & 64) != 0) {
                int readSynchSafeInt2 = data.readSynchSafeInt();
                data.skipBytes(readSynchSafeInt2 - 4);
                readSynchSafeInt -= readSynchSafeInt2;
            }
            if ((readUnsignedByte2 & 16) != 0) {
                readSynchSafeInt -= 10;
            }
        }
        if (readUnsignedByte < 4 && (readUnsignedByte2 & 128) != 0) {
            z = true;
        }
        return new Id3Header(readUnsignedByte, z, readSynchSafeInt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if ((r10 & 1) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
        if ((r10 & 128) != 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean validateFrames(ParsableByteArray id3Data, int majorVersion, int frameHeaderSize, boolean unsignedIntFrameSizeHack) {
        int readUnsignedInt24;
        long readUnsignedInt242;
        int i;
        int i2;
        int position = id3Data.getPosition();
        while (true) {
            try {
                boolean z = true;
                if (id3Data.bytesLeft() < frameHeaderSize) {
                    return true;
                }
                if (majorVersion >= 3) {
                    readUnsignedInt24 = id3Data.readInt();
                    readUnsignedInt242 = id3Data.readUnsignedInt();
                    i = id3Data.readUnsignedShort();
                } else {
                    readUnsignedInt24 = id3Data.readUnsignedInt24();
                    readUnsignedInt242 = id3Data.readUnsignedInt24();
                    i = 0;
                }
                if (readUnsignedInt24 == 0 && readUnsignedInt242 == 0 && i == 0) {
                    return true;
                }
                if (majorVersion == 4 && !unsignedIntFrameSizeHack) {
                    if ((8421504 & readUnsignedInt242) != 0) {
                        return false;
                    }
                    readUnsignedInt242 = (((readUnsignedInt242 >> 24) & 255) << 21) | (readUnsignedInt242 & 255) | (((readUnsignedInt242 >> 8) & 255) << 7) | (((readUnsignedInt242 >> 16) & 255) << 14);
                }
                if (majorVersion == 4) {
                    i2 = (i & 64) != 0 ? 1 : 0;
                } else {
                    if (majorVersion == 3) {
                        i2 = (i & 32) != 0 ? 1 : 0;
                    } else {
                        i2 = 0;
                    }
                    z = false;
                    if (z) {
                        i2 += 4;
                    }
                    if (readUnsignedInt242 < i2) {
                        return false;
                    }
                    if (id3Data.bytesLeft() < readUnsignedInt242) {
                        return false;
                    }
                    id3Data.skipBytes((int) readUnsignedInt242);
                }
            } finally {
                id3Data.setPosition(position);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0190, code lost:
        if (r13 == 67) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Id3Frame decodeFrame(int majorVersion, ParsableByteArray id3Data, boolean unsignedIntFrameSizeHack, int frameHeaderSize, FramePredicate framePredicate) {
        int readUnsignedInt24;
        String str;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Id3Frame decodeBinaryFrame;
        int readUnsignedByte = id3Data.readUnsignedByte();
        int readUnsignedByte2 = id3Data.readUnsignedByte();
        int readUnsignedByte3 = id3Data.readUnsignedByte();
        int readUnsignedByte4 = majorVersion >= 3 ? id3Data.readUnsignedByte() : 0;
        if (majorVersion == 4) {
            readUnsignedInt24 = id3Data.readUnsignedIntToInt();
            if (!unsignedIntFrameSizeHack) {
                readUnsignedInt24 = (((readUnsignedInt24 >> 24) & 255) << 21) | (readUnsignedInt24 & 255) | (((readUnsignedInt24 >> 8) & 255) << 7) | (((readUnsignedInt24 >> 16) & 255) << 14);
            }
        } else if (majorVersion == 3) {
            readUnsignedInt24 = id3Data.readUnsignedIntToInt();
        } else {
            readUnsignedInt24 = id3Data.readUnsignedInt24();
        }
        int i3 = readUnsignedInt24;
        int readUnsignedShort = majorVersion >= 3 ? id3Data.readUnsignedShort() : 0;
        if (readUnsignedByte == 0 && readUnsignedByte2 == 0 && readUnsignedByte3 == 0 && readUnsignedByte4 == 0 && i3 == 0 && readUnsignedShort == 0) {
            id3Data.setPosition(id3Data.limit());
            return null;
        }
        int position = id3Data.getPosition() + i3;
        if (position > id3Data.limit()) {
            Log.w(TAG, "Frame size exceeds remaining tag data");
            id3Data.setPosition(id3Data.limit());
            return null;
        }
        if (framePredicate != null) {
            str = TAG;
            i = position;
            i2 = readUnsignedShort;
            if (!framePredicate.evaluate(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4)) {
                id3Data.setPosition(i);
                return null;
            }
        } else {
            str = TAG;
            i = position;
            i2 = readUnsignedShort;
        }
        if (majorVersion == 3) {
            int i4 = i2;
            z2 = (i4 & 128) != 0;
            z3 = (i4 & 64) != 0;
            z = (i4 & 32) != 0;
            z5 = z2;
            z4 = false;
        } else {
            int i5 = i2;
            if (majorVersion == 4) {
                boolean z6 = (i5 & 64) != 0;
                boolean z7 = (i5 & 8) != 0;
                boolean z8 = (i5 & 4) != 0;
                z4 = (i5 & 2) != 0;
                boolean z9 = (i5 & 1) != 0;
                z = z6;
                z2 = z9;
                z5 = z7;
                z3 = z8;
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
            }
        }
        if (z5 || z3) {
            Log.w(str, "Skipping unsupported compressed or encrypted frame");
            id3Data.setPosition(i);
            return null;
        }
        if (z) {
            i3--;
            id3Data.skipBytes(1);
        }
        if (z2) {
            i3 -= 4;
            id3Data.skipBytes(4);
        }
        if (z4) {
            i3 = removeUnsynchronization(id3Data, i3);
        }
        try {
            try {
                if (readUnsignedByte == 84 && readUnsignedByte2 == 88 && readUnsignedByte3 == 88 && (majorVersion == 2 || readUnsignedByte4 == 88)) {
                    decodeBinaryFrame = decodeTxxxFrame(id3Data, i3);
                } else if (readUnsignedByte == 84) {
                    decodeBinaryFrame = decodeTextInformationFrame(id3Data, i3, getFrameId(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
                } else if (readUnsignedByte == 87 && readUnsignedByte2 == 88 && readUnsignedByte3 == 88 && (majorVersion == 2 || readUnsignedByte4 == 88)) {
                    decodeBinaryFrame = decodeWxxxFrame(id3Data, i3);
                } else if (readUnsignedByte == 87) {
                    decodeBinaryFrame = decodeUrlLinkFrame(id3Data, i3, getFrameId(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
                } else if (readUnsignedByte == 80 && readUnsignedByte2 == 82 && readUnsignedByte3 == 73 && readUnsignedByte4 == 86) {
                    decodeBinaryFrame = decodePrivFrame(id3Data, i3);
                } else if (readUnsignedByte == 71 && readUnsignedByte2 == 69 && readUnsignedByte3 == 79 && (readUnsignedByte4 == 66 || majorVersion == 2)) {
                    decodeBinaryFrame = decodeGeobFrame(id3Data, i3);
                } else if (majorVersion == 2) {
                    if (readUnsignedByte == 80 && readUnsignedByte2 == 73 && readUnsignedByte3 == 67) {
                        decodeBinaryFrame = decodeApicFrame(id3Data, i3, majorVersion);
                    }
                    if (readUnsignedByte != 67 && readUnsignedByte2 == 79 && readUnsignedByte3 == 77 && (readUnsignedByte4 == 77 || majorVersion == 2)) {
                        decodeBinaryFrame = decodeCommentFrame(id3Data, i3);
                    } else if (readUnsignedByte != 67 && readUnsignedByte2 == 72 && readUnsignedByte3 == 65 && readUnsignedByte4 == 80) {
                        decodeBinaryFrame = decodeChapterFrame(id3Data, i3, majorVersion, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
                    } else if (readUnsignedByte != 67 && readUnsignedByte2 == 84 && readUnsignedByte3 == 79 && readUnsignedByte4 == 67) {
                        decodeBinaryFrame = decodeChapterTOCFrame(id3Data, i3, majorVersion, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
                    } else if (readUnsignedByte != 77 && readUnsignedByte2 == 76 && readUnsignedByte3 == 76 && readUnsignedByte4 == 84) {
                        decodeBinaryFrame = decodeMlltFrame(id3Data, i3);
                    } else {
                        decodeBinaryFrame = decodeBinaryFrame(id3Data, i3, getFrameId(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
                    }
                } else {
                    if (readUnsignedByte == 65) {
                        if (readUnsignedByte2 == 80) {
                            if (readUnsignedByte3 == 73) {
                            }
                        }
                    }
                    if (readUnsignedByte != 67) {
                    }
                    if (readUnsignedByte != 67) {
                    }
                    if (readUnsignedByte != 67) {
                    }
                    if (readUnsignedByte != 77) {
                    }
                    decodeBinaryFrame = decodeBinaryFrame(id3Data, i3, getFrameId(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
                }
                if (decodeBinaryFrame == null) {
                    String frameId = getFrameId(majorVersion, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4);
                    StringBuilder sb = new StringBuilder(String.valueOf(frameId).length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(frameId);
                    sb.append(", frameSize=");
                    sb.append(i3);
                    Log.w(str, sb.toString());
                }
                id3Data.setPosition(i);
                return decodeBinaryFrame;
            } catch (UnsupportedEncodingException unused) {
                Log.w(str, "Unsupported character encoding");
                id3Data.setPosition(i);
                return null;
            }
        } catch (Throwable th) {
            id3Data.setPosition(i);
            throw th;
        }
    }

    private static TextInformationFrame decodeTxxxFrame(ParsableByteArray id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        int i = frameSize - 1;
        byte[] bArr = new byte[i];
        id3Data.readBytes(bArr, 0, i);
        int indexOfEos = indexOfEos(bArr, 0, readUnsignedByte);
        String str = new String(bArr, 0, indexOfEos, charsetName);
        int delimiterLength = indexOfEos + delimiterLength(readUnsignedByte);
        return new TextInformationFrame("TXXX", str, decodeStringIfValid(bArr, delimiterLength, indexOfEos(bArr, delimiterLength, readUnsignedByte), charsetName));
    }

    private static TextInformationFrame decodeTextInformationFrame(ParsableByteArray id3Data, int frameSize, String id) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        int i = frameSize - 1;
        byte[] bArr = new byte[i];
        id3Data.readBytes(bArr, 0, i);
        return new TextInformationFrame(id, null, new String(bArr, 0, indexOfEos(bArr, 0, readUnsignedByte), charsetName));
    }

    private static UrlLinkFrame decodeWxxxFrame(ParsableByteArray id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        int i = frameSize - 1;
        byte[] bArr = new byte[i];
        id3Data.readBytes(bArr, 0, i);
        int indexOfEos = indexOfEos(bArr, 0, readUnsignedByte);
        String str = new String(bArr, 0, indexOfEos, charsetName);
        int delimiterLength = indexOfEos + delimiterLength(readUnsignedByte);
        return new UrlLinkFrame("WXXX", str, decodeStringIfValid(bArr, delimiterLength, indexOfZeroByte(bArr, delimiterLength), C.ISO88591_NAME));
    }

    private static UrlLinkFrame decodeUrlLinkFrame(ParsableByteArray id3Data, int frameSize, String id) throws UnsupportedEncodingException {
        byte[] bArr = new byte[frameSize];
        id3Data.readBytes(bArr, 0, frameSize);
        return new UrlLinkFrame(id, null, new String(bArr, 0, indexOfZeroByte(bArr, 0), C.ISO88591_NAME));
    }

    private static PrivFrame decodePrivFrame(ParsableByteArray id3Data, int frameSize) throws UnsupportedEncodingException {
        byte[] bArr = new byte[frameSize];
        id3Data.readBytes(bArr, 0, frameSize);
        int indexOfZeroByte = indexOfZeroByte(bArr, 0);
        return new PrivFrame(new String(bArr, 0, indexOfZeroByte, C.ISO88591_NAME), copyOfRangeIfValid(bArr, indexOfZeroByte + 1, frameSize));
    }

    private static GeobFrame decodeGeobFrame(ParsableByteArray id3Data, int frameSize) throws UnsupportedEncodingException {
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        int i = frameSize - 1;
        byte[] bArr = new byte[i];
        id3Data.readBytes(bArr, 0, i);
        int indexOfZeroByte = indexOfZeroByte(bArr, 0);
        String str = new String(bArr, 0, indexOfZeroByte, C.ISO88591_NAME);
        int i2 = indexOfZeroByte + 1;
        int indexOfEos = indexOfEos(bArr, i2, readUnsignedByte);
        String decodeStringIfValid = decodeStringIfValid(bArr, i2, indexOfEos, charsetName);
        int delimiterLength = indexOfEos + delimiterLength(readUnsignedByte);
        int indexOfEos2 = indexOfEos(bArr, delimiterLength, readUnsignedByte);
        return new GeobFrame(str, decodeStringIfValid, decodeStringIfValid(bArr, delimiterLength, indexOfEos2, charsetName), copyOfRangeIfValid(bArr, indexOfEos2 + delimiterLength(readUnsignedByte), i));
    }

    private static ApicFrame decodeApicFrame(ParsableByteArray id3Data, int frameSize, int majorVersion) throws UnsupportedEncodingException {
        int indexOfZeroByte;
        String str;
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        int i = frameSize - 1;
        byte[] bArr = new byte[i];
        id3Data.readBytes(bArr, 0, i);
        if (majorVersion == 2) {
            String valueOf = String.valueOf(Ascii.toLowerCase(new String(bArr, 0, 3, C.ISO88591_NAME)));
            str = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
            if ("image/jpg".equals(str)) {
                str = MimeTypes.IMAGE_JPEG;
            }
            indexOfZeroByte = 2;
        } else {
            indexOfZeroByte = indexOfZeroByte(bArr, 0);
            String lowerCase = Ascii.toLowerCase(new String(bArr, 0, indexOfZeroByte, C.ISO88591_NAME));
            if (lowerCase.indexOf(47) == -1) {
                String valueOf2 = String.valueOf(lowerCase);
                if (valueOf2.length() != 0) {
                    str = "image/".concat(valueOf2);
                } else {
                    lowerCase = new String("image/");
                }
            }
            str = lowerCase;
        }
        int i2 = bArr[indexOfZeroByte + 1] & UnsignedBytes.MAX_VALUE;
        int i3 = indexOfZeroByte + 2;
        int indexOfEos = indexOfEos(bArr, i3, readUnsignedByte);
        return new ApicFrame(str, new String(bArr, i3, indexOfEos - i3, charsetName), i2, copyOfRangeIfValid(bArr, indexOfEos + delimiterLength(readUnsignedByte), i));
    }

    private static CommentFrame decodeCommentFrame(ParsableByteArray id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 4) {
            return null;
        }
        int readUnsignedByte = id3Data.readUnsignedByte();
        String charsetName = getCharsetName(readUnsignedByte);
        byte[] bArr = new byte[3];
        id3Data.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i = frameSize - 4;
        byte[] bArr2 = new byte[i];
        id3Data.readBytes(bArr2, 0, i);
        int indexOfEos = indexOfEos(bArr2, 0, readUnsignedByte);
        String str2 = new String(bArr2, 0, indexOfEos, charsetName);
        int delimiterLength = indexOfEos + delimiterLength(readUnsignedByte);
        return new CommentFrame(str, str2, decodeStringIfValid(bArr2, delimiterLength, indexOfEos(bArr2, delimiterLength, readUnsignedByte), charsetName));
    }

    private static ChapterFrame decodeChapterFrame(ParsableByteArray id3Data, int frameSize, int majorVersion, boolean unsignedIntFrameSizeHack, int frameHeaderSize, FramePredicate framePredicate) throws UnsupportedEncodingException {
        int position = id3Data.getPosition();
        int indexOfZeroByte = indexOfZeroByte(id3Data.getData(), position);
        String str = new String(id3Data.getData(), position, indexOfZeroByte - position, C.ISO88591_NAME);
        id3Data.setPosition(indexOfZeroByte + 1);
        int readInt = id3Data.readInt();
        int readInt2 = id3Data.readInt();
        long readUnsignedInt = id3Data.readUnsignedInt();
        long j = readUnsignedInt == 4294967295L ? -1L : readUnsignedInt;
        long readUnsignedInt2 = id3Data.readUnsignedInt();
        long j2 = readUnsignedInt2 == 4294967295L ? -1L : readUnsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i = position + frameSize;
        while (id3Data.getPosition() < i) {
            Id3Frame decodeFrame = decodeFrame(majorVersion, id3Data, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            if (decodeFrame != null) {
                arrayList.add(decodeFrame);
            }
        }
        return new ChapterFrame(str, readInt, readInt2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static ChapterTocFrame decodeChapterTOCFrame(ParsableByteArray id3Data, int frameSize, int majorVersion, boolean unsignedIntFrameSizeHack, int frameHeaderSize, FramePredicate framePredicate) throws UnsupportedEncodingException {
        int position = id3Data.getPosition();
        int indexOfZeroByte = indexOfZeroByte(id3Data.getData(), position);
        String str = new String(id3Data.getData(), position, indexOfZeroByte - position, C.ISO88591_NAME);
        id3Data.setPosition(indexOfZeroByte + 1);
        int readUnsignedByte = id3Data.readUnsignedByte();
        boolean z = (readUnsignedByte & 2) != 0;
        boolean z2 = (readUnsignedByte & 1) != 0;
        int readUnsignedByte2 = id3Data.readUnsignedByte();
        String[] strArr = new String[readUnsignedByte2];
        for (int i = 0; i < readUnsignedByte2; i++) {
            int position2 = id3Data.getPosition();
            int indexOfZeroByte2 = indexOfZeroByte(id3Data.getData(), position2);
            strArr[i] = new String(id3Data.getData(), position2, indexOfZeroByte2 - position2, C.ISO88591_NAME);
            id3Data.setPosition(indexOfZeroByte2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i2 = position + frameSize;
        while (id3Data.getPosition() < i2) {
            Id3Frame decodeFrame = decodeFrame(majorVersion, id3Data, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            if (decodeFrame != null) {
                arrayList.add(decodeFrame);
            }
        }
        return new ChapterTocFrame(str, z, z2, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static MlltFrame decodeMlltFrame(ParsableByteArray id3Data, int frameSize) {
        int readUnsignedShort = id3Data.readUnsignedShort();
        int readUnsignedInt24 = id3Data.readUnsignedInt24();
        int readUnsignedInt242 = id3Data.readUnsignedInt24();
        int readUnsignedByte = id3Data.readUnsignedByte();
        int readUnsignedByte2 = id3Data.readUnsignedByte();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.reset(id3Data);
        int i = ((frameSize - 10) * 8) / (readUnsignedByte + readUnsignedByte2);
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int readBits = parsableBitArray.readBits(readUnsignedByte);
            int readBits2 = parsableBitArray.readBits(readUnsignedByte2);
            iArr[i2] = readBits;
            iArr2[i2] = readBits2;
        }
        return new MlltFrame(readUnsignedShort, readUnsignedInt24, readUnsignedInt242, iArr, iArr2);
    }

    private static BinaryFrame decodeBinaryFrame(ParsableByteArray id3Data, int frameSize, String id) {
        byte[] bArr = new byte[frameSize];
        id3Data.readBytes(bArr, 0, frameSize);
        return new BinaryFrame(id, bArr);
    }

    private static int removeUnsynchronization(ParsableByteArray data, int length) {
        byte[] data2 = data.getData();
        int position = data.getPosition();
        int i = position;
        while (true) {
            int i2 = i + 1;
            if (i2 >= position + length) {
                return length;
            }
            if ((data2[i] & UnsignedBytes.MAX_VALUE) == 255 && data2[i2] == 0) {
                System.arraycopy(data2, i + 2, data2, i2, (length - (i - position)) - 2);
                length--;
            }
            i = i2;
        }
    }

    private static String getFrameId(int majorVersion, int frameId0, int frameId1, int frameId2, int frameId3) {
        return majorVersion == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(frameId0), Integer.valueOf(frameId1), Integer.valueOf(frameId2)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(frameId0), Integer.valueOf(frameId1), Integer.valueOf(frameId2), Integer.valueOf(frameId3));
    }

    private static int indexOfEos(byte[] data, int fromIndex, int encoding) {
        int indexOfZeroByte = indexOfZeroByte(data, fromIndex);
        if (encoding == 0 || encoding == 3) {
            return indexOfZeroByte;
        }
        while (indexOfZeroByte < data.length - 1) {
            if ((indexOfZeroByte - fromIndex) % 2 == 0 && data[indexOfZeroByte + 1] == 0) {
                return indexOfZeroByte;
            }
            indexOfZeroByte = indexOfZeroByte(data, indexOfZeroByte + 1);
        }
        return data.length;
    }

    private static int indexOfZeroByte(byte[] data, int fromIndex) {
        while (fromIndex < data.length) {
            if (data[fromIndex] == 0) {
                return fromIndex;
            }
            fromIndex++;
        }
        return data.length;
    }

    private static byte[] copyOfRangeIfValid(byte[] data, int from, int to) {
        if (to <= from) {
            return Util.EMPTY_BYTE_ARRAY;
        }
        return Arrays.copyOfRange(data, from, to);
    }

    private static String decodeStringIfValid(byte[] data, int from, int to, String charsetName) throws UnsupportedEncodingException {
        return (to <= from || to > data.length) ? "" : new String(data, from, to - from, charsetName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Id3Header {
        private final int framesSize;
        private final boolean isUnsynchronized;
        private final int majorVersion;

        public Id3Header(int majorVersion, boolean isUnsynchronized, int framesSize) {
            this.majorVersion = majorVersion;
            this.isUnsynchronized = isUnsynchronized;
            this.framesSize = framesSize;
        }
    }
}