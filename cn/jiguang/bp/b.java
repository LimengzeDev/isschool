package cn.jiguang.bp;

public class b {
    private long b;
    private boolean a = false;
    private long c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(long j) {
        this.b = j;
    }

    public long a() {
        return this.c;
    }

    public void a(boolean z, long j) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (z) {
            this.c = (this.c + j) - this.b;
        }
        this.b = j;
    }
}