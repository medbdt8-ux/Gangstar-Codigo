package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzom extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        zzqw<?> zzqwVar2;
        int i10 = 1;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length >= 2);
        zzqw<?> zzqwVar3 = zzqwVarArr[0];
        zzra zzraVar = zzra.zze;
        if (zzqwVar3 == zzraVar || zzqwVarArr[1] == zzraVar) {
            return zzraVar;
        }
        String strZzd = zzju.zzd(zzqwVar3);
        String strZzd2 = zzju.zzd(zzqwVarArr[1]);
        int i11 = 64;
        if (length > 2 && (zzqwVar2 = zzqwVarArr[2]) != zzraVar && zzju.zzg(zzqwVar2)) {
            i11 = 66;
        }
        if (length > 3 && (zzqwVar = zzqwVarArr[3]) != zzraVar) {
            if (!(zzqwVar instanceof zzqy)) {
                return zzraVar;
            }
            double dZza = zzju.zza(zzqwVar);
            if (Double.isInfinite(dZza) || dZza < 0.0d) {
                return zzraVar;
            }
            i10 = (int) dZza;
        }
        try {
            Matcher matcher = Pattern.compile(strZzd2, i11).matcher(strZzd);
            String strGroup = null;
            if (matcher.find() && matcher.groupCount() >= i10) {
                strGroup = matcher.group(i10);
            }
            return strGroup == null ? zzraVar : new zzrh(strGroup);
        } catch (PatternSyntaxException unused) {
            return zzra.zze;
        }
    }
}
