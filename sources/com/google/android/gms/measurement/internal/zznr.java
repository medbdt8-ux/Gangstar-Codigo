package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes6.dex */
abstract class zznr extends zzns {
    private boolean zza;

    zznr(zznv zznvVar) {
        super(zznvVar);
        this.zzg.zzu();
    }

    protected final void zzal() {
        if (!zzan()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzam() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzc();
        this.zzg.zzt();
        this.zza = true;
    }

    final boolean zzan() {
        return this.zza;
    }

    protected abstract boolean zzc();
}
