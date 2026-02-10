package com.google.android.gms.tasks;

final class zzb implements Runnable {
    private /* synthetic */ Task zzkfw;
    private /* synthetic */ zza zzkfx;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzb(zza zzaVar, Task task) {
        this.zzkfx = zzaVar;
        this.zzkfw = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzn zznVar;
        zzn zznVar2;
        zzn zznVar3;
        Continuation continuation;
        zzn zznVar4;
        try {
            continuation = this.zzkfx.zzkfu;
            Object then = continuation.then(this.zzkfw);
            zznVar4 = this.zzkfx.zzkfv;
            zznVar4.setResult(then);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zznVar3 = this.zzkfx.zzkfv;
                zznVar3.setException((Exception) e.getCause());
                return;
            }
            zznVar2 = this.zzkfx.zzkfv;
            zznVar2.setException(e);
        } catch (Exception e2) {
            zznVar = this.zzkfx.zzkfv;
            zznVar.setException(e2);
        }
    }
}