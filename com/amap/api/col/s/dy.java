package com.amap.api.col.s;

import androidx.appcompat.widget.ActivityChooserView;

/* compiled from: UpdateStrategy.java */
public abstract class dy {
    dy c;

    protected abstract boolean a();

    public dy() {
    }

    public dy(dy dyVar) {
        this.c = dyVar;
    }

    public void a(boolean z) {
        dy dyVar = this.c;
        if (dyVar != null) {
            dyVar.a(z);
        }
    }

    public int b() {
        dy dyVar = this.c;
        return Math.min((int) ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, dyVar != null ? dyVar.b() : ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
    }

    public void a(int i) {
        dy dyVar = this.c;
        if (dyVar != null) {
            dyVar.a(i);
        }
    }

    public final boolean c() {
        dy dyVar = this.c;
        if (dyVar != null ? dyVar.c() : true) {
            return a();
        }
        return false;
    }
}