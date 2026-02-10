package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.TimeToSampleBox;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import java.util.Arrays;
import java.util.List;

public class TwoSecondIntersectionFinder implements FragmentIntersectionFinder {
    private int fragmentLength;

    public TwoSecondIntersectionFinder() {
        this.fragmentLength = 2;
    }

    public TwoSecondIntersectionFinder(int i) {
        this.fragmentLength = i;
    }

    protected long getDuration(Track track) {
        long j = 0;
        for (TimeToSampleBox.Entry entry : track.getDecodingTimeEntries()) {
            j += entry.getCount() * entry.getDelta();
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder
    public long[] sampleNumbers(Track track, Movie movie) {
        int timescale;
        List<TimeToSampleBox.Entry> decodingTimeEntries = track.getDecodingTimeEntries();
        double d = 0.0d;
        for (Track track2 : movie.getTracks()) {
            double duration = getDuration(track2) / track2.getTrackMetaData().getTimescale();
            if (d < duration) {
                d = duration;
            }
        }
        int ceil = ((int) Math.ceil(d / this.fragmentLength)) - 1;
        int i = ceil < 1 ? 1 : ceil;
        long[] jArr = new long[i];
        long j = -1;
        Arrays.fill(jArr, -1L);
        jArr[0] = 1;
        long j2 = 0;
        int i2 = 0;
        for (TimeToSampleBox.Entry entry : decodingTimeEntries) {
            for (int i3 = 0; i3 < entry.getCount() && (timescale = ((int) ((j2 / track.getTrackMetaData().getTimescale()) / this.fragmentLength)) + 1) < i; i3++) {
                i2++;
                jArr[timescale] = i2;
                j2 += entry.getDelta();
            }
            j = -1;
        }
        long j3 = i2 + 1;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            if (jArr[i4] == j) {
                jArr[i4] = j3;
            }
            j3 = jArr[i4];
        }
        return jArr;
    }
}