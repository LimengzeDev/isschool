package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.coremedia.iso.boxes.DataInformationBox;
import com.coremedia.iso.boxes.DataReferenceBox;
import com.coremedia.iso.boxes.FileTypeBox;
import com.coremedia.iso.boxes.HandlerBox;
import com.coremedia.iso.boxes.MediaBox;
import com.coremedia.iso.boxes.MediaHeaderBox;
import com.coremedia.iso.boxes.MediaInformationBox;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.MovieHeaderBox;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleTableBox;
import com.coremedia.iso.boxes.StaticChunkOffsetBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.TrackHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentRandomAccessOffsetBox;
import com.coremedia.iso.boxes.fragment.SampleFlags;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentRandomAccessBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class FragmentedMp4Builder implements Mp4Builder {
    private static final Logger LOG = Logger.getLogger(FragmentedMp4Builder.class.getName());
    protected FragmentIntersectionFinder intersectionFinder = new SyncSampleIntersectFinderImpl();

    public List<String> getAllowedHandlers() {
        return Arrays.asList("soun", "vide");
    }

    public Box createFtyp(Movie movie) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add("avc1");
        return new FileTypeBox("isom", 0L, linkedList);
    }

    protected List<Track> sortTracksInSequence(List<Track> list, final int i, final Map<Track, long[]> map) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList, new Comparator<Track>() { // from class: com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder.1
            @Override // java.util.Comparator
            public int compare(Track track, Track track2) {
                long j = ((long[]) map.get(track))[i];
                long j2 = ((long[]) map.get(track2))[i];
                long[] blowupTimeToSamples = TimeToSampleBox.blowupTimeToSamples(track.getDecodingTimeEntries());
                long[] blowupTimeToSamples2 = TimeToSampleBox.blowupTimeToSamples(track2.getDecodingTimeEntries());
                long j3 = 0;
                for (int i2 = 1; i2 < j; i2++) {
                    j3 += blowupTimeToSamples[i2 - 1];
                }
                long j4 = 0;
                for (int i3 = 1; i3 < j2; i3++) {
                    j4 += blowupTimeToSamples2[i3 - 1];
                }
                return (int) (((j3 / track.getTrackMetaData().getTimescale()) - (j4 / track2.getTrackMetaData().getTimescale())) * 100.0d);
            }
        });
        return linkedList;
    }

    protected List<Box> createMoofMdat(Movie movie) {
        LinkedList linkedList = new LinkedList();
        HashMap hashMap = new HashMap();
        int i = 0;
        for (Track track : movie.getTracks()) {
            long[] sampleNumbers = this.intersectionFinder.sampleNumbers(track, movie);
            hashMap.put(track, sampleNumbers);
            i = Math.max(i, sampleNumbers.length);
        }
        int i2 = 1;
        int i3 = 0;
        while (i3 < i) {
            int i4 = i2;
            for (Track track2 : sortTracksInSequence(movie.getTracks(), i3, hashMap)) {
                if (getAllowedHandlers().isEmpty() || getAllowedHandlers().contains(track2.getHandler())) {
                    long[] jArr = (long[]) hashMap.get(track2);
                    if (i3 < jArr.length) {
                        long j = jArr[i3];
                        int i5 = i3 + 1;
                        long size = i5 < jArr.length ? jArr[i5] : track2.getSamples().size() + 1;
                        if (j != size) {
                            long j2 = size;
                            int i6 = i4;
                            linkedList.add(createMoof(j, j2, track2, i6));
                            linkedList.add(createMdat(j, j2, track2, i6));
                            i4++;
                        }
                    }
                }
            }
            i3++;
            i2 = i4;
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.Mp4Builder
    public Container build(Movie movie) {
        Logger logger = LOG;
        logger.fine("Creating movie " + movie);
        BasicContainer basicContainer = new BasicContainer();
        basicContainer.addBox(createFtyp(movie));
        basicContainer.addBox(createMoov(movie));
        for (Box box : createMoofMdat(movie)) {
            basicContainer.addBox(box);
        }
        basicContainer.addBox(createMfra(movie, basicContainer));
        return basicContainer;
    }

    protected Box createMdat(final long j, final long j2, final Track track, final int i) {
        return new Box() { // from class: com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder.1Mdat
            Container parent;

            public String getType() {
                return "mdat";
            }

            public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j3, BoxParser boxParser) throws IOException {
            }

            public Container getParent() {
                return this.parent;
            }

            public long getOffset() {
                throw new RuntimeException("Doesn't have any meaning for programmatically created boxes");
            }

            public void setParent(Container container) {
                this.parent = container;
            }

            public long getSize() {
                long j3 = 8;
                for (Sample sample : FragmentedMp4Builder.this.getSamples(j, j2, track, i)) {
                    j3 += sample.remaining();
                }
                return j3;
            }

            public void getBox(WritableByteChannel writableByteChannel) throws IOException {
                ByteBuffer allocate = ByteBuffer.allocate(8);
                IsoTypeWriter.writeUInt32(allocate, CastUtils.l2i(getSize()));
                allocate.put(IsoFile.fourCCtoBytes(getType()));
                allocate.rewind();
                writableByteChannel.write(allocate);
                for (Sample sample : FragmentedMp4Builder.this.getSamples(j, j2, track, i)) {
                    sample.writeTo(writableByteChannel);
                }
            }
        };
    }

    protected Box createTfhd(long j, long j2, Track track, int i) {
        TrackFragmentHeaderBox trackFragmentHeaderBox = new TrackFragmentHeaderBox();
        trackFragmentHeaderBox.setDefaultSampleFlags(new SampleFlags());
        trackFragmentHeaderBox.setBaseDataOffset(-1L);
        trackFragmentHeaderBox.setTrackId(track.getTrackMetaData().getTrackId());
        return trackFragmentHeaderBox;
    }

    protected Box createMfhd(long j, long j2, Track track, int i) {
        MovieFragmentHeaderBox movieFragmentHeaderBox = new MovieFragmentHeaderBox();
        movieFragmentHeaderBox.setSequenceNumber(i);
        return movieFragmentHeaderBox;
    }

    protected Box createTraf(long j, long j2, Track track, int i) {
        TrackFragmentBox trackFragmentBox = new TrackFragmentBox();
        trackFragmentBox.addBox(createTfhd(j, j2, track, i));
        for (Box box : createTruns(j, j2, track, i)) {
            trackFragmentBox.addBox(box);
        }
        return trackFragmentBox;
    }

    protected List<Sample> getSamples(long j, long j2, Track track, int i) {
        return track.getSamples().subList(CastUtils.l2i(j) - 1, CastUtils.l2i(j2) - 1);
    }

    protected long[] getSampleSizes(long j, long j2, Track track, int i) {
        List<Sample> samples = getSamples(j, j2, track, i);
        int size = samples.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = samples.get(i2).remaining();
        }
        return jArr;
    }

    protected List<? extends Box> createTruns(long j, long j2, Track track, int i) {
        TrackRunBox.Entry entry;
        long j3;
        TrackRunBox trackRunBox = new TrackRunBox();
        long[] sampleSizes = getSampleSizes(j, j2, track, i);
        trackRunBox.setSampleDurationPresent(true);
        trackRunBox.setSampleSizePresent(true);
        ArrayList arrayList = new ArrayList(CastUtils.l2i(j2 - j));
        LinkedList linkedList = new LinkedList(track.getDecodingTimeEntries());
        long j4 = j - 1;
        long count = ((TimeToSampleBox.Entry) linkedList.peek()).getCount();
        while (j4 > count) {
            j4 -= count;
            linkedList.remove();
            count = ((TimeToSampleBox.Entry) linkedList.peek()).getCount();
        }
        long j5 = count - j4;
        LinkedList linkedList2 = (track.getCompositionTimeEntries() == null || track.getCompositionTimeEntries().size() <= 0) ? null : new LinkedList(track.getCompositionTimeEntries());
        long count2 = linkedList2 != null ? ((CompositionTimeToSample.Entry) linkedList2.peek()).getCount() : -1;
        trackRunBox.setSampleCompositionTimeOffsetPresent(count2 > 0);
        for (long j6 = 1; j6 < j; j6++) {
            if (linkedList2 != null) {
                count2--;
                j3 = 0;
                if (count2 == 0) {
                    if (linkedList2.size() > 1) {
                        linkedList2.remove();
                        count2 = ((CompositionTimeToSample.Entry) linkedList2.element()).getCount();
                    }
                }
            } else {
                j3 = 0;
            }
        }
        boolean z = ((track.getSampleDependencies() == null || track.getSampleDependencies().isEmpty()) && (track.getSyncSamples() == null || track.getSyncSamples().length == 0)) ? false : true;
        trackRunBox.setSampleFlagsPresent(z);
        for (int i2 = 0; i2 < sampleSizes.length; i2++) {
            TrackRunBox.Entry entry2 = new TrackRunBox.Entry();
            entry2.setSampleSize(sampleSizes[i2]);
            if (z) {
                SampleFlags sampleFlags = new SampleFlags();
                if (track.getSampleDependencies() != null && !track.getSampleDependencies().isEmpty()) {
                    SampleDependencyTypeBox.Entry entry3 = track.getSampleDependencies().get(i2);
                    sampleFlags.setSampleDependsOn(entry3.getSampleDependsOn());
                    sampleFlags.setSampleIsDependedOn(entry3.getSampleIsDependentOn());
                    sampleFlags.setSampleHasRedundancy(entry3.getSampleHasRedundancy());
                }
                if (track.getSyncSamples() == null || track.getSyncSamples().length <= 0) {
                    entry = entry2;
                } else {
                    if (Arrays.binarySearch(track.getSyncSamples(), j + i2) >= 0) {
                        sampleFlags.setSampleIsDifferenceSample(false);
                        sampleFlags.setSampleDependsOn(2);
                    } else {
                        sampleFlags.setSampleIsDifferenceSample(true);
                        sampleFlags.setSampleDependsOn(1);
                    }
                    entry = entry2;
                }
                entry.setSampleFlags(sampleFlags);
            } else {
                entry = entry2;
            }
            entry.setSampleDuration(((TimeToSampleBox.Entry) linkedList.peek()).getDelta());
            j5--;
            if (j5 == 0 && linkedList.size() > 1) {
                linkedList.remove();
                j5 = ((TimeToSampleBox.Entry) linkedList.peek()).getCount();
            }
            if (linkedList2 != null) {
                entry.setSampleCompositionTimeOffset(((CompositionTimeToSample.Entry) linkedList2.peek()).getOffset());
                count2--;
                if (count2 == 0 && linkedList2.size() > 1) {
                    linkedList2.remove();
                    count2 = ((CompositionTimeToSample.Entry) linkedList2.element()).getCount();
                }
            }
            arrayList.add(entry);
        }
        trackRunBox.setEntries(arrayList);
        return Collections.singletonList(trackRunBox);
    }

    protected Box createMoof(long j, long j2, Track track, int i) {
        MovieFragmentBox movieFragmentBox = new MovieFragmentBox();
        movieFragmentBox.addBox(createMfhd(j, j2, track, i));
        movieFragmentBox.addBox(createTraf(j, j2, track, i));
        TrackRunBox trackRunBox = (TrackRunBox) movieFragmentBox.getTrackRunBoxes().get(0);
        trackRunBox.setDataOffset(1);
        trackRunBox.setDataOffset((int) (movieFragmentBox.getSize() + 8));
        return movieFragmentBox;
    }

    protected Box createMvhd(Movie movie) {
        MovieHeaderBox movieHeaderBox = new MovieHeaderBox();
        movieHeaderBox.setVersion(1);
        movieHeaderBox.setCreationTime(new Date());
        movieHeaderBox.setModificationTime(new Date());
        long timescale = movie.getTimescale();
        long j = 0;
        long j2 = 0;
        for (Track track : movie.getTracks()) {
            long duration = (getDuration(track) * timescale) / track.getTrackMetaData().getTimescale();
            if (duration > j2) {
                j2 = duration;
            }
        }
        movieHeaderBox.setDuration(j2);
        movieHeaderBox.setTimescale(timescale);
        for (Track track2 : movie.getTracks()) {
            if (j < track2.getTrackMetaData().getTrackId()) {
                j = track2.getTrackMetaData().getTrackId();
            }
        }
        movieHeaderBox.setNextTrackId(j + 1);
        return movieHeaderBox;
    }

    protected Box createMoov(Movie movie) {
        MovieBox movieBox = new MovieBox();
        movieBox.addBox(createMvhd(movie));
        movieBox.addBox(createMvex(movie));
        for (Track track : movie.getTracks()) {
            movieBox.addBox(createTrak(track, movie));
        }
        return movieBox;
    }

    protected Box createTfra(Track track, Container container) {
        SampleFlags sampleFlags;
        TrackFragmentRandomAccessBox trackFragmentRandomAccessBox;
        LinkedList linkedList;
        Iterator it;
        int i;
        List list;
        int i2;
        int i3;
        Box box;
        List list2;
        TrackFragmentRandomAccessBox trackFragmentRandomAccessBox2 = new TrackFragmentRandomAccessBox();
        trackFragmentRandomAccessBox2.setVersion(1);
        LinkedList linkedList2 = new LinkedList();
        Iterator it2 = container.getBoxes().iterator();
        long j = 0;
        long j2 = 0;
        while (it2.hasNext()) {
            MovieFragmentBox movieFragmentBox = (Box) it2.next();
            if (movieFragmentBox instanceof MovieFragmentBox) {
                List boxes = movieFragmentBox.getBoxes(TrackFragmentBox.class);
                int i4 = 0;
                int i5 = 0;
                while (i5 < boxes.size()) {
                    TrackFragmentBox trackFragmentBox = (TrackFragmentBox) boxes.get(i5);
                    if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == track.getTrackMetaData().getTrackId()) {
                        List boxes2 = trackFragmentBox.getBoxes(TrackRunBox.class);
                        int i6 = 0;
                        while (i6 < boxes2.size()) {
                            LinkedList linkedList3 = new LinkedList();
                            TrackRunBox trackRunBox = (TrackRunBox) boxes2.get(i6);
                            long j3 = j2;
                            int i7 = 0;
                            while (i7 < trackRunBox.getEntries().size()) {
                                TrackRunBox.Entry entry = (TrackRunBox.Entry) trackRunBox.getEntries().get(i7);
                                if (i7 == 0 && trackRunBox.isFirstSampleFlagsPresent()) {
                                    sampleFlags = trackRunBox.getFirstSampleFlags();
                                } else if (trackRunBox.isSampleFlagsPresent()) {
                                    sampleFlags = entry.getSampleFlags();
                                } else {
                                    MovieBox movieBox = null;
                                    for (Box box2 : container.getBoxes()) {
                                        TrackFragmentRandomAccessBox trackFragmentRandomAccessBox3 = trackFragmentRandomAccessBox2;
                                        LinkedList linkedList4 = linkedList2;
                                        Iterator it3 = it2;
                                        int i8 = i7;
                                        List list3 = boxes2;
                                        int i9 = i6;
                                        int i10 = i5;
                                        Box box3 = movieFragmentBox;
                                        List list4 = boxes;
                                        if (box2 instanceof MovieBox) {
                                            movieBox = (MovieBox) box2;
                                        }
                                        movieFragmentBox = box3;
                                        boxes = list4;
                                        i5 = i10;
                                        trackFragmentRandomAccessBox2 = trackFragmentRandomAccessBox3;
                                        linkedList2 = linkedList4;
                                        it2 = it3;
                                        i7 = i8;
                                        boxes2 = list3;
                                        i6 = i9;
                                    }
                                    sampleFlags = null;
                                    for (MovieExtendsBox movieExtendsBox : movieBox.getBoxes(MovieExtendsBox.class)) {
                                        TrackFragmentRandomAccessBox trackFragmentRandomAccessBox4 = trackFragmentRandomAccessBox2;
                                        LinkedList linkedList5 = linkedList2;
                                        Iterator it4 = it2;
                                        int i11 = i7;
                                        List list5 = boxes2;
                                        int i12 = i6;
                                        int i13 = i5;
                                        Box box4 = movieFragmentBox;
                                        List list6 = boxes;
                                        for (TrackExtendsBox trackExtendsBox : movieExtendsBox.getBoxes(TrackExtendsBox.class)) {
                                            if (trackExtendsBox.getTrackId() == track.getTrackMetaData().getTrackId()) {
                                                sampleFlags = trackExtendsBox.getDefaultSampleFlags();
                                            }
                                        }
                                        movieFragmentBox = box4;
                                        boxes = list6;
                                        i5 = i13;
                                        trackFragmentRandomAccessBox2 = trackFragmentRandomAccessBox4;
                                        linkedList2 = linkedList5;
                                        it2 = it4;
                                        i7 = i11;
                                        boxes2 = list5;
                                        i6 = i12;
                                    }
                                }
                                if (sampleFlags == null) {
                                    throw new RuntimeException("Could not find any SampleFlags to indicate random access or not");
                                }
                                if (sampleFlags.getSampleDependsOn() == 2) {
                                    trackFragmentRandomAccessBox = trackFragmentRandomAccessBox2;
                                    linkedList = linkedList2;
                                    it = it2;
                                    i = i7;
                                    list = boxes2;
                                    i2 = i6;
                                    i3 = i5;
                                    box = movieFragmentBox;
                                    list2 = boxes;
                                    linkedList3 = linkedList3;
                                    linkedList3.add(new TrackFragmentRandomAccessBox.Entry(j3, j, i5 + 1, i6 + 1, i7 + 1));
                                } else {
                                    trackFragmentRandomAccessBox = trackFragmentRandomAccessBox2;
                                    linkedList = linkedList2;
                                    it = it2;
                                    i = i7;
                                    list = boxes2;
                                    i2 = i6;
                                    i3 = i5;
                                    box = movieFragmentBox;
                                    list2 = boxes;
                                }
                                j3 += entry.getSampleDuration();
                                i7 = i + 1;
                                movieFragmentBox = box;
                                boxes = list2;
                                i5 = i3;
                                trackFragmentRandomAccessBox2 = trackFragmentRandomAccessBox;
                                linkedList2 = linkedList;
                                it2 = it;
                                boxes2 = list;
                                i6 = i2;
                                i4 = 0;
                            }
                            if (linkedList3.size() == trackRunBox.getEntries().size() && trackRunBox.getEntries().size() > 0) {
                                linkedList2.add((TrackFragmentRandomAccessBox.Entry) linkedList3.get(i4));
                            } else {
                                linkedList2.addAll(linkedList3);
                            }
                            i6++;
                            j2 = j3;
                        }
                        continue;
                    }
                    i5++;
                    movieFragmentBox = movieFragmentBox;
                    boxes = boxes;
                    trackFragmentRandomAccessBox2 = trackFragmentRandomAccessBox2;
                    linkedList2 = linkedList2;
                    it2 = it2;
                    i4 = 0;
                }
                continue;
            }
            j += movieFragmentBox.getSize();
            trackFragmentRandomAccessBox2 = trackFragmentRandomAccessBox2;
            linkedList2 = linkedList2;
            it2 = it2;
        }
        trackFragmentRandomAccessBox2.setEntries(linkedList2);
        trackFragmentRandomAccessBox2.setTrackId(track.getTrackMetaData().getTrackId());
        return trackFragmentRandomAccessBox2;
    }

    protected Box createMfra(Movie movie, Container container) {
        MovieFragmentRandomAccessBox movieFragmentRandomAccessBox = new MovieFragmentRandomAccessBox();
        for (Track track : movie.getTracks()) {
            movieFragmentRandomAccessBox.addBox(createTfra(track, container));
        }
        MovieFragmentRandomAccessOffsetBox movieFragmentRandomAccessOffsetBox = new MovieFragmentRandomAccessOffsetBox();
        movieFragmentRandomAccessBox.addBox(movieFragmentRandomAccessOffsetBox);
        movieFragmentRandomAccessOffsetBox.setMfraSize(movieFragmentRandomAccessBox.getSize());
        return movieFragmentRandomAccessBox;
    }

    protected Box createTrex(Movie movie, Track track) {
        TrackExtendsBox trackExtendsBox = new TrackExtendsBox();
        trackExtendsBox.setTrackId(track.getTrackMetaData().getTrackId());
        trackExtendsBox.setDefaultSampleDescriptionIndex(1L);
        trackExtendsBox.setDefaultSampleDuration(0L);
        trackExtendsBox.setDefaultSampleSize(0L);
        SampleFlags sampleFlags = new SampleFlags();
        if ("soun".equals(track.getHandler()) || "subt".equals(track.getHandler())) {
            sampleFlags.setSampleDependsOn(2);
            sampleFlags.setSampleIsDependedOn(2);
        }
        trackExtendsBox.setDefaultSampleFlags(sampleFlags);
        return trackExtendsBox;
    }

    protected Box createMvex(Movie movie) {
        MovieExtendsBox movieExtendsBox = new MovieExtendsBox();
        MovieExtendsHeaderBox movieExtendsHeaderBox = new MovieExtendsHeaderBox();
        for (Track track : movie.getTracks()) {
            long trackDuration = getTrackDuration(movie, track);
            if (movieExtendsHeaderBox.getFragmentDuration() < trackDuration) {
                movieExtendsHeaderBox.setFragmentDuration(trackDuration);
            }
        }
        movieExtendsBox.addBox(movieExtendsHeaderBox);
        for (Track track2 : movie.getTracks()) {
            movieExtendsBox.addBox(createTrex(movie, track2));
        }
        return movieExtendsBox;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    protected Box createTkhd(Movie movie, Track track) {
        TrackHeaderBox trackHeaderBox = new TrackHeaderBox();
        trackHeaderBox.setVersion(1);
        ?? isEnabled = track.isEnabled();
        int i = isEnabled;
        if (track.isInMovie()) {
            i = isEnabled + 2;
        }
        int i2 = i;
        if (track.isInPreview()) {
            i2 = i + 4;
        }
        int i3 = i2;
        if (track.isInPoster()) {
            i3 = i2 + 8;
        }
        trackHeaderBox.setFlags(i3);
        trackHeaderBox.setAlternateGroup(track.getTrackMetaData().getGroup());
        trackHeaderBox.setCreationTime(track.getTrackMetaData().getCreationTime());
        trackHeaderBox.setDuration(getTrackDuration(movie, track));
        trackHeaderBox.setHeight(track.getTrackMetaData().getHeight());
        trackHeaderBox.setWidth(track.getTrackMetaData().getWidth());
        trackHeaderBox.setLayer(track.getTrackMetaData().getLayer());
        trackHeaderBox.setModificationTime(new Date());
        trackHeaderBox.setTrackId(track.getTrackMetaData().getTrackId());
        trackHeaderBox.setVolume(track.getTrackMetaData().getVolume());
        return trackHeaderBox;
    }

    private long getTrackDuration(Movie movie, Track track) {
        return (getDuration(track) * movie.getTimescale()) / track.getTrackMetaData().getTimescale();
    }

    protected Box createMdhd(Movie movie, Track track) {
        MediaHeaderBox mediaHeaderBox = new MediaHeaderBox();
        mediaHeaderBox.setCreationTime(track.getTrackMetaData().getCreationTime());
        mediaHeaderBox.setDuration(getDuration(track));
        mediaHeaderBox.setTimescale(track.getTrackMetaData().getTimescale());
        mediaHeaderBox.setLanguage(track.getTrackMetaData().getLanguage());
        return mediaHeaderBox;
    }

    protected Box createStbl(Movie movie, Track track) {
        SampleTableBox sampleTableBox = new SampleTableBox();
        sampleTableBox.addBox(track.getSampleDescriptionBox());
        sampleTableBox.addBox(new TimeToSampleBox());
        sampleTableBox.addBox(new StaticChunkOffsetBox());
        return sampleTableBox;
    }

    protected Box createMinf(Track track, Movie movie) {
        MediaInformationBox mediaInformationBox = new MediaInformationBox();
        mediaInformationBox.addBox(track.mo138getMediaHeaderBox());
        mediaInformationBox.addBox(createDinf(movie, track));
        mediaInformationBox.addBox(createStbl(movie, track));
        return mediaInformationBox;
    }

    protected Box createMdiaHdlr(Track track, Movie movie) {
        HandlerBox handlerBox = new HandlerBox();
        handlerBox.setHandlerType(track.getHandler());
        return handlerBox;
    }

    protected Box createMdia(Track track, Movie movie) {
        MediaBox mediaBox = new MediaBox();
        mediaBox.addBox(createMdhd(movie, track));
        mediaBox.addBox(createMdiaHdlr(track, movie));
        mediaBox.addBox(createMinf(track, movie));
        return mediaBox;
    }

    protected Box createTrak(Track track, Movie movie) {
        Logger logger = LOG;
        logger.fine("Creating Track " + track);
        TrackBox trackBox = new TrackBox();
        trackBox.addBox(createTkhd(movie, track));
        trackBox.addBox(createMdia(track, movie));
        return trackBox;
    }

    protected DataInformationBox createDinf(Movie movie, Track track) {
        DataInformationBox dataInformationBox = new DataInformationBox();
        DataReferenceBox dataReferenceBox = new DataReferenceBox();
        dataInformationBox.addBox(dataReferenceBox);
        DataEntryUrlBox dataEntryUrlBox = new DataEntryUrlBox();
        dataEntryUrlBox.setFlags(1);
        dataReferenceBox.addBox(dataEntryUrlBox);
        return dataInformationBox;
    }

    public FragmentIntersectionFinder getFragmentIntersectionFinder() {
        return this.intersectionFinder;
    }

    public void setIntersectionFinder(FragmentIntersectionFinder fragmentIntersectionFinder) {
        this.intersectionFinder = fragmentIntersectionFinder;
    }

    protected long getDuration(Track track) {
        long j = 0;
        for (TimeToSampleBox.Entry entry : track.getDecodingTimeEntries()) {
            j += entry.getCount() * entry.getDelta();
        }
        return j;
    }
}