package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzoy extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z10 = true;
        } else if (length == 3) {
            z10 = true;
            length = 3;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        String strZzd = zzju.zzd(zzqwVarArr[0]);
        String strZzd2 = zzju.zzd(zzqwVarArr[1]);
        int i10 = 64;
        if (length >= 3 && "true".equalsIgnoreCase(zzju.zzd(zzqwVarArr[2]))) {
            i10 = 66;
        }
        try {
            return new zzqx(Boolean.valueOf(Pattern.compile(strZzd2, i10).matcher(strZzd).find()));
        } catch (PatternSyntaxException unused) {
            return new zzqx(Boolean.FALSE);
        }
    }
}
