package io.ktor.utils.io.bits;

import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteOrderKt {
    public static final byte getHighByte(short s10) {
        return (byte) (s10 >>> 8);
    }

    public static final int getHighInt(long j10) {
        return (int) (j10 >>> 32);
    }

    public static final short getHighShort(int i10) {
        return (short) (i10 >>> 16);
    }

    public static final byte getLowByte(short s10) {
        return (byte) (s10 & 255);
    }

    public static final int getLowInt(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static final short getLowShort(int i10) {
        return (short) (i10 & 65535);
    }

    /* JADX INFO: renamed from: reverseByteOrder-VKZWuLQ, reason: not valid java name */
    public static final long m8163reverseByteOrderVKZWuLQ(long j10) {
        return ULong.m8291constructorimpl(Long.reverseBytes(j10));
    }

    /* JADX INFO: renamed from: reverseByteOrder-WZ4Q5Ns, reason: not valid java name */
    public static final int m8164reverseByteOrderWZ4Q5Ns(int i10) {
        return UInt.m8266constructorimpl(Integer.reverseBytes(i10));
    }

    /* JADX INFO: renamed from: reverseByteOrder-xj2QHRw, reason: not valid java name */
    public static final short m8165reverseByteOrderxj2QHRw(short s10) {
        return UShort.m8316constructorimpl(Short.reverseBytes(s10));
    }
}
