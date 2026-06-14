package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzsm {
    static int zza(byte[] bArr, int i10, zzsl zzslVar) throws zzvk {
        int iZzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 < 0) {
            throw zzvk.zzf();
        }
        if (i11 > bArr.length - iZzj) {
            throw zzvk.zzj();
        }
        if (i11 == 0) {
            zzslVar.zzc = zztd.zzb;
            return iZzj;
        }
        zzslVar.zzc = zztd.zzn(bArr, iZzj, i11);
        return iZzj + i11;
    }

    static int zzb(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int zzc(zzwx zzwxVar, byte[] bArr, int i10, int i11, int i12, zzsl zzslVar) throws IOException {
        zzwn zzwnVar = (zzwn) zzwxVar;
        Object objZze = zzwnVar.zze();
        int iZzc = zzwnVar.zzc(objZze, bArr, i10, i11, i12, zzslVar);
        zzwnVar.zzf(objZze);
        zzslVar.zzc = objZze;
        return iZzc;
    }

    static int zzd(zzwx zzwxVar, byte[] bArr, int i10, int i11, zzsl zzslVar) throws IOException {
        int iZzk = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZzk = zzk(i12, bArr, iZzk, zzslVar);
            i12 = zzslVar.zza;
        }
        int i13 = iZzk;
        if (i12 < 0 || i12 > i11 - i13) {
            throw zzvk.zzj();
        }
        Object objZze = zzwxVar.zze();
        int i14 = i12 + i13;
        zzwxVar.zzi(objZze, bArr, i13, i14, zzslVar);
        zzwxVar.zzf(objZze);
        zzslVar.zzc = objZze;
        return i14;
    }

    static int zze(zzwx<?> zzwxVar, int i10, byte[] bArr, int i11, int i12, zzvh<?> zzvhVar, zzsl zzslVar) throws IOException {
        int iZzd = zzd(zzwxVar, bArr, i11, i12, zzslVar);
        zzvhVar.add(zzslVar.zzc);
        while (iZzd < i12) {
            int iZzj = zzj(bArr, iZzd, zzslVar);
            if (i10 != zzslVar.zza) {
                break;
            }
            iZzd = zzd(zzwxVar, bArr, iZzj, i12, zzslVar);
            zzvhVar.add(zzslVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i10, zzvh<?> zzvhVar, zzsl zzslVar) throws IOException {
        zzva zzvaVar = (zzva) zzvhVar;
        int iZzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza + iZzj;
        while (iZzj < i11) {
            iZzj = zzj(bArr, iZzj, zzslVar);
            zzvaVar.zzh(zzslVar.zza);
        }
        if (iZzj == i11) {
            return iZzj;
        }
        throw zzvk.zzj();
    }

    static int zzg(byte[] bArr, int i10, zzsl zzslVar) throws zzvk {
        int iZzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 < 0) {
            throw zzvk.zzf();
        }
        if (i11 == 0) {
            zzslVar.zzc = "";
            return iZzj;
        }
        zzslVar.zzc = new String(bArr, iZzj, i11, zzvi.zza);
        return iZzj + i11;
    }

    static int zzh(byte[] bArr, int i10, zzsl zzslVar) throws zzvk {
        int iZzj = zzj(bArr, i10, zzslVar);
        int i11 = zzslVar.zza;
        if (i11 < 0) {
            throw zzvk.zzf();
        }
        if (i11 == 0) {
            zzslVar.zzc = "";
            return iZzj;
        }
        zzslVar.zzc = zzyd.zzd(bArr, iZzj, i11);
        return iZzj + i11;
    }

    static int zzi(int i10, byte[] bArr, int i11, int i12, zzxp zzxpVar, zzsl zzslVar) throws zzvk {
        if ((i10 >>> 3) == 0) {
            throw zzvk.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iZzm = zzm(bArr, i11, zzslVar);
            zzxpVar.zzh(i10, Long.valueOf(zzslVar.zzb));
            return iZzm;
        }
        if (i13 == 1) {
            zzxpVar.zzh(i10, Long.valueOf(zzo(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZzj = zzj(bArr, i11, zzslVar);
            int i14 = zzslVar.zza;
            if (i14 < 0) {
                throw zzvk.zzf();
            }
            if (i14 > bArr.length - iZzj) {
                throw zzvk.zzj();
            }
            if (i14 == 0) {
                zzxpVar.zzh(i10, zztd.zzb);
            } else {
                zzxpVar.zzh(i10, zztd.zzn(bArr, iZzj, i14));
            }
            return iZzj + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw zzvk.zzc();
            }
            zzxpVar.zzh(i10, Integer.valueOf(zzb(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        zzxp zzxpVarZze = zzxp.zze();
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int iZzj2 = zzj(bArr, i11, zzslVar);
            int i17 = zzslVar.zza;
            if (i17 == i15) {
                i16 = i17;
                i11 = iZzj2;
                break;
            }
            i16 = i17;
            i11 = zzi(i17, bArr, iZzj2, i12, zzxpVarZze, zzslVar);
        }
        if (i11 > i12 || i16 != i15) {
            throw zzvk.zzg();
        }
        zzxpVar.zzh(i10, zzxpVarZze);
        return i11;
    }

    static int zzj(byte[] bArr, int i10, zzsl zzslVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzk(b10, bArr, i11, zzslVar);
        }
        zzslVar.zza = b10;
        return i11;
    }

    static int zzk(int i10, byte[] bArr, int i11, zzsl zzslVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            zzslVar.zza = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            zzslVar.zza = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zzslVar.zza = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            zzslVar.zza = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                zzslVar.zza = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int zzl(int i10, byte[] bArr, int i11, int i12, zzvh<?> zzvhVar, zzsl zzslVar) {
        zzva zzvaVar = (zzva) zzvhVar;
        int iZzj = zzj(bArr, i11, zzslVar);
        zzvaVar.zzh(zzslVar.zza);
        while (iZzj < i12) {
            int iZzj2 = zzj(bArr, iZzj, zzslVar);
            if (i10 != zzslVar.zza) {
                break;
            }
            iZzj = zzj(bArr, iZzj2, zzslVar);
            zzvaVar.zzh(zzslVar.zza);
        }
        return iZzj;
    }

    static int zzm(byte[] bArr, int i10, zzsl zzslVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            zzslVar.zzb = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        zzslVar.zzb = j11;
        return i12;
    }

    static int zzn(int i10, byte[] bArr, int i11, int i12, zzsl zzslVar) throws zzvk {
        if ((i10 >>> 3) == 0) {
            throw zzvk.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return zzm(bArr, i11, zzslVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zzj(bArr, i11, zzslVar) + zzslVar.zza;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw zzvk.zzc();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zzj(bArr, i11, zzslVar);
            i15 = zzslVar.zza;
            if (i15 == i14) {
                break;
            }
            i11 = zzn(i15, bArr, i11, i12, zzslVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw zzvk.zzg();
        }
        return i11;
    }

    static long zzo(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }
}
