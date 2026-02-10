package com.googlecode.mp4parser.authoring.adaptivestreaming;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.SoundMediaHeaderBox;
import com.coremedia.iso.boxes.VideoMediaHeaderBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.google.android.exoplayer2.util.MimeTypes;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.builder.FragmentedMp4Builder;
import com.googlecode.mp4parser.authoring.builder.SyncSampleIntersectFinderImpl;
import com.googlecode.mp4parser.authoring.tracks.ChangeTimeScaleTrack;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.logging.Logger;

public class FlatPackageWriterImpl implements PackageWriter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static Logger LOG = Logger.getLogger(FlatPackageWriterImpl.class.getName());
    private boolean debugOutput;
    ManifestWriter manifestWriter;
    private File outputDirectory;
    long timeScale = 10000000;
    private FragmentedMp4Builder ismvBuilder = new FragmentedMp4Builder();

    public FlatPackageWriterImpl() {
        SyncSampleIntersectFinderImpl syncSampleIntersectFinderImpl = new SyncSampleIntersectFinderImpl();
        this.ismvBuilder.setIntersectionFinder(syncSampleIntersectFinderImpl);
        this.manifestWriter = new FlatManifestWriterImpl(syncSampleIntersectFinderImpl);
    }

    public FlatPackageWriterImpl(int i) {
        SyncSampleIntersectFinderImpl syncSampleIntersectFinderImpl = new SyncSampleIntersectFinderImpl(i);
        this.ismvBuilder.setIntersectionFinder(syncSampleIntersectFinderImpl);
        this.manifestWriter = new FlatManifestWriterImpl(syncSampleIntersectFinderImpl);
    }

    public void setOutputDirectory(File file) {
        this.outputDirectory = file;
    }

    public void setDebugOutput(boolean z) {
        this.debugOutput = z;
    }

    public void setIsmvBuilder(FragmentedMp4Builder fragmentedMp4Builder) {
        this.ismvBuilder = fragmentedMp4Builder;
        this.manifestWriter = new FlatManifestWriterImpl(fragmentedMp4Builder.getFragmentIntersectionFinder());
    }

    public void setManifestWriter(ManifestWriter manifestWriter) {
        this.manifestWriter = manifestWriter;
    }

    @Override // com.googlecode.mp4parser.authoring.adaptivestreaming.PackageWriter
    public void write(Movie movie) throws IOException {
        File file;
        if (this.debugOutput) {
            this.outputDirectory.mkdirs();
            Container build = new DefaultMp4Builder().build(movie);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.outputDirectory, "debug_1_muxed.mp4"));
            build.writeContainer(fileOutputStream.getChannel());
            fileOutputStream.close();
        }
        Movie correctTimescale = correctTimescale(removeUnknownTracks(movie));
        if (this.debugOutput) {
            Container build2 = new DefaultMp4Builder().build(correctTimescale);
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.outputDirectory, "debug_2_timescale.mp4"));
            build2.writeContainer(fileOutputStream2.getChannel());
            fileOutputStream2.close();
        }
        Container build3 = this.ismvBuilder.build(correctTimescale);
        if (this.debugOutput) {
            FileOutputStream fileOutputStream3 = new FileOutputStream(new File(this.outputDirectory, "debug_3_fragmented.mp4"));
            build3.writeContainer(fileOutputStream3.getChannel());
            fileOutputStream3.close();
        }
        for (Track track : correctTimescale.getTracks()) {
            String l = Long.toString(this.manifestWriter.getBitrate(track));
            long trackId = track.getTrackMetaData().getTrackId();
            Iterator it = build3.getBoxes().iterator();
            if (track.mo138getMediaHeaderBox() instanceof SoundMediaHeaderBox) {
                file = new File(this.outputDirectory, MimeTypes.BASE_TYPE_AUDIO);
            } else if (track.mo138getMediaHeaderBox() instanceof VideoMediaHeaderBox) {
                file = new File(this.outputDirectory, MimeTypes.BASE_TYPE_VIDEO);
            } else {
                PrintStream printStream = System.err;
                printStream.println("Skipping Track with handler " + track.getHandler() + " and " + track.mo138getMediaHeaderBox().getClass().getSimpleName());
            }
            File file2 = new File(file, l);
            file2.mkdirs();
            Logger logger = LOG;
            logger.finer("Created : " + file2.getCanonicalPath());
            long[] calculateFragmentDurations = this.manifestWriter.calculateFragmentDurations(track, correctTimescale);
            long j = 0;
            char c = 0;
            int i = 0;
            while (it.hasNext()) {
                MovieFragmentBox movieFragmentBox = (Box) it.next();
                if ((movieFragmentBox instanceof MovieFragmentBox) && movieFragmentBox.getTrackNumbers()[c] == trackId) {
                    FileOutputStream fileOutputStream4 = new FileOutputStream(new File(file2, Long.toString(j)));
                    int i2 = i + 1;
                    j += calculateFragmentDurations[i];
                    FileChannel channel = fileOutputStream4.getChannel();
                    movieFragmentBox.getBox(channel);
                    ((Box) it.next()).getBox(channel);
                    channel.truncate(channel.position());
                    channel.close();
                    i = i2;
                }
                c = 0;
            }
        }
        FileWriter fileWriter = new FileWriter(new File(this.outputDirectory, "Manifest"));
        fileWriter.write(this.manifestWriter.getManifest(correctTimescale));
        fileWriter.close();
    }

    private Movie removeUnknownTracks(Movie movie) {
        Movie movie2 = new Movie();
        for (Track track : movie.getTracks()) {
            if ("vide".equals(track.getHandler()) || "soun".equals(track.getHandler())) {
                movie2.addTrack(track);
            } else {
                Logger logger = LOG;
                logger.fine("Removed track " + track);
            }
        }
        return movie2;
    }

    public Movie correctTimescale(Movie movie) {
        Movie movie2 = new Movie();
        for (Track track : movie.getTracks()) {
            movie2.addTrack(new ChangeTimeScaleTrack(track, this.timeScale, this.ismvBuilder.getFragmentIntersectionFinder().sampleNumbers(track, movie)));
        }
        return movie2;
    }
}