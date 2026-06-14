package com.google.android.gms.internal.gtm;

import com.tapjoy.TJAdUnitConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzjs extends zzjv {
    private zzib zza = null;
    private final String zzb;
    private final List<String> zzc;
    private final List<zzrf> zzd;

    public zzjs(zzib zzibVar, String str, List<String> list, List<zzrf> list2) {
        this.zzb = str;
        this.zzc = list;
        this.zzd = list2;
    }

    public final String toString() {
        String str = this.zzb;
        String string = this.zzc.toString();
        String string2 = this.zzd.toString();
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 26 + String.valueOf(string).length() + String.valueOf(string2).length());
        sb2.append(str);
        sb2.append("\n\tparams: ");
        sb2.append(string);
        sb2.append("\n\t: statements: ");
        sb2.append(string2);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    public final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzib zzibVarZza;
        Iterator<zzrf> it;
        try {
            zzibVarZza = this.zza.zza();
            for (int i10 = 0; i10 < this.zzc.size(); i10++) {
                if (zzqwVarArr.length > i10) {
                    zzibVarZza.zzc(this.zzc.get(i10), zzqwVarArr[i10]);
                } else {
                    zzibVarZza.zzc(this.zzc.get(i10), zzra.zze);
                }
            }
            zzibVarZza.zzc(TJAdUnitConstants.String.ARGUMENTS, new zzrd(Arrays.asList(zzqwVarArr)));
            it = this.zzd.iterator();
        } catch (RuntimeException e10) {
            String str = this.zzb;
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 33 + String.valueOf(message).length());
            sb2.append("Internal error - Function call: ");
            sb2.append(str);
            sb2.append("\n");
            sb2.append(message);
            zzhl.zza(sb2.toString());
        }
        while (it.hasNext()) {
            zzqw zzqwVarZzd = zzri.zzd(zzibVarZza, it.next());
            if (zzqwVarZzd instanceof zzra) {
                zzra zzraVar = (zzra) zzqwVarZzd;
                if (zzraVar.zzj()) {
                    return zzraVar.zzi();
                }
                return zzra.zze;
            }
        }
        return zzra.zze;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final void zzc(zzib zzibVar) {
        this.zza = zzibVar;
    }
}
