package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.zzt;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.LinkedList;

public abstract class zza<T extends LifecycleDelegate> {
    private T zzgot;
    private Bundle zzgou;
    private LinkedList<zzi> zzgov;
    private final zzo<T> zzgow = new zzb(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bundle zza(zza zzaVar, Bundle bundle) {
        zzaVar.zzgou = null;
        return null;
    }

    private final void zza(Bundle bundle, zzi zziVar) {
        T t = this.zzgot;
        if (t != null) {
            zziVar.zzb(t);
            return;
        }
        if (this.zzgov == null) {
            this.zzgov = new LinkedList<>();
        }
        this.zzgov.add(zziVar);
        if (bundle != null) {
            Bundle bundle2 = this.zzgou;
            if (bundle2 == null) {
                this.zzgou = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        zza(this.zzgow);
    }

    public static void zzb(FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Context context = frameLayout.getContext();
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String zzi = zzt.zzi(context, isGooglePlayServicesAvailable);
        String zzk = zzt.zzk(context, isGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(zzi);
        linearLayout.addView(textView);
        Intent zza = com.google.android.gms.common.zze.zza(context, isGooglePlayServicesAvailable, null);
        if (zza != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(zzk);
            linearLayout.addView(button);
            button.setOnClickListener(new zzf(context, zza));
        }
    }

    private final void zzcv(int i) {
        while (!this.zzgov.isEmpty() && this.zzgov.getLast().getState() >= i) {
            this.zzgov.removeLast();
        }
    }

    public final void onCreate(Bundle bundle) {
        zza(bundle, new zzd(this, bundle));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        zza(bundle, new zze(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.zzgot == null) {
            zza(frameLayout);
        }
        return frameLayout;
    }

    public final void onDestroy() {
        T t = this.zzgot;
        if (t != null) {
            t.onDestroy();
        } else {
            zzcv(1);
        }
    }

    public final void onDestroyView() {
        T t = this.zzgot;
        if (t != null) {
            t.onDestroyView();
        } else {
            zzcv(2);
        }
    }

    public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        zza(bundle2, new zzc(this, activity, bundle, bundle2));
    }

    public final void onLowMemory() {
        T t = this.zzgot;
        if (t != null) {
            t.onLowMemory();
        }
    }

    public final void onPause() {
        T t = this.zzgot;
        if (t != null) {
            t.onPause();
        } else {
            zzcv(5);
        }
    }

    public final void onResume() {
        zza((Bundle) null, new zzh(this));
    }

    public final void onSaveInstanceState(Bundle bundle) {
        T t = this.zzgot;
        if (t != null) {
            t.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.zzgou;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public final void onStart() {
        zza((Bundle) null, new zzg(this));
    }

    public final void onStop() {
        T t = this.zzgot;
        if (t != null) {
            t.onStop();
        } else {
            zzcv(4);
        }
    }

    protected void zza(FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Context context = frameLayout.getContext();
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String zzi = zzt.zzi(context, isGooglePlayServicesAvailable);
        String zzk = zzt.zzk(context, isGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(zzi);
        linearLayout.addView(textView);
        Intent zza = com.google.android.gms.common.zze.zza(context, isGooglePlayServicesAvailable, null);
        if (zza != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(zzk);
            linearLayout.addView(button);
            button.setOnClickListener(new zzf(context, zza));
        }
    }

    protected abstract void zza(zzo<T> zzoVar);

    public final T zzaoc() {
        return this.zzgot;
    }
}