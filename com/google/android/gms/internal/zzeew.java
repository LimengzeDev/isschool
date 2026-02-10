package com.google.android.gms.internal;

import com.google.android.gms.internal.zzeev;
import com.google.android.gms.internal.zzeew;

public class zzeew<MessageType extends zzeev<MessageType, BuilderType>, BuilderType extends zzeew<MessageType, BuilderType>> extends zzedy<MessageType, BuilderType> {
    private final MessageType zzncg;
    protected MessageType zznch;
    private boolean zznci = false;

    protected zzeew(MessageType messagetype) {
        this.zzncg = messagetype;
        this.zznch = (MessageType) messagetype.zza(zzefd.zzncr, null, null);
    }

    private static void zza(MessageType messagetype, MessageType messagetype2) {
        zzefc zzefcVar = zzefc.zzncm;
        messagetype.zza(zzefd.zznco, zzefcVar, messagetype2);
        messagetype.zznce = zzefcVar.zza(messagetype.zznce, messagetype2.zznce);
    }

    @Override // com.google.android.gms.internal.zzedy
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzeew zzeewVar = (zzeew) this.zzncg.zza(zzefd.zzncs, null, null);
        if (!this.zznci) {
            MessageType messagetype = this.zznch;
            messagetype.zza(zzefd.zzncq, null, null);
            messagetype.zznce.zzbht();
            this.zznci = true;
        }
        zzeewVar.zza((zzeew) this.zznch);
        return zzeewVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzedy
    protected final /* synthetic */ zzedy zza(zzedx zzedxVar) {
        return zza((zzeew<MessageType, BuilderType>) ((zzeev) zzedxVar));
    }

    public final BuilderType zza(MessageType messagetype) {
        zzccy();
        zza(this.zznch, messagetype);
        return this;
    }

    @Override // com.google.android.gms.internal.zzedy
    public final /* synthetic */ zzedy zzcbq() {
        return (zzeew) clone();
    }

    @Override // com.google.android.gms.internal.zzefs
    public final /* synthetic */ zzefq zzccx() {
        return this.zzncg;
    }

    protected final void zzccy() {
        if (this.zznci) {
            MessageType messagetype = (MessageType) this.zznch.zza(zzefd.zzncr, null, null);
            zza(messagetype, this.zznch);
            this.zznch = messagetype;
            this.zznci = false;
        }
    }

    public final MessageType zzccz() {
        if (this.zznci) {
            return this.zznch;
        }
        MessageType messagetype = this.zznch;
        messagetype.zza(zzefd.zzncq, null, null);
        messagetype.zznce.zzbht();
        this.zznci = true;
        return this.zznch;
    }

    public final MessageType zzcda() {
        if (!this.zznci) {
            MessageType messagetype = this.zznch;
            messagetype.zza(zzefd.zzncq, null, null);
            messagetype.zznce.zzbht();
            this.zznci = true;
        }
        MessageType messagetype2 = this.zznch;
        if (messagetype2.zza(zzefd.zzncn, Boolean.TRUE, null) != null) {
            return messagetype2;
        }
        throw new zzegh(messagetype2);
    }

    @Override // com.google.android.gms.internal.zzefr
    public final /* synthetic */ zzefq zzcdb() {
        if (!this.zznci) {
            MessageType messagetype = this.zznch;
            messagetype.zza(zzefd.zzncq, null, null);
            messagetype.zznce.zzbht();
            this.zznci = true;
        }
        MessageType messagetype2 = this.zznch;
        if (messagetype2.zza(zzefd.zzncn, Boolean.TRUE, null) != null) {
            return messagetype2;
        }
        throw new zzegh(messagetype2);
    }
}