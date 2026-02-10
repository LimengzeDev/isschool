package com.googlecode.mp4parser.authoring.adaptivestreaming;

import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.FragmentIntersectionFinder;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Logger;

public abstract class AbstractManifestWriter implements ManifestWriter {
    private static final Logger LOG = Logger.getLogger(AbstractManifestWriter.class.getName());
    protected long[] audioFragmentsDurations;
    private FragmentIntersectionFinder intersectionFinder;
    protected long[] videoFragmentsDurations;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractManifestWriter(FragmentIntersectionFinder fragmentIntersectionFinder) {
        this.intersectionFinder = fragmentIntersectionFinder;
    }

    @Override // com.googlecode.mp4parser.authoring.adaptivestreaming.ManifestWriter
    public long[] calculateFragmentDurations(Track track, Movie movie) {
        long[] sampleNumbers = this.intersectionFinder.sampleNumbers(track, movie);
        long[] jArr = new long[sampleNumbers.length];
        int i = 0;
        int i2 = 1;
        for (TimeToSampleBox.Entry entry : track.getDecodingTimeEntries()) {
            int l2i = CastUtils.l2i(entry.getCount()) + i2;
            while (i2 < l2i) {
                if (i != sampleNumbers.length - 1) {
                    int i3 = i + 1;
                    if (i2 == sampleNumbers[i3]) {
                        i = i3;
                    }
                }
                jArr[i] = jArr[i] + entry.getDelta();
                i2++;
            }
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.adaptivestreaming.ManifestWriter
    public long getBitrate(Track track) {
        long j = 0;
        for (Sample sample : track.getSamples()) {
            j += sample.remaining();
        }
        return (long) ((j * 8) / (getDuration(track) / track.getTrackMetaData().getTimescale()));
    }

    protected static long getDuration(Track track) {
        long j = 0;
        for (TimeToSampleBox.Entry entry : track.getDecodingTimeEntries()) {
            j += entry.getCount() * entry.getDelta();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long[] checkFragmentsAlign(long[] jArr, long[] jArr2) throws IOException {
        if (jArr != null && jArr.length != 0) {
            long[] jArr3 = new long[jArr.length - 1];
            System.arraycopy(jArr, 0, jArr3, 0, jArr.length - 1);
            long[] jArr4 = new long[jArr2.length - 1];
            System.arraycopy(jArr2, 0, jArr4, 0, jArr2.length - 1);
            if (!Arrays.equals(jArr4, jArr3)) {
                StringBuilder sb = new StringBuilder(String.valueOf("" + jArr.length));
                sb.append("Reference     :  [");
                String sb2 = sb.toString();
                for (long j : jArr) {
                    sb2 = String.valueOf(sb2) + String.format("%10d,", Long.valueOf(j));
                }
                LOG.warning(String.valueOf(sb2) + "]");
                StringBuilder sb3 = new StringBuilder(String.valueOf("" + jArr2.length));
                sb3.append("Current       :  [");
                String sb4 = sb3.toString();
                for (long j2 : jArr2) {
                    sb4 = String.valueOf(sb4) + String.format("%10d,", Long.valueOf(j2));
                }
                LOG.warning(String.valueOf(sb4) + "]");
                throw new IOException("Track does not have the same fragment borders as its predecessor.");
            }
        }
        return jArr2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getFormat(AbstractSampleEntry abstractSampleEntry) {
        String type = abstractSampleEntry.getType();
        return (type.equals("encv") || type.equals("enca") || type.equals("encv")) ? ((OriginalFormatBox) abstractSampleEntry.getBoxes(OriginalFormatBox.class, true).get(0)).getDataFormat() : type;
    }
}