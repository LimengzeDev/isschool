package cn.jpush.android.api;

import cn.jpush.android.helper.f;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;

public class CallBackParams implements Serializable {
    public int action;
    public String alias;
    public Map<String, Object> pros;
    public int protoType;
    private long sendTime;
    public int sequence;
    public TagAliasCallback tagAliasCallBack;
    public Set<String> tags;

    public CallBackParams(int i, long j, int i2, int i3) {
        this.sequence = i;
        this.sendTime = j;
        this.protoType = i2;
        this.action = i3;
    }

    public CallBackParams(int i, String str, long j, int i2, int i3) {
        this.sequence = i;
        this.alias = str;
        this.sendTime = j;
        this.protoType = i2;
        this.action = i3;
    }

    public CallBackParams(int i, Map<String, Object> map, long j, int i2, int i3) {
        this.sequence = i;
        this.pros = map;
        this.sendTime = j;
        this.protoType = i2;
        this.action = i3;
    }

    public CallBackParams(int i, Set<String> set, long j, int i2, int i3) {
        this.sequence = i;
        this.tags = set;
        this.sendTime = j;
        this.protoType = i2;
        this.action = i3;
    }

    public CallBackParams(String str, Set<String> set, TagAliasCallback tagAliasCallback, long j, int i, int i2) {
        this.alias = str;
        this.tags = set;
        this.tagAliasCallBack = tagAliasCallback;
        this.sendTime = j;
        this.protoType = i;
        this.action = i2;
        this.sequence = (int) f.a();
    }

    public boolean isTimeOut(long j) {
        return this.protoType == 0 && System.currentTimeMillis() - this.sendTime > j + 10000;
    }

    public String toString() {
        return "CallBackParams{sendTime=" + this.sendTime + ", alias='" + this.alias + "', pros='" + this.pros + "', tags=" + this.tags + ", tagAliasCallBack=" + this.tagAliasCallBack + ", sequence=" + this.sequence + ", protoType=" + this.protoType + ", action=" + this.action + '}';
    }
}