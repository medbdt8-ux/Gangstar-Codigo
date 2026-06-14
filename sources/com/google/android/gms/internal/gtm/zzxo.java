package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
abstract class zzxo<T, B> {
    zzxo() {
    }

    abstract int zza(T t10);

    abstract int zzb(T t10);

    abstract B zzc(Object obj);

    abstract T zzd(Object obj);

    abstract T zze(T t10, T t11);

    abstract B zzf();

    abstract T zzg(B b10);

    abstract void zzh(B b10, int i10, int i11);

    abstract void zzi(B b10, int i10, long j10);

    abstract void zzj(B b10, int i10, T t10);

    abstract void zzk(B b10, int i10, zztd zztdVar);

    abstract void zzl(B b10, int i10, long j10);

    abstract void zzm(Object obj);

    abstract void zzn(Object obj, B b10);

    abstract void zzo(Object obj, T t10);

    final boolean zzp(B b10, zzww zzwwVar) throws IOException {
        int iZzd = zzwwVar.zzd();
        int i10 = iZzd >>> 3;
        int i11 = iZzd & 7;
        if (i11 == 0) {
            zzl(b10, i10, zzwwVar.zzl());
            return true;
        }
        if (i11 == 1) {
            zzi(b10, i10, zzwwVar.zzk());
            return true;
        }
        if (i11 == 2) {
            zzk(b10, i10, zzwwVar.zzq());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw zzvk.zza();
            }
            zzh(b10, i10, zzwwVar.zzf());
            return true;
        }
        B bZzf = zzf();
        int i12 = 4 | (i10 << 3);
        while (zzwwVar.zzc() != Integer.MAX_VALUE && zzp(bZzf, zzwwVar)) {
        }
        if (i12 != zzwwVar.zzd()) {
            throw zzvk.zzb();
        }
        zzg(bZzf);
        zzj(b10, i10, bZzf);
        return true;
    }

    abstract boolean zzq(zzww zzwwVar);

    abstract void zzr(T t10, zztp zztpVar) throws IOException;

    abstract void zzs(T t10, zztp zztpVar) throws IOException;
}
