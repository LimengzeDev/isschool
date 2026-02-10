package com.mob;

import com.mob.tools.proguard.PublicMemberKeeper;

@Deprecated
public class RHolder implements PublicMemberKeeper {
    private static RHolder a;
    private int b;
    private int c;
    private int d;

    private RHolder() {
    }

    public static RHolder getInstance() {
        if (a == null) {
            synchronized (RHolder.class) {
                if (a == null) {
                    a = new RHolder();
                }
            }
        }
        return a;
    }

    public RHolder setActivityThemeId(int i) {
        this.b = i;
        return a;
    }

    public int getActivityThemeId() {
        return this.b;
    }

    public RHolder setDialogLayoutId(int i) {
        this.c = i;
        return a;
    }

    public int getDialogLayoutId() {
        return this.c;
    }

    public RHolder setDialogThemeId(int i) {
        this.d = i;
        return a;
    }

    public int getDialogThemeId() {
        return this.d;
    }
}