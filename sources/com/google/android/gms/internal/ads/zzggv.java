package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
final class zzggv implements zzggu {
    private final zzfyz zza;
    private final zzfyz zzb;
    private final zzifb zzc;
    private final zzgjd zzd;

    zzggv(zzfyz zzfyzVar, zzfyz zzfyzVar2, zzifb zzifbVar, zzgjd zzgjdVar) {
        this.zza = zzfyzVar;
        this.zzb = zzfyzVar2;
        this.zzc = zzifbVar;
        this.zzd = zzgjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final k0 zza() {
        k0 k0VarZzb = this.zza.zzb();
        this.zzd.zze(15302, k0VarZzb);
        return k0VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final k0 zzb(zzgaa zzgaaVar) {
        k0 k0VarZzc = this.zza.zzc(zzgaaVar);
        this.zzd.zze(15303, k0VarZzc);
        return k0VarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final k0 zzc() {
        k0 k0VarZzb = this.zzb.zzb();
        this.zzd.zze(15304, k0VarZzb);
        return k0VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final k0 zzd(byte[] bArr) {
        k0 k0VarZzc = this.zzb.zzc(bArr);
        this.zzd.zze(15305, k0VarZzc);
        return k0VarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final File zze() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final k0 zzf(byte[] bArr) {
        k0 k0VarZzc = ((zzfyz) this.zzc.zzb()).zzc(bArr);
        this.zzd.zze(15307, k0VarZzc);
        return k0VarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final File zzg() {
        return ((zzfyz) this.zzc.zzb()).zza();
    }
}
