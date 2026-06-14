package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzami implements zzada {
    private final zzamj zza = new zzamj(null, 0, MimeTypes.AUDIO_AC4);
    private final zzeg zzb = new zzeg(16384);
    private boolean zzc;

    static {
        int i10 = zzamh.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final boolean zza(zzadb zzadbVar) throws IOException {
        int i10;
        boolean z10 = true;
        zzeg zzegVar = new zzeg(10);
        int i11 = 0;
        while (true) {
            zzacr zzacrVar = (zzacr) zzadbVar;
            zzacrVar.zzh(zzegVar.zzi(), 0, 10, false);
            zzegVar.zzh(0);
            if (zzegVar.zzx() != 4801587) {
                break;
            }
            zzegVar.zzk(3);
            int iZzG = zzegVar.zzG();
            i11 += iZzG + 10;
            zzacrVar.zzj(iZzG, false);
            z10 = true;
        }
        zzadbVar.zzl();
        zzacr zzacrVar2 = (zzacr) zzadbVar;
        zzacrVar2.zzj(i11, false);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            int i14 = 7;
            zzacrVar2.zzh(zzegVar.zzi(), 0, 7, false);
            zzegVar.zzh(0);
            int iZzt = zzegVar.zzt();
            if (iZzt == 44096 || iZzt == 44097) {
                i12 += z10 ? 1 : 0;
                if (i12 >= 4) {
                    return z10;
                }
                byte[] bArrZzi = zzegVar.zzi();
                int i15 = zzace.zza;
                if (bArrZzi.length < 7) {
                    i10 = -1;
                } else {
                    int i16 = (bArrZzi[3] & 255) | ((bArrZzi[2] & 255) << 8);
                    if (i16 == 65535) {
                        i16 = ((bArrZzi[4] & 255) << 16) | ((bArrZzi[5] & 255) << 8) | (bArrZzi[6] & 255);
                    } else {
                        i14 = 4;
                    }
                    if (iZzt == 44097) {
                        i14 += 2;
                    }
                    i10 = i16 + i14;
                }
                if (i10 == -1) {
                    return false;
                }
                zzacrVar2.zzj(i10 - 7, false);
                z10 = true;
            } else {
                zzadbVar.zzl();
                i13 += z10 ? 1 : 0;
                if (i13 - i11 >= 8192) {
                    return false;
                }
                zzacrVar2.zzj(i13, false);
                i12 = 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zzc(zzadd zzaddVar) {
        this.zza.zzb(zzaddVar, new zzaoe(Integer.MIN_VALUE, 0, 1));
        zzaddVar.zzv();
        zzaddVar.zzw(new zzaec(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final int zzd(zzadb zzadbVar, zzaea zzaeaVar) throws IOException {
        zzeg zzegVar = this.zzb;
        int iZza = zzadbVar.zza(zzegVar.zzi(), 0, 16384);
        if (iZza == -1) {
            return -1;
        }
        zzegVar.zzh(0);
        zzegVar.zzf(iZza);
        if (!this.zzc) {
            this.zza.zzc(0L, 4);
            this.zzc = true;
        }
        this.zza.zzd(zzegVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzada
    public final void zze(long j10, long j11) {
        this.zzc = false;
        this.zza.zza();
    }
}
