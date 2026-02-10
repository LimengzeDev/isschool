package cn.jiguang.bw;

import androidx.appcompat.widget.ActivityChooserView;

public class a {
    private C0016a[] a = new C0016a[17];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.bw.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class C0016a {
        g a;
        int b;
        C0016a c;

        private C0016a() {
        }
    }

    public int a(g gVar) {
        int i = -1;
        for (C0016a c0016a = this.a[(gVar.hashCode() & ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED) % 17]; c0016a != null; c0016a = c0016a.c) {
            if (c0016a.a.equals(gVar)) {
                i = c0016a.b;
            }
        }
        return i;
    }

    public void a(int i, g gVar) {
        if (i > 16383) {
            return;
        }
        int hashCode = (gVar.hashCode() & ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED) % 17;
        C0016a c0016a = new C0016a();
        c0016a.a = gVar;
        c0016a.b = i;
        c0016a.c = this.a[hashCode];
        this.a[hashCode] = c0016a;
    }
}