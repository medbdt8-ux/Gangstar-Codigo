package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public final class zznz extends zzjv {
    private static final Pattern zza = Pattern.compile("(.+)/(.+)/(.+)");

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length >= 3);
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzrh);
        String strZzd = zzju.zzd(zzqwVarArr[0]);
        String strZzd2 = zzju.zzd(zzqwVarArr[1]);
        String strZzd3 = zzju.zzd(zzqwVarArr[2]);
        String strZzd4 = length < 4 ? "AES/CBC/NoPadding" : zzju.zzd(zzqwVarArr[3]);
        Matcher matcher = zza.matcher(strZzd4);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(strZzd4);
            throw new RuntimeException(strValueOf.length() != 0 ? "Encrypt: invalid transformation:".concat(strValueOf) : new String("Encrypt: invalid transformation:"));
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(strZzd2.getBytes(), matcher.group(1));
        IvParameterSpec ivParameterSpec = new IvParameterSpec(strZzd3.getBytes());
        try {
            Cipher cipher = Cipher.getInstance(strZzd4);
            if (strZzd == null || strZzd.length() == 0) {
                throw new RuntimeException("Encrypt: empty input string");
            }
            try {
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return new zzrh(zzgf.zza(cipher.doFinal(strZzd.getBytes())));
            } catch (Exception e10) {
                String strValueOf2 = String.valueOf(e10.getMessage());
                throw new RuntimeException(strValueOf2.length() != 0 ? "Encrypt: ".concat(strValueOf2) : new String("Encrypt: "));
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            String strValueOf3 = String.valueOf(strZzd4);
            throw new RuntimeException(strValueOf3.length() != 0 ? "Encrypt: invalid transformation:".concat(strValueOf3) : new String("Encrypt: invalid transformation:"));
        }
    }
}
