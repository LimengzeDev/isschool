package com.monitor.utils.treeDirectory;

import com.monitor.entity.MonitorItemJsonBean;
import com.xckj.base.bean.tree.BaseTreeModel;
import java.io.Serializable;

public class MultiChildrenBean extends BaseTreeModel<MultiChildrenBean> implements Serializable {
    private String hasSubset;
    private String name;
    private String path;
    private String pathName;
    private MonitorItemJsonBean.MonitorItem videoInfo;

    public String getHasSubset() {
        return this.hasSubset;
    }

    public void setHasSubset(String str) {
        this.hasSubset = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public String getPathName() {
        return this.pathName;
    }

    public void setPathName(String str) {
        this.pathName = str;
    }

    public MonitorItemJsonBean.MonitorItem getVideoInfo() {
        return this.videoInfo;
    }

    public void setVideoInfo(MonitorItemJsonBean.MonitorItem monitorItem) {
        this.videoInfo = monitorItem;
    }
}