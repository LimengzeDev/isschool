package cn.jiguang.common.m;

import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public String f;
    public long g;
    public long h;
    public long i;
    public long j;
    public int k;
    public String l;
    public String m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public int s;
    public int t;
    public int u;

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    public JSONObject a(int i) {
        try {
            return new JSONObject().put("uid", this.a).put("pid", this.b).put("ppid", this.c).put("proc_name", a(this.d, i)).put("foreground", this.e).put("state", this.f).put("start_time", this.g).put("priority", this.h).put("num_threads", this.i).put("size", this.j).put("tpgid", this.k).put("cpuacct", this.l).put("cpu", this.m).put("utime", this.n).put("stime", this.o).put("cutime", this.p).put("cstime", this.q).put("rt_priority", this.r).put("oom_score", this.s).put("oom_adj", this.t).put("oom_score_adj", this.u);
        } catch (JSONException unused) {
            return null;
        }
    }
}