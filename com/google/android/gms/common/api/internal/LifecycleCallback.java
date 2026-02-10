package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class LifecycleCallback {
    protected final zzcg zzfon;

    /* JADX INFO: Access modifiers changed from: protected */
    public LifecycleCallback(zzcg zzcgVar) {
        this.zzfon = zzcgVar;
    }

    private static zzcg getChimeraLifecycleFragmentImpl(zzcf zzcfVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzcg zzb(zzcf zzcfVar) {
        if (zzcfVar.zzaig()) {
            return zzdb.zza(zzcfVar.zzaij());
        }
        if (zzcfVar.zzaih()) {
            return zzch.zzo(zzcfVar.zzaii());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static zzcg zzn(Activity activity) {
        return zzb(new zzcf(activity));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public final Activity getActivity() {
        return this.zzfon.zzaik();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}