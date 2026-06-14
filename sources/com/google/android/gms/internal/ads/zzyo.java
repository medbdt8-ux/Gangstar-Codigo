package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzyo extends zzyr {
    protected abstract Pair zzh(zzyn zzynVar, int[][][] iArr, int[] iArr2, zzuu zzuuVar, zzbf zzbfVar) throws zzib;

    @Override // com.google.android.gms.internal.ads.zzyr
    public final void zzp(@Nullable Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final zzys zzq(zzlp[] zzlpVarArr, zzwv zzwvVar, zzuu zzuuVar, zzbf zzbfVar) throws zzib {
        List[] listArr;
        boolean z10;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbg[][] zzbgVarArr = new zzbg[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = zzwvVar.zzb;
            zzbgVarArr[i10] = new zzbg[i11];
            iArr3[i10] = new int[i11][];
        }
        int i12 = 2;
        int[] iArr4 = new int[2];
        for (int i13 = 0; i13 < 2; i13++) {
            iArr4[i13] = zzlpVarArr[i13].zzu();
        }
        int i14 = 0;
        while (i14 < zzwvVar.zzb) {
            zzbg zzbgVarZza = zzwvVar.zza(i14);
            int i15 = zzbgVarZza.zzc;
            int i16 = i12;
            int i17 = 0;
            int i18 = 0;
            boolean z11 = true;
            while (i17 < i12) {
                zzlp zzlpVar = zzlpVarArr[i17];
                int iMax = 0;
                for (int i19 = 0; i19 < zzbgVarZza.zza; i19++) {
                    iMax = Math.max(iMax, zzlpVar.zzab(zzbgVarZza.zza(i19)) & 7);
                }
                boolean z12 = iArr2[i17] == 0;
                if (iMax > i18) {
                    z11 = z12;
                    i16 = i17;
                    i18 = iMax;
                } else if (iMax == i18 && i15 == 5 && !z11 && z12) {
                    i16 = i17;
                    i18 = iMax;
                    z11 = true;
                }
                i17++;
                i12 = 2;
            }
            if (i16 == i12) {
                iArr = new int[zzbgVarZza.zza];
            } else {
                zzlp zzlpVar2 = zzlpVarArr[i16];
                int i20 = zzbgVarZza.zza;
                int[] iArr5 = new int[i20];
                for (int i21 = 0; i21 < i20; i21++) {
                    iArr5[i21] = zzlpVar2.zzab(zzbgVarZza.zza(i21));
                }
                iArr = iArr5;
            }
            int i22 = iArr2[i16];
            zzbgVarArr[i16][i22] = zzbgVarZza;
            iArr3[i16][i22] = iArr;
            iArr2[i16] = i22 + 1;
            i14++;
            i12 = 2;
        }
        int i23 = i12;
        boolean z13 = true;
        zzwv[] zzwvVarArr = new zzwv[i23];
        String[] strArr = new String[i23];
        int[] iArr6 = new int[i23];
        int i24 = 0;
        while (i24 < i23) {
            int i25 = iArr2[i24];
            zzwvVarArr[i24] = new zzwv((zzbg[]) zzep.zzb(zzbgVarArr[i24], i25));
            iArr3[i24] = (int[][]) zzep.zzb(iArr3[i24], i25);
            strArr[i24] = zzlpVarArr[i24].zzS();
            iArr6[i24] = zzlpVarArr[i24].zza();
            i24++;
            i23 = 2;
        }
        int i26 = i23;
        zzyn zzynVar = new zzyn(strArr, iArr6, zzwvVarArr, iArr4, iArr3, new zzwv((zzbg[]) zzep.zzb(zzbgVarArr[i26], iArr2[i26])));
        Pair pairZzh = zzh(zzynVar, iArr3, iArr4, zzuuVar, zzbfVar);
        zzyp[] zzypVarArr = (zzyp[]) pairZzh.second;
        List[] listArr2 = new List[zzypVarArr.length];
        for (int i27 = 0; i27 < zzypVarArr.length; i27++) {
            zzyp zzypVar = zzypVarArr[i27];
            listArr2[i27] = zzypVar != null ? zzgpe.zzj(zzypVar) : zzgpe.zzi();
        }
        zzgpb zzgpbVar = new zzgpb();
        int i28 = 0;
        for (int i29 = 2; i28 < i29; i29 = 2) {
            zzwv zzwvVarZzb = zzynVar.zzb(i28);
            List list = listArr2[i28];
            int i30 = 0;
            while (i30 < zzwvVarZzb.zzb) {
                zzbg zzbgVarZza2 = zzwvVarZzb.zza(i30);
                boolean z14 = zzynVar.zzd(i28, i30, false) != 0 ? z13 : false;
                int i31 = zzbgVarZza2.zza;
                int[] iArr7 = new int[i31];
                boolean[] zArr = new boolean[i31];
                int i32 = 0;
                while (i32 < i31) {
                    iArr7[i32] = zzynVar.zzc(i28, i30, i32) & 7;
                    int i33 = 0;
                    while (true) {
                        if (i33 >= list.size()) {
                            listArr = listArr2;
                            z10 = false;
                            break;
                        }
                        zzyp zzypVar2 = (zzyp) list.get(i33);
                        listArr = listArr2;
                        if (zzypVar2.zza().equals(zzbgVarZza2) && zzypVar2.zzg(i32) != -1) {
                            z10 = true;
                            break;
                        }
                        i33++;
                        listArr2 = listArr;
                    }
                    zArr[i32] = z10;
                    i32++;
                    listArr2 = listArr;
                }
                zzgpbVar.zzf(new zzbm(zzbgVarZza2, z14, iArr7, zArr));
                i30++;
                z13 = true;
            }
            i28++;
            z13 = true;
        }
        zzwv zzwvVarZze = zzynVar.zze();
        for (int i34 = 0; i34 < zzwvVarZze.zzb; i34++) {
            zzbg zzbgVarZza3 = zzwvVarZze.zza(i34);
            int i35 = zzbgVarZza3.zza;
            int[] iArr8 = new int[i35];
            Arrays.fill(iArr8, 0);
            zzgpbVar.zzf(new zzbm(zzbgVarZza3, false, iArr8, new boolean[i35]));
        }
        return new zzys((zzlq[]) pairZzh.first, (zzyk[]) pairZzh.second, new zzbn(zzgpbVar.zzi()), zzynVar);
    }
}
