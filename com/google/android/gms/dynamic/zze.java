package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

final class zze implements zzi {
    private /* synthetic */ Bundle zzaxb;
    private /* synthetic */ zza zzgox;
    private /* synthetic */ FrameLayout zzgoz;
    private /* synthetic */ LayoutInflater zzgpa;
    private /* synthetic */ ViewGroup zzgpb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zze(zza zzaVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zzgox = zzaVar;
        this.zzgoz = frameLayout;
        this.zzgpa = layoutInflater;
        this.zzgpb = viewGroup;
        this.zzaxb = bundle;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final int getState() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.zzi
    public final void zzb(LifecycleDelegate lifecycleDelegate) {
        LifecycleDelegate lifecycleDelegate2;
        this.zzgoz.removeAllViews();
        FrameLayout frameLayout = this.zzgoz;
        lifecycleDelegate2 = this.zzgox.zzgot;
        frameLayout.addView(lifecycleDelegate2.onCreateView(this.zzgpa, this.zzgpb, this.zzaxb));
    }
}