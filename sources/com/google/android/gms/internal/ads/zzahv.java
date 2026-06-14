package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class zzahv implements zzahu {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzahv(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j10;
        this.zzd = j12;
        this.zze = i10;
    }

    @Nullable
    public static zzahv zzd(long j10, long j11, zzadw zzadwVar, zzeg zzegVar) {
        long jMax;
        int iZzs;
        zzegVar.zzk(6);
        int iZzB = zzegVar.zzB();
        long j12 = zzadwVar.zzc;
        long j13 = iZzB;
        if (zzegVar.zzB() <= 0) {
            return null;
        }
        long jZzr = zzep.zzr((((long) r4) * ((long) zzadwVar.zzg)) - 1, zzadwVar.zzd);
        int iZzt = zzegVar.zzt();
        int iZzt2 = zzegVar.zzt();
        int iZzt3 = zzegVar.zzt();
        zzegVar.zzk(2);
        long j14 = j11 + ((long) zzadwVar.zzc);
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        for (int i10 = 0; i10 < iZzt; i10++) {
            jArr[i10] = (((long) i10) * jZzr) / ((long) iZzt);
            jArr2[i10] = j14;
            if (iZzt3 == 1) {
                iZzs = zzegVar.zzs();
            } else if (iZzt3 == 2) {
                iZzs = zzegVar.zzt();
            } else if (iZzt3 == 3) {
                iZzs = zzegVar.zzx();
            } else {
                if (iZzt3 != 4) {
                    return null;
                }
                iZzs = zzegVar.zzH();
            }
            j14 += ((long) iZzs) * ((long) iZzt2);
        }
        long j15 = j11 + j12;
        long j16 = j13 + j15;
        if (j10 != -1 && j10 != j16) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 27 + String.valueOf(j16).length());
            sb2.append("VBRI data size mismatch: ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j16);
            zzdt.zzc("VbriSeeker", sb2.toString());
        }
        if (j16 != j14) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(j16).length() + 43 + String.valueOf(j14).length() + 28);
            sb3.append("VBRI bytes and ToC mismatch (using max): ");
            sb3.append(j16);
            sb3.append(", ");
            sb3.append(j14);
            sb3.append("\nSeeking will be inaccurate.");
            zzdt.zzc("VbriSeeker", sb3.toString());
            jMax = Math.max(j16, j14);
        } else {
            jMax = j16;
        }
        return new zzahv(jArr, jArr2, jZzr, j15, jMax, zzadwVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final zzaeb zzc(long j10) {
        long[] jArr = this.zza;
        int iZzm = zzep.zzm(jArr, j10, true, true);
        long j11 = jArr[iZzm];
        long[] jArr2 = this.zzb;
        zzaee zzaeeVar = new zzaee(j11, jArr2[iZzm]);
        if (zzaeeVar.zzb >= j10 || iZzm == jArr.length - 1) {
            return new zzaeb(zzaeeVar, zzaeeVar);
        }
        int i10 = iZzm + 1;
        return new zzaeb(zzaeeVar, new zzaee(jArr[i10], jArr2[i10]));
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final long zze(long j10) {
        return this.zza[zzep.zzm(this.zzb, j10, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final long zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final int zzg() {
        return this.zze;
    }
}
