package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class zzajy extends zzajw {

    @Nullable
    private zzajx zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzaer zzd;

    @Nullable
    private zzaep zze;

    zzajy() {
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final void zza(boolean z10) {
        super.zza(z10);
        if (z10) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final long zzb(zzeg zzegVar) {
        if ((zzegVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        byte b10 = zzegVar.zzi()[0];
        zzajx zzajxVar = this.zza;
        zzajxVar.getClass();
        int i10 = !zzajxVar.zzd[(b10 >> 1) & (255 >>> (8 - zzajxVar.zze))].zza ? zzajxVar.zza.zze : zzajxVar.zza.zzf;
        int i11 = this.zzc ? (this.zzb + i10) / 4 : 0;
        if (zzegVar.zzj() < zzegVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzegVar.zzi(), zzegVar.zze() + 4);
            zzegVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzegVar.zzf(zzegVar.zze() + 4);
        }
        long j10 = i11;
        byte[] bArrZzi = zzegVar.zzi();
        bArrZzi[zzegVar.zze() - 4] = (byte) (j10 & 255);
        bArrZzi[zzegVar.zze() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrZzi[zzegVar.zze() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrZzi[zzegVar.zze() - 1] = (byte) ((j10 >>> 24) & 255);
        this.zzc = true;
        this.zzb = i10;
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final boolean zzc(zzeg zzegVar, long j10, zzaju zzajuVar) throws IOException {
        zzajx zzajxVar;
        int i10;
        int iZzb;
        int i11;
        int i12;
        zzaer zzaerVar;
        long jFloor;
        if (this.zza != null) {
            zzajuVar.zza.getClass();
            return false;
        }
        zzaer zzaerVar2 = this.zzd;
        int i13 = 4;
        if (zzaerVar2 == null) {
            zzaes.zzd(1, zzegVar, false);
            int iZzI = zzegVar.zzI();
            int iZzs = zzegVar.zzs();
            int iZzI2 = zzegVar.zzI();
            int iZzC = zzegVar.zzC();
            int i14 = iZzC <= 0 ? -1 : iZzC;
            int iZzC2 = zzegVar.zzC();
            int i15 = iZzC2 <= 0 ? -1 : iZzC2;
            int iZzC3 = zzegVar.zzC();
            int i16 = iZzC3 <= 0 ? -1 : iZzC3;
            int iZzs2 = zzegVar.zzs();
            this.zzd = new zzaer(iZzI, iZzs, iZzI2, i14, i15, i16, (int) Math.pow(2.0d, iZzs2 & 15), (int) Math.pow(2.0d, (iZzs2 & 240) >> 4), 1 == (zzegVar.zzs() & 1), Arrays.copyOf(zzegVar.zzi(), zzegVar.zze()));
        } else {
            zzaep zzaepVar = this.zze;
            if (zzaepVar == null) {
                this.zze = zzaes.zzb(zzegVar, true, true);
            } else {
                byte[] bArr = new byte[zzegVar.zze()];
                System.arraycopy(zzegVar.zzi(), 0, bArr, 0, zzegVar.zze());
                int i17 = zzaerVar2.zza;
                int i18 = 5;
                zzaes.zzd(5, zzegVar, false);
                int iZzs3 = zzegVar.zzs() + 1;
                zzaeo zzaeoVar = new zzaeo(zzegVar.zzi());
                zzaeoVar.zzc(zzegVar.zzg() * 8);
                int i19 = 0;
                while (true) {
                    int i20 = 2;
                    int i21 = 16;
                    if (i19 >= iZzs3) {
                        zzaer zzaerVar3 = zzaerVar2;
                        int i22 = 6;
                        int iZzb2 = zzaeoVar.zzb(6) + 1;
                        for (int i23 = 0; i23 < iZzb2; i23++) {
                            if (zzaeoVar.zzb(16) != 0) {
                                throw zzat.zzb("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i24 = 1;
                        int iZzb3 = zzaeoVar.zzb(6) + 1;
                        int i25 = 0;
                        while (true) {
                            int i26 = 3;
                            if (i25 < iZzb3) {
                                int iZzb4 = zzaeoVar.zzb(i21);
                                if (iZzb4 == 0) {
                                    i11 = iZzb3;
                                    int i27 = 8;
                                    zzaeoVar.zzc(8);
                                    zzaeoVar.zzc(16);
                                    zzaeoVar.zzc(16);
                                    zzaeoVar.zzc(6);
                                    zzaeoVar.zzc(8);
                                    int iZzb5 = zzaeoVar.zzb(4) + 1;
                                    int i28 = 0;
                                    while (i28 < iZzb5) {
                                        zzaeoVar.zzc(i27);
                                        i28++;
                                        i27 = 8;
                                    }
                                } else {
                                    if (iZzb4 != i24) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzb4).length() + 41);
                                        sb2.append("floor type greater than 1 not decodable: ");
                                        sb2.append(iZzb4);
                                        throw zzat.zzb(sb2.toString(), null);
                                    }
                                    int iZzb6 = zzaeoVar.zzb(i18);
                                    int[] iArr = new int[iZzb6];
                                    int i29 = -1;
                                    for (int i30 = 0; i30 < iZzb6; i30++) {
                                        int iZzb7 = zzaeoVar.zzb(4);
                                        iArr[i30] = iZzb7;
                                        if (iZzb7 > i29) {
                                            i29 = iZzb7;
                                        }
                                    }
                                    int i31 = i29 + 1;
                                    int[] iArr2 = new int[i31];
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        iArr2[i32] = zzaeoVar.zzb(i26) + 1;
                                        int iZzb8 = zzaeoVar.zzb(i20);
                                        if (iZzb8 > 0) {
                                            i12 = 8;
                                            zzaeoVar.zzc(8);
                                        } else {
                                            i12 = 8;
                                        }
                                        int i33 = iZzb3;
                                        int i34 = 0;
                                        for (int i35 = 1; i34 < (i35 << iZzb8); i35 = 1) {
                                            zzaeoVar.zzc(i12);
                                            i34++;
                                            i12 = 8;
                                        }
                                        i32++;
                                        iZzb3 = i33;
                                        i20 = 2;
                                        i26 = 3;
                                    }
                                    i11 = iZzb3;
                                    zzaeoVar.zzc(i20);
                                    int iZzb9 = zzaeoVar.zzb(4);
                                    int i36 = 0;
                                    int i37 = 0;
                                    for (int i38 = 0; i38 < iZzb6; i38++) {
                                        i36 += iArr2[iArr[i38]];
                                        while (i37 < i36) {
                                            zzaeoVar.zzc(iZzb9);
                                            i37++;
                                        }
                                    }
                                }
                                i25++;
                                iZzb3 = i11;
                                i22 = 6;
                                i20 = 2;
                                i21 = 16;
                                i24 = 1;
                                i18 = 5;
                            } else {
                                int i39 = 1;
                                int iZzb10 = zzaeoVar.zzb(i22) + 1;
                                int i40 = 0;
                                while (i40 < iZzb10) {
                                    if (zzaeoVar.zzb(16) > 2) {
                                        throw zzat.zzb("residueType greater than 2 is not decodable", null);
                                    }
                                    zzaeoVar.zzc(24);
                                    zzaeoVar.zzc(24);
                                    zzaeoVar.zzc(24);
                                    int iZzb11 = zzaeoVar.zzb(i22) + i39;
                                    int i41 = 8;
                                    zzaeoVar.zzc(8);
                                    int[] iArr3 = new int[iZzb11];
                                    for (int i42 = 0; i42 < iZzb11; i42++) {
                                        iArr3[i42] = ((zzaeoVar.zza() ? zzaeoVar.zzb(5) : 0) * 8) + zzaeoVar.zzb(3);
                                    }
                                    int i43 = 0;
                                    while (i43 < iZzb11) {
                                        int i44 = 0;
                                        while (i44 < i41) {
                                            if ((iArr3[i43] & (1 << i44)) != 0) {
                                                zzaeoVar.zzc(i41);
                                            }
                                            i44++;
                                            i41 = 8;
                                        }
                                        i43++;
                                        i41 = 8;
                                    }
                                    i40++;
                                    i22 = 6;
                                    i39 = 1;
                                }
                                int iZzb12 = zzaeoVar.zzb(i22) + 1;
                                for (int i45 = 0; i45 < iZzb12; i45++) {
                                    int iZzb13 = zzaeoVar.zzb(16);
                                    if (iZzb13 != 0) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(iZzb13).length() + 41);
                                        sb3.append("mapping type other than 0 not supported: ");
                                        sb3.append(iZzb13);
                                        zzdt.zze("VorbisUtil", sb3.toString());
                                    } else {
                                        if (zzaeoVar.zza()) {
                                            i10 = 1;
                                            iZzb = zzaeoVar.zzb(4) + 1;
                                        } else {
                                            i10 = 1;
                                            iZzb = 1;
                                        }
                                        if (zzaeoVar.zza()) {
                                            int iZzb14 = zzaeoVar.zzb(8) + i10;
                                            for (int i46 = 0; i46 < iZzb14; i46++) {
                                                int i47 = i17 - 1;
                                                zzaeoVar.zzc(zzaes.zza(i47));
                                                zzaeoVar.zzc(zzaes.zza(i47));
                                            }
                                        }
                                        if (zzaeoVar.zzb(2) != 0) {
                                            throw zzat.zzb("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i48 = 0; i48 < i17; i48++) {
                                                zzaeoVar.zzc(4);
                                            }
                                        }
                                        for (int i49 = 0; i49 < iZzb; i49++) {
                                            zzaeoVar.zzc(8);
                                            zzaeoVar.zzc(8);
                                            zzaeoVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb15 = zzaeoVar.zzb(6);
                                int i50 = iZzb15 + 1;
                                zzaeq[] zzaeqVarArr = new zzaeq[i50];
                                for (int i51 = 0; i51 < i50; i51++) {
                                    zzaeqVarArr[i51] = new zzaeq(zzaeoVar.zza(), zzaeoVar.zzb(16), zzaeoVar.zzb(16), zzaeoVar.zzb(8));
                                }
                                if (!zzaeoVar.zza()) {
                                    throw zzat.zzb("framing bit after modes not set as expected", null);
                                }
                                zzajxVar = new zzajx(zzaerVar3, zzaepVar, bArr, zzaeqVarArr, zzaes.zza(iZzb15));
                            }
                        }
                    } else {
                        if (zzaeoVar.zzb(24) != 5653314) {
                            int iZzd = zzaeoVar.zzd();
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzd).length() + 55);
                            sb4.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb4.append(iZzd);
                            throw zzat.zzb(sb4.toString(), null);
                        }
                        int iZzb16 = zzaeoVar.zzb(16);
                        int iZzb17 = zzaeoVar.zzb(24);
                        if (zzaeoVar.zza()) {
                            zzaeoVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzaeoVar.zzb(zzaes.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZza = zzaeoVar.zza();
                            for (int i52 = 0; i52 < iZzb17; i52++) {
                                if (!zZza) {
                                    zzaeoVar.zzc(5);
                                } else if (zzaeoVar.zza()) {
                                    zzaeoVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzaeoVar.zzb(i13);
                        if (iZzb19 > 2) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(iZzb19).length() + 42);
                            sb5.append("lookup type greater than 2 not decodable: ");
                            sb5.append(iZzb19);
                            throw zzat.zzb(sb5.toString(), null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzaerVar = zzaerVar2;
                            }
                            i19++;
                            zzaerVar2 = zzaerVar;
                            i13 = 4;
                        } else {
                            i20 = iZzb19;
                        }
                        zzaeoVar.zzc(32);
                        zzaeoVar.zzc(32);
                        int iZzb20 = zzaeoVar.zzb(i13) + 1;
                        zzaeoVar.zzc(1);
                        if (i20 != 1) {
                            zzaerVar = zzaerVar2;
                            jFloor = ((long) iZzb16) * ((long) iZzb17);
                        } else if (iZzb16 != 0) {
                            zzaerVar = zzaerVar2;
                            jFloor = (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16)));
                        } else {
                            zzaerVar = zzaerVar2;
                            jFloor = 0;
                        }
                        zzaeoVar.zzc((int) (jFloor * ((long) iZzb20)));
                        i19++;
                        zzaerVar2 = zzaerVar;
                        i13 = 4;
                    }
                }
            }
        }
        zzajxVar = null;
        this.zza = zzajxVar;
        if (zzajxVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        zzaer zzaerVar4 = zzajxVar.zza;
        arrayList.add(zzaerVar4.zzg);
        arrayList.add(zzajxVar.zzc);
        zzap zzapVarZzc = zzaes.zzc(zzgpe.zzr(zzajxVar.zzb.zza));
        zzt zztVar = new zzt();
        zztVar.zzl(MimeTypes.AUDIO_OGG);
        zztVar.zzm("audio/vorbis");
        zztVar.zzh(zzaerVar4.zzd);
        zztVar.zzi(zzaerVar4.zzc);
        zztVar.zzE(zzaerVar4.zza);
        zztVar.zzF(zzaerVar4.zzb);
        zztVar.zzp(arrayList);
        zztVar.zzk(zzapVarZzc);
        zzajuVar.zza = zztVar.zzM();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final void zzj(long j10) {
        super.zzj(j10);
        this.zzc = j10 != 0;
        zzaer zzaerVar = this.zzd;
        this.zzb = zzaerVar != null ? zzaerVar.zze : 0;
    }
}
