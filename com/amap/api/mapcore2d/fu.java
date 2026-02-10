package com.amap.api.mapcore2d;

import androidx.appcompat.widget.ActivityChooserView;

/* compiled from: UpdateStrategy.java */
public abstract class fu {
    fu a;

    protected abstract boolean a();

    public fu() {
    }

    public fu(fu fuVar) {
        this.a = fuVar;
    }

    public boolean c() {
        if (d()) {
            return a();
        }
        return false;
    }

    private boolean d() {
        fu fuVar = this.a;
        if (fuVar != null) {
            return fuVar.c();
        }
        return true;
    }

    public void a(boolean z) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(z);
        }
    }

    public int b() {
        fu fuVar = this.a;
        return Math.min((int) ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, fuVar != null ? fuVar.b() : ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
    }

    public void a(int i) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(i);
        }
    }
}