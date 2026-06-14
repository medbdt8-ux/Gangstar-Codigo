package com.bytedance.sdk.openadsdk.utils;

import com.applovin.shadow.okio.Utf8;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class uw {
    private static final ThreadLocal<SecureRandom> qdl = new ThreadLocal<>();

    public static String qdl() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = qdl;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b10 = (byte) (bArr[6] & 15);
        bArr[6] = b10;
        bArr[6] = (byte) (b10 | 64);
        byte b11 = (byte) (bArr[8] & Utf8.REPLACEMENT_BYTE);
        bArr[8] = b11;
        bArr[8] = (byte) (b11 | 128);
        long j10 = 0;
        long j11 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j11 = (j11 << 8) | ((long) (bArr[i10] & 255));
        }
        for (int i11 = 8; i11 < 16; i11++) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return new UUID(j11, j10).toString();
    }
}
