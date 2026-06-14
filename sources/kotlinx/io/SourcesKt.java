package kotlinx.io;

import java.io.EOFException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SourcesKt {
    private static final byte[] a(Source source, int i10) throws EOFException {
        if (i10 == -1) {
            for (long j10 = 2147483647L; source.getBuffer().getSize() < 2147483647L && source.request(j10); j10 *= (long) 2) {
            }
            if (source.getBuffer().getSize() >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + source.getBuffer().getSize()).toString());
            }
            i10 = (int) source.getBuffer().getSize();
        } else {
            source.require(i10);
        }
        byte[] bArr = new byte[i10];
        readTo$default(source.getBuffer(), bArr, 0, 0, 6, null);
        return bArr;
    }

    public static final long indexOf(@NotNull Source source, byte b10, long j10, long j11) {
        String str;
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (0 <= j10 && j10 <= j11) {
            if (j10 == j11) {
                return -1L;
            }
            long size = j10;
            while (size < j11 && source.request(1 + size)) {
                long jIndexOf = BuffersKt.indexOf(source.getBuffer(), b10, size, Math.min(j11, source.getBuffer().getSize()));
                if (jIndexOf != -1) {
                    return jIndexOf;
                }
                size = source.getBuffer().getSize();
            }
            return -1L;
        }
        if (j11 < 0) {
            str = "startIndex (" + j10 + ") and endIndex (" + j11 + ") should be non negative";
        } else {
            str = "startIndex (" + j10 + ") is not within the range [0..endIndex(" + j11 + "))";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public static /* synthetic */ long indexOf$default(Source source, byte b10, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = Long.MAX_VALUE;
        }
        return indexOf(source, b10, j12, j11);
    }

    @NotNull
    public static final byte[] readByteArray(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return a(source, -1);
    }

    public static final long readDecimalLong(@NotNull Source source) throws EOFException {
        long j10;
        long j11;
        boolean z10;
        byte b10;
        boolean z11;
        long j12;
        Intrinsics.checkNotNullParameter(source, "<this>");
        long j13 = 1;
        source.require(1L);
        byte b11 = source.getBuffer().get(0L);
        byte b12 = 58;
        byte b13 = 48;
        if (b11 == 45) {
            source.require(2L);
            byte b14 = source.getBuffer().get(1L);
            if (48 > b14 || b14 >= 58) {
                throw new NumberFormatException("Expected a digit but was 0x" + _UtilKt.toHexString(source.getBuffer().get(1L)));
            }
            j11 = -8;
            z10 = true;
            j10 = 0;
        } else {
            if (48 > b11 || b11 >= 58) {
                throw new NumberFormatException("Expected a digit or '-' but was 0x" + _UtilKt.toHexString(b11));
            }
            j10 = 48 - b11;
            j11 = -7;
            z10 = false;
        }
        long j14 = 1;
        while (source.request(j14 + j13)) {
            Buffer buffer = source.getBuffer();
            if (buffer.getHead() == null) {
                Intrinsics.checkNotNull(null);
                throw null;
            }
            if (buffer.getSize() - j14 < j14) {
                Segment tail = buffer.getTail();
                long size = buffer.getSize();
                while (tail != null && size > j14) {
                    j12 = j10;
                    size -= (long) (tail.getLimit() - tail.getPos());
                    if (size <= j14) {
                        break;
                    }
                    tail = tail.getPrev();
                    j10 = j12;
                }
                j12 = j10;
                Intrinsics.checkNotNull(tail);
                int i10 = (int) (j14 - size);
                int size2 = tail.getSize();
                j10 = j12;
                while (i10 < size2) {
                    byte unchecked$kotlinx_io_core = tail.getUnchecked$kotlinx_io_core(i10);
                    if (b13 > unchecked$kotlinx_io_core || unchecked$kotlinx_io_core >= b12) {
                        z11 = true;
                        break;
                    }
                    int i11 = 48 - unchecked$kotlinx_io_core;
                    if (j10 >= com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE) {
                        int i12 = size2;
                        if (j10 != com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE || i11 >= j11) {
                            j10 = (j10 * 10) + ((long) i11);
                            i10++;
                            j14 += j13;
                            size2 = i12;
                            b12 = 58;
                            b13 = 48;
                        }
                    }
                    Buffer buffer2 = new Buffer();
                    SinksKt.writeDecimalLong(buffer2, j10);
                    buffer2.writeByte(unchecked$kotlinx_io_core);
                    if (!z10) {
                        buffer2.readByte();
                    }
                    throw new NumberFormatException("Number too large: " + Utf8Kt.readString(buffer2));
                }
                z11 = false;
                b10 = 58;
            } else {
                long j15 = j10;
                Segment head = buffer.getHead();
                long j16 = 0;
                while (head != null) {
                    long limit = ((long) (head.getLimit() - head.getPos())) + j16;
                    if (limit > j14) {
                        break;
                    }
                    head = head.getNext();
                    j16 = limit;
                }
                Intrinsics.checkNotNull(head);
                int i13 = (int) (j14 - j16);
                int size3 = head.getSize();
                j10 = j15;
                while (i13 < size3) {
                    byte unchecked$kotlinx_io_core2 = head.getUnchecked$kotlinx_io_core(i13);
                    b10 = 58;
                    if (48 > unchecked$kotlinx_io_core2 || unchecked$kotlinx_io_core2 >= 58) {
                        z11 = true;
                        break;
                    }
                    int i14 = 48 - unchecked$kotlinx_io_core2;
                    if (j10 < com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE || (j10 == com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE && i14 < j11)) {
                        Buffer buffer3 = new Buffer();
                        SinksKt.writeDecimalLong(buffer3, j10);
                        buffer3.writeByte(unchecked$kotlinx_io_core2);
                        if (!z10) {
                            buffer3.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + Utf8Kt.readString(buffer3));
                    }
                    j10 = (j10 * 10) + ((long) i14);
                    i13++;
                    j13 = 1;
                    j14++;
                }
                b10 = 58;
                z11 = false;
            }
            if (z11) {
                break;
            }
            b12 = b10;
            b13 = 48;
        }
        source.skip(j14);
        return z10 ? j10 : -j10;
    }

    public static final double readDouble(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f77904a;
        return Double.longBitsToDouble(source.readLong());
    }

    public static final double readDoubleLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f77904a;
        return Double.longBitsToDouble(readLongLe(source));
    }

    public static final float readFloat(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat(source.readInt());
    }

    public static final float readFloatLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat(readIntLe(source));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0143 A[LOOP:4: B:53:0x0114->B:70:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long readHexadecimalUnsignedLong(@org.jetbrains.annotations.NotNull kotlinx.io.Source r27) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.io.SourcesKt.readHexadecimalUnsignedLong(kotlinx.io.Source):long");
    }

    public static final int readIntLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return _UtilsJvmKt.reverseBytes(source.readInt());
    }

    public static final long readLongLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return _UtilsJvmKt.reverseBytes(source.readLong());
    }

    public static final short readShortLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return _UtilsJvmKt.reverseBytes(source.readShort());
    }

    public static final void readTo(@NotNull Source source, @NotNull byte[] sink, int i10, int i11) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        _UtilKt.checkBounds(sink.length, i10, i11);
        int i12 = i10;
        while (i12 < i11) {
            int atMostTo = source.readAtMostTo(sink, i12, i11);
            if (atMostTo == -1) {
                throw new EOFException("Source exhausted before reading " + (i11 - i10) + " bytes. Only " + atMostTo + " bytes were read.");
            }
            i12 += atMostTo;
        }
    }

    public static /* synthetic */ void readTo$default(Source source, byte[] bArr, int i10, int i11, int i12, Object obj) throws EOFException {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        readTo(source, bArr, i10, i11);
    }

    public static final byte readUByte(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return UByte.m8241constructorimpl(source.readByte());
    }

    public static final int readUInt(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return UInt.m8266constructorimpl(source.readInt());
    }

    public static final int readUIntLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return UInt.m8266constructorimpl(readIntLe(source));
    }

    public static final long readULong(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return ULong.m8291constructorimpl(source.readLong());
    }

    public static final long readULongLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return ULong.m8291constructorimpl(readLongLe(source));
    }

    public static final short readUShort(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return UShort.m8316constructorimpl(source.readShort());
    }

    public static final short readUShortLe(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return UShort.m8316constructorimpl(readShortLe(source));
    }

    public static final boolean startsWith(@NotNull Source source, byte b10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return source.request(1L) && source.getBuffer().get(0L) == b10;
    }

    @NotNull
    public static final byte[] readByteArray(@NotNull Source source, int i10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        long j10 = i10;
        if (j10 >= 0) {
            return a(source, i10);
        }
        throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
    }
}
