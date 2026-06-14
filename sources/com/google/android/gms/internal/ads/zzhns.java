package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhns extends zzhpr {
    private final zzhnl zza;
    private final zzhsz zzb;
    private final zzhsz zzc;
    private final Integer zzd;

    private zzhns(zzhnl zzhnlVar, zzhsz zzhszVar, zzhsz zzhszVar2, Integer num) {
        this.zza = zzhnlVar;
        this.zzb = zzhszVar;
        this.zzc = zzhszVar2;
        this.zzd = num;
    }

    public static zzhns zzc(zzhnk zzhnkVar, zzhsz zzhszVar, Integer num) throws GeneralSecurityException {
        zzhsz zzhszVarZza;
        zzhnl zzhnlVarZzb = zzhnl.zzb(zzhnkVar);
        zzhnk zzhnkVar2 = zzhnk.zzd;
        if (!zzhnkVar.equals(zzhnkVar2) && num == null) {
            String string = zzhnkVar.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 62);
            sb2.append("For given Variant ");
            sb2.append(string);
            sb2.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb2.toString());
        }
        if (zzhnkVar.equals(zzhnkVar2) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzhszVar.zzd() != 32) {
            int iZzd = zzhszVar.zzd();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzd).length() + 65);
            sb3.append("Ed25519 key must be constructed with key of length 32 bytes, not ");
            sb3.append(iZzd);
            throw new GeneralSecurityException(sb3.toString());
        }
        if (zzhnlVarZzb.zzc() == zzhnkVar2) {
            zzhszVarZza = zzhfc.zza;
        } else if (zzhnlVarZzb.zzc() == zzhnk.zzb || zzhnlVarZzb.zzc() == zzhnk.zzc) {
            zzhszVarZza = zzhfc.zza(num.intValue());
        } else {
            if (zzhnlVarZzb.zzc() != zzhnk.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzhnlVarZzb.zzc().toString()));
            }
            zzhszVarZza = zzhfc.zzb(num.intValue());
        }
        return new zzhns(zzhnlVarZzb, zzhszVar, zzhszVarZza, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhpr, com.google.android.gms.internal.ads.zzgvt
    public final /* synthetic */ zzgwj zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzhsz zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhpr
    public final zzhsz zze() {
        return this.zzc;
    }

    public final zzhnl zzf() {
        return this.zza;
    }
}
