package com.google.android.gms.tasks;

final class zzd implements Runnable {
    private /* synthetic */ Task zzkfw;
    private /* synthetic */ zzc zzkfy;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(zzc zzcVar, Task task) {
        this.zzkfy = zzcVar;
        this.zzkfw = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzn zznVar;
        zzn zznVar2;
        zzn zznVar3;
        Continuation continuation;
        try {
            continuation = this.zzkfy.zzkfu;
            Task task = (Task) continuation.then(this.zzkfw);
            if (task == null) {
                this.zzkfy.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            task.addOnSuccessListener(TaskExecutors.zzkgi, this.zzkfy);
            task.addOnFailureListener(TaskExecutors.zzkgi, this.zzkfy);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zznVar3 = this.zzkfy.zzkfv;
                zznVar3.setException((Exception) e.getCause());
                return;
            }
            zznVar2 = this.zzkfy.zzkfv;
            zznVar2.setException(e);
        } catch (Exception e2) {
            zznVar = this.zzkfy.zzkfv;
            zznVar.setException(e2);
        }
    }
}