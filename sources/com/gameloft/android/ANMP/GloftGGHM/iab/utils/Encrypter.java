package com.gameloft.android.ANMP.GloftGGHM.iab.utils;

import com.applovin.shadow.okio.Utf8;
import com.gameloft.android.ANMP.GloftGGHM.iab.common.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class Encrypter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Encrypter f19947b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19948a = c();

    private Encrypter() {
    }

    private byte a(byte b10) {
        int i10;
        if (b10 < 26) {
            i10 = b10 + 97;
        } else if (b10 < 52) {
            i10 = b10 + 39;
        } else {
            if (b10 >= 62) {
                return b10 == 62 ? (byte) 95 : (byte) 45;
            }
            i10 = b10 - 4;
        }
        return (byte) i10;
    }

    private byte b(byte b10) {
        if (b10 == 45) {
            return Utf8.REPLACEMENT_BYTE;
        }
        if (b10 == 95) {
            return (byte) 62;
        }
        return (byte) (b10 < 58 ? b10 + 4 : b10 < 91 ? b10 - 39 : b10 - 97);
    }

    private String c() {
        byte[] bArr = new byte[25];
        byte[] bArr2 = {-48, -37, 4, 31, -39, -27, 52, -36, 41, 13, -32, 32, -35, 20, 5, 11, -8, -33, -5, -9, 5, -6, -4, 0, 0};
        bArr[0] = 118;
        for (int i10 = 1; i10 < 24; i10++) {
            bArr[i10] = (byte) (bArr[i10 - 1] + bArr2[i10]);
        }
        return new String(bArr, 0, 24);
    }

    public static Encrypter getInstance() {
        if (f19947b == null) {
            f19947b = new Encrypter();
        }
        return f19947b;
    }

    public String Blob2String(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        int i10 = 8;
        int length = (str.length() * 6) / 8;
        int i11 = length + 1;
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = 0;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < str.length(); i14++) {
            byte b10 = b(bytes[i14]);
            bArr[i13] = (byte) (bArr[i13] | (b10 << (8 - i10)));
            if (i10 > 6) {
                i10 -= 6;
            } else if (i13 < length - 1) {
                i13++;
                bArr[i13] = (byte) ((b10 >> i10) | bArr[i13]);
                i10 += 2;
            }
        }
        return new String(bArr, 0, i11).trim();
    }

    public String PadString(String str) {
        int length = 16 - (str.length() % 16);
        if (length <= 0 || length >= 16) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + length);
        stringBuffer.insert(0, str);
        while (length > 0) {
            stringBuffer.append(" ");
            length--;
        }
        return stringBuffer.toString();
    }

    public String String2Blob(String str) {
        byte[] bytes = str.getBytes();
        int i10 = 8;
        int length = (str.length() * 8) / 6;
        int i11 = (str.length() * 8) % 6 != 0 ? length + 2 : length + 1;
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = 0;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < str.length()) {
            byte b10 = (byte) (((byte) (bytes[i13] & 127)) >> (8 - i10));
            if (i10 < 6) {
                i13++;
                if (i13 < str.length()) {
                    b10 = (byte) (b10 | (bytes[i13] << i10));
                    i10 += 2;
                }
            } else {
                i10 -= 6;
            }
            bArr[i14] = a((byte) (b10 & Utf8.REPLACEMENT_BYTE));
            i14++;
        }
        return new String(bArr, 0, i14);
    }

    public String crypt(String str) {
        byte[] bArrDoFinal;
        try {
            String strPadString = PadString(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(this.f19948a), "ECB");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, secretKeySpec);
            bArrDoFinal = cipher.doFinal(strPadString.getBytes());
        } catch (Exception unused) {
            bArrDoFinal = null;
        }
        return new String(Base64.encode(bArrDoFinal));
    }

    public String decrypt(String str) {
        byte[] bArrDoFinal;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(this.f19948a), "ECB");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            bArrDoFinal = cipher.doFinal(Base64.decode(str));
        } catch (Exception unused) {
            bArrDoFinal = null;
        }
        return new String(bArrDoFinal);
    }
}
