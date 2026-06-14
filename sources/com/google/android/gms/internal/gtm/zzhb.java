package com.google.android.gms.internal.gtm;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzhb implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ Map zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ zzhc zzg;
    final /* synthetic */ zzhc zzh;

    zzhb(zzhc zzhcVar, zzhc zzhcVar2, long j10, String str, String str2, String str3, Map map, String str4, byte[] bArr) {
        this.zzg = zzhcVar;
        this.zzh = zzhcVar2;
        this.zza = j10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = map;
        this.zzf = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzg.zze == null) {
            zzik zzikVarZzf = zzik.zzf();
            zzikVarZzf.zzm(this.zzg.zzf, this.zzh);
            this.zzg.zze = zzikVarZzf.zze();
        }
        this.zzg.zze.zzb(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
