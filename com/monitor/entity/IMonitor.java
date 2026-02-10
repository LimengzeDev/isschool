package com.monitor.entity;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.monitor.entity.MonitorItemJsonBean;
import java.util.ArrayList;
import java.util.Map;

public interface IMonitor {
    public static final int CONTROL_COMMAND_MOVE_DOWN = 2;
    public static final int CONTROL_COMMAND_MOVE_LEFT = 3;
    public static final int CONTROL_COMMAND_MOVE_RIGHT = 4;
    public static final int CONTROL_COMMAND_MOVE_UP = 1;
    public static final String CONTROL_COMMAND_PLAYBACK_PAUSE = "playBackPause";
    public static final String CONTROL_COMMAND_PLAYBACK_RESTART = "playBackRestart";
    public static final String CONTROL_COMMAND_PLAYBACK_SLOW = "playBackSlow";
    public static final String CONTROL_COMMAND_PLAYBACK_SPEED = "playBackSpeed";
    public static final int CONTROL_COMMAND_ZOOM_ADD = 5;
    public static final int CONTROL_COMMAND_ZOOM_DEC = 6;
    public static final String MONITOR_HIGH_DEFINITION = "高清";
    public static final String MONITOR_STANDARD_DEFINITION = "标清";
    public static final String MONITOR_TYPE_DAHUA = "dahua";
    public static final String MONITOR_TYPE_HAIKANG = "haikang";
    public static final String MONITOR_TYPE_HUAMAI = "huamai";
    public static final byte m_bSeep = 3;
    public static final byte m_bSize = 5;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface GetPlayBackInfoCallBack {
        void getDataFailed();

        void getDataSuccess(ArrayList<PlayBackItemBean> arrayList);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface PlayBackCallBack {
        void PlayBackSuccess();

        void refreshPlayBackProgress(long j);
    }

    void Cleanup();

    void PTZControl(int i, boolean z, Map<String, Object> map);

    void changeRefresh(String str);

    void getPlayBackInfo(MonitorItemJsonBean.MonitorItem monitorItem, long j, long j2, GetPlayBackInfoCallBack getPlayBackInfoCallBack);

    int getPlayBackPos(String str);

    boolean getPlayState();

    SurfaceHolder.Callback getSurfaceCallback(SurfaceView surfaceView);

    void hideLoading();

    void loginAndPlayDevice(MonitorItemJsonBean.MonitorItem monitorItem, String str, boolean z);

    void playbackControl(String str);

    void playbackMonitor(MonitorItemJsonBean.MonitorItem monitorItem, String str, long j, long j2, PlayBackCallBack playBackCallBack);

    void showLoading();

    void showToast(int i);

    void showToast(String str);

    boolean startVoiceTalk();

    void stopPlay();

    void stopPlayBack();

    void stopVoiceTalk();
}