package com.gameloft.olplatform;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class DefReader {
    private static final String ALGORITHM = "AES";

    public static String ReadFileFromRawResource(int i10) {
        try {
            InputStream inputStreamOpenRawResource = OLPJNIUtils.GetActivity().getResources().openRawResource(i10);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i11 = inputStreamOpenRawResource.read(); i11 != -1; i11 = inputStreamOpenRawResource.read()) {
                byteArrayOutputStream.write(i11);
            }
            inputStreamOpenRawResource.close();
            return byteArrayOutputStream.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getPlainDef(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(getRawKey(str2), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64Coder.decode(str)));
        } catch (Exception unused) {
            return "";
        }
    }

    private static byte[] getRawKey(String str) throws Exception {
        byte[] bArr = new byte[16];
        System.arraycopy(MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8)), 0, bArr, 0, 16);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 16; i10++) {
            sb2.append(String.format("%02x", Byte.valueOf(bArr[i10])));
        }
        return sb2.toString().substring(0, 16).getBytes(StandardCharsets.UTF_8);
    }
}
