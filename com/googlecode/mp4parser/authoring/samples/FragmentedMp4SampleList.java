package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class FragmentedMp4SampleList extends AbstractList<Sample> {
    IsoFile[] fragments;
    Container topLevel;
    TrackBox trackBox;
    TrackExtendsBox trex;

    public FragmentedMp4SampleList(long j, Container container, IsoFile... isoFileArr) {
        this.trackBox = null;
        this.trex = null;
        this.topLevel = container;
        this.fragments = isoFileArr;
        for (TrackBox trackBox : ((MovieBox) container.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j) {
                this.trackBox = trackBox;
            }
        }
        if (this.trackBox == null) {
            throw new RuntimeException("This MP4 does not contain track " + j);
        }
        Iterator<Box> it = Path.getPaths(container, "moov/mvex/trex").iterator();
        while (it.hasNext()) {
            TrackExtendsBox trackExtendsBox = (Box) it.next();
            if (trackExtendsBox.getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                this.trex = trackExtendsBox;
            }
        }
    }

    private List<TrackFragmentBox> allFragments() {
        LinkedList linkedList = new LinkedList();
        for (MovieFragmentBox movieFragmentBox : this.topLevel.getBoxes(MovieFragmentBox.class)) {
            for (TrackFragmentBox trackFragmentBox : movieFragmentBox.getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    linkedList.add(trackFragmentBox);
                }
            }
        }
        IsoFile[] isoFileArr = this.fragments;
        if (isoFileArr != null) {
            for (IsoFile isoFile : isoFileArr) {
                for (MovieFragmentBox movieFragmentBox2 : isoFile.getBoxes(MovieFragmentBox.class)) {
                    for (TrackFragmentBox trackFragmentBox2 : movieFragmentBox2.getBoxes(TrackFragmentBox.class)) {
                        if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                            linkedList.add(trackFragmentBox2);
                        }
                    }
                }
            }
        }
        return linkedList;
    }

    private int getTrafSize(TrackFragmentBox trackFragmentBox) {
        return CastUtils.l2i(((TrackRunBox) trackFragmentBox.getBoxes(TrackRunBox.class).get(0)).getSampleCount());
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) {
        long offset;
        long defaultSampleSize;
        long defaultSampleSize2;
        int i2 = 1;
        int i3 = i + 1;
        for (TrackFragmentBox trackFragmentBox : allFragments()) {
            int trafSize = getTrafSize(trackFragmentBox);
            if (i3 >= i2 && i3 < i2 + trafSize) {
                int i4 = i3 - i2;
                MovieFragmentBox parent = trackFragmentBox.getParent();
                TrackRunBox trackRunBox = (TrackRunBox) trackFragmentBox.getBoxes(TrackRunBox.class).get(0);
                long dataOffset = trackRunBox.isDataOffsetPresent() ? 0 + trackRunBox.getDataOffset() : 0L;
                List entries = trackRunBox.getEntries();
                if (trackFragmentBox.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                    offset = trackFragmentBox.getTrackFragmentHeaderBox().getBaseDataOffset();
                } else {
                    offset = parent.getOffset();
                }
                long j = dataOffset + offset;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (trackRunBox.isSampleSizePresent()) {
                        defaultSampleSize2 = ((TrackRunBox.Entry) entries.get(i5)).getSampleSize();
                    } else if (trackFragmentBox.getTrackFragmentHeaderBox().hasDefaultSampleSize()) {
                        defaultSampleSize2 = trackFragmentBox.getTrackFragmentHeaderBox().getDefaultSampleSize();
                    } else {
                        TrackExtendsBox trackExtendsBox = this.trex;
                        if (trackExtendsBox == null) {
                            throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                        }
                        defaultSampleSize2 = trackExtendsBox.getDefaultSampleSize();
                    }
                    j += defaultSampleSize2;
                }
                if (trackRunBox.isSampleSizePresent()) {
                    defaultSampleSize = ((TrackRunBox.Entry) entries.get(i4)).getSampleSize();
                } else if (trackFragmentBox.getTrackFragmentHeaderBox().hasDefaultSampleSize()) {
                    defaultSampleSize = trackFragmentBox.getTrackFragmentHeaderBox().getDefaultSampleSize();
                } else {
                    TrackExtendsBox trackExtendsBox2 = this.trex;
                    if (trackExtendsBox2 == null) {
                        throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                    }
                    defaultSampleSize = trackExtendsBox2.getDefaultSampleSize();
                }
                try {
                    return new SampleImpl(parent.getParent().getByteBuffer(j, defaultSampleSize));
                } catch (IOException unused) {
                    return null;
                }
            }
            i2 += trafSize;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i = 0;
        for (MovieFragmentBox movieFragmentBox : this.topLevel.getBoxes(MovieFragmentBox.class)) {
            for (TrackFragmentBox trackFragmentBox : movieFragmentBox.getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    i = (int) (i + ((TrackRunBox) trackFragmentBox.getBoxes(TrackRunBox.class).get(0)).getSampleCount());
                }
            }
        }
        for (IsoFile isoFile : this.fragments) {
            for (MovieFragmentBox movieFragmentBox2 : isoFile.getBoxes(MovieFragmentBox.class)) {
                for (TrackFragmentBox trackFragmentBox2 : movieFragmentBox2.getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                        i = (int) (i + ((TrackRunBox) trackFragmentBox2.getBoxes(TrackRunBox.class).get(0)).getSampleCount());
                    }
                }
            }
        }
        return i;
    }
}