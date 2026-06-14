package com.google.android.gms.games.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.AnnotatedData;
import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.games.PlayerBuffer;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
final class zzae extends zza {
    final /* synthetic */ zzaj zza;
    private final TaskCompletionSource zzb;

    zzae(zzaj zzajVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzajVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzal
    public final void zze(DataHolder dataHolder) {
        zzj(dataHolder);
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzal
    public final void zzj(DataHolder dataHolder) {
        int statusCode = dataHolder.getStatusCode();
        if (statusCode == 10003) {
            zzaj.zzq(this.zza, this.zzb);
            dataHolder.close();
            return;
        }
        boolean z10 = statusCode == 3;
        if (statusCode == 0 || z10) {
            this.zzb.setResult(new AnnotatedData(new PlayerBuffer(dataHolder), z10));
        } else {
            GamesStatusUtils.zza(this.zzb, statusCode);
            dataHolder.close();
        }
    }
}
