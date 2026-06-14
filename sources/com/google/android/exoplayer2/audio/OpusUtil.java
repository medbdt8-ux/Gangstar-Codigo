package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class OpusUtil {
    private static byte[] a(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }

    private static int b(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static List<byte[]> buildInitializationData(byte[] bArr) {
        long jC = c(b(bArr));
        long jC2 = c(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(a(jC));
        arrayList.add(a(jC2));
        return arrayList;
    }

    private static long c(long j10) {
        return (j10 * 1000000000) / 48000;
    }

    public static int getChannelCount(byte[] bArr) {
        return bArr[9] & 255;
    }
}
