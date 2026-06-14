package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
final class zzhn implements zzim {
    final /* synthetic */ zzhp zza;

    zzhn(zzhp zzhpVar) {
        this.zza = zzhpVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzim
    public final void zza(zzgz zzgzVar) {
        this.zza.zzo(zzgzVar.zzb());
        long jZzb = zzgzVar.zzb();
        StringBuilder sb2 = new StringBuilder(57);
        sb2.append("Permanent failure dispatching hitId: ");
        sb2.append(jZzb);
        zzhl.zzd(sb2.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzim
    public final void zzb(zzgz zzgzVar) {
        long jZza = zzgzVar.zza();
        if (jZza == 0) {
            zzhp.zzl(this.zza, zzgzVar.zzb(), this.zza.zzj.currentTimeMillis());
            return;
        }
        if (jZza + 14400000 < this.zza.zzj.currentTimeMillis()) {
            this.zza.zzo(zzgzVar.zzb());
            long jZzb = zzgzVar.zzb();
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Giving up on failed hitId: ");
            sb2.append(jZzb);
            zzhl.zzd(sb2.toString());
        }
    }
}
