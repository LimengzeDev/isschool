package com.monitor.entity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.os.Looper;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.company.NetSDK.CB_fDataCallBack;
import com.company.NetSDK.CB_fDownLoadPosCallBack;
import com.company.NetSDK.CB_fRealDataCallBackEx;
import com.company.NetSDK.INetSDK;
import com.company.NetSDK.NET_TIME;
import com.company.PlaySDK.IPlaySDK;
import com.example.monitorlib.R;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.monitor.utils.DahuaLoginModule;
import com.vivo.push.util.VivoPushException;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.AESCodingUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

public class DahuaMonitor implements IMonitor {
    private static long mPlayBackHandle;
    private static long mRealHandle;
    private Activity activity;
    private DahuaLoginModule mLoginModule;
    private MonitorItemJsonBean.MonitorItem monitorItem;
    private int nPort;
    private ProgressDialog progressDialog;
    private SurfaceView surfaceView;
    private final String TAG = "DahuaMonitor";
    private final int STREAM_BUF_SIZE = 2097152;
    private final int EMPTY_BIT_STREAM_LIBRARY = 1;
    private final int EMPTY_PLAY_QUEUE = 3;
    private TestRealDataCallBackEx m_callback = new TestRealDataCallBackEx();
    private TestPlayBackDataCallBackEx m_playback_callback = new TestPlayBackDataCallBackEx();
    private boolean bRecordFlag = false;
    private int nCurVolume = -1;
    private int thisChannelNo = -1;
    private boolean soundswith = false;
    private boolean isPlay = false;
    int mCurVolume = -1;

    @Override // com.monitor.entity.IMonitor
    public void Cleanup() {
    }

    @Override // com.monitor.entity.IMonitor
    public int getPlayBackPos(String str) {
        return 0;
    }

    @Override // com.monitor.entity.IMonitor
    public boolean startVoiceTalk() {
        return false;
    }

    @Override // com.monitor.entity.IMonitor
    public void stopVoiceTalk() {
    }

    public DahuaMonitor(Activity activity, SurfaceView surfaceView) {
        this.activity = activity;
        this.surfaceView = surfaceView;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.monitor.entity.DahuaMonitor$1] */
    @Override // com.monitor.entity.IMonitor
    public void loginAndPlayDevice(final MonitorItemJsonBean.MonitorItem monitorItem, String str, boolean z) {
        final int i;
        stopPlay();
        this.monitorItem = monitorItem;
        this.soundswith = z;
        this.nPort = IPlaySDK.PLAYGetFreePort();
        str.hashCode();
        if (str.equals(IMonitor.MONITOR_STANDARD_DEFINITION)) {
            i = 1;
        } else {
            i = !str.equals(IMonitor.MONITOR_HIGH_DEFINITION) ? Integer.parseInt(monitorItem.getDefaultBitStream()) : 0;
        }
        new AsyncTask<Void, Void, Void>() { // from class: com.monitor.entity.DahuaMonitor.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                DahuaMonitor.this.showLoading();
                DahuaMonitor.this.mLoginModule = DahuaLoginModule.getInstance();
                try {
                    DahuaMonitor.this.mLoginModule.login(monitorItem.getMonitorIp(), monitorItem.getMonitorPort(), monitorItem.getMonitorUserName(), BaseStringUtil.getUnNullString(AESCodingUtils.aES128Decrypt_UrlSafe(monitorItem.getMonitorUserPsd(), AESCodingUtils.SECRET_KEY)));
                    if (DahuaMonitor.this.mLoginModule.getLoginHandle() == 0) {
                        DahuaMonitor.this.showToast(R.string.monitor_toast_dengrunot);
                        DahuaMonitor.this.hideLoading();
                        return null;
                    }
                    INetSDK.LoadLibrarys();
                    if (DahuaMonitor.this.StartRealPlay(i + 2)) {
                        DahuaMonitor dahuaMonitor = DahuaMonitor.this;
                        dahuaMonitor.m_callback = new TestRealDataCallBackEx();
                        if (DahuaMonitor.mRealHandle != 0) {
                            INetSDK.SetRealDataCallBackEx(DahuaMonitor.mRealHandle, DahuaMonitor.this.m_callback, 1);
                        }
                        if (DahuaMonitor.this.activity == null) {
                            DahuaMonitor.this.stopPlay();
                        }
                        DahuaMonitor.this.hideLoading();
                    }
                    return null;
                } catch (Exception e) {
                    DahuaMonitor.this.showToast(R.string.monitor_toast_monitor_data_error);
                    e.printStackTrace();
                    DahuaMonitor.this.hideLoading();
                    return null;
                }
            }
        }.execute(new Void[0]);
    }

    @Override // com.monitor.entity.IMonitor
    public void stopPlay() {
        if (mRealHandle == 0) {
            return;
        }
        try {
            IPlaySDK.PLAYStop(this.nPort);
            IPlaySDK.PLAYStopSoundShare(this.nPort);
            IPlaySDK.PLAYCloseStream(this.nPort);
            INetSDK.StopRealPlayEx(mRealHandle);
            IPlaySDK.PLAYRefreshPlay(this.nPort);
            if (this.bRecordFlag) {
                INetSDK.StopSaveRealData(mRealHandle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mRealHandle = 0L;
        this.bRecordFlag = false;
        this.isPlay = false;
    }

    @Override // com.monitor.entity.IMonitor
    public void PTZControl(int i, boolean z, Map<String, Object> map) {
        int i2;
        switch (i) {
            case 1:
                i2 = 0;
                break;
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 2;
                break;
            case 4:
                i2 = 3;
                break;
            case 5:
                i2 = 4;
                break;
            case 6:
            default:
                i2 = 5;
                break;
        }
        if (INetSDK.SDKPTZControl(this.mLoginModule.getLoginHandle(), this.thisChannelNo, i2, (byte) 0, (byte) 5, (byte) 0, z)) {
            return;
        }
        Log.e("DahuaMonitor", "start Dahuhua ZOOM_DEC failed with error");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.monitor.entity.DahuaMonitor$2] */
    @Override // com.monitor.entity.IMonitor
    public void changeRefresh(final String str) {
        showLoading();
        new AsyncTask<Void, Void, Void>() { // from class: com.monitor.entity.DahuaMonitor.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                final int i;
                String str2 = str;
                str2.hashCode();
                if (str2.equals(IMonitor.MONITOR_STANDARD_DEFINITION)) {
                    i = 1;
                } else {
                    i = !str2.equals(IMonitor.MONITOR_HIGH_DEFINITION) ? Integer.parseInt(DahuaMonitor.this.monitorItem.getDefaultBitStream()) : 0;
                }
                DahuaMonitor.this.stopPlay();
                new Thread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Looper.prepare();
                        if (DahuaMonitor.this.StartRealPlay(i + 2)) {
                            DahuaMonitor.this.m_callback = new TestRealDataCallBackEx();
                            if (DahuaMonitor.mRealHandle != 0) {
                                INetSDK.SetRealDataCallBackEx(DahuaMonitor.mRealHandle, DahuaMonitor.this.m_callback, 1);
                            }
                            if (DahuaMonitor.this.activity == null) {
                                DahuaMonitor.this.stopPlay();
                            }
                            DahuaMonitor.this.hideLoading();
                        }
                        Looper.loop();
                    }
                }).start();
                return null;
            }
        }.execute(new Void[0]);
    }

    @Override // com.monitor.entity.IMonitor
    public SurfaceHolder.Callback getSurfaceCallback(SurfaceView surfaceView) {
        return new SurfaceHolder.Callback() { // from class: com.monitor.entity.DahuaMonitor.3
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                Log.e("cjqlog", "surfaceCreated ");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                Log.e("cjqlog", "surfaceDestroyed ");
            }
        };
    }

    @Override // com.monitor.entity.IMonitor
    public boolean getPlayState() {
        return this.isPlay;
    }

    @Override // com.monitor.entity.IMonitor
    public void playbackMonitor(final MonitorItemJsonBean.MonitorItem monitorItem, String str, final long j, final long j2, final IMonitor.PlayBackCallBack playBackCallBack) {
        str.hashCode();
        if (!str.equals(IMonitor.MONITOR_STANDARD_DEFINITION) && !str.equals(IMonitor.MONITOR_HIGH_DEFINITION)) {
            Byte.parseByte(monitorItem.getDefaultBitStream());
        }
        this.monitorItem = monitorItem;
        showLoading();
        stopPlay();
        stopPlayBack();
        new Thread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                DahuaMonitor.this.nPort = IPlaySDK.PLAYGetFreePort();
                DahuaMonitor.this.mLoginModule = DahuaLoginModule.getInstance();
                try {
                    DahuaMonitor.this.mLoginModule.login(monitorItem.getMonitorIp(), monitorItem.getMonitorPort(), monitorItem.getMonitorUserName(), BaseStringUtil.getUnNullString(AESCodingUtils.aES128Decrypt_UrlSafe(monitorItem.getMonitorUserPsd(), AESCodingUtils.SECRET_KEY)));
                    INetSDK.LoadLibrarys();
                    if (INetSDK.SetDeviceMode(DahuaMonitor.this.mLoginModule.getLoginHandle(), 8, 0)) {
                        if (IPlaySDK.PLAYOpenStream(DahuaMonitor.this.nPort, (byte[]) null, 0, 2097152) != 0) {
                            IPlaySDK.PLAYSetStreamOpenMode(DahuaMonitor.this.nPort, 1);
                            if (IPlaySDK.PLAYPlay(DahuaMonitor.this.nPort, DahuaMonitor.this.surfaceView) != 0) {
                                if (DahuaMonitor.this.soundswith) {
                                    if (!(IPlaySDK.PLAYPlaySoundShare(DahuaMonitor.this.nPort) != 0)) {
                                        IPlaySDK.PLAYStop(DahuaMonitor.this.nPort);
                                        IPlaySDK.PLAYCloseStream(DahuaMonitor.this.nPort);
                                        return;
                                    }
                                }
                                if (-1 != DahuaMonitor.this.nCurVolume) {
                                    IPlaySDK.PLAYSetVolume(DahuaMonitor.this.nPort, DahuaMonitor.this.nCurVolume);
                                } else {
                                    DahuaMonitor dahuaMonitor = DahuaMonitor.this;
                                    dahuaMonitor.nCurVolume = IPlaySDK.PLAYGetVolume(dahuaMonitor.nPort);
                                }
                                DahuaMonitor.this.isPlay = true;
                                DahuaMonitor.this.thisChannelNo = Integer.parseInt(monitorItem.getMonitorChanle());
                                NET_TIME net_time = new NET_TIME();
                                Date date = new Date(j);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTime(date);
                                net_time.dwYear = calendar.get(1);
                                net_time.dwMonth = calendar.get(2) + 1;
                                net_time.dwDay = calendar.get(5);
                                net_time.dwHour = calendar.get(11);
                                net_time.dwMinute = calendar.get(12);
                                net_time.dwSecond = calendar.get(13);
                                NET_TIME net_time2 = new NET_TIME();
                                Date date2 = new Date(j2);
                                Calendar calendar2 = Calendar.getInstance();
                                calendar2.setTime(date2);
                                net_time2.dwYear = calendar2.get(1);
                                net_time2.dwMonth = calendar2.get(2) + 1;
                                net_time2.dwDay = calendar2.get(5);
                                net_time2.dwHour = calendar2.get(11);
                                net_time2.dwMinute = calendar2.get(12);
                                net_time2.dwSecond = calendar2.get(13);
                                long unused = DahuaMonitor.mPlayBackHandle = INetSDK.PlayBackByTimeEx(DahuaMonitor.this.mLoginModule.getLoginHandle(), DahuaMonitor.this.thisChannelNo, net_time, net_time2, (CB_fDownLoadPosCallBack) null, DahuaMonitor.this.m_playback_callback);
                                if (DahuaMonitor.mPlayBackHandle == 0) {
                                    IPlaySDK.PLAYStop(DahuaMonitor.this.nPort);
                                    IPlaySDK.PLAYCloseStream(DahuaMonitor.this.nPort);
                                    IPlaySDK.PLAYStopSoundShare(DahuaMonitor.this.nPort);
                                    DahuaMonitor.this.showToast(R.string.monitor_toast_playback_fail);
                                    Log.e("cjqlog", "回放失败,错误码:" + INetSDK.GetLastError());
                                } else {
                                    IPlaySDK.PLAYSetPlayedTimeEx(DahuaMonitor.this.nPort, 0);
                                    IPlaySDK.PLAYResetBuffer(DahuaMonitor.this.nPort, 1);
                                    IPlaySDK.PLAYResetBuffer(DahuaMonitor.this.nPort, 3);
                                    IMonitor.PlayBackCallBack playBackCallBack2 = playBackCallBack;
                                    if (playBackCallBack2 != null) {
                                        playBackCallBack2.PlayBackSuccess();
                                    }
                                    new Thread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.4.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                Thread.sleep(3000L);
                                            } catch (InterruptedException e) {
                                                e.printStackTrace();
                                            }
                                            while (DahuaMonitor.mPlayBackHandle != 0) {
                                                try {
                                                    long PLAYGetPlayedTime = j + (IPlaySDK.PLAYGetPlayedTime(DahuaMonitor.this.nPort) * 1000);
                                                    if (playBackCallBack != null) {
                                                        playBackCallBack.refreshPlayBackProgress(PLAYGetPlayedTime);
                                                    }
                                                    try {
                                                        Thread.sleep(1000L);
                                                    } catch (InterruptedException e2) {
                                                        e2.printStackTrace();
                                                    }
                                                } catch (Exception unused2) {
                                                    return;
                                                }
                                            }
                                        }
                                    }).start();
                                }
                                DahuaMonitor.this.hideLoading();
                                return;
                            }
                            IPlaySDK.PLAYCloseStream(DahuaMonitor.this.nPort);
                            DahuaMonitor.this.hideLoading();
                            DahuaMonitor.this.showToast(R.string.play_monitor_failed_and_try_again);
                            return;
                        }
                        DahuaMonitor.this.hideLoading();
                        DahuaMonitor.this.showToast(R.string.get_monitor_data_failed_and_try_again);
                    }
                } catch (Exception e) {
                    DahuaMonitor.this.showToast(R.string.monitor_toast_monitor_data_error);
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override // com.monitor.entity.IMonitor
    public void stopPlayBack() {
        if (mPlayBackHandle == 0) {
            return;
        }
        IPlaySDK.PLAYStop(this.nPort);
        IPlaySDK.PLAYCloseStream(this.nPort);
        IPlaySDK.PLAYStopSoundShare(this.nPort);
        INetSDK.StopPlayBack(mPlayBackHandle);
        IPlaySDK.PLAYRefreshPlay(this.nPort);
        this.nPort = 0;
        mPlayBackHandle = 0L;
    }

    @Override // com.monitor.entity.IMonitor
    public void playbackControl(String str) {
        if (mPlayBackHandle == 0) {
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
                if (IPlaySDK.PLAYPause(this.nPort, (short) 0) == 0) {
                    showToast(R.string.control_play_back_failed);
                    return;
                }
                z = INetSDK.PausePlayBack(mPlayBackHandle, false);
                Log.e("cjqlog", "restartPlayBack " + z);
                break;
            case 1:
                if (IPlaySDK.PLAYPause(this.nPort, (short) 1) == 0) {
                    showToast(R.string.control_play_back_failed);
                    return;
                }
                z = INetSDK.PausePlayBack(mPlayBackHandle, true);
                Log.e("cjqlog", "PausePlayBack " + z);
                break;
            case 2:
                if (IPlaySDK.PLAYFast(this.nPort) == 0) {
                    showToast(R.string.control_play_back_failed);
                    return;
                } else {
                    z = INetSDK.FastPlayBack(mPlayBackHandle);
                    break;
                }
            case 3:
                if (IPlaySDK.PLAYSlow(this.nPort) == 0) {
                    showToast(R.string.control_play_back_failed);
                    return;
                } else {
                    z = INetSDK.SlowPlayBack(mPlayBackHandle);
                    break;
                }
        }
        if (z) {
            return;
        }
        showToast(R.string.control_play_back_failed);
    }

    @Override // com.monitor.entity.IMonitor
    public void getPlayBackInfo(MonitorItemJsonBean.MonitorItem monitorItem, long j, long j2, IMonitor.GetPlayBackInfoCallBack getPlayBackInfoCallBack) {
        ArrayList<PlayBackItemBean> arrayList = new ArrayList<>();
        PlayBackItemBean playBackItemBean = new PlayBackItemBean();
        playBackItemBean.setStartTime(j);
        playBackItemBean.setEndTime(j2);
        arrayList.add(playBackItemBean);
        getPlayBackInfoCallBack.getDataSuccess(arrayList);
    }

    @Override // com.monitor.entity.IMonitor
    public void showLoading() {
        Activity activity;
        ProgressDialog progressDialog = this.progressDialog;
        if ((progressDialog != null && progressDialog.isShowing()) || (activity = this.activity) == null || activity.isFinishing()) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                DahuaMonitor.this.progressDialog = new ProgressDialog(DahuaMonitor.this.activity);
                DahuaMonitor.this.progressDialog.setMessage("正在加载监控...");
                DahuaMonitor.this.progressDialog.setProgressStyle(0);
                DahuaMonitor.this.progressDialog.setCanceledOnTouchOutside(false);
                DahuaMonitor.this.progressDialog.setCancelable(false);
                DahuaMonitor.this.progressDialog.show();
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
        this.activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                DahuaMonitor.this.progressDialog.dismiss();
            }
        });
    }

    @Override // com.monitor.entity.IMonitor
    public void showToast(final String str) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.7
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(DahuaMonitor.this.activity, str, 0).show();
                }
            });
        }
    }

    @Override // com.monitor.entity.IMonitor
    public void showToast(final int i) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.monitor.entity.DahuaMonitor.8
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(DahuaMonitor.this.activity, DahuaMonitor.this.activity.getString(i), 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean StartRealPlay(int i) {
        try {
            this.thisChannelNo = Integer.parseInt(this.monitorItem.getMonitorChanle());
        } catch (Exception e) {
            e.printStackTrace();
        }
        mRealHandle = INetSDK.RealPlayEx(this.mLoginModule.getLoginHandle(), this.thisChannelNo, i);
        Log.e("DahuaMonitor", "mRealHandle是" + mRealHandle + "nport是" + this.nPort);
        if (mRealHandle == 0) {
            mRealHandle = -1L;
            stopPlay();
            hideLoading();
            showToast(R.string.play_monitor_failed_and_try_again);
            mRealHandle = 0L;
            return false;
        }
        if (IPlaySDK.PLAYOpenStream(this.nPort, (byte[]) null, 0, 2097152) != 0) {
            if (IPlaySDK.PLAYPlay(this.nPort, this.surfaceView) != 0) {
                if (this.soundswith) {
                    if (!(IPlaySDK.PLAYPlaySoundShare(this.nPort) != 0)) {
                        IPlaySDK.PLAYStop(this.nPort);
                        IPlaySDK.PLAYCloseStream(this.nPort);
                        return false;
                    }
                }
                int i2 = this.nCurVolume;
                if (-1 == i2) {
                    this.nCurVolume = IPlaySDK.PLAYGetVolume(this.nPort);
                } else {
                    IPlaySDK.PLAYSetVolume(this.nPort, i2);
                }
                this.isPlay = true;
                return true;
            }
            IPlaySDK.PLAYCloseStream(this.nPort);
            hideLoading();
            showToast(R.string.play_monitor_failed_and_try_again);
            return false;
        }
        hideLoading();
        showToast(R.string.get_monitor_data_failed_and_try_again);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class TestRealDataCallBackEx implements CB_fRealDataCallBackEx {
        private TestRealDataCallBackEx() {
        }

        public void invoke(long j, int i, byte[] bArr, int i2, int i3) {
            if (i == 0) {
                IPlaySDK.PLAYInputData(DahuaMonitor.this.nPort, bArr, bArr.length);
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class TestPlayBackDataCallBackEx implements CB_fDataCallBack {
        private TestPlayBackDataCallBackEx() {
        }

        public int invoke(long j, int i, byte[] bArr, int i2) {
            if (i == 0) {
                return IPlaySDK.PLAYInputData(DahuaMonitor.this.nPort, bArr, bArr.length);
            }
            return 0;
        }
    }

    public boolean getDevConfig(String str, Object obj, long j, int i, int i2) {
        char[] cArr = new char[i2];
        return INetSDK.GetNewDevConfig(j, str, i, cArr, i2, 0, (int) VivoPushException.REASON_CODE_ACCESS) && INetSDK.ParseData(str, cArr, obj, (Object) null);
    }
}