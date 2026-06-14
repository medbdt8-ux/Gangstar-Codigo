package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmz extends zzjv {
    static String zzb(String str, String str2) throws UnsupportedEncodingException {
        Charset charsetForName = Charset.forName("UTF-8");
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '%') {
                sb2.append(cCharAt);
                i10++;
            } else {
                byte bZzc = zzc(str, i10);
                int i11 = i10 + 3;
                if ((bZzc & 128) != 0) {
                    int i12 = 0;
                    while (((bZzc << i12) & 128) != 0) {
                        i12++;
                    }
                    if (i12 < 2 || i12 > 4) {
                        throw new UnsupportedEncodingException();
                    }
                    byte[] bArr = new byte[i12];
                    bArr[0] = bZzc;
                    for (int i13 = 1; i13 < i12; i13++) {
                        byte bZzc2 = zzc(str, i11);
                        i11 += 3;
                        if ((bZzc2 & 192) != 128) {
                            throw new UnsupportedEncodingException();
                        }
                        bArr[i13] = bZzc2;
                    }
                    CharBuffer charBufferDecode = charsetForName.decode(ByteBuffer.wrap(bArr));
                    if (charBufferDecode.length() != 1 || str2.indexOf(charBufferDecode.charAt(0)) == -1) {
                        sb2.append((CharSequence) charBufferDecode);
                    } else {
                        sb2.append(str.substring(i10, i11));
                    }
                } else if (str2.indexOf(bZzc) == -1) {
                    sb2.append((char) bZzc);
                } else {
                    sb2.append(str.substring(i10, i11));
                }
                i10 = i11;
            }
        }
        return sb2.toString();
    }

    private static byte zzc(String str, int i10) throws UnsupportedEncodingException {
        int i11 = i10 + 3;
        if (i11 > str.length() || str.charAt(i10) != '%') {
            throw new UnsupportedEncodingException();
        }
        String strSubstring = str.substring(i10 + 1, i11);
        if (strSubstring.charAt(0) == '+' || strSubstring.charAt(0) == '-') {
            throw new UnsupportedEncodingException();
        }
        try {
            return (byte) Integer.parseInt(strSubstring, 16);
        } catch (NumberFormatException unused) {
            throw new UnsupportedEncodingException();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        try {
            return new zzrh(zzb(zzju.zzd(zzqwVarArr.length > 0 ? (zzqw) Preconditions.checkNotNull(zzqwVarArr[0]) : zzra.zze), "#;/?:@&=+$,"));
        } catch (UnsupportedEncodingException unused) {
            return zzra.zze;
        }
    }
}
