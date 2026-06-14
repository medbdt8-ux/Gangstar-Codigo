package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class zzof implements zzjt {
    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 0);
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return new zzrh("");
        }
        String language = locale.getLanguage();
        return language == null ? new zzrh("") : new zzrh(language.toLowerCase());
    }
}
