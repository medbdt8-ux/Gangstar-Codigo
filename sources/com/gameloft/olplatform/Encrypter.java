package com.gameloft.olplatform;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class Encrypter {
    private static final String KEY_ALGORITHM = "AES";
    private static String enrypt_key = getValue();

    private Encrypter() {
    }

    public static String PadString(String str) {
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

    public static String crypt(String str) {
        byte[] bArrDoFinal;
        try {
            String strPadString = PadString(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64Coder.decodeLines(enrypt_key), KEY_ALGORITHM);
            Cipher cipher = Cipher.getInstance(getAlgorithm());
            cipher.init(1, secretKeySpec);
            bArrDoFinal = cipher.doFinal(strPadString.getBytes());
        } catch (Exception unused) {
            bArrDoFinal = null;
        }
        return new String(Base64Coder.encode(bArrDoFinal));
    }

    public static String decrypt(String str) {
        byte[] bArrDoFinal;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64Coder.decodeLines(enrypt_key), KEY_ALGORITHM);
            Cipher cipher = Cipher.getInstance(getAlgorithm());
            cipher.init(2, secretKeySpec);
            bArrDoFinal = cipher.doFinal(Base64Coder.decodeLines(str));
        } catch (Exception unused) {
            bArrDoFinal = null;
        }
        return new String(bArrDoFinal);
    }

    private static String getAlgorithm() {
        byte[] bArr = new byte[20];
        bArr[0] = 65;
        bArr[1] = 4;
        bArr[2] = 14;
        bArr[3] = -36;
        bArr[4] = 22;
        bArr[5] = -2;
        bArr[6] = -1;
        bArr[7] = -19;
        bArr[8] = 33;
        bArr[9] = -5;
        bArr[10] = -8;
        bArr[11] = 16;
        bArr[12] = -30;
        bArr[13] = 27;
        bArr[14] = 17;
        bArr[15] = 3;
        bArr[16] = 0;
        bArr[17] = 5;
        bArr[18] = 5;
        bArr[19] = -7;
        for (int i10 = 0; i10 < 20; i10++) {
            if (i10 != 0) {
                bArr[i10] = (byte) (bArr[i10 - 1] + bArr[i10]);
            }
        }
        return new String(bArr);
    }

    private static String getValue() {
        byte[] bArr = new byte[25];
        byte[] bArr2 = {-48, -37, 4, 31, -39, -27, 52, -36, 41, 13, -32, 32, -35, 20, 5, 11, -8, -33, -5, -9, 5, -6, -4, 0, 0};
        bArr[0] = 118;
        for (int i10 = 1; i10 < 24; i10++) {
            bArr[i10] = (byte) (bArr[i10 - 1] + bArr2[i10]);
        }
        return new String(bArr, 0, 24);
    }
}
