package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzacf {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final float zzk;

    @Nullable
    public final String zzl;

    private zzacf(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, @Nullable String str) {
        this.zza = list;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = i14;
        this.zzg = i15;
        this.zzh = i16;
        this.zzi = i17;
        this.zzj = i18;
        this.zzk = f10;
        this.zzl = str;
    }

    public static zzacf zza(zzeg zzegVar) throws zzat {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String strZza;
        float f10;
        try {
            zzegVar.zzk(4);
            int iZzs = (zzegVar.zzs() & 3) + 1;
            if (iZzs == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzs2 = zzegVar.zzs() & 31;
            for (int i18 = 0; i18 < iZzs2; i18++) {
                arrayList.add(zzb(zzegVar));
            }
            int iZzs3 = zzegVar.zzs();
            for (int i19 = 0; i19 < iZzs3; i19++) {
                arrayList.add(zzb(zzegVar));
            }
            if (iZzs2 > 0) {
                byte[] bArr = (byte[]) arrayList.get(0);
                byte[] bArr2 = (byte[]) arrayList.get(0);
                byte[] bArr3 = zzfm.zza;
                zzfl zzflVarZzd = zzfm.zzd(bArr2, 5, bArr.length);
                int i20 = zzflVarZzd.zze;
                int i21 = zzflVarZzd.zzf;
                int i22 = zzflVarZzd.zzh + 8;
                int i23 = zzflVarZzd.zzi + 8;
                int i24 = zzflVarZzd.zzj;
                int i25 = zzflVarZzd.zzk;
                int i26 = zzflVarZzd.zzl;
                int i27 = zzflVarZzd.zzm;
                float f11 = zzflVarZzd.zzg;
                strZza = zzdd.zza(zzflVarZzd.zza, zzflVarZzd.zzb, zzflVarZzd.zzc);
                i16 = i26;
                i17 = i27;
                f10 = f11;
                i13 = i23;
                i14 = i24;
                i15 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = -1;
                i16 = -1;
                i17 = 16;
                strZza = null;
                f10 = 1.0f;
            }
            return new zzacf(arrayList, iZzs, i10, i11, i12, i13, i14, i15, i16, i17, f10, strZza);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw zzat.zzb("Error parsing AVC config", e10);
        }
    }

    private static byte[] zzb(zzeg zzegVar) {
        int iZzt = zzegVar.zzt();
        int iZzg = zzegVar.zzg();
        zzegVar.zzk(iZzt);
        return zzdd.zzf(zzegVar.zzi(), iZzg, iZzt);
    }
}
