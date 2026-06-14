package com.google.android.gms.games.internal;

import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class zzq extends zza {
    private final TaskCompletionSource zza;

    zzq(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzal
    public final void zzb(int i10, String str) {
        if (i10 == 0 || i10 == 3003) {
            this.zza.setResult(Boolean.valueOf(i10 == 3003));
        } else {
            GamesStatusUtils.zza(this.zza, i10);
        }
    }
}
