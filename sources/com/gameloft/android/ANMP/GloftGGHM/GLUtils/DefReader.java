package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class DefReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DefReader f19176b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19177a = "AES";

    private byte[] a(String str) {
        return b(str).getBytes();
    }

    private String b(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString().substring(0, 16);
    }

    public static DefReader getInstance() {
        if (f19176b == null) {
            f19176b = new DefReader();
        }
        return f19176b;
    }

    public String getPlainDef(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(a(str2), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64Coder.decode(str)));
        } catch (Exception unused) {
            return null;
        }
    }
}
