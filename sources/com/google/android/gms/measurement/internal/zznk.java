package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes6.dex */
final class zznk extends zzav {
    private final /* synthetic */ zznh zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zznk(zznh zznhVar, zzjc zzjcVar) {
        super(zzjcVar);
        this.zza = zznhVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzav
    @WorkerThread
    public final void zzb() {
        zznh.zza(this.zza);
    }
}
