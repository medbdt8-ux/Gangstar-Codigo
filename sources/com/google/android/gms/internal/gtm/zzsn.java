package com.google.android.gms.internal.gtm;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzsn extends zzsp {
    private final byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;

    public zzsn(ByteBuffer byteBuffer, boolean z10) {
        super(null);
        this.zza = byteBuffer.array();
        this.zzb = byteBuffer.arrayOffset() + byteBuffer.position();
        this.zzc = byteBuffer.arrayOffset() + byteBuffer.limit();
    }

    private final byte zzU() throws IOException {
        int i10 = this.zzb;
        if (i10 == this.zzc) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        this.zzb = i10 + 1;
        return bArr[i10];
    }

    private final int zzV() throws IOException {
        zzad(4);
        return zzW();
    }

    private final int zzW() {
        int i10 = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    private final int zzX() throws IOException {
        int i10;
        int i11 = this.zzb;
        int i12 = this.zzc;
        if (i12 == i11) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            this.zzb = i13;
            return b10;
        }
        if (i12 - i13 < 9) {
            return (int) zzaa();
        }
        int i14 = i11 + 2;
        int i15 = (bArr[i13] << 7) ^ b10;
        if (i15 < 0) {
            i10 = i15 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
        } else {
            int i16 = i11 + 3;
            int i17 = (bArr[i14] << 14) ^ i15;
            if (i17 >= 0) {
                i10 = i17 ^ 16256;
            } else {
                int i18 = i11 + 4;
                int i19 = i17 ^ (bArr[i16] << 21);
                if (i19 < 0) {
                    i10 = (-2080896) ^ i19;
                } else {
                    i16 = i11 + 5;
                    byte b11 = bArr[i18];
                    int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                    if (b11 < 0) {
                        i18 = i11 + 6;
                        if (bArr[i16] < 0) {
                            i16 = i11 + 7;
                            if (bArr[i18] < 0) {
                                i18 = i11 + 8;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 9;
                                    if (bArr[i18] < 0) {
                                        int i21 = i11 + 10;
                                        if (bArr[i16] < 0) {
                                            throw zzvk.zze();
                                        }
                                        i14 = i21;
                                        i10 = i20;
                                    }
                                }
                            }
                        }
                        i10 = i20;
                    }
                    i10 = i20;
                }
                i14 = i18;
            }
            i14 = i16;
        }
        this.zzb = i14;
        return i10;
    }

    private final long zzY() throws IOException {
        zzad(8);
        return zzZ();
    }

    private final long zzZ() {
        int i10 = this.zzb;
        byte[] bArr = this.zza;
        this.zzb = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    private final long zzaa() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bZzU = zzU();
            j10 |= ((long) (bZzU & 127)) << i10;
            if ((bZzU & 128) == 0) {
                return j10;
            }
        }
        throw zzvk.zze();
    }

    private final <T> T zzab(zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        int i10 = this.zze;
        this.zze = ((this.zzd >>> 3) << 3) | 4;
        try {
            T tZze = zzwxVar.zze();
            zzwxVar.zzh(tZze, this, zzujVar);
            zzwxVar.zzf(tZze);
            if (this.zzd == this.zze) {
                return tZze;
            }
            throw zzvk.zzg();
        } finally {
            this.zze = i10;
        }
    }

    private final <T> T zzac(zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        int iZzX = zzX();
        zzad(iZzX);
        int i10 = this.zzc;
        int i11 = this.zzb + iZzX;
        this.zzc = i11;
        try {
            T tZze = zzwxVar.zze();
            zzwxVar.zzh(tZze, this, zzujVar);
            zzwxVar.zzf(tZze);
            if (this.zzb == i11) {
                return tZze;
            }
            throw zzvk.zzg();
        } finally {
            this.zzc = i10;
        }
    }

    private final void zzad(int i10) throws IOException {
        if (i10 < 0 || i10 > this.zzc - this.zzb) {
            throw zzvk.zzj();
        }
    }

    private final void zzae(int i10) throws IOException {
        if (this.zzb != i10) {
            throw zzvk.zzj();
        }
    }

    private final void zzaf(int i10) throws IOException {
        if ((this.zzd & 7) != i10) {
            throw zzvk.zza();
        }
    }

    private final void zzag(int i10) throws IOException {
        zzad(i10);
        this.zzb += i10;
    }

    private final void zzah(int i10) throws IOException {
        zzad(i10);
        if ((i10 & 3) != 0) {
            throw zzvk.zzg();
        }
    }

    private final void zzai(int i10) throws IOException {
        zzad(i10);
        if ((i10 & 7) != 0) {
            throw zzvk.zzg();
        }
    }

    private final boolean zzaj() {
        return this.zzb == this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzA(List<Double> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzug)) {
            int i12 = this.zzd & 7;
            if (i12 == 1) {
                do {
                    list.add(Double.valueOf(zza()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i13 = this.zzb + iZzX;
            while (this.zzb < i13) {
                list.add(Double.valueOf(Double.longBitsToDouble(zzZ())));
            }
            return;
        }
        zzug zzugVar = (zzug) list;
        int i14 = this.zzd & 7;
        if (i14 == 1) {
            do {
                zzugVar.zze(zza());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i14 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i15 = this.zzb + iZzX2;
        while (this.zzb < i15) {
            zzugVar.zze(Double.longBitsToDouble(zzZ()));
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzB(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zze()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zzX());
            }
            return;
        }
        do {
            zzvaVar.zzh(zze());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzC(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i13 = this.zzb + iZzX;
                while (this.zzb < i13) {
                    list.add(Integer.valueOf(zzW()));
                }
                return;
            }
            if (i12 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzf()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i14 = this.zzd & 7;
        if (i14 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i15 = this.zzb + iZzX2;
            while (this.zzb < i15) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        if (i14 != 5) {
            throw zzvk.zza();
        }
        do {
            zzvaVar.zzh(zzf());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzD(List<Long> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzvz)) {
            int i12 = this.zzd & 7;
            if (i12 == 1) {
                do {
                    list.add(Long.valueOf(zzk()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i13 = this.zzb + iZzX;
            while (this.zzb < i13) {
                list.add(Long.valueOf(zzZ()));
            }
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i14 = this.zzd & 7;
        if (i14 == 1) {
            do {
                zzvzVar.zzf(zzk());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i14 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i15 = this.zzb + iZzX2;
        while (this.zzb < i15) {
            zzvzVar.zzf(zzZ());
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzE(List<Float> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzuq)) {
            int i12 = this.zzd & 7;
            if (i12 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i13 = this.zzb + iZzX;
                while (this.zzb < i13) {
                    list.add(Float.valueOf(Float.intBitsToFloat(zzW())));
                }
                return;
            }
            if (i12 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Float.valueOf(zzb()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzuq zzuqVar = (zzuq) list;
        int i14 = this.zzd & 7;
        if (i14 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i15 = this.zzb + iZzX2;
            while (this.zzb < i15) {
                zzuqVar.zze(Float.intBitsToFloat(zzW()));
            }
            return;
        }
        if (i14 != 5) {
            throw zzvk.zza();
        }
        do {
            zzuqVar.zze(zzb());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzF(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 7) != 3) {
            throw zzvk.zza();
        }
        do {
            list.add(zzab(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == i11);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzG(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 == 0) {
                do {
                    list.add(Integer.valueOf(zzg()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Integer.valueOf(zzX()));
            }
            zzae(iZzX);
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i13 = this.zzd & 7;
        if (i13 == 0) {
            do {
                zzvaVar.zzh(zzg());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i13 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvaVar.zzh(zzX());
        }
        zzae(iZzX2);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzH(List<Long> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzvz)) {
            int i12 = this.zzd & 7;
            if (i12 == 0) {
                do {
                    list.add(Long.valueOf(zzl()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Long.valueOf(zzp()));
            }
            zzae(iZzX);
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i13 = this.zzd & 7;
        if (i13 == 0) {
            do {
                zzvzVar.zzf(zzl());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i13 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvzVar.zzf(zzp());
        }
        zzae(iZzX2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> void zzI(List<T> list, zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        int i10;
        int i11 = this.zzd;
        if ((i11 & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzac(zzwxVar, zzujVar));
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == i11);
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzJ(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 == 2) {
                int iZzX = zzX();
                zzah(iZzX);
                int i13 = this.zzb + iZzX;
                while (this.zzb < i13) {
                    list.add(Integer.valueOf(zzW()));
                }
                return;
            }
            if (i12 != 5) {
                throw zzvk.zza();
            }
            do {
                list.add(Integer.valueOf(zzh()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i14 = this.zzd & 7;
        if (i14 == 2) {
            int iZzX2 = zzX();
            zzah(iZzX2);
            int i15 = this.zzb + iZzX2;
            while (this.zzb < i15) {
                zzvaVar.zzh(zzW());
            }
            return;
        }
        if (i14 != 5) {
            throw zzvk.zza();
        }
        do {
            zzvaVar.zzh(zzh());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzK(List<Long> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzvz)) {
            int i12 = this.zzd & 7;
            if (i12 == 1) {
                do {
                    list.add(Long.valueOf(zzm()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = zzX();
            zzai(iZzX);
            int i13 = this.zzb + iZzX;
            while (this.zzb < i13) {
                list.add(Long.valueOf(zzZ()));
            }
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i14 = this.zzd & 7;
        if (i14 == 1) {
            do {
                zzvzVar.zzf(zzm());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i14 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = zzX();
        zzai(iZzX2);
        int i15 = this.zzb + iZzX2;
        while (this.zzb < i15) {
            zzvzVar.zzf(zzZ());
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzL(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zztj.zzs(zzX())));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzi()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zztj.zzs(zzX()));
            }
            return;
        }
        do {
            zzvaVar.zzh(zzi());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzM(List<Long> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzvz)) {
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Long.valueOf(zztj.zzt(zzp())));
                }
                return;
            }
            do {
                list.add(Long.valueOf(zzn()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvzVar.zzf(zztj.zzt(zzp()));
            }
            return;
        }
        do {
            zzvzVar.zzf(zzn());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzN(List<String> list) throws IOException {
        zzO(list, false);
    }

    public final void zzO(List<String> list, boolean z10) throws IOException {
        int i10;
        int i11;
        if ((this.zzd & 7) != 2) {
            throw zzvk.zza();
        }
        if (!(list instanceof zzvs) || z10) {
            do {
                list.add(zzw(z10));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzvs zzvsVar = (zzvs) list;
        do {
            zzvsVar.zzi(zzq());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzP(List<String> list) throws IOException {
        zzO(list, true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzQ(List<Integer> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzva)) {
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Integer.valueOf(zzX()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(zzj()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzva zzvaVar = (zzva) list;
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzvaVar.zzh(zzX());
            }
            return;
        }
        do {
            zzvaVar.zzh(zzj());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzR(List<Long> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzvz)) {
            int i12 = this.zzd & 7;
            if (i12 == 0) {
                do {
                    list.add(Long.valueOf(zzo()));
                    if (zzaj()) {
                        return;
                    } else {
                        i10 = this.zzb;
                    }
                } while (zzX() == this.zzd);
                this.zzb = i10;
                return;
            }
            if (i12 != 2) {
                throw zzvk.zza();
            }
            int iZzX = this.zzb + zzX();
            while (this.zzb < iZzX) {
                list.add(Long.valueOf(zzp()));
            }
            zzae(iZzX);
            return;
        }
        zzvz zzvzVar = (zzvz) list;
        int i13 = this.zzd & 7;
        if (i13 == 0) {
            do {
                zzvzVar.zzf(zzo());
                if (zzaj()) {
                    return;
                } else {
                    i11 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i11;
            return;
        }
        if (i13 != 2) {
            throw zzvk.zza();
        }
        int iZzX2 = this.zzb + zzX();
        while (this.zzb < iZzX2) {
            zzvzVar.zzf(zzp());
        }
        zzae(iZzX2);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final boolean zzS() throws IOException {
        zzaf(0);
        return zzX() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    @Override // com.google.android.gms.internal.gtm.zzww
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzT() throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.zzaj()
            r1 = 0
            if (r0 != 0) goto L85
            int r0 = r7.zzd
            int r2 = r7.zze
            if (r0 != r2) goto Lf
            goto L85
        Lf:
            r3 = r0 & 7
            r4 = 1
            if (r3 == 0) goto L59
            if (r3 == r4) goto L53
            r1 = 2
            if (r3 == r1) goto L4b
            r1 = 4
            r5 = 3
            if (r3 == r5) goto L29
            r0 = 5
            if (r3 != r0) goto L24
            r7.zzag(r1)
            return r4
        L24:
            com.google.android.gms.internal.gtm.zzvj r0 = com.google.android.gms.internal.gtm.zzvk.zza()
            throw r0
        L29:
            int r0 = r0 >>> r5
            int r0 = r0 << r5
            r0 = r0 | r1
            r7.zze = r0
        L2e:
            int r0 = r7.zzc()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L3d
            boolean r0 = r7.zzT()
            if (r0 != 0) goto L2e
        L3d:
            int r0 = r7.zzd
            int r1 = r7.zze
            if (r0 != r1) goto L46
            r7.zze = r2
            return r4
        L46:
            com.google.android.gms.internal.gtm.zzvk r0 = com.google.android.gms.internal.gtm.zzvk.zzg()
            throw r0
        L4b:
            int r0 = r7.zzX()
            r7.zzag(r0)
            return r4
        L53:
            r0 = 8
            r7.zzag(r0)
            return r4
        L59:
            int r0 = r7.zzc
            int r2 = r7.zzb
            int r0 = r0 - r2
            r3 = 10
            if (r0 < r3) goto L74
            byte[] r0 = r7.zza
            r5 = r1
        L65:
            if (r5 >= r3) goto L74
            int r6 = r2 + 1
            r2 = r0[r2]
            if (r2 < 0) goto L70
            r7.zzb = r6
            goto L7f
        L70:
            int r5 = r5 + 1
            r2 = r6
            goto L65
        L74:
            if (r1 >= r3) goto L80
            byte r0 = r7.zzU()
            if (r0 >= 0) goto L7f
            int r1 = r1 + 1
            goto L74
        L7f:
            return r4
        L80:
            com.google.android.gms.internal.gtm.zzvk r0 = com.google.android.gms.internal.gtm.zzvk.zze()
            throw r0
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzsn.zzT():boolean");
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final double zza() throws IOException {
        zzaf(1);
        return Double.longBitsToDouble(zzY());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final float zzb() throws IOException {
        zzaf(5);
        return Float.intBitsToFloat(zzV());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzc() throws IOException {
        if (zzaj()) {
            return Integer.MAX_VALUE;
        }
        int iZzX = zzX();
        this.zzd = iZzX;
        if (iZzX == this.zze) {
            return Integer.MAX_VALUE;
        }
        return iZzX >>> 3;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zze() throws IOException {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzf() throws IOException {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzg() throws IOException {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzh() throws IOException {
        zzaf(5);
        return zzV();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzi() throws IOException {
        zzaf(0);
        return zztj.zzs(zzX());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final int zzj() throws IOException {
        zzaf(0);
        return zzX();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzk() throws IOException {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzl() throws IOException {
        zzaf(0);
        return zzp();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzm() throws IOException {
        zzaf(1);
        return zzY();
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzn() throws IOException {
        zzaf(0);
        return zztj.zzt(zzp());
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final long zzo() throws IOException {
        zzaf(0);
        return zzp();
    }

    public final long zzp() throws IOException {
        long j10;
        long j11;
        int i10 = this.zzb;
        int i11 = this.zzc;
        if (i11 == i10) {
            throw zzvk.zzj();
        }
        byte[] bArr = this.zza;
        int i12 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            this.zzb = i12;
            return b10;
        }
        if (i11 - i12 < 9) {
            return zzaa();
        }
        int i13 = i10 + 2;
        int i14 = (bArr[i12] << 7) ^ b10;
        if (i14 < 0) {
            j10 = i14 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
        } else {
            int i15 = i10 + 3;
            int i16 = (bArr[i13] << 14) ^ i14;
            if (i16 >= 0) {
                j10 = i16 ^ 16256;
            } else {
                int i17 = i10 + 4;
                int i18 = i16 ^ (bArr[i15] << 21);
                if (i18 < 0) {
                    long j12 = (-2080896) ^ i18;
                    i13 = i17;
                    j10 = j12;
                } else {
                    i15 = i10 + 5;
                    long j13 = ((long) i18) ^ (((long) bArr[i17]) << 28);
                    if (j13 >= 0) {
                        j10 = j13 ^ 266354560;
                    } else {
                        i13 = i10 + 6;
                        long j14 = (((long) bArr[i15]) << 35) ^ j13;
                        if (j14 < 0) {
                            j11 = -34093383808L;
                        } else {
                            int i19 = i10 + 7;
                            long j15 = j14 ^ (((long) bArr[i13]) << 42);
                            if (j15 >= 0) {
                                j10 = j15 ^ 4363953127296L;
                            } else {
                                i13 = i10 + 8;
                                j14 = j15 ^ (((long) bArr[i19]) << 49);
                                if (j14 < 0) {
                                    j11 = -558586000294016L;
                                } else {
                                    i19 = i10 + 9;
                                    long j16 = (j14 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                    if (j16 < 0) {
                                        i13 = i10 + 10;
                                        if (bArr[i19] < 0) {
                                            throw zzvk.zze();
                                        }
                                        j10 = j16;
                                    } else {
                                        j10 = j16;
                                    }
                                }
                            }
                            i13 = i19;
                        }
                        j10 = j14 ^ j11;
                    }
                }
            }
            i13 = i15;
        }
        this.zzb = i13;
        return j10;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final zztd zzq() throws IOException {
        zzaf(2);
        int iZzX = zzX();
        if (iZzX == 0) {
            return zztd.zzb;
        }
        zzad(iZzX);
        zztd zztdVarZzq = zztd.zzq(this.zza, this.zzb, iZzX);
        this.zzb += iZzX;
        return zztdVarZzq;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzr(Class<T> cls, zzuj zzujVar) throws IOException {
        zzaf(3);
        return (T) zzab(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzs(zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        zzaf(3);
        return (T) zzab(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzt(Class<T> cls, zzuj zzujVar) throws IOException {
        zzaf(2);
        return (T) zzac(zzwt.zza().zzb(cls), zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final <T> T zzu(zzwx<T> zzwxVar, zzuj zzujVar) throws IOException {
        zzaf(2);
        return (T) zzac(zzwxVar, zzujVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzv() throws IOException {
        return zzw(false);
    }

    public final String zzw(boolean z10) throws IOException {
        zzaf(2);
        int iZzX = zzX();
        if (iZzX == 0) {
            return "";
        }
        zzad(iZzX);
        if (z10) {
            byte[] bArr = this.zza;
            int i10 = this.zzb;
            if (!zzyd.zzf(bArr, i10, i10 + iZzX)) {
                throw zzvk.zzd();
            }
        }
        String str = new String(this.zza, this.zzb, iZzX, zzvi.zza);
        this.zzb += iZzX;
        return str;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final String zzx() throws IOException {
        return zzw(true);
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzy(List<Boolean> list) throws IOException {
        int i10;
        int i11;
        if (!(list instanceof zzsr)) {
            int i12 = this.zzd & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw zzvk.zza();
                }
                int iZzX = this.zzb + zzX();
                while (this.zzb < iZzX) {
                    list.add(Boolean.valueOf(zzX() != 0));
                }
                zzae(iZzX);
                return;
            }
            do {
                list.add(Boolean.valueOf(zzS()));
                if (zzaj()) {
                    return;
                } else {
                    i10 = this.zzb;
                }
            } while (zzX() == this.zzd);
            this.zzb = i10;
            return;
        }
        zzsr zzsrVar = (zzsr) list;
        int i13 = this.zzd & 7;
        if (i13 != 0) {
            if (i13 != 2) {
                throw zzvk.zza();
            }
            int iZzX2 = this.zzb + zzX();
            while (this.zzb < iZzX2) {
                zzsrVar.zze(zzX() != 0);
            }
            zzae(iZzX2);
            return;
        }
        do {
            zzsrVar.zze(zzS());
            if (zzaj()) {
                return;
            } else {
                i11 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzww
    public final void zzz(List<zztd> list) throws IOException {
        int i10;
        if ((this.zzd & 7) != 2) {
            throw zzvk.zza();
        }
        do {
            list.add(zzq());
            if (zzaj()) {
                return;
            } else {
                i10 = this.zzb;
            }
        } while (zzX() == this.zzd);
        this.zzb = i10;
    }
}
