package com.google.android.gms.internal.games_v2;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes6.dex */
final class zzn extends zze {
    final /* synthetic */ TaskCompletionSource zza;

    zzn(zzo zzoVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.games_v2.zze, com.google.android.gms.internal.games_v2.zzv
    public final void zzb(Status status, @Nullable zzs zzsVar) {
        if (zzsVar == null) {
            this.zza.setException(new ApiException(status));
        } else {
            this.zza.setResult(zzsVar);
        }
    }
}
