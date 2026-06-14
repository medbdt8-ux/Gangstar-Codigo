package kotlinx.io;

import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SinksKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f79187a;

    static {
        byte[] bArr = new byte[16];
        int i10 = 0;
        while (i10 < 16) {
            bArr[i10] = (byte) ((i10 < 10 ? 48 : 87) + i10);
            i10++;
        }
        f79187a = bArr;
    }

    public static final void writeDecimalLong(@NotNull Sink sink, long j10) {
        int i10;
        Intrinsics.checkNotNullParameter(sink, "<this>");
        if (j10 == 0) {
            sink.writeByte((byte) 48);
            return;
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                Utf8Kt.writeString$default(sink, "-9223372036854775808", 0, 0, 6, (Object) null);
                return;
            }
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i11 = j10 < 100000000 ? j10 < WorkRequest.MIN_BACKOFF_MILLIS ? j10 < 100 ? j10 < 10 ? 1 : 2 : j10 < 1000 ? 3 : 4 : j10 < 1000000 ? j10 < 100000 ? 5 : 6 : j10 < 10000000 ? 7 : 8 : j10 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j10 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j10 < 1000000000 ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        if (i10 != 0) {
            i11++;
        }
        Buffer buffer = sink.getBuffer();
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Segment segmentWritableSegment = buffer.writableSegment(i11);
        bd.c cVar = UnsafeBufferOperationsKt.f79209b;
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                cVar.setUnchecked(segmentWritableSegment, i12, f79187a[(byte) (j10 % r8)]);
                j10 /= 10;
                if (i12 == i10) {
                    break;
                } else {
                    i12--;
                }
            }
        }
        if (i10 != 0) {
            cVar.setUnchecked(segmentWritableSegment, 0, (byte) 45);
        }
        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i11);
        buffer.setSizeMut(buffer.getSizeMut() + ((long) i11));
        sink.hintEmit();
    }

    public static final void writeDouble(@NotNull Sink sink, double d10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.writeLong(Double.doubleToLongBits(d10));
    }

    public static final void writeDoubleLe(@NotNull Sink sink, double d10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        writeLongLe(sink, Double.doubleToLongBits(d10));
    }

    public static final void writeFloat(@NotNull Sink sink, float f10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.writeInt(Float.floatToIntBits(f10));
    }

    public static final void writeFloatLe(@NotNull Sink sink, float f10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        writeIntLe(sink, Float.floatToIntBits(f10));
    }

    public static final void writeHexadecimalUnsignedLong(@NotNull Sink sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        if (j10 == 0) {
            sink.writeByte((byte) 48);
            return;
        }
        int iNumberOfLeadingZeros = j10 == 0 ? 1 : (67 - Long.numberOfLeadingZeros(j10)) / 4;
        Buffer buffer = sink.getBuffer();
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Segment segmentWritableSegment = buffer.writableSegment(iNumberOfLeadingZeros);
        bd.c cVar = UnsafeBufferOperationsKt.f79209b;
        for (int i10 = iNumberOfLeadingZeros - 1; -1 < i10; i10--) {
            cVar.setUnchecked(segmentWritableSegment, i10, f79187a[((int) j10) & 15]);
            j10 >>>= 4;
        }
        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iNumberOfLeadingZeros);
        buffer.setSizeMut(buffer.getSizeMut() + ((long) iNumberOfLeadingZeros));
        sink.hintEmit();
    }

    public static final void writeIntLe(@NotNull Sink sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.writeInt(_UtilsJvmKt.reverseBytes(i10));
    }

    public static final void writeLongLe(@NotNull Sink sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.writeLong(_UtilsJvmKt.reverseBytes(j10));
    }

    public static final void writeShortLe(@NotNull Sink sink, short s10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.writeShort(_UtilsJvmKt.reverseBytes(s10));
    }

    public static final void writeToInternalBuffer(@NotNull Sink sink, @NotNull l lambda) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        lambda.invoke(sink.getBuffer());
        sink.hintEmit();
    }

    /* JADX INFO: renamed from: writeUByte-EK-6454, reason: not valid java name */
    public static final void m8877writeUByteEK6454(@NotNull Sink writeUByte, byte b10) {
        Intrinsics.checkNotNullParameter(writeUByte, "$this$writeUByte");
        writeUByte.writeByte(b10);
    }

    /* JADX INFO: renamed from: writeUInt-Qn1smSk, reason: not valid java name */
    public static final void m8878writeUIntQn1smSk(@NotNull Sink writeUInt, int i10) {
        Intrinsics.checkNotNullParameter(writeUInt, "$this$writeUInt");
        writeUInt.writeInt(i10);
    }

    /* JADX INFO: renamed from: writeUIntLe-Qn1smSk, reason: not valid java name */
    public static final void m8879writeUIntLeQn1smSk(@NotNull Sink writeUIntLe, int i10) {
        Intrinsics.checkNotNullParameter(writeUIntLe, "$this$writeUIntLe");
        writeIntLe(writeUIntLe, i10);
    }

    /* JADX INFO: renamed from: writeULong-2TYgG_w, reason: not valid java name */
    public static final void m8880writeULong2TYgG_w(@NotNull Sink writeULong, long j10) {
        Intrinsics.checkNotNullParameter(writeULong, "$this$writeULong");
        writeULong.writeLong(j10);
    }

    /* JADX INFO: renamed from: writeULongLe-2TYgG_w, reason: not valid java name */
    public static final void m8881writeULongLe2TYgG_w(@NotNull Sink writeULongLe, long j10) {
        Intrinsics.checkNotNullParameter(writeULongLe, "$this$writeULongLe");
        writeLongLe(writeULongLe, j10);
    }

    /* JADX INFO: renamed from: writeUShort-i8woANY, reason: not valid java name */
    public static final void m8882writeUShorti8woANY(@NotNull Sink writeUShort, short s10) {
        Intrinsics.checkNotNullParameter(writeUShort, "$this$writeUShort");
        writeUShort.writeShort(s10);
    }

    /* JADX INFO: renamed from: writeUShortLe-i8woANY, reason: not valid java name */
    public static final void m8883writeUShortLei8woANY(@NotNull Sink writeUShortLe, short s10) {
        Intrinsics.checkNotNullParameter(writeUShortLe, "$this$writeUShortLe");
        writeShortLe(writeUShortLe, s10);
    }
}
