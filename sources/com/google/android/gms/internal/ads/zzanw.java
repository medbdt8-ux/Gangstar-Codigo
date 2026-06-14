package com.google.android.gms.internal.ads;

import androidx.media3.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzanw {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzem zza = new zzem(0);
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private final zzeg zzb = new zzeg();

    zzanw(int i10) {
    }

    private final int zze(zzadb zzadbVar) {
        byte[] bArr = zzep.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
        this.zzc = true;
        zzadbVar.zzl();
        return 0;
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final int zzb(zzadb zzadbVar, zzaea zzaeaVar, int i10) throws IOException {
        if (i10 <= 0) {
            zze(zzadbVar);
            return 0;
        }
        long j10 = -9223372036854775807L;
        if (!this.zze) {
            long jZzo = zzadbVar.zzo();
            int iMin = (int) Math.min(112800L, jZzo);
            long j11 = jZzo - ((long) iMin);
            if (zzadbVar.zzn() == j11) {
                zzeg zzegVar = this.zzb;
                zzegVar.zza(iMin);
                zzadbVar.zzl();
                zzadbVar.zzi(zzegVar.zzi(), 0, iMin);
                int iZzg = zzegVar.zzg();
                int iZze = zzegVar.zze();
                int i11 = iZze - 188;
                while (true) {
                    if (i11 < iZzg) {
                        break;
                    }
                    byte[] bArrZzi = zzegVar.zzi();
                    int i12 = -4;
                    int i13 = 0;
                    while (true) {
                        if (i12 > 4) {
                            break;
                        }
                        int i14 = (i12 * TsExtractor.TS_PACKET_SIZE) + i11;
                        if (i14 < iZzg || i14 >= iZze || bArrZzi[i14] != 71) {
                            i13 = 0;
                        } else {
                            i13++;
                            if (i13 == 5) {
                                long jZzb = zzaog.zzb(zzegVar, i11, i10);
                                if (jZzb != -9223372036854775807L) {
                                    j10 = jZzb;
                                    break;
                                }
                            }
                        }
                        i12++;
                    }
                    i11--;
                }
                this.zzg = j10;
                this.zze = true;
                return 0;
            }
            zzaeaVar.zza = j11;
        } else {
            if (this.zzg == -9223372036854775807L) {
                zze(zzadbVar);
                return 0;
            }
            if (this.zzd) {
                long j12 = this.zzf;
                if (j12 == -9223372036854775807L) {
                    zze(zzadbVar);
                    return 0;
                }
                zzem zzemVar = this.zza;
                this.zzh = zzemVar.zzf(this.zzg) - zzemVar.zze(j12);
                zze(zzadbVar);
                return 0;
            }
            int iMin2 = (int) Math.min(112800L, zzadbVar.zzo());
            if (zzadbVar.zzn() == 0) {
                zzeg zzegVar2 = this.zzb;
                zzegVar2.zza(iMin2);
                zzadbVar.zzl();
                zzadbVar.zzi(zzegVar2.zzi(), 0, iMin2);
                int iZzg2 = zzegVar2.zzg();
                int iZze2 = zzegVar2.zze();
                while (true) {
                    if (iZzg2 >= iZze2) {
                        break;
                    }
                    if (zzegVar2.zzi()[iZzg2] == 71) {
                        long jZzb2 = zzaog.zzb(zzegVar2, iZzg2, i10);
                        if (jZzb2 != -9223372036854775807L) {
                            j10 = jZzb2;
                            break;
                        }
                    }
                    iZzg2++;
                }
                this.zzf = j10;
                this.zzd = true;
                return 0;
            }
            zzaeaVar.zza = 0L;
        }
        return 1;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final zzem zzd() {
        return this.zza;
    }
}
