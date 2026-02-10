package com.xckj.base.bean.tree;

import com.xckj.base.bean.tree.BaseTreeModel;
import java.util.List;

public class BaseTreeModel<E extends BaseTreeModel> {
    private boolean isCheck;
    private boolean isOpen;
    private String keyId;
    private int leave;
    private String parent_id;
    private List<E> subset;

    public int getLeave() {
        return this.leave;
    }

    public void setLeave(int i) {
        this.leave = i;
    }

    public List<E> getSubset() {
        return this.subset;
    }

    public void setSubset(List<E> list) {
        this.subset = list;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void setOpen(boolean z) {
        this.isOpen = z;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public String getParentId() {
        return this.parent_id;
    }

    public void setParentId(String str) {
        this.parent_id = str;
    }

    public String getId() {
        return this.keyId;
    }

    public void setId(String str) {
        this.keyId = str;
    }
}