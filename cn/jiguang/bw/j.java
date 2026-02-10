package cn.jiguang.bw;

public class j extends IllegalArgumentException {
    public j(g gVar) {
        super("'" + gVar + "' is not an absolute name");
    }
}