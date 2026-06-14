package com.google.android.gms.internal.games_v2;

import android.app.Activity;
import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes6.dex */
final class zzbp implements zzbm {
    private final Application zza;
    private final com.google.android.gms.games.internal.zzg zzb;
    private final zzaw zzc;

    zzbp(Application application, com.google.android.gms.games.internal.zzg zzgVar, zzaw zzawVar) {
        this.zza = application;
        this.zzb = zzgVar;
        this.zzc = zzawVar;
    }

    private final zzk zzc() {
        Activity activityZza = this.zzb.zza();
        if (activityZza != null) {
            return zzj.zza(activityZza, this.zzc.zzb);
        }
        zzaw zzawVar = this.zzc;
        return zzj.zza(zzawVar.zza, zzawVar.zzb);
    }

    @Override // com.google.android.gms.internal.games_v2.zzbm
    public final Task zza(final zzq zzqVar) {
        final boolean z10 = false;
        if (zzqVar.zza() == 0 && !InstantApps.isInstantApp(this.zza)) {
            z10 = true;
        }
        Task taskZza = zzc().zza(zzqVar, z10);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskZza.continueWithTask(zzge.zza(), new Continuation() { // from class: com.google.android.gms.internal.games_v2.zzbn
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.zza.zzb(zzqVar, z10, task);
            }
        }).addOnCompleteListener(zzge.zza(), new OnCompleteListener() { // from class: com.google.android.gms.internal.games_v2.zzbo
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if (task.isSuccessful()) {
                    taskCompletionSource2.trySetResult(zzbq.zzc(((zzs) task.getResult()).zza()));
                    return;
                }
                Exception exception = task.getException();
                if (exception instanceof ApiException) {
                    taskCompletionSource2.trySetResult(zzbq.zzb(((ApiException) exception).getStatus()));
                } else {
                    zzfq.zza(exception);
                    taskCompletionSource2.trySetException(exception);
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    final /* synthetic */ Task zzb(zzq zzqVar, boolean z10, Task task) throws Exception {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if ((exception instanceof ApiException) && ((ApiException) exception).getStatusCode() == 20) {
                zzfg.zza("GamesAuthenticator", "Service connection suspended during the first sign-in attempt. Trying again.");
                return zzc().zza(zzqVar, z10);
            }
        }
        return task;
    }
}
