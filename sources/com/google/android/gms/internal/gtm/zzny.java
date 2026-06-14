package com.google.android.gms.internal.gtm;

import android.util.Base64;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class zzny extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        byte[] bArrDecode;
        String strEncodeToString;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        String strZzd = zzju.zzd(zzqwVarArr[0]);
        String strZzd2 = length > 1 ? zzju.zzd(zzqwVarArr[1]) : "text";
        int i10 = 2;
        String strZzd3 = length > 2 ? zzju.zzd(zzqwVarArr[2]) : "base16";
        if (length > 3 && zzju.zzg(zzqwVarArr[3])) {
            i10 = 3;
        }
        try {
            if ("text".equals(strZzd2)) {
                bArrDecode = strZzd.getBytes();
            } else if ("base16".equals(strZzd2)) {
                bArrDecode = zzgf.zzb(strZzd);
            } else if ("base64".equals(strZzd2)) {
                bArrDecode = Base64.decode(strZzd, i10);
            } else {
                if (!"base64url".equals(strZzd2)) {
                    String strValueOf = String.valueOf(strZzd2);
                    throw new UnsupportedOperationException(strValueOf.length() != 0 ? "Encode: unknown input format: ".concat(strValueOf) : new String("Encode: unknown input format: "));
                }
                bArrDecode = Base64.decode(strZzd, i10 | 8);
            }
            if ("base16".equals(strZzd3)) {
                strEncodeToString = zzgf.zza(bArrDecode);
            } else if ("base64".equals(strZzd3)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i10);
            } else {
                if (!"base64url".equals(strZzd3)) {
                    String strValueOf2 = String.valueOf(strZzd3);
                    throw new RuntimeException(strValueOf2.length() != 0 ? "Encode: unknown output format: ".concat(strValueOf2) : new String("Encode: unknown output format: "));
                }
                strEncodeToString = Base64.encodeToString(bArrDecode, i10 | 8);
            }
            return new zzrh(strEncodeToString);
        } catch (IllegalArgumentException unused) {
            String strValueOf3 = String.valueOf(strZzd2);
            throw new RuntimeException(strValueOf3.length() != 0 ? "Encode: invalid input:".concat(strValueOf3) : new String("Encode: invalid input:"));
        }
    }
}
