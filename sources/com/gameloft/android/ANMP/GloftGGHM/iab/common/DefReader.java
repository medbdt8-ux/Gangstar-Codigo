package com.gameloft.android.ANMP.GloftGGHM.iab.common;

import com.gameloft.android.ANMP.GloftGGHM.iab.InAppBilling;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class DefReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DefReader f19929b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19930a = "AES";

    private static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    private byte[] a(String str) {
        return b(str).getBytes();
    }

    private String b(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(GET_STR_CONST(74));
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
        } catch (Exception e10) {
            dbg_exception(e10);
        }
        return stringBuffer.toString().substring(0, 16);
    }

    private static void dbg_exception(Exception exc) {
    }

    public static DefReader getInstance() {
        if (f19929b == null) {
            f19929b = new DefReader();
        }
        return f19929b;
    }

    public String getPlainDef(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(a(str2), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64.decode(str)));
        } catch (Exception e10) {
            System.out.println(e10.getMessage());
            e10.printStackTrace();
            return null;
        }
    }
}
