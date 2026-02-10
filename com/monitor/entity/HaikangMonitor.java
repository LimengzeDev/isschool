package com.monitor.entity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.example.monitorlib.R;
import com.hcnetsdk.jna.HCNetSDKJNAInstance;
import com.hikvision.audio.AudioCodecParam;
import com.hikvision.audio.AudioEngine;
import com.hikvision.audio.AudioEngineCallBack;
import com.hikvision.netsdk.ExceptionCallBack;
import com.hikvision.netsdk.HCNetSDK;
import com.hikvision.netsdk.NET_DVR_COMPRESSION_AUDIO;
import com.hikvision.netsdk.NET_DVR_DEVICEINFO_V30;
import com.hikvision.netsdk.NET_DVR_FILECOND;
import com.hikvision.netsdk.NET_DVR_FINDDATA_V30;
import com.hikvision.netsdk.NET_DVR_IPPARACFG_V40;
import com.hikvision.netsdk.NET_DVR_PLAYBACK_INFO;
import com.hikvision.netsdk.NET_DVR_PREVIEWINFO;
import com.hikvision.netsdk.NET_DVR_TIME;
import com.hikvision.netsdk.NET_DVR_VOD_PARA;
import com.hikvision.netsdk.PlaybackCallBack;
import com.hikvision.netsdk.RealPlayCallBack;
import com.hikvision.netsdk.StdDataCallBack;
import com.hikvision.netsdk.VoiceDataCallBack;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import org.MediaPlayer.PlayM4.Player;

public class HaikangMonitor implements IMonitor {
    private static final int AUDIO_BITRATE_122K_INDEX = 12;
    private static final int AUDIO_BITRATE_128K_INDEX = 5;
    private static final int AUDIO_BITRATE_144K_INDEX = 13;
    private static final int AUDIO_BITRATE_160K_INDEX = 14;
    private static final int AUDIO_BITRATE_16K_INDEX = 2;
    private static final int AUDIO_BITRATE_192K_INDEX = 6;
    private static final int AUDIO_BITRATE_32K_INDEX = 3;
    private static final int AUDIO_BITRATE_40K_INDEX = 7;
    private static final int AUDIO_BITRATE_48K_INDEX = 8;
    private static final int AUDIO_BITRATE_56K_INDEX = 9;
    private static final int AUDIO_BITRATE_64K_INDEX = 4;
    private static final int AUDIO_BITRATE_80K_INDEX = 10;
    private static final int AUDIO_BITRATE_8K_INDEX = 1;
    private static final int AUDIO_BITRATE_96K_INDEX = 11;
    private static final int AUDIO_BITRATE_DEF_INDEX = 0;
    private static final int AUDIO_PLAY = 1;
    private static final int AUDIO_RECORD = 0;
    private static final int AUDIO_SAMPLERATE_16K_INDEX = 1;
    private static final int AUDIO_SAMPLERATE_32K_INDEX = 2;
    private static final int AUDIO_SAMPLERATE_44K_INDEX = 4;
    private static final int AUDIO_SAMPLERATE_48K_INDEX = 3;
    private static final int AUDIO_SAMPLERATE_8K_INDEX = 5;
    private static final int AUDIO_SAMPLERATE_DEF_INDEX = 0;
    private static final int SDK_AUDIO_TYPE_AAC = 7;
    private static final int SDK_AUDIO_TYPE_G711_A = 2;
    private static final int SDK_AUDIO_TYPE_G711_U = 1;
    private static final int SDK_AUDIO_TYPE_G722 = 0;
    private static final int SDK_AUDIO_TYPE_G726 = 6;
    private static final int SDK_AUDIO_TYPE_MP2L2 = 5;
    public static File talkFile;
    public static FileOutputStream talkOutputStream;
    private Activity activity;
    private NET_DVR_DEVICEINFO_V30 m_oNetDvrDeviceInfoV30;
    private MonitorItemJsonBean.MonitorItem monitorItem;
    private ProgressDialog progressDialog;
    private SurfaceHolder surfaceHolder;
    private final String TAG = "HaikangMonitor";
    private Player m_oPlayerSDK = null;
    private int m_iLogID = -1;
    private int m_iPlayID = -1;
    private int m_iPlaybackID = -1;
    private int m_iVoiceID = -1;
    private int m_iPort = -1;
    private int thisChannelNo = -1;
    boolean m_bSurfaceCreated = false;
    private boolean m_bSoundOn = true;
    private boolean soundswith = false;
    private String mWhichStr = IMonitor.MONITOR_HIGH_DEFINITION;
    private boolean isPlay = false;
    private boolean bindHolder = false;
    private AudioEngine mAudioEngine = null;
    private boolean mIsTalking = false;

    public int parseBitRate(int i) {
        switch (i) {
            case 1:
                return 8000;
            case 2:
            default:
                return 16000;
            case 3:
                return 32000;
            case 4:
                return 64000;
            case 5:
                return 128000;
            case 6:
                return 192000;
            case 7:
                return 40000;
            case 8:
                return 48000;
            case 9:
                return 56000;
            case 10:
                return 80000;
            case 11:
                return 96000;
            case 12:
                return 112000;
            case 13:
                return 144000;
            case 14:
                return 160000;
        }
    }

    public int parseSamplingRate(int i) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return i != 5 ? 16000 : 8000;
                }
                return 44100;
            }
            return 48000;
        }
        return 32000;
    }

    public HaikangMonitor(Activity activity, SurfaceView surfaceView) {
        this.activity = activity;
        this.surfaceHolder = surfaceView.getHolder();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.monitor.entity.HaikangMonitor$1] */
    @Override // com.monitor.entity.IMonitor
    public void loginAndPlayDevice(final MonitorItemJsonBean.MonitorItem monitorItem, final String str, final boolean z) {
        final int i;
        this.monitorItem = monitorItem;
        this.soundswith = z;
        this.mWhichStr = str;
        str.hashCode();
        if (str.equals(IMonitor.MONITOR_STANDARD_DEFINITION)) {
            i = 1;
        } else {
            i = !str.equals(IMonitor.MONITOR_HIGH_DEFINITION) ? Integer.parseInt(monitorItem.getDefaultBitStream()) : 0;
        }
        if (!initeSdk()) {
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        showLoading();
        Log.e("HaikangMonitor", "----------initeSdk------");
        if (this.m_iPlayID >= 0) {
            stopPlay();
        }
        this.m_iPlayID = -1;
        if (this.m_iPlaybackID >= 0) {
            stopPlayBack();
        }
        this.m_iPlaybackID = -1;
        new AsyncTask<Void, Void, Void>() { // from class: com.monitor.entity.HaikangMonitor.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Void r1) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                HaikangMonitor.this.m_oNetDvrDeviceInfoV30 = new NET_DVR_DEVICEINFO_V30();
                HaikangMonitor haikangMonitor = HaikangMonitor.this;
                if (!haikangMonitor.loginMonitor(haikangMonitor.m_oNetDvrDeviceInfoV30)) {
                    HaikangMonitor.this.hideLoading();
                    return null;
                }
                try {
                } catch (Exception e2) {
                    Log.e("HaikangMonitor", "error: " + e2.toString());
                    HaikangMonitor.this.showToast(R.string.play_monitor_failed_and_try_again);
                    HaikangMonitor.this.hideLoading();
                }
                if (HaikangMonitor.this.m_iLogID >= 0) {
                    if (HaikangMonitor.this.m_iPlayID < 0) {
                        if (HaikangMonitor.this.m_iPlaybackID < 0) {
                            StdDataCallBack realPlayerCbf = HaikangMonitor.this.getRealPlayerCbf();
                            if (realPlayerCbf == null) {
                                Log.e("HaikangMonitor", "fRealDataCallBack回调失败!");
                            }
                            NET_DVR_IPPARACFG_V40 net_dvr_ipparacfg_v40 = new NET_DVR_IPPARACFG_V40();
                            HCNetSDK.getInstance().NET_DVR_GetDVRConfig(HaikangMonitor.this.m_iLogID, (int) com.neutral.netsdk.HCNetSDK.NET_DVR_GET_IPPARACFG_V40, 0, net_dvr_ipparacfg_v40);
                            NET_DVR_PREVIEWINFO net_dvr_previewinfo = new NET_DVR_PREVIEWINFO();
                            int parseInt = Integer.parseInt(monitorItem.getMonitorChanle());
                            if (parseInt < net_dvr_ipparacfg_v40.byAnalogChanEnable.length && net_dvr_ipparacfg_v40.byAnalogChanEnable[parseInt] == 0) {
                                if (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byIPChanNum > 0) {
                                    net_dvr_previewinfo.lChannel = (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartDChan + parseInt) - 1;
                                } else {
                                    net_dvr_previewinfo.lChannel = (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartChan + parseInt) - 1;
                                }
                                if (net_dvr_previewinfo.lChannel <= 0) {
                                    net_dvr_previewinfo.lChannel = parseInt;
                                }
                            } else {
                                net_dvr_previewinfo.lChannel = parseInt;
                            }
                            net_dvr_previewinfo.dwStreamType = i;
                            if (HaikangMonitor.this.bindHolder) {
                                net_dvr_previewinfo.bBlocked = 1;
                            } else {
                                net_dvr_previewinfo.bBlocked = 0;
                            }
                            Log.e("cjqlog", "doInBackground ");
                            HaikangMonitor.this.bindHolder = false;
                            HaikangMonitor.this.m_iPlayID = HCNetSDK.getInstance().NET_DVR_RealPlay_V40(HaikangMonitor.this.m_iLogID, net_dvr_previewinfo, (RealPlayCallBack) null);
                            Log.e("HaikangMonitor", "*******m_iPlayID:*******" + HaikangMonitor.this.m_iPlayID);
                            Log.e("HaikangMonitor", "start play");
                            if (HaikangMonitor.this.m_iPlayID >= 0) {
                                if (!HCNetSDKJNAInstance.getInstance().NET_DVR_OpenSound(HaikangMonitor.this.m_iPlayID)) {
                                    Log.e("HaikangMonitor", "NET_DVR_OpenSound is failed!Err:" + HCNetSDKJNAInstance.getInstance().NET_DVR_GetLastError());
                                }
                                if (!HCNetSDK.getInstance().NET_DVR_SetStandardDataCallBack(HaikangMonitor.this.m_iPlayID, realPlayerCbf)) {
                                    Log.e("HaikangMonitor", "NET_DVR_SetStandardDataCallBack is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                                    if (HCNetSDK.getInstance().NET_DVR_GetLastError() == 12 && net_dvr_previewinfo.hHwnd == null) {
                                        HaikangMonitor.this.bindHolder = true;
                                        HaikangMonitor.this.loginAndPlayDevice(monitorItem, str, z);
                                        return null;
                                    }
                                }
                                HaikangMonitor.this.thisChannelNo = net_dvr_previewinfo.lChannel;
                                HaikangMonitor.this.isPlay = true;
                            } else {
                                Log.e("HaikangMonitor", "NET_DVR_RealPlay is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                                HaikangMonitor.this.showToast(R.string.monitor_toast_lianjienot);
                                if (HaikangMonitor.this.m_iLogID >= 0) {
                                    if (HCNetSDK.getInstance().NET_DVR_Logout_V30(HaikangMonitor.this.m_iLogID)) {
                                        HaikangMonitor.this.m_iLogID = -1;
                                    } else {
                                        Log.e("HaikangMonitor", " NET_DVR_Logout is failed!");
                                    }
                                }
                            }
                        } else {
                            Log.i("HaikangMonitor", "Please stop palyback first:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                            HaikangMonitor.this.hideLoading();
                            return null;
                        }
                    } else {
                        HaikangMonitor.this.stopPlay();
                    }
                    HaikangMonitor.this.hideLoading();
                    return null;
                }
                Log.e("HaikangMonitor", "please login on device first1:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                HaikangMonitor.this.hideLoading();
                return null;
            }
        }.execute(new Void[0]);
    }

    @Override // com.monitor.entity.IMonitor
    public void stopPlay() {
        if (this.m_iPlayID < 0) {
            Log.e("HaikangMonitor", "m_iPlayID < 0");
        } else if (!HCNetSDK.getInstance().NET_DVR_StopRealPlay(this.m_iPlayID)) {
            Log.e("HaikangMonitor", "guggle______StopRealPlay is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError() + "m_iPlayID:" + this.m_iPlayID);
        } else {
            if (this.m_iPort >= 0) {
                if (this.soundswith && !this.m_oPlayerSDK.stopSound()) {
                    Log.e("HaikangMonitor", "stopsound is failed!");
                }
                if (!this.m_oPlayerSDK.stop(this.m_iPort)) {
                    Log.e("HaikangMonitor", "stop is failed! error: " + this.m_oPlayerSDK.getLastError(this.m_iPort));
                }
                if (!this.m_oPlayerSDK.closeStream(this.m_iPort)) {
                    Log.e("HaikangMonitor", "closeStream is failed!");
                }
                if (!this.m_oPlayerSDK.freePort(this.m_iPort)) {
                    Log.e("HaikangMonitor", "freePort is failed!" + this.m_iPort);
                }
            }
            this.m_iPort = -1;
            this.m_iPlayID = -1;
            this.isPlay = false;
            Log.e("HaikangMonitor", "---------------stopplay---------");
            if (!HCNetSDK.getInstance().NET_DVR_Logout_V30(this.m_iLogID)) {
                Log.e("HaikangMonitor", " NET_DVR_Logout is failed!");
            } else {
                this.m_iLogID = -1;
            }
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void PTZControl(int i, boolean z, Map<String, Object> map) {
        int i2 = 12;
        switch (i) {
            case 1:
                i2 = 21;
                break;
            case 2:
                i2 = 22;
                break;
            case 3:
                i2 = 23;
                break;
            case 4:
                i2 = 24;
                break;
            case 5:
                i2 = 11;
                break;
        }
        if (HCNetSDK.getInstance().NET_DVR_PTZControl_Other(this.m_iLogID, this.thisChannelNo, i2, z ? 1 : 0)) {
            return;
        }
        Log.e("HaikangMonitor", "do comtrolCommand:" + i2 + " failed with error code: " + HCNetSDK.getInstance().NET_DVR_GetLastError());
    }

    @Override // com.monitor.entity.IMonitor
    public void changeRefresh(String str) {
        loginAndPlayDevice(this.monitorItem, str, this.soundswith);
    }

    @Override // com.monitor.entity.IMonitor
    public boolean startVoiceTalk() {
        if (!this.isPlay) {
            showToast(R.string.nonsupport_voice_talk);
            return false;
        } else if (this.m_iVoiceID > 0) {
            stopVoiceTalk();
            return false;
        } else {
            NET_DVR_COMPRESSION_AUDIO net_dvr_compression_audio = new NET_DVR_COMPRESSION_AUDIO();
            if (!HCNetSDK.getInstance().NET_DVR_GetCurrentAudioCompress(this.m_iLogID, net_dvr_compression_audio)) {
                Log.i("HaikangMonitor", "NET_DVR_GetCurrentAudioCompress failed, error:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                return false;
            } else if (!isAudioSupportType(net_dvr_compression_audio)) {
                Log.i("HaikangMonitor", "isAudioSupportType: not support");
                return false;
            } else {
                if (this.mAudioEngine == null) {
                    this.mAudioEngine = new AudioEngine(3);
                }
                int open = this.mAudioEngine.open();
                if (open != 0) {
                    Log.i("HaikangMonitor", "audio engine open failed, error:" + open);
                    return false;
                } else if (startRecordOrPlay(net_dvr_compression_audio, 1)) {
                    if (!startNetSDKVoiceCom(this.m_iLogID, (this.thisChannelNo + this.m_oNetDvrDeviceInfoV30.byStartDTalkChan) - 1, new VoiceDataCallBack() { // from class: com.monitor.entity.HaikangMonitor.2
                        public void fVoiceDataCallBack(int i, byte[] bArr, int i2, int i3) {
                            HaikangMonitor.talkFile = new File(HaikangMonitor.this.activity.getExternalFilesDir(null).getAbsolutePath() + "/AudioFile/DeviceSaveData.g7");
                            new File(HaikangMonitor.this.activity.getExternalFilesDir(null).getAbsolutePath() + "/AudioFile").mkdirs();
                            if (!HaikangMonitor.talkFile.exists()) {
                                try {
                                    HaikangMonitor.talkFile.createNewFile();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            try {
                                HaikangMonitor.talkOutputStream = new FileOutputStream(HaikangMonitor.talkFile);
                                try {
                                    HaikangMonitor.talkOutputStream.write(bArr);
                                    Log.i("HaikangMonitor", "inputData into AudioEngienSDK,Len: " + i2 + "\n");
                                    HaikangMonitor.this.inputTalkData(bArr, i2);
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2);
                                }
                            } catch (FileNotFoundException e3) {
                                throw new RuntimeException(e3);
                            }
                        }
                    })) {
                        stopRecordOrPlay(1);
                        return false;
                    }
                    this.mAudioEngine.setAudioCallBack(new AudioEngineCallBack.RecordDataCallBack() { // from class: com.monitor.entity.HaikangMonitor.3
                        public void onRecordDataCallBack(int i, byte[] bArr, int i2) {
                            HaikangMonitor.this.voiceComSendData(bArr, i2);
                        }
                    }, 2);
                    if (!startRecordOrPlay(net_dvr_compression_audio, 0)) {
                        this.m_iLogID = -1;
                        return false;
                    }
                    this.mIsTalking = true;
                    return true;
                } else {
                    return false;
                }
            }
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void stopVoiceTalk() {
        if (this.isPlay && this.m_iVoiceID >= 0) {
            stopRecordOrPlay(0);
            HCNetSDK.getInstance().NET_DVR_StopVoiceCom(this.m_iVoiceID);
            this.m_iVoiceID = -1;
            stopRecordOrPlay(1);
            this.mAudioEngine.close();
            this.mIsTalking = false;
        }
    }

    @Override // com.monitor.entity.IMonitor
    public SurfaceHolder.Callback getSurfaceCallback(SurfaceView surfaceView) {
        return new SurfaceHolder.Callback() { // from class: com.monitor.entity.HaikangMonitor.4
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                HaikangMonitor.this.m_bSurfaceCreated = false;
                surfaceHolder.removeCallback(this);
            }
        };
    }

    @Override // com.monitor.entity.IMonitor
    public void showLoading() {
        Activity activity;
        ProgressDialog progressDialog = this.progressDialog;
        if ((progressDialog != null && progressDialog.isShowing()) || (activity = this.activity) == null || activity.isFinishing()) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                HaikangMonitor.this.progressDialog = new ProgressDialog(HaikangMonitor.this.activity);
                HaikangMonitor.this.progressDialog.setMessage("正在加载监控...");
                HaikangMonitor.this.progressDialog.setProgressStyle(0);
                HaikangMonitor.this.progressDialog.setCanceledOnTouchOutside(false);
                HaikangMonitor.this.progressDialog.setCancelable(false);
                HaikangMonitor.this.progressDialog.show();
            }
        });
    }

    @Override // com.monitor.entity.IMonitor
    public void hideLoading() {
        Activity activity;
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog == null || !progressDialog.isShowing() || (activity = this.activity) == null || activity.isFinishing()) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                HaikangMonitor.this.progressDialog.dismiss();
            }
        });
    }

    @Override // com.monitor.entity.IMonitor
    public void showToast(final String str) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.7
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(HaikangMonitor.this.activity, str, 0).show();
                }
            });
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void showToast(final int i) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.8
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(HaikangMonitor.this.activity, HaikangMonitor.this.activity.getString(i), 0).show();
                }
            });
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void Cleanup() {
        Player player = this.m_oPlayerSDK;
        if (player != null) {
            player.freePort(this.m_iPort);
        }
        this.m_iPort = -1;
        HCNetSDK.getInstance().NET_DVR_Logout_V30(this.m_iLogID);
        HCNetSDK.getInstance().NET_DVR_Cleanup();
        Log.e("HaikangMonitor", "-------------Cleanup--------------");
    }

    @Override // com.monitor.entity.IMonitor
    public boolean getPlayState() {
        return this.isPlay;
    }

    private boolean initeSdk() {
        if (!HCNetSDK.getInstance().NET_DVR_Init()) {
            Log.e("HaikangMonitor", "HCNetSDK init is failed!");
            return false;
        }
        HCNetSDK.getInstance().NET_DVR_SetLogToFile(3, "/mnt/sdcard/sdklog/", true);
        Player player = Player.getInstance();
        this.m_oPlayerSDK = player;
        if (player == null) {
            Log.e("HaikangMonitor", "PlayCtrl getInstance failed!");
            return false;
        }
        Log.e("HaikangMonitor", "----------initeSdk------");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loginMonitor(NET_DVR_DEVICEINFO_V30 net_dvr_deviceinfo_v30) {
        try {
            if (this.m_iLogID < 0) {
                int loginDevice = loginDevice(net_dvr_deviceinfo_v30);
                this.m_iLogID = loginDevice;
                if (loginDevice < 0) {
                    Log.e("HaikangMonitor", "This device logins failed!");
                    showToast(R.string.monitor_toast_dengrunot);
                    return false;
                }
                ExceptionCallBack exceptiongCbf = getExceptiongCbf();
                if (exceptiongCbf == null) {
                    Log.e("HaikangMonitor", "ExceptionCallBack object is failed!");
                    return false;
                } else if (HCNetSDK.getInstance().NET_DVR_SetExceptionCallBack(exceptiongCbf)) {
                    return true;
                } else {
                    Log.e("HaikangMonitor", "NET_DVR_SetExceptionCallBack is failed!");
                    return false;
                }
            } else if (!HCNetSDK.getInstance().NET_DVR_Logout_V30(this.m_iLogID)) {
                Log.e("HaikangMonitor", " NET_DVR_Logout is failed!");
                return false;
            } else {
                this.m_iLogID = -1;
                return true;
            }
        } catch (Exception e) {
            Log.e("HaikangMonitor", "error: " + e.toString());
            return false;
        }
    }

    private int loginDevice(NET_DVR_DEVICEINFO_V30 net_dvr_deviceinfo_v30) {
        String unNullString;
        String monitorIp = this.monitorItem.getMonitorIp();
        int parseInt = Integer.parseInt(this.monitorItem.getMonitorPort());
        String monitorUserName = this.monitorItem.getMonitorUserName();
        try {
            if (this.monitorItem.isAesPwd()) {
                unNullString = BaseStringUtil.getUnNullString(AESCodingUtils.aES128Decrypt_UrlSafe(this.monitorItem.getMonitorUserPsd(), AESCodingUtils.SECRET_KEY));
            } else {
                unNullString = BaseStringUtil.getUnNullString(this.monitorItem.getMonitorUserPsd());
            }
            int NET_DVR_Login_V30 = HCNetSDK.getInstance().NET_DVR_Login_V30(monitorIp, parseInt, monitorUserName, unNullString, net_dvr_deviceinfo_v30);
            if (NET_DVR_Login_V30 < 0) {
                Log.e("HaikangMonitor", "NET_DVR_Login is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                return -1;
            }
            Log.e("HaikangMonitor", "---------------loginDevice---------");
            return NET_DVR_Login_V30;
        } catch (Exception e) {
            e.printStackTrace();
            showToast(R.string.monitor_toast_monitor_data_error);
            return -1;
        }
    }

    private ExceptionCallBack getExceptiongCbf() {
        ExceptionCallBack exceptionCallBack = new ExceptionCallBack() { // from class: com.monitor.entity.HaikangMonitor.9
            public void fExceptionCallBack(int i, int i2, int i3) {
            }
        };
        Log.e("HaikangMonitor", "-------------getExceptiongCbf--------------");
        return exceptionCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StdDataCallBack getRealPlayerCbf() {
        StdDataCallBack stdDataCallBack = new StdDataCallBack() { // from class: com.monitor.entity.HaikangMonitor.10
            public void fStdDataCallback(int i, int i2, byte[] bArr, int i3) {
                HaikangMonitor.this.processRealData(i2, bArr, i3, 0);
                if (HaikangMonitor.this.soundswith) {
                    HaikangMonitor.this.m_bSoundOn = true;
                    HaikangMonitor.this.listener();
                }
            }
        };
        Log.e("HaikangMonitor", "-------------getRealPlayerCbf--------------");
        return stdDataCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRealData(int i, byte[] bArr, int i2, int i3) {
        if (1 == i) {
            if (this.m_iPort >= 0) {
                return;
            }
            int port = Player.getInstance().getPort();
            this.m_iPort = port;
            if (port == -1) {
                Log.e("HaikangMonitor", "getPort is failed with: " + Player.getInstance().getLastError(this.m_iPort));
                return;
            }
            Player.getInstance().renderPrivateData(this.m_iPort, 15, 0);
            Log.i("HaikangMonitor", "getPort succ with: " + this.m_iPort);
            if (i2 > 0) {
                if (!Player.getInstance().setStreamOpenMode(this.m_iPort, i3)) {
                    Log.e("HaikangMonitor", "setStreamOpenMode failed");
                } else if (!Player.getInstance().setSecretKey(this.m_iPort, 1, "ge_security_3477".getBytes(), 128)) {
                    Log.e("HaikangMonitor", "setSecretKey failed");
                } else if (!Player.getInstance().openStream(this.m_iPort, bArr, i2, 2097152)) {
                    Log.e("HaikangMonitor", "openStream failed");
                } else if (Player.getInstance().play(this.m_iPort, this.surfaceHolder)) {
                } else {
                    Log.e("HaikangMonitor", "play failed");
                }
            }
        } else if (Player.getInstance().inputData(this.m_iPort, bArr, i2)) {
        } else {
            Log.e("HaikangMonitor", "inputData failed with: " + Player.getInstance().getLastError(this.m_iPort));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playbackProcessRealData(int i, byte[] bArr, int i2, int i3) {
        if (1 == i) {
            if (this.m_iPort >= 0) {
                return;
            }
            this.m_iPort = Player.getInstance().getPort();
            Player.getInstance().renderPrivateData(this.m_iPort, 15, 0);
            if (this.m_iPort == -1) {
                Log.e("HaikangMonitor", "getPort is failed with: " + Player.getInstance().getLastError(this.m_iPort));
                return;
            }
            Log.i("HaikangMonitor", "getPort succ with: " + this.m_iPort);
            if (i2 > 0) {
                if (!Player.getInstance().setStreamOpenMode(this.m_iPort, i3)) {
                    Log.e("HaikangMonitor", "setStreamOpenMode failed");
                } else if (!Player.getInstance().setSecretKey(this.m_iPort, 1, "ge_security_3477".getBytes(), 128)) {
                    Log.e("HaikangMonitor", "setSecretKey failed");
                } else if (!Player.getInstance().openStream(this.m_iPort, bArr, i2, 2097152)) {
                    Log.e("HaikangMonitor", "openStream failed");
                } else if (Player.getInstance().play(this.m_iPort, this.surfaceHolder)) {
                } else {
                    Log.e("HaikangMonitor", "play failed");
                }
            }
        } else if (Player.getInstance().inputData(this.m_iPort, bArr, i2)) {
        } else {
            Log.e("HaikangMonitor", "inputData failed with: " + Player.getInstance().getLastError(this.m_iPort));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void listener() {
        if (!this.m_bSoundOn) {
            this.m_oPlayerSDK.stopSound();
            return;
        }
        if (!this.m_oPlayerSDK.playSound(this.m_iPort)) {
            Log.e("HaikangMonitor", "NET_DVR_RealPlay is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
        }
        this.m_bSoundOn = false;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.monitor.entity.HaikangMonitor$11] */
    @Override // com.monitor.entity.IMonitor
    public void playbackMonitor(final MonitorItemJsonBean.MonitorItem monitorItem, String str, final long j, final long j2, final IMonitor.PlayBackCallBack playBackCallBack) {
        MonitorItemJsonBean.MonitorItem monitorItem2;
        final byte b;
        showLoading();
        this.mWhichStr = str;
        str.hashCode();
        if (str.equals(IMonitor.MONITOR_STANDARD_DEFINITION)) {
            monitorItem2 = monitorItem;
            b = 1;
        } else if (str.equals(IMonitor.MONITOR_HIGH_DEFINITION)) {
            monitorItem2 = monitorItem;
            b = 0;
        } else {
            monitorItem2 = monitorItem;
            b = Byte.parseByte(monitorItem.getDefaultBitStream());
        }
        this.monitorItem = monitorItem2;
        if (!initeSdk()) {
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        Log.e("HaikangMonitor", "----------initeSdk------");
        if (this.m_iPlayID >= 0) {
            stopPlay();
        }
        this.m_iPlayID = -1;
        if (this.m_iPlaybackID >= 0) {
            stopPlayBack();
        }
        this.m_iPlaybackID = -1;
        new AsyncTask<Void, Void, Void>() { // from class: com.monitor.entity.HaikangMonitor.11
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Void r1) {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                HaikangMonitor.this.m_oNetDvrDeviceInfoV30 = new NET_DVR_DEVICEINFO_V30();
                HaikangMonitor haikangMonitor = HaikangMonitor.this;
                if (!haikangMonitor.loginMonitor(haikangMonitor.m_oNetDvrDeviceInfoV30)) {
                    HaikangMonitor.this.hideLoading();
                    return null;
                }
                try {
                } catch (Exception e2) {
                    Log.e("HaikangMonitor", "error: " + e2.toString());
                    HaikangMonitor.this.hideLoading();
                }
                if (HaikangMonitor.this.m_iLogID >= 0) {
                    if (HaikangMonitor.this.m_iPlaybackID < 0) {
                        if (HaikangMonitor.this.m_iPlayID >= 0) {
                            Log.i("HaikangMonitor", "Please stop realPlay first");
                            HaikangMonitor.this.hideLoading();
                            return null;
                        }
                        NET_DVR_IPPARACFG_V40 net_dvr_ipparacfg_v40 = new NET_DVR_IPPARACFG_V40();
                        HCNetSDK.getInstance().NET_DVR_GetDVRConfig(HaikangMonitor.this.m_iLogID, (int) com.neutral.netsdk.HCNetSDK.NET_DVR_GET_IPPARACFG_V40, 0, net_dvr_ipparacfg_v40);
                        int parseInt = Integer.parseInt(monitorItem.getMonitorChanle());
                        if (parseInt < net_dvr_ipparacfg_v40.byAnalogChanEnable.length && net_dvr_ipparacfg_v40.byAnalogChanEnable[parseInt] == 0) {
                            int i = ((HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byIPChanNum > 0 ? HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartDChan : HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartChan) + parseInt) - 1;
                            if (i > 0) {
                                parseInt = i;
                            }
                        }
                        NET_DVR_VOD_PARA net_dvr_vod_para = new NET_DVR_VOD_PARA();
                        net_dvr_vod_para.byStreamType = b;
                        net_dvr_vod_para.byVolumType = (byte) 0;
                        net_dvr_vod_para.byAudioFile = (byte) 1;
                        net_dvr_vod_para.struIDInfo.dwChannel = parseInt;
                        Date date = new Date(j);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        net_dvr_vod_para.struBeginTime = new NET_DVR_TIME();
                        net_dvr_vod_para.struBeginTime.dwYear = calendar.get(1);
                        net_dvr_vod_para.struBeginTime.dwMonth = calendar.get(2) + 1;
                        net_dvr_vod_para.struBeginTime.dwDay = calendar.get(5);
                        net_dvr_vod_para.struBeginTime.dwHour = calendar.get(11);
                        net_dvr_vod_para.struBeginTime.dwMinute = calendar.get(12);
                        net_dvr_vod_para.struBeginTime.dwSecond = calendar.get(13);
                        Date date2 = new Date(j2);
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTime(date2);
                        net_dvr_vod_para.struEndTime = new NET_DVR_TIME();
                        net_dvr_vod_para.struEndTime.dwYear = calendar2.get(1);
                        net_dvr_vod_para.struEndTime.dwMonth = calendar2.get(2) + 1;
                        net_dvr_vod_para.struEndTime.dwDay = calendar2.get(5);
                        net_dvr_vod_para.struEndTime.dwHour = calendar2.get(11);
                        net_dvr_vod_para.struEndTime.dwMinute = calendar2.get(12);
                        net_dvr_vod_para.struEndTime.dwSecond = calendar2.get(13);
                        HaikangMonitor.this.m_iPlaybackID = HCNetSDK.getInstance().NET_DVR_PlayBackByTime_V40(HaikangMonitor.this.m_iLogID, net_dvr_vod_para);
                        if (HaikangMonitor.this.m_iPlaybackID >= 0) {
                            if (HCNetSDK.getInstance().NET_DVR_SetPlayDataCallBack(HaikangMonitor.this.m_iPlaybackID, new PlaybackCallBack() { // from class: com.monitor.entity.HaikangMonitor.11.1
                                public void fPlayDataCallBack(int i2, int i3, byte[] bArr, int i4) {
                                    HaikangMonitor.this.playbackProcessRealData(i3, bArr, i4, 0);
                                }
                            })) {
                                if (HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(HaikangMonitor.this.m_iPlaybackID, 1, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null)) {
                                    boolean NET_DVR_PlayBackControl_V40 = HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(HaikangMonitor.this.m_iPlaybackID, 9, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null);
                                    Log.e("cjqlog", "isSound: " + NET_DVR_PlayBackControl_V40);
                                    IMonitor.PlayBackCallBack playBackCallBack2 = playBackCallBack;
                                    if (playBackCallBack2 != null) {
                                        playBackCallBack2.PlayBackSuccess();
                                    }
                                    new Thread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.11.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                Thread.sleep(3000L);
                                            } catch (InterruptedException e3) {
                                                e3.printStackTrace();
                                            }
                                            while (HaikangMonitor.this.m_iPlaybackID >= 0) {
                                                Player.MPSystemTime mPSystemTime = new Player.MPSystemTime();
                                                if (Player.getInstance().getSystemTime(HaikangMonitor.this.m_iPort, mPSystemTime)) {
                                                    Calendar calendar3 = Calendar.getInstance();
                                                    calendar3.set(mPSystemTime.year, mPSystemTime.month - 1, mPSystemTime.day, mPSystemTime.hour, mPSystemTime.min, mPSystemTime.sec);
                                                    long timeInMillis = calendar3.getTimeInMillis();
                                                    if (playBackCallBack != null) {
                                                        playBackCallBack.refreshPlayBackProgress(timeInMillis);
                                                    }
                                                }
                                                try {
                                                    Thread.sleep(1000L);
                                                } catch (InterruptedException e4) {
                                                    e4.printStackTrace();
                                                }
                                            }
                                        }
                                    }).start();
                                } else {
                                    Log.e("HaikangMonitor", "NET_DVR_PlayBackControl_V40 is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                                    HaikangMonitor.this.showToast(R.string.monitor_toast_lianjienot);
                                    HaikangMonitor.this.hideLoading();
                                    return null;
                                }
                            } else {
                                Log.e("HaikangMonitor", "NET_DVR_SetPlayDataCallBack is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                                HaikangMonitor.this.showToast(R.string.monitor_toast_playback_fail);
                                HaikangMonitor.this.hideLoading();
                                return null;
                            }
                        } else {
                            Log.e("HaikangMonitor", "NET_DVR_PlayBackByTime_V40 is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                            HaikangMonitor.this.showToast(R.string.monitor_toast_playback_fail);
                            HaikangMonitor.this.hideLoading();
                            return null;
                        }
                    } else {
                        HaikangMonitor.this.stopPlayBack();
                    }
                    new Thread(new Runnable() { // from class: com.monitor.entity.HaikangMonitor.11.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(2000L);
                            } catch (InterruptedException e3) {
                                e3.printStackTrace();
                            }
                            HaikangMonitor.this.hideLoading();
                        }
                    }).start();
                    return null;
                }
                Log.e("HaikangMonitor", "please login on device first2:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                HaikangMonitor.this.hideLoading();
                return null;
            }
        }.execute(new Void[0]);
    }

    @Override // com.monitor.entity.IMonitor
    public void stopPlayBack() {
        if (this.m_iPlaybackID < 0) {
            Log.e("HaikangMonitor", "m_iPlaybackID < 0");
            return;
        }
        if (!HCNetSDK.getInstance().NET_DVR_StopPlayBack(this.m_iPlaybackID)) {
            Log.e("HaikangMonitor", "guggle______StopPlayback is failed!Err:" + HCNetSDK.getInstance().NET_DVR_GetLastError() + "m_iPlayID:" + this.m_iPlaybackID);
        }
        if (this.m_iPort >= 0) {
            if (this.soundswith && !this.m_oPlayerSDK.stopSound()) {
                Log.e("HaikangMonitor", "stopsound is failed!");
            }
            if (this.soundswith && !HCNetSDKJNAInstance.getInstance().NET_DVR_CloseSound()) {
                Log.e("HaikangMonitor", "CloseSound is failed!");
            }
            if (!this.m_oPlayerSDK.stop(this.m_iPort)) {
                Log.e("HaikangMonitor", "stop is failed! error: " + this.m_oPlayerSDK.getLastError(this.m_iPort));
            }
            if (!this.m_oPlayerSDK.closeStream(this.m_iPort)) {
                Log.e("HaikangMonitor", "closeStream is failed!");
            }
            if (!this.m_oPlayerSDK.freePort(this.m_iPort)) {
                Log.e("HaikangMonitor", "freePort is failed!" + this.m_iPort);
            }
        }
        this.m_iPort = -1;
        this.m_iPlaybackID = -1;
        Log.e("HaikangMonitor", "---------------stopplay---------");
        if (!HCNetSDK.getInstance().NET_DVR_Logout_V30(this.m_iLogID)) {
            Log.e("HaikangMonitor", " NET_DVR_Logout is failed!");
        } else {
            this.m_iLogID = -1;
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void playbackControl(String str) {
        if (this.m_iPlaybackID < 0) {
            return;
        }
        str.hashCode();
        char c = 65535;
        boolean z = false;
        switch (str.hashCode()) {
            case -181533868:
                if (str.equals(IMonitor.CONTROL_COMMAND_PLAYBACK_RESTART)) {
                    c = 0;
                    break;
                }
                break;
            case 1070471291:
                if (str.equals(IMonitor.CONTROL_COMMAND_PLAYBACK_PAUSE)) {
                    c = 1;
                    break;
                }
                break;
            case 1073672908:
                if (str.equals(IMonitor.CONTROL_COMMAND_PLAYBACK_SPEED)) {
                    c = 2;
                    break;
                }
                break;
            case 1420104412:
                if (str.equals(IMonitor.CONTROL_COMMAND_PLAYBACK_SLOW)) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                z = HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(this.m_iPlaybackID, 4, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null);
                break;
            case 1:
                z = HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(this.m_iPlaybackID, 3, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null);
                break;
            case 2:
                z = HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(this.m_iPlaybackID, 5, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null);
                break;
            case 3:
                z = HCNetSDK.getInstance().NET_DVR_PlayBackControl_V40(this.m_iPlaybackID, 6, (byte[]) null, 0, (NET_DVR_PLAYBACK_INFO) null);
                break;
        }
        if (z) {
            return;
        }
        showToast(R.string.control_play_back_failed);
    }

    @Override // com.monitor.entity.IMonitor
    public int getPlayBackPos(String str) {
        return HCNetSDK.getInstance().NET_DVR_GetPlayBackPos(this.m_iPlaybackID);
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.monitor.entity.HaikangMonitor$12] */
    @Override // com.monitor.entity.IMonitor
    public void getPlayBackInfo(final MonitorItemJsonBean.MonitorItem monitorItem, final long j, final long j2, final IMonitor.GetPlayBackInfoCallBack getPlayBackInfoCallBack) {
        this.monitorItem = monitorItem;
        showLoading();
        if (!initeSdk()) {
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
            }
            hideLoading();
            getPlayBackInfoCallBack.getDataFailed();
            return;
        }
        if (this.m_iPlayID >= 0) {
            stopPlay();
        }
        this.m_iPlayID = -1;
        if (this.m_iPlaybackID >= 0) {
            stopPlayBack();
        }
        this.m_iPlaybackID = -1;
        new AsyncTask<Void, Void, Void>() { // from class: com.monitor.entity.HaikangMonitor.12
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                HaikangMonitor.this.m_oNetDvrDeviceInfoV30 = new NET_DVR_DEVICEINFO_V30();
                HaikangMonitor haikangMonitor = HaikangMonitor.this;
                if (!haikangMonitor.loginMonitor(haikangMonitor.m_oNetDvrDeviceInfoV30)) {
                    HaikangMonitor.this.hideLoading();
                    getPlayBackInfoCallBack.getDataFailed();
                    return null;
                }
                ArrayList<PlayBackItemBean> arrayList = new ArrayList<>();
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar.setTimeInMillis(j);
                calendar2.setTimeInMillis(j2);
                NET_DVR_FILECOND net_dvr_filecond = new NET_DVR_FILECOND();
                net_dvr_filecond.struStartTime.dwYear = calendar.get(1);
                net_dvr_filecond.struStartTime.dwMonth = calendar.get(2) + 1;
                net_dvr_filecond.struStartTime.dwDay = calendar.get(5);
                net_dvr_filecond.struStartTime.dwHour = calendar.get(11);
                net_dvr_filecond.struStartTime.dwMinute = calendar.get(12);
                net_dvr_filecond.struStartTime.dwSecond = calendar.get(13);
                net_dvr_filecond.struStopTime.dwYear = calendar2.get(1);
                net_dvr_filecond.struStopTime.dwMonth = calendar2.get(2) + 1;
                net_dvr_filecond.struStopTime.dwDay = calendar2.get(5);
                net_dvr_filecond.struStopTime.dwHour = calendar2.get(11);
                net_dvr_filecond.struStopTime.dwMinute = calendar2.get(12);
                net_dvr_filecond.struStopTime.dwSecond = calendar2.get(13);
                NET_DVR_IPPARACFG_V40 net_dvr_ipparacfg_v40 = new NET_DVR_IPPARACFG_V40();
                HCNetSDK.getInstance().NET_DVR_GetDVRConfig(HaikangMonitor.this.m_iLogID, (int) com.neutral.netsdk.HCNetSDK.NET_DVR_GET_IPPARACFG_V40, 0, net_dvr_ipparacfg_v40);
                int parseInt = Integer.parseInt(monitorItem.getMonitorChanle());
                if (parseInt < net_dvr_ipparacfg_v40.byAnalogChanEnable.length && net_dvr_ipparacfg_v40.byAnalogChanEnable[parseInt] == 0) {
                    if (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byIPChanNum > 0) {
                        net_dvr_filecond.lChannel = (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartDChan + parseInt) - 1;
                    } else {
                        net_dvr_filecond.lChannel = (HaikangMonitor.this.m_oNetDvrDeviceInfoV30.byStartChan + parseInt) - 1;
                    }
                    if (net_dvr_filecond.lChannel <= 0) {
                        net_dvr_filecond.lChannel = parseInt;
                    }
                } else {
                    net_dvr_filecond.lChannel = parseInt;
                }
                net_dvr_filecond.dwFileType = 255;
                int NET_DVR_FindFile_V30 = HCNetSDK.getInstance().NET_DVR_FindFile_V30(HaikangMonitor.this.m_iLogID, net_dvr_filecond);
                if (NET_DVR_FindFile_V30 == -1) {
                    Log.e("HaikangMonitor", "NET_DVR_FindFile_V30 with error and code is:" + HCNetSDK.getInstance().NET_DVR_GetLastError());
                    HaikangMonitor.this.hideLoading();
                    getPlayBackInfoCallBack.getDataSuccess(arrayList);
                    return null;
                }
                while (true) {
                    NET_DVR_FINDDATA_V30 net_dvr_finddata_v30 = new NET_DVR_FINDDATA_V30();
                    int NET_DVR_FindNextFile_V30 = HCNetSDK.getInstance().NET_DVR_FindNextFile_V30(NET_DVR_FindFile_V30, net_dvr_finddata_v30);
                    if (NET_DVR_FindNextFile_V30 != 1000 && NET_DVR_FindNextFile_V30 != 1002) {
                        break;
                    } else if (NET_DVR_FindNextFile_V30 != 1002) {
                        Calendar calendar3 = Calendar.getInstance();
                        Calendar calendar4 = Calendar.getInstance();
                        calendar3.set(net_dvr_finddata_v30.struStartTime.dwYear, net_dvr_finddata_v30.struStartTime.dwMonth - 1, net_dvr_finddata_v30.struStartTime.dwDay, net_dvr_finddata_v30.struStartTime.dwHour, net_dvr_finddata_v30.struStartTime.dwMinute, net_dvr_finddata_v30.struStartTime.dwSecond);
                        calendar4.set(net_dvr_finddata_v30.struStopTime.dwYear, net_dvr_finddata_v30.struStopTime.dwMonth - 1, net_dvr_finddata_v30.struStopTime.dwDay, net_dvr_finddata_v30.struStopTime.dwHour, net_dvr_finddata_v30.struStopTime.dwMinute, net_dvr_finddata_v30.struStopTime.dwSecond);
                        PlayBackItemBean playBackItemBean = new PlayBackItemBean();
                        playBackItemBean.setFileName(new String(net_dvr_finddata_v30.sFileName).replace("\u0000", ""));
                        playBackItemBean.setStartTime(calendar3.getTimeInMillis());
                        playBackItemBean.setEndTime(calendar4.getTimeInMillis());
                        playBackItemBean.setLocked(net_dvr_finddata_v30.byLocked == 1);
                        arrayList.add(playBackItemBean);
                    }
                }
                HaikangMonitor.this.hideLoading();
                if (!HCNetSDK.getInstance().NET_DVR_Logout_V30(HaikangMonitor.this.m_iLogID)) {
                    Log.e("HaikangMonitor", " NET_DVR_Logout is failed!");
                }
                HaikangMonitor.this.m_iLogID = -1;
                getPlayBackInfoCallBack.getDataSuccess(arrayList);
                return null;
            }
        }.execute(new Void[0]);
    }

    public boolean isAudioSupportType(NET_DVR_COMPRESSION_AUDIO net_dvr_compression_audio) {
        byte b = net_dvr_compression_audio.byAudioEncType;
        if (b != 0 && b != 1 && b != 2) {
            if (b != 5) {
                if (b != 6) {
                    if (b != 7) {
                        return false;
                    }
                }
            }
            byte b2 = net_dvr_compression_audio.byAudioSamplingRate;
            if (b2 == 0 || b2 == 1 || b2 == 2 || b2 == 3 || b2 == 4 || b2 == 5) {
                switch (net_dvr_compression_audio.byAudioBitRate) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                        break;
                    default:
                        return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean startRecordOrPlay(NET_DVR_COMPRESSION_AUDIO net_dvr_compression_audio, int i) {
        int startPlay;
        if (this.mAudioEngine == null) {
            Log.i("HaikangMonitor", "audio engine is null");
            return false;
        }
        AudioCodecParam audioCodecParam = new AudioCodecParam();
        initAudioParams(net_dvr_compression_audio, audioCodecParam);
        if (i == 0) {
            int audioParam = this.mAudioEngine.setAudioParam(audioCodecParam, 1);
            if (audioParam != 0) {
                Log.i("HaikangMonitor", "audio.setAudioParam  failed, error:" + audioParam);
                return false;
            }
            startPlay = this.mAudioEngine.startRecord();
        } else {
            int audioParam2 = this.mAudioEngine.setAudioParam(audioCodecParam, 2);
            if (audioParam2 != 0) {
                Log.i("HaikangMonitor", "audio.setAudioParam PARAM_MODE_PLAY failed, error:" + audioParam2);
                return false;
            }
            startPlay = this.mAudioEngine.startPlay();
        }
        if (startPlay != 0) {
            if (i == 0) {
                Log.i("HaikangMonitor", "startRecord  errorCode:" + startPlay);
            } else {
                Log.i("HaikangMonitor", "startPlay  errorCode: " + startPlay);
            }
            return false;
        }
        return true;
    }

    public void initAudioParams(NET_DVR_COMPRESSION_AUDIO net_dvr_compression_audio, AudioCodecParam audioCodecParam) {
        byte b = net_dvr_compression_audio.byAudioEncType;
        if (b == 0) {
            audioCodecParam.nCodecType = 3;
            audioCodecParam.nSampleRate = 16000;
            audioCodecParam.nBitRate = 16000;
        } else if (b == 1) {
            audioCodecParam.nCodecType = 2;
            audioCodecParam.nSampleRate = 8000;
            audioCodecParam.nBitRate = 64000;
        } else if (b == 2) {
            audioCodecParam.nCodecType = 1;
            audioCodecParam.nSampleRate = 8000;
            audioCodecParam.nBitRate = 64000;
        } else if (b == 5) {
            audioCodecParam.nCodecType = 5;
            audioCodecParam.nSampleRate = parseSamplingRate(net_dvr_compression_audio.byAudioSamplingRate);
            audioCodecParam.nBitRate = parseBitRate(net_dvr_compression_audio.byAudioBitRate);
            Log.i("HaikangMonitor", "MP2L2 param.nBitRate:" + audioCodecParam.nBitRate);
            Log.i("HaikangMonitor", "MP2L2 param.nSampleRate:" + audioCodecParam.nSampleRate);
        } else if (b == 6) {
            audioCodecParam.nCodecType = 4;
            audioCodecParam.nSampleRate = 8000;
            audioCodecParam.nBitRate = 16000;
        } else if (b == 7) {
            audioCodecParam.nCodecType = 6;
            audioCodecParam.nSampleRate = parseSamplingRate(net_dvr_compression_audio.byAudioSamplingRate);
            audioCodecParam.nBitRate = parseBitRate(net_dvr_compression_audio.byAudioBitRate);
            Log.i("HaikangMonitor", "AAC param.nBitRate:" + audioCodecParam.nBitRate);
            Log.i("HaikangMonitor", "AAC param.nSampleRate:" + audioCodecParam.nSampleRate);
        }
        audioCodecParam.nBitWidth = 2;
        audioCodecParam.nChannel = 1;
    }

    public synchronized void stopRecordOrPlay(int i) {
        AudioEngine audioEngine = this.mAudioEngine;
        if (audioEngine == null) {
            return;
        }
        if (i == 0) {
            audioEngine.stopRecord();
        } else {
            audioEngine.stopPlay();
        }
    }

    public boolean startNetSDKVoiceCom(int i, int i2, VoiceDataCallBack voiceDataCallBack) {
        if (this.m_iVoiceID >= 0) {
            return false;
        }
        int NET_DVR_StartVoiceCom_MR_V30 = HCNetSDK.getInstance().NET_DVR_StartVoiceCom_MR_V30(i, i2, voiceDataCallBack);
        this.m_iVoiceID = NET_DVR_StartVoiceCom_MR_V30;
        return -1 != NET_DVR_StartVoiceCom_MR_V30;
    }

    public boolean voiceComSendData(byte[] bArr, int i) {
        if (this.mIsTalking) {
            if (-1 == this.m_iLogID) {
                System.out.println("startVoiceCom order error");
                return false;
            } else if (!HCNetSDK.getInstance().NET_DVR_VoiceComSendData(this.m_iVoiceID, bArr, i)) {
                int NET_DVR_GetLastError = HCNetSDK.getInstance().NET_DVR_GetLastError();
                Log.i("HaikangMonitor", "NET_DVR_VoiceComSendData failed! SDK error: " + NET_DVR_GetLastError);
                return false;
            } else {
                Log.i("HaikangMonitor", "NET_DVR_VoiceComSendData Success: lBufSize: " + i + "  pSendBuf:  " + bArr.toString() + "\n");
                return true;
            }
        }
        return true;
    }

    public int inputTalkData(byte[] bArr, int i) {
        if (this.mIsTalking) {
            AudioEngine audioEngine = this.mAudioEngine;
            if (audioEngine == null) {
                return -1;
            }
            int inputData = audioEngine.inputData(bArr, i);
            if (inputData != 0) {
                Log.i("HaikangMonitor", "AudioEngine inputData failed : " + inputData);
            }
            return inputData;
        }
        return 0;
    }
}