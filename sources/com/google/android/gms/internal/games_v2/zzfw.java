package com.google.android.gms.internal.games_v2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfw extends zzft {
    public zzfw() {
        super(4);
    }

    public final zzfw zza(Object obj) {
        obj.getClass();
        int i10 = this.zzb;
        int i11 = i10 + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (length < i11) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                i12 = iHighestOneBit + iHighestOneBit;
            }
            if (i12 < 0) {
                i12 = Integer.MAX_VALUE;
            }
            this.zza = Arrays.copyOf(objArr, i12);
            this.zzc = false;
        } else if (this.zzc) {
            this.zza = (Object[]) objArr.clone();
            this.zzc = false;
        }
        Object[] objArr2 = this.zza;
        int i13 = this.zzb;
        this.zzb = i13 + 1;
        objArr2[i13] = obj;
        return this;
    }

    public final zzfz zzb() {
        this.zzc = true;
        Object[] objArr = this.zza;
        int i10 = this.zzb;
        int i11 = zzfz.zzd;
        return i10 == 0 ? zzga.zza : new zzga(objArr, i10);
    }
}
