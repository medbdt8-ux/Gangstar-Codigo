package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzwo<T> implements zzwx<T> {
    private final zzwk zza;
    private final zzxo<?, ?> zzb;
    private final boolean zzc;
    private final zzuk<?> zzd;

    private zzwo(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        this.zzb = zzxoVar;
        this.zzc = zzukVar.zzi(zzwkVar);
        this.zzd = zzukVar;
        this.zza = zzwkVar;
    }

    static <T> zzwo<T> zzc(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        return new zzwo<>(zzxoVar, zzukVar, zzwkVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t10) {
        zzxo<?, ?> zzxoVar = this.zzb;
        int iZzb = zzxoVar.zzb(zzxoVar.zzd(t10));
        return this.zzc ? iZzb + this.zzd.zzb(t10).zzb() : iZzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t10) {
        int iHashCode = this.zzb.zzd(t10).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zzb(t10).zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) this.zza.zzao().zzD();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t10) {
        this.zzb.zzm(t10);
        this.zzd.zzf(t10);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t10, T t11) {
        zzwz.zzF(this.zzb, t10, t11);
        if (this.zzc) {
            zzwz.zzE(this.zzd, t10, t11);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t10, zzww zzwwVar, zzuj zzujVar) throws IOException {
        boolean zZzT;
        zzxo<?, ?> zzxoVar = this.zzb;
        zzuk<?> zzukVar = this.zzd;
        Object objZzc = zzxoVar.zzc(t10);
        zzuo<T> zzuoVarZzc = zzukVar.zzc(t10);
        while (zzwwVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzwwVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZzd = zzukVar.zzd(zzujVar, this.zza, iZzd >>> 3);
                        if (objZzd != null) {
                            zzukVar.zzg(zzwwVar, objZzd, zzujVar, zzuoVarZzc);
                        } else {
                            zZzT = zzxoVar.zzp(objZzc, zzwwVar);
                        }
                    } else {
                        zZzT = zzwwVar.zzT();
                    }
                    if (!zZzT) {
                        zzxoVar.zzn(t10, objZzc);
                        return;
                    }
                } else {
                    Object objZzd2 = null;
                    int iZzj = 0;
                    zztd zztdVarZzq = null;
                    while (zzwwVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzwwVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzwwVar.zzj();
                            objZzd2 = zzukVar.zzd(zzujVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZzd2 != null) {
                                zzukVar.zzg(zzwwVar, objZzd2, zzujVar, zzuoVarZzc);
                            } else {
                                zztdVarZzq = zzwwVar.zzq();
                            }
                        } else if (!zzwwVar.zzT()) {
                            break;
                        }
                    }
                    if (zzwwVar.zzd() != 12) {
                        throw zzvk.zzb();
                    }
                    if (zztdVarZzq != null) {
                        if (objZzd2 != null) {
                            zzukVar.zzh(zztdVarZzq, objZzd2, zzujVar, zzuoVarZzc);
                        } else {
                            zzxoVar.zzk(objZzc, iZzj, zztdVarZzq);
                        }
                    }
                }
            } catch (Throwable th) {
                zzxoVar.zzn(t10, objZzc);
                throw th;
            }
        }
        zzxoVar.zzn(t10, objZzc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf A[EDGE_INSN: B:57:0x00bf->B:33:0x00bf BREAK  A[LOOP:1: B:18:0x0067->B:60:0x0067], SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(T r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.gtm.zzsl r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwo.zzi(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zzsl):void");
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t10, T t11) {
        if (!this.zzb.zzd(t10).equals(this.zzb.zzd(t11))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(t10).equals(this.zzd.zzb(t11));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t10) {
        return this.zzd.zzb(t10).zzk();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzn(T t10, zztp zztpVar) throws IOException {
        Iterator itZzf = this.zzd.zzb(t10).zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzun zzunVar = (zzun) entry.getKey();
            if (zzunVar.zze() != zzyf.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzunVar.zzg();
            zzunVar.zzf();
            if (entry instanceof zzvn) {
                zztpVar.zzw(zzunVar.zza(), ((zzvn) entry).zza().zzb());
            } else {
                zztpVar.zzw(zzunVar.zza(), entry.getValue());
            }
        }
        zzxo<?, ?> zzxoVar = this.zzb;
        zzxoVar.zzr(zzxoVar.zzd(t10), zztpVar);
    }
}
