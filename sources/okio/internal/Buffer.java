package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import com.applovin.shadow.okio.Utf8;
import java.io.EOFException;
import java.io.IOException;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import okio.Buffer;
import okio.ByteString;
import okio.C4168SegmentedByteString;
import okio.Options;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio._JvmPlatformKt;
import okio.w;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class Buffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f81165a = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");

    public static final void commonClear(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(@NotNull Buffer.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.f81062a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        aVar.f81062a = null;
        aVar.setSegment$okio(null);
        aVar.f81065e = -1L;
        aVar.f81066f = null;
        aVar.f81067g = -1;
        aVar.f81068h = -1;
    }

    public static final long commonCompleteSegmentByteCount(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        w wVar2 = wVar.f81238g;
        Intrinsics.checkNotNull(wVar2);
        int i10 = wVar2.f81234c;
        return (i10 >= 8192 || !wVar2.f81236e) ? size : size - ((long) (i10 - wVar2.f81233b));
    }

    @NotNull
    public static final okio.Buffer commonCopy(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        w wVarSharedCopy = wVar.sharedCopy();
        buffer2.f81060a = wVarSharedCopy;
        wVarSharedCopy.f81238g = wVarSharedCopy;
        wVarSharedCopy.f81237f = wVarSharedCopy;
        for (w wVar2 = wVar.f81237f; wVar2 != wVar; wVar2 = wVar2.f81237f) {
            w wVar3 = wVarSharedCopy.f81238g;
            Intrinsics.checkNotNull(wVar3);
            Intrinsics.checkNotNull(wVar2);
            wVar3.push(wVar2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    @NotNull
    public static final okio.Buffer commonCopyTo(@NotNull okio.Buffer buffer, @NotNull okio.Buffer out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j10, j11);
        if (j11 == 0) {
            return buffer;
        }
        out.setSize$okio(out.size() + j11);
        w wVar = buffer.f81060a;
        while (true) {
            Intrinsics.checkNotNull(wVar);
            int i10 = wVar.f81234c;
            int i11 = wVar.f81233b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            wVar = wVar.f81237f;
        }
        while (j11 > 0) {
            Intrinsics.checkNotNull(wVar);
            w wVarSharedCopy = wVar.sharedCopy();
            int i12 = wVarSharedCopy.f81233b + ((int) j10);
            wVarSharedCopy.f81233b = i12;
            wVarSharedCopy.f81234c = Math.min(i12 + ((int) j11), wVarSharedCopy.f81234c);
            w wVar2 = out.f81060a;
            if (wVar2 == null) {
                wVarSharedCopy.f81238g = wVarSharedCopy;
                wVarSharedCopy.f81237f = wVarSharedCopy;
                out.f81060a = wVarSharedCopy;
            } else {
                Intrinsics.checkNotNull(wVar2);
                w wVar3 = wVar2.f81238g;
                Intrinsics.checkNotNull(wVar3);
                wVar3.push(wVarSharedCopy);
            }
            j11 -= (long) (wVarSharedCopy.f81234c - wVarSharedCopy.f81233b);
            wVar = wVar.f81237f;
            j10 = 0;
        }
        return buffer;
    }

    public static final boolean commonEquals(@NotNull okio.Buffer buffer, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        w wVar2 = buffer2.f81060a;
        Intrinsics.checkNotNull(wVar2);
        int i10 = wVar.f81233b;
        int i11 = wVar2.f81233b;
        long j10 = 0;
        while (j10 < buffer.size()) {
            long jMin = Math.min(wVar.f81234c - i10, wVar2.f81234c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (wVar.f81232a[i10] != wVar2.f81232a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == wVar.f81234c) {
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                i10 = wVar.f81233b;
            }
            if (i11 == wVar2.f81234c) {
                wVar2 = wVar2.f81237f;
                Intrinsics.checkNotNull(wVar2);
                i11 = wVar2.f81233b;
            }
            j10 += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(@NotNull Buffer.a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (i10 <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + i10).toString());
        }
        if (i10 > 8192) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i10).toString());
        }
        okio.Buffer buffer = aVar.f81062a;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f81063b) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        w wVarWritableSegment$okio = buffer.writableSegment$okio(i10);
        int i11 = 8192 - wVarWritableSegment$okio.f81234c;
        wVarWritableSegment$okio.f81234c = 8192;
        long j10 = i11;
        buffer.setSize$okio(size + j10);
        aVar.setSegment$okio(wVarWritableSegment$okio);
        aVar.f81065e = size;
        aVar.f81066f = wVarWritableSegment$okio.f81232a;
        aVar.f81067g = 8192 - i11;
        aVar.f81068h = 8192;
        return j10;
    }

    public static final byte commonGet(@NotNull okio.Buffer buffer, long j10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j10, 1L);
        w wVar = buffer.f81060a;
        if (wVar == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (buffer.size() - j10 < j10) {
            long size = buffer.size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            Intrinsics.checkNotNull(wVar);
            return wVar.f81232a[(int) ((((long) wVar.f81233b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (wVar.f81234c - wVar.f81233b)) + j11;
            if (j12 > j10) {
                Intrinsics.checkNotNull(wVar);
                return wVar.f81232a[(int) ((((long) wVar.f81233b) + j10) - j11)];
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j11 = j12;
        }
    }

    public static final int commonHashCode(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        w wVar = buffer.f81060a;
        if (wVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = wVar.f81234c;
            for (int i12 = wVar.f81233b; i12 < i11; i12++) {
                i10 = (i10 * 31) + wVar.f81232a[i12];
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
        } while (wVar != buffer.f81060a);
        return i10;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, byte b10, long j10, long j11) {
        w wVar;
        int i10;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > buffer.size()) {
            j11 = buffer.size();
        }
        if (j10 == j11 || (wVar = buffer.f81060a) == null) {
            return -1L;
        }
        if (buffer.size() - j10 < j10) {
            size = buffer.size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            while (size < j11) {
                byte[] bArr = wVar.f81232a;
                int iMin = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + j11) - size);
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (wVar.f81234c - wVar.f81233b)) + size;
            if (j12 > j10) {
                break;
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = wVar.f81232a;
            int iMin2 = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + j11) - size);
            i10 = (int) ((((long) wVar.f81233b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (wVar.f81234c - wVar.f81233b);
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - wVar.f81233b)) + size;
    }

    public static final long commonIndexOfElement(@NotNull okio.Buffer buffer, @NotNull ByteString targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        w wVar = buffer.f81060a;
        if (wVar == null) {
            return -1L;
        }
        if (buffer.size() - j10 < j10) {
            size = buffer.size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            if (targetBytes.size() == 2) {
                byte b10 = targetBytes.getByte(0);
                byte b11 = targetBytes.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr = wVar.f81232a;
                    i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                    int i12 = wVar.f81234c;
                    while (i10 < i12) {
                        byte b12 = bArr[i10];
                        if (b12 == b10 || b12 == b11) {
                            i11 = wVar.f81233b;
                        } else {
                            i10++;
                        }
                    }
                    size += (long) (wVar.f81234c - wVar.f81233b);
                    wVar = wVar.f81237f;
                    Intrinsics.checkNotNull(wVar);
                    j10 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < buffer.size()) {
                    byte[] bArr2 = wVar.f81232a;
                    i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                    int i13 = wVar.f81234c;
                    while (i10 < i13) {
                        byte b13 = bArr2[i10];
                        for (byte b14 : bArrInternalArray$okio) {
                            if (b13 == b14) {
                                i11 = wVar.f81233b;
                            }
                        }
                        i10++;
                    }
                    size += (long) (wVar.f81234c - wVar.f81233b);
                    wVar = wVar.f81237f;
                    Intrinsics.checkNotNull(wVar);
                    j10 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (wVar.f81234c - wVar.f81233b)) + size;
            if (j11 > j10) {
                break;
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            size = j11;
        }
        if (targetBytes.size() == 2) {
            byte b15 = targetBytes.getByte(0);
            byte b16 = targetBytes.getByte(1);
            while (size < buffer.size()) {
                byte[] bArr3 = wVar.f81232a;
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                int i14 = wVar.f81234c;
                while (i10 < i14) {
                    byte b17 = bArr3[i10];
                    if (b17 == b15 || b17 == b16) {
                        i11 = wVar.f81233b;
                    } else {
                        i10++;
                    }
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < buffer.size()) {
                byte[] bArr4 = wVar.f81232a;
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                int i15 = wVar.f81234c;
                while (i10 < i15) {
                    byte b18 = bArr4[i10];
                    for (byte b19 : bArrInternalArray$okio2) {
                        if (b18 == b19) {
                            i11 = wVar.f81233b;
                        }
                    }
                    i10++;
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    public static final int commonNext(@NotNull Buffer.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        long j10 = aVar.f81065e;
        okio.Buffer buffer = aVar.f81062a;
        Intrinsics.checkNotNull(buffer);
        if (j10 == buffer.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j11 = aVar.f81065e;
        return aVar.seek(j11 == -1 ? 0L : j11 + ((long) (aVar.f81068h - aVar.f81067g)));
    }

    public static final boolean commonRangeEquals(@NotNull okio.Buffer buffer, long j10, @NotNull ByteString bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || buffer.size() - j10 < i11 || bytes.size() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (buffer.getByte(((long) i12) + j10) != bytes.getByte(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return buffer.read(sink, 0, sink.length);
    }

    public static final long commonReadAll(@NotNull okio.Buffer buffer, @NotNull x sink) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    @NotNull
    public static final Buffer.a commonReadAndWriteUnsafe(@NotNull okio.Buffer buffer, @NotNull Buffer.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.a aVarResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (aVarResolveDefaultParameter.f81062a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarResolveDefaultParameter.f81062a = buffer;
        aVarResolveDefaultParameter.f81063b = true;
        return aVarResolveDefaultParameter;
    }

    public static final byte commonReadByte(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        int i12 = i10 + 1;
        byte b10 = wVar.f81232a[i10];
        buffer.setSize$okio(buffer.size() - 1);
        if (i12 == i11) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i12;
        }
        return b10;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    public static final long commonReadDecimalLong(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j10 = 0;
        long j11 = -7;
        boolean z11 = false;
        do {
            w wVar = buffer.f81060a;
            Intrinsics.checkNotNull(wVar);
            byte[] bArr = wVar.f81232a;
            int i11 = wVar.f81233b;
            int i12 = wVar.f81234c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j10 < com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE || (j10 == com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE && i13 < j11)) {
                        okio.Buffer bufferWriteByte = new okio.Buffer().writeDecimalLong(j10).writeByte((int) b10);
                        if (!z10) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j10 = (j10 * 10) + ((long) i13);
                } else {
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j11--;
                    z10 = true;
                }
                i11++;
                i10++;
            }
            if (i11 == i12) {
                buffer.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            } else {
                wVar.f81233b = i11;
            }
            if (z11) {
                break;
            }
        } while (buffer.f81060a != null);
        buffer.setSize$okio(buffer.size() - ((long) i10));
        if (i10 >= (z10 ? 2 : 1)) {
            return z10 ? j10 : -j10;
        }
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + SegmentedByteString.toHexString(buffer.getByte(0L)));
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = buffer.read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EDGE_INSN: B:43:0x00ac->B:37:0x00ac BREAK  A[LOOP:0: B:5:0x0012->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long commonReadHexadecimalUnsignedLong(@org.jetbrains.annotations.NotNull okio.Buffer r14) throws java.io.EOFException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb6
            r0 = 0
            r1 = r0
            r4 = r2
        L12:
            okio.w r6 = r14.f81060a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r7 = r6.f81232a
            int r8 = r6.f81233b
            int r9 = r6.f81234c
        L1d:
            if (r8 >= r9) goto L98
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L2c
            r11 = 57
            if (r10 > r11) goto L2c
            int r11 = r10 + (-48)
            goto L41
        L2c:
            r11 = 97
            if (r10 < r11) goto L37
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L37
            int r11 = r10 + (-87)
            goto L41
        L37:
            r11 = 65
            if (r10 < r11) goto L79
            r11 = 70
            if (r10 > r11) goto L79
            int r11 = r10 + (-55)
        L41:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L51
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L1d
        L51:
            okio.Buffer r14 = new okio.Buffer
            r14.<init>()
            okio.Buffer r14 = r14.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r14 = r14.writeByte(r10)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Number too large: "
            r1.append(r2)
            java.lang.String r14 = r14.readUtf8()
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            r0.<init>(r14)
            throw r0
        L79:
            if (r0 == 0) goto L7d
            r1 = 1
            goto L98
        L7d:
            java.lang.NumberFormatException r14 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            r0.append(r1)
            java.lang.String r1 = okio.SegmentedByteString.toHexString(r10)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L98:
            if (r8 != r9) goto La4
            okio.w r7 = r6.pop()
            r14.f81060a = r7
            okio.SegmentPool.recycle(r6)
            goto La6
        La4:
            r6.f81233b = r8
        La6:
            if (r1 != 0) goto Lac
            okio.w r6 = r14.f81060a
            if (r6 != 0) goto L12
        Lac:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lb6:
            java.io.EOFException r14 = new java.io.EOFException
            r14.<init>()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.commonReadHexadecimalUnsignedLong(okio.Buffer):long");
    }

    public static final int commonReadInt(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        buffer.setSize$okio(buffer.size() - 4);
        if (i14 == i11) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i14;
        }
        return i15;
    }

    public static final long commonReadLong(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 8) {
            return ((((long) buffer.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) buffer.readInt()));
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i13 == i11) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i13;
        }
        return j11;
    }

    public static final short commonReadShort(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        buffer.setSize$okio(buffer.size() - 2);
        if (i14 == i11) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i14;
        }
        return (short) i15;
    }

    @NotNull
    public static final Buffer.a commonReadUnsafe(@NotNull okio.Buffer buffer, @NotNull Buffer.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Buffer.a aVarResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (aVarResolveDefaultParameter.f81062a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarResolveDefaultParameter.f81062a = buffer;
        aVarResolveDefaultParameter.f81063b = false;
        return aVarResolveDefaultParameter;
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (buffer.size() < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        if (((long) i10) + j10 > wVar.f81234c) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j10), 0, 0, 3, null);
        }
        int i11 = (int) j10;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(wVar.f81232a, i10, i10 + i11);
        wVar.f81233b += i11;
        buffer.setSize$okio(buffer.size() - j10);
        if (wVar.f81233b == wVar.f81234c) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(@NotNull okio.Buffer buffer) throws EOFException {
        int i10;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b10 = buffer.getByte(0L);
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
        if (buffer.size() < j10) {
            throw new EOFException("size < " + i11 + ": " + buffer.size() + " (to read code point prefixed 0x" + SegmentedByteString.toHexString(b10) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte b11 = buffer.getByte(j11);
            if ((b11 & 192) != 128) {
                buffer.skip(j11);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i10 = (i10 << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j10);
        return i10 > 1114111 ? Utf8.REPLACEMENT_CODE_POINT : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : Utf8.REPLACEMENT_CODE_POINT;
    }

    @Nullable
    public static final String commonReadUtf8Line(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jIndexOf = buffer.indexOf((byte) 10, 0L, j11);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j11 < buffer.size() && buffer.getByte(j11 - 1) == 13 && buffer.getByte(j11) == 10) {
            return readUtf8Line(buffer, j11);
        }
        okio.Buffer buffer2 = new okio.Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j10) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(@NotNull Buffer.a aVar, long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        okio.Buffer buffer = aVar.f81062a;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f81063b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        if (j10 <= size) {
            if (j10 < 0) {
                throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
            }
            long j11 = size - j10;
            while (true) {
                if (j11 <= 0) {
                    break;
                }
                w wVar = buffer.f81060a;
                Intrinsics.checkNotNull(wVar);
                w wVar2 = wVar.f81238g;
                Intrinsics.checkNotNull(wVar2);
                int i10 = wVar2.f81234c;
                long j12 = i10 - wVar2.f81233b;
                if (j12 > j11) {
                    wVar2.f81234c = i10 - ((int) j11);
                    break;
                }
                buffer.f81060a = wVar2.pop();
                SegmentPool.recycle(wVar2);
                j11 -= j12;
            }
            aVar.setSegment$okio(null);
            aVar.f81065e = j10;
            aVar.f81066f = null;
            aVar.f81067g = -1;
            aVar.f81068h = -1;
        } else if (j10 > size) {
            long j13 = j10 - size;
            boolean z10 = true;
            while (j13 > 0) {
                w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
                int iMin = (int) Math.min(j13, 8192 - wVarWritableSegment$okio.f81234c);
                wVarWritableSegment$okio.f81234c += iMin;
                j13 -= (long) iMin;
                if (z10) {
                    aVar.setSegment$okio(wVarWritableSegment$okio);
                    aVar.f81065e = size;
                    aVar.f81066f = wVarWritableSegment$okio.f81232a;
                    int i11 = wVarWritableSegment$okio.f81234c;
                    aVar.f81067g = i11 - iMin;
                    aVar.f81068h = i11;
                    z10 = false;
                }
            }
        }
        buffer.setSize$okio(j10);
        return size;
    }

    public static final int commonSeek(@NotNull Buffer.a aVar, long j10) {
        w wVarPush;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        okio.Buffer buffer = aVar.f81062a;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j10 < -1 || j10 > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + buffer.size());
        }
        if (j10 == -1 || j10 == buffer.size()) {
            aVar.setSegment$okio(null);
            aVar.f81065e = j10;
            aVar.f81066f = null;
            aVar.f81067g = -1;
            aVar.f81068h = -1;
            return -1;
        }
        long size = buffer.size();
        w segment$okio = buffer.f81060a;
        long j11 = 0;
        if (aVar.getSegment$okio() != null) {
            long j12 = aVar.f81065e;
            int i10 = aVar.f81067g;
            w segment$okio2 = aVar.getSegment$okio();
            Intrinsics.checkNotNull(segment$okio2);
            long j13 = j12 - ((long) (i10 - segment$okio2.f81233b));
            if (j13 > j10) {
                wVarPush = segment$okio;
                segment$okio = aVar.getSegment$okio();
                size = j13;
            } else {
                wVarPush = aVar.getSegment$okio();
                j11 = j13;
            }
        } else {
            wVarPush = segment$okio;
        }
        if (size - j10 > j10 - j11) {
            while (true) {
                Intrinsics.checkNotNull(wVarPush);
                int i11 = wVarPush.f81234c;
                int i12 = wVarPush.f81233b;
                if (j10 < ((long) (i11 - i12)) + j11) {
                    break;
                }
                j11 += (long) (i11 - i12);
                wVarPush = wVarPush.f81237f;
            }
        } else {
            while (size > j10) {
                Intrinsics.checkNotNull(segment$okio);
                segment$okio = segment$okio.f81238g;
                Intrinsics.checkNotNull(segment$okio);
                size -= (long) (segment$okio.f81234c - segment$okio.f81233b);
            }
            j11 = size;
            wVarPush = segment$okio;
        }
        if (aVar.f81063b) {
            Intrinsics.checkNotNull(wVarPush);
            if (wVarPush.f81235d) {
                w wVarUnsharedCopy = wVarPush.unsharedCopy();
                if (buffer.f81060a == wVarPush) {
                    buffer.f81060a = wVarUnsharedCopy;
                }
                wVarPush = wVarPush.push(wVarUnsharedCopy);
                w wVar = wVarPush.f81238g;
                Intrinsics.checkNotNull(wVar);
                wVar.pop();
            }
        }
        aVar.setSegment$okio(wVarPush);
        aVar.f81065e = j10;
        Intrinsics.checkNotNull(wVarPush);
        aVar.f81066f = wVarPush.f81232a;
        int i13 = wVarPush.f81233b + ((int) (j10 - j11));
        aVar.f81067g = i13;
        int i14 = wVarPush.f81234c;
        aVar.f81068h = i14;
        return i14 - i13;
    }

    public static final int commonSelect(@NotNull okio.Buffer buffer, @NotNull Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        while (j10 > 0) {
            w wVar = buffer.f81060a;
            if (wVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            long j11 = iMin;
            buffer.setSize$okio(buffer.size() - j11);
            j10 -= j11;
            int i10 = wVar.f81233b + iMin;
            wVar.f81233b = i10;
            if (i10 == wVar.f81234c) {
                buffer.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            }
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + buffer.size()).toString());
    }

    @NotNull
    public static final w commonWritableSegment(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        w wVar = buffer.f81060a;
        if (wVar != null) {
            Intrinsics.checkNotNull(wVar);
            w wVar2 = wVar.f81238g;
            Intrinsics.checkNotNull(wVar2);
            return (wVar2.f81234c + i10 > 8192 || !wVar2.f81236e) ? wVar2.push(SegmentPool.take()) : wVar2;
        }
        w wVarTake = SegmentPool.take();
        buffer.f81060a = wVarTake;
        wVarTake.f81238g = wVarTake;
        wVarTake.f81237f = wVarTake;
        return wVarTake;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i10, i11);
        return buffer;
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer buffer, ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.size();
        }
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(buffer, i10, i11);
        return buffer;
    }

    public static final long commonWriteAll(@NotNull okio.Buffer buffer, @NotNull z source) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @NotNull
    public static final okio.Buffer commonWriteByte(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        wVarWritableSegment$okio.f81234c = i11 + 1;
        bArr[i11] = (byte) i10;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteDecimalLong(@NotNull okio.Buffer buffer, long j10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 == 0) {
            return buffer.writeByte(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i10 = j10 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j10 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j10 < 1000000000 ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        } else if (j10 >= WorkRequest.MIN_BACKOFF_MILLIS) {
            i10 = j10 < 1000000 ? j10 < 100000 ? 5 : 6 : j10 < 10000000 ? 7 : 8;
        } else if (j10 >= 100) {
            i10 = j10 < 1000 ? 3 : 4;
        } else if (j10 >= 10) {
            i10 = 2;
        }
        if (z10) {
            i10++;
        }
        w wVarWritableSegment$okio = buffer.writableSegment$okio(i10);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = getHEX_DIGIT_BYTES()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        wVarWritableSegment$okio.f81234c += i10;
        buffer.setSize$okio(buffer.size() + ((long) i10));
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(@NotNull okio.Buffer buffer, long j10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 == 0) {
            return buffer.writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        w wVarWritableSegment$okio = buffer.writableSegment$okio(i10);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = getHEX_DIGIT_BYTES()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        wVarWritableSegment$okio.f81234c += i10;
        buffer.setSize$okio(buffer.size() + ((long) i10));
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteInt(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        w wVarWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        wVarWritableSegment$okio.f81234c = i11 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteLong(@NotNull okio.Buffer buffer, long j10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        w wVarWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i10 = wVarWritableSegment$okio.f81234c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        wVarWritableSegment$okio.f81234c = i10 + 8;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteShort(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        w wVarWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        wVarWritableSegment$okio.f81234c = i11 + 2;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8(@NotNull okio.Buffer buffer, @NotNull String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = wVarWritableSegment$okio.f81232a;
                int i12 = wVarWritableSegment$okio.f81234c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = wVarWritableSegment$okio.f81234c;
                int i15 = (i12 + i10) - i14;
                wVarWritableSegment$okio.f81234c = i14 + i15;
                buffer.setSize$okio(buffer.size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    w wVarWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = wVarWritableSegment$okio2.f81232a;
                    int i16 = wVarWritableSegment$okio2.f81234c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    wVarWritableSegment$okio2.f81234c = i16 + 2;
                    buffer.setSize$okio(buffer.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    w wVarWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = wVarWritableSegment$okio3.f81232a;
                    int i17 = wVarWritableSegment$okio3.f81234c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    wVarWritableSegment$okio3.f81234c = i17 + 3;
                    buffer.setSize$okio(buffer.size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        w wVarWritableSegment$okio4 = buffer.writableSegment$okio(4);
                        byte[] bArr4 = wVarWritableSegment$okio4.f81232a;
                        int i20 = wVarWritableSegment$okio4.f81234c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        wVarWritableSegment$okio4.f81234c = i20 + 4;
                        buffer.setSize$okio(buffer.size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8CodePoint(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i10 < 128) {
            buffer.writeByte(i10);
        } else if (i10 < 2048) {
            w wVarWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = wVarWritableSegment$okio.f81232a;
            int i11 = wVarWritableSegment$okio.f81234c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio.f81234c = i11 + 2;
            buffer.setSize$okio(buffer.size() + 2);
        } else if (55296 <= i10 && i10 < 57344) {
            buffer.writeByte(63);
        } else if (i10 < 65536) {
            w wVarWritableSegment$okio2 = buffer.writableSegment$okio(3);
            byte[] bArr2 = wVarWritableSegment$okio2.f81232a;
            int i12 = wVarWritableSegment$okio2.f81234c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio2.f81234c = i12 + 3;
            buffer.setSize$okio(buffer.size() + 3);
        } else {
            if (i10 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i10));
            }
            w wVarWritableSegment$okio3 = buffer.writableSegment$okio(4);
            byte[] bArr3 = wVarWritableSegment$okio3.f81232a;
            int i13 = wVarWritableSegment$okio3.f81234c;
            bArr3[i13] = (byte) ((i10 >> 18) | 240);
            bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio3.f81234c = i13 + 4;
            buffer.setSize$okio(buffer.size() + 4);
        }
        return buffer;
    }

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return f81165a;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(@NotNull w segment, int i10, @NotNull byte[] bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i13 = segment.f81234c;
        byte[] bArr = segment.f81232a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.f81237f;
                Intrinsics.checkNotNull(segment);
                byte[] bArr2 = segment.f81232a;
                bArr = bArr2;
                i10 = segment.f81233b;
                i13 = segment.f81234c;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (buffer.getByte(j11) == 13) {
                String utf8 = buffer.readUtf8(j11);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf82 = buffer.readUtf8(j10);
        buffer.skip(1L);
        return utf82;
    }

    public static final <T> T seek(@NotNull okio.Buffer buffer, long j10, @NotNull p lambda) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        w wVar = buffer.f81060a;
        if (wVar == null) {
            return (T) lambda.invoke(null, -1L);
        }
        if (buffer.size() - j10 < j10) {
            long size = buffer.size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            return (T) lambda.invoke(wVar, Long.valueOf(size));
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (wVar.f81234c - wVar.f81233b)) + j11;
            if (j12 > j10) {
                return (T) lambda.invoke(wVar, Long.valueOf(j11));
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j11 = j12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r19 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int selectPrefix(@org.jetbrains.annotations.NotNull okio.Buffer r17, @org.jetbrains.annotations.NotNull okio.Options r18, boolean r19) {
        /*
            r0 = r17
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "options"
            r2 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            okio.w r0 = r0.f81060a
            r1 = -2
            r3 = -1
            if (r0 != 0) goto L19
            if (r19 == 0) goto L17
            goto L18
        L17:
            r1 = r3
        L18:
            return r1
        L19:
            byte[] r4 = r0.f81232a
            int r5 = r0.f81233b
            int r6 = r0.f81234c
            int[] r2 = r18.getTrie$okio()
            r7 = 0
            r9 = r0
            r10 = r3
            r8 = r7
        L27:
            int r11 = r8 + 1
            r12 = r2[r8]
            int r8 = r8 + 2
            r11 = r2[r11]
            if (r11 == r3) goto L32
            r10 = r11
        L32:
            if (r9 != 0) goto L35
            goto L65
        L35:
            r11 = 0
            if (r12 >= 0) goto L7f
            int r12 = r12 * (-1)
            int r13 = r8 + r12
        L3c:
            int r12 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + 1
            r8 = r2[r8]
            if (r5 == r8) goto L49
            return r10
        L49:
            if (r14 != r13) goto L4d
            r5 = 1
            goto L4e
        L4d:
            r5 = r7
        L4e:
            if (r12 != r6) goto L6f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            okio.w r4 = r9.f81237f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r6 = r4.f81233b
            byte[] r8 = r4.f81232a
            int r9 = r4.f81234c
            if (r4 != r0) goto L69
            if (r5 == 0) goto L65
            r4 = r8
            r8 = r11
            goto L72
        L65:
            if (r19 == 0) goto L68
            return r1
        L68:
            return r10
        L69:
            r16 = r8
            r8 = r4
            r4 = r16
            goto L72
        L6f:
            r8 = r9
            r9 = r6
            r6 = r12
        L72:
            if (r5 == 0) goto L7a
            r5 = r2[r14]
            r13 = r6
            r6 = r9
            r9 = r8
            goto La4
        L7a:
            r5 = r6
            r6 = r9
            r9 = r8
            r8 = r14
            goto L3c
        L7f:
            int r13 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + r12
        L87:
            if (r8 != r14) goto L8a
            return r10
        L8a:
            r15 = r2[r8]
            if (r5 != r15) goto Lab
            int r8 = r8 + r12
            r5 = r2[r8]
            if (r13 != r6) goto La4
            okio.w r9 = r9.f81237f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            int r4 = r9.f81233b
            byte[] r6 = r9.f81232a
            int r8 = r9.f81234c
            r13 = r4
            r4 = r6
            r6 = r8
            if (r9 != r0) goto La4
            r9 = r11
        La4:
            if (r5 < 0) goto La7
            return r5
        La7:
            int r8 = -r5
            r5 = r13
            goto L27
        Lab:
            int r8 = r8 + 1
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.Buffer.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return selectPrefix(buffer, options, z10);
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, i10, i11);
        w wVar = buffer.f81060a;
        if (wVar == null) {
            return -1;
        }
        int iMin = Math.min(i11, wVar.f81234c - wVar.f81233b);
        byte[] bArr = wVar.f81232a;
        int i12 = wVar.f81233b;
        n.copyInto(bArr, sink, i10, i12, i12 + iMin);
        wVar.f81233b += iMin;
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        if (wVar.f81233b == wVar.f81234c) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return iMin;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (buffer.size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        buffer.readFully(bArr);
        return bArr;
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (buffer.size() < j10) {
            throw new EOFException();
        }
        if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(buffer.readByteArray(j10));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j10);
        buffer.skip(j10);
        return byteStringSnapshot;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        return buffer.write(source, 0, source.length);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        SegmentedByteString.checkOffsetAndCount(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i12 - i10, 8192 - wVarWritableSegment$okio.f81234c);
            int i13 = i10 + iMin;
            n.copyInto(source, wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, i10, i13);
            wVarWritableSegment$okio.f81234c += iMin;
            i10 = i13;
        }
        buffer.setSize$okio(buffer.size() + j10);
        return buffer;
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (buffer.size() >= j10) {
            sink.write(buffer, j10);
        } else {
            sink.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        if (i10 == 0) {
            return ByteString.f81072e;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, i10);
        w wVar = buffer.f81060a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.checkNotNull(wVar);
            int i14 = wVar.f81234c;
            int i15 = wVar.f81233b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                wVar = wVar.f81237f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        w wVar2 = buffer.f81060a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.checkNotNull(wVar2);
            bArr[i16] = wVar2.f81232a;
            i11 += wVar2.f81234c - wVar2.f81233b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = wVar2.f81233b;
            wVar2.f81235d = true;
            i16++;
            wVar2 = wVar2.f81237f;
        }
        return new C4168SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull z source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(buffer, j10);
            if (j11 == -1) {
                throw new EOFException();
            }
            j10 -= j11;
        }
        return buffer;
    }

    public static final long commonRead(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j10 > buffer.size()) {
            j10 = buffer.size();
        }
        sink.write(buffer, j10);
        return j10;
    }

    public static final void commonWrite(@NotNull okio.Buffer buffer, @NotNull okio.Buffer source, long j10) {
        w wVar;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != buffer) {
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
            while (j10 > 0) {
                w wVar2 = source.f81060a;
                Intrinsics.checkNotNull(wVar2);
                int i10 = wVar2.f81234c;
                Intrinsics.checkNotNull(source.f81060a);
                if (j10 < i10 - r1.f81233b) {
                    w wVar3 = buffer.f81060a;
                    if (wVar3 != null) {
                        Intrinsics.checkNotNull(wVar3);
                        wVar = wVar3.f81238g;
                    } else {
                        wVar = null;
                    }
                    if (wVar != null && wVar.f81236e) {
                        if ((((long) wVar.f81234c) + j10) - ((long) (wVar.f81235d ? 0 : wVar.f81233b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            w wVar4 = source.f81060a;
                            Intrinsics.checkNotNull(wVar4);
                            wVar4.writeTo(wVar, (int) j10);
                            source.setSize$okio(source.size() - j10);
                            buffer.setSize$okio(buffer.size() + j10);
                            return;
                        }
                    }
                    w wVar5 = source.f81060a;
                    Intrinsics.checkNotNull(wVar5);
                    source.f81060a = wVar5.split((int) j10);
                }
                w wVar6 = source.f81060a;
                Intrinsics.checkNotNull(wVar6);
                long j11 = wVar6.f81234c - wVar6.f81233b;
                source.f81060a = wVar6.pop();
                w wVar7 = buffer.f81060a;
                if (wVar7 == null) {
                    buffer.f81060a = wVar6;
                    wVar6.f81238g = wVar6;
                    wVar6.f81237f = wVar6;
                } else {
                    Intrinsics.checkNotNull(wVar7);
                    w wVar8 = wVar7.f81238g;
                    Intrinsics.checkNotNull(wVar8);
                    wVar8.push(wVar6).compact();
                }
                source.setSize$okio(source.size() - j11);
                buffer.setSize$okio(buffer.size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, @NotNull ByteString bytes, long j10) {
        long size;
        int i10;
        long j11 = j10;
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j12 = 0;
        if (j11 >= 0) {
            w wVar = buffer.f81060a;
            if (wVar == null) {
                return -1L;
            }
            if (buffer.size() - j11 < j11) {
                size = buffer.size();
                while (size > j11) {
                    wVar = wVar.f81238g;
                    Intrinsics.checkNotNull(wVar);
                    size -= (long) (wVar.f81234c - wVar.f81233b);
                }
                byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                byte b10 = bArrInternalArray$okio[0];
                int size2 = bytes.size();
                long size3 = (buffer.size() - ((long) size2)) + 1;
                while (size < size3) {
                    byte[] bArr = wVar.f81232a;
                    int iMin = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + size3) - size);
                    i10 = (int) ((((long) wVar.f81233b) + j11) - size);
                    while (i10 < iMin) {
                        if (bArr[i10] != b10 || !rangeEquals(wVar, i10 + 1, bArrInternalArray$okio, 1, size2)) {
                            i10++;
                        }
                    }
                    size += (long) (wVar.f81234c - wVar.f81233b);
                    wVar = wVar.f81237f;
                    Intrinsics.checkNotNull(wVar);
                    j11 = size;
                }
                return -1L;
            }
            while (true) {
                long j13 = ((long) (wVar.f81234c - wVar.f81233b)) + j12;
                if (j13 > j11) {
                    break;
                }
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j12 = j13;
            }
            byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
            byte b11 = bArrInternalArray$okio2[0];
            int size4 = bytes.size();
            long size5 = (buffer.size() - ((long) size4)) + 1;
            size = j12;
            while (size < size5) {
                byte[] bArr2 = wVar.f81232a;
                long j14 = size5;
                int iMin2 = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + size5) - size);
                i10 = (int) ((((long) wVar.f81233b) + j11) - size);
                while (i10 < iMin2) {
                    if (bArr2[i10] == b11 && rangeEquals(wVar, i10 + 1, bArrInternalArray$okio2, 1, size4)) {
                    }
                    i10++;
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                size5 = j14;
                j11 = size;
            }
            return -1L;
            return ((long) (i10 - wVar.f81233b)) + size;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
    }
}
