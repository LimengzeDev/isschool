package com.google.android.exoplayer2.video;

@Deprecated
public interface VideoListener {

    /* renamed from: com.google.android.exoplayer2.video.VideoListener$-CC */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static void $default$onRenderedFirstFrame(VideoListener _this) {
        }

        public static void $default$onSurfaceSizeChanged(VideoListener _this, int width, int height) {
        }

        @Deprecated
        public static void $default$onVideoSizeChanged(VideoListener _this, int width, int height, int unappliedRotationDegrees, float pixelWidthHeightRatio) {
        }

        public static void $default$onVideoSizeChanged(VideoListener _this, VideoSize videoSize) {
        }
    }

    void onRenderedFirstFrame();

    void onSurfaceSizeChanged(int width, int height);

    @Deprecated
    void onVideoSizeChanged(int width, int height, int unappliedRotationDegrees, float pixelWidthHeightRatio);

    void onVideoSizeChanged(VideoSize videoSize);
}