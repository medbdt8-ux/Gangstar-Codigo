package com.google.android.gms.internal.games_v2;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.RecallAccess;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes6.dex */
final class zzej extends zzfe {
    final /* synthetic */ TaskCompletionSource zza;

    zzej(zzek zzekVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.games_v2.zzfe, com.google.android.gms.internal.games_v2.zzai
    public final void zzb(Status status) {
        this.zza.setException(new ApiException(status));
    }

    @Override // com.google.android.gms.internal.games_v2.zzfe, com.google.android.gms.internal.games_v2.zzai
    public final void zzc(zzam zzamVar) {
        this.zza.setResult(RecallAccess.zza(zzamVar));
    }
}
