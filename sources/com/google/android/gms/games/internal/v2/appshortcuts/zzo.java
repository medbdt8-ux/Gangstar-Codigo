package com.google.android.gms.games.internal.v2.appshortcuts;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class zzo extends zzq {
    zzo(zzr zzrVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
    }

    @Override // com.google.android.gms.games.internal.v2.appshortcuts.zzq, com.google.android.gms.games.internal.v2.appshortcuts.zzy
    public final void zzb(@Nullable zzh zzhVar) {
        if (zzhVar == null) {
            zzd(new Status(17));
        } else {
            this.zza.trySetResult(zzhVar);
        }
    }
}
