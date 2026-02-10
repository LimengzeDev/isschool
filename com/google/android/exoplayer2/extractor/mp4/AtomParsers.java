package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
public final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    private static int getTrackTypeForHdlr(int hdlr) {
        if (hdlr == TYPE_soun) {
            return 1;
        }
        if (hdlr == TYPE_vide) {
            return 2;
        }
        if (hdlr == TYPE_text || hdlr == TYPE_sbtl || hdlr == TYPE_subt || hdlr == TYPE_clcp) {
            return 3;
        }
        return hdlr == 1835365473 ? 5 : -1;
    }

    public static List<TrackSampleTable> parseTraks(Atom.ContainerAtom moov, GaplessInfoHolder gaplessInfoHolder, long duration, DrmInitData drmInitData, boolean ignoreEditLists, boolean isQuickTime, Function<Track, Track> modifyTrackFunction) throws ParserException {
        Track apply;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < moov.containerChildren.size(); i++) {
            Atom.ContainerAtom containerAtom = moov.containerChildren.get(i);
            if (containerAtom.type == 1953653099 && (apply = modifyTrackFunction.apply(parseTrak(containerAtom, (Atom.LeafAtom) Assertions.checkNotNull(moov.getLeafAtomOfType(Atom.TYPE_mvhd)), duration, drmInitData, ignoreEditLists, isQuickTime))) != null) {
                arrayList.add(parseStbl(apply, (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom.getContainerAtomOfType(Atom.TYPE_mdia))).getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> parseUdta(Atom.LeafAtom udtaAtom) {
        ParsableByteArray parsableByteArray = udtaAtom.data;
        parsableByteArray.setPosition(8);
        Metadata metadata = null;
        Metadata metadata2 = null;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int readInt = parsableByteArray.readInt();
            int readInt2 = parsableByteArray.readInt();
            if (readInt2 == 1835365473) {
                parsableByteArray.setPosition(position);
                metadata = parseUdtaMeta(parsableByteArray, position + readInt);
            } else if (readInt2 == 1936553057) {
                parsableByteArray.setPosition(position);
                metadata2 = parseSmta(parsableByteArray, position + readInt);
            }
            parsableByteArray.setPosition(position + readInt);
        }
        return Pair.create(metadata, metadata2);
    }

    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom meta) {
        Atom.LeafAtom leafAtomOfType = meta.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = meta.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = meta.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int readInt = parsableByteArray.readInt();
        String[] strArr = new String[readInt];
        for (int i = 0; i < readInt; i++) {
            int readInt2 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i] = parsableByteArray.readString(readInt2 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int readInt3 = parsableByteArray2.readInt();
            int readInt4 = parsableByteArray2.readInt() - 1;
            if (readInt4 >= 0 && readInt4 < readInt) {
                MdtaMetadataEntry parseMdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + readInt3, strArr[readInt4]);
                if (parseMdtaMetadataEntryFromIlst != null) {
                    arrayList.add(parseMdtaMetadataEntryFromIlst);
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(readInt4);
                Log.w(TAG, sb.toString());
            }
            parsableByteArray2.setPosition(position + readInt3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray meta) {
        int position = meta.getPosition();
        meta.skipBytes(4);
        if (meta.readInt() != 1751411826) {
            position += 4;
        }
        meta.setPosition(position);
    }

    private static Track parseTrak(Atom.ContainerAtom trak, Atom.LeafAtom mvhd, long duration, DrmInitData drmInitData, boolean ignoreEditLists, boolean isQuickTime) throws ParserException {
        Atom.LeafAtom leafAtom;
        long j;
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType;
        Pair<long[], long[]> parseEdts;
        Atom.ContainerAtom containerAtom = (Atom.ContainerAtom) Assertions.checkNotNull(trak.getContainerAtomOfType(Atom.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData parseTkhd = parseTkhd(((Atom.LeafAtom) Assertions.checkNotNull(trak.getLeafAtomOfType(Atom.TYPE_tkhd))).data);
        long j2 = C.TIME_UNSET;
        if (duration == C.TIME_UNSET) {
            leafAtom = mvhd;
            j = parseTkhd.duration;
        } else {
            leafAtom = mvhd;
            j = duration;
        }
        long parseMvhd = parseMvhd(leafAtom.data);
        if (j != C.TIME_UNSET) {
            j2 = Util.scaleLargeTimestamp(j, 1000000L, parseMvhd);
        }
        long j3 = j2;
        Pair<Long, String> parseMdhd = parseMdhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_mdhd))).data);
        StsdData parseStsd = parseStsd(((Atom.LeafAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom.getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl))).getLeafAtomOfType(Atom.TYPE_stsd))).data, parseTkhd.id, parseTkhd.rotationDegrees, (String) parseMdhd.second, drmInitData, isQuickTime);
        if (ignoreEditLists || (containerAtomOfType = trak.getContainerAtomOfType(Atom.TYPE_edts)) == null || (parseEdts = parseEdts(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            jArr2 = (long[]) parseEdts.second;
            jArr = (long[]) parseEdts.first;
        }
        if (parseStsd.format == null) {
            return null;
        }
        return new Track(parseTkhd.id, trackTypeForHdlr, ((Long) parseMdhd.first).longValue(), parseMvhd, j3, parseStsd.format, parseStsd.requiredSampleTransformation, parseStsd.trackEncryptionBoxes, parseStsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom stblAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int i;
        int i2;
        int i3;
        int fixedSampleSize;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        Track track2;
        int i10;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i11;
        int i12;
        long j;
        long[] jArr2;
        int i13;
        int i14;
        int i15;
        int[] iArr3;
        long j2;
        int i16;
        int i17;
        boolean z4;
        int[] iArr4;
        int[] iArr5;
        long[] jArr3;
        int[] iArr6;
        int[] iArr7;
        int i18;
        int i19;
        Atom.LeafAtom leafAtomOfType = stblAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType, track.format);
        } else {
            Atom.LeafAtom leafAtomOfType2 = stblAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomOfType3 = stblAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = (Atom.LeafAtom) Assertions.checkNotNull(stblAtom.getLeafAtomOfType(Atom.TYPE_co64));
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.checkNotNull(stblAtom.getLeafAtomOfType(Atom.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.checkNotNull(stblAtom.getLeafAtomOfType(Atom.TYPE_stts))).data;
        Atom.LeafAtom leafAtomOfType4 = stblAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = stblAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int readUnsignedIntToInt = parsableByteArray3.readUnsignedIntToInt() - 1;
        int readUnsignedIntToInt2 = parsableByteArray3.readUnsignedIntToInt();
        int readUnsignedIntToInt3 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            i = parsableByteArray5.readUnsignedIntToInt();
        } else {
            i = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            i2 = parsableByteArray4.readUnsignedIntToInt();
            if (i2 > 0) {
                i3 = parsableByteArray4.readUnsignedIntToInt() - 1;
                fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
                String str = track.format.sampleMimeType;
                if (fixedSampleSize == -1 && ((MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && readUnsignedIntToInt == 0 && i == 0 && i2 == 0)) {
                    i4 = i2;
                    z2 = true;
                } else {
                    i4 = i2;
                    z2 = false;
                }
                if (!z2) {
                    long[] jArr4 = new long[chunkIterator.length];
                    int[] iArr8 = new int[chunkIterator.length];
                    while (chunkIterator.moveNext()) {
                        jArr4[chunkIterator.index] = chunkIterator.offset;
                        iArr8[chunkIterator.index] = chunkIterator.numSamples;
                    }
                    FixedSampleSizeRechunker.Results rechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr4, iArr8, readUnsignedIntToInt3);
                    long[] jArr5 = rechunk.offsets;
                    int[] iArr9 = rechunk.sizes;
                    int i20 = rechunk.maximumSize;
                    long[] jArr6 = rechunk.timestamps;
                    int[] iArr10 = rechunk.flags;
                    long j3 = rechunk.duration;
                    i12 = sampleCount;
                    jArr = jArr5;
                    iArr = iArr9;
                    i11 = i20;
                    jArr2 = jArr6;
                    iArr2 = iArr10;
                    j = j3;
                    track2 = track;
                } else {
                    long[] jArr7 = new long[sampleCount];
                    int[] iArr11 = new int[sampleCount];
                    long[] jArr8 = new long[sampleCount];
                    int[] iArr12 = new int[sampleCount];
                    int i21 = i3;
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    int i27 = i;
                    int i28 = readUnsignedIntToInt3;
                    int i29 = readUnsignedIntToInt2;
                    int i30 = readUnsignedIntToInt;
                    int i31 = i4;
                    while (true) {
                        i5 = i30;
                        if (i22 >= sampleCount) {
                            i6 = i29;
                            i7 = i24;
                            i8 = i25;
                            break;
                        }
                        long j6 = j5;
                        int i32 = i25;
                        boolean z5 = true;
                        while (i32 == 0) {
                            z5 = chunkIterator.moveNext();
                            if (!z5) {
                                break;
                            }
                            int i33 = i29;
                            long j7 = chunkIterator.offset;
                            i32 = chunkIterator.numSamples;
                            j6 = j7;
                            i29 = i33;
                            i28 = i28;
                            sampleCount = sampleCount;
                        }
                        int i34 = sampleCount;
                        i6 = i29;
                        int i35 = i28;
                        if (!z5) {
                            Log.w(TAG, "Unexpected end of chunk data");
                            jArr7 = Arrays.copyOf(jArr7, i22);
                            iArr11 = Arrays.copyOf(iArr11, i22);
                            jArr8 = Arrays.copyOf(jArr8, i22);
                            iArr12 = Arrays.copyOf(iArr12, i22);
                            sampleCount = i22;
                            i7 = i24;
                            i8 = i32;
                            break;
                        }
                        if (parsableByteArray5 != null) {
                            while (i26 == 0 && i27 > 0) {
                                i26 = parsableByteArray5.readUnsignedIntToInt();
                                i24 = parsableByteArray5.readInt();
                                i27--;
                            }
                            i26--;
                        }
                        int i36 = i24;
                        jArr7[i22] = j6;
                        iArr11[i22] = stz2SampleSizeBox.readNextSampleSize();
                        if (iArr11[i22] > i23) {
                            i23 = iArr11[i22];
                        }
                        jArr8[i22] = j4 + i36;
                        iArr12[i22] = parsableByteArray4 == null ? 1 : 0;
                        if (i22 == i21) {
                            iArr12[i22] = 1;
                            i31--;
                            if (i31 > 0) {
                                i21 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                            }
                        }
                        int i37 = i21;
                        j4 += i35;
                        int i38 = i6 - 1;
                        if (i38 != 0 || i5 <= 0) {
                            i13 = i35;
                            i14 = i5;
                        } else {
                            i38 = parsableByteArray3.readUnsignedIntToInt();
                            i13 = parsableByteArray3.readInt();
                            i14 = i5 - 1;
                        }
                        int i39 = i38;
                        i25 = i32 - 1;
                        i22++;
                        j5 = j6 + iArr11[i22];
                        i21 = i37;
                        i28 = i13;
                        sampleCount = i34;
                        i24 = i36;
                        i30 = i14;
                        i29 = i39;
                    }
                    long j8 = j4 + i7;
                    if (parsableByteArray5 != null) {
                        while (i27 > 0) {
                            if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                                z3 = false;
                                break;
                            }
                            parsableByteArray5.readInt();
                            i27--;
                        }
                    }
                    z3 = true;
                    if (i31 == 0 && i6 == 0 && i8 == 0 && i5 == 0) {
                        i9 = i26;
                        if (i9 == 0 && z3) {
                            track2 = track;
                            i10 = sampleCount;
                            jArr = jArr7;
                            iArr = iArr11;
                            iArr2 = iArr12;
                            i11 = i23;
                            i12 = i10;
                            j = j8;
                            jArr2 = jArr8;
                        }
                    } else {
                        i9 = i26;
                    }
                    track2 = track;
                    int i40 = track2.id;
                    String str2 = !z3 ? ", ctts invalid" : "";
                    i10 = sampleCount;
                    StringBuilder sb = new StringBuilder(str2.length() + NET_DVR_LOG_TYPE.MINOR_LOCAL_REB_RAID);
                    sb.append("Inconsistent stbl box for track ");
                    sb.append(i40);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i31);
                    sb.append(", remainingSamplesAtTimestampDelta ");
                    sb.append(i6);
                    sb.append(", remainingSamplesInChunk ");
                    sb.append(i8);
                    sb.append(", remainingTimestampDeltaChanges ");
                    sb.append(i5);
                    sb.append(", remainingSamplesAtTimestampOffset ");
                    sb.append(i9);
                    sb.append(str2);
                    Log.w(TAG, sb.toString());
                    jArr = jArr7;
                    iArr = iArr11;
                    iArr2 = iArr12;
                    i11 = i23;
                    i12 = i10;
                    j = j8;
                    jArr2 = jArr8;
                }
                long scaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
                if (track2.editListDurations != null) {
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                    return new TrackSampleTable(track, jArr, iArr, i11, jArr2, iArr2, scaleLargeTimestamp);
                }
                if (track2.editListDurations.length == 1 && track2.type == 1 && jArr2.length >= 2) {
                    long j9 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                    long scaleLargeTimestamp2 = j9 + Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale);
                    i15 = i12;
                    if (canApplyEditWithGaplessInfo(jArr2, j, j9, scaleLargeTimestamp2)) {
                        long scaleLargeTimestamp3 = Util.scaleLargeTimestamp(j9 - jArr2[0], track2.format.sampleRate, track2.timescale);
                        iArr3 = iArr2;
                        j2 = j;
                        long scaleLargeTimestamp4 = Util.scaleLargeTimestamp(j - scaleLargeTimestamp2, track2.format.sampleRate, track2.timescale);
                        if ((scaleLargeTimestamp3 != 0 || scaleLargeTimestamp4 != 0) && scaleLargeTimestamp3 <= 2147483647L && scaleLargeTimestamp4 <= 2147483647L) {
                            gaplessInfoHolder.encoderDelay = (int) scaleLargeTimestamp3;
                            gaplessInfoHolder.encoderPadding = (int) scaleLargeTimestamp4;
                            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                            return new TrackSampleTable(track, jArr, iArr, i11, jArr2, iArr3, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                        }
                        if (track2.editListDurations.length != 1 && track2.editListDurations[0] == 0) {
                            long j10 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                            for (int i41 = 0; i41 < jArr2.length; i41++) {
                                jArr2[i41] = Util.scaleLargeTimestamp(jArr2[i41] - j10, 1000000L, track2.timescale);
                            }
                            return new TrackSampleTable(track, jArr, iArr, i11, jArr2, iArr3, Util.scaleLargeTimestamp(j2 - j10, 1000000L, track2.timescale));
                        }
                        boolean z6 = track2.type != 1;
                        int[] iArr13 = new int[track2.editListDurations.length];
                        int[] iArr14 = new int[track2.editListDurations.length];
                        long[] jArr9 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
                        i16 = 0;
                        boolean z7 = false;
                        int i42 = 0;
                        int i43 = 0;
                        while (i16 < track2.editListDurations.length) {
                            long j11 = jArr9[i16];
                            if (j11 != -1) {
                                i18 = i11;
                                int i44 = i43;
                                iArr7 = iArr;
                                long scaleLargeTimestamp5 = Util.scaleLargeTimestamp(track2.editListDurations[i16], track2.timescale, track2.movieTimescale);
                                iArr13[i16] = Util.binarySearchFloor(jArr2, j11, true, true);
                                iArr14[i16] = Util.binarySearchCeil(jArr2, j11 + scaleLargeTimestamp5, z6, false);
                                while (iArr13[i16] < iArr14[i16] && (iArr3[iArr13[i16]] & 1) == 0) {
                                    iArr13[i16] = iArr13[i16] + 1;
                                }
                                i42 += iArr14[i16] - iArr13[i16];
                                boolean z8 = (i44 != iArr13[i16]) | z7;
                                i19 = iArr14[i16];
                                z7 = z8;
                            } else {
                                iArr7 = iArr;
                                i18 = i11;
                                i19 = i43;
                            }
                            i16++;
                            i43 = i19;
                            i11 = i18;
                            iArr = iArr7;
                        }
                        int[] iArr15 = iArr;
                        int i45 = i11;
                        i17 = 0;
                        z4 = z7 | (i42 != i15);
                        long[] jArr10 = !z4 ? new long[i42] : jArr;
                        int[] iArr16 = !z4 ? new int[i42] : iArr15;
                        if (z4) {
                            i45 = 0;
                        }
                        int[] iArr17 = !z4 ? new int[i42] : iArr3;
                        long[] jArr11 = new long[i42];
                        long j12 = 0;
                        int i46 = 0;
                        while (i17 < track2.editListDurations.length) {
                            long j13 = track2.editListMediaTimes[i17];
                            int i47 = iArr13[i17];
                            int i48 = iArr14[i17];
                            int[] iArr18 = iArr13;
                            if (z4) {
                                int i49 = i48 - i47;
                                System.arraycopy(jArr, i47, jArr10, i46, i49);
                                iArr4 = iArr14;
                                iArr5 = iArr15;
                                System.arraycopy(iArr5, i47, iArr16, i46, i49);
                                jArr3 = jArr;
                                iArr6 = iArr3;
                                System.arraycopy(iArr6, i47, iArr17, i46, i49);
                            } else {
                                iArr4 = iArr14;
                                iArr5 = iArr15;
                                jArr3 = jArr;
                                iArr6 = iArr3;
                            }
                            int i50 = i45;
                            while (i47 < i48) {
                                int[] iArr19 = iArr6;
                                int i51 = i17;
                                long j14 = j12;
                                long[] jArr12 = jArr2;
                                int i52 = i47;
                                jArr11[i46] = Util.scaleLargeTimestamp(j12, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i47] - j13), 1000000L, track2.timescale);
                                if (z4 && iArr16[i46] > i50) {
                                    i50 = iArr5[i52];
                                }
                                i46++;
                                i47 = i52 + 1;
                                jArr2 = jArr12;
                                j12 = j14;
                                i17 = i51;
                                iArr6 = iArr19;
                            }
                            iArr3 = iArr6;
                            int i53 = i17;
                            j12 += track2.editListDurations[i53];
                            i17 = i53 + 1;
                            i45 = i50;
                            iArr13 = iArr18;
                            jArr = jArr3;
                            jArr2 = jArr2;
                            iArr15 = iArr5;
                            iArr14 = iArr4;
                        }
                        return new TrackSampleTable(track, jArr10, iArr16, i45, jArr11, iArr17, Util.scaleLargeTimestamp(j12, 1000000L, track2.movieTimescale));
                    }
                } else {
                    i15 = i12;
                }
                iArr3 = iArr2;
                j2 = j;
                if (track2.editListDurations.length != 1) {
                }
                if (track2.type != 1) {
                }
                int[] iArr132 = new int[track2.editListDurations.length];
                int[] iArr142 = new int[track2.editListDurations.length];
                long[] jArr92 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
                i16 = 0;
                boolean z72 = false;
                int i422 = 0;
                int i432 = 0;
                while (i16 < track2.editListDurations.length) {
                }
                int[] iArr152 = iArr;
                int i452 = i11;
                i17 = 0;
                z4 = z72 | (i422 != i15);
                if (!z4) {
                }
                if (!z4) {
                }
                if (z4) {
                }
                if (!z4) {
                }
                long[] jArr112 = new long[i422];
                long j122 = 0;
                int i462 = 0;
                while (i17 < track2.editListDurations.length) {
                }
                return new TrackSampleTable(track, jArr10, iArr16, i452, jArr112, iArr17, Util.scaleLargeTimestamp(j122, 1000000L, track2.movieTimescale));
            }
            parsableByteArray4 = null;
        } else {
            i2 = 0;
        }
        i3 = -1;
        fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str3 = track.format.sampleMimeType;
        if (fixedSampleSize == -1) {
        }
        i4 = i2;
        z2 = false;
        if (!z2) {
        }
        long scaleLargeTimestamp6 = Util.scaleLargeTimestamp(j, 1000000L, track2.timescale);
        if (track2.editListDurations != null) {
        }
    }

    private static Metadata parseUdtaMeta(ParsableByteArray meta, int limit) {
        meta.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(meta);
        while (meta.getPosition() < limit) {
            int position = meta.getPosition();
            int readInt = meta.readInt();
            if (meta.readInt() == 1768715124) {
                meta.setPosition(position);
                return parseIlst(meta, position + readInt);
            }
            meta.setPosition(position + readInt);
        }
        return null;
    }

    private static Metadata parseIlst(ParsableByteArray ilst, int limit) {
        ilst.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (ilst.getPosition() < limit) {
            Metadata.Entry parseIlstElement = MetadataUtil.parseIlstElement(ilst);
            if (parseIlstElement != null) {
                arrayList.add(parseIlstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Metadata parseSmta(ParsableByteArray smta, int limit) {
        smta.skipBytes(12);
        while (smta.getPosition() < limit) {
            int position = smta.getPosition();
            int readInt = smta.readInt();
            if (smta.readInt() == 1935766900) {
                if (readInt < 14) {
                    return null;
                }
                smta.skipBytes(5);
                int readUnsignedByte = smta.readUnsignedByte();
                if (readUnsignedByte == 12 || readUnsignedByte == 13) {
                    float f = readUnsignedByte == 12 ? 240.0f : 120.0f;
                    smta.skipBytes(1);
                    return new Metadata(new SmtaMetadataEntry(f, smta.readUnsignedByte()));
                }
                return null;
            }
            smta.setPosition(position + readInt);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray mvhd) {
        mvhd.setPosition(8);
        mvhd.skipBytes(Atom.parseFullAtomVersion(mvhd.readInt()) != 0 ? 16 : 8);
        return mvhd.readUnsignedInt();
    }

    private static TkhdData parseTkhd(ParsableByteArray tkhd) {
        boolean z;
        tkhd.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(tkhd.readInt());
        tkhd.skipBytes(parseFullAtomVersion == 0 ? 8 : 16);
        int readInt = tkhd.readInt();
        tkhd.skipBytes(4);
        int position = tkhd.getPosition();
        int i = parseFullAtomVersion == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (tkhd.getData()[position + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = C.TIME_UNSET;
        if (z) {
            tkhd.skipBytes(i);
        } else {
            long readUnsignedInt = parseFullAtomVersion == 0 ? tkhd.readUnsignedInt() : tkhd.readUnsignedLongToLong();
            if (readUnsignedInt != 0) {
                j = readUnsignedInt;
            }
        }
        tkhd.skipBytes(16);
        int readInt2 = tkhd.readInt();
        int readInt3 = tkhd.readInt();
        tkhd.skipBytes(4);
        int readInt4 = tkhd.readInt();
        int readInt5 = tkhd.readInt();
        if (readInt2 == 0 && readInt3 == 65536 && readInt4 == -65536 && readInt5 == 0) {
            i2 = 90;
        } else if (readInt2 == 0 && readInt3 == -65536 && readInt4 == 65536 && readInt5 == 0) {
            i2 = 270;
        } else if (readInt2 == -65536 && readInt3 == 0 && readInt4 == 0 && readInt5 == -65536) {
            i2 = 180;
        }
        return new TkhdData(readInt, j, i2);
    }

    private static int parseHdlr(ParsableByteArray hdlr) {
        hdlr.setPosition(16);
        return hdlr.readInt();
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray mdhd) {
        mdhd.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(mdhd.readInt());
        mdhd.skipBytes(parseFullAtomVersion == 0 ? 8 : 16);
        long readUnsignedInt = mdhd.readUnsignedInt();
        mdhd.skipBytes(parseFullAtomVersion == 0 ? 4 : 8);
        int readUnsignedShort = mdhd.readUnsignedShort();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((readUnsignedShort >> 10) & 31) + 96));
        sb.append((char) (((readUnsignedShort >> 5) & 31) + 96));
        sb.append((char) ((readUnsignedShort & 31) + 96));
        return Pair.create(Long.valueOf(readUnsignedInt), sb.toString());
    }

    private static StsdData parseStsd(ParsableByteArray stsd, int trackId, int rotationDegrees, String language, DrmInitData drmInitData, boolean isQuickTime) throws ParserException {
        int i;
        stsd.setPosition(12);
        int readInt = stsd.readInt();
        StsdData stsdData = new StsdData(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            int position = stsd.getPosition();
            int readInt2 = stsd.readInt();
            ExtractorUtil.checkContainerInput(readInt2 > 0, "childAtomSize must be positive");
            int readInt3 = stsd.readInt();
            if (readInt3 == 1635148593 || readInt3 == 1635148595 || readInt3 == 1701733238 || readInt3 == 1831958048 || readInt3 == 1836070006 || readInt3 == 1752589105 || readInt3 == 1751479857 || readInt3 == 1932670515 || readInt3 == 1211250227 || readInt3 == 1987063864 || readInt3 == 1987063865 || readInt3 == 1635135537 || readInt3 == 1685479798 || readInt3 == 1685479729 || readInt3 == 1685481573 || readInt3 == 1685481521) {
                i = position;
                parseVideoSampleEntry(stsd, readInt3, i, readInt2, trackId, rotationDegrees, drmInitData, stsdData, i2);
            } else if (readInt3 == 1836069985 || readInt3 == 1701733217 || readInt3 == 1633889587 || readInt3 == 1700998451 || readInt3 == 1633889588 || readInt3 == 1685353315 || readInt3 == 1685353317 || readInt3 == 1685353320 || readInt3 == 1685353324 || readInt3 == 1685353336 || readInt3 == 1935764850 || readInt3 == 1935767394 || readInt3 == 1819304813 || readInt3 == 1936684916 || readInt3 == 1953984371 || readInt3 == 778924082 || readInt3 == 778924083 || readInt3 == 1835557169 || readInt3 == 1835560241 || readInt3 == 1634492771 || readInt3 == 1634492791 || readInt3 == 1970037111 || readInt3 == 1332770163 || readInt3 == 1716281667) {
                i = position;
                parseAudioSampleEntry(stsd, readInt3, position, readInt2, trackId, language, isQuickTime, drmInitData, stsdData, i2);
            } else {
                if (readInt3 == 1414810956 || readInt3 == 1954034535 || readInt3 == 2004251764 || readInt3 == 1937010800 || readInt3 == 1664495672) {
                    parseTextSampleEntry(stsd, readInt3, position, readInt2, trackId, language, stsdData);
                } else if (readInt3 == 1835365492) {
                    parseMetaDataSampleEntry(stsd, readInt3, position, trackId, stsdData);
                } else if (readInt3 == 1667329389) {
                    stsdData.format = new Format.Builder().setId(trackId).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
                }
                i = position;
            }
            stsd.setPosition(i + readInt2);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parent, int atomType, int position, int atomSize, int trackId, String language, StsdData out) {
        parent.setPosition(position + 8 + 8);
        String str = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableList = null;
        long j = Long.MAX_VALUE;
        if (atomType != 1414810956) {
            if (atomType == 1954034535) {
                int i = (atomSize - 8) - 8;
                byte[] bArr = new byte[i];
                parent.readBytes(bArr, 0, i);
                immutableList = ImmutableList.of(bArr);
                str = MimeTypes.APPLICATION_TX3G;
            } else if (atomType == 2004251764) {
                str = MimeTypes.APPLICATION_MP4VTT;
            } else if (atomType == 1937010800) {
                j = 0;
            } else if (atomType == 1664495672) {
                out.requiredSampleTransformation = 1;
                str = MimeTypes.APPLICATION_MP4CEA608;
            } else {
                throw new IllegalStateException();
            }
        }
        out.format = new Format.Builder().setId(trackId).setSampleMimeType(str).setLanguage(language).setSubsampleOffsetUs(j).setInitializationData(immutableList).build();
    }

    private static void parseVideoSampleEntry(ParsableByteArray parent, int atomType, int position, int size, int trackId, int rotationDegrees, DrmInitData drmInitData, StsdData out, int entryIndex) throws ParserException {
        DrmInitData drmInitData2;
        String str;
        ParsableByteArray parsableByteArray = parent;
        int i = position;
        int i2 = size;
        DrmInitData drmInitData3 = drmInitData;
        parsableByteArray.setPosition(i + 8 + 8);
        parsableByteArray.skipBytes(16);
        int readUnsignedShort = parent.readUnsignedShort();
        int readUnsignedShort2 = parent.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position2 = parent.getPosition();
        int i3 = atomType;
        if (i3 == 1701733238) {
            Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i, i2);
            if (parseSampleEntryEncryptionData != null) {
                i3 = ((Integer) parseSampleEntryEncryptionData.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.copyWithSchemeType(((TrackEncryptionBox) parseSampleEntryEncryptionData.second).schemeType);
                out.trackEncryptionBoxes[entryIndex] = (TrackEncryptionBox) parseSampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position2);
        }
        String str2 = MimeTypes.VIDEO_H263;
        String str3 = i3 == 1831958048 ? MimeTypes.VIDEO_MPEG : i3 == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        int i4 = -1;
        float f = 1.0f;
        String str4 = null;
        List<byte[]> list = null;
        byte[] bArr = null;
        ColorInfo colorInfo = null;
        boolean z = false;
        while (true) {
            if (position2 - i >= i2) {
                drmInitData2 = drmInitData3;
                break;
            }
            parsableByteArray.setPosition(position2);
            int position3 = parent.getPosition();
            String str5 = str2;
            int readInt = parent.readInt();
            if (readInt == 0) {
                drmInitData2 = drmInitData3;
                if (parent.getPosition() - i == i2) {
                    break;
                }
            } else {
                drmInitData2 = drmInitData3;
            }
            ExtractorUtil.checkContainerInput(readInt > 0, "childAtomSize must be positive");
            int readInt2 = parent.readInt();
            if (readInt2 == 1635148611) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                parsableByteArray.setPosition(position3 + 8);
                AvcConfig parse = AvcConfig.parse(parent);
                list = parse.initializationData;
                out.nalUnitLengthFieldLength = parse.nalUnitLengthFieldLength;
                if (!z) {
                    f = parse.pixelWidthAspectRatio;
                }
                str4 = parse.codecs;
                str = MimeTypes.VIDEO_H264;
            } else if (readInt2 == 1752589123) {
                ExtractorUtil.checkContainerInput(str3 == null, null);
                parsableByteArray.setPosition(position3 + 8);
                HevcConfig parse2 = HevcConfig.parse(parent);
                list = parse2.initializationData;
                out.nalUnitLengthFieldLength = parse2.nalUnitLengthFieldLength;
                str4 = parse2.codecs;
                str = MimeTypes.VIDEO_H265;
            } else {
                if (readInt2 == 1685480259 || readInt2 == 1685485123) {
                    DolbyVisionConfig parse3 = DolbyVisionConfig.parse(parent);
                    if (parse3 != null) {
                        str4 = parse3.codecs;
                        str3 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else if (readInt2 == 1987076931) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str = i3 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else if (readInt2 == 1635135811) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str3 = MimeTypes.VIDEO_AV1;
                } else if (readInt2 == 1681012275) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    str3 = str5;
                } else if (readInt2 == 1702061171) {
                    ExtractorUtil.checkContainerInput(str3 == null, null);
                    Pair<String, byte[]> parseEsdsFromParent = parseEsdsFromParent(parsableByteArray, position3);
                    String str6 = (String) parseEsdsFromParent.first;
                    byte[] bArr2 = (byte[]) parseEsdsFromParent.second;
                    if (bArr2 != null) {
                        list = ImmutableList.of(bArr2);
                    }
                    str3 = str6;
                } else if (readInt2 == 1885434736) {
                    f = parsePaspFromParent(parsableByteArray, position3);
                    z = true;
                } else if (readInt2 == 1937126244) {
                    bArr = parseProjFromParent(parsableByteArray, position3, readInt);
                } else if (readInt2 == 1936995172) {
                    int readUnsignedByte = parent.readUnsignedByte();
                    parsableByteArray.skipBytes(3);
                    if (readUnsignedByte == 0) {
                        int readUnsignedByte2 = parent.readUnsignedByte();
                        if (readUnsignedByte2 == 0) {
                            i4 = 0;
                        } else if (readUnsignedByte2 == 1) {
                            i4 = 1;
                        } else if (readUnsignedByte2 == 2) {
                            i4 = 2;
                        } else if (readUnsignedByte2 == 3) {
                            i4 = 3;
                        }
                    }
                } else if (readInt2 == 1668246642) {
                    int readInt3 = parent.readInt();
                    boolean z2 = readInt3 == TYPE_nclx;
                    if (z2 || readInt3 == TYPE_nclc) {
                        int readUnsignedShort3 = parent.readUnsignedShort();
                        int readUnsignedShort4 = parent.readUnsignedShort();
                        parsableByteArray.skipBytes(2);
                        colorInfo = new ColorInfo(ColorInfo.isoColorPrimariesToColorSpace(readUnsignedShort3), z2 && (parent.readUnsignedByte() & 128) != 0 ? 1 : 2, ColorInfo.isoTransferCharacteristicsToColorTransfer(readUnsignedShort4), null);
                    } else {
                        String valueOf = String.valueOf(Atom.getAtomTypeString(readInt3));
                        Log.w(TAG, valueOf.length() != 0 ? "Unsupported color type: ".concat(valueOf) : new String("Unsupported color type: "));
                    }
                }
                position2 += readInt;
                parsableByteArray = parent;
                i = position;
                i2 = size;
                str2 = str5;
                drmInitData3 = drmInitData2;
            }
            str3 = str;
            position2 += readInt;
            parsableByteArray = parent;
            i = position;
            i2 = size;
            str2 = str5;
            drmInitData3 = drmInitData2;
        }
        if (str3 == null) {
            return;
        }
        out.format = new Format.Builder().setId(trackId).setSampleMimeType(str3).setCodecs(str4).setWidth(readUnsignedShort).setHeight(readUnsignedShort2).setPixelWidthHeightRatio(f).setRotationDegrees(rotationDegrees).setProjectionData(bArr).setStereoMode(i4).setInitializationData(list).setDrmInitData(drmInitData2).setColorInfo(colorInfo).build();
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parent, int atomType, int position, int trackId, StsdData out) {
        parent.setPosition(position + 8 + 8);
        if (atomType == 1835365492) {
            parent.readNullTerminatedString();
            String readNullTerminatedString = parent.readNullTerminatedString();
            if (readNullTerminatedString != null) {
                out.format = new Format.Builder().setId(trackId).setSampleMimeType(readNullTerminatedString).build();
            }
        }
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom edtsAtom) {
        Atom.LeafAtom leafAtomOfType = edtsAtom.getLeafAtomOfType(Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[readUnsignedIntToInt];
        long[] jArr2 = new long[readUnsignedIntToInt];
        for (int i = 0; i < readUnsignedIntToInt; i++) {
            jArr[i] = parseFullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = parseFullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float parsePaspFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8);
        return parent.readUnsignedIntToInt() / parent.readUnsignedIntToInt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseAudioSampleEntry(ParsableByteArray parent, int atomType, int position, int size, int trackId, String language, boolean isQuickTime, DrmInitData drmInitData, StsdData out, int entryIndex) throws ParserException {
        int i;
        int i2;
        int i3;
        DrmInitData drmInitData2;
        int i4;
        List list;
        int i5 = position;
        int i6 = size;
        parent.setPosition(i5 + 8 + 8);
        if (isQuickTime) {
            i = parent.readUnsignedShort();
            parent.skipBytes(6);
        } else {
            parent.skipBytes(8);
            i = 0;
        }
        boolean z = true;
        if (i == 0 || i == 1) {
            int readUnsignedShort = parent.readUnsignedShort();
            parent.skipBytes(6);
            int readUnsignedFixedPoint1616 = parent.readUnsignedFixedPoint1616();
            if (i == 1) {
                parent.skipBytes(16);
            }
            i2 = readUnsignedFixedPoint1616;
            i3 = readUnsignedShort;
        } else if (i != 2) {
            return;
        } else {
            parent.skipBytes(16);
            i2 = (int) Math.round(parent.readDouble());
            i3 = parent.readUnsignedIntToInt();
            parent.skipBytes(20);
        }
        int position2 = parent.getPosition();
        int i7 = atomType;
        if (i7 == 1701733217) {
            Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData = parseSampleEntryEncryptionData(parent, i5, i6);
            if (parseSampleEntryEncryptionData != null) {
                i7 = ((Integer) parseSampleEntryEncryptionData.first).intValue();
                drmInitData2 = drmInitData == null ? null : drmInitData.copyWithSchemeType(((TrackEncryptionBox) parseSampleEntryEncryptionData.second).schemeType);
                out.trackEncryptionBoxes[entryIndex] = (TrackEncryptionBox) parseSampleEntryEncryptionData.second;
            } else {
                drmInitData2 = drmInitData;
            }
            parent.setPosition(position2);
        } else {
            drmInitData2 = drmInitData;
        }
        String str = MimeTypes.AUDIO_RAW;
        if (i7 == 1633889587) {
            str = MimeTypes.AUDIO_AC3;
        } else if (i7 == 1700998451) {
            str = MimeTypes.AUDIO_E_AC3;
        } else if (i7 == 1633889588) {
            str = MimeTypes.AUDIO_AC4;
        } else if (i7 == 1685353315) {
            str = MimeTypes.AUDIO_DTS;
        } else if (i7 == 1685353320 || i7 == 1685353324) {
            str = MimeTypes.AUDIO_DTS_HD;
        } else if (i7 == 1685353317) {
            str = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i7 == 1685353336) {
            str = MimeTypes.AUDIO_DTS_UHD;
        } else if (i7 == 1935764850) {
            str = MimeTypes.AUDIO_AMR_NB;
        } else if (i7 != 1935767394) {
            if (i7 == 1819304813 || i7 == 1936684916) {
                i4 = 2;
            } else if (i7 == 1953984371) {
                i4 = 268435456;
            } else if (i7 == 778924082 || i7 == 778924083) {
                str = MimeTypes.AUDIO_MPEG;
            } else if (i7 == 1835557169) {
                str = MimeTypes.AUDIO_MPEGH_MHA1;
            } else if (i7 == 1835560241) {
                str = MimeTypes.AUDIO_MPEGH_MHM1;
            } else if (i7 == 1634492771) {
                str = MimeTypes.AUDIO_ALAC;
            } else if (i7 == 1634492791) {
                str = MimeTypes.AUDIO_ALAW;
            } else if (i7 == 1970037111) {
                str = MimeTypes.AUDIO_MLAW;
            } else if (i7 == 1332770163) {
                str = MimeTypes.AUDIO_OPUS;
            } else if (i7 == 1716281667) {
                str = MimeTypes.AUDIO_FLAC;
            } else {
                i4 = -1;
                str = null;
            }
            String str2 = str;
            String str3 = null;
            List list2 = null;
            while (position2 - i5 < i6) {
                parent.setPosition(position2);
                int readInt = parent.readInt();
                if (readInt <= 0) {
                    z = false;
                }
                ExtractorUtil.checkContainerInput(z, "childAtomSize must be positive");
                int readInt2 = parent.readInt();
                if (readInt2 == 1835557187) {
                    int i8 = readInt - 13;
                    byte[] bArr = new byte[i8];
                    parent.setPosition(position2 + 13);
                    parent.readBytes(bArr, 0, i8);
                    list = ImmutableList.of(bArr);
                } else {
                    if (readInt2 == 1702061171 || (isQuickTime && readInt2 == 2002876005)) {
                        z = true;
                        int findEsdsPosition = readInt2 == 1702061171 ? position2 : findEsdsPosition(parent, position2, readInt);
                        if (findEsdsPosition != -1) {
                            Pair<String, byte[]> parseEsdsFromParent = parseEsdsFromParent(parent, findEsdsPosition);
                            str2 = (String) parseEsdsFromParent.first;
                            byte[] bArr2 = (byte[]) parseEsdsFromParent.second;
                            if (bArr2 != null) {
                                if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                    AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr2);
                                    i2 = parseAudioSpecificConfig.sampleRateHz;
                                    i3 = parseAudioSpecificConfig.channelCount;
                                    str3 = parseAudioSpecificConfig.codecs;
                                }
                                list2 = ImmutableList.of(bArr2);
                            }
                        }
                    } else {
                        if (readInt2 == 1684103987) {
                            parent.setPosition(position2 + 8);
                            out.format = Ac3Util.parseAc3AnnexFFormat(parent, Integer.toString(trackId), language, drmInitData2);
                        } else if (readInt2 == 1684366131) {
                            parent.setPosition(position2 + 8);
                            out.format = Ac3Util.parseEAc3AnnexFFormat(parent, Integer.toString(trackId), language, drmInitData2);
                        } else if (readInt2 == 1684103988) {
                            parent.setPosition(position2 + 8);
                            out.format = Ac4Util.parseAc4AnnexEFormat(parent, Integer.toString(trackId), language, drmInitData2);
                        } else if (readInt2 == 1684305011) {
                            out.format = new Format.Builder().setId(trackId).setSampleMimeType(str2).setChannelCount(i3).setSampleRate(i2).setDrmInitData(drmInitData2).setLanguage(language).build();
                        } else if (readInt2 == 1682927731) {
                            int i9 = readInt - 8;
                            byte[] bArr3 = opusMagic;
                            byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + i9);
                            parent.setPosition(position2 + 8);
                            parent.readBytes(copyOf, bArr3.length, i9);
                            list = OpusUtil.buildInitializationData(copyOf);
                        } else if (readInt2 == 1684425825) {
                            int i10 = readInt - 12;
                            byte[] bArr4 = new byte[i10 + 4];
                            bArr4[0] = 102;
                            z = true;
                            bArr4[1] = 76;
                            bArr4[2] = 97;
                            bArr4[3] = 67;
                            parent.setPosition(position2 + 12);
                            parent.readBytes(bArr4, 4, i10);
                            list2 = ImmutableList.of(bArr4);
                        } else {
                            z = true;
                            if (readInt2 == 1634492771) {
                                int i11 = readInt - 12;
                                byte[] bArr5 = new byte[i11];
                                parent.setPosition(position2 + 12);
                                parent.readBytes(bArr5, 0, i11);
                                Pair<Integer, Integer> parseAlacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr5);
                                i2 = ((Integer) parseAlacAudioSpecificConfig.first).intValue();
                                int intValue = ((Integer) parseAlacAudioSpecificConfig.second).intValue();
                                list2 = ImmutableList.of(bArr5);
                                i3 = intValue;
                            }
                        }
                        z = true;
                    }
                    position2 += readInt;
                    i5 = position;
                    i6 = size;
                }
                list2 = list;
                z = true;
                position2 += readInt;
                i5 = position;
                i6 = size;
            }
            if (out.format == null || str2 == null) {
            }
            out.format = new Format.Builder().setId(trackId).setSampleMimeType(str2).setCodecs(str3).setChannelCount(i3).setSampleRate(i2).setPcmEncoding(i4).setInitializationData(list2).setDrmInitData(drmInitData2).setLanguage(language).build();
            return;
        } else {
            str = MimeTypes.AUDIO_AMR_WB;
        }
        i4 = -1;
        String str22 = str;
        String str32 = null;
        List list22 = null;
        while (position2 - i5 < i6) {
        }
        if (out.format == null) {
        }
    }

    private static int findEsdsPosition(ParsableByteArray parent, int position, int size) throws ParserException {
        int position2 = parent.getPosition();
        while (position2 - position < size) {
            parent.setPosition(position2);
            int readInt = parent.readInt();
            ExtractorUtil.checkContainerInput(readInt > 0, "childAtomSize must be positive");
            if (parent.readInt() == 1702061171) {
                return position2;
            }
            position2 += readInt;
        }
        return -1;
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8 + 4);
        parent.skipBytes(1);
        parseExpandableClassSize(parent);
        parent.skipBytes(2);
        int readUnsignedByte = parent.readUnsignedByte();
        if ((readUnsignedByte & 128) != 0) {
            parent.skipBytes(2);
        }
        if ((readUnsignedByte & 64) != 0) {
            parent.skipBytes(parent.readUnsignedShort());
        }
        if ((readUnsignedByte & 32) != 0) {
            parent.skipBytes(2);
        }
        parent.skipBytes(1);
        parseExpandableClassSize(parent);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parent.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parent.skipBytes(12);
        parent.skipBytes(1);
        int parseExpandableClassSize = parseExpandableClassSize(parent);
        byte[] bArr = new byte[parseExpandableClassSize];
        parent.readBytes(bArr, 0, parseExpandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parent, int position, int size) throws ParserException {
        Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent;
        int position2 = parent.getPosition();
        while (position2 - position < size) {
            parent.setPosition(position2);
            int readInt = parent.readInt();
            ExtractorUtil.checkContainerInput(readInt > 0, "childAtomSize must be positive");
            if (parent.readInt() == 1936289382 && (parseCommonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parent, position2, readInt)) != null) {
                return parseCommonEncryptionSinfFromParent;
            }
            position2 += readInt;
        }
        return null;
    }

    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parent, int position, int size) throws ParserException {
        int i = position + 8;
        String str = null;
        Integer num = null;
        int i2 = -1;
        int i3 = 0;
        while (i - position < size) {
            parent.setPosition(i);
            int readInt = parent.readInt();
            int readInt2 = parent.readInt();
            if (readInt2 == 1718775137) {
                num = Integer.valueOf(parent.readInt());
            } else if (readInt2 == 1935894637) {
                parent.skipBytes(4);
                str = parent.readString(4);
            } else if (readInt2 == 1935894633) {
                i2 = i;
                i3 = readInt;
            }
            i += readInt;
        }
        if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
            ExtractorUtil.checkContainerInput(num != null, "frma atom is mandatory");
            ExtractorUtil.checkContainerInput(i2 != -1, "schi atom is mandatory");
            TrackEncryptionBox parseSchiFromParent = parseSchiFromParent(parent, i2, i3, str);
            ExtractorUtil.checkContainerInput(parseSchiFromParent != null, "tenc atom is mandatory");
            return Pair.create(num, (TrackEncryptionBox) Util.castNonNull(parseSchiFromParent));
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parent, int position, int size, String schemeType) {
        int i;
        int i2;
        int i3 = position + 8;
        while (true) {
            byte[] bArr = null;
            if (i3 - position >= size) {
                return null;
            }
            parent.setPosition(i3);
            int readInt = parent.readInt();
            if (parent.readInt() == 1952804451) {
                int parseFullAtomVersion = Atom.parseFullAtomVersion(parent.readInt());
                parent.skipBytes(1);
                if (parseFullAtomVersion == 0) {
                    parent.skipBytes(1);
                    i2 = 0;
                    i = 0;
                } else {
                    int readUnsignedByte = parent.readUnsignedByte();
                    i = readUnsignedByte & 15;
                    i2 = (readUnsignedByte & 240) >> 4;
                }
                boolean z = parent.readUnsignedByte() == 1;
                int readUnsignedByte2 = parent.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parent.readBytes(bArr2, 0, 16);
                if (z && readUnsignedByte2 == 0) {
                    int readUnsignedByte3 = parent.readUnsignedByte();
                    bArr = new byte[readUnsignedByte3];
                    parent.readBytes(bArr, 0, readUnsignedByte3);
                }
                return new TrackEncryptionBox(z, schemeType, readUnsignedByte2, bArr2, i2, i, bArr);
            }
            i3 += readInt;
        }
    }

    private static byte[] parseProjFromParent(ParsableByteArray parent, int position, int size) {
        int i = position + 8;
        while (i - position < size) {
            parent.setPosition(i);
            int readInt = parent.readInt();
            if (parent.readInt() == 1886547818) {
                return Arrays.copyOfRange(parent.getData(), i, readInt + i);
            }
            i += readInt;
        }
        return null;
    }

    private static int parseExpandableClassSize(ParsableByteArray data) {
        int readUnsignedByte = data.readUnsignedByte();
        int i = readUnsignedByte & NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE;
        while ((readUnsignedByte & 128) == 128) {
            readUnsignedByte = data.readUnsignedByte();
            i = (i << 7) | (readUnsignedByte & NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE);
        }
        return i;
    }

    private static boolean canApplyEditWithGaplessInfo(long[] timestamps, long duration, long editStartTime, long editEndTime) {
        int length = timestamps.length - 1;
        return timestamps[0] <= editStartTime && editStartTime < timestamps[Util.constrainValue(4, 0, length)] && timestamps[Util.constrainValue(timestamps.length - 4, 0, length)] < editEndTime && editEndTime <= duration;
    }

    private AtomParsers() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray stsc, ParsableByteArray chunkOffsets, boolean chunkOffsetsAreLongs) throws ParserException {
            this.stsc = stsc;
            this.chunkOffsets = chunkOffsets;
            this.chunkOffsetsAreLongs = chunkOffsetsAreLongs;
            chunkOffsets.setPosition(12);
            this.length = chunkOffsets.readUnsignedIntToInt();
            stsc.setPosition(12);
            this.remainingSamplesPerChunkChanges = stsc.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(stsc.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            long readUnsignedInt;
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            if (this.chunkOffsetsAreLongs) {
                readUnsignedInt = this.chunkOffsets.readUnsignedLongToLong();
            } else {
                readUnsignedInt = this.chunkOffsets.readUnsignedInt();
            }
            this.offset = readUnsignedInt;
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int id, long duration, int rotationDegrees) {
            this.id = id;
            this.duration = duration;
            this.rotationDegrees = rotationDegrees;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int numberOfEntries) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[numberOfEntries];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom stszAtom, Format trackFormat) {
            ParsableByteArray parsableByteArray = stszAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(trackFormat.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(trackFormat.pcmEncoding, trackFormat.channelCount);
                if (readUnsignedIntToInt == 0 || readUnsignedIntToInt % pcmFrameSize != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(pcmFrameSize);
                    sb.append(", stsz sample size: ");
                    sb.append(readUnsignedIntToInt);
                    Log.w(AtomParsers.TAG, sb.toString());
                    readUnsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = readUnsignedIntToInt == 0 ? -1 : readUnsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == -1 ? this.data.readUnsignedIntToInt() : i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        public Stz2SampleSizeBox(Atom.LeafAtom stz2Atom) {
            ParsableByteArray parsableByteArray = stz2Atom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 == 0) {
                int readUnsignedByte = this.data.readUnsignedByte();
                this.currentByte = readUnsignedByte;
                return (readUnsignedByte & 240) >> 4;
            }
            return this.currentByte & 15;
        }
    }
}