package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import androidx.media3.extractor.mp4.Sniffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaje {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    @Nullable
    public static zzaeh zza(zzadb zzadbVar) throws IOException {
        return zzc(zzadbVar, true, false);
    }

    @Nullable
    public static zzaeh zzb(zzadb zzadbVar, boolean z10) throws IOException {
        return zzc(zzadbVar, false, z10);
    }

    @Nullable
    private static zzaeh zzc(zzadb zzadbVar, boolean z10, boolean z11) throws IOException {
        zzeg zzegVar;
        int i10;
        long j10;
        zzeg zzegVar2;
        int i11;
        boolean z12;
        int[] iArr;
        long jZzo = zzadbVar.zzo();
        long j11 = -1;
        long j12 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (jZzo != -1 && jZzo <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j12 = jZzo;
        }
        zzeg zzegVar3 = new zzeg(64);
        int i12 = (int) j12;
        int i13 = 0;
        int i14 = 0;
        boolean z13 = false;
        while (i14 < i12) {
            zzegVar3.zza(8);
            if (!zzadbVar.zzh(zzegVar3.zzi(), i13, 8, true)) {
                break;
            }
            long jZzz = zzegVar3.zzz();
            int iZzB = zzegVar3.zzB();
            if (jZzz == 1) {
                zzadbVar.zzi(zzegVar3.zzi(), 8, 8);
                i10 = 16;
                zzegVar3.zzf(16);
                jZzz = zzegVar3.zzD();
                zzegVar = zzegVar3;
            } else {
                if (jZzz == 0) {
                    long jZzo2 = zzadbVar.zzo();
                    if (jZzo2 != j11) {
                        jZzz = (jZzo2 - zzadbVar.zzm()) + 8;
                    }
                }
                zzegVar = zzegVar3;
                i10 = 8;
            }
            long j13 = jZzz;
            long j14 = i10;
            if (j13 < j14) {
                if (iZzB == 1718773093) {
                    if (i10 == 8) {
                        iZzB = 1718773093;
                        j13 = 8;
                    } else {
                        iZzB = 1718773093;
                    }
                }
                return new zzahy(iZzB, j13, i10);
            }
            i14 += i10;
            if (iZzB == 1836019574) {
                i12 += (int) j13;
                if (jZzo != -1 && i12 > jZzo) {
                    i12 = (int) jZzo;
                }
                zzegVar3 = zzegVar;
                j11 = -1;
                i13 = 0;
            } else {
                if (iZzB == 1953653099 || iZzB == 1835297121 || iZzB == 1835626086) {
                    j10 = jZzo;
                    zzegVar2 = zzegVar;
                    i11 = 0;
                } else {
                    if (iZzB == 1836019558 || iZzB == 1836475768) {
                        i13 = 1;
                        break;
                    }
                    z13 |= !(iZzB != 1835295092);
                    if (iZzB == 1937007212) {
                        if (j13 > 1000000) {
                            i13 = 0;
                            break;
                        }
                        iZzB = 1937007212;
                    }
                    j10 = jZzo;
                    if ((((long) i14) + j13) - j14 >= i12) {
                        i13 = 0;
                        break;
                    }
                    int i15 = (int) (j13 - j14);
                    i14 += i15;
                    if (iZzB != 1718909296) {
                        zzegVar2 = zzegVar;
                        i11 = 0;
                        if (i15 != 0) {
                            zzadbVar.zzk(i15);
                        }
                    } else {
                        if (i15 < 8) {
                            return new zzahy(Atom.TYPE_ftyp, i15, 8);
                        }
                        zzegVar2 = zzegVar;
                        zzegVar2.zza(i15);
                        i11 = 0;
                        zzadbVar.zzi(zzegVar2.zzi(), 0, i15);
                        int iZzB2 = zzegVar2.zzB();
                        boolean zZzd = zzd(iZzB2, z11) | z13;
                        zzegVar2.zzk(4);
                        int iZzd = zzegVar2.zzd() / 4;
                        if (!zZzd && iZzd > 0) {
                            iArr = new int[iZzd];
                            int i16 = 0;
                            while (true) {
                                if (i16 >= iZzd) {
                                    z12 = zZzd;
                                    break;
                                }
                                int iZzB3 = zzegVar2.zzB();
                                iArr[i16] = iZzB3;
                                if (zzd(iZzB3, z11)) {
                                    z12 = true;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            z12 = zZzd;
                            iArr = null;
                        }
                        if (!z12) {
                            return new zzajj(iZzB2, iArr);
                        }
                        z13 = z12;
                    }
                }
                zzegVar3 = zzegVar2;
                i13 = i11;
                jZzo = j10;
                j11 = -1;
            }
        }
        if (!z13) {
            return zzaja.zza;
        }
        if (z10 != i13) {
            return i13 != 0 ? zzais.zza : zzais.zzb;
        }
        return null;
    }

    private static boolean zzd(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579) {
            if (z10) {
                return true;
            }
            i10 = 1751476579;
        }
        int[] iArr = zza;
        for (int i11 = 0; i11 < 29; i11++) {
            if (iArr[i11] == i10) {
                return true;
            }
        }
        return false;
    }
}
