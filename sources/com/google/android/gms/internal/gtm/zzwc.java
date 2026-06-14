package com.google.android.gms.internal.gtm;

import com.unity3d.services.core.fid.Constants;

/* JADX INFO: loaded from: classes6.dex */
final class zzwc implements zzwy {
    private static final zzwi zza = new zzwa();
    private final zzwi zzb;

    public zzwc() {
        zzwi zzwiVar;
        zzus zzusVarZza = zzus.zza();
        try {
            zzwiVar = (zzwi) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            zzwiVar = zza;
        }
        zzwb zzwbVar = new zzwb(zzusVarZza, zzwiVar);
        zzvi.zzf(zzwbVar, "messageInfoFactory");
        this.zzb = zzwbVar;
    }

    private static boolean zzb(zzwh zzwhVar) {
        return zzwhVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.gtm.zzwy
    public final <T> zzwx<T> zza(Class<T> cls) {
        zzwz.zzG(cls);
        zzwh zzwhVarZzb = this.zzb.zzb(cls);
        return zzwhVarZzb.zzb() ? zzuz.class.isAssignableFrom(cls) ? zzwo.zzc(zzwz.zzB(), zzum.zzb(), zzwhVarZzb.zza()) : zzwo.zzc(zzwz.zzz(), zzum.zza(), zzwhVarZzb.zza()) : zzuz.class.isAssignableFrom(cls) ? zzb(zzwhVarZzb) ? zzwn.zzl(cls, zzwhVarZzb, zzwr.zzb(), zzvy.zze(), zzwz.zzB(), zzum.zzb(), zzwg.zzb()) : zzwn.zzl(cls, zzwhVarZzb, zzwr.zzb(), zzvy.zze(), zzwz.zzB(), null, zzwg.zzb()) : zzb(zzwhVarZzb) ? zzwn.zzl(cls, zzwhVarZzb, zzwr.zza(), zzvy.zzd(), zzwz.zzz(), zzum.zza(), zzwg.zza()) : zzwn.zzl(cls, zzwhVarZzb, zzwr.zza(), zzvy.zzd(), zzwz.zzA(), null, zzwg.zza());
    }
}
