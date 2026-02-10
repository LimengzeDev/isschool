package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

public final class zzdb extends Fragment implements zzcg {
    private static WeakHashMap<FragmentActivity, WeakReference<zzdb>> zzfoo = new WeakHashMap<>();
    private Bundle zzfoq;
    private Map<String, LifecycleCallback> zzfop = new ArrayMap();
    private int zzbyy = 0;

    public static zzdb zza(FragmentActivity fragmentActivity) {
        zzdb zzdbVar;
        WeakReference<zzdb> weakReference = zzfoo.get(fragmentActivity);
        if (weakReference == null || (zzdbVar = weakReference.get()) == null) {
            try {
                zzdb zzdbVar2 = (zzdb) fragmentActivity.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
                if (zzdbVar2 == null || zzdbVar2.isRemoving()) {
                    zzdbVar2 = new zzdb();
                    fragmentActivity.getSupportFragmentManager().beginTransaction().add(zzdbVar2, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzfoo.put(fragmentActivity, new WeakReference<>(zzdbVar2));
                return zzdbVar2;
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            }
        }
        return zzdbVar;
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.onActivityResult(i, i2, intent);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzbyy = 1;
        this.zzfoq = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.zzfop.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        this.zzbyy = 5;
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.onDestroy();
        }
    }

    public final void onResume() {
        super.onResume();
        this.zzbyy = 3;
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.onResume();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.zzfop.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    public final void onStart() {
        super.onStart();
        this.zzbyy = 2;
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.onStart();
        }
    }

    public final void onStop() {
        super.onStop();
        this.zzbyy = 4;
        for (LifecycleCallback lifecycleCallback : this.zzfop.values()) {
            lifecycleCallback.onStop();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcg
    public final <T extends LifecycleCallback> T zza(String str, Class<T> cls) {
        return cls.cast(this.zzfop.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.zzcg
    public final void zza(String str, LifecycleCallback lifecycleCallback) {
        if (this.zzfop.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        this.zzfop.put(str, lifecycleCallback);
        if (this.zzbyy > 0) {
            new Handler(Looper.getMainLooper()).post(new zzdc(this, lifecycleCallback, str));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcg
    public final /* synthetic */ Activity zzaik() {
        return getActivity();
    }
}