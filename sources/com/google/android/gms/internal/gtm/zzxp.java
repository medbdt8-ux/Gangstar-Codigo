package com.google.android.gms.internal.gtm;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class zzxp {
    private static final zzxp zza = new zzxp(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzxp(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i10;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zzxp zzc() {
        return zza;
    }

    static zzxp zzd(zzxp zzxpVar, zzxp zzxpVar2) {
        int i10 = zzxpVar.zzb + zzxpVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzxpVar.zzc, i10);
        System.arraycopy(zzxpVar2.zzc, 0, iArrCopyOf, zzxpVar.zzb, zzxpVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzxpVar.zzd, i10);
        System.arraycopy(zzxpVar2.zzd, 0, objArrCopyOf, zzxpVar.zzb, zzxpVar2.zzb);
        return new zzxp(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static zzxp zze() {
        return new zzxp(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzxp)) {
            return false;
        }
        zzxp zzxpVar = (zzxp) obj;
        int i10 = this.zzb;
        if (i10 == zzxpVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzxpVar.zzc;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzxpVar.zzd;
                    int i12 = this.zzb;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (objArr[i13].equals(objArr2[i13])) {
                        }
                    }
                    return true;
                }
                if (iArr[i11] != iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzb;
        int i11 = (i10 + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.zzd;
        int i15 = this.zzb;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public final int zza() {
        int iZzD;
        int iZzE;
        int iZzD2;
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int iZzD3 = 0;
        for (int i11 = 0; i11 < this.zzb; i11++) {
            int i12 = this.zzc[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.zzd[i11]).longValue();
                    iZzD2 = zzto.zzD(i13 << 3) + 8;
                } else if (i14 == 2) {
                    zztd zztdVar = (zztd) this.zzd[i11];
                    int iZzD4 = zzto.zzD(i13 << 3);
                    int iZzd = zztdVar.zzd();
                    iZzD3 += iZzD4 + zzto.zzD(iZzd) + iZzd;
                } else if (i14 == 3) {
                    int iZzC = zzto.zzC(i13);
                    iZzD = iZzC + iZzC;
                    iZzE = ((zzxp) this.zzd[i11]).zza();
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(zzvk.zza());
                    }
                    ((Integer) this.zzd[i11]).intValue();
                    iZzD2 = zzto.zzD(i13 << 3) + 4;
                }
                iZzD3 += iZzD2;
            } else {
                long jLongValue = ((Long) this.zzd[i11]).longValue();
                iZzD = zzto.zzD(i13 << 3);
                iZzE = zzto.zzE(jLongValue);
            }
            iZzD2 = iZzD + iZzE;
            iZzD3 += iZzD2;
        }
        this.zze = iZzD3;
        return iZzD3;
    }

    public final int zzb() {
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int iZzD = 0;
        for (int i11 = 0; i11 < this.zzb; i11++) {
            int i12 = this.zzc[i11];
            zztd zztdVar = (zztd) this.zzd[i11];
            int iZzD2 = zzto.zzD(8);
            int iZzd = zztdVar.zzd();
            iZzD += iZzD2 + iZzD2 + zzto.zzD(16) + zzto.zzD(i12 >>> 3) + zzto.zzD(24) + zzto.zzD(iZzd) + iZzd;
        }
        this.zze = iZzD;
        return iZzD;
    }

    public final void zzf() {
        this.zzf = false;
    }

    final void zzg(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zzb; i11++) {
            zzwm.zzb(sb2, i10, String.valueOf(this.zzc[i11] >>> 3), this.zzd[i11]);
        }
    }

    final void zzh(int i10, Object obj) {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.zzb;
        int[] iArr = this.zzc;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.zzc = Arrays.copyOf(iArr, i12);
            this.zzd = Arrays.copyOf(this.zzd, i12);
        }
        int[] iArr2 = this.zzc;
        int i13 = this.zzb;
        iArr2[i13] = i10;
        this.zzd[i13] = obj;
        this.zzb = i13 + 1;
    }

    final void zzi(zztp zztpVar) throws IOException {
        for (int i10 = 0; i10 < this.zzb; i10++) {
            zztpVar.zzw(this.zzc[i10] >>> 3, this.zzd[i10]);
        }
    }

    public final void zzj(zztp zztpVar) throws IOException {
        if (this.zzb != 0) {
            for (int i10 = 0; i10 < this.zzb; i10++) {
                int i11 = this.zzc[i10];
                Object obj = this.zzd[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    zztpVar.zzt(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    zztpVar.zzm(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    zztpVar.zzd(i12, (zztd) obj);
                } else if (i13 == 3) {
                    zztpVar.zzF(i12);
                    ((zzxp) obj).zzj(zztpVar);
                    zztpVar.zzh(i12);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(zzvk.zza());
                    }
                    zztpVar.zzk(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzxp() {
        this(0, new int[8], new Object[8], true);
    }
}
