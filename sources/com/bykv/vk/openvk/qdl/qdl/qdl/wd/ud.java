package com.bykv.vk.openvk.qdl.qdl.qdl.wd;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public class ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MessageDigest f11540a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f11541b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private static MessageDigest a() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String qdl(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = f11540a;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        synchronized (ud.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return qdl(bArrDigest);
    }

    public static String qdl(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = f11541b;
            cArr[i10] = cArr2[(b10 & 240) >> 4];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }
}
