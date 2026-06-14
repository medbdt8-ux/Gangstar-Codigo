package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class MD5 {
    public static byte[] createChecksum(String str) {
        int i10;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            do {
                i10 = fileInputStream.read(bArr);
                if (i10 > 0) {
                    messageDigest.update(bArr, 0, i10);
                }
            } while (i10 != -1);
            fileInputStream.close();
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getMD5Checksum(String str) {
        String str2 = "";
        for (byte b10 : createChecksum(str)) {
            str2 = str2 + Integer.toString((b10 & 255) + 256, 16).substring(1);
        }
        return str2;
    }

    public static boolean isValidChecksum(String str, String str2) {
        return getMD5Checksum(str).equals(str2);
    }
}
