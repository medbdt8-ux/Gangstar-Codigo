package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzoc extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        byte[] bArrZzb;
        zzqw<?> zzqwVar;
        zzqw<?> zzqwVar2;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        zzqw<?> zzqwVar3 = zzqwVarArr[0];
        zzra zzraVar = zzra.zze;
        if (zzqwVar3 == zzraVar) {
            return zzraVar;
        }
        String strZzd = zzju.zzd(zzqwVar3);
        String strZzd2 = SameMD5.TAG;
        if (length > 1 && (zzqwVar2 = zzqwVarArr[1]) != zzraVar) {
            strZzd2 = zzju.zzd(zzqwVar2);
        }
        String strZzd3 = (length <= 2 || (zzqwVar = zzqwVarArr[2]) == zzraVar) ? "text" : zzju.zzd(zzqwVar);
        if ("text".equals(strZzd3)) {
            bArrZzb = strZzd.getBytes();
        } else {
            if (!"base16".equals(strZzd3)) {
                String strValueOf = String.valueOf(strZzd3);
                throw new RuntimeException(strValueOf.length() != 0 ? "Hash: Unknown input format: ".concat(strValueOf) : new String("Hash: Unknown input format: "));
            }
            bArrZzb = zzgf.zzb(strZzd);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(strZzd2);
            messageDigest.update(bArrZzb);
            return new zzrh(zzgf.zza(messageDigest.digest()));
        } catch (NoSuchAlgorithmException e10) {
            String strValueOf2 = String.valueOf(strZzd2);
            throw new RuntimeException(strValueOf2.length() != 0 ? "Hash: Unknown algorithm: ".concat(strValueOf2) : new String("Hash: Unknown algorithm: "), e10);
        }
    }
}
