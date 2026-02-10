package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzax extends zzbb {
    private /* synthetic */ zzar zzflw;
    private final ArrayList<Api.zze> zzfmc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzar zzarVar, ArrayList<Api.zze> arrayList) {
        super(zzarVar, null);
        this.zzflw = zzarVar;
        this.zzfmc = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.zzbb
    public final void zzagz() {
        zzbl zzblVar;
        Set<Scope> zzahf;
        com.google.android.gms.common.internal.zzam zzamVar;
        zzbl zzblVar2;
        zzblVar = this.zzflw.zzflg;
        zzbd zzbdVar = zzblVar.zzfjt;
        zzahf = this.zzflw.zzahf();
        zzbdVar.zzfmn = zzahf;
        ArrayList<Api.zze> arrayList = this.zzfmc;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Api.zze zzeVar = arrayList.get(i);
            i++;
            zzamVar = this.zzflw.zzfls;
            zzblVar2 = this.zzflw.zzflg;
            zzeVar.zza(zzamVar, zzblVar2.zzfjt.zzfmn);
        }
    }
}