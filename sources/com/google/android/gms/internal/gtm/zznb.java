package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class zznb extends zzjv {
    static String zzb(String str, String str2) throws UnsupportedEncodingException {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        Charset charsetForName = Charset.forName("UTF-8");
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (str2.indexOf(cCharAt) != -1) {
                sb2.append(cCharAt);
                i11++;
            } else {
                if (Character.isHighSurrogate(cCharAt)) {
                    int i12 = i11 + 1;
                    if (i12 >= str.length()) {
                        throw new UnsupportedEncodingException();
                    }
                    if (!Character.isLowSurrogate(str.charAt(i12))) {
                        throw new UnsupportedEncodingException();
                    }
                    i10 = 2;
                } else {
                    i10 = 1;
                }
                int i13 = i10 + i11;
                byte[] bytes = str.substring(i11, i13).getBytes(charsetForName);
                for (int i14 = 0; i14 < bytes.length; i14++) {
                    sb2.append("%");
                    sb2.append(Character.toUpperCase(Character.forDigit((bytes[i14] >> 4) & 15, 16)));
                    sb2.append(Character.toUpperCase(Character.forDigit(bytes[i14] & 15, 16)));
                }
                i11 = i13;
            }
        }
        return sb2.toString().replaceAll(" ", "%20");
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        try {
            return new zzrh(zzb(zzju.zzd(zzqwVarArr.length > 0 ? (zzqw) Preconditions.checkNotNull(zzqwVarArr[0]) : zzra.zze), "#;/?:@&=+$,abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_.!~*'()0123456789"));
        } catch (UnsupportedEncodingException unused) {
            return zzra.zze;
        }
    }
}
