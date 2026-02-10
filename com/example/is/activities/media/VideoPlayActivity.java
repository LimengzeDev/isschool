package com.example.is.activities.media;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.content.ContextCompat;
import com.example.is.R;
import com.example.is.broadcast.ConnectionReceiver;
import com.example.is.utils.media.MediaUtils;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.video.VideoListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.Cancelable;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.List;
import java.util.Map;

public class VideoPlayActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final String INTENT_KEY_LIVE_STREAM = "liveStreaming";
    private static final String INTENT_KEY_LOACL_URL = "localurl";
    private static final String INTENT_KEY_URL = "url";
    private static final int MESSAGE_ID_RECONNECTING = 1;
    private static final String TAG = "PLVideoTextureActivity";
    private ImageView btnDelete;
    private Button btnFull;
    private TextView btnShare;
    private boolean click2Close;
    private Button clickCloseView;
    private Cancelable httpCancelable;
    private String internetUrl;
    private boolean isPlayLandscape;
    private String localUrl;
    private OrientationEventListener mOrientationListener;
    private SimpleExoPlayer mPlayer;
    private PlayerView mVideoView;
    private boolean needAgain;
    private boolean needBackController;
    private boolean needController;
    private boolean needDelete;
    private boolean needDownload;
    private boolean needFull;
    private ConnectionReceiver receiver;
    private RelativeLayout titleLayout;
    private String mVideoPath = null;
    private int mRotation = 0;
    private boolean mIsActivityPaused = true;
    private int mIsLiveStreaming = 1;
    private boolean mIsLand = false;
    private boolean mClick = false;
    private boolean mClickLand = true;
    private boolean mClickPort = true;
    private Player.Listener mPlayerListener = new Player.Listener() { // from class: com.example.is.activities.media.VideoPlayActivity.3
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            Player.Listener.-CC.$default$onAudioAttributesChanged(this, audioAttributes);
        }

        public /* synthetic */ void onAudioSessionIdChanged(int i) {
            Player.Listener.-CC.$default$onAudioSessionIdChanged(this, i);
        }

        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            Player.Listener.-CC.$default$onAvailableCommandsChanged(this, commands);
        }

        public /* synthetic */ void onCues(List list) {
            Player.Listener.-CC.$default$onCues(this, list);
        }

        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            Player.Listener.-CC.$default$onDeviceInfoChanged(this, deviceInfo);
        }

        public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            Player.Listener.-CC.$default$onDeviceVolumeChanged(this, i, z);
        }

        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            Player.Listener.-CC.$default$onEvents(this, player, events);
        }

        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            Player.Listener.-CC.$default$onIsLoadingChanged(this, z);
        }

        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            Player.Listener.-CC.$default$onIsPlayingChanged(this, z);
        }

        public /* synthetic */ void onLoadingChanged(boolean z) {
            Player.EventListener.-CC.$default$onLoadingChanged(this, z);
        }

        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(int i) {
            Player.EventListener.-CC.$default$onMaxSeekToPreviousPositionChanged(this, i);
        }

        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            Player.Listener.-CC.$default$onMediaItemTransition(this, mediaItem, i);
        }

        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.-CC.$default$onMediaMetadataChanged(this, mediaMetadata);
        }

        public /* synthetic */ void onMetadata(Metadata metadata) {
            Player.Listener.-CC.$default$onMetadata(this, metadata);
        }

        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            Player.Listener.-CC.$default$onPlayWhenReadyChanged(this, z, i);
        }

        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            Player.Listener.-CC.$default$onPlaybackParametersChanged(this, playbackParameters);
        }

        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            Player.Listener.-CC.$default$onPlaybackSuppressionReasonChanged(this, i);
        }

        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            Player.Listener.-CC.$default$onPlayerErrorChanged(this, playbackException);
        }

        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            Player.EventListener.-CC.$default$onPlayerStateChanged(this, z, i);
        }

        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.-CC.$default$onPlaylistMetadataChanged(this, mediaMetadata);
        }

        public /* synthetic */ void onPositionDiscontinuity(int i) {
            Player.EventListener.-CC.$default$onPositionDiscontinuity(this, i);
        }

        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            Player.Listener.-CC.$default$onPositionDiscontinuity(this, positionInfo, positionInfo2, i);
        }

        public /* synthetic */ void onRenderedFirstFrame() {
            Player.Listener.-CC.$default$onRenderedFirstFrame(this);
        }

        public /* synthetic */ void onRepeatModeChanged(int i) {
            Player.Listener.-CC.$default$onRepeatModeChanged(this, i);
        }

        public /* synthetic */ void onSeekBackIncrementChanged(long j) {
            Player.Listener.-CC.$default$onSeekBackIncrementChanged(this, j);
        }

        public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            Player.Listener.-CC.$default$onSeekForwardIncrementChanged(this, j);
        }

        public /* synthetic */ void onSeekProcessed() {
            Player.EventListener.-CC.$default$onSeekProcessed(this);
        }

        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            Player.Listener.-CC.$default$onShuffleModeEnabledChanged(this, z);
        }

        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            Player.Listener.-CC.$default$onSkipSilenceEnabledChanged(this, z);
        }

        public /* synthetic */ void onStaticMetadataChanged(List list) {
            Player.EventListener.-CC.$default$onStaticMetadataChanged(this, list);
        }

        public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            Player.Listener.-CC.$default$onSurfaceSizeChanged(this, i, i2);
        }

        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
            Player.Listener.-CC.$default$onTimelineChanged(this, timeline, i);
        }

        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            Player.Listener.-CC.$default$onTracksChanged(this, trackGroupArray, trackSelectionArray);
        }

        public /* synthetic */ void onVideoSizeChanged(int i, int i2, int i3, float f) {
            VideoListener.-CC.$default$onVideoSizeChanged(this, i, i2, i3, f);
        }

        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            Player.Listener.-CC.$default$onVideoSizeChanged(this, videoSize);
        }

        public /* synthetic */ void onVolumeChanged(float f) {
            Player.Listener.-CC.$default$onVolumeChanged(this, f);
        }

        public void onPlayerError(PlaybackException playbackException) {
            Player.Listener.-CC.$default$onPlayerError(this, playbackException);
        }

        public void onPlaybackStateChanged(int i) {
            if (i == 4) {
                if (VideoPlayActivity.this.needAgain) {
                    VideoPlayActivity.this.mPlayer.seekTo(0L);
                    VideoPlayActivity.this.mPlayer.play();
                } else {
                    VideoPlayActivity.this.finish();
                }
            }
            Player.Listener.-CC.$default$onPlaybackStateChanged(this, i);
        }
    };
    private int count = 0;
    protected Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.example.is.activities.media.VideoPlayActivity.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            if (VideoPlayActivity.this.mIsActivityPaused) {
                VideoPlayActivity.this.finish();
            } else if (!MediaUtils.isNetworkAvailable(VideoPlayActivity.this)) {
                if (VideoPlayActivity.this.count <= 3) {
                    VideoPlayActivity.this.sendReconnectMessage();
                } else {
                    VideoPlayActivity.this.showToastMsg(R.string.network_error_tyr_later);
                    VideoPlayActivity.this.finish();
                }
                VideoPlayActivity.access$508(VideoPlayActivity.this);
            } else {
                VideoPlayActivity.this.mPlayer.setMediaItem(MediaItem.fromUri(VideoPlayActivity.this.mVideoPath));
                VideoPlayActivity.this.mPlayer.prepare();
                VideoPlayActivity.this.mPlayer.play();
            }
        }
    };

    static /* synthetic */ int access$508(VideoPlayActivity videoPlayActivity) {
        int i = videoPlayActivity.count;
        videoPlayActivity.count = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setOptions() {
        SimpleExoPlayer build = new SimpleExoPlayer.Builder(this).build();
        this.mPlayer = build;
        this.mVideoView.setPlayer(build);
        this.mPlayer.setMediaItem(MediaItem.fromUri(this.mVideoPath));
        this.mPlayer.prepare();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        startListener();
        setContentView(R.layout.activity_pl_video_texture);
        findViews();
        if (bundle != null) {
            this.localUrl = bundle.getString(INTENT_KEY_LOACL_URL);
            this.internetUrl = bundle.getString("url");
            this.mIsLiveStreaming = bundle.getInt(INTENT_KEY_LIVE_STREAM, 0);
            this.needDelete = bundle.getBoolean("needDelete", false);
            this.needFull = bundle.getBoolean("needfull", true);
            this.needDownload = bundle.getBoolean("download", false);
            this.needController = bundle.getBoolean("controller", true);
            this.needBackController = bundle.getBoolean("needBack", true);
            this.click2Close = bundle.getBoolean("click_close", false);
            this.needAgain = bundle.getBoolean("play_again", false);
            this.isPlayLandscape = bundle.getBoolean("play_landscape", false);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.localUrl = intent.getStringExtra(INTENT_KEY_LOACL_URL);
                this.internetUrl = intent.getStringExtra("url");
                this.mIsLiveStreaming = intent.getIntExtra(INTENT_KEY_LIVE_STREAM, 0);
                this.needDelete = intent.getBooleanExtra("needDelete", false);
                this.needFull = intent.getBooleanExtra("needfull", true);
                this.needDownload = intent.getBooleanExtra("download", false);
                this.needController = intent.getBooleanExtra("controller", true);
                this.needBackController = intent.getBooleanExtra("needBack", true);
                this.click2Close = intent.getBooleanExtra("click_close", false);
                this.needAgain = intent.getBooleanExtra("play_again", false);
                this.isPlayLandscape = intent.getBooleanExtra("play_landscape", false);
            } else {
                ToastUtil.showToast(this, (int) R.string.toast_play_no_url);
                finish();
            }
        }
        if (this.needDownload && IsStringUtil.isEmpty(this.internetUrl)) {
            this.needDownload = false;
        }
        if (this.isPlayLandscape) {
            setRequestedOrientation(0);
        } else {
            setRequestedOrientation(1);
        }
        if (this.needDelete) {
            this.btnDelete.setVisibility(0);
        } else {
            this.btnDelete.setVisibility(8);
        }
        if (this.needFull) {
            this.btnFull.setVisibility(0);
        } else {
            this.btnFull.setVisibility(4);
        }
        this.mVideoView.setUseController(this.needController);
        if (this.needBackController) {
            this.titleLayout.setVisibility(0);
        } else {
            this.titleLayout.setVisibility(8);
        }
        if (this.click2Close) {
            this.clickCloseView.setVisibility(0);
            this.clickCloseView.setOnClickListener(this);
        } else {
            this.clickCloseView.setVisibility(8);
        }
        this.receiver = new ConnectionReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.setPriority(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.receiver, intentFilter);
        this.btnShare.setVisibility(4);
        if (this.needDownload) {
            String str = this.localUrl;
            if (str == null || str.equals("") || !new File(this.localUrl).exists()) {
                String str2 = this.internetUrl;
                if (str2 == null || str2.equals("")) {
                    showToastMsg(R.string.video_error_video_path);
                    finish();
                    return;
                }
                String downloadPath = getDownloadPath(this.internetUrl);
                File file = new File(downloadPath);
                if (!file.exists()) {
                    downloadFile(this.internetUrl, downloadPath);
                    return;
                } else if (!file.isFile()) {
                    file.delete();
                    downloadFile(this.internetUrl, downloadPath);
                    return;
                } else {
                    this.mVideoPath = "file://" + downloadPath;
                    startPlay();
                    this.btnShare.setVisibility(0);
                    return;
                }
            }
            this.mVideoPath = "file://" + this.localUrl;
            startPlay();
            this.btnShare.setVisibility(0);
            return;
        }
        String str3 = this.localUrl;
        if (str3 == null || str3.equals("") || !new File(this.localUrl).exists()) {
            String str4 = this.internetUrl;
            if (str4 == null || str4.equals("")) {
                showToastMsg(R.string.video_error_video_path);
                finish();
                return;
            }
            this.mVideoPath = this.internetUrl;
        } else {
            this.mVideoPath = "file://" + this.localUrl;
            this.btnShare.setVisibility(0);
        }
        startPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startPlay() {
        if (IsStringUtil.isEmpty(this.mVideoPath)) {
            return;
        }
        if (this.mVideoPath.startsWith("file://")) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                PermissionDialog.showPermissionDialog(this, getString(2131821572), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.2
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        VideoPlayActivity.this.finish();
                    }
                });
                return;
            }
            setOptions();
            this.mPlayer.addListener(this.mPlayerListener);
            this.mPlayer.play();
            return;
        }
        setOptions();
        this.mPlayer.addListener(this.mPlayerListener);
        this.mPlayer.play();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.media.VideoPlayActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(VideoPlayActivity.this).permission(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.media.VideoPlayActivity.1.2
                public void onAction(List<String> list) {
                    VideoPlayActivity.this.setOptions();
                    VideoPlayActivity.this.mPlayer.addListener(VideoPlayActivity.this.mPlayerListener);
                    VideoPlayActivity.this.mPlayer.play();
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.media.VideoPlayActivity.1.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(VideoPlayActivity.this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(VideoPlayActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(VideoPlayActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131822020);
                        iSAlertDialog2.setMessage(VideoPlayActivity.this.getString(2131821572));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.1.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.1.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                            }
                        });
                        iSAlertDialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.media.VideoPlayActivity.1.1.3
                            @Override // android.content.DialogInterface.OnDismissListener
                            public void onDismiss(DialogInterface dialogInterface) {
                                VideoPlayActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast(VideoPlayActivity.this, 2131821572);
                    VideoPlayActivity.this.finish();
                }
            }).start();
        }
    }

    private void findViews() {
        this.mVideoView = findViewById(R.id.VideoView);
        this.clickCloseView = (Button) findViewById(R.id.btn_close_view);
        this.btnFull = (Button) findViewById(R.id.full_btn);
        this.btnDelete = (ImageView) findViewById(R.id.delete_btn);
        this.btnShare = (TextView) findViewById(R.id.share_btn);
        this.titleLayout = (RelativeLayout) findViewById(R.id.rl_control);
        this.btnFull.setOnClickListener(this);
        ((TextView) findViewById(R.id.back_tv)).setOnClickListener(this);
        this.btnDelete.setOnClickListener(this);
        this.btnShare.setOnClickListener(this);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_LOACL_URL, BaseStringUtil.getUnNullString(this.localUrl));
        bundle.putString("url", BaseStringUtil.getUnNullString(this.internetUrl));
        bundle.putInt(INTENT_KEY_LIVE_STREAM, this.mIsLiveStreaming);
        bundle.putBoolean("needDelete", this.needDelete);
        bundle.putBoolean("needfull", this.needFull);
        bundle.putBoolean("download", this.needDownload);
        bundle.putBoolean("controller", this.needController);
        bundle.putBoolean("needBack", this.needBackController);
        bundle.putBoolean("click_close", this.click2Close);
        bundle.putBoolean("play_again", this.needAgain);
        bundle.putBoolean("play_landscape", this.isPlayLandscape);
        super.onSaveInstanceState(bundle);
    }

    protected void onPause() {
        super.onPause();
        this.mVideoView.onPause();
        this.mIsActivityPaused = true;
    }

    protected void onResume() {
        super.onResume();
        this.mIsActivityPaused = false;
        this.mVideoView.onResume();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.mPlayer.release();
        Cancelable cancelable = this.httpCancelable;
        if (cancelable != null) {
            cancelable.cancel();
        }
        ConnectionReceiver connectionReceiver = this.receiver;
        if (connectionReceiver != null) {
            unregisterReceiver(connectionReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReconnectMessage() {
        showToastMsg(R.string.reconnection);
        this.mHandler.removeCallbacksAndMessages(null);
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(1), 3000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startListener() {
        OrientationEventListener orientationEventListener = new OrientationEventListener(this) { // from class: com.example.is.activities.media.VideoPlayActivity.5
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                if ((i >= 0 && i <= 30) || i >= 330) {
                    if (VideoPlayActivity.this.mClick) {
                        if (!VideoPlayActivity.this.mIsLand || VideoPlayActivity.this.mClickLand) {
                            VideoPlayActivity.this.mClickPort = true;
                            VideoPlayActivity.this.mClick = false;
                            VideoPlayActivity.this.mIsLand = false;
                        }
                    } else if (VideoPlayActivity.this.mIsLand || VideoPlayActivity.this.getString(R.string.full).equals(VideoPlayActivity.this.btnFull.getText().toString())) {
                    } else {
                        VideoPlayActivity.this.btnFull.setText(VideoPlayActivity.this.getString(R.string.full));
                    }
                } else if (i < 230 || i > 310) {
                } else {
                    if (VideoPlayActivity.this.mClick) {
                        if (VideoPlayActivity.this.mIsLand || VideoPlayActivity.this.mClickPort) {
                            VideoPlayActivity.this.mClickLand = true;
                            VideoPlayActivity.this.mClick = false;
                            VideoPlayActivity.this.mIsLand = true;
                        }
                    } else if (!VideoPlayActivity.this.mIsLand || VideoPlayActivity.this.getString(R.string.restore).equals(VideoPlayActivity.this.btnFull.getText().toString())) {
                    } else {
                        VideoPlayActivity.this.btnFull.setText(VideoPlayActivity.this.getString(R.string.restore));
                    }
                }
            }
        };
        this.mOrientationListener = orientationEventListener;
        orientationEventListener.enable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_tv /* 2131361891 */:
                this.mOrientationListener.disable();
                finish();
                return;
            case R.id.btn_close_view /* 2131361912 */:
                this.mOrientationListener.disable();
                finish();
                return;
            case R.id.delete_btn /* 2131362045 */:
                Intent intent = new Intent();
                intent.putExtra("delete_video", true);
                setResult(-1, intent);
                finish();
                return;
            case R.id.full_btn /* 2131362204 */:
                this.mClick = true;
                if (!this.mIsLand) {
                    setRequestedOrientation(0);
                    this.btnFull.setText(R.string.restore);
                    this.mIsLand = true;
                    this.mClickLand = false;
                    return;
                }
                setRequestedOrientation(1);
                this.btnFull.setText(R.string.full);
                this.mIsLand = false;
                this.mClickPort = false;
                return;
            case R.id.share_btn /* 2131362729 */:
                this.mVideoView.onPause();
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
                iSAlertDialog.setIcon((int) R.drawable.isabout);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(getString(R.string.alert_share_to));
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.6
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        iSAlertDialog2.dismiss();
                        VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                        videoPlayActivity.shareToWechat(videoPlayActivity.localUrl);
                    }
                });
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.show();
                return;
            default:
                return;
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.mOrientationListener.disable();
            Cancelable cancelable = this.httpCancelable;
            if (cancelable != null) {
                cancelable.cancel();
            }
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }

    public String getDownloadPath(String str) {
        String str2 = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/video/";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str2 + (BaseStringUtil.md5Codingispad(str) + ".mp4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void shareToWechat(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        showLoading(2131821266, false);
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912", false);
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.filePath = FileUtils.getWeiChartFileUri(this, new File(str));
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXFileObject);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = System.currentTimeMillis() + "";
        req.message = wXMediaMessage;
        req.scene = 0;
        createWXAPI.sendReq(req);
        hideLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void downloadFile(final String str, final String str2) {
        if (Build.VERSION.SDK_INT >= 30) {
            gotoDownload(str, str2);
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821568), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.7
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AndPermission.with(VideoPlayActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.media.VideoPlayActivity.7.2
                        public void onAction(List<String> list) {
                            VideoPlayActivity.this.gotoDownload(str, str2);
                        }
                    }).onDenied(new Action() { // from class: com.example.is.activities.media.VideoPlayActivity.7.1
                        public void onAction(List<String> list) {
                            if (AndPermission.hasAlwaysDeniedPermission(VideoPlayActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                                final SettingService permissionSetting = AndPermission.permissionSetting(VideoPlayActivity.this);
                                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(VideoPlayActivity.this, 2131886361);
                                iSAlertDialog2.setTitle(2131822020);
                                iSAlertDialog2.setMessage(VideoPlayActivity.this.getString(2131821568));
                                iSAlertDialog2.setCancelable(false);
                                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.7.1.1
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.execute();
                                    }
                                });
                                iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.VideoPlayActivity.7.1.2
                                    public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                        iSAlertDialog3.dismiss();
                                        permissionSetting.cancel();
                                    }
                                });
                                iSAlertDialog2.show();
                                return;
                            }
                            ToastUtil.showToast(VideoPlayActivity.this, 2131821568);
                        }
                    }).start();
                }
            }, (ISAlertDialog.OnClickListener) null);
        } else {
            gotoDownload(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoDownload(String str, String str2) {
        this.httpCancelable = ISHttpUtils.download(str, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.activities.media.VideoPlayActivity.8
            public void onFinish() {
            }

            public void onSuccess(File file) {
                VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
                videoPlayActivity.mVideoPath = "file://" + file.getPath();
                VideoPlayActivity.this.startPlay();
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(VideoPlayActivity.this, str3);
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(VideoPlayActivity.this, (int) R.string.alert_message_error);
            }

            public void onProgress(double d) {
                Log.e("cjqlog", "onProgress " + d);
            }

            public void onCancelled() {
                ToastUtil.showToast(VideoPlayActivity.this, (int) R.string.alert_message_cancel);
            }
        }, str2, false);
    }

    public static void startActivity(Activity activity, String str, String str2, int i, int i2) {
        Intent intent = new Intent(activity, VideoPlayActivity.class);
        intent.putExtra(INTENT_KEY_LOACL_URL, str);
        intent.putExtra("url", str2);
        intent.putExtra(INTENT_KEY_LIVE_STREAM, i);
        activity.startActivityForResult(intent, i2);
    }

    public static void startActivity(Activity activity, String str, String str2, int i, Map<String, Boolean> map, int i2) {
        Intent intent = new Intent(activity, VideoPlayActivity.class);
        intent.putExtra(INTENT_KEY_LOACL_URL, str);
        intent.putExtra("url", str2);
        intent.putExtra(INTENT_KEY_LIVE_STREAM, i);
        intent.putExtra("needDelete", map.get("needDelete"));
        intent.putExtra("needfull", map.get("needfull"));
        intent.putExtra("download", map.get("download"));
        intent.putExtra("needBack", map.get("needBack"));
        intent.putExtra("controller", map.get("controller"));
        intent.putExtra("click_close", map.get("click_close"));
        intent.putExtra("play_again", map.get("play_again"));
        intent.putExtra("play_landscape", map.get("play_landscape"));
        activity.startActivityForResult(intent, i2);
    }
}