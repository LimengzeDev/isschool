package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;

public class DefaultMp4SampleList extends AbstractList<Sample> {
    Container topLevel;
    TrackBox trackBox;

    public DefaultMp4SampleList(long j, Container container) {
        this.trackBox = null;
        this.topLevel = container;
        for (TrackBox trackBox : ((MovieBox) container.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j) {
                this.trackBox = trackBox;
            }
        }
        if (this.trackBox != null) {
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) {
        long j;
        if (i >= this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount()) {
            throw new IndexOutOfBoundsException();
        }
        Iterator it = this.trackBox.getSampleTableBox().getSampleToChunkBox().getEntries().iterator();
        SampleToChunkBox.Entry entry = (SampleToChunkBox.Entry) it.next();
        long firstChunk = entry.getFirstChunk();
        long samplesPerChunk = entry.getSamplesPerChunk();
        int i2 = i + 1;
        long j2 = 0;
        long j3 = 0;
        int i3 = 1;
        while (true) {
            j2++;
            if (j2 != firstChunk) {
                j = firstChunk;
            } else if (it.hasNext()) {
                SampleToChunkBox.Entry entry2 = (SampleToChunkBox.Entry) it.next();
                long samplesPerChunk2 = entry2.getSamplesPerChunk();
                j = entry2.getFirstChunk();
                long j4 = samplesPerChunk;
                samplesPerChunk = samplesPerChunk2;
                j3 = j4;
            } else {
                j = Long.MAX_VALUE;
                j3 = samplesPerChunk;
                samplesPerChunk = -1;
            }
            i3 = (int) (i3 + j3);
            if (i3 > i2) {
                break;
            }
            firstChunk = j;
        }
        int i4 = (int) (i3 - j3);
        long j5 = this.trackBox.getSampleTableBox().getChunkOffsetBox().getChunkOffsets()[CastUtils.l2i(j2 - 1)];
        SampleSizeBox sampleSizeBox = this.trackBox.getSampleTableBox().getSampleSizeBox();
        while (i4 < i2) {
            j5 += sampleSizeBox.getSampleSizeAtIndex(i4 - 1);
            i4++;
        }
        try {
            return new SampleImpl(this.topLevel.getByteBuffer(j5, sampleSizeBox.getSampleSizeAtIndex(i4 - 1)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return CastUtils.l2i(this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount());
    }
}