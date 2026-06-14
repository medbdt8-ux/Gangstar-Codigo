package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzadi {
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zza(com.google.android.gms.internal.ads.zzeg r24, com.google.android.gms.internal.ads.zzadn r25, int r26, com.google.android.gms.internal.ads.zzadh r27) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadi.zza(com.google.android.gms.internal.ads.zzeg, com.google.android.gms.internal.ads.zzadn, int, com.google.android.gms.internal.ads.zzadh):boolean");
    }

    public static long zzb(zzadb zzadbVar, zzadn zzadnVar) throws IOException {
        zzadbVar.zzl();
        zzadbVar.zzk(1);
        byte[] bArr = new byte[1];
        zzadbVar.zzi(bArr, 0, 1);
        int i10 = bArr[0] & 1;
        boolean z10 = 1 == i10;
        zzadbVar.zzk(2);
        int i11 = 1 != i10 ? 6 : 7;
        zzeg zzegVar = new zzeg(i11);
        zzegVar.zzf(zzade.zzb(zzadbVar, zzegVar.zzi(), 0, i11));
        zzadbVar.zzl();
        zzadh zzadhVar = new zzadh();
        if (zzd(zzegVar, zzadnVar, z10, zzadhVar)) {
            return zzadhVar.zza;
        }
        throw zzat.zzb(null, null);
    }

    public static int zzc(zzeg zzegVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return zzegVar.zzs() + 1;
            case 7:
                return zzegVar.zzt() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }

    private static boolean zzd(zzeg zzegVar, zzadn zzadnVar, boolean z10, zzadh zzadhVar) {
        try {
            long jZzO = zzegVar.zzO();
            if (!z10) {
                jZzO *= (long) zzadnVar.zzb;
            }
            long j10 = zzadnVar.zzj;
            if (j10 != 0 && jZzO > j10) {
                return false;
            }
            zzadhVar.zza = jZzO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
