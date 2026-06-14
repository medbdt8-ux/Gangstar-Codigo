package kotlinx.io;

import com.applovin.shadow.okio.Utf8;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.io.internal._Utf8Kt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import kotlinx.io.unsafe.UnsafeBufferOperationsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Utf8Kt {
    private static final String a(Buffer buffer, long j10) throws EOFException {
        if (j10 == 0) {
            return "";
        }
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Segment head = buffer.getHead();
        if (head == null) {
            throw new IllegalStateException("Unreacheable");
        }
        bd.b unused = UnsafeBufferOperationsKt.f79208a;
        if (head.getSize() < j10) {
            return _Utf8Kt.commonToUtf8String$default(SourcesKt.readByteArray(buffer, (int) j10), 0, 0, 3, null);
        }
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(bArrDataAsByteArray, pos, Math.min(head.getLimit(), ((int) j10) + pos));
        buffer.skip(j10);
        return strCommonToUtf8String;
    }

    private static final int b(Buffer buffer) throws EOFException {
        int i10;
        int i11;
        int i12;
        buffer.require(1L);
        byte b10 = buffer.get(0L);
        if ((b10 & 128) == 0) {
            i10 = b10 & 127;
            i12 = 0;
            i11 = 1;
        } else if ((b10 & 224) == 192) {
            i10 = b10 & 31;
            i11 = 2;
            i12 = 128;
        } else if ((b10 & 240) == 224) {
            i10 = b10 & 15;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((b10 & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i10 = b10 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (buffer.getSize() < j10) {
            throw new EOFException("size < " + i11 + ": " + buffer.getSize() + " (to read code point prefixed 0x" + _UtilKt.toHexString(b10) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte b11 = buffer.get(j11);
            if ((b11 & 192) != 128) {
                buffer.skip(j11);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i10 = (i10 << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j10);
        return i10 > 1114111 ? Utf8.REPLACEMENT_CODE_POINT : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : Utf8.REPLACEMENT_CODE_POINT;
    }

    private static final void c(Buffer buffer, int i10) {
        if (i10 < 0 || i10 > 1114111) {
            throw new IllegalArgumentException("Code point value is out of Unicode codespace 0..0x10ffff: 0x" + _UtilKt.toHexString(i10) + " (" + i10 + ')');
        }
        if (i10 < 128) {
            buffer.writeByte((byte) i10);
            return;
        }
        if (i10 < 2048) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment = buffer.writableSegment(2);
            bd.c cVar = UnsafeBufferOperationsKt.f79209b;
            cVar.setUnchecked(segmentWritableSegment, 0, (byte) ((i10 >> 6) | 192));
            cVar.setUnchecked(segmentWritableSegment, 1, (byte) ((i10 & 63) | 128));
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + 2);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) 2));
            return;
        }
        if (55296 <= i10 && i10 < 57344) {
            buffer.writeByte(Utf8.REPLACEMENT_BYTE);
            return;
        }
        if (i10 < 65536) {
            UnsafeBufferOperations unsafeBufferOperations2 = UnsafeBufferOperations.f79207a;
            Segment segmentWritableSegment2 = buffer.writableSegment(3);
            bd.c cVar2 = UnsafeBufferOperationsKt.f79209b;
            cVar2.setUnchecked(segmentWritableSegment2, 0, (byte) ((i10 >> 12) | 224));
            cVar2.setUnchecked(segmentWritableSegment2, 1, (byte) (((i10 >> 6) & 63) | 128));
            cVar2.setUnchecked(segmentWritableSegment2, 2, (byte) ((i10 & 63) | 128));
            segmentWritableSegment2.setLimit(segmentWritableSegment2.getLimit() + 3);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) 3));
            return;
        }
        UnsafeBufferOperations unsafeBufferOperations3 = UnsafeBufferOperations.f79207a;
        Segment segmentWritableSegment3 = buffer.writableSegment(4);
        bd.c cVar3 = UnsafeBufferOperationsKt.f79209b;
        cVar3.setUnchecked(segmentWritableSegment3, 0, (byte) ((i10 >> 18) | 240));
        cVar3.setUnchecked(segmentWritableSegment3, 1, (byte) (((i10 >> 12) & 63) | 128));
        cVar3.setUnchecked(segmentWritableSegment3, 2, (byte) (((i10 >> 6) & 63) | 128));
        cVar3.setUnchecked(segmentWritableSegment3, 3, (byte) ((i10 & 63) | 128));
        segmentWritableSegment3.setLimit(segmentWritableSegment3.getLimit() + 4);
        buffer.setSizeMut(buffer.getSizeMut() + ((long) 4));
    }

    public static final int readCodePointValue(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (source instanceof Buffer) {
            return b((Buffer) source);
        }
        source.require(1L);
        byte b10 = source.getBuffer().get(0L);
        if ((b10 & 224) == 192) {
            source.require(2L);
        } else if ((b10 & 240) == 224) {
            source.require(3L);
        } else if ((b10 & 248) == 240) {
            source.require(4L);
        }
        return b(source.getBuffer());
    }

    @Nullable
    public static final String readLine(@NotNull Source source) {
        int i10;
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (!source.request(1L)) {
            return null;
        }
        long jIndexOf$default = SourcesKt.indexOf$default(source, (byte) 10, 0L, 0L, 6, null);
        if (jIndexOf$default == -1) {
            return readString(source);
        }
        if (jIndexOf$default == 0) {
            source.skip(1L);
            return "";
        }
        long j10 = jIndexOf$default - 1;
        if (source.getBuffer().get(j10) == 13) {
            i10 = 2;
            jIndexOf$default = j10;
        } else {
            i10 = 1;
        }
        String string = readString(source, jIndexOf$default);
        source.skip(i10);
        return string;
    }

    @NotNull
    public static final String readLineStrict(@NotNull Source source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit (" + j10 + ") < 0").toString());
        }
        long j11 = 1;
        source.require(1L);
        long jIndexOf = SourcesKt.indexOf(source, (byte) 10, 0L, j10);
        if (jIndexOf == 0) {
            source.skip(1L);
            return "";
        }
        if (jIndexOf > 0) {
            long j12 = jIndexOf - 1;
            if (source.getBuffer().get(j12) == 13) {
                j11 = 2;
                jIndexOf = j12;
            }
            String string = readString(source, jIndexOf);
            source.skip(j11);
            return string;
        }
        if (source.getBuffer().getSize() < j10) {
            throw new EOFException();
        }
        if (j10 == Long.MAX_VALUE) {
            throw new EOFException();
        }
        long j13 = j10 + 1;
        if (!source.request(j13)) {
            throw new EOFException();
        }
        byte b10 = source.getBuffer().get(j10);
        if (b10 == 10) {
            String string2 = readString(source, j10);
            source.skip(1L);
            return string2;
        }
        if (b10 != 13 || !source.request(((long) 2) + j10)) {
            throw new EOFException();
        }
        if (source.getBuffer().get(j13) != 10) {
            throw new EOFException();
        }
        String string3 = readString(source, j10);
        source.skip(2L);
        return string3;
    }

    public static /* synthetic */ String readLineStrict$default(Source source, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return readLineStrict(source, j10);
    }

    @NotNull
    public static final String readString(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        source.request(Long.MAX_VALUE);
        return a(source.getBuffer(), source.getBuffer().getSize());
    }

    public static final long utf8Size(@NotNull String str, int i10, int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(str, "<this>");
        _UtilKt.checkBounds(str.length(), i10, i11);
        long j10 = 0;
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                j10++;
            } else {
                if (cCharAt < 2048) {
                    i12 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i12 = 3;
                } else {
                    int i13 = i10 + 1;
                    char cCharAt2 = i13 < i11 ? str.charAt(i13) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j10++;
                        i10 = i13;
                    } else {
                        j10 += (long) 4;
                        i10 += 2;
                    }
                }
                j10 += (long) i12;
            }
            i10++;
        }
        return j10;
    }

    public static /* synthetic */ long utf8Size$default(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return utf8Size(str, i10, i11);
    }

    public static final void writeCodePointValue(@NotNull Sink sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        c(sink.getBuffer(), i10);
        sink.hintEmit();
    }

    public static final void writeString(@NotNull Sink sink, @NotNull String string, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        int i12 = i10;
        _UtilKt.checkBounds(string.length(), i12, i11);
        Buffer buffer = sink.getBuffer();
        while (i12 < i11) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            char cCharAt = string.charAt(i12);
            ref$IntRef.element = cCharAt;
            if (cCharAt < 128) {
                UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
                Segment segmentWritableSegment = buffer.writableSegment(1);
                bd.c cVar = UnsafeBufferOperationsKt.f79209b;
                int i13 = -i12;
                int iMin = Math.min(i11, segmentWritableSegment.getRemainingCapacity() + i12);
                cVar.setUnchecked(segmentWritableSegment, i12 + i13, (byte) ref$IntRef.element);
                i12++;
                while (i12 < iMin) {
                    char cCharAt2 = string.charAt(i12);
                    ref$IntRef.element = cCharAt2;
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    cVar.setUnchecked(segmentWritableSegment, i12 + i13, (byte) cCharAt2);
                    i12++;
                }
                int i14 = i13 + i12;
                if (i14 == 1) {
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i14);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) i14));
                } else {
                    if (i14 < 0 || i14 > segmentWritableSegment.getRemainingCapacity()) {
                        throw new IllegalStateException(("Invalid number of bytes written: " + i14 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                    }
                    if (i14 != 0) {
                        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i14);
                        buffer.setSizeMut(buffer.getSizeMut() + ((long) i14));
                    } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                        buffer.recycleTail();
                    }
                }
            } else {
                if (cCharAt < 2048) {
                    UnsafeBufferOperations unsafeBufferOperations2 = UnsafeBufferOperations.f79207a;
                    Segment segmentWritableSegment2 = buffer.writableSegment(2);
                    bd.c cVar2 = UnsafeBufferOperationsKt.f79209b;
                    int i15 = ref$IntRef.element;
                    cVar2.setUnchecked(segmentWritableSegment2, 0, (byte) ((i15 >> 6) | 192), (byte) ((i15 & 63) | 128));
                    segmentWritableSegment2.setLimit(segmentWritableSegment2.getLimit() + 2);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) 2));
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    UnsafeBufferOperations unsafeBufferOperations3 = UnsafeBufferOperations.f79207a;
                    Segment segmentWritableSegment3 = buffer.writableSegment(3);
                    bd.c cVar3 = UnsafeBufferOperationsKt.f79209b;
                    int i16 = ref$IntRef.element;
                    cVar3.setUnchecked(segmentWritableSegment3, 0, (byte) ((i16 >> 12) | 224), (byte) (((i16 >> 6) & 63) | 128), (byte) ((i16 & 63) | 128));
                    segmentWritableSegment3.setLimit(segmentWritableSegment3.getLimit() + 3);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) 3));
                } else {
                    int i17 = i12 + 1;
                    char cCharAt3 = i17 < i11 ? string.charAt(i17) : (char) 0;
                    int i18 = ref$IntRef.element;
                    if (i18 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(Utf8.REPLACEMENT_BYTE);
                        i12 = i17;
                    } else {
                        int i19 = (((i18 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        UnsafeBufferOperations unsafeBufferOperations4 = UnsafeBufferOperations.f79207a;
                        Segment segmentWritableSegment4 = buffer.writableSegment(4);
                        UnsafeBufferOperationsKt.f79209b.setUnchecked(segmentWritableSegment4, 0, (byte) ((i19 >> 18) | 240), (byte) (((i19 >> 12) & 63) | 128), (byte) (((i19 >> 6) & 63) | 128), (byte) ((i19 & 63) | 128));
                        segmentWritableSegment4.setLimit(segmentWritableSegment4.getLimit() + 4);
                        buffer.setSizeMut(buffer.getSizeMut() + ((long) 4));
                        i12 += 2;
                    }
                }
                i12++;
            }
        }
        sink.hintEmit();
    }

    public static /* synthetic */ void writeString$default(Sink sink, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        writeString(sink, str, i10, i11);
    }

    @NotNull
    public static final String readString(@NotNull Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return a(buffer, buffer.getSize());
    }

    public static /* synthetic */ void writeString$default(Sink sink, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        writeString(sink, charSequence, i10, i11);
    }

    @NotNull
    public static final String readString(@NotNull Source source, long j10) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        source.require(j10);
        return a(source.getBuffer(), j10);
    }

    public static final void writeString(@NotNull Sink sink, @NotNull CharSequence chars, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int i12 = i10;
        _UtilKt.checkBounds(chars.length(), i12, i11);
        Buffer buffer = sink.getBuffer();
        while (i12 < i11) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            char cCharAt = chars.charAt(i12);
            ref$IntRef.element = cCharAt;
            if (cCharAt < 128) {
                UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
                Segment segmentWritableSegment = buffer.writableSegment(1);
                bd.c cVar = UnsafeBufferOperationsKt.f79209b;
                int i13 = -i12;
                int iMin = Math.min(i11, segmentWritableSegment.getRemainingCapacity() + i12);
                cVar.setUnchecked(segmentWritableSegment, i12 + i13, (byte) ref$IntRef.element);
                i12++;
                while (i12 < iMin) {
                    char cCharAt2 = chars.charAt(i12);
                    ref$IntRef.element = cCharAt2;
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    cVar.setUnchecked(segmentWritableSegment, i12 + i13, (byte) cCharAt2);
                    i12++;
                }
                int i14 = i13 + i12;
                if (i14 == 1) {
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i14);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) i14));
                } else {
                    if (i14 < 0 || i14 > segmentWritableSegment.getRemainingCapacity()) {
                        throw new IllegalStateException(("Invalid number of bytes written: " + i14 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                    }
                    if (i14 != 0) {
                        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i14);
                        buffer.setSizeMut(buffer.getSizeMut() + ((long) i14));
                    } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                        buffer.recycleTail();
                    }
                }
            } else {
                if (cCharAt < 2048) {
                    UnsafeBufferOperations unsafeBufferOperations2 = UnsafeBufferOperations.f79207a;
                    Segment segmentWritableSegment2 = buffer.writableSegment(2);
                    bd.c cVar2 = UnsafeBufferOperationsKt.f79209b;
                    int i15 = ref$IntRef.element;
                    cVar2.setUnchecked(segmentWritableSegment2, 0, (byte) ((i15 >> 6) | 192), (byte) ((i15 & 63) | 128));
                    segmentWritableSegment2.setLimit(segmentWritableSegment2.getLimit() + 2);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) 2));
                } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                    int i16 = i12 + 1;
                    char cCharAt3 = i16 < i11 ? chars.charAt(i16) : (char) 0;
                    int i17 = ref$IntRef.element;
                    if (i17 <= 56319 && 56320 <= cCharAt3 && cCharAt3 < 57344) {
                        int i18 = (((i17 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        UnsafeBufferOperations unsafeBufferOperations3 = UnsafeBufferOperations.f79207a;
                        Segment segmentWritableSegment3 = buffer.writableSegment(4);
                        UnsafeBufferOperationsKt.f79209b.setUnchecked(segmentWritableSegment3, 0, (byte) ((i18 >> 18) | 240), (byte) (((i18 >> 12) & 63) | 128), (byte) (((i18 >> 6) & 63) | 128), (byte) ((i18 & 63) | 128));
                        segmentWritableSegment3.setLimit(segmentWritableSegment3.getLimit() + 4);
                        buffer.setSizeMut(buffer.getSizeMut() + ((long) 4));
                        i12 += 2;
                    } else {
                        buffer.writeByte(Utf8.REPLACEMENT_BYTE);
                        i12 = i16;
                    }
                } else {
                    UnsafeBufferOperations unsafeBufferOperations4 = UnsafeBufferOperations.f79207a;
                    Segment segmentWritableSegment4 = buffer.writableSegment(3);
                    bd.c cVar3 = UnsafeBufferOperationsKt.f79209b;
                    int i19 = ref$IntRef.element;
                    cVar3.setUnchecked(segmentWritableSegment4, 0, (byte) ((i19 >> 12) | 224), (byte) (((i19 >> 6) & 63) | 128), (byte) ((i19 & 63) | 128));
                    segmentWritableSegment4.setLimit(segmentWritableSegment4.getLimit() + 3);
                    buffer.setSizeMut(buffer.getSizeMut() + ((long) 3));
                }
                i12++;
            }
        }
        sink.hintEmit();
    }
}
