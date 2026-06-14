package com.google.android.gms.internal.gtm;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
final class zzpj extends zzph {
    final /* synthetic */ zzpl zze;
    private final zzpi zzf;
    private final List<Integer> zzg;
    private final int zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzpj(zzpl zzplVar, int i10, zzpq zzpqVar, zzpm zzpmVar, List<Integer> list, int i11, @Nullable zzpi zzpiVar, zzgs zzgsVar) {
        super(i10, zzpqVar, zzpmVar, zzgsVar, DefaultClock.getInstance());
        this.zze = zzplVar;
        this.zzf = zzpiVar;
        this.zzg = list;
        this.zzh = i11;
    }

    @Override // com.google.android.gms.internal.gtm.zzph
    protected final void zza(zzps zzpsVar) {
        if (zzpsVar.getStatus() == Status.RESULT_SUCCESS) {
            String strZzd = zzpsVar.zzd();
            zzhl.zzd(strZzd.length() != 0 ? "Container resource successfully loaded from ".concat(strZzd) : new String("Container resource successfully loaded from "));
            if (zzpsVar.zza() == 0) {
                zzpr zzprVarZzb = zzpsVar.zzb();
                if (!zzprVarZzb.zzb().zzg()) {
                    this.zze.zzd(zzpsVar.getStatus(), zzprVarZzb);
                    if (zzprVarZzb.zzd() != null && zzprVarZzb.zzd().length > 0) {
                        this.zze.zzc.zzg(zzprVarZzb.zzb().zzd(), zzprVarZzb.zzd());
                    }
                }
            }
            this.zzf.zza(zzpsVar);
            return;
        }
        String strZzd2 = zzpsVar.zzd();
        String str = true != zzpsVar.getStatus().isSuccess() ? "FAILURE" : "SUCCESS";
        StringBuilder sb2 = new StringBuilder(strZzd2.length() + 54 + str.length());
        sb2.append("Cannot fetch a valid resource from ");
        sb2.append(strZzd2);
        sb2.append(". Response status: ");
        sb2.append(str);
        zzhl.zzd(sb2.toString());
        if (zzpsVar.getStatus().isSuccess()) {
            String strZzd3 = zzpsVar.zzd();
            zzhl.zzd(strZzd3.length() != 0 ? "Response source: ".concat(strZzd3) : new String("Response source: "));
            int length = zzpsVar.zzb().zzd().length;
            StringBuilder sb3 = new StringBuilder(26);
            sb3.append("Response size: ");
            sb3.append(length);
            zzhl.zzd(sb3.toString());
        }
        this.zze.zzb(this.zza, this.zzg, this.zzh + 1, this.zzf, this.zzd);
    }
}
