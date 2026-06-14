package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmo extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0 && length <= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        if (length == 1) {
            return new zzrh(strZzk);
        }
        String strZzd = zzju.zzd(zzqwVarArr[1]);
        zzqw<?> zzqwVarZzd = length < 3 ? zzra.zze : zzqwVarArr[2];
        int iIndexOf = strZzk.indexOf(strZzd);
        if (iIndexOf == -1) {
            return new zzrh(strZzk);
        }
        if (zzqwVarZzd instanceof zzqz) {
            zzqwVarZzd = ((zzqz) zzqwVarZzd).zzi().zzd(zzibVar, new zzrh(strZzd), new zzqy(Double.valueOf(iIndexOf)), new zzrh(strZzk));
        }
        String strZzd2 = zzju.zzd(zzqwVarZzd);
        String strSubstring = strZzk.substring(0, iIndexOf);
        String strSubstring2 = strZzk.substring(iIndexOf + strZzd.length());
        StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzd2).length() + String.valueOf(strSubstring2).length());
        sb2.append(strSubstring);
        sb2.append(strZzd2);
        sb2.append(strSubstring2);
        return new zzrh(sb2.toString());
    }
}
