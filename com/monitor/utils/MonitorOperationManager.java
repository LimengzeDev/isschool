package com.monitor.utils;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.monitor.entity.IMonitor;
import com.monitor.entity.MonitorItemJsonBean;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.Map;

public class MonitorOperationManager {
    private static volatile MonitorOperationManager instance;
    private IMonitor monitor;

    public static MonitorOperationManager getInstance() {
        if (instance == null) {
            synchronized (MonitorOperationManager.class) {
                if (instance != null) {
                    instance.stopPlay();
                }
                instance = new MonitorOperationManager();
            }
        }
        return instance;
    }

    public static void cleanInstance() {
        instance = null;
    }

    private MonitorOperationManager() {
    }

    public void setIMonitor(IMonitor iMonitor) {
        IMonitor iMonitor2 = this.monitor;
        if (iMonitor2 != null) {
            iMonitor2.stopPlay();
        }
        this.monitor = iMonitor;
    }

    public IMonitor getMonitor() {
        return this.monitor;
    }

    public void loginAndPlayDevice(MonitorItemJsonBean.MonitorItem monitorItem, String str, boolean z) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.loginAndPlayDevice(monitorItem, str, z);
        }
    }

    public void stopPlay() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.stopPlay();
        }
    }

    public void playbackMonitor(MonitorItemJsonBean.MonitorItem monitorItem, String str, long j, long j2, IMonitor.PlayBackCallBack playBackCallBack) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.playbackMonitor(monitorItem, str, j, j2, playBackCallBack);
        }
    }

    public void stopPlayBack() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.stopPlayBack();
        }
    }

    public void playbackControl(String str) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.playbackControl(str);
        }
    }

    public int getPlayBackPos() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            return iMonitor.getPlayBackPos("");
        }
        return 0;
    }

    public void getPlayBackInfo(MonitorItemJsonBean.MonitorItem monitorItem, long j, long j2, IMonitor.GetPlayBackInfoCallBack getPlayBackInfoCallBack) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.getPlayBackInfo(monitorItem, j, j2, getPlayBackInfoCallBack);
        }
    }

    public boolean startVoiceTalk() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            return iMonitor.startVoiceTalk();
        }
        return false;
    }

    public void stopVoiceTalk() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.stopVoiceTalk();
        }
    }

    public void PTZControl(int i, boolean z, Map<String, Object> map) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.PTZControl(i, z, map);
        }
    }

    public void changeRefresh(String str) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.changeRefresh(str);
        }
    }

    public SurfaceHolder.Callback getSurfaceCallback(SurfaceView surfaceView) {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            return iMonitor.getSurfaceCallback(surfaceView);
        }
        return null;
    }

    public void Cleanup() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.Cleanup();
        }
    }

    public boolean getPlayState() {
        IMonitor iMonitor = this.monitor;
        return iMonitor != null && iMonitor.getPlayState();
    }

    public void showLoading() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.showLoading();
        }
    }

    public void hideLoading() {
        IMonitor iMonitor = this.monitor;
        if (iMonitor != null) {
            iMonitor.hideLoading();
        }
    }

    public boolean checkMonitorData(MonitorItemJsonBean.MonitorItem monitorItem) {
        if (monitorItem == null) {
            return false;
        }
        try {
            if (!IsStringUtil.isEmpty(monitorItem.getMonitorIp()) && monitorItem.getMonitorIp().split("\\.").length > 0 && !IsStringUtil.isEmpty(monitorItem.getMonitorPort()) && Long.parseLong(monitorItem.getMonitorPort()) <= 65535 && Long.parseLong(monitorItem.getMonitorPort()) >= 0) {
                if (IMonitor.MONITOR_TYPE_HUAMAI.equals(monitorItem.getMonitorType()) || (!IsStringUtil.isEmpty(monitorItem.getMonitorChanle()) && BaseStringUtil.isNumeric(monitorItem.getMonitorChanle()))) {
                    return !IsStringUtil.isEmpty(monitorItem.getMonitorUserName());
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}